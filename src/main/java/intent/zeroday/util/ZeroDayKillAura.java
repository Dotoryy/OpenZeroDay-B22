package intent.zeroday.util;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.movement.KeepSneak;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.util.MathHelper;

public final class ZeroDayKillAura {
   
   
   public transient float prevCameraPitch;
   
   public transient float targetYaw;
   public transient boolean active;
   public transient EntityOtherPlayerMP entityOtherPlayerMP = null;

   public void updateState() {
      ZeroDayClient.minecraft.theWorld.loadedEntityList.stream().filter(this::canAcceptEntity).forEach(this::updateEntity);
   }

   

   

   public float[] resolveAngleArray(Entity entity2) {
      if (entity2 == null) {
         return null;
      }

      double deltaX = entity2.posX - ZeroDayClient.minecraft.thePlayer.posX;
      double deltaY = (entity2.boundingBox.minY + entity2.boundingBox.maxY) / (2.0)
         - (ZeroDayClient.minecraft.thePlayer.posY + ZeroDayClient.minecraft.thePlayer.getEyeHeight());
      double deltaZ = entity2.posZ - ZeroDayClient.minecraft.thePlayer.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793));
      return new float[]{
         ZeroDayClient.minecraft.thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(amountF - ZeroDayClient.minecraft.thePlayer.rotationYaw),
         ZeroDayClient.minecraft.thePlayer.rotationPitch + MathHelper.wrapAngleTo180_float(amountF2 - ZeroDayClient.minecraft.thePlayer.rotationPitch)
      };
   }

   private boolean canAcceptEntity(Entity entity3) {
      return this.entityOtherPlayerMP == null
         || ZeroDayClient.minecraft.thePlayer.getDistanceToEntity(entity3) <= ZeroDayClient.minecraft.thePlayer.getDistanceToEntity(this.entityOtherPlayerMP);
   }

   

   private void updateEntity(Entity entity4) {
      EntityOtherPlayerMP entityOtherPlayerMP2 = this.entityOtherPlayerMP = (EntityOtherPlayerMP)entity4;
   }

   public float transformAngle(float amountF, float amountF2, float amountF3) {
      float amountF4 = amountF2 - amountF;
      if (amountF4 > amountF3) {
         amountF4 = amountF3;
      } else if (amountF4 < -amountF3) {
         amountF4 = -amountF3;
      }

      return amountF + amountF4;
   }

   public boolean canAcceptEntity2(Entity entity5) {
      
      
      
      
      EntityPlayerSP player2 = ZeroDayClient.minecraft.thePlayer;
         if (player2 == null) {
            return false;
         }

         if (entity5 == null) {
            return false;
         }

         EntityPlayerSP player3 = ZeroDayClient.minecraft.thePlayer;
         if (player3 == entity5) {
            return false;
         }

         int ticksExisted = entity5.ticksExisted;
         if (ticksExisted < 40) {
            return false;
         }

         boolean entityAlive = ZeroDayClient.minecraft.thePlayer.isEntityAlive();
         if (!entityAlive) {
            return false;
         }

         boolean isDead = ZeroDayClient.minecraft.thePlayer.isDead;
         if (isDead) {
            return false;
         }

         boolean entityAlive2 = entity5.isEntityAlive();
         if (!entityAlive2) {
            return false;
         }

         boolean isDead2 = entity5.isDead;
         if (isDead2) {
            return false;
         }

         double amountD;
         int value = (
                  amountD = ZeroDayClient.minecraft.thePlayer.getDistanceToEntity(entity5)
                     - ((KillAura)ZeroDayClient.resolveModule("KillAura")).rangeSetting.getValue()
               )
               == 0.0
            ? 0
            : (amountD < 0.0 ? -1 : 1);
         if (value > 0) {
            return false;
         }

         boolean invisible = entity5.isInvisible();
         if (invisible && !KillAura.activeState3) {
            return false;
         }

         if (entity5 instanceof EntityPlayer) {
            EntityPlayer player4;
            boolean enabled = this.canAcceptEntityPlayer(player4 = (EntityPlayer)entity5);
            if (!enabled) {
               return false;
            }
         }

         String players = KillAura.players;
         String str = "all";
         String str2 = players;
         if (str2 == str && !(entity5 instanceof EntityPlayer) && !(entity5 instanceof EntityAnimal) && !(entity5 instanceof EntityMob)) {
            return false;
         }

         players = KillAura.players;
         String str3 = "mobs";
         String str4 = players;
         if (str4 == str3 && !(entity5 instanceof EntityAnimal) && !(entity5 instanceof EntityMob)) {
            return false;
         }

         if (KillAura.players == "players") {
            boolean matchesType = entity5 instanceof EntityPlayer;
            if (!matchesType) {
               return false;
            }
         }

         return true;
   }

   public void updateEntity2(Entity entity6) {
      float[] floatValArr = this.resolveAngleArray(entity6);
      if (floatValArr != null) {
         this.targetYaw = this.transformAngle(ZeroDayClient.minecraft.thePlayer.prevRotationYaw, floatValArr[0], 55.0F);
         this.prevCameraPitch = this.transformAngle(ZeroDayClient.minecraft.thePlayer.prevCameraPitch, floatValArr[1], 80.0F);
      }
   }

   public boolean canAcceptEntityPlayer(EntityPlayer player5) {
      return player5.getTotalArmorValue() != 0;
   }

   public void sendEntity(Entity entity7) {
      
      
      
      if (KeepSneak.hasThePlayer) {
         ZeroDayClient.minecraft.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ZeroDayClient.minecraft.thePlayer, Action.STOP_SNEAKING));
      }

      boolean onGround = ZeroDayClient.minecraft.thePlayer.onGround;
      this.updateState2();
      ZeroDayClient.minecraft.thePlayer.swingItem();
      ZeroDayClient.minecraft.playerController.processEntityPlayer(ZeroDayClient.minecraft.thePlayer, entity7);
      if (ZeroDayClient.minecraft.thePlayer.ticksExisted % 5 == 0 && onGround) {
         ZeroDayClient.minecraft.thePlayer.onGround = true;
      }
   }

   public void updateState2() {
      if (ZeroDayClient.minecraft.thePlayer.isSprinting()) {
         if (ZeroDayClient.minecraft.thePlayer.isSwingInProgress && !ZeroDayClient.minecraft.gameSettings.keyBindSprint.pressed) {
            ZeroDayClient.minecraft.gameSettings.keyBindSprint.pressed = true;
         }

         if (!ZeroDayClient.minecraft.thePlayer.isSwingInProgress) {
         }
      } else {
         if (ZeroDayClient.minecraft.thePlayer.isSwingInProgress) {
         }

         if (!ZeroDayClient.minecraft.thePlayer.isSwingInProgress && ZeroDayClient.minecraft.gameSettings.keyBindSprint.pressed) {
            ZeroDayClient.minecraft.gameSettings.keyBindSprint.pressed = false;
         }
      }
   }
}
