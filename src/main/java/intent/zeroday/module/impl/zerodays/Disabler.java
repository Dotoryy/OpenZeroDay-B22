package intent.zeroday.module.impl.zerodays;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.module.impl.player.Scaffold;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.util.ArrayDeque;
import java.util.Queue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public final class Disabler extends Module {
   public transient long lastTimeMs;
   public transient BooleanSetting booleanSetting;
   public static boolean activeState = false;
   public transient TimerUtil timerUtil;
   public transient Queue<Packet<?>> queue;
   transient int packet;
   public transient boolean hasNetworkManager;
   public transient ModeSetting watchdogSetting;
   public transient TimerUtil timerUtil2;

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      
      if (eventMotion.getState() == EventState.PRE) {
         if (this.watchdogSetting.getMode().equals("Hypixel")) {
            if (!this.hasNetworkManager) {
               if (Speed.canAcceptDistance(0.001) && mc.thePlayer.isCollidedVertically) {
                  double posX = mc.thePlayer.posX;
                  double posY = mc.thePlayer.posY;
                  double posZ = mc.thePlayer.posZ;
                  mc.thePlayer.sendQueue.getNetworkManager().processPacket2(new C04PacketPlayerPosition(posX, posY, posZ, true));
                  mc.thePlayer
                     .sendQueue
                     .getNetworkManager()
                     .processPacket2(new C04PacketPlayerPosition(posX, posY + (0.30457), posZ, true));
                  mc.thePlayer
                     .sendQueue
                     .getNetworkManager()
                     .processPacket2(new C04PacketPlayerPosition(posX, posY + (0.19687), posZ, true));
                  mc.thePlayer
                     .sendQueue
                     .getNetworkManager()
                     .processPacket2(new C04PacketPlayerPosition(posX, posY + (0.05775), posZ, true));
                  this.hasNetworkManager = true;
                  GuiZeroCustomUtil.handleString("Disabler", "Wait a moment", 1500L, GuiZeroModeType.INFO);
                  this.resetState2();
               }
            } else {
               mc.thePlayer.motionX = 0.0;
               mc.thePlayer.motionY = 0.0;
               mc.thePlayer.motionZ = 0.0;
               mc.thePlayer.jumpMovementFactor = 0.0F;
               mc.thePlayer.noClip = true;
               mc.thePlayer.onGround = false;
               this.resetState2();
            }
         }

         if (this.watchdogSetting.is("Watchdog") && !Daemon.hasEventState && KillAuraCubecraftUtil.isActive5()) {
            if (this.timerUtil2.hasTimeElapsed(120L, true)) {
               while (!this.queue.isEmpty()) {
                  mc.thePlayer.sendQueue.addToSendQueueSilent(this.queue.poll());
               }

               this.timerUtil2.reset();
            }

            if (mc.thePlayer != null && mc.thePlayer.ticksExisted == 7) {
               mc.thePlayer.sendQueue.addToSendQueueSilent(new C0BPacketEntityAction(mc.thePlayer, Action.STOP_SPRINTING));
            }
         }

         if (this.watchdogSetting.getMode().equals("OldWatchdog") && !Daemon.hasEventState && KillAuraCubecraftUtil.isActive5()) {
            if (this.timerUtil2.hasTimeElapsed(1000L, true) && this.queue.peek() != null) {
               Object target = null;
               mc.thePlayer.sendQueue.addToSendQueueSilent(this.queue.poll());
            }

            if (this.timerUtil.hasTimeElapsed(1500L, true)) {
               while (this.queue.peek() != null) {
                  Object target2 = null;
                  mc.thePlayer.sendQueue.addToSendQueueSilent(this.queue.poll());
               }
            }
         }
      }
   }

   @Override
   public void updateState() {
      if (this.isEnabled()) {
         this.setDisplayName("Disabler\u00a77 " + this.watchdogSetting.getMode());
      }
   }

   public void onPacket(EventPacket eventPacket) {
      
      
      
      
      
      if (this.watchdogSetting.getMode().equals("Watchdog")
         && !Daemon.hasEventState
         && KillAuraCubecraftUtil.isActive5()
         && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook s08PacketPlayerPosLook = (S08PacketPlayerPosLook)eventPacket.getPacket();
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C04PacketPlayerPosition(s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ(), false));
         mc.thePlayer.motionX = mc.thePlayer.motionY = mc.thePlayer.motionZ = 0.0;
         mc.thePlayer.setPosition(s08PacketPlayerPosLook.getX(), s08PacketPlayerPosLook.getY(), s08PacketPlayerPosLook.getZ());
         mc.thePlayer.prevPosX = mc.thePlayer.posX;
         mc.thePlayer.prevPosY = mc.thePlayer.posY;
         mc.thePlayer.prevPosZ = mc.thePlayer.posZ;
         mc.displayGuiScreen(null);
         eventPacket.setCancelled(true);
      }

      if (this.watchdogSetting.is("OldWatchdog") && !Daemon.hasEventState && KillAuraCubecraftUtil.isActive5()) {
         if (!KillAuraCubecraftUtil.isActive5()) {
            return;
         }

         if (eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
            this.packet = 0;
         }
      }

      if (this.watchdogSetting.is("Hypixel") && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook s08PacketPlayerPosLook2 = (S08PacketPlayerPosLook)eventPacket.getPacket();
         s08PacketPlayerPosLook2.yaw = mc.thePlayer.rotationYaw;
         s08PacketPlayerPosLook2.pitch = mc.thePlayer.rotationPitch;
         if (this.hasNetworkManager) {
            GuiZeroCustomUtil.handleString("Disabler", "GO! GO! GO!", 1500L, GuiZeroModeType.IMPORTANT);
            this.toggle();
         }
      }
   }

   @Override
   public void onEnable() {
      
      
      
      activeState = true;
      if (this.watchdogSetting.getMode().equals("Hypixel")) {
         if (Speed.canAcceptDistance(0.001) && mc.thePlayer.isCollidedVertically) {
            double posX = mc.thePlayer.posX;
            
            double posY = mc.thePlayer.posY;
            
            double posZ = mc.thePlayer.posZ;
            mc.thePlayer.sendQueue.getNetworkManager().processPacket2(new C04PacketPlayerPosition(posX, posY + (0.30457), posZ, true));
            mc.thePlayer.sendQueue.getNetworkManager().processPacket2(new C04PacketPlayerPosition(posX, posY + (0.19687), posZ, true));
            mc.thePlayer.sendQueue.getNetworkManager().processPacket2(new C04PacketPlayerPosition(posX, posY + (0.05775), posZ, true));
            this.hasNetworkManager = true;
            GuiZeroCustomUtil.handleString("Disabler", "Wait a moment", 1500L, GuiZeroModeType.INFO);
            this.resetState2();
         } else {
            this.hasNetworkManager = false;
         }
      }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      
      if (eventNetworkPacket.eventState != EventState.POST) {
         if (mc.thePlayer != null) {
            if (eventNetworkPacket.getPacket() != null) {
               if (this.watchdogSetting.getMode().equals("Watchdog") && !Daemon.hasEventState && KillAuraCubecraftUtil.isActive5()) {
                  if (mc.thePlayer.getTicksExisted() < 70 && eventNetworkPacket.getPacket() instanceof C03PacketPlayer) {
                     eventNetworkPacket.setCancelled(true);
                  }

                  if (eventNetworkPacket.getPacket() instanceof C0BPacketEntityAction) {
                     eventNetworkPacket.setCancelled(true);
                  }

                  if (eventNetworkPacket.getPacket() instanceof C03PacketPlayer) {
                     C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)eventNetworkPacket.getPacket();
                     if (!mc.thePlayer.isUsingItem() && !c03PacketPlayer.isMoving()) {
                        eventNetworkPacket.setCancelled(true);
                     }
                  }

                  if (eventNetworkPacket.getPacket() instanceof C05PacketPlayerLook) {
                     C05PacketPlayerLook c05PacketPlayerLook = (C05PacketPlayerLook)eventNetworkPacket.getPacket();
                     if (!mc.thePlayer.isOnGround()) {
                        eventNetworkPacket.setCancelled(true);
                        mc.thePlayer
                           .sendQueue
                           .addToSendQueueSilent(new C04PacketPlayerPosition(c05PacketPlayerLook.getPositionX(), c05PacketPlayerLook.getPositionY(), c05PacketPlayerLook.getPositionZ(), false));
                     }
                  }

                  if (mc.getNetHandler().doneLoadingTerrain
                     && (
                        eventNetworkPacket.getPacket() instanceof C00PacketKeepAlive
                           || eventNetworkPacket.getPacket() instanceof C03PacketPlayer
                           || eventNetworkPacket.getPacket() instanceof C0FPacketConfirmTransaction
                     )) {
                     this.queue.add(eventNetworkPacket.getPacket());
                     eventNetworkPacket.setCancelled(true);
                     this.resetState2();
                  }

                  if (mc.thePlayer.ticksExisted % 4 == 0) {
                     mc.thePlayer.sendQueue.addToSendQueueSilent(new C0CPacketInput());
                  }
               }

               if (this.watchdogSetting.is("OldWatchdog") && !Daemon.hasEventState && KillAuraCubecraftUtil.isActive5()) {
                  if (eventNetworkPacket.getPacket() instanceof C0FPacketConfirmTransaction) {
                     C0FPacketConfirmTransaction c0FPacketConfirmTransact = (C0FPacketConfirmTransaction)eventNetworkPacket.getPacket();
                     this.queue.add(eventNetworkPacket.getPacket());
                     eventNetworkPacket.setCancelled(true);
                     this.resetState2();
                  }

                  if (eventNetworkPacket.getPacket() instanceof C00PacketKeepAlive) {
                     this.queue.add(eventNetworkPacket.getPacket());
                     eventNetworkPacket.setCancelled(true);
                     this.resetState2();
                  }

                  Packet packet = eventNetworkPacket.getPacket();
                  if (ZeroDayClient.computeObjectFromClass(Scaffold.class).isActive6() || mc.thePlayer.onGround) {
                     return;
                  }

                  if (packet instanceof C03PacketPlayer) {
                     this.packet++;
                  }
               }

               if (eventNetworkPacket.getPacket() instanceof C03PacketPlayer
                  && this.watchdogSetting.getMode().equals("Hypixel")
                  && this.hasNetworkManager) {
                  eventNetworkPacket.setCancelled(true);
                  this.resetState2();
               }

               if (eventNetworkPacket.getPacket() instanceof C00PacketKeepAlive && this.watchdogSetting.getMode().equals("Faithful")) {
                  eventNetworkPacket.setCancelled(true);
                  this.resetState2();
               }
            }
         }
      }
   }

   public Disabler() {
      super("Disabler", "Crash AntiCheat checks.", 0, -1113857, Category.ZERODAYS);
      
      
      
      this.watchdogSetting = new ModeSetting("Mode", "Watchdog", this, "Faithful", "Watchdog");
      this.timerUtil2 = new TimerUtil();
      this.timerUtil = new TimerUtil();
      this.lastTimeMs = (long)KillAura.resolveAngle(50.0, 100.0);
      this.queue = new ArrayDeque<>();
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
