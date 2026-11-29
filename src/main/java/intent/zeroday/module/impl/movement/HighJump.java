package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventEntity;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class HighJump extends Module {
   private transient TimerUtil timerUtil;
   public transient NumberSetting motionMultiplierSetting;
   public transient float targetY;
   transient int air;
   public transient ModeSetting hypixelSetting;
   public static boolean activeState = false;
   transient int timerUtil2;
   public transient BooleanSetting fastSetting;
   transient boolean active;
   public transient boolean jumpalothigherthannormalField;
   public transient boolean hasTimerUtil;
   public transient boolean hasTimerUtil2;

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      
      if (this.hypixelSetting.getMode().equals("Hypixel") && KillAuraCubecraftUtil.isActive5()) {
         this.setDisplayName("HighJump \u00a77Hypixel");
         if (mc.thePlayer.onGround) {
            this.targetY = (float)mc.thePlayer.posY;
         }

         if (this.hypixelSetting.getMode().equals("Hypixel")) {
            this.setDisplayName("HighJump \u00a77Hypixel");
            if (this.targetY - mc.thePlayer.posY >= 2.0) {
               mc.thePlayer.motionY = (-6.0);
               this.resetState2();
            }

            if (this.targetY - mc.thePlayer.posY > 24.0) {
               mc.thePlayer.motionY = (3.5) * this.motionMultiplierSetting.getValue();
               this.targetY = (float)mc.thePlayer.posY;
               this.jumpalothigherthannormalField = true;
               this.toggle();
            }

            if ((!(mc.thePlayer.motionY > 0.3) || !mc.thePlayer.isMoving() || mc.thePlayer.onGround)
               && (
                  !(this.targetY - mc.thePlayer.posY < (-5.0))
                     || !(mc.thePlayer.motionY < 0.3)
                     || !mc.thePlayer.isMoving()
                     || mc.thePlayer.onGround
               )
               && mc.thePlayer.motionY < 4.9) {
               mc.thePlayer.isMoving();
            }
         }
      }

      if (this.hypixelSetting.getMode().equals("Mineplex")) {
         this.setDisplayName("HighJump \u00a77Mineplex");
         if (eventMotion.getState() == EventState.PRE) {
            if (mc.thePlayer.onGround && mc.thePlayer.lastTickPosY > mc.thePlayer.posY) {
               this.toggle();
            }

            if (mc.thePlayer.isCollidedVertically && LongJump.canAcceptDistance(0.001)) {
               if (this.hasTimerUtil2 && this.fastSetting.isEnabled()) {
                  Timer.timerSpeed = 1.5F;
                  this.timerUtil.reset();
               }

               this.timerUtil2 = 1;
               if (mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (0.01), mc.thePlayer.posZ)).getBlock()
                     == Blocks.air
                  && mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (6.0), mc.thePlayer.posZ)).getBlock()
                     == Blocks.air) {
                  this.air++;
                  if (this.air > 3) {
                     double amountD = 0.42;
                     mc.thePlayer.setSprinting(false);
                     mc.thePlayer.setSneaking(false);
                     mc.thePlayer.setSpeed(0.0F);
                     mc.thePlayer
                        .sendQueue
                        .addToSendQueue(
                           new C04PacketPlayerPosition(
                              mc.thePlayer.posX + -(Math.sin(mc.thePlayer.getDirection()) * amountD),
                              mc.thePlayer.posY - (6.0),
                              mc.thePlayer.posZ + Math.cos(mc.thePlayer.getDirection()) * amountD,
                              false
                           )
                        );
                     mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ, true));
                     mc.thePlayer.motionY = (3.0) * this.motionMultiplierSetting.getValue();
                     mc.thePlayer.setSprinting(true);
                     mc.thePlayer.fallDistance = 0.0F;
                     this.resetState2();
                  }
               }
            } else if (mc.thePlayer.motionY > (-1.0)) {
               mc.thePlayer.setSpeed(0.4F);
               this.resetState2();
            }
         }
      }
   }

   private Boolean getBoolean() {
      return this.hypixelSetting.is("Mineplex");
   }

   public static final float resolveAngle(Entity entity2) {
      
      
      if (mc.thePlayer.isCollidedVertically) {
         return 0.0F;
      }

      for (float deltaY = (float)entity2.posY - 3.0F; deltaY > 0.0F; deltaY--) {
         int[] intValArr = new int[]{53, 67, 108, 109, 114, 128, 134, 135, 136, 156, 163, 164, 180};
         int[] intValArr2 = new int[]{
            6,
            27,
            28,
            30,
            31,
            32,
            37,
            38,
            39,
            40,
            50,
            51,
            55,
            59,
            63,
            65,
            66,
            68,
            69,
            70,
            72,
            75,
            76,
            77,
            83,
            92,
            93,
            94,
            104,
            105,
            106,
            115,
            119,
            131,
            132,
            143,
            147,
            148,
            149,
            150,
            157,
            171,
            175,
            176,
            177
         };
         Block block2 = mc.theWorld.getBlockState(new BlockPos(entity2.posX, deltaY - 1.0F, entity2.posZ)).getBlock();
         if (!(block2 instanceof BlockAir)) {
            if (Block.getIdFromBlock(block2) != 44 && Block.getIdFromBlock(block2) != 126) {
               for (int value : intValArr) {
                  if (Block.getIdFromBlock(block2) == value) {
                     return (float)(entity2.posY - deltaY - (1.0)) < 0.0F ? 0.0F : (float)(entity2.posY - deltaY - (1.0));
                  }
               }

               for (int value2 : intValArr2) {
                  if (Block.getIdFromBlock(block2) == value2) {
                     return (float)(entity2.posY - deltaY) < 0.0F ? 0.0F : (float)(entity2.posY - deltaY);
                  }
               }

               return (float)(entity2.posY - deltaY + block2.getBlockBoundsMaxY() - (1.0));
            }

            return (float)(entity2.posY - deltaY - (0.5)) < 0.0F ? 0.0F : (float)(entity2.posY - deltaY - (0.5));
         }
      }

      return 0.0F;
   }

   public void onEntity(EventEntity eventEntity) {
      if (this.hypixelSetting.getMode().equals("Mineplex")) {
         eventEntity.setCancelled(true);
         this.resetState2();
      }
   }

   public void onPacket(EventPacket eventPacket) {
   }

   public HighJump() {
      super("HighJump", "Jump a lot higher than normal.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.jumpalothigherthannormalField = false;
      this.timerUtil = new TimerUtil();
      this.hypixelSetting = new ModeSetting("Mode", this, "OldAAC", "Mineplex", "Hypixel");
      this.fastSetting = new BooleanSetting("Fast", true, this, this::getBoolean);
      this.motionMultiplierSetting = new NumberSetting("Motion Multiplier", 1.0, 0.2, 2.0, 0.1, this, this::getBoolean2);
      this.updateModuleStateTypeArray(Module$StateType.AAC, Module$StateType.GWEN);
      this.updateState13();
      this.setDisplayName("HighJump \u00a77" + this.hypixelSetting.getMode());
   }

   public static final boolean canAcceptVec3(Vec3 vec) {
      
      
      
      
      Vec3 vec2 = new Vec3(vec.xCoord - (0.3), vec.yCoord, vec.zCoord - (0.3));
      Vec3 vec3 = new Vec3(vec.xCoord + (0.3), vec.yCoord + mc.thePlayer.getEyeHeight(), vec.zCoord + (0.3));
      Vec3 vec4 = new Vec3(vec.xCoord - (0.3), vec.yCoord, vec.zCoord + (0.3));
      Vec3 vec5 = new Vec3(vec.xCoord + (0.3), vec.yCoord + mc.thePlayer.getEyeHeight(), vec.zCoord - (0.3));
      Vec3 vec6 = new Vec3(vec.xCoord + (0.3), vec.yCoord, vec.zCoord + (0.3));
      Vec3 vec7 = new Vec3(vec.xCoord - (0.3), vec.yCoord + mc.thePlayer.getEyeHeight(), vec.zCoord - (0.3));
      Vec3 vec8 = new Vec3(vec.xCoord + (0.3), vec.yCoord, vec.zCoord - (0.3));
      Vec3 vec9 = new Vec3(vec.xCoord - (0.3), vec.yCoord + mc.thePlayer.getEyeHeight(), vec.zCoord + (0.3));
      return mc.theWorld.rayTraceBlocks(vec2, vec3) != null
            && mc.theWorld.rayTraceBlocks(vec2, vec3).typeOfHit == MovingObjectType.BLOCK
            && !mc.theWorld.getBlockState(mc.theWorld.rayTraceBlocks(vec2, vec3).getBlockPos()).getBlock().isTranslucent()
         || mc.theWorld.rayTraceBlocks(vec4, vec5) != null
            && mc.theWorld.rayTraceBlocks(vec4, vec5).typeOfHit == MovingObjectType.BLOCK
            && !mc.theWorld.getBlockState(mc.theWorld.rayTraceBlocks(vec4, vec5).getBlockPos()).getBlock().isTranslucent()
         || mc.theWorld.rayTraceBlocks(vec6, vec7) != null
            && mc.theWorld.rayTraceBlocks(vec6, vec7).typeOfHit == MovingObjectType.BLOCK
            && !mc.theWorld.getBlockState(mc.theWorld.rayTraceBlocks(vec6, vec7).getBlockPos()).getBlock().isTranslucent()
         || mc.theWorld.rayTraceBlocks(vec8, vec9) != null
            && mc.theWorld.rayTraceBlocks(vec8, vec9).typeOfHit == MovingObjectType.BLOCK
            && !mc.theWorld.getBlockState(mc.theWorld.rayTraceBlocks(vec8, vec9).getBlockPos()).getBlock().isTranslucent();
   }

   @Override
   public void onDisable() {
      
      activeState = false;
      super.onDisable();
      Timer.timerSpeed = 1.0F;
      this.hasTimerUtil = false;
      if (this.hasTimerUtil2) {
         this.timerUtil.reset();
         this.hasTimerUtil2 = false;
      }
   }

   @Override
   public void onEnable() {
      
      
      
      
      activeState = true;
      if (this.timerUtil.hasTimeElapsed(8000L, false)) {
         this.hasTimerUtil = true;
      }

      if (this.hasTimerUtil) {
         this.hasTimerUtil2 = true;
      }

      if (this.hypixelSetting.getMode().equals("Hypixel")) {
         KillAuraCubecraftUtil.isActive5();
      }

      if (this.hypixelSetting.getMode().equals("Mineplex")) {
         this.timerUtil2 = -1;
         this.active = false;
         if (LongJump.canAcceptDistance(0.001) && mc.thePlayer.isCollidedVertically) {
            double distance = getDistance();
            if (distance > 10.0) {
               mc.thePlayer.motionX = 0.0;
               mc.thePlayer.motionZ = 0.0;
               this.resetState2();
            }
         } else {
            this.toggle();
         }

         this.air = 0;
      }
   }

   public static final double getDistance() {
      
      
      double amountD = (-3.5);

      do {
         amountD -= 0.5;
         if (!canAcceptVec3(new Vec3(mc.thePlayer.posX, mc.thePlayer.posY + amountD, mc.thePlayer.posZ))) {
            return Math.abs(mc.thePlayer.posY - (new Vec3(mc.thePlayer.posX, mc.thePlayer.posY + amountD, mc.thePlayer.posZ)).yCoord);
         }
      } while (
         canAcceptVec3(new Vec3(mc.thePlayer.posX, mc.thePlayer.posY + amountD, mc.thePlayer.posZ))
            && Math.abs(mc.thePlayer.posY - (new Vec3(mc.thePlayer.posX, mc.thePlayer.posY + amountD, mc.thePlayer.posZ)).yCoord) < 10.0
      );

      return 11.0;
   }

   private Boolean getBoolean2() {
      return this.hypixelSetting.is("Mineplex") || this.hypixelSetting.is("Hypixel");
   }
}
