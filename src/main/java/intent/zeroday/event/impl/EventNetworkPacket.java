package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.network.Packet;

public final class EventNetworkPacket extends Event<EventNetworkPacket> {
   private transient Packet packet;

   public void setPacket(Packet packet2) {
      this.packet = packet2;
   }

   public EventNetworkPacket(Packet packet3) {
      this.packet = packet3;
   }

   public Packet getPacket() {
      return this.packet;
   }
}
