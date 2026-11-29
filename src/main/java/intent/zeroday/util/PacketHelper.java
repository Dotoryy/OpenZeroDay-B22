package intent.zeroday.util;
import baritone.api.event.BaritoneEventState;


import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;

public final class PacketHelper {
   private transient Packet packet;
   private transient NetworkManager networkManager;
   private transient BaritoneEventState baritoneEventState;

   public final Packet getPacket() {
      return this.packet;
   }

   public final NetworkManager getNetworkManager() {
      return this.networkManager;
   }

   public PacketHelper(NetworkManager networkManager2, BaritoneEventState baritoneEventState, Packet packet2) {
      this.networkManager = networkManager2;
      this.baritoneEventState = baritoneEventState;
      this.packet = packet2;
   }

   public final BaritoneEventState getBaritoneEventState() {
      return this.baritoneEventState;
   }

   public final <T extends Packet> T getPacket2() {
      return (T)this.packet;
   }
}
