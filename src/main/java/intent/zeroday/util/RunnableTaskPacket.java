package intent.zeroday.util;

import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;

public final class RunnableTaskPacket implements Runnable {
   private transient Packet packet;
   private transient INetHandler iNetHandler;

   @Override
   public void run() {
      
      
      PacketUtilHelper.renderPacket(this.packet);
      this.packet.processPacket(this.iNetHandler);
   }

   public RunnableTaskPacket(Packet packet2, INetHandler iNetHandler2) {
      this.packet = packet2;
      this.iNetHandler = iNetHandler2;
      
   }
}
