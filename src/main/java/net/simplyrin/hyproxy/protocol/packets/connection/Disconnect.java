package net.simplyrin.hyproxy.protocol.packets.connection;

import io.netty.buffer.ByteBuf;
import net.simplyrin.hyproxy.protocol.AbstractPacketHandler;
import net.simplyrin.hyproxy.protocol.DefinedPacket;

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
public class Disconnect extends DefinedPacket {
    
    public static final int PACKET_ID = 1;
    
    private String reason;
    
    public Disconnect() {
    }
    
    public Disconnect(String reason) {
        this.reason = reason;
    }

    @Override
    public void read(ByteBuf buf) throws Exception {
        this.reason = readString(buf);
    }

    @Override
    public void write(ByteBuf buf) throws Exception {
        if (reason != null) {
            writeString(reason, buf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler handler) throws Exception {
    }
    
    public String getReason() {
        return reason;
    }
}
