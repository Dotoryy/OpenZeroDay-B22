package intent.zeroday.module.impl.zerodays;

import net.minecraft.network.Packet;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.movement.LongJump;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.awt.Color;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import intent.zeroday.module.impl.player.NoFall;
import java.util.Random;
import net.minecraft.block.BlockChest;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemFood;
import org.lwjgl.input.Mouse;

public final class Teleport extends Module {
   private transient double distance;
   public transient double coordVal;
   private transient double targetY;
   public static boolean activeState;
   private transient BlockPos blockPos;
   private transient double rightClickField;
   private transient double targetZ;
   public static boolean hasDistance;
   public transient ModeSetting hypixelSetting;
   private transient TimerUtil timerUtil;
   public transient boolean hasPacket;
   public static boolean activeState2 = false;
   public transient boolean hasMode;
   public transient float[] floatValueArray;
   private transient boolean hasWorldBorder;
   private transient int count;
   public transient double thePlayer;

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (eventNetworkPacket.eventState != EventState.POST) {
         if (this.hasPacket && eventNetworkPacket.getPacket() instanceof C05PacketPlayerLook) {
            eventNetworkPacket.setPacket(new C03PacketPlayer(((C05PacketPlayerLook)eventNetworkPacket.getPacket()).onGround));
            this.resetState2();
         }
      }
   }

   public void setRightClickField(double rightClickField) {
      this.rightClickField = rightClickField;
   }

   public static final void sendDistanceArray(double[] doubleValArr, BlockPos pos) {
      
      
      
      pos.getX();
      pos.getY();
      pos.getZ();
      double distance = Math.sqrt(mc.thePlayer.getDistanceSq(pos));
      double amountD = 0.31 + LongJump.getIndex() / 20;
      double amountD2 = 0.0;
      if (distance <= amountD) {
         mc.thePlayer.setPosition(pos.getX(), pos.getY(), pos.getZ());
      } else {
         double amountD3 = Math.round(distance / amountD + (0.49999999999)) - 1L;
         double posX = mc.thePlayer.posX;
         double posY = mc.thePlayer.posY;
         amountD2 = mc.thePlayer.posZ;
         double amountD4 = 0.0;

         for (int idx = 1; !(idx >= amountD3); idx++) {
            double amountD5 = (pos.getX() - mc.thePlayer.posX) / amountD3;
            double amountD6 = (pos.getZ() - mc.thePlayer.posZ) / amountD3;
            double amountD7 = (pos.getY() - mc.thePlayer.posY) / amountD3;
            amountD4 += 1.0;
            if (!mc.theWorld.getBlockState(new BlockPos(posX += amountD5, (posY += amountD7) - (1.0), amountD2 += amountD6)).getBlock().isFullCube()) {
               if (amountD4 <= 2.0) {
                  posY += 2.0E-8;
               } else if (amountD4 >= 4.0) {
                  amountD4 = 0.0;
               }
            }

            C04PacketPlayerPosition c04PacketPlayerPosition = new C04PacketPlayerPosition(posX, posY, amountD2, false);
            mc.thePlayer.sendQueue.addToSendQueue(c04PacketPlayerPosition);
         }

         mc.thePlayer.setPosition(pos.getX() + (0.5), pos.getY(), pos.getZ() + (0.5));
      }
   }

   @Override
   public void onDisable() {
      activeState2 = false;
      hasDistance = false;
   }

   public void onPacket(EventPacket eventPacket) {
      
      
      
      if (this.hypixelSetting.getMode().equals("Hypixel")
         && hasDistance
         && KillAuraCubecraftUtil.isActive5()
         && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook s08PacketPlayerPosLook = (S08PacketPlayerPosLook)eventPacket.getPacket();
         if (!this.hasPacket) {
            GuiZeroCustomUtil.handleString("Teleport", "Glitched, disabling.", 1000L, GuiZeroModeType.INFO);
            this.toggle();
            this.toggle();
         }

         this.hasPacket = false;
         this.hasMode = false;
         this.thePlayer = 1.0;
         if (mc.thePlayer != null && mc.thePlayer.rotationYaw != -180.0F && mc.thePlayer.rotationPitch != 0.0F) {
            s08PacketPlayerPosLook.yaw = mc.thePlayer.rotationYaw;
            s08PacketPlayerPosLook.pitch = mc.thePlayer.rotationPitch;
            this.resetState2();
         }
      }
   }

   @Override
   public void onEnable() {
      
      
      activeState2 = true;
      this.floatValueArray = new float[]{0.46F, 0.46F, 0.46F};
      this.targetY = mc.thePlayer.posY;
      hasDistance = false;
      if (this.hypixelSetting.getMode().equals("Hypixel")) {
         if (KillAuraCubecraftUtil.isActive6()) {
            this.hasMode = false;
            this.thePlayer = 1.0;
            this.hasPacket = false;
         } else {
            GuiZeroCustomUtil.handleString(
               "Security Exception", "Hypixel Bypasses may only be exhibited on Hypixel", 2000L, GuiZeroModeType.SECURITY
            );
         }
      }
   }

   public static final Block resolveBlock(BlockPos pos2) {
      
      
      return mc.theWorld.getBlockState(pos2).getBlock();
   }

   public Teleport() {
      super("Teleport", "Right click to queue a teleport location.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.rightClickField = 0.0;
      this.targetY = 0.0;
      this.targetZ = 0.0;
      this.timerUtil = new TimerUtil();
      this.hypixelSetting = new ModeSetting("Mode", this, "Old", "Hypixel");
      this.floatValueArray = new float[]{0.42F, 0.7532F, 1.001336F, 1.1661092F, 1.2491871F, 1.1707871F, 1.015555F, 0.7850277F, 0.48071086F};
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   public void setTargetY(double targetY) {
      this.targetY = targetY;
   }

   public void setTargetZ(double targetZ) {
      this.targetZ = targetZ;
   }

   public MovingObjectPosition getMovingObjectPosition() {
      
      
      Vec3 vec = mc.thePlayer.getPositionEyes(mc.timer.renderPartialTicks);
      Vec3 vec2 = mc.thePlayer.getLook(mc.timer.renderPartialTicks);
      Vec3 vec3 = vec.addVector(vec2.xCoord * (150.0), vec2.yCoord * (150.0), vec2.zCoord * (150.0));
      return mc.thePlayer.worldObj.rayTraceBlocks(vec, vec3, false, false, true);
   }

   @Override
   public void renderOverlay() {
      
      
      
      if (this.isEnabled()) {
         if (!(mc.objectMouseOver.entityHit instanceof EntityLivingBase) && mc.thePlayer.ticksExisted > 10) {
            try {
               BlockPos pos3 = mc.objectMouseOver.getBlockPos();
               BlockPos pos4 = mc.objectMouseOver.getBlockPos();
               Block block2 = mc.theWorld.getBlockState(pos4).getBlock();

               label42: {
                  try {
                     if (block2.getMaterial() != Material.air && mc.theWorld.getWorldBorder().contains(pos4)) {
                        break label42;
                     }
                  } catch (Exception ex) {
                     throw ex;
                  }

                  this.hasWorldBorder = false;
                  return;
               }

               GL11.glPushMatrix();
               GL11.glRotatef(270.0F, 1.0F, 0.0F, 0.0F);
               mc.getRenderManager();
               GL11.glTranslatef(0.0F, 0.0F, pos3.getY() - (float)RenderManager.renderPosY + 1.05F);
               this.hasWorldBorder = true;
               Color color = new Color(ZeroDayClient.getIndex());
               Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue(), 80);
               mc.getRenderManager();
               mc.getRenderManager();
               mc.getRenderManager();
               mc.getRenderManager();
               GuiBackCreatingUtil.renderAngle2(
                  -((float)RenderManager.renderPosX - pos3.getX()),
                  (float)RenderManager.renderPosZ - pos3.getZ(),
                  -((float)RenderManager.renderPosX - pos3.getX()) + 1.0F,
                  (float)RenderManager.renderPosZ - pos3.getZ() - 1.0F,
                  1.0F,
                  -16777216,
                  color2.getRGB()
               );
               GL11.glPopMatrix();
            } catch (Exception ex2) {
            }
         }
      }
   }

   public void onMotion(EventMotion eventMotion) {
        if (!this.isEnabled()) {
            return;
        }
        try {
            if (Teleport.mc.thePlayer.getHeldItem() != null && Teleport.mc.thePlayer.getHeldItem().getItem() instanceof ItemFood) {
                return;
            }
            if (Teleport.mc.thePlayer.getHeldItem().getItem() instanceof ItemBlock) {
                return;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.hypixelSetting.getMode().equals("Hypixel") && KillAuraCubecraftUtil.isActive5()) {
            if (eventMotion.getState() == EventState.PRE && this.hasPacket) {
                Teleport.mc.thePlayer.setSpeed(0.0f);
                if (Teleport.mc.thePlayer.onGround) {
                    Teleport.mc.thePlayer.jump();
                    this.resetState2();
                } else {
                    Random random = new Random();
                    if (Teleport.mc.thePlayer.motionY < -0.4 + (double)(random.nextFloat() / 10.0f)) {
                        Teleport.mc.thePlayer.setPosition(Teleport.mc.thePlayer.posX, Teleport.mc.thePlayer.posY - (double)(new Random().nextFloat() / 100.0f), Teleport.mc.thePlayer.posZ);
                        this.hasMode = true;
                        this.thePlayer = 0.0;
                    }
                }
                if (this.hasMode && this.thePlayer == 0.0) {
                    Teleport.mc.thePlayer.motionY = 0.0;
                    this.resetState2();
                }
                if (this.hasMode) {
                    this.thePlayer = 0.0;
                }
            }
            if (eventMotion.getState() == EventState.PRE && hasDistance && !this.hasPacket) {
                double amountD = 0.0;
                double posX = Teleport.mc.thePlayer.posX;
                double amountD2 = Teleport.mc.thePlayer.posY + 0.2;
                amountD = Teleport.mc.thePlayer.posZ;
                EntityPlayerSP entityPlayerSP = Teleport.mc.thePlayer;
                int value = 1;
                while (value < 22) {
                    entityPlayerSP.setPosition(posX, amountD2, amountD);
                    if (entityPlayerSP.getDistance(this.rightClickField, this.targetY, this.targetZ) >= this.distance - entityPlayerSP.getDistance(this.rightClickField, (double)this.blockPos.getY() + 0.2, this.targetZ) / 10.0) {
                        hasDistance = false;
                        Teleport.mc.thePlayer.setPosition(posX, amountD2, amountD);
                        this.resetState2();
                        this.toggle();
                    }
                    posX = this.rightClickField - (this.rightClickField - ((double)this.blockPos.getX() + 0.5)) * ((double)value * 0.05);
                    if (NoFall.resolveAngle((Entity)entityPlayerSP) > 3.0f || (double)NoFall.resolveAngle((Entity)entityPlayerSP) == 0.0) {
                        amountD2 = this.targetY - (this.targetY - ((double)this.blockPos.getY() + 0.5)) * ((double)value * 0.05);
                    }
                    amountD = this.targetZ - (this.targetZ - ((double)this.blockPos.getZ() + 0.5)) * ((double)value * 0.05);
                    Teleport.mc.thePlayer.sendQueue.addToSendQueue((Packet)new C03PacketPlayer.C06PacketPlayerPosLook(posX + (double)(new Random().nextFloat() / 45.0f), amountD2 + (double)(new Random().nextFloat() / 59.0f), amountD + (double)(new Random().nextFloat() / 74.0f), Teleport.mc.thePlayer.rotationYaw + (new Random().nextFloat() * 5.0f - 2.5f), Teleport.mc.thePlayer.horseJumpPower + (new Random().nextFloat() * 5.0f - 2.5f), false));
                    this.resetState2();
                    ++value;
                }
                hasDistance = false;
                Teleport.mc.thePlayer.setPosition(posX, amountD2, amountD);
                this.resetState2();
                this.toggle();
                Teleport.mc.thePlayer.motionY = 0.0;
            }
        }
        if (Teleport.mc.thePlayer.ticksExisted > 10 && !(Teleport.mc.objectMouseOver.entityHit instanceof EntityLivingBase)) {
            if (this.timerUtil.hasReached(500.0f) && this.hasWorldBorder && Mouse.isButtonDown(1) && !Teleport.mc.thePlayer.isSneaking() && this.count == 0 && Teleport.mc.inGameHasFocus && this.getMovingObjectPosition().entityHit == null && !(Teleport.resolveBlock(this.getMovingObjectPosition().getBlockPos()) instanceof BlockChest)) {
                this.timerUtil.reset();
                eventMotion.setCancelled(true);
                this.blockPos = this.getMovingObjectPosition().getBlockPos();
                float posY = this.blockPos.getY();
                this.blockPos = new BlockPos((double)this.blockPos.getX(), Teleport.mc.thePlayer.posY, (double)this.blockPos.getZ());
                double[] dArray = new double[]{Teleport.mc.thePlayer.posX, Teleport.mc.thePlayer.posY, Teleport.mc.thePlayer.posZ};
                if (this.hypixelSetting.getMode().equals("Old")) {
                    Teleport.sendDistanceArray(dArray, this.blockPos);
                    this.resetState2();
                } else {
                    this.blockPos = new BlockPos((double)this.blockPos.getX(), (double)posY + 1.0, (double)this.blockPos.getZ());
                    if (Teleport.mc.thePlayer.getDistance((double)this.blockPos.getX(), Teleport.mc.thePlayer.posY, (double)this.blockPos.getZ()) > 100.0) {
                        return;
                    }
                    if (this.hypixelSetting.getMode().equals("Hypixel")) {
                        this.hasMode = false;
                        this.thePlayer = 1.0;
                        this.hasPacket = true;
                    }
                    this.distance = Teleport.mc.thePlayer.getDistance((double)this.blockPos.getX() + 0.5, (double)this.blockPos.getY() + 0.2, (double)this.blockPos.getZ() + 0.5);
                    this.rightClickField = Teleport.mc.thePlayer.posX;
                    this.targetY = Teleport.mc.thePlayer.posY + 0.2;
                    this.targetZ = Teleport.mc.thePlayer.posZ;
                    Class[] classArray = new Class[]{};
                    GuiZeroCustomUtil.handleString((String)"Teleport", (String)"This may take a moment.", (long)1000L, (GuiZeroModeType)GuiZeroModeType.INFO, (Class[])classArray);
                    hasDistance = true;
                }
                this.count = 5;
                eventMotion.setCancelled(false);
                this.resetState2();
            }
            if (this.count > 0) {
                --this.count;
            }
        }
    }
}
