package net.simplyrin.hyproxy;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.nio.NioDatagramChannel;

import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by SimplyRin on 2026/01/14.
 *
 * Copyright (C) 2026 SimplyRin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
public class UdpProxyServer {

    private final int listenPort;
    private final String targetHost;
    private final int targetPort;
    private Channel serverChannel;
    private EventLoopGroup group;

    private final Map<InetSocketAddress, Channel> clientToBackend = new ConcurrentHashMap<>();
    private final Map<Channel, InetSocketAddress> backendToClient = new ConcurrentHashMap<>();

    public UdpProxyServer(int listenPort, String targetHost, int targetPort) {
        this.listenPort = listenPort;
        this.targetHost = targetHost;
        this.targetPort = targetPort;
    }

    public void start() throws Exception {
        group = new NioEventLoopGroup();

        try {
            Bootstrap bootstrap = new Bootstrap();
            bootstrap.group(group)
                    .channel(NioDatagramChannel.class)
                    .option(ChannelOption.SO_BROADCAST, true)
                    .handler(new UdpProxyServerHandler());

            serverChannel = bootstrap.bind(listenPort).sync().channel();
            System.out.println("UDP proxy server started: 0.0.0.0:" + listenPort);
            System.out.println("Forwarding to: " + targetHost + ":" + targetPort);

            serverChannel.closeFuture().await();
        } finally {
            shutdown();
        }
    }

    public void shutdown() {
        if (serverChannel != null) {
            serverChannel.close();
        }
        
        clientToBackend.values().forEach(Channel::close);
        clientToBackend.clear();
        backendToClient.clear();
        
        if (group != null) {
            group.shutdownGracefully();
        }
        
        System.out.println("UDP proxy server shut down");
    }

    private class UdpProxyServerHandler extends SimpleChannelInboundHandler<DatagramPacket> {

        @Override
        protected void channelRead0(ChannelHandlerContext ctx, DatagramPacket packet) throws Exception {
            InetSocketAddress clientAddress = packet.sender();
            ByteBuf data = packet.content();
            
            if (Constants.DEBUG_MODE) {
                Constants.log("[DEBUG] Received " + data.readableBytes() + " bytes from client " + clientAddress);
                logPacketData("Client -> Proxy", data);
            }

            Channel backendChannel = clientToBackend.computeIfAbsent(clientAddress, addr -> {
                try {
                    return createBackendChannel(ctx.channel(), addr);
                } catch (Exception e) {
                    System.err.println("Failed to create backend channel: " + e.getMessage());
                    e.printStackTrace();
                    return null;
                }
            });

            if (backendChannel != null && backendChannel.isActive()) {
                ByteBuf copy = data.copy();
                InetSocketAddress targetAddress = new InetSocketAddress(targetHost, targetPort);
                DatagramPacket forwardPacket = new DatagramPacket(copy, targetAddress);
                backendChannel.writeAndFlush(forwardPacket);
                
                if (Constants.DEBUG_MODE) {
                    Constants.log("[DEBUG] Forwarded " + copy.readableBytes() + " bytes to server " + targetAddress);
                    logPacketData("Proxy -> Server", copy);
                }
            }
        }

        @Override
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
            System.err.println("Error in server handler: " + cause.getMessage());
            cause.printStackTrace();
        }
    }

    private Channel createBackendChannel(Channel serverChannel, InetSocketAddress clientAddress) throws Exception {
        Bootstrap bootstrap = new Bootstrap();
        bootstrap.group(group)
                .channel(NioDatagramChannel.class)
                .handler(new BackendChannelHandler(serverChannel, clientAddress));

        Channel backendChannel = bootstrap.bind(0).sync().channel();
        backendToClient.put(backendChannel, clientAddress);
        
        System.out.println("Created backend channel for client " + clientAddress);
        
        return backendChannel;
    }

    private class BackendChannelHandler extends SimpleChannelInboundHandler<DatagramPacket> {

        private final Channel serverChannel;
        private final InetSocketAddress clientAddress;

        public BackendChannelHandler(Channel serverChannel, InetSocketAddress clientAddress) {
            this.serverChannel = serverChannel;
            this.clientAddress = clientAddress;
        }

        @Override
        protected void channelRead0(ChannelHandlerContext ctx, DatagramPacket packet) throws Exception {
            ByteBuf data = packet.content();
            
            if (Constants.DEBUG_MODE) {
                Constants.log("[DEBUG] Received " + data.readableBytes() + " bytes from server " + packet.sender());
                logPacketData("Server -> Proxy", data);
            }

            ByteBuf copy = data.copy();
            DatagramPacket responsePacket = new DatagramPacket(copy, clientAddress);
            serverChannel.writeAndFlush(responsePacket);
            
            if (Constants.DEBUG_MODE) {
                Constants.log("[DEBUG] Forwarded " + copy.readableBytes() + " bytes to client " + clientAddress);
                logPacketData("Proxy -> Client", copy);
            }
        }

        @Override
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
            System.err.println("Error in backend handler: " + cause.getMessage());
            cause.printStackTrace();
        }

        @Override
        public void channelInactive(ChannelHandlerContext ctx) throws Exception {
            clientToBackend.remove(clientAddress);
            backendToClient.remove(ctx.channel());
            if (Constants.DEBUG_MODE) {
                Constants.log("[DEBUG] Backend channel closed for client " + clientAddress);
            }
            super.channelInactive(ctx);
        }
    }
    
    private static void logPacketData(String direction, ByteBuf data) {
        if (!Constants.DEBUG_MODE) {
            return;
        }
        
        int readableBytes = data.readableBytes();
        if (readableBytes == 0) {
            Constants.log("[DEBUG] " + direction + ": Empty packet");
            return;
        }
        
        int bytesToShow = Math.min(readableBytes, 64);
        StringBuilder hex = new StringBuilder();
        StringBuilder ascii = new StringBuilder();
        
        int readerIndex = data.readerIndex();
        for (int i = 0; i < bytesToShow; i++) {
            byte b = data.getByte(readerIndex + i);
            hex.append(String.format("%02X ", b));
            
            if (b >= 32 && b < 127) {
                ascii.append((char) b);
            } else {
                ascii.append('.');
            }
            
            if ((i + 1) % 16 == 0 && i < bytesToShow - 1) {
                Constants.log("[DEBUG] " + direction + ": " + hex + " | " + ascii);
                hex = new StringBuilder();
                ascii = new StringBuilder();
            }
        }
        
        if (hex.length() > 0) {
            Constants.log("[DEBUG] " + direction + ": " + hex + " | " + ascii);
        }
        
        if (readableBytes > bytesToShow) {
            Constants.log("[DEBUG] " + direction + ": ... (" + (readableBytes - bytesToShow) + " bytes remaining)");
        }
    }
}
