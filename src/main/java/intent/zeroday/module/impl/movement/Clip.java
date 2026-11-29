package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventBlockCollisionEvent;
import intent.zeroday.event.impl.EventPushOutOf;
import intent.zeroday.event.impl.EventPlayerLivingUtil;
import intent.zeroday.event.impl.EventPlayerIsEntity;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;

public final class Clip extends Module {
   transient boolean bindableVclipField;
   private transient TimerUtil timerUtil;
   public transient NumberSetting horizontalSetting;
   public transient BooleanSetting hReverseSetting;
   public static boolean hasTimerUtil = false;
   public transient NumberSetting verticalSetting;
   public transient BooleanSetting vReverseSetting;

   public void onPlayerLivingUtil(EventPlayerLivingUtil eventPlayerLivingUtil) {
      if (this.timerUtil.hasTimeElapsed(100L, false)) {
         EventBus.unregister(this);
      }
   }

   public Clip() {
      super("Clip", "Bindable VClip/HClip.", 0, -16640, Category.MOVEMENT);
      
      
      
      this.bindableVclipField = true;
      this.timerUtil = new TimerUtil();
      this.horizontalSetting = new NumberSetting("Horizontal", 0.0, 0.0, 20.0, 1.0, this);
      this.verticalSetting = new NumberSetting("Vertical", 4.0, 0.0, 20.0, 1.0, this);
      this.hReverseSetting = new BooleanSetting("H-Reverse", false, this);
      this.vReverseSetting = new BooleanSetting("V-Reverse", false, this);
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      hasTimerUtil = false;
   }

   public void onBlockCollision(EventBlockCollisionEvent eventBlockCollisionEvent) {
      if (eventBlockCollisionEvent.getAxisAlignedBB() != null && eventBlockCollisionEvent.getAxisAlignedBB().maxY > Minecraft.getMinecraft().thePlayer.boundingBox.minY) {
         eventBlockCollisionEvent.setAxisAlignedBB((AxisAlignedBB)null);
         this.resetState2();
      }
   }

   @Override
   public void onEnable() {
      
      this.timerUtil.reset();
      
      hasTimerUtil = true;
      this.bindableVclipField = mc.thePlayer.onGround;
      EntityPlayerSP player = mc.thePlayer;
         AxisAlignedBB box = mc.thePlayer.getEntityBoundingBox();
         double amountD = 0.0;
         Clip clip = this;
         double amountD2 = amountD;
         AxisAlignedBB box2 = box;
         EntityPlayerSP player2 = player;
         player2.setEntityBoundingBox(
            box2.offset(amountD2, clip.vReverseSetting.isEnabled() ? -this.verticalSetting.getValue() : this.verticalSetting.getValue(), 0.0)
         );
         double yaw = Minecraft.getMinecraft().thePlayer.rotationYaw;
         EntityPlayerSP player3 = mc.thePlayer;
         box = mc.thePlayer.getEntityBoundingBox();
         Clip clip2 = this;
         AxisAlignedBB box3 = box;
         EntityPlayerSP player4 = player3;
         amountD = (clip2.hReverseSetting.isEnabled() ? -this.horizontalSetting.getValue() : this.horizontalSetting.getValue())
            * Math.cos(Math.toRadians(yaw + (90.0)));
         double amountD3 = 0.0;
         Clip clip3 = this;
         double amountD4 = amountD3;
         double amountD5 = amountD;
         AxisAlignedBB box4 = box3;
         EntityPlayerSP player5 = player4;
         player5.setEntityBoundingBox(
            box4.offset(
               amountD5,
               amountD4,
               (clip3.hReverseSetting.isEnabled() ? -this.horizontalSetting.getValue() : this.horizontalSetting.getValue())
                  * Math.sin(Math.toRadians(yaw + (90.0)))
            )
         );
         this.resetState2();
         this.toggle();
   }

   public void onPlayerIsEntity(EventPlayerIsEntity eventPlayerIsEntity) {
      eventPlayerIsEntity.setCancelled(true);
      this.resetState2();
   }

   public void onPushOutOf(EventPushOutOf eventPushOutOf) {
      eventPushOutOf.setCancelled(true);
      this.resetState2();
   }
}
