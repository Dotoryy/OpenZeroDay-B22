package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventBlockCollision;
import intent.zeroday.event.impl.EventBlockCollisionEvent;
import intent.zeroday.event.impl.EventPushOutOf;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventPlayerIsEntity;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.ModeSetting;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockHopper;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;

public final class Phase extends Module {
   public static boolean activeState = false;
   public static boolean activeState2;
   public transient ModeSetting nCPSetting;

   public void onMotion(EventMotion eventMotion) {
      
      if (this.nCPSetting.getMode().equals("Vanilla") && eventMotion.getState() == EventState.PRE) {
         mc.thePlayer.stepHeight = 0.0F;
         double cosVal = Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F));
         double sinVal = Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F));
         double amountD = MovementInput.moveForward * (0.3) * cosVal + MovementInput.moveStrafe * (0.3) * sinVal;
         double amountD2 = MovementInput.moveForward * (0.3) * sinVal - MovementInput.moveStrafe * (0.3) * cosVal;
         if (mc.thePlayer.isCollidedHorizontally && !mc.thePlayer.isOnLadder()) {
            mc.thePlayer
               .sendQueue
               .addToSendQueueSilent(new C04PacketPlayerPosition(mc.thePlayer.posX + amountD, mc.thePlayer.posY, mc.thePlayer.posZ + amountD2, false));
            mc.thePlayer
               .sendQueue
               .addToSendQueueSilent(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + (3.0), mc.thePlayer.posZ, false));
            mc.thePlayer.setPosition(mc.thePlayer.posX + amountD, mc.thePlayer.posY, mc.thePlayer.posZ + amountD2);
            this.resetState2();
         }
      }
   }

   private void sendDistance(double posX, double posY, double posZ, boolean enabled) {
      
      
      mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(posX, posY, posZ, enabled));
   }

   public void onBlockCollision(EventBlockCollisionEvent eventBlockCollisionEvent) {
      if (this.nCPSetting.getMode().equals("NCP")
         && eventBlockCollisionEvent.getAxisAlignedBB() != null
         && eventBlockCollisionEvent.getAxisAlignedBB().maxY > mc.thePlayer.boundingBox.minY
         && mc.thePlayer.isSneaking()) {
         eventBlockCollisionEvent.setAxisAlignedBB((AxisAlignedBB)null);
         this.resetState2();
      }
   }

   public void onPlayerMove(EventPlayerMove eventPlayerMove) {
      if (this.nCPSetting.getMode().equals("Vanilla") && mc.thePlayer.isMoving()) {
         eventPlayerMove.setY(mc.thePlayer.motionY = 0.0);
         mc.thePlayer.setSpeed(0.3F);
         this.resetState2();
      }
   }

   public void onPushOutOf(EventPushOutOf eventPushOutOf) {
      eventPushOutOf.setCancelled(true);
      this.resetState2();
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (eventNetworkPacket.eventState != EventState.POST) {
         if (this.nCPSetting.getMode().equals("Velt") && eventNetworkPacket.getPacket() instanceof S08PacketPlayerPosLook) {
            S08PacketPlayerPosLook s08PacketPlayerPosLook = (S08PacketPlayerPosLook)eventNetworkPacket.getPacket();
            if (s08PacketPlayerPosLook != null) {
               eventNetworkPacket.setPacket(
                  new S08PacketPlayerPosLook(s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ(), mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch, s08PacketPlayerPosLook.getEntrySet())
               );
               this.resetState2();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
      double yaw = mc.thePlayer.rotationYaw;
      if (this.nCPSetting.getMode().equals("NCP")) {
         mc.thePlayer
            .setEntityBoundingBox(
               mc.thePlayer
                  .getEntityBoundingBox()
                  .offset(
                     (0.006) * Math.cos(Math.toRadians(yaw + (90.0))),
                     0.0,
                     (0.006) * Math.sin(Math.toRadians(yaw + (90.0)))
                  )
            );
         this.resetState2();
      }
   }

   public static final boolean isActive() {
      
      
      

      for (int idx = MathHelper.floor_double(mc.thePlayer.boundingBox.minX); idx < MathHelper.floor_double(mc.thePlayer.boundingBox.maxX) + 1; idx++) {
         for (int idx2 = MathHelper.floor_double(mc.thePlayer.boundingBox.minY); idx2 < MathHelper.floor_double(mc.thePlayer.boundingBox.maxY) + 1; idx2++) {
            for (int idx3 = MathHelper.floor_double(mc.thePlayer.boundingBox.minZ); idx3 < MathHelper.floor_double(mc.thePlayer.boundingBox.maxZ) + 1; idx3++) {
               Block block2 = mc.theWorld.getBlockState(new BlockPos(idx, idx2, idx3)).getBlock();
               if (block2 != null && !(block2 instanceof BlockAir)) {
                  AxisAlignedBB box = block2.getCollisionBoundingBox(
                     mc.theWorld, new BlockPos(idx, idx2, idx3), mc.theWorld.getBlockState(new BlockPos(idx, idx2, idx3))
                  );
                  if (block2 instanceof BlockHopper) {
                     box = new AxisAlignedBB(idx, idx2, idx3, idx + 1, idx2 + 1, idx3 + 1);
                  }

                  if (box != null && mc.thePlayer.boundingBox.intersectsWith(box)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   @Override
   public void updateState() {
      
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            boolean enabled2 = this.nCPSetting.getMode().equals("Vanilla");
            if (enabled2) {
               this.setDisplayName("Phase \u00a77Vanilla");
            }

            boolean enabled3 = this.nCPSetting.getMode().equals("Velt");
            if (enabled3) {
               this.setDisplayName("Phase \u00a77Velt");
               if (mc.thePlayer.isCollidedHorizontally) {
                  double amountD = -MathHelper.sin(mc.thePlayer.getDirection()) * 2.0F;
                  double amountD2 = MathHelper.cos(mc.thePlayer.getDirection()) * 2.0F;
                  this.sendDistance(mc.thePlayer.posX + amountD, mc.thePlayer.posY, mc.thePlayer.posZ + amountD2, false);
                  this.sendDistance(mc.thePlayer.posX + amountD, mc.theWorld.getActualHeight(), mc.thePlayer.posZ + amountD2, true);
                  mc.thePlayer.setPosition(mc.thePlayer.posX + amountD, mc.thePlayer.posY, mc.thePlayer.posZ + amountD2);
                  this.resetState2();
               }
            }

            boolean enabled4 = this.nCPSetting.getMode().equals("NCP");
            if (enabled4) {
               this.setDisplayName("Phase \u00a77NCP");
               boolean sneaking = mc.thePlayer.isSneaking();
               if (sneaking && isActive()) {
                  double yaw = mc.thePlayer.rotationYaw;
                  mc.thePlayer
                     .setEntityBoundingBox(
                        mc.thePlayer
                           .getEntityBoundingBox()
                           .offset(
                              (0.2) * Math.cos(Math.toRadians(yaw + (90.0))),
                              0.0,
                              (0.2) * Math.sin(Math.toRadians(yaw + (90.0)))
                           )
                     );
                  this.resetState2();
               }
            }
         }
   }

   public void onBlockCollision2(EventBlockCollision eventBlockCollision) {
      if (this.nCPSetting.getMode().equals("Vanilla")
         && mc.thePlayer.isCollidedHorizontally
         && eventBlockCollision.getEntity() == mc.thePlayer
         && eventBlockCollision.getAxisAlignedBB() != null
         && eventBlockCollision.getEventMotionBlockPos().getCoordVal() >= mc.thePlayer.getEntityBoundingBox().minY) {
         eventBlockCollision.setAxisAlignedBB((net.minecraft.util.AxisAlignedBB) null);
         this.resetState2();
      }
   }

   public Phase() {
      super("Phase", "Walk through walls.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.nCPSetting = new ModeSetting("Mode", this, "Vanilla", "Velt", "NCP");
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.WATCHDOG);
      this.updateState13();
   }

   public void onPlayerIsEntity(EventPlayerIsEntity eventPlayerIsEntity) {
      eventPlayerIsEntity.setCancelled(true);
      this.resetState2();
   }

   public boolean isActive2() {
      
      
      

      for (int idx = MathHelper.floor_double(mc.thePlayer.boundingBox.minX); idx < MathHelper.floor_double(mc.thePlayer.boundingBox.maxX) + 1; idx++) {
         for (int idx2 = MathHelper.floor_double(mc.thePlayer.boundingBox.minY); idx2 < MathHelper.floor_double(mc.thePlayer.boundingBox.maxY) + 1; idx2++) {
            for (int idx3 = MathHelper.floor_double(mc.thePlayer.boundingBox.minZ); idx3 < MathHelper.floor_double(mc.thePlayer.boundingBox.maxZ) + 1; idx3++) {
               Block block3 = mc.thePlayer.getEntityWorld().getBlockState(new BlockPos(idx, idx2, idx3)).getBlock();
               if (block3 != null && !(block3 instanceof BlockAir)) {
                  AxisAlignedBB box2 = block3.getCollisionBoundingBox(
                     mc.theWorld, new BlockPos(idx, idx2, idx3), mc.theWorld.getBlockState(new BlockPos(idx, idx2, idx3))
                  );
                  if (block3 instanceof BlockHopper) {
                     box2 = new AxisAlignedBB(idx, idx2, idx3, idx + 1, idx2 + 1, idx3 + 1);
                  }

                  if (box2 != null && mc.thePlayer.boundingBox.intersectsWith(box2)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      
      if (mc.thePlayer.isSneaking() && isActive() && this.nCPSetting.getMode().equals("NCP")) {
         double yaw = mc.thePlayer.rotationYaw;
         mc.thePlayer
            .setEntityBoundingBox(
               mc.thePlayer
                  .getEntityBoundingBox()
                  .offset(
                     (0.2) * Math.cos(Math.toRadians(yaw + (90.0))), 0.0, (0.2) * Math.sin(Math.toRadians(yaw + (90.0)))
                  )
            );
         this.resetState2();
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
      mc.thePlayer.stepHeight = 0.625F;
   }
}
