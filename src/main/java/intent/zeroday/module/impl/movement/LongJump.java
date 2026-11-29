package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventEntity;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.SpeedUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Timer;

public final class LongJump extends Module {
   public transient BooleanSetting autoDisableSetting;
   private transient boolean enabled2;
   private transient double motionY;
   public static boolean hasThePlayer = false;
   private transient int onGround;
   public transient ModeSetting mineplexSetting;
   private transient float mode;
   transient int stageTicks;
   private transient int isCollidedVertically;
   public static float moveAngle;
   transient int stageTicks2;
   public transient float moveAngle2;
   public transient NumberSetting boostSetting;
   public static int thePlayer;
   private transient int stageTicks3;
   private transient double value;
   transient int stageTicks4;
   transient boolean enabled3;
   private transient double targetZ;
   private transient float fallDist;
   private transient boolean hasTargetY;
   public static boolean activeState;
   private transient boolean isCollidedHorizontally;

   public static final int getIndex() {
      return mc.thePlayer.isPotionActive(Potion.moveSpeed) ? mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1 : 0;
   }

   @Override
   public void onDisable() {
      Timer.timerSpeed = 1.0F;
      this.value = this.getDistance();
      this.targetZ = 0.0;
      thePlayer = 4;
      if (!this.mineplexSetting.getMode().contains("Mineplex") && mc.theWorld != null && mc.thePlayer.fallDistance < 2.0F) {
         mc.thePlayer.setSpeed((float)this.getDistance());
         this.resetState2();
      }

      if (this.mineplexSetting.getMode().equals("Hypixel")) {
         mc.thePlayer.setSpeed(0.0F);
         this.resetState2();
      }

      hasThePlayer = false;
      Timer.timerSpeed = 1.0F;
      updateDistance(0.2);
      this.resetState2();
   }

   public static final boolean canAcceptDistance(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public void onPacket(EventPacket eventPacket) {
      
      if (this.mineplexSetting.getMode().contains("Mineplex") && eventPacket.packet instanceof S08PacketPlayerPosLook) {
         this.toggle();
      }
   }

   public double getDistance() {
      double amountD = 0.2873;
      if (mc.thePlayer.isPotionActive(Potion.moveSpeed)) {
         int amplifier = mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
         amountD *= 1.0 + (4.0) * (amplifier + 1);
      }

      return amountD;
   }

   public void onEntity(EventEntity eventEntity) {
      if (this.mineplexSetting.getMode().contains("Mineplex")) {
         eventEntity.setCancelled(true);
         this.resetState2();
      }
   }

   private Boolean getBoolean() {
      return this.mineplexSetting.is("NCP");
   }

   double resolveDistance(int value) {
      double[] doubleValArr = new double[]{
         0.344035,
         0.269035,
         0.183034,
         0.10202,
         0.0235,
         (-0.008467),
         (-0.04015),
         (-0.0715),
         (-0.1045),
         (-0.1305),
         (-0.0192),
         (-0.09707)
      };
      double[] doubleValArr2 = new double[]{
         0.344035,
         0.2690575,
         0.183066,
         0.10215,
         0.02435,
         (-0.00847),
         (-0.04015),
         (-0.0715),
         (-0.145),
         (-0.1701),
         (-0.0192),
         (-0.1307)
      };
      value--;
      if (value >= 0 && value < doubleValArr.length) {
         return (mc.thePlayer.moveStrafing != 0.0F || mc.thePlayer.moveForward != 0.0F) && !mc.thePlayer.isCollidedHorizontally ? doubleValArr[value] : doubleValArr2[value];
      } else {
         return mc.thePlayer.motionY;
      }
   }

   public static final boolean canAcceptDistance2(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public static final void updateDistance(double amountD) {
      double moveForward = MovementInput.moveForward;
      double moveStrafe = MovementInput.moveStrafe;
      float yaw = mc.thePlayer.rotationYaw;
      if (moveForward == 0.0 && moveStrafe == 0.0) {
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionZ = 0.0;
      } else {
         if (moveForward != 0.0) {
            if (moveStrafe > 0.0) {
               yaw += moveForward > 0.0 ? -45 : 45;
            } else if (moveStrafe < 0.0) {
               yaw += moveForward > 0.0 ? 45 : -45;
            }

            moveStrafe = 0.0;
            if (moveForward > 0.0) {
               moveForward = 1.0;
            } else if (moveForward < 0.0) {
               moveForward = (-1.0);
            }
         }

         mc.thePlayer.motionX = moveForward * amountD * Math.cos(Math.toRadians(yaw + 90.0F)) + moveStrafe * amountD * Math.sin(Math.toRadians(yaw + 90.0F));
         mc.thePlayer.motionZ = moveForward * amountD * Math.sin(Math.toRadians(yaw + 90.0F)) - moveStrafe * amountD * Math.cos(Math.toRadians(yaw + 90.0F));
      }
   }

   @Override
   public void onEnable() {
      
      
      this.enabled2 = false;
      this.enabled3 = false;
      this.moveAngle2 = 0.0F;
      this.isCollidedVertically = 0;
      this.motionY = mc.thePlayer.motionY;
      this.onGround = 0;
      this.hasTargetY = mc.thePlayer.posY != (int)mc.thePlayer.posY;
      this.isCollidedHorizontally = mc.thePlayer.isCollidedHorizontally;
      this.stageTicks3 = 0;
      if (this.mineplexSetting.getMode().equals("Hypixel")) {
         if (KillAuraCubecraftUtil.isActive6()) {
            this.mode = 0.0F;
            thePlayer = 0;
            this.fallDist = 0.0F;
         } else {
            GuiZeroCustomUtil.handleString(
               "Security Exception", "Hypixel Bypasses may only be exhibited on Hypixel", 2000L, GuiZeroModeType.SECURITY
            );
         }
      }

      hasThePlayer = true;
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
      double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
      this.targetZ = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
   }

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      
      if (eventMotion.getState() == EventState.PRE) {
         if (this.mineplexSetting.getMode().contains("Mineplex")) {
            if (!mc.thePlayer.onGround && !Speed.canAcceptDistance(0.01) && this.onGround > 0) {
               this.onGround++;
               if (mc.thePlayer.isCollidedVertically) {
                  this.onGround = 0;
               }

               if (mc.thePlayer.isCollidedHorizontally && !this.isCollidedHorizontally) {
                  this.isCollidedHorizontally = !this.isCollidedHorizontally;
               }

               double amountD = this.hasTargetY ? 0.5 - this.onGround / 100 : 0.658 - this.onGround / 100;
               mc.thePlayer.motionX = 0.0;
               mc.thePlayer.motionZ = 0.0;
               this.motionY -= 0.04000000000001;
               if (this.onGround > 24) {
                  this.motionY -= 0.02;
               }

               if (this.onGround == 12) {
                  this.motionY = (-0.005);
               }

               if (amountD < 0.3) {
                  amountD = 0.3;
               }

               if (this.isCollidedHorizontally) {
                  amountD = 0.2873;
               }

               mc.thePlayer.motionY = this.motionY;
               updateDistance(amountD);
               this.resetState2();
            } else if (this.onGround > 0) {
               this.onGround = 0;
            }

            if (mc.thePlayer.onGround
               && Speed.canAcceptDistance(0.01)
               && mc.thePlayer.isCollidedVertically
               && (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F)
               && mc.thePlayer.isCollidedVertically
               && canAcceptDistance(0.001)
               && mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (0.01), mc.thePlayer.posZ)).getBlock()
                  == Blocks.air
               && mc.thePlayer.isCollidedVertically
               && canAcceptDistance(0.001)) {
               this.isCollidedVertically++;
               if (this.isCollidedVertically > 0 && this.isCollidedVertically < 4) {
                  mc.gameSettings.keyBindSneak.pressed = true;
               } else {
                  mc.gameSettings.keyBindSneak.pressed = false;
               }

               if (this.isCollidedVertically < 5) {
                  return;
               }

               this.isCollidedVertically = 0;
               double amountD2 = 0.0;
               this.isCollidedHorizontally = mc.thePlayer.isCollidedHorizontally;
               this.stageTicks3++;
               if (this.autoDisableSetting.isActive() && this.stageTicks3 > 1) {
                  this.toggle();
                  return;
               }

               mc.thePlayer.motionX *= amountD2;
               mc.thePlayer.motionZ *= amountD2;
               this.hasTargetY = mc.thePlayer.posY != (int)mc.thePlayer.posY;
               mc.thePlayer.motionY = 0.4299999;
               this.onGround = 1;
               this.motionY = mc.thePlayer.motionY;
               this.resetState2();
            }
         }

         if (this.mineplexSetting.is("Hypixel") && KillAuraCubecraftUtil.isActive5()) {
            float amountF = 0.7F + getIndex() * 0.45F;
            if (mc.thePlayer.fallDistance > 1.0F) {
               this.fallDist = 0.0F;
               this.toggle();
               return;
            }

            if (mc.thePlayer.isMoving() && mc.thePlayer.onGround) {
               if (this.autoDisableSetting.isEnabled() && this.fallDist > 0.0F) {
                  this.fallDist = 0.0F;
                  this.toggle();
                  return;
               }

               this.fallDist++;
               mc.thePlayer.motionX *= 1.21;
               mc.thePlayer.motionZ *= 1.21;
               mc.thePlayer.jump();
               thePlayer = 1;
               this.resetState2();
            }

            if (mc.thePlayer.onGround) {
               this.mode = 0.0F;
            } else {
               if (mc.thePlayer.isCollidedVertically) {
                  thePlayer = 0;
               }

               mc.thePlayer.motionX = mc.thePlayer.motionZ = 0.0;
               float amountF2 = 0.9F + getIndex() * 0.2F - this.mode / 25.0F;
               mc.thePlayer.jumpMovementFactor = amountF2 > 0.28F ? amountF2 : 0.28F;
               mc.thePlayer.motionY = this.resolveDistance(thePlayer);
               if (thePlayer > 0) {
                  thePlayer++;
               }

               this.mode += amountF;
               this.resetState2();
            }
         }
      }
   }

   public void onPlayerMove(EventPlayerMove eventPlayerMove) {
      
      
      this.setDisplayName(
         "LongJump \u00a77"
            + (
               !this.mineplexSetting.getMode().equals("NCP")
                  ? this.mineplexSetting.getMode()
                  : SpeedUtil.transformDistance3(this.boostSetting.getValue(), 1)
            )
      );
      if (!mc.thePlayer.onGround
         && mc.gameSettings.keyBindForward.isPressed()
         && mc.thePlayer.isCollidedVertically
         && mc.thePlayer.motionY == 0.0
         && this.autoDisableSetting.isEnabled()) {
         this.toggle();
      }

      if (mc.thePlayer.isCollidedHorizontally && this.autoDisableSetting.isEnabled()) {
         this.toggle();
      }

      if (!mc.thePlayer.onGround && this.enabled2 && !this.enabled3 && this.autoDisableSetting.isEnabled()) {
         this.enabled3 = true;
      }

      if (mc.thePlayer.onGround && this.enabled2 && this.autoDisableSetting.isEnabled() && this.enabled3) {
         this.toggle();
         this.enabled2 = false;
         this.enabled3 = false;
      }

      if (this.mineplexSetting.getMode().equals("NCP")) {
         if (mc.thePlayer.moveStrafing == 0.0F && mc.thePlayer.moveForward == 0.0F) {
            thePlayer = 1;
         }

         if (SpeedUtil.transformDistance3(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance3(0.93, 3)) {
            mc.thePlayer.motionY -= 0.01;
            eventPlayerMove.y -= 0.01;
            this.resetState2();
         }

         if (thePlayer == 1
            && (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F)
            && mc.thePlayer.onGround
            && mc.thePlayer.isCollidedVertically
            && mc.thePlayer.motionY < 0.0) {
            thePlayer = 2;
            this.value = this.boostSetting.getValue() * (0.2873) - (0.01);
         } else if (thePlayer == 2) {
            thePlayer = 3;
            mc.thePlayer.motionY = 0.41764345;
            eventPlayerMove.y = 0.41764345;
            this.value *= 2.149802;
            this.resetState2();
            if (this.autoDisableSetting.isEnabled()) {
               this.enabled2 = true;
            }
         } else if (thePlayer == 3) {
            thePlayer = 4;
            double amountD = (0.66) * (this.targetZ - (0.2873));
            this.value = this.targetZ - amountD;
         } else {
            if (mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0)).size()
                  > 0
               || mc.thePlayer.isCollidedVertically) {
               thePlayer = 1;
            }

            this.value = this.targetZ - this.targetZ / (159.0);
         }

         this.value = Math.max(this.value, 0.2873);
         float moveForward = MovementInput.moveForward;
         float moveStrafe = MovementInput.moveStrafe;
         float yaw = mc.thePlayer.rotationYaw;
         if (moveForward == 0.0F && moveStrafe == 0.0F) {
            eventPlayerMove.x = 0.0;
            eventPlayerMove.z = 0.0;
         } else if (moveForward != 0.0F) {
            if (moveStrafe >= 1.0F) {
               yaw += moveForward > 0.0F ? -45 : 45;
               moveStrafe = 0.0F;
            } else if (moveStrafe <= -1.0F) {
               yaw += moveForward > 0.0F ? 45 : -45;
               moveStrafe = 0.0F;
            }

            if (moveForward > 0.0F) {
               moveForward = 1.0F;
            } else if (moveForward < 0.0F) {
               moveForward = -1.0F;
            }
         }

         double cosVal = Math.cos(Math.toRadians(yaw + 90.0F));
         double sinVal = Math.sin(Math.toRadians(yaw + 90.0F));
         eventPlayerMove.x = moveForward * this.value * cosVal + moveStrafe * this.value * sinVal;
         eventPlayerMove.z = moveForward * this.value * sinVal - moveStrafe * this.value * cosVal;
         this.resetState2();
      }
   }

   public LongJump() {
      super("LongJump", "Jump far distances.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.mineplexSetting = new ModeSetting("Mode", this, "NCP", "Hypixel", "Mineplex");
      this.boostSetting = new NumberSetting("Boost", 2.3, 1.0, 6.0, 0.1, this, this::getBoolean);
      this.autoDisableSetting = new BooleanSetting("AutoDisable", false, this);
      this.enabled3 = false;
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.NCP, Module$StateType.GWEN);
      this.updateState13();
   }
}
