package intent.zeroday.module.impl.movement;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class Fly extends Module {
   public static boolean hasCapabilities = false;
   private transient double onGround;
   transient boolean hasUnformattedText;
   public static boolean hasMode;
   private transient int targetZ;
   public static int stageTicks;
   private transient double targetZ2;
   private transient double targetY;
   public transient NumberSetting downSpeedSetting;
   public transient NumberSetting speedSetting;
   public static double moveSpeed = 0.0;
   public transient TimerUtil antiCheatbypassingflightTimerUtil;
   public transient NumberSetting blinkPacketsNumberSetting;
   private transient double value;
   private transient int baseMoveSpeed;
   transient int thePlayer;
   public transient ModeSetting vanillaSetting;
   public transient NumberSetting boostTicksSetting;
   public transient double moveSpeed2;

   public static final int getIndex() {
      return !mc.thePlayer.isPotionActive(Potion.moveSpeed) ? 0 : mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1;
   }

   @Override
   public void onEnable() {
      
      
      
      moveSpeed = 0.0;
      if (!KillAuraCubecraftUtil.isActive6() && this.vanillaSetting.getMode().equals("Hypixel")) {
         GuiZeroCustomUtil.handleString("Security Exception", "Hypixel Bypasses may only be exhibited on Hypixel", 2000L, GuiZeroModeType.SECURITY);
      }

      hasMode = false;
      Timer.timerSpeed = 1.0F;
      hasCapabilities = true;
      this.targetY = Module.mc.thePlayer.posY + (10.0);
      this.moveSpeed2 = 0.0;
      if (this.vanillaSetting.getMode().equals("Hypixel") && KillAuraCubecraftUtil.isActive6()) {
         if (!mc.thePlayer.onGround) {
            this.toggle();
            return;
         }

         this.onGround = 0.0;
         this.targetZ2 = 0.0;
         this.value = 0.0;
         this.baseMoveSpeed = 0;
         this.targetZ = 0;
         mc.thePlayer.stepHeight = 0.0F;
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionZ = 0.0;
         this.resetState2();
      }
   }

   public void onPlayerMove(EventPlayerMove eventPlayerMove) {
      
      if (this.vanillaSetting.getMode().equals("Hypixel") && mc.thePlayer.isMoving()) {
         switch (this.baseMoveSpeed) {
            case 0:
               if (mc.thePlayer.onGround && mc.thePlayer.isCollidedVertically) {
                  if (GuiIngame.staticFlag) {
                     updateState2();
                  }

                  this.value = (0.5) * this.speedSetting.getValue();
               }
               break;
            case 1:
               if (mc.thePlayer.onGround && mc.thePlayer.isCollidedVertically) {
                  eventPlayerMove.y = mc.thePlayer.motionY = transformDistance(0.39999994);
                  this.resetState2();
               }

               this.value *= 2.149;
               break;
            case 2:
               this.value = (1.3) * this.speedSetting.getValue();
               break;
            default:
               this.value = this.targetZ2 - this.targetZ2 / (159.0);
         }

         handleEventPlayerMove(eventPlayerMove, Math.max(this.value, mc.thePlayer.getBaseMoveSpeed()));
         this.resetState2();
         this.baseMoveSpeed++;
      }
   }

   private Boolean getBoolean() {
      return this.vanillaSetting.is("Hypixel");
   }

   @Override
   public void onDisable() {
      stageTicks = 100;
      mc.thePlayer.jumpMovementFactor = 0.0F;
      mc.thePlayer.capabilities.isFlying = false;
      Timer.timerSpeed = 1.0F;
      mc.thePlayer.capabilities.allowFlying = false;
      hasCapabilities = false;
      this.moveSpeed2 = 0.0;
      if (this.vanillaSetting.getMode().equals("Hypixel")) {
         Timer.timerSpeed = 1.0F;
         mc.thePlayer.stepHeight = 0.625F;
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionZ = 0.0;
         mc.thePlayer.setPosition(mc.thePlayer.posX, mc.thePlayer.posY + this.onGround, mc.thePlayer.posZ);
         this.resetState2();
      }
   }

   public static final Block resolveBlock(EntityPlayer player2, double amountD) {
      
      
      return mc.theWorld.getBlockState(new BlockPos(player2.posX, player2.posY - amountD, player2.posZ)).getBlock();
   }

   public static final int getIndex2() {
      return !mc.thePlayer.isPotionActive(Potion.moveSpeed) ? 0 : mc.thePlayer.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1;
   }

   public static final void updateState2() {
      
      
      
      NetHandlerPlayClient netHandlerPlayClient = mc.getNetHandler();
      EntityPlayerSP player3 = mc.thePlayer;
      double posX = player3.posX;
      double posY = player3.posY;
      double posZ = player3.posZ;

      for (int idx = 0; idx < getAngle() / (0.05510000046342611) + (1.0); idx++) {
         netHandlerPlayClient.addToSendQueueSilent(new C04PacketPlayerPosition(posX, posY + (0.060100000351667404), posZ, false));
         netHandlerPlayClient.addToSendQueueSilent(new C04PacketPlayerPosition(posX, posY + (5.21319976542145E-4), posZ, false));
         netHandlerPlayClient.addToSendQueueSilent(new C04PacketPlayerPosition(posX, posY + (0.005123400129377842) + (5.5640580325573684E-8), posZ, false));
      }

      netHandlerPlayClient.addToSendQueueSilent(new C03PacketPlayer(true));
   }

   private Boolean getBoolean2() {
      return this.vanillaSetting.is("Hypixel");
   }

   public Fly() {
      super("Fly", "AntiCheat bypassing flight.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.antiCheatbypassingflightTimerUtil = new TimerUtil();
      this.thePlayer = 0;
      this.vanillaSetting = new ModeSetting("Mode", this, "Hypixel", "CubeCraft", "Gomme", "Normal", "Vanilla");
      this.speedSetting = new NumberSetting("Speed", 0.5, 0.5, 1.0, 0.1, this, this::getBoolean3);
      this.blinkPacketsNumberSetting = new NumberSetting("Blink Packets", 15.0, 10.0, 100.0, 1.0, this, this::getBoolean2);
      this.boostTicksSetting = new NumberSetting("Boost Ticks", 25.0, 0.0, 50.0, 1.0, this, this::getBoolean);
      this.downSpeedSetting = new NumberSetting("DownSpeed", 0.02, 1.0E-14, 1.0, 1.0E-14, this, this::getBoolean4);
      this.hasUnformattedText = true;
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.NCP, Module$StateType.AAC, Module$StateType.CUBECRAFT);
      this.updateState13();
   }

   public static final float getAngle() {
      PotionEffect potionEffect = mc.thePlayer.getActivePotionEffect(Potion.jump);
      int value = potionEffect != null ? potionEffect.getAmplifier() + 1 : 0;
      return mc.thePlayer.getMaxFallHeight() + value;
   }

   private Boolean getBoolean3() {
      return this.vanillaSetting.is("Hypixel") || this.vanillaSetting.is("Vanilla");
   }

   @Override
   public void renderOverlay() {
      if (this.isEnabled()) {
         if (this.vanillaSetting.getMode().equals("Normal")) {
            GL11.glPushMatrix();
            GL11.glRotatef(270.0F, 1.0F, 0.0F, 0.0F);
            GL11.glTranslatef(0.0F, 0.0F, (float)this.targetY - (float)RenderManager.renderPosY - 7.0F);
            GuiBackCreatingUtil.renderAngle(
               -2.3F,
               2.3F,
               2.3F,
               -2.3F,
               2.0F,
               mc.gameSettings.keyBindJump.isKeyDown() ? -28672 : (mc.gameSettings.keyBindSneak.isKeyDown() ? -16711792 : -16777216),
               -2135891738
            );
            GuiBackCreatingUtil.renderAngle(-0.5F, 0.5F, 0.5F, -0.5F, 2.0F, -16777216, -2135891738);
            GL11.glPopMatrix();
         }
      }
   }

   public static final boolean canAcceptDistance(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public void onMotion(EventMotion eventMotion) {
      
      if (this.vanillaSetting.getMode().equals("Hypixel")) {
         this.setDisplayName("Fly \u00a77Hypixel");
      }

      if (this.vanillaSetting.getMode().equals("Hypixel") && KillAuraCubecraftUtil.isActive6()) {
         if (this.baseMoveSpeed < this.boostTicksSetting.getValue()) {
            Timer.timerSpeed = 2.0F;
         } else {
            Timer.timerSpeed = 1.0F;
         }

         if (eventMotion.getState() == EventState.PRE) {
            if (this.baseMoveSpeed > 2) {
               mc.thePlayer.motionY = 0.0;
            }

            if (this.baseMoveSpeed > 2) {
               mc.thePlayer.setPosition(mc.thePlayer.posX, mc.thePlayer.posY - (0.002974), mc.thePlayer.posZ);
               this.resetState2();
               this.targetZ++;
               
               switch (this.targetZ) {
                  case 1:
                     this.onGround *= (-0.960099995136261);
                     break;
                  case 2:
                  case 3:
                  case 4:
                     this.onGround += 3.24545E-4;
                     break;
                  case 5:
                     this.onGround += 4.999E-4;
                     this.targetZ = 0;
               }

               eventMotion.setPosY(mc.thePlayer.posY + this.onGround);
               this.resetState2();
            }
         } else if (this.baseMoveSpeed > 2) {
            mc.thePlayer.setPosition(mc.thePlayer.posX, mc.thePlayer.posY + (0.002974), mc.thePlayer.posZ);
            this.resetState2();
         }

         if (eventMotion.getState() == EventState.PRE) {
            double deltaX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
            double deltaZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
            this.targetZ2 = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
         }
      }
   }

   public static final double transformDistance(double amountD) {
      if (mc.thePlayer.isPotionActive(Potion.jump)) {
         int amplifier = mc.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier();
         amountD += (amplifier + 1) * 0.1F;
      }

      return amountD;
   }

   public void onPacket(EventPacket eventPacket) {
      
      
      
      if (KillAuraCubecraftUtil.isActive6()) {
         if (eventPacket.getPacket() instanceof S02PacketChat) {
            S02PacketChat s02PacketChat = (S02PacketChat)eventPacket.getPacket();
            if (s02PacketChat.getChatComponent().getUnformattedText().startsWith("The game starts in ")) {
               this.hasUnformattedText = false;
            }

            if (s02PacketChat.getChatComponent().getUnformattedText().startsWith("Cages opened! FIGHT!")) {
               this.hasUnformattedText = true;
            }
         }

         if (this.vanillaSetting.getMode().equals("Hypixel") && eventPacket.getPacket() instanceof S08PacketPlayerPosLook) {
            this.toggle();
         }
      }
   }

   private Boolean getBoolean4() {
      return this.vanillaSetting.is("Normal");
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      if (eventNetworkPacket.eventState != EventState.POST) {
         if (this.vanillaSetting.getMode().equals("Hypixel") && KillAuraCubecraftUtil.isActive6() && this.baseMoveSpeed == 0) {
            eventNetworkPacket.setCancelled(true);
            this.resetState2();
         }
      }
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         if (this.vanillaSetting.getMode().equals("Hypixel")) {
            this.setDisplayName("Fly\u00a77 Hypixel");
         }

         if (this.vanillaSetting.getMode().equals("Vanilla")) {
            this.setDisplayName("Fly\u00a77 Vanilla");
            mc.thePlayer.capabilities.isFlying = true;
            mc.thePlayer.capabilities.allowFlying = true;
            mc.thePlayer.capabilities.setFlySpeed((float)this.speedSetting.getValue() / 5.0F);
            if (mc.thePlayer.isMoving()) {
               mc.thePlayer.setSpeed((float)this.speedSetting.getValue() * 2.0F);
            } else {
               mc.thePlayer.setSpeed(0.0F);
            }

            this.resetState2();
         }

         if (this.vanillaSetting.getMode().equals("CubeCraft")) {
            this.setDisplayName("Fly\u00a77 CubeCraft");
            Timer.timerSpeed = 0.250592F;
            if (!mc.thePlayer.isMoving()) {
               mc.thePlayer.setSpeed(0.0F);
               return;
            }

            mc.thePlayer.motionY += 0.002;
            mc.thePlayer.setPositionAndUpdate(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
            Vec3 vec = new Vec3(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
            Fly$Vec3Entry vec3Entry = new Fly$Vec3Entry(this, vec, -mc.thePlayer.rotationYaw, 0.0F, mc.thePlayer.ticksExisted % 2 == 0 ? 0.1 : 1.5);
            mc.thePlayer.onGround = mc.thePlayer.isDead & mc.thePlayer.isMoving();
            mc.thePlayer.setPosition(vec3Entry.getVec32().xCoord, vec3Entry.getVec32().yCoord, vec3Entry.getVec32().zCoord);
            this.resetState2();
            if (mc.gameSettings.keyBindJump.isKeyDown()) {
               mc.thePlayer.motionY = 0.45;
               return;
            }

            if (!mc.gameSettings.keyBindSneak.isKeyDown()) {
               return;
            }

            mc.thePlayer.motionY = (-0.45);
         } else if (this.vanillaSetting.getMode().equals("Normal")) {
            this.setDisplayName("Fly\u00a77 Normal");
            mc.thePlayer.motionY *= 0.02;
            this.resetState2();
            if (mc.gameSettings.keyBindSneak.pressed && mc.gameSettings.keyBindJump.pressed) {
               mc.thePlayer.motionY = 0.0;
            } else if (mc.gameSettings.keyBindSneak.pressed) {
               mc.thePlayer.motionY -= 0.4;
            } else if (mc.gameSettings.keyBindJump.pressed) {
               mc.thePlayer.motionY += 0.4;
            } else {
               mc.thePlayer.motionY = -this.downSpeedSetting.getValue();
            }
         } else if (this.vanillaSetting.getMode().equals("Gomme")) {
            this.setDisplayName("Fly\u00a77 Gomme");
            if (!mc.gameSettings.keyBindSneak.isKeyDown()) {
               if (this.thePlayer == 0) {
                  Timer.timerSpeed = 1.1F;
                  this.resetState2();
               }

               if (this.thePlayer == 2) {
                  mc.thePlayer.motionY = 0.1;
                  this.resetState2();
               } else if (this.thePlayer > 2) {
                  Timer.timerSpeed = 1.0F;
                  this.thePlayer = 0;
               }

               this.thePlayer++;
            }
         }
      }
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      if (this.vanillaSetting.getMode().equals("Gomme")) {
         eventWalkingPlayer.onGround = true;
         this.resetState2();
      }
   }

   public static final Block resolveBlock2(EntityPlayer player4, double amountD) {
      
      
      return Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(player4.posX, player4.posY - amountD, player4.posZ)).getBlock();
   }

   public static final boolean canAcceptDistance2(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public static final void handleEventPlayerMove(EventPlayerMove eventPlayerMove2, double amountD) {
      float moveForward = MovementInput.moveForward;
      float moveStrafe = MovementInput.moveStrafe;
      float yaw = mc.thePlayer.rotationYaw;
      if (moveForward == 0.0 && moveStrafe == 0.0) {
         mc.thePlayer.motionX = 0.0;
         mc.thePlayer.motionZ = 0.0;
      } else {
         if (moveForward != 0.0) {
            if (moveStrafe > 0.0F) {
               yaw += moveForward > 0.0 ? -45 : 45;
            } else if (moveStrafe < 0.0F) {
               yaw += moveForward > 0.0 ? 45 : -45;
            }

            moveStrafe = 0.0F;
            if (moveForward > 0.0F) {
               moveForward = 1.0F;
            } else if (moveForward < 0.0F) {
               moveForward = -1.0F;
            }
         }

         double amountD2 = moveForward * amountD * Math.cos(Math.toRadians(yaw + 90.0F)) + moveStrafe * amountD * Math.sin(Math.toRadians(yaw + 90.0F));
         double amountD3 = moveForward * amountD * Math.sin(Math.toRadians(yaw + 90.0F)) - moveStrafe * amountD * Math.cos(Math.toRadians(yaw + 90.0F));
         eventPlayerMove2.setX(mc.thePlayer.motionX = amountD2);
         eventPlayerMove2.setZ(mc.thePlayer.motionZ = amountD3);
      }
   }
}
