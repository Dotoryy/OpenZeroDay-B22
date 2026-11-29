package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public final class NoRotate extends Module {
   public static boolean activeState;
   public static boolean activeState2 = false;

   public void onPacket(EventPacket eventPacket) {
      Packet packet = eventPacket.getPacket();
         if (packet instanceof S08PacketPlayerPosLook) {
            S08PacketPlayerPosLook s08PacketPlayerPosLook = (S08PacketPlayerPosLook)eventPacket.getPacket();
            EntityPlayerSP player = mc.thePlayer;
            if (player != null) {
               float yawDelta;
               int value = (yawDelta = mc.thePlayer.rotationYaw - -180.0F) == 0.0F ? 0 : (yawDelta < 0.0F ? -1 : 1);
               if (((value) != 0) && mc.thePlayer.rotationPitch != 0.0F) {
                  s08PacketPlayerPosLook.yaw = mc.thePlayer.rotationYaw;
                  s08PacketPlayerPosLook.pitch = mc.thePlayer.rotationPitch;
                  this.resetState2();
               }
            }
         }
   }

   @Override
   public void onDisable() {
      activeState2 = false;
   }

   @Override
   public void onEnable() {
      activeState2 = true;
   }

   public NoRotate() {
      super("NoRotate", "Don't allow servers to control your head's rotation.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP);
      this.updateState13();
   }
}
