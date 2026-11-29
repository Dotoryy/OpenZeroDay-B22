package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;

public final class Ghost extends Module {
   public static boolean activeState;
   transient boolean hasThePlayer;

   @Override
   public void onDisable() {
      activeState = false;
      mc.thePlayer.respawnPlayer();
      this.hasThePlayer = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public Ghost() {
      super("Ghost", "Be a ghost when you die.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.entries3 = Arrays.asList(Module$StateType.NCP);
      this.updateState13();
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      if (eventNetworkPacket.eventState != EventState.POST) {
         boolean hasThePlayer = this.hasThePlayer;
         if (!this.hasThePlayer) {
               return;
            }

            hasThePlayer = eventNetworkPacket.getPacket() instanceof C03PacketPlayer;

         if (hasThePlayer) {
            eventNetworkPacket.setCancelled(true);
            this.resetState2();
         }
      }
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      
      
      
      Minecraft mcClient = mc;
         if (mcClient.theWorld != null && mc.thePlayer != null) {
            EntityPlayerSP player = mc.thePlayer;
            if (player.getHealth() == 0.0F) {
               mc.thePlayer.setHealth(20.0F);
               mc.thePlayer.isDead = false;
               this.hasThePlayer = true;
               mc.displayGuiScreen(null);
               mc.thePlayer.setPositionAndUpdate(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
               this.resetState2();
            }
         }
   }
}
