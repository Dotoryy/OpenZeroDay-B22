package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventBlockCollisionEvent;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.zerodays.Phase;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.util.MovementInput;

public final class Freecam extends Module {
   private transient double targetX;
   private transient double targetY;
   private transient float targetPitch;
   private transient double targetZ;
   private transient float targetYaw;
   private transient EntityOtherPlayerMP entityOtherPlayerMP;
   public static boolean activeState = false;

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (eventNetworkPacket.eventState == EventState.PRE
         && (
            eventNetworkPacket.getPacket() instanceof C03PacketPlayer
               || eventNetworkPacket.getPacket() instanceof C0BPacketEntityAction
               || eventNetworkPacket.getPacket() instanceof C0APacketAnimation
               || eventNetworkPacket.getPacket() instanceof C02PacketUseEntity
               || eventNetworkPacket.getPacket() instanceof C09PacketHeldItemChange
               || eventNetworkPacket.getPacket() instanceof C07PacketPlayerDigging
         )) {
         eventNetworkPacket.setCancelled(true);
      }
   }

   public void onBlockCollision(EventBlockCollisionEvent eventBlockCollisionEvent) {
      eventBlockCollisionEvent.getAxisAlignedBB();
   }

   @Override
   public void onEnable() {
      
      
      
      activeState = true;
      mc.thePlayer.noClip = true;
      this.targetX = mc.thePlayer.posX;
      this.targetY = mc.thePlayer.posY;
      this.targetZ = mc.thePlayer.posZ;
      this.targetYaw = mc.thePlayer.rotationYaw;
      this.targetPitch = mc.thePlayer.rotationPitch;
      this.entityOtherPlayerMP = new EntityOtherPlayerMP(mc.theWorld, mc.thePlayer.getGameProfile());
      this.entityOtherPlayerMP.clonePlayer(mc.thePlayer, true);
      this.entityOtherPlayerMP.setPosition(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
      this.entityOtherPlayerMP.rotationYawHead = mc.thePlayer.rotationYaw;
      this.entityOtherPlayerMP.rotationPitch = mc.thePlayer.rotationPitch;
      this.entityOtherPlayerMP.setSneaking(mc.thePlayer.isSneaking());
      mc.theWorld.addEntityToWorld(-1337, this.entityOtherPlayerMP);
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         mc.thePlayer.noClip = true;
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionY = 0.0;
         mc.thePlayer.motionZ = 0.0;
         double amountD = Math.abs(mc.thePlayer.moveForward) + Math.abs(mc.thePlayer.moveStrafing);
         if (amountD != 0.0) {
            mc.thePlayer.setSpeed(1.0F);
         }

         if (mc.gameSettings.keyBindSneak.pressed) {
            mc.thePlayer.motionY -= 1.0;
         } else if (mc.gameSettings.keyBindJump.pressed) {
            mc.thePlayer.motionY += 1.0;
         }

         double cosVal = Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F));
         double sinVal = Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F));
         double amountD2 = MovementInput.moveForward * (0.3) * cosVal;
         double amountD3 = amountD2 + MovementInput.moveStrafe * (0.3) * sinVal;
         double amountD4 = MovementInput.moveForward * (0.3) * sinVal;
         double amountD5 = amountD4 - MovementInput.moveStrafe * (0.3) * cosVal;
         if (mc.thePlayer.isCollidedHorizontally && !mc.thePlayer.isOnLadder() && !Phase.isActive()) {
            mc.thePlayer.setPosition(mc.thePlayer.posX + amountD3 * (10.0), mc.thePlayer.posY, mc.thePlayer.posZ + amountD5 * (10.0));
            this.resetState2();
         }
      }
   }

   public Freecam() {
      super("Freecam", "Look around the world outside of your body.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      
      activeState = false;
      mc.thePlayer.noClip = false;
      mc.thePlayer.capabilities.isFlying = false;
      mc.thePlayer.setPositionAndRotation(this.targetX, this.targetY, this.targetZ, this.targetYaw, this.targetPitch);
      this.resetState2();
      if (this.entityOtherPlayerMP != null) {
         mc.theWorld.removeEntity(this.entityOtherPlayerMP);
      }
   }
}
