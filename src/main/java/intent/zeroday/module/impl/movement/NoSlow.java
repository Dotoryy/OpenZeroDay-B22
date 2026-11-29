package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventPlayerLivingUpdate;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.ModeSetting;
import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class NoSlow extends Module {
   public transient ModeSetting vanillaSetting;
   transient boolean hasThePlayer;
   public static boolean activeState = false;
   transient Random random;

   public void onPacket(EventPacket eventPacket) {
      
      
      
      if (this.vanillaSetting.is("Hypixel")
         && mc.thePlayer != null
         && (
            eventPacket.getPacket() instanceof S30PacketWindowItems && mc.thePlayer.isBlocking()
               || eventPacket.getPacket() instanceof S30PacketWindowItems && mc.thePlayer.isEating()
         )) {
         eventPacket.setCancelled(true);
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
         mc.thePlayer.setEating(false);
         mc.thePlayer.stopUsingItem();
         this.hasThePlayer = false;
      }
   }

   public boolean isActive() {
      return mc.thePlayer.getHeldItem() != null
         && (
            mc.thePlayer.getHeldItem().getItem() instanceof ItemSword
               || mc.thePlayer.getHeldItem().getItem() == Items.bow
               || mc.thePlayer.getHeldItem().getItem() instanceof ItemFood
         );
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      if (eventNetworkPacket.getPacket() instanceof C08PacketPlayerBlockPlacement
         && this.isActive()
         && this.canAcceptC08PacketPlayerBlockPlacement((C08PacketPlayerBlockPlacement)eventNetworkPacket.getPacket())
         && eventNetworkPacket.eventState == EventState.PRE
         && this.vanillaSetting.is("Hypixel")) {
         KillAura.hasDistanceToEntity = true;
         this.hasThePlayer = true;
         eventNetworkPacket.setPacket(
            new C08PacketPlayerBlockPlacement(
               new BlockPos(this.getDistance(), this.getDistance(), this.getDistance()), 255, mc.thePlayer.getHeldItem(), 0.1F, 2.0F, 0.1F
            )
         );
         this.resetState2();
      }
   }

   public NoSlow() {
      super("NoSlow", "Walking while using items doesn't slow you down.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.vanillaSetting = new ModeSetting("Mode", this, "Hypixel", "NCP", "Vanilla");
      this.random = new Random();
      this.hasThePlayer = true;
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP, Module$StateType.CUBECRAFT);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      
      activeState = false;
      this.hasThePlayer = false;
      super.onDisable();
   }

   public double getDistance() {
      return -100.0F + this.random.nextFloat() * 200.0F;
   }

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      this.setDisplayName(this.name + " \u00a77" + this.vanillaSetting.getMode());
      if (this.vanillaSetting.is("NCP")) {
         if (mc.thePlayer.isBlocking() && mc.thePlayer.isMoving() && Speed.canAcceptDistance(0.42) && KillAura.entityLivingBase2 == null) {
            if (eventMotion.getState() == EventState.PRE) {
               this.hasThePlayer = false;
               mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
            } else {
               this.hasThePlayer = true;
               mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(mc.thePlayer.inventory.getCurrentItem()));
            }

            this.resetState2();
         }
      } else if (this.vanillaSetting.is("Hypixel")
         && mc.thePlayer.isBlocking()
         && mc.thePlayer.isMoving()
         && Speed.canAcceptDistance(0.42)
         && KillAura.entityLivingBase2 == null) {
         if (eventMotion.getState() != EventState.PRE && !this.hasThePlayer) {
            this.hasThePlayer = true;
            mc.thePlayer
               .sendQueue
               .addToSendQueue(
                  new C08PacketPlayerBlockPlacement(
                     new BlockPos(this.getDistance(), this.getDistance(), this.getDistance()), 255, mc.thePlayer.getHeldItem(), 0.1F, 2.0F, 0.1F
                  )
               );
         }

         this.resetState2();
      }
   }

   public boolean canAcceptC08PacketPlayerBlockPlacement(C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlac) {
      BlockPos pos = c08PacketPlayerBlockPlac.getPosition();
      return pos.getX() == -1 && pos.getY() == -1 && pos.getZ() == -1;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public void onPlayerLivingUpdate(EventPlayerLivingUpdate eventPlayerLivingUpdate) {
      if (this.isEnabled()) {
         eventPlayerLivingUpdate.setCancelled(true);
         if (mc.thePlayer.isMoving()) {
            this.resetState2();
         }
      }
   }
}
