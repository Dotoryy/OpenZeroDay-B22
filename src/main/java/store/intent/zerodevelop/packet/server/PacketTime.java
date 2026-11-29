package store.intent.zerodevelop.packet.server;

import store.intent.zerodevelop.packet.Packet;

public class PacketTime
extends Packet {
    public long totalWorldTime;
    public long worldTime;

    public PacketTime() {
    }

    public PacketTime(long totalWorldTime, long worldTime) {
        this.totalWorldTime = totalWorldTime;
        this.worldTime = worldTime;
    }

    public long getTotalWorldTime() {
        return this.totalWorldTime;
    }

    public void setTotalWorldTime(long totalWorldTime) {
        this.totalWorldTime = totalWorldTime;
    }

    public long getWorldTime() {
        return this.worldTime;
    }

    public void setWorldTime(long worldTime) {
        this.worldTime = worldTime;
    }
}

