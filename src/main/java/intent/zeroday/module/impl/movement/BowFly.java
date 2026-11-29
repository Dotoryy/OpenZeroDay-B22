package intent.zeroday.module.impl.movement;

import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.util.TimerUtil;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.Timer;

public final class BowFly extends Module {
   public static boolean activeState = false;
   private transient TimerUtil flyinslomowithabowandarrowsTimerUtil;

   @Override
   public void onEnable() {
      activeState = true;
      Timer.timerSpeed = 0.1F;
   }

   public void onPacket(EventPacket eventPacket) {
      if (eventPacket.getPacket() instanceof S12PacketEntityVelocity) {
         S12PacketEntityVelocity s12PacketEntityVelocity = (S12PacketEntityVelocity)eventPacket.getPacket();
         if (mc.theWorld.getEntityByID(s12PacketEntityVelocity.getEntityID()) == mc.thePlayer) {
            s12PacketEntityVelocity.motionX = 0;
            s12PacketEntityVelocity.motionZ = 0;
            this.resetState2();
         }
      }
   }

   @Override
   public void onDisable() {
      
      Timer.timerSpeed = 1.0F;
      activeState = false;
      super.onDisable();
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         Timer.timerSpeed = 0.1F;
         if (this.flyinslomowithabowandarrowsTimerUtil.hasTimeElapsed(2000L, true)) {
            mc.thePlayer.swingItem();
            mc.gameSettings.keyBindUseItem.pressed = false;
            this.resetState2();
         } else {
            mc.gameSettings.keyBindUseItem.pressed = true;
            this.resetState2();
         }
      }
   }

   public BowFly() {
      super("BowFly", "Fly in slomo with a bow and arrows.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.flyinslomowithabowandarrowsTimerUtil = new TimerUtil();
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.AAC);
      this.updateState13();
   }
}
