package intent.zeroday.module.impl.combat;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventEntityPlayerSP;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.movement.Fly;
import intent.zeroday.module.impl.movement.LongJump;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Timer;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Criticals extends Module {
   public transient ModeSetting legitSetting;
   transient double coordVal;
   public static boolean activeState = false;
   transient int count;
   public transient int enabled2;
   public transient int count2;
   transient int count3;

   public static final Block resolveBlock(EntityPlayer player2, double amountD) {
      
      
      return mc.theWorld.getBlockState(new BlockPos(player2.posX, player2.posY - amountD, player2.posZ)).getBlock();
   }

   public Criticals() {
      super("Criticals", "Make every hit a critical hit.", 0, -1113857, Category.COMBAT);
      
      
      
      this.legitSetting = new ModeSetting("Mode", this, "Packet", "Hypixel", "Legit");
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.WATCHDOG, Module$StateType.GWEN);
      this.updateState13();
   }

   public void onEntityPlayerSP(EventEntityPlayerSP eventEntityPlayerSP) {
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      if (this.isEnabled()) {
         this.setDisplayName("Criticals \u00a77" + this.legitSetting.getMode());
         if (this.legitSetting.getMode().equals("Legit")
            && mc.thePlayer.onGround
            && mc.thePlayer.isSwingInProgress
            && mc.objectMouseOver != null
            && mc.objectMouseOver.typeOfHit == MovingObjectType.ENTITY) {
            mc.thePlayer.jump();
            this.resetState2();
         }
      }
   }

   public void onPacket(EventPacket eventPacket) {
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      
      if (mc.thePlayer != null) {
         if (ZeroDayClient.getKillAuraSOUTHWidget().isActive()
            && this.legitSetting.getMode().equals("Packet")
            && eventNetworkPacket.eventState == EventState.PRE) {
            C02PacketUseEntity c02PacketUseEntity = (C02PacketUseEntity)eventNetworkPacket.getPacket();
            if (c02PacketUseEntity.getAction() == Action.ATTACK) {
               sendPacketUpdate();
               this.resetState2();
            }
         }
      }
   }

   static final void sendPacketUpdate() {
      
      
      double[] doubleValArr;
      int length = (doubleValArr = new double[]{0.06, 0.0, 0.03, 0.0}).length;

      for (int idx = 0; idx < length; idx++) {
         double amountD = doubleValArr[idx];
         mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY + amountD, mc.thePlayer.posZ, false));
      }
   }

   @Override
   public void onEnable() {
      
      
      activeState = true;
      String str = KillAuraCubecraftUtil.getString();
      if (str.equals("mineplex.com")) {
         GuiZeroCustomUtil.handleString("Bypass Warning", "Criticals will eventually result in a gwen ban on mineplex.", 2000L, GuiZeroModeType.IMPORTANT);
      }
   }

   public void onMotion(EventMotion eventMotion) {
      
      
      
      if (this.legitSetting.getMode().equals("Hypixel") && eventMotion.getState() == EventState.PRE) {
         if (Speed.hasMotionZ
            || mc.gameSettings.keyBindJump.isKeyDown()
            || ZeroDayClient.computeObjectFromClass(Fly.class).isEnabled()
            || mc.thePlayer.fallDistance > 0.0F
            || !ZeroDayClient.computeObjectFromClass(KillAura.class).isEnabled()) {
            this.enabled2 = 4;
            this.count2 = 0;
            return;
         }

         boolean enabled = false;

         for (Entity entity2 : mc.theWorld.loadedEntityList) {
            if (entity2.getDistanceToEntity(mc.thePlayer) < 8.0F && !entity2.isInvisible() && entity2 instanceof EntityLivingBase && entity2 != mc.thePlayer) {
               enabled = true;
            }
         }

         if (!enabled) {
            this.enabled2 = 4;
            this.count2 = 0;
            return;
         }

         Random random = new Random();
         double amountD = random.nextDouble();
         amountD /= 100.0;
         if (resolveBlock(mc.thePlayer, 0.10000000149011612).isFullCube()
            && mc.thePlayer.onGround
            && Timer.timerSpeed == 1.0F
            && !Fly.hasCapabilities
            && !Speed.hasMotionZ
            && !LongJump.hasThePlayer) {
            if (this.enabled2 <= 0) {
               this.enabled2 = 0;
               eventMotion.setOnGround(false);
               this.count2++;
               if (this.count2 == 1) {
                  eventMotion.setOnGround(false);
                  eventMotion.setPosY(eventMotion.getPosY() + (0.05622340658365785) + amountD / (4.0));
               } else if (this.count2 == 2) {
                  eventMotion.setOnGround(false);
                  eventMotion.setPosY(eventMotion.getPosY() + (0.042970057436376) + amountD / (4.0));
               } else if (this.count2 == 3) {
                  eventMotion.setOnGround(false);
                  eventMotion.setPosY(eventMotion.getPosY() + (1.350640878568E-5) + amountD / (1.0E9));
               } else if (this.count2 >= 4) {
                  eventMotion.setOnGround(false);
                  eventMotion.setPosY(eventMotion.getPosY() + (1.500075685844E-4) + amountD / (1.0E8));
                  this.count2 = 0;
               }

               this.resetState2();
            } else {
               this.enabled2--;
            }
         } else if (this.count2 != 0) {
            this.enabled2 = 4;
            this.count2 = 0;
         }
      }
   }
}
