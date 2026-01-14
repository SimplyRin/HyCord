package net.simplyrin.hyproxy;

import net.simplyrin.hyproxy.protocol.ProtocolRegistry;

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
public class HyProxy {

    public static void main(String[] args) {
        ProtocolRegistry.registerProtocols();
        
        int listenPort = 4561;
        String targetHost = "localhost";
        int targetPort = 5520;
        boolean debugMode = false;

        for (String arg : args) {
            if ("--debug".equals(arg) || "-d".equals(arg)) {
                debugMode = true;
            }
        }
        
        String[] nonFlagArgs = java.util.Arrays.stream(args)
                .filter(arg -> !arg.startsWith("-"))
                .toArray(String[]::new);
        
        if (nonFlagArgs.length >= 3) {
            try {
                listenPort = Integer.parseInt(nonFlagArgs[0]);
                targetHost = nonFlagArgs[1];
                targetPort = Integer.parseInt(nonFlagArgs[2]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid port number");
                printUsage();
                return;
            }
        } else if (nonFlagArgs.length > 0 && nonFlagArgs.length < 3) {
            printUsage();
            return;
        }
        
        Constants.DEBUG_MODE = debugMode;
        
        if (debugMode) {
            Constants.initLogFile();
        }

        System.out.println("=== HyProxy UDP Proxy Server ===");
        System.out.println("Listen Port: " + listenPort);
        System.out.println("Target: " + targetHost + ":" + targetPort);
        System.out.println("Debug Mode: " + (Constants.DEBUG_MODE ? "Enabled" : "Disabled"));
        if (debugMode) {
            System.out.println("Log File: logs.txt");
        }
        System.out.println("=================================");

        UdpProxyServer proxyServer = new UdpProxyServer(listenPort, targetHost, targetPort);
        
        try {
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("\nShutting down...");
                proxyServer.shutdown();
                Constants.closeLogFile();
            }));
            
            proxyServer.start();
        } catch (Exception e) {
            System.err.println("Failed to start proxy server: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java -jar hyproxy.jar [options] [listen-port] [target-host] [target-port]");
        System.out.println("Options:");
        System.out.println("  --debug, -d  Enable debug mode (output detailed packet logs)");
        System.out.println("Example: java -jar hyproxy.jar --debug 25565 localhost 25566");
        System.out.println("Default if arguments omitted: 25565 localhost 25566");
    }
}

