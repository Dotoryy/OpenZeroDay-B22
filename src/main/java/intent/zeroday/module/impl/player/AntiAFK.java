package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.ChestStealEntityHelper;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public final class AntiAFK extends Module {
   public transient BooleanSetting rotateSetting;
   public transient float targetPitch;
   public transient float targetYaw;
   public transient TimerUtil timerUtil;
   public transient boolean active;
   public transient float factor;
   public transient TimerUtil timerUtil2;
   public transient Vec3 vec3;
   public transient BooleanSetting changeSlotSetting;
   public transient BooleanSetting jumpSetting;
   public transient TimerUtil timerUtil3;
   public transient TimerUtil timerUtil4;
   public transient BooleanSetting walkSetting;
   public transient BooleanSetting sneakSetting;
   public transient boolean active2;
   public transient boolean enabled2;
   public transient TimerUtil keepsyoufromgettingkickedfromserverswhenAFKTimerUtil;
   public transient NumberSetting maxRadiusSetting;
   public transient boolean active3;
   public static boolean activeState = false;

   static final double transformDistance(double posX, double posY, double posZ) {
      double amountD = posZ - posY;
      double amountD2 = posX - posY;
      return amountD2 - Math.floor(amountD2 / amountD) * amountD + posY;
   }

   public static final void handleBlockPos(BlockPos pos, boolean enabled) {
      
      
      float[] floatValArr = resolveAngleArray(pos, enabled);
      mc.thePlayer.rotationYaw = (float)transformDistance(-floatValArr[0] + (new Random().nextFloat() * 2.0F - 1.0F), (-180.0), 180.0);
      mc.thePlayer.rotationPitch = (float)transformDistance(floatValArr[1] + (new Random().nextFloat() * 2.0F - 1.0F), (-180.0), 180.0);
   }

   @Override
   public void onDisable() {
      activeState = false;
   }


   public void updateState2() {
      float[] floatValArr2 = this.resolveAngleArray2(
         new Vec3(
            this.vec3.xCoord + (0.5),
            this.vec3.yCoord + (0.5),
            this.vec3.zCoord + (0.5)
         )
      );
      double amountD = Math.sin(floatValArr2[0] * (float) Math.PI / 180.0F) * (0.1);
      double amountD2 = Math.cos(floatValArr2[0] * (float) Math.PI / 180.0F) * (0.1);
      mc.thePlayer.motionX -= amountD;
      mc.thePlayer.motionZ += amountD2;
      if (mc.thePlayer.onGround && mc.thePlayer.isCollidedHorizontally) {
         mc.thePlayer.jump();
      }
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (this.vec3 == null) {
            this.toggle();
         } else {
            if (this.keepsyoufromgettingkickedfromserverswhenAFKTimerUtil.hasTimeElapsed((long)resolveAngle(500.0, 5000.0), true) && this.rotateSetting.isEnabled() && !this.enabled2) {
               this.enabled2 = true;
               this.targetYaw = (float)transformDistance(mc.thePlayer.rotationYaw + 40.0F * resolveAngle((-1.0), 1.0), (-180.0), 180.0);
               this.targetPitch = (float)transformDistance(
                  mc.thePlayer.rotationPitch + 40.0F * resolveAngle((-1.0), 1.0), (-90.0), 90.0
               );
               this.factor = resolveAngle(3.0, 8.0);
            }

            if (this.timerUtil4.hasTimeElapsed((long)resolveAngle(5000.0, 50000.0), true) && this.changeSlotSetting.isEnabled()) {
               mc.thePlayer.inventory.currentItem = (int)resolveAngle(0.0, 8.0);
               this.resetState2();
            }

            if (this.timerUtil3.hasTimeElapsed((long)resolveAngle(5000.0, 30000.0), true)
               && this.jumpSetting.isEnabled()
               && mc.thePlayer.onGround
               && mc.thePlayer.getDistance(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord)
                  <= this.maxRadiusSetting.getValue()) {
               mc.thePlayer.jump();
               this.resetState2();
            }

            if (mc.gameSettings.keyBindSneak.pressed
               ? this.timerUtil.hasTimeElapsed((long)resolveAngle(1000.0, 5000.0), true)
               : this.timerUtil.hasTimeElapsed((long)resolveAngle(5000.0, 50000.0), true) && this.sneakSetting.isEnabled()) {
               mc.gameSettings.keyBindSneak.pressed = !mc.gameSettings.keyBindSneak.pressed;
               this.resetState2();
            }

            if (mc.thePlayer.getDistance(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord)
                  > this.maxRadiusSetting.getValue()
               && !mc.thePlayer.isSneaking()) {
               this.updateState2();
               this.resetState2();
            } else if (this.timerUtil2.hasTimeElapsed((long)resolveAngle(5000.0, 20000.0), true) && this.walkSetting.isEnabled()) {
               mc.thePlayer.setSpeed(0.26F);
               this.resetState2();
            }

            if (this.enabled2 && this.rotateSetting.isEnabled()) {
               mc.thePlayer.rotationYaw = mc.thePlayer.rotationYaw + (this.targetYaw - mc.thePlayer.rotationYaw) / this.factor;
               mc.thePlayer.rotationPitch = mc.thePlayer.rotationPitch
                  + (this.targetPitch - mc.thePlayer.rotationPitch) / this.factor;
               this.resetState2();
               if ((int)this.targetPitch == (int)mc.thePlayer.rotationPitch && (int)this.targetYaw == (int)mc.thePlayer.rotationYaw) {
                  this.enabled2 = false;
               }
            }
         }
      }
   }

   public AntiAFK() {
      super("AntiAFK", "Keeps you from getting kicked from servers when AFK.", 0, -16640, Category.PLAYER);
      
      
      
      this.keepsyoufromgettingkickedfromserverswhenAFKTimerUtil = new TimerUtil();
      this.timerUtil3 = new TimerUtil();
      this.timerUtil = new TimerUtil();
      this.timerUtil4 = new TimerUtil();
      this.timerUtil2 = new TimerUtil();
      this.maxRadiusSetting = new NumberSetting("Max Radius", 4.0, 1.0, 10.0, 0.5, this);
      this.walkSetting = new BooleanSetting("Walk", true, this);
      this.rotateSetting = new BooleanSetting("Rotate", true, this);
      this.jumpSetting = new BooleanSetting("Jump", true, this);
      this.sneakSetting = new BooleanSetting("Sneak", true, this);
      this.changeSlotSetting = new BooleanSetting("Change Slot", true, this);
      this.updateState13();
   }

   public static final float[] resolveAngleArray(BlockPos pos2, boolean enabled) {
      
      
      return ChestStealEntityHelper.resolveAngleArray2(pos2.getX(), pos2.getY(), pos2.getZ(), enabled ? 2 : 0, null);
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.enabled2 = false;
      this.vec3 = mc.thePlayer.getPositionVector();
   }

   public static final float resolveAngle(double amountD, double amountD2) {
      return (float)(Math.random() * (amountD - amountD2) + amountD2);
   }

   public float[] resolveAngleArray2(Vec3 vec) {
      double deltaX = Minecraft.getMinecraft().thePlayer.posX - vec.xCoord;
      double deltaY = Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight() - vec.yCoord;
      double deltaZ = Minecraft.getMinecraft().thePlayer.posZ - vec.zCoord;
      double angleRad = Math.atan2(deltaZ, deltaX);
      double angleRad2 = Math.atan2(deltaY, Math.sqrt(Math.pow(deltaX, 2.0) + Math.pow(deltaZ, 2.0)));
      return new float[]{(float)Math.toDegrees(angleRad) + 90.0F, (float)Math.toDegrees(angleRad2)};
   }
}
