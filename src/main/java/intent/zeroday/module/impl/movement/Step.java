package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventEntityMoveEntity;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.Criticals;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import net.minecraft.block.BlockAir;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Timer;

public final class Step extends Module {
   public transient NumberSetting heightSetting;
   private transient int isCollidedHorizontally;
   public static boolean activeState;
   public static boolean hasThePlayer;
   private transient double targetY;
   public transient ModeSetting blockncpModeSetting;

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (this.blockncpModeSetting.getMode().equals("Old")) {
            this.sendPacketUpdate();
            this.setDisplayName("Step \u00a77Old");
         }

         if (this.blockncpModeSetting.getMode().equals("Legit")) {
            this.updateState2();
            this.setDisplayName("Step \u00a77Legit");
         }

         if (this.blockncpModeSetting.getMode().equals("Spider")) {
            this.setDisplayName("Step \u00a77Spider");
         }

         if (this.blockncpModeSetting.getMode().equals("2BlockNCP")) {
            this.setDisplayName("Step \u00a772BlockNCP");
         }
      }
   }

   public void onEntityMoveEntity(EventEntityMoveEntity eventEntityMoveEntity) {
      
      
      if (this.blockncpModeSetting.getMode().equals("Spider")) {
         if (eventEntityMoveEntity.getEntity() != mc.thePlayer) {
            return;
         }

         if (KillAura.hasAnimationTimer6 && KillAura.hasEntityLivingBase2 && Criticals.activeState) {
            return;
         }

         if (eventEntityMoveEntity.getState() == EventState.PRE) {
            this.targetY = mc.thePlayer.posY;
            if (this.isActive()) {
               eventEntityMoveEntity.setStepHeight(KillAuraCubecraftUtil.isActive5() ? 1.0F : 1.5F);
            }
         } else {
            if (eventEntityMoveEntity.getStepHeight() != (KillAuraCubecraftUtil.isActive5() ? 1.0F : 1.5F)) {
               return;
            }

            double amountD = mc.thePlayer.boundingBox.minY - this.targetY;
            if (amountD > 0.6) {
               double[] doubleValArr = new double[]{
                  0.42000005,
                  amountD < 1.0 && amountD > 0.8 ? 0.73 : 0.75,
                  1.0,
                  1.160003,
                  1.23002,
                  1.1550505
               };
               double[] doubleValArr2 = doubleValArr;
               int value = 0;
               mc.thePlayer.onGround = false;

               for (hasThePlayer = true; value < (amountD > 1.0 ? doubleValArr2.length : 2); value++) {
                  mc.getNetHandler()
                     .getNetworkManager()
                     .processPacket2(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + doubleValArr2[value], mc.thePlayer.posZ, false));
               }

               this.resetState2();
               Timer.timerSpeed = amountD > 1.0 ? 0.155F : 0.365F;
            }
         }
      }
   }

   private boolean isActive() {
      return mc.thePlayer.isCollidedVertically && mc.thePlayer.onGround && mc.thePlayer.motionY < 0.0 && !mc.thePlayer.movementInput.jump;
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      if (this.blockncpModeSetting.getMode().equals("Spider") && hasThePlayer) {
         Timer.timerSpeed = 1.0F;
         hasThePlayer = false;
         if (mc.thePlayer != null) {
            mc.thePlayer.onGround = true;
         }
      }
   }

   public Step() {
      super("Step", "Automatically quickly walk up the side of blocks.", 21, -16731141, Category.MOVEMENT);
      
      
      
      this.blockncpModeSetting = new ModeSetting("Mode", this, "Old", "Legit", "Spider", "2BlockNCP");
      this.heightSetting = new NumberSetting("Height", 1.5, 1.0, 10.0, 0.5, this, this::getBoolean);
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.NCP, Module$StateType.GWEN, Module$StateType.CUBECRAFT);
      this.updateState13();
   }

   private Boolean getBoolean() {
      return this.blockncpModeSetting.is("Old");
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public void updateState2() {
      if (mc.thePlayer == null || mc.theWorld == null) {
         return;
      }
      if (mc.thePlayer.isCollidedHorizontally
         && mc.thePlayer.onGround
         && mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY + (0.2), mc.thePlayer.posX)).getBlock() instanceof BlockAir
         )
       {
         mc.thePlayer.jump();
         this.resetState2();
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void sendPacketUpdate() {
      if (mc.thePlayer == null) {
         return;
      }
      if (mc.thePlayer.isCollidedHorizontally && mc.thePlayer.onGround) {
         mc.thePlayer
            .sendQueue
            .addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + (0.42), mc.thePlayer.posZ, mc.thePlayer.onGround));
         mc.thePlayer
            .sendQueue
            .addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + (0.75), mc.thePlayer.posZ, mc.thePlayer.onGround));
         mc.thePlayer.stepHeight = (float)this.heightSetting.getValue();
         this.resetState2();
      } else {
         mc.thePlayer.stepHeight = 0.5F;
      }
   }

   public void sendDistance(double amountD) {
      
      
      mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + amountD, mc.thePlayer.posZ, true));
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft2) {
      if (mc.thePlayer == null || mc.theWorld == null) {
         return;
      }
      if (this.blockncpModeSetting.getMode().equals("2BlockNCP")) {
         double amountD = MovementInput.moveForward * (0.3) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
            + MovementInput.moveStrafe * (0.3) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F));
         double yawDelta = MovementInput.moveForward * (0.3) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
            - MovementInput.moveStrafe * (0.3) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F));
         boolean empty = mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(amountD, 2.1, yawDelta)).isEmpty();
         boolean empty2 = mc.theWorld
            .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(amountD, 2.01, yawDelta))
            .isEmpty();
         boolean enabled = !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(amountD, 1.6, yawDelta)).isEmpty();
         boolean condition = !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(amountD, 1.4, yawDelta)).isEmpty()
            && !enabled;
         if (empty && mc.thePlayer.onGround && !mc.thePlayer.isOnLadder()) {
            if (mc.thePlayer.isCollidedHorizontally) {
               this.isCollidedHorizontally++;
            }

            double[] doubleValArr3;
            if (enabled) {
               double[] doubleValArr4 = new double[]{
                  0.4, 0.75, 0.5, 0.41, 0.83, 1.16, 1.4100000000000001, 1.5700000000000003, 1.58, 0.0
               };
               doubleValArr3 = doubleValArr4;
               doubleValArr4[9] = 1.42;
            } else if (condition) {
               double[] doubleValArr5 = new double[]{0.4, 0.75, 0.5, 0.41, 0.83, 1.1600000000000001, 0.0};
               doubleValArr3 = doubleValArr5;
               doubleValArr5[6] = 1.4100000000000001;
            } else {
               double[] doubleValArr6 = new double[]{0.42, 0.0};
               doubleValArr3 = doubleValArr6;
               doubleValArr6[1] = 0.75;
            }

            double[] doubleValArr7 = doubleValArr3;
            if (this.isCollidedHorizontally > (enabled ? 7 : (condition ? 5 : 1))) {
               for (double amountD2 : doubleValArr7) {
                  mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + amountD2, mc.thePlayer.posZ, true));
               }

               mc.thePlayer.setPosition(mc.thePlayer.posX, mc.thePlayer.posY + doubleValArr7[doubleValArr7.length - 1], mc.thePlayer.posZ);
               this.resetState2();
               if (!empty2) {
                  mc.thePlayer.motionY = 0.3;
                  this.resetState2();
               }

               this.isCollidedHorizontally = 0;
            }
         }
      }
   }
}
