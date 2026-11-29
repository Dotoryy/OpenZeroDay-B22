package store.intent.zerodevelop.event;

import store.intent.zerodevelop.event.Cancellable;
import store.intent.zerodevelop.packet.Packet;

public class EventReceivePacket
extends Cancellable {
    public Packet packet;
    public Cancellable.Type type;

    public EventReceivePacket(Packet packet, Cancellable.Type type) {
        this.packet = packet;
        this.type = type;
    }

    public Packet getPacket() {
        return this.packet;
    }

    public void setPacket(Packet packet) {
        this.packet = packet;
    }

    public Cancellable.Type getType() {
        return this.type;
    }

    public void setType(Cancellable.Type type) {
        this.type = type;
    }
}

