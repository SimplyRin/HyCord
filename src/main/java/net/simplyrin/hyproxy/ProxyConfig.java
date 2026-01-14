package net.simplyrin.hyproxy;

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
public class ProxyConfig {

    private int listenPort = 5520;
    private String targetHost = "192.168.1.2";
    private int targetPort = 5520;
    private boolean enableLogging = true;
    private int maxPacketSize = 65507;

    public ProxyConfig() {
    }

    public ProxyConfig(int listenPort, String targetHost, int targetPort) {
        this.listenPort = listenPort;
        this.targetHost = targetHost;
        this.targetPort = targetPort;
    }

    public int getListenPort() {
        return listenPort;
    }

    public void setListenPort(int listenPort) {
        this.listenPort = listenPort;
    }

    public String getTargetHost() {
        return targetHost;
    }

    public void setTargetHost(String targetHost) {
        this.targetHost = targetHost;
    }

    public int getTargetPort() {
        return targetPort;
    }

    public void setTargetPort(int targetPort) {
        this.targetPort = targetPort;
    }

    public boolean isEnableLogging() {
        return enableLogging;
    }

    public void setEnableLogging(boolean enableLogging) {
        this.enableLogging = enableLogging;
    }

    public int getMaxPacketSize() {
        return maxPacketSize;
    }

    public void setMaxPacketSize(int maxPacketSize) {
        this.maxPacketSize = maxPacketSize;
    }

    @Override
    public String toString() {
        return "ProxyConfig{" +
                "listenPort=" + listenPort +
                ", targetHost='" + targetHost + '\'' +
                ", targetPort=" + targetPort +
                ", enableLogging=" + enableLogging +
                ", maxPacketSize=" + maxPacketSize +
                '}';
    }
}
