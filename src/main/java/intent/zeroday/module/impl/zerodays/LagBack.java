package intent.zeroday.module.impl.zerodays;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.movement.HighJump;
import intent.zeroday.module.impl.movement.LongJump;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import net.minecraft.block.BlockAir;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Timer;

public final class LagBack extends Module {
   public static boolean hasThePlayer = false;
   public static boolean activeState = false;
   public transient int packet;
   public transient ModeSetting shulkerSetting;
   public static boolean activeState2 = false;
   public transient NumberSetting fallDistanceSetting;

   public LagBack() {
      super("LagBack", "Basically NoVoid with more settings.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.shulkerSetting = new ModeSetting("Mode", "NoVoid", this, "NoVoid", "Bounce", "Shulker");
      this.fallDistanceSetting = new NumberSetting("FallDistance", 5.0, 1.0, 20.0, 1.0, this);
      this.packet = 0;
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
      hasThePlayer = true;
   }

   public void onPacket(EventPacket eventPacket) {
      if (eventPacket.isPre() && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         this.packet++;
      }
   }

   @Override
   public void updateState() {
      
      
      
      
      
      if (this.isEnabled()) {
         boolean enabled = true;
         if (mc.thePlayer.capabilities.isCreativeMode || mc.thePlayer.capabilities.isFlying || mc.thePlayer.capabilities.allowFlying || LongJump.hasThePlayer) {
            return;
         }

         for (int idx = (int)(mc.thePlayer.posY - (1.0)); idx > 0; idx--) {
            if (!(mc.theWorld.getBlockState(new BlockPos(mc.thePlayer.posX, idx, mc.thePlayer.posZ)).getBlock() instanceof BlockAir)) {
               enabled = false;
            }
         }

         this.setDisplayName("LagBack \u00a77" + this.fallDistanceSetting.getValue());
         if (enabled && hasThePlayer && !mc.thePlayer.onGround && this.shulkerSetting.getMode().equals("Bounce")) {
            mc.thePlayer.motionY = 0.5;
            mc.thePlayer.fallDistance = 0.0F;
            hasThePlayer = false;
            this.resetState2();
         }

         if (this.shulkerSetting.is("NoVoid")) {
            if (mc.thePlayer.onGround) {
               this.packet = 0;
            }

            if (enabled && hasThePlayer && !mc.thePlayer.onGround && this.packet < 1) {
               if (!KillAuraCubecraftUtil.isActive5()) {
                  mc.thePlayer.motionY *= 0.5;
               } else {
                  Timer.timerSpeed = 0.435153F;
                  mc.thePlayer.sendQueue.addToSendQueueSilent(new C04PacketPlayerPosition());
               }

               this.resetState2();
            } else if (Timer.timerSpeed < 1.0F && KillAuraCubecraftUtil.isActive5()) {
               Timer.timerSpeed = 1.0F;
            }
         }

         if (enabled && hasThePlayer && !mc.thePlayer.onGround && this.shulkerSetting.getMode().equals("Shulker")) {
            mc.thePlayer.motionY = 0.1;
            this.resetState2();
         }

         if (enabled
            && hasThePlayer
            && !mc.thePlayer.onGround
            && this.shulkerSetting.getMode().equals("Hypixel")
            && !HighJump.activeState
            && !((HighJump)ZeroDayClient.resolveModule("HighJump")).jumpalothigherthannormalField) {
            mc.thePlayer
               .sendQueue
               .addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + (12.10005), mc.thePlayer.posZ, true));
            mc.thePlayer.fallDistance = 0.0F;
            this.resetState2();
         }

         if (mc.thePlayer.onGround && ZeroDayClient.computeObjectFromClass(HighJump.class).jumpalothigherthannormalField) {
            ZeroDayClient.computeObjectFromClass(HighJump.class).jumpalothigherthannormalField = false;
         }

         if (mc.thePlayer.fallDistance >= this.fallDistanceSetting.getValue()) {
            hasThePlayer = true;
         } else {
            hasThePlayer = false;
         }
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
