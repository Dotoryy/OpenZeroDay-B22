package intent.zeroday.module.impl.movement;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventPlayerLivingUtil;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventEntityMoveEntity;
import intent.zeroday.event.impl.EventEntityMoveFlying;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.SpeedUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.module.SpeedEntityLivingBase;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.util.module.ScaffoldUtil;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;

public final class Speed extends Module {
   private transient int stageTicks;
   public static boolean activeState;
   transient boolean hasTimerUtil2;
   static boolean activeState2 = true;
   public static int stageTicks2;
   public transient int stageTicks3;
   transient boolean active;
   public transient NumberSetting boostSetting;
   public transient int withSpeedSetting;
   public static double onGround = 0.07999999821186066;
   public transient boolean active2;
   public transient double moveStrafing;
   public transient double packet;
   public transient int hotbarSlot;
   private transient float moveAngle;
   private transient boolean isCollidedHorizontally;
   public static boolean hasMotionZ = false;
   transient boolean isCollidedHorizontally2;
   public transient boolean active3;
   private transient int stageTicks4;
   private transient TimerUtil allowsPlayerTimerUtil;
   public static boolean activeState3;
   private transient boolean active4;
   private transient int stageTicks5;
   public transient boolean active5;
   public transient boolean active6;
   private transient int onGround2;
   private transient int moving;
   public static int stageTicks6;
   public transient TimerUtil timerUtil;
   transient TimerUtil timerUtil2;
   public transient ModeSetting lowHopSetting;
   public static double moveSpeed;
   private transient boolean active7;
   transient boolean active8;
   private transient boolean hasThePlayer;
   public transient boolean active9;
   public static boolean hasTargetYaw;
   public transient double targetZ;
   public static TimerUtil timerUtil3 = new TimerUtil();
   private transient boolean active10;
   transient double thePlayer;
   public transient int onGround3;
   public static boolean activeState4;
   transient double moveSpeed2;
   private transient double moveSpeed3;

   public void onPlayerMove(EventPlayerMove eventPlayerMove) {
      
      
      
      
      if (this.lowHopSetting.getMode().equals("Bhop")) {
         if (mc.thePlayer.isCollidedHorizontally) {
            this.isCollidedHorizontally2 = true;
         }

         if (this.isCollidedHorizontally2) {
            Timer.timerSpeed = 1.0F;
            this.withSpeedSetting = -1;
         }

         if (this.moveSpeed2 > 0.0) {
            this.moveSpeed2 -= 0.25;
         }

         this.thePlayer = this.thePlayer - (this.thePlayer > 1.0 ? 0.12 : 0.11);
         if (this.thePlayer < 0.0) {
            this.thePlayer = 0.0;
         }

         if (!isActive4() && canAcceptDistance(0.01) && mc.thePlayer.isMoving()) {
            this.isCollidedHorizontally2 = mc.thePlayer.isCollidedHorizontally;
            if (this.withSpeedSetting >= 0 || this.isCollidedHorizontally2) {
               this.withSpeedSetting = 0;
               double amountD = 0.42250001430511475 + getIndex3() * (0.1);
               if (this.moveSpeed2 == 0.0) {
                  mc.thePlayer.jump();
                  eventPlayerMove.setY(mc.thePlayer.motionY = amountD);
                  this.resetState2();
               }

               this.thePlayer += 1.0;
               if (this.thePlayer > 1.0 && !this.active8) {
                  this.active8 = true;
               } else {
                  this.active8 = false;
               }

               if (this.thePlayer > 1.12) {
                  this.thePlayer = 1.12;
               }
            }
         }

         onGround = this.resolveDistance(this.withSpeedSetting) + (0.03317569941282272);
         onGround *= 0.8550000190734863;
         if (this.moveSpeed2 > 0.0) {
            onGround = onGround * (0.7 - LongJump.getIndex() * (0.1));
         }

         if (this.withSpeedSetting < 0) {
            onGround = this.getDistance3();
         }

         if (this.active8) {
            onGround *= 0.95;
         }

         if (isActive4()) {
            onGround = 0.12;
         }

         if (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F) {
            if (TargetStrafe.activeState2 && ZeroDayClient.computeObjectFromClass(TargetStrafe.class).withSpeedSetting.isActive()) {
               ZeroDayClient.computeObjectFromClass(TargetStrafe.class).handleEventPlayerMove(eventPlayerMove, onGround);
            } else {
               this.handleEventPlayerMove(eventPlayerMove, onGround);
            }

            this.resetState2();
            this.withSpeedSetting++;
         }
      } else if (this.lowHopSetting.getMode().equals("AAC3Hop")) {
         Timer.timerSpeed = 1.0F;
         if (this.withSpeedSetting != 1 || mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            if (this.withSpeedSetting == 2) {
               this.moveStrafing *= 1.21;
               this.withSpeedSetting = 3;
               mc.thePlayer.motionY = 0.4;
               eventPlayerMove.y = 0.4;
               this.resetState2();
            } else if (this.withSpeedSetting == 3) {
               this.withSpeedSetting = 4;
               double amountD2 = (0.66) * (this.targetZ - this.getDistance3());
               this.moveStrafing = this.targetZ - amountD2;
            } else {
               if (mc.theWorld
                        .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0))
                        .size()
                     > 0
                  || mc.thePlayer.isCollidedVertically) {
                  this.withSpeedSetting = 1;
               }

               this.moveStrafing = this.targetZ - this.targetZ / (159.0);
            }
         } else {
            this.withSpeedSetting = 2;
            this.moveStrafing = (1.35) * this.getDistance3() - (0.01);
         }

         this.moveStrafing = Math.max(this.moveStrafing, this.getDistance3());
         handleEventPlayerMove2(eventPlayerMove, this.moveStrafing);
         this.resetState2();
      } else if (this.lowHopSetting.getMode().equals("LowHop")) {
         Timer.timerSpeed = 1.09F;
         this.resetState2();
         if (mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            this.moveStrafing = this.getDistance3();
         }

         if (SpeedUtil.transformDistance2(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance2(0.4, 3)) {
            eventPlayerMove.setY(mc.thePlayer.motionY = 0.31);
            this.resetState2();
         } else if (SpeedUtil.transformDistance2(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance2(0.71, 3)) {
            eventPlayerMove.setY(mc.thePlayer.motionY = 0.04);
            this.resetState2();
         } else if (SpeedUtil.transformDistance2(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance2(0.75, 3)) {
            eventPlayerMove.setY(mc.thePlayer.motionY = (-0.2));
            this.resetState2();
         }

         List list = mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, (-0.56), 0.0));
         if (list.size() > 0 && SpeedUtil.transformDistance2(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance2(0.55, 3)) {
            eventPlayerMove.setY((-0.14));
            this.resetState2();
         }

         if (this.withSpeedSetting == 1 && mc.thePlayer.isCollidedVertically && (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F)) {
            this.moveStrafing = (2.1400000000000006) * this.getDistance3() - (0.01);
         }

         if (this.withSpeedSetting != 2 || !mc.thePlayer.isCollidedVertically || mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            if (this.withSpeedSetting == 3) {
               double amountD3 = (0.66) * (this.targetZ - this.getDistance3());
               this.moveStrafing = this.targetZ - amountD3;
            } else {
               List list2 = mc.theWorld
                  .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0));
               if ((list2.size() > 0 || mc.thePlayer.isCollidedVertically) && this.withSpeedSetting > 0) {
                  this.withSpeedSetting = mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F ? 0 : 1;
               }

               this.moveStrafing = this.targetZ - this.targetZ / (159.0);
            }
         } else {
            eventPlayerMove.setY(mc.thePlayer.motionY = 0.4);
            this.moveStrafing *= 1.5563;
            this.resetState2();
         }

         this.moveStrafing = Math.max(this.moveStrafing, this.getDistance3());
         if (this.withSpeedSetting > 0) {
            double moveForward = MovementInput.moveForward;
            double moveStrafe = MovementInput.moveStrafe;
            float yaw = mc.thePlayer.rotationYaw;
            if (moveForward == 0.0 && moveStrafe == 0.0) {
               eventPlayerMove.setX(0.0);
               eventPlayerMove.setZ(0.0);
               this.resetState2();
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

               eventPlayerMove.setX(
                  moveForward * this.moveStrafing * Math.cos(Math.toRadians(yaw + 90.0F)) + moveStrafe * this.moveStrafing * Math.sin(Math.toRadians(yaw + 90.0F))
               );
               eventPlayerMove.setZ(moveForward * this.moveStrafing * Math.sin(Math.toRadians(yaw + 90.0F)) - moveStrafe * this.moveStrafing * Math.cos(Math.toRadians(yaw + 90.0F)));
               this.resetState2();
            }
         }

         if (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F) {
            this.withSpeedSetting++;
         }
      }
   }

   public static final double getDistance() {
      double amountD = 0.2873;
      if (mc.thePlayer.isPotionActive(Potion.moveSpeed)) {
         int amplifier = mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
         amountD *= 1.0 + (0.2) * (amplifier + 1);
      }

      return amountD;
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      
      
      
      if (this.lowHopSetting.getMode().equals("LowHop")) {
         double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
         double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
         this.targetZ = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
      }

      if (this.lowHopSetting.getMode().equals("GodPort")) {
         if (this.active4
            && !mc.gameSettings.keyBindJump.pressed
            && !mc.thePlayer.isOnLadder()
            && !mc.thePlayer.isInsideOfMaterial(Material.water)
            && !mc.thePlayer.isInsideOfMaterial(Material.lava)
            && !mc.thePlayer.isInWater()
            && (
               !(this.resolveBlock2((-1.1)) instanceof BlockAir) && !(this.resolveBlock2((-1.1)) instanceof BlockAir)
                  || !(this.resolveBlock2((-0.1)) instanceof BlockAir)
                     && mc.thePlayer.motionX != 0.0
                     && mc.thePlayer.motionZ != 0.0
                     && this.active4
                     && !mc.thePlayer.onGround
                     && !(mc.thePlayer.fallDistance >= 3.0F)
                     && !(mc.thePlayer.fallDistance <= 0.05)
            )
            && this.moving == 3) {
            mc.thePlayer.motionY = (-0.3994);
            this.resetState2();
         }

         this.onGround2 = mc.thePlayer.onGround ? ++this.onGround2 : 0;
         double deltaX2 = mc.thePlayer.posX - mc.thePlayer.prevPosX;
         double deltaZ2 = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
         this.targetZ = Math.sqrt(deltaX2 * deltaX2 + deltaZ2 * deltaZ2);
      } else if (this.lowHopSetting.getMode().equals("AAC3Hop")) {
         double deltaX3 = mc.thePlayer.posX - mc.thePlayer.prevPosX;
         double deltaZ3 = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
         this.targetZ = Math.sqrt(deltaX3 * deltaX3 + deltaZ3 * deltaZ3);
      }
   }

   public static final boolean isActive() {
      return !mc.gameSettings.keyBindForward.isPressed()
            && !mc.gameSettings.keyBindBack.isPressed()
            && !mc.gameSettings.keyBindLeft.isPressed()
            && !mc.gameSettings.keyBindRight.isPressed()
         ? false
         : false;
   }

   public void onEntityMoveFlying(EventEntityMoveFlying eventEntityMoveFlying) {
      
      if (this.stageTicks4 > 20) {
         if (this.lowHopSetting.is("Hypixel")) {
            this.handleEventEntityMoveFlying(
               eventEntityMoveFlying, this.boostSetting.getValue() > 1.0099999904632568, TargetStrafe.activeState2 && TargetStrafe.activeState
            );
         }
      }
   }

   public void updateState2() {
      
      
      
      
      double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
      double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
      this.targetZ = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
      if (this.isActive2()) {
         if (!mc.thePlayer.isInWater()) {
            Timer.timerSpeed = 1.0F;
            if (SpeedUtil.transformDistance3(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance3(0.138, 3)) {
               mc.thePlayer.motionY -= 0.08;
               mc.thePlayer.motionY -= 0.09316090325960147;
               mc.thePlayer.posY -= 0.09316090325960147;
               this.resetState2();
            }

            if (this.withSpeedSetting != 1 || mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
               if (this.withSpeedSetting == 2) {
                  this.withSpeedSetting = 3;
                  mc.thePlayer.motionY = 0.399399995803833;
                  mc.thePlayer.motionY = 0.399399995803833;
                  this.moveStrafing *= 2.149;
                  this.resetState2();
               } else if (this.withSpeedSetting == 3) {
                  this.withSpeedSetting = 4;
                  double amountD = (0.66) * (this.targetZ - this.getDistance3());
                  this.moveStrafing = this.targetZ - amountD;
               } else {
                  if (mc.theWorld
                           .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0))
                           .size()
                        > 0
                     || mc.thePlayer.isCollidedVertically) {
                     this.withSpeedSetting = 1;
                  }

                  this.moveStrafing = this.targetZ - this.targetZ / (159.0);
               }
            } else {
               this.withSpeedSetting = 2;
               this.moveStrafing = (1.38) * this.getDistance3() - (0.01);
            }

            this.moveStrafing = Math.max(this.moveStrafing, this.getDistance3());
            float moveForward = MovementInput.moveForward;
            float moveStrafe = MovementInput.moveStrafe;
            float yaw = mc.thePlayer.rotationYaw;
            if (moveForward == 0.0F && moveStrafe == 0.0F) {
               mc.thePlayer.motionX = 0.0;
               mc.thePlayer.motionZ = 0.0;
               this.resetState2();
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
            mc.thePlayer.motionX = moveForward * this.moveStrafing * cosVal + moveStrafe * this.moveStrafing * sinVal;
            mc.thePlayer.motionZ = moveForward * this.moveStrafing * sinVal - moveStrafe * this.moveStrafing * cosVal;
            this.resetState2();
            super.updateState();
         }
      }
   }

   public Block resolveBlock(AxisAlignedBB box) {
      
      
      int minY = (int)box.minY;

      for (int idx = MathHelper.floor_double(box.minX); idx < MathHelper.floor_double(box.maxX) + 1; idx++) {
         for (int idx2 = MathHelper.floor_double(box.minZ); idx2 < MathHelper.floor_double(box.maxZ) + 1; idx2++) {
            Block block2 = mc.theWorld.getBlockState(new BlockPos(idx, minY, idx2)).getBlock();
            if (block2 != null) {
               return block2;
            }
         }
      }

      return null;
   }

   public void onPacket(EventPacket eventPacket) {
      
      if (this.lowHopSetting.getMode().equals("Bhop")) {
         if (eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
            S08PacketPlayerPosLook s08PacketPlayerPosLook = (S08PacketPlayerPosLook)eventPacket.getPacket();
            if (this.timerUtil.hasReached(300.0F)) {
               s08PacketPlayerPosLook.yaw = mc.thePlayer.rotationYaw;
               s08PacketPlayerPosLook.pitch = mc.thePlayer.rotationPitch;
               this.resetState2();
            }

            this.withSpeedSetting = -4;
            this.timerUtil.reset();
         }
      } else if (this.lowHopSetting.getMode().equals("MineplexBhop") && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         this.packet = 0.0;
      }

      if (this.lowHopSetting.is("Hypixel") && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         this.toggle();
      }
   }

   public static final int getIndex() {
      return mc.thePlayer.isPotionActive(Potion.moveSpeed) ? mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1 : 0;
   }

   public void onPlayerLivingUtil(EventPlayerLivingUtil eventPlayerLivingUtil) {
      if (this.lowHopSetting.getMode().equals("SafeHop")) {
         double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
         double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
         this.targetZ = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
      }
   }

   public Speed() {
      super("Speed", "Allows player to move faster than normal.", 47, -16731141, Category.MOVEMENT);
      
      
      
      this.allowsPlayerTimerUtil = new TimerUtil();
      this.moveAngle = 1.3F;
      this.active4 = true;
      this.moving = 1;
      this.timerUtil = new TimerUtil();
      this.lowHopSetting = new ModeSetting(
         "Mode", this, "GodHop", "MineplexBhop", "NCP", "Hypixel", "Bhop", "SafeHop", "Mineplex", "GodPort", "Guardian", "AAC3Hop", "LowHop"
      );
      this.boostSetting = new NumberSetting("Boost", 1.0, 1.0, 1.5, 0.05, this, this::getBoolean);
      this.timerUtil2 = new TimerUtil();
      this.onGround3 = 0;
      this.updateState13();
   }

   public void updateState3() {
      Timer.timerSpeed = 1.0F;
      if (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F) {
         mc.thePlayer.setSpeed(mc.thePlayer.ticksExisted % 2 == 0 ? 0.26F : 0.26F);
         if (mc.thePlayer.onGround) {
            mc.thePlayer.jump();
         }
      }
   }

   public static final int getIndex2() {
      return mc.thePlayer.isPotionActive(Potion.moveSpeed) ? mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1 : 0;
   }

   public void onWalkingPlayer2(EventWalkingPlayer eventWalkingPlayer2) {
      
      this.stageTicks5++;
      this.stageTicks4++;
      if (this.stageTicks4 > 15) {
         if (this.stageTicks4 == 16) {
            this.onEnable();
         }
      }
   }

   public boolean isActive2() {
      return !mc.thePlayer.isCollidedHorizontally || mc.thePlayer.movementInput.jump;
   }

   public void onPlayerMove2(EventPlayerMove eventPlayerMove2) {
      
      
      
      if (this.lowHopSetting.getMode().equals("GodHop")) {
         Timer.timerSpeed = 1.0F;
         if (SpeedUtil.transformDistance3(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance3(0.138, 3)) {
            EntityPlayerSP player = mc.thePlayer;
            player.motionY -= 0.08;
            eventPlayerMove2.y -= 0.09316090325960147;
            EntityPlayerSP player2 = mc.thePlayer;
            player2.posY -= 0.09316090325960147;
            this.resetState2();
         }

         if (this.withSpeedSetting != 1 || mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            if (this.withSpeedSetting == 2) {
               this.withSpeedSetting = 3;
               mc.thePlayer.motionY = 0.399399995803833;
               eventPlayerMove2.y = 0.399399995803833;
               this.moveStrafing *= 2.149;
               this.resetState2();
            } else if (this.withSpeedSetting == 3) {
               this.withSpeedSetting = 4;
               double amountD = (0.66) * (this.targetZ - this.getDistance3());
               this.moveStrafing = this.targetZ - amountD;
            } else {
               if (mc.theWorld
                        .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0))
                        .size()
                     > 0
                  || mc.thePlayer.isCollidedVertically) {
                  this.withSpeedSetting = 1;
               }

               this.moveStrafing = this.targetZ - this.targetZ / (159.0);
            }
         } else {
            this.withSpeedSetting = 2;
            this.moveStrafing = (1.38) * this.getDistance3() - (0.01);
         }

         this.moveStrafing = Math.max(this.moveStrafing, this.getDistance3());
         float moveForward = MovementInput.moveForward;
         float moveStrafe = MovementInput.moveStrafe;
         float yaw = Minecraft.getMinecraft().thePlayer.rotationYaw;
         if (moveForward == 0.0F && moveStrafe == 0.0F) {
            eventPlayerMove2.x = 0.0;
            eventPlayerMove2.z = 0.0;
            this.resetState2();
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
         eventPlayerMove2.x = moveForward * this.moveStrafing * cosVal + moveStrafe * this.moveStrafing * sinVal;
         eventPlayerMove2.z = moveForward * this.moveStrafing * sinVal - moveStrafe * this.moveStrafing * cosVal;
         this.resetState2();
      } else if (this.lowHopSetting.getMode().equals("Mineplex") && !KillAura.hasAnimationTimer6) {
         if (mc.thePlayer.onGround) {
            for (int idx = 36; idx < 45; idx++) {
               if (mc.thePlayer.inventoryContainer.getSlot(idx).getStack() == null) {
                  mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(idx - 36));
                  this.resetState2();
                  break;
               }
            }
         }

         if (mc.thePlayer.isMoving()) {
            if (this.moveStrafing < 0.6000000238418579) {
               if (mc.thePlayer.onGround) {
                  this.moveStrafing += 0.1;
               } else if (this.moveStrafing > this.getDistance3()) {
                  this.moveStrafing *= 0.91;
               }
            } else {
               this.moveStrafing = 0.5 + new Random().nextFloat() / 10.0F;
            }

            double moveForward2 = MovementInput.moveForward;
            double moveStrafe2 = MovementInput.moveStrafe;
            float yaw2 = Minecraft.getMinecraft().thePlayer.rotationYaw;
            if (moveForward2 == 0.0 && moveStrafe2 == 0.0) {
               eventPlayerMove2.setX(0.0);
               eventPlayerMove2.setZ(0.0);
               this.resetState2();
            } else {
               if (moveForward2 != 0.0) {
                  if (moveStrafe2 > 0.0) {
                     yaw2 += moveForward2 > 0.0 ? -45 : 45;
                  } else if (moveStrafe2 < 0.0) {
                     yaw2 += moveForward2 > 0.0 ? 45 : -45;
                  }

                  moveStrafe2 = 0.0;
                  if (moveForward2 > 0.0) {
                     moveForward2 = 1.0;
                  } else if (moveForward2 < 0.0) {
                     moveForward2 = (-1.0);
                  }
               }

               eventPlayerMove2.setX(
                  moveForward2 * this.moveStrafing * Math.cos(Math.toRadians(yaw2 + 90.0F)) + moveStrafe2 * this.moveStrafing * Math.sin(Math.toRadians(yaw2 + 90.0F))
               );
               eventPlayerMove2.setZ(moveForward2 * this.moveStrafing * Math.sin(Math.toRadians(yaw2 + 90.0F)) - moveStrafe2 * this.moveStrafing * Math.cos(Math.toRadians(yaw2 + 90.0F)));
               this.resetState2();
            }
         } else {
            this.moveStrafing = 0.0;
         }

         mc.playerController
            .onPlayerRightClick(
               mc.thePlayer,
               mc.theWorld,
               mc.thePlayer.getCurrentEquippedItem(),
               new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (1.0), mc.thePlayer.posZ),
               EnumFacing.DOWN,
               new Vec3(mc.thePlayer.posX, mc.thePlayer.posY - (1.0), mc.thePlayer.posZ)
            );
         this.resetState2();
      } else if (KillAura.hasAnimationTimer6 && this.lowHopSetting.getMode().equals("Mineplex")) {
         this.moveStrafing = 0.0;
      }
   }

   public float resolveAngle(double posX, double posY, double posZ) {
      double amountD = posZ - posY;
      double amountD2 = posX - posY;
      return (float)(amountD2 - Math.floor(amountD2 / amountD) * amountD + posY);
   }

   private void handleEventPlayerMove(EventPlayerMove eventPlayerMove3, double amountD) {
      double moveForward = MovementInput.moveForward;
      double moveStrafe = MovementInput.moveStrafe;
      float yaw = mc.thePlayer.rotationYaw;
      if (moveForward == 0.0 && moveStrafe == 0.0) {
         eventPlayerMove3.setX(0.0);
         eventPlayerMove3.setZ(0.0);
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

         eventPlayerMove3.setX(moveForward * amountD * Math.cos(Math.toRadians(yaw + 90.0F)) + moveStrafe * amountD * Math.sin(Math.toRadians(yaw + 90.0F)));
         eventPlayerMove3.setZ(moveForward * amountD * Math.sin(Math.toRadians(yaw + 90.0F)) - moveStrafe * amountD * Math.cos(Math.toRadians(yaw + 90.0F)));
      }
   }

   private Boolean getBoolean() {
      return this.lowHopSetting.is("Hypixel");
   }

   public static final boolean canAcceptDistance(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      if (this.lowHopSetting.getMode().equals("Mineplex")
         && !KillAura.hasAnimationTimer6
         && eventNetworkPacket.eventState == EventState.PRE
         && eventNetworkPacket.getPacket() instanceof C09PacketHeldItemChange) {
         double amountD = Math.abs(mc.thePlayer.moveForward) + Math.abs(mc.thePlayer.moveStrafing);
         if (amountD != 0.0 && !mc.thePlayer.isInWater() && !mc.thePlayer.isSneaking() && mc.thePlayer.onGround && mc.thePlayer.getHeldItem() != null) {
            int value = 36;

            while (value < 45 && mc.thePlayer.inventoryContainer.getSlot(value).getStack() != null) {
               value++;
            }
         }
      }
   }

   public Block resolveBlock2(double amountD) {
      
      
      return this.resolveBlock(mc.thePlayer.getEntityBoundingBox().offset(0.0, amountD, 0.0));
   }

   public static final double getDistance2() {
      double amountD = 0.42;
      if (!Minecraft.getMinecraft().thePlayer.isPotionActive(Potion.jump)) {
         return amountD;
      }

      int amplifier = Minecraft.getMinecraft().thePlayer.getActivePotionEffect(Potion.jump).getAmplifier();
      return amountD * (1.0 + (0.2) * (amplifier + 1));
   }

   public static final boolean canAcceptDistance2(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public void onWalkingPlayer3(EventWalkingPlayer eventWalkingPlayer3) {
      if (this.lowHopSetting.getMode().equals("GodHop")) {
         double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
         double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
         this.targetZ = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
      }
   }

   public static final boolean isActive3() {
      return mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F;
   }

   public void onPlayerMove3(EventPlayerMove eventPlayerMove4) {
      
      if (this.lowHopSetting.getMode().equals("GodPort") && !mc.thePlayer.isCollidedHorizontally) {
         this.isCollidedHorizontally = !this.isCollidedHorizontally;
         this.stageTicks++;
         this.stageTicks %= 5;
         if (this.stageTicks != 0) {
            Timer.timerSpeed = 1.0F;
         } else {
            if (mc.thePlayer.isMoving()) {
               Timer.timerSpeed = 32767.0F;
               this.resetState2();
            }

            if (mc.thePlayer.isMoving()) {
               Timer.timerSpeed = this.moveAngle;
               mc.thePlayer.motionX *= 1.0199999809265137;
               mc.thePlayer.motionZ *= 1.0199999809265137;
               this.resetState2();
            }
         }

         if (mc.thePlayer.onGround && mc.thePlayer.isMoving()) {
            this.moving = 2;
         }

         if (SpeedUtil.transformDistance3(mc.thePlayer.posY - (int)mc.thePlayer.posY, 3) == SpeedUtil.transformDistance3(0.138, 3)) {
            EntityPlayerSP player3 = mc.thePlayer;
            player3.motionY -= 0.08;
            eventPlayerMove4.y -= 0.09316090325960147;
            EntityPlayerSP player4 = mc.thePlayer;
            player4.posY -= 0.09316090325960147;
            this.resetState2();
         }

         if (this.moving != 1 || mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            if (this.moving == 2) {
               this.moving = 3;
               mc.thePlayer.motionY = 0.399399995803833;
               eventPlayerMove4.y = 0.399399995803833;
               this.resetState2();
               this.moveStrafing *= 2.149;
            } else if (this.moving == 3) {
               this.moving = 4;
               double amountD = (0.66) * (this.targetZ - this.getDistance3());
               this.moveStrafing = this.targetZ - amountD;
            } else {
               if (mc.theWorld
                        .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0))
                        .size()
                     > 0
                  || mc.thePlayer.isCollidedVertically) {
                  this.moving = 1;
               }

               this.moveStrafing = this.targetZ - this.targetZ / (159.0);
            }
         } else {
            this.moving = 2;
            this.moveStrafing = (1.38) * this.getDistance3() - (0.01);
         }

         this.moveStrafing = Math.max(this.moveStrafing, this.getDistance3());
         float moveForward = MovementInput.moveForward;
         float moveStrafe = MovementInput.moveStrafe;
         float yaw = Minecraft.getMinecraft().thePlayer.rotationYaw;
         if (moveForward == 0.0F && moveStrafe == 0.0F) {
            eventPlayerMove4.x = 0.0;
            eventPlayerMove4.z = 0.0;
            this.resetState2();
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
         eventPlayerMove4.x = moveForward * this.moveStrafing * cosVal + moveStrafe * this.moveStrafing * sinVal;
         eventPlayerMove4.z = moveForward * this.moveStrafing * sinVal - moveStrafe * this.moveStrafing * cosVal;
         this.resetState2();
         hasTargetYaw = true;
         mc.thePlayer.stepHeight = 0.6F;
         if (moveForward == 0.0F && moveStrafe == 0.0F) {
            eventPlayerMove4.x = 0.0;
            eventPlayerMove4.z = 0.0;
            this.resetState2();
         } else {
            Minecraft.getMinecraft()
               .theWorld
               .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.expand(0.5, 0.0, 0.5))
               .size();
            if (moveForward != 0.0F) {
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
         }
      }
   }

   @Override
   public void onEnable() {
      
      
      
      
      this.stageTicks4 = 21;
      this.moveStrafing = mc.thePlayer == null ? 0.2873 : this.getDistance3();
      Timer.timerSpeed = 1.0F;
      this.hotbarSlot = 0;
      this.moveStrafing = this.getDistance3() * (0.800000011920929);
      this.active9 = false;
      if (!this.lowHopSetting.getMode().equals("Bhop") && !this.lowHopSetting.getMode().equals("LowHop") && !this.lowHopSetting.getMode().equals("Guardian")) {
         this.withSpeedSetting = 1;
      } else {
         this.withSpeedSetting = 2;
         this.packet = 2.0;
         this.targetZ = 0.0;
      }

      if (this.lowHopSetting.getMode().equals("Bhop")) {
         Timer.timerSpeed = 1.0F;
         this.withSpeedSetting = 1;
         this.moveStrafing = 0.0;
         this.targetZ = 0.0;
         this.active8 = false;
         this.thePlayer = 0.0;
         this.targetZ = 0.0;
         this.withSpeedSetting = 2;
         Timer.timerSpeed = 1.0F;
      }

      if (this.lowHopSetting.getMode().equals("Guardian") && !this.allowsPlayerTimerUtil.hasReached(3000.0F)) {
         mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ, true));
         mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + (16.0), mc.thePlayer.posZ, true));
         this.resetState2();
      }

      if (this.lowHopSetting.getMode().equals("SafeHop")) {
         this.withSpeedSetting = 0;
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionZ = 0.0;
         this.resetState2();
      }

      this.moveStrafing = mc.thePlayer == null ? 0.2873 : this.getDistance3();
      hasMotionZ = true;
      this.moving = 1;
      if (!this.active5) {
         super.onEnable();
      }

      if (this.lowHopSetting.getMode().equals("Mineplex")) {
         boolean enabled = false;

         for (int idx = 36; idx < 45; idx++) {
            if (mc.thePlayer.inventoryContainer.getSlot(idx).getStack() == null) {
               enabled = true;
               break;
            }
         }

         if (!enabled) {
            GuiZeroCustomUtil.handleString("Speed", "Free up one space in your hotbar", 2000L, GuiZeroModeType.IMPORTANT);
            this.toggle();
            this.resetState2();
            mc.thePlayer.motionX = 0.0;
            mc.thePlayer.motionZ = 0.0;
            mc.gameSettings.keyBindForward.pressed = false;
            mc.gameSettings.keyBindLeft.pressed = false;
            mc.gameSettings.keyBindRight.pressed = false;
            return;
         }
      }
   }

   private double resolveDistance(int value) {
      double amountD = this.getDistance3() + (0.028) * getIndex2() + getIndex2() / (15.0);
      double amountD2 = 0.4145 + getIndex2() / (12.5);
      double amountD3 = value / (500.0) * (2.0);
      if (value == 0) {
         if (this.allowsPlayerTimerUtil.hasReached(300.0F)) {
            this.allowsPlayerTimerUtil.reset();
         }

         if (!this.timerUtil2.hasReached(500.0F)) {
            if (!this.hasTimerUtil2) {
               this.hasTimerUtil2 = true;
            }
         } else if (this.hasTimerUtil2) {
            this.hasTimerUtil2 = false;
         }

         amountD = 0.64 + (getIndex2() + (0.028) * getIndex2()) * (0.134);
      } else if (value == 1) {
         amountD = amountD2;
      } else if (value >= 2) {
         amountD = amountD2 - amountD3;
      }

      if (this.hasTimerUtil2 || !this.timerUtil2.hasReached(500.0F) || this.isCollidedHorizontally2) {
         amountD = 0.2;
         if (value == 0) {
            amountD = 0.0;
         }
      }

      return Math.max(amountD, this.hasTimerUtil2 ? amountD : this.getDistance3() + (0.028) * getIndex2());
   }

   public static final int getIndex3() {
      return mc.thePlayer.isPotionActive(Potion.jump) ? mc.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier() + 1 : 0;
   }

   public static final void handleEventPlayerMove2(EventPlayerMove eventPlayerMove5, double amountD) {
      float moveForward = MovementInput.moveForward;
      float moveStrafe = MovementInput.moveStrafe;
      Minecraft.getMinecraft();
      float yaw = mc.thePlayer.rotationYaw;
      if (moveForward == 0.0F && moveStrafe == 0.0F) {
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionZ = 0.0;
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
      mc.thePlayer.motionX = moveForward * amountD * cosVal + moveStrafe * amountD * sinVal;
      mc.thePlayer.motionZ = moveForward * amountD * sinVal - moveStrafe * amountD * cosVal;
   }

   public static final boolean isActive4() {
      
      
      
      if (mc.thePlayer.isInWater()) {
         return true;
      }

      boolean enabled = false;
      int minY = (int)mc.thePlayer.getEntityBoundingBox().minY;

      for (int idx = MathHelper.floor_double(mc.thePlayer.getEntityBoundingBox().minX);
         idx < MathHelper.floor_double(mc.thePlayer.getEntityBoundingBox().maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(mc.thePlayer.getEntityBoundingBox().minZ);
            idx2 < MathHelper.floor_double(mc.thePlayer.getEntityBoundingBox().maxZ) + 1;
            idx2++
         ) {
            Block block3 = mc.theWorld.getBlockState(new BlockPos(idx, minY, idx2)).getBlock();
            if (block3 != null && block3.getMaterial() != Material.air) {
               if (!(block3 instanceof BlockLiquid)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled;
   }

   public static final double resolveDistance2(float amountF) {
      Potion potion2 = Potion.jump;
      if (mc.thePlayer.isPotionActive(potion2)) {
         int amplifier = mc.thePlayer.getActivePotionEffect(potion2).getAmplifier();
         amountF += (amplifier + 1) * 0.1F;
      }

      return amountF;
   }

   private void handleEventEntityMoveFlying(EventEntityMoveFlying eventEntityMoveFlying2, boolean enabled, boolean enabled2) {
      
      
      
      mc.thePlayer.motionX = mc.thePlayer.motionZ = 0.0;
      if (mc.thePlayer.isMoving()) {
         double distance3 = this.getDistance3();
         if (mc.thePlayer.onGround) {
            onGround = distance3 * (1.7 - Math.random() / (2000.0));
            mc.thePlayer.motionY = resolveDistance2((float)(0.4 + Math.random() / (500.0)));
            this.resetState2();
            this.hasThePlayer = true;
         } else if (this.hasThePlayer) {
            onGround = onGround - (0.66 + Math.random() / (2000.0)) * (onGround - distance3);
            this.hasThePlayer = false;
         } else {
            onGround = onGround
               - onGround / (KillAuraCubecraftUtil.isActive5() ? ScaffoldUtil.resolveAngle(159.0, 159.1) : 159.0F);
         }

         if ((!mc.thePlayer.isBurning() || mc.thePlayer.isPotionActive(Potion.fireResistance))
            && !mc.thePlayer.isPotionActive(Potion.poison)
            && !mc.thePlayer.isPotionActive(Potion.wither)) {
            if (mc.thePlayer.hurtTime > 0) {
               onGround = mc.thePlayer.getSpeed() * (1.05 + Math.random() / (500.0));
            }

            if (mc.thePlayer.hurtTime == 9) {
               onGround = mc.thePlayer.getSpeed() * (1.3 + Math.random() / (500.0));
            }
         }

         if (enabled) {
            Timer.timerSpeed = (float)(this.boostSetting.getValue() - Math.random() / (100.0));
            this.resetState2();
         }

         if (mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (0.5), mc.thePlayer.posZ)).getBlock() instanceof BlockStairs
            )
          {
            onGround = distance3;
         }

         if (this.stageTicks4 > 40
            && Timer.timerSpeed > 1.1
            && mc.thePlayer.fallDistance > 0.0F
            && mc.thePlayer.fallDistance < 1.0F) {
            mc.thePlayer.motionY = mc.thePlayer.motionY + (0.018 - Math.random() / (500.0));
         }

         eventEntityMoveFlying2.setFriction(
            (float)Math.max(distance3, eventEntityMoveFlying2.getStrafe() != 0.0F && eventEntityMoveFlying2.getForward() != 0.0F ? onGround * (0.91) : onGround)
         );
         this.resetState2();
      } else if (mc.currentScreen == null) {
         Timer.timerSpeed = 1.0F;
      }
   }

   public void onPlayerMove4(EventPlayerMove eventPlayerMove6) {
      
      if (this.lowHopSetting.getMode().equals("SafeHop")) {
         if (mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            this.moveStrafing = this.getDistance3() - (0.05);
         }

         if (this.withSpeedSetting == 1 && mc.thePlayer.isCollidedVertically && (mc.thePlayer.moveForward != 0.0F || mc.thePlayer.moveStrafing != 0.0F)) {
            this.moveStrafing = 1.37 + this.getDistance3() - (0.01);
         }

         if (this.withSpeedSetting != 2 || !mc.thePlayer.isCollidedVertically || mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            if (this.withSpeedSetting == 3) {
               double amountD = (0.56) * (this.targetZ - this.getDistance3() - (0.05));
               this.moveStrafing = this.targetZ - amountD;
            } else {
               List list3 = mc.theWorld
                  .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.boundingBox.offset(0.0, mc.thePlayer.motionY, 0.0));
               if ((list3.size() > 0 || mc.thePlayer.isCollidedVertically) && this.withSpeedSetting > 0) {
                  this.withSpeedSetting = mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F ? 0 : 1;
               }

               this.moveStrafing = this.targetZ - this.targetZ / (159.0);
            }
         } else {
            mc.thePlayer.motionY = 0.42;
            eventPlayerMove6.setY(0.42);
            Random random2 = new Random();
            double[] doubleValArr = new double[]{1.55};
            double[] doubleValArr2 = doubleValArr;
            int value = random2.nextInt(doubleValArr2.length);
            double amountD2 = doubleValArr2[value];
            this.moveStrafing *= amountD2;
            mc.thePlayer.motionY += 0.005;
            this.resetState2();
         }

         this.moveStrafing = Math.max(this.moveStrafing, this.getDistance3());
         if (this.withSpeedSetting > 0) {
            double moveForward = MovementInput.moveForward;
            double moveStrafe = MovementInput.moveStrafe;
            float yaw = mc.thePlayer.rotationYaw;
            if (moveForward == 0.0 && moveStrafe == 0.0) {
               eventPlayerMove6.setX(0.0);
               eventPlayerMove6.setZ(0.0);
               this.resetState2();
            } else {
               if (moveForward != 0.0) {
                  if (moveStrafe > 0.0) {
                     yaw += moveForward > 0.0 ? -45 : 45;
                  } else if (moveStrafe < 0.0) {
                     yaw += moveForward > 0.0 ? 45 : -45;
                  }

                  moveStrafe = 0.0;
                  moveForward = moveForward > 0.0 ? 1.0 : (-1.0);
               }

               eventPlayerMove6.setX(
                  moveForward * this.moveStrafing * Math.cos(Math.toRadians(yaw + 90.0F)) + moveStrafe * this.moveStrafing * Math.sin(Math.toRadians(yaw + 90.0F))
               );
               eventPlayerMove6.setZ(moveForward * this.moveStrafing * Math.sin(Math.toRadians(yaw + 90.0F)) - moveStrafe * this.moveStrafing * Math.cos(Math.toRadians(yaw + 90.0F)));
               this.resetState2();
            }
         }

         if (mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
            return;
         }

         this.withSpeedSetting++;
      }
   }

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      
      boolean condition = mc.theWorld
            .getBlockState(
               new BlockPos(
                  mc.thePlayer.posX + mc.thePlayer.motionX * (8.0),
                  mc.thePlayer.posY - (1.0),
                  mc.thePlayer.posZ + mc.thePlayer.motionZ * (8.0)
               )
            )
            .getBlock()
            .isBlockNormalCube()
         && !Step.hasThePlayer
         && mc.theWorld
            .getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().expand(0.5, 0.0, 0.5))
            .isEmpty();
      if (eventMotion.getState() == EventState.PRE && mc.thePlayer.onGround) {
         this.onGround3++;
      }

      if (!mc.thePlayer.onGround) {
         this.onGround3 = 0;
      }

      if (!SpeedEntityLivingBase.isActive() && this.onGround3 > 2 && condition && this.lowHopSetting.getMode().equals("NCP")) {
         Timer.timerSpeed = 1.085F;
         double moveForward = MovementInput.moveForward;
         double moveStrafe = MovementInput.moveStrafe;
         if (mc.thePlayer.fallDistance == 0.0F
            && !mc.gameSettings.keyBindJump.isKeyDown()
            && mc.thePlayer.onGround
            && (moveForward != 0.0 || moveStrafe != 0.0)
            && !mc.thePlayer.isJumping
            && !mc.thePlayer.isInWater()
            && !mc.thePlayer.isOnLadder()
            && !mc.thePlayer.isCollidedHorizontally) {
            this.moveStrafing = Math.max(mc.thePlayer.ticksExisted % 2 == 0 ? 2.1 : 1.3, this.getDistance3());
            float yaw = mc.thePlayer.rotationYaw;
            if (moveForward == 0.0 && moveStrafe == 0.0) {
               mc.thePlayer.motionX = 0.0;
               mc.thePlayer.motionZ = 0.0;
               this.resetState2();
            } else {
               if (moveForward != 0.0) {
                  if (moveStrafe > 0.0) {
                     yaw += moveForward > 0.0 ? -45 : 45;
                  } else if (moveStrafe < 0.0) {
                     yaw += moveForward > 0.0 ? 45 : -45;
                  }

                  moveStrafe = 0.0;
                  if (moveForward > 0.0) {
                     moveForward = 0.15;
                  } else if (moveForward < 0.0) {
                     moveForward = (-0.15);
                  }
               }

               if (moveStrafe > 0.0) {
                  moveStrafe = 0.15;
               } else if (moveStrafe < 0.0) {
                  moveStrafe = (-0.15);
               }

               if (eventMotion.getState() == EventState.PRE) {
                  eventMotion.setPosY(mc.thePlayer.posY + (mc.thePlayer.ticksExisted % 2 != 0 ? 0.42 : 0.0));
                  this.resetState2();
               }

               mc.thePlayer.motionX = moveForward * this.moveStrafing * Math.cos(Math.toRadians(yaw + 90.0F))
                  + moveStrafe * this.moveStrafing * Math.sin(Math.toRadians(yaw + 90.0F));
               mc.thePlayer.motionZ = moveForward * this.moveStrafing * Math.sin(Math.toRadians(yaw + 90.0F))
                  - moveStrafe * this.moveStrafing * Math.cos(Math.toRadians(yaw + 90.0F));
               this.resetState2();
            }
         }
      } else if (this.lowHopSetting.getMode().equals("Guardian")) {
         if (eventMotion.getState() == EventState.PRE) {
            double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
            double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
            this.targetZ = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
            if (this.allowsPlayerTimerUtil.hasReached(3000.0F)) {
               mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ, true));
               mc.thePlayer
                  .sendQueue
                  .addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + (16.0), mc.thePlayer.posZ, true));
               this.allowsPlayerTimerUtil.reset();
               this.resetState2();
            }

            if (mc.thePlayer.fallDistance < 3.0F || Fly.hasCapabilities) {
               EntityPlayerSP player5 = mc.thePlayer;
               player5.motionX *= 0.0;
               EntityPlayerSP player6 = mc.thePlayer;
               player6.motionZ *= 0.0;
               updateDistance(2.0);
               this.resetState2();
            }
         }
      } else if (this.lowHopSetting.getMode().equals("MineplexBhop")) {
         if (eventMotion.getState() == EventState.PRE && mc.thePlayer.isMoving()) {
            if (mc.thePlayer.onGround) {
               mc.thePlayer.motionY = 0.41999998688697815;
            } else {
               mc.thePlayer.setSpeed(MovementInput.moveStrafe != 0.0 ? 0.26F : 0.38F);
            }

            this.resetState2();
         }
      } else if (this.lowHopSetting.getMode().equals("Bhop")
         && eventMotion.getState() == EventState.PRE
         && KillAuraCubecraftUtil.isActive5()
         && mc.thePlayer.posY % (0.015625) == 0.0) {
         eventMotion.setPosY(mc.thePlayer.posY + (5.3845728375823E-4));
         this.resetState2();
      }
   }

   public void onEntityMoveEntity(EventEntityMoveEntity eventEntityMoveEntity) {
      if (this.lowHopSetting.getMode().equals("Bhop") && eventEntityMoveEntity.getState() == EventState.POST) {
         double deltaY = mc.thePlayer.getEntityBoundingBox().minY - mc.thePlayer.posY;
         if (deltaY > 0.7) {
            this.thePlayer = 0.0;
         }

         if (deltaY == 0.5) {
            this.moveSpeed2 = 0.75;
         }
      }
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         if (this.lowHopSetting.getMode().equals("GodHop")) {
            this.setDisplayName("Speed \u00a77GodHop");
         } else if (this.lowHopSetting.getMode().equals("MineplexBhop")) {
            this.setDisplayName("Speed \u00a77MineplexBhop");
         } else if (this.lowHopSetting.getMode().equals("NCP")) {
            this.setDisplayName("Speed \u00a77NCP");
         } else if (this.lowHopSetting.getMode().equals("Hypixel")) {
            this.setDisplayName("Speed \u00a77Hypixel");
            if (mc.thePlayer.ticksExisted < 2) {
               this.toggle();
            }
         } else if (this.lowHopSetting.getMode().equals("Bhop")) {
            this.setDisplayName("Speed \u00a77Bhop");
         } else if (this.lowHopSetting.getMode().equals("SafeHop")) {
            this.setDisplayName("Speed \u00a77SafeHop");
         } else if (this.lowHopSetting.getMode().equals("Mineplex")) {
            this.setDisplayName("Speed \u00a77Mineplex");
         } else if (this.lowHopSetting.getMode().equals("GodPort")) {
            this.setDisplayName("Speed \u00a77GodPort");
         } else if (this.lowHopSetting.getMode().equals("Guardian")) {
            this.setDisplayName("Speed \u00a77Guardian");
         } else if (this.lowHopSetting.getMode().equals("AAC3Hop")) {
            this.setDisplayName("Speed \u00a77AAC3Hop");
         } else if (this.lowHopSetting.getMode().equals("LowHop")) {
            this.setDisplayName("Speed \u00a77LowHop");
         }
      }
   }

   @Override
   public void onDisable() {
      
      
      this.moveStrafing = this.getDistance3();
      this.moveStrafing = this.getDistance3();
      moveSpeed = 0.0;
      this.moving = 0;
      if (this.lowHopSetting.getMode().equals("Mineplex")) {
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
         this.resetState2();
      }

      this.hotbarSlot = 0;
      Timer.timerSpeed = 1.0F;
      if (!this.lowHopSetting.getMode().equals("AAC3Hop")) {
         this.withSpeedSetting = 0;
      }

      if (this.lowHopSetting.getMode().equals("SafeHop")) {
         mc.thePlayer.motionX *= 0.0;
         mc.thePlayer.motionZ *= 0.0;
         this.resetState2();
      }

      hasMotionZ = false;
      this.active5 = false;
      super.onDisable();
   }

   public double getDistance3() {
      double amountD = 0.2873;
      if (mc.thePlayer.isPotionActive(Potion.moveSpeed)) {
         int amplifier = mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
         amountD *= 1.0 + (0.2) * (amplifier + 1);
      }

      return amountD;
   }

   public static final void updateDistance(double amountD) {
      float amountF = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0);
      float yawDelta = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) - (float) (Math.PI * 3.0 / 2.0);
      float amountF2 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) + (float) (Math.PI * 3.0 / 2.0);
      float amountF3 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) + 0.5969026F;
      float amountF4 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) + -0.5969026F;
      float yawDelta2 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) - 2.3876104F;
      float yawDelta3 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) - -2.3876104F;
      if (mc.gameSettings.keyBindForward.pressed && !isActive()) {
         if (mc.gameSettings.keyBindLeft.pressed && !mc.gameSettings.keyBindRight.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(amountF4) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(amountF4) * amountD;
         } else if (mc.gameSettings.keyBindRight.pressed && !mc.gameSettings.keyBindLeft.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(amountF3) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(amountF3) * amountD;
         } else {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(amountF) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(amountF) * amountD;
         }
      } else if (mc.gameSettings.keyBindBack.pressed && !isActive()) {
         if (mc.gameSettings.keyBindLeft.pressed && !mc.gameSettings.keyBindRight.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(yawDelta2) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(yawDelta2) * amountD;
         } else if (mc.gameSettings.keyBindRight.pressed && !mc.gameSettings.keyBindLeft.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(yawDelta3) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(yawDelta3) * amountD;
         } else {
            mc.thePlayer.motionX = mc.thePlayer.motionX + MathHelper.sin(amountF) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ - MathHelper.cos(amountF) * amountD;
         }
      } else if (mc.gameSettings.keyBindLeft.pressed
         && !mc.gameSettings.keyBindRight.pressed
         && !mc.gameSettings.keyBindForward.pressed
         && !mc.gameSettings.keyBindBack.pressed
         && !isActive()) {
         mc.thePlayer.motionX = mc.thePlayer.motionX + MathHelper.sin(yawDelta) * amountD;
         mc.thePlayer.motionZ = mc.thePlayer.motionZ - MathHelper.cos(yawDelta) * amountD;
      } else if (mc.gameSettings.keyBindRight.pressed
         && !mc.gameSettings.keyBindLeft.pressed
         && !mc.gameSettings.keyBindForward.pressed
         && !mc.gameSettings.keyBindBack.pressed
         && !isActive()) {
         mc.thePlayer.motionX = mc.thePlayer.motionX + MathHelper.sin(amountF2) * amountD;
         mc.thePlayer.motionZ = mc.thePlayer.motionZ - MathHelper.cos(amountF2) * amountD;
      }
   }
}
