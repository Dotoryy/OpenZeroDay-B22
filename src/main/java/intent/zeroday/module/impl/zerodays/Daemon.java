package intent.zeroday.module.impl.zerodays;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.movement.Fly;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;

public final class Daemon extends Module {
   public static boolean activeState;
   transient List<Packet<?>> daemonList;
   
   public static boolean hasEventState;
   public transient boolean hasEventState2;

   

   public void onMotion(EventMotion eventMotion) {
      
      if (eventMotion.isPre() && KillAuraCubecraftUtil.isActive5() && ZeroDayClient.computeObjectFromClass(Fly.class).isActive6() && mc.thePlayer.ticksExisted % 1 == 0) {
         eventMotion.setPosY(eventMotion.getPosY() + (1.54836584E-7));
         this.resetState2();
      }
   }

   @Override
   public void onEnable() {
      hasEventState = true;
   }

   

   @Override
   public void onDisable() {
      hasEventState = false;
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      
      
      hasEventState = true;
      if (eventNetworkPacket.eventState == EventState.PRE && KillAuraCubecraftUtil.isActive5() && this.hasEventState2 && !Fly.hasCapabilities) {
         this.hasEventState2 = false;

         for (Packet packet : this.daemonList) {
            mc.thePlayer.sendQueue.addToSendQueueSilent(packet);
         }

         this.resetState2();
         this.daemonList.clear();
      }

      if (eventNetworkPacket.eventState == EventState.POST) {
      }

      hasEventState = true;
      if (eventNetworkPacket.getPacket() instanceof C0FPacketConfirmTransaction) {
         C0FPacketConfirmTransaction c0FPacketConfirmTransact = (C0FPacketConfirmTransaction)eventNetworkPacket.getPacket();
         mc.getNetHandler().addToSendQueueSilent(new C0FPacketConfirmTransaction(Integer.MAX_VALUE, c0FPacketConfirmTransact.getUid(), false));
         eventNetworkPacket.setCancelled(true);
         this.resetState2();
      }

      if (eventNetworkPacket.getPacket() instanceof C00PacketKeepAlive) {
         mc.getNetHandler().addToSendQueueSilent(new C00PacketKeepAlive(Integer.MIN_VALUE + new Random().nextInt(100)));
         eventNetworkPacket.setCancelled(true);
         this.resetState2();
      }
   }

   public Daemon() {
      super("Daemon", "", 0, -1113857, Category.ZERODAYS);
      
      
      
      this.daemonList = new ArrayList<>();
      this.updateState13();
   }
}
