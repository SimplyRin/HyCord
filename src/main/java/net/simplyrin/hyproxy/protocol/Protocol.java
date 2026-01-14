package net.simplyrin.hyproxy.protocol;

import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public enum Protocol {

    HANDSHAKE,
    GAME;

    public enum Direction {
        TO_CLIENT,
        TO_SERVER
    }

    private final Map<Direction, Map<Integer, Class<? extends DefinedPacket>>> idToPacket = new HashMap<>();
    
    private final Map<Direction, Map<Class<? extends DefinedPacket>, Integer>> packetToId = new HashMap<>();
    
    private final Map<Direction, Map<Class<? extends DefinedPacket>, Supplier<? extends DefinedPacket>>> packetConstructors = new HashMap<>();

    Protocol() {
        for (Direction direction : Direction.values()) {
            idToPacket.put(direction, new HashMap<>());
            packetToId.put(direction, new HashMap<>());
            packetConstructors.put(direction, new HashMap<>());
        }
    }

    public <T extends DefinedPacket> void registerPacket(Direction direction, int id, Class<T> packetClass, Supplier<T> constructor) {
        idToPacket.get(direction).put(id, packetClass);
        packetToId.get(direction).put(packetClass, id);
        packetConstructors.get(direction).put(packetClass, constructor);
    }

    public DefinedPacket createPacket(Direction direction, int id) {
        Class<? extends DefinedPacket> packetClass = idToPacket.get(direction).get(id);
        if (packetClass == null) {
            return null;
        }

        Supplier<? extends DefinedPacket> constructor = packetConstructors.get(direction).get(packetClass);
        if (constructor == null) {
            throw new IllegalStateException("No constructor found for packet: " + packetClass.getName());
        }

        return constructor.get();
    }

    public Integer getPacketId(Direction direction, Class<? extends DefinedPacket> packetClass) {
        return packetToId.get(direction).get(packetClass);
    }

    public Class<? extends DefinedPacket> getPacketClass(Direction direction, int id) {
        return idToPacket.get(direction).get(id);
    }

    public DefinedPacket readPacket(Direction direction, ByteBuf buf) throws Exception {
        int id = DefinedPacket.readVarInt(buf);
        DefinedPacket packet = createPacket(direction, id);
        
        if (packet != null) {
            packet.read(buf);
        }
        
        return packet;
    }

    public void writePacket(Direction direction, DefinedPacket packet, ByteBuf buf) throws Exception {
        Integer id = getPacketId(direction, packet.getClass());
        if (id == null) {
            throw new IllegalArgumentException("Packet not registered: " + packet.getClass().getName());
        }

        DefinedPacket.writeVarInt(id, buf);
        packet.write(buf);
    }
}
