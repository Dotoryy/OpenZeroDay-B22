package intent.zeroday.module.impl.player;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.ModeSetting;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.util.BlockPos;

public final class NoFall extends Module {
   public transient ModeSetting cubeCraftSetting;
   public static boolean activeState = false;
   public static boolean activeState2 = false;
   public transient int packet;
   public transient boolean active;
   public static int count;
   public transient float onGround;
   transient int count2;
   private transient boolean donttakefalldamageField;
   public transient int count3;

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) throws InterruptedException {
      
      if (this.cubeCraftSetting.getMode().equals("NCP")
         && eventNetworkPacket.eventState == EventState.PRE
         && !(mc.thePlayer.fallDistance <= 3.0F)
         && !(resolveAngle(mc.thePlayer) > 3.0F)
         && !mc.thePlayer.isCollidedVertically
         && !mc.gameSettings.keyBindJump.isKeyDown()
         && activeState) {
         double posX = mc.thePlayer.posX;
         double posY = mc.thePlayer.posY;
         mc.thePlayer.setPosition(posX + (0.0), posY, 1.0E-13);
         this.resetState2();
      }
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      super.onMinecraft2(eventMinecraft);
   }


   public void resetState() {
   }

   private boolean isActive() {
      
      
      Block block2 = null;

      for (int idx = (int)(mc.thePlayer.posY + (0.5)); idx > 0; idx--) {
         Block block3 = mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, idx, mc.thePlayer.posZ)).getBlock();
         if (block3 != Blocks.air) {
            block2 = block3;
            break;
         }
      }

      return block2 != null && !(block2 instanceof BlockStairs) && !(block2 instanceof BlockSlab) && !(block2 instanceof BlockLiquid);
   }

   public void sendPacketUpdate() {
      
      
      if (mc.thePlayer.fallDistance > 2.0F && !mc.thePlayer.onGround) {
         mc.thePlayer.sendQueue.addToSendQueue(new C05PacketPlayerLook(mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch, true));
      }
   }

   public void onPacket(EventPacket eventPacket) {
      
      if (eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         this.packet = 50;
      }

      if (eventPacket.getPacket() instanceof S45PacketTitle && ((S45PacketTitle)eventPacket.getPacket()).getMessage() != null) {
         String unformattedText = ((S45PacketTitle)eventPacket.getPacket()).getMessage().getUnformattedText();
         if (unformattedText != null && unformattedText.toLowerCase().contains("prepare to fight")) {
            this.packet = 100;
         }
      }
   }

   public static final float resolveAngle(Entity entity2) {
      
      
      

      Entity entity3 = entity2;
      if (entity3.isCollidedVertically) {
         return 0.0F;
      }

      for (float posY = (float)entity2.posY; posY > 0.0F; posY--) {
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
         Block block4 = mc.theWorld.getBlockState(new BlockPos(entity2.posX, posY - 1.0F, entity2.posZ)).getBlock();
         boolean matchesType = block4 instanceof BlockAir;
         if (!matchesType) {
            int idFromBlock = Block.getIdFromBlock(block4);
            if (idFromBlock != 44 && Block.getIdFromBlock(block4) != 126) {
               for (int value : intValArr) {
                  if (Block.getIdFromBlock(block4) == value) {
                     return (float)(entity2.posY - posY - (1.0)) < 0.0F ? 0.0F : (float)(entity2.posY - posY - (1.0));
                  }
               }

               for (int value2 : intValArr2) {
                  if (Block.getIdFromBlock(block4) == value2) {
                     return (float)(entity2.posY - posY) < 0.0F ? 0.0F : (float)(entity2.posY - posY);
                  }
               }

               return (float)(entity2.posY - posY + block4.getBlockBoundsMaxY() - (1.0));
            }

            return (float)(entity2.posY - posY - (0.5)) < 0.0F ? 0.0F : (float)(entity2.posY - posY - (0.5));
         }
      }

      return 0.0F;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         if (this.cubeCraftSetting.getMode().equals("Hypixel")) {
            this.setDisplayName("NoFall \u00a77Hypixel");
            EntityPlayerSP player2 = mc.thePlayer;
            boolean condition = this.isActive() && player2.motionY < 0.0 && !player2.onGround;
            double posX = player2.posX;
            double posY = player2.posY;
            double posZ = player2.posZ;
            float yaw = player2.rotationYaw;
            float pitch = player2.rotationPitch;
            if (player2.onGround) {
               this.onGround = 0.0F;
            }

            if (this.packet > 0) {
               this.packet--;
            }

            if (condition) {
               double amountD = 4.5 - Math.min(2.0, Math.max(0.0, -player2.motionY * (2.0)));
               if (player2.fallDistance - this.onGround >= amountD) {
                  mc.thePlayer.sendQueue.addToSendQueueSilent(new C03PacketPlayer(true));
                  this.onGround = player2.fallDistance;
                  this.resetState2();
               }
            }
         }

         if (this.cubeCraftSetting.getMode().equals("Mineplex")) {
            this.setDisplayName("NoFall \u00a77Mineplex");
         }

         if (this.cubeCraftSetting.getMode().equals("CubeCraft")) {
            this.setDisplayName("NoFall \u00a77CubeCraft");
         }

         if (this.cubeCraftSetting.getMode().equals("AAC")) {
            this.setDisplayName("NoFall \u00a77AAC");
            if (mc.thePlayer.fallDistance >= 4.0F) {
               mc.thePlayer.onGround = true;
               if (mc.thePlayer.fallDistance > 15.0F) {
                  mc.thePlayer.motionY = !this.donttakefalldamageField ? (new Random().nextBoolean() ? 1.52F : 0.92F) : -9.0F;
               } else {
                  mc.thePlayer.motionY = !this.donttakefalldamageField ? (new Random().nextBoolean() ? 0.52F : 0.42F) : -9.0F;
               }

               this.resetState2();
               if (mc.thePlayer.motionY < (-0.5)) {
                  mc.thePlayer.motionX = 0.0;
                  mc.thePlayer.motionZ = 0.0;
               }

               if (mc.thePlayer.motionX == 0.0 && mc.thePlayer.motionZ == 0.0 && mc.thePlayer.onGround) {
                  mc.thePlayer.motionZ = 1.0499999999999998;
                  mc.thePlayer.motionX = 1.05;
               }

               mc.thePlayer.setSneaking(true);
            } else if (mc.thePlayer.fallDistance <= 0.2) {
               this.donttakefalldamageField = true;
            }
         }

         super.updateState();
      }
   }

   public void onNetworkPacket2(EventNetworkPacket eventNetworkPacket2) {
      
      if (eventNetworkPacket2.eventState != EventState.POST) {
         if (this.cubeCraftSetting.getMode().equals("AAC") && eventNetworkPacket2.getPacket() instanceof C03PacketPlayer) {
            ;
         }

         if (this.cubeCraftSetting.getMode().equals("Mineplex") && eventNetworkPacket2.getPacket() instanceof C03PacketPlayer) {
            C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)eventNetworkPacket2.getPacket();
            if (mc.thePlayer.fallDistance > 2.0F) {
               c03PacketPlayer.onGround = true;
               this.resetState2();
            }
         }

         if (this.cubeCraftSetting.getMode().equals("CubeCraft") && eventNetworkPacket2.getPacket() instanceof C03PacketPlayer) {
            C03PacketPlayer c03PacketPlayer2 = (C03PacketPlayer)eventNetworkPacket2.getPacket();
            if (mc.thePlayer.fallDistance > 2.656F && resolveAngle(mc.thePlayer) < 50.0F && !KillAura.hasAnimationTimer6) {
               c03PacketPlayer2.onGround = true;
               this.resetState2();
            }
         }
      }
   }

   public NoFall() {
      super("NoFall", "Don't take fall damage.", 49, -13638656, Category.PLAYER);
      
      
      
      this.donttakefalldamageField = false;
      this.cubeCraftSetting = new ModeSetting("Mode", this, "Hypixel", "Mineplex", "AAC", "CubeCraft");
      this.count2 = 0;
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.AAC, Module$StateType.CUBECRAFT);
      this.updateState13();
   }
}
