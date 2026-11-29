package intent.zeroday.module.impl.combat;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.TargetCommand;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventKillAuraEntity;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.movement.Fly;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.module.impl.player.BestSword;
import intent.zeroday.module.impl.player.Scaffold;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.setting.impl.ColorSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.SpeedUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.ESPEnumFacingUtil;
import intent.zeroday.util.module.KillAuraChestESP;
import intent.zeroday.util.module.KillAuraMapEntry;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.util.module.KillAuraEntityUtil;
import intent.zeroday.ui.component.GuiZeroUtil;
import intent.zeroday.util.module.KillAuraHelperUtil;
import intent.zeroday.util.module.KillAuraHelperEntry;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.network.NetworkPlayerInfo;
import intent.zeroday.util.RotationJitterUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.opengl.GL11;

public final class KillAura extends Module {
   public static float targetYaw;
   private transient int targetYaw2;
   public transient Random random2;
   public transient AnimationTimer animationTimer;
   private transient boolean hasHealth;
   public static String name2;
   private transient ArrayList<EntityLivingBase> destroySurroundingArrayList;
   public transient ModeSetting oldSetting;
   public static double health;
   
   public transient ModeSetting advancedSetting;
   public transient float entityLivingBase22;
   private transient boolean hasTargetZ;
   public static float targetYaw3;
   
   public static boolean hasAnimationTimer6;
   public transient NumberSetting turnSpeedSetting;
   public transient MultiBooleanSetting neutralsSetting;
   public static boolean activeState;
   public static boolean hasEntityLivingBase2;
   public transient int keyDown;
   public static float targetPitch;
   public transient BooleanSetting noSwingSetting;
   public static boolean activeState2;
   public static float factor;
   
   public transient AnimationTimer animationTimer6;
   public transient BooleanSetting targetESPSetting;
   public static EntityLivingBase entityLivingBase;
   public transient BooleanSetting autoDisableSetting;
   public static ArrayList<String> entries;
   public transient BooleanSetting corpsesSetting;
   public static boolean hasDistanceToEntity;
   public static float factor2;
   public static String players;
   public static boolean hasThePlayer;
   private transient boolean active;
   public static boolean activeState3;
   public transient BooleanSetting invisiblesSetting;
   public transient EntityLivingBase entityLivingBase3;
   private transient TimerUtil timerUtil;
   public transient BooleanSetting deadSetting;
   public transient float factor3;
   public transient NumberSetting fOVSetting;
   public transient NumberSetting rangeSetting;
   public transient ClampedNumberSetting sSetting;
   public static EntityLivingBase entityLivingBase2;
   public transient List<KillAuraHelperUtil> entries2;
   private transient boolean hasAnimationTimer62;
   public transient NumberSetting fakeHitSetting;
   transient double coordVal;
   public transient ColorSetting targetColorSetting;
   public transient boolean active2;
   public transient BooleanSetting autoBlockSetting;
   public static float targetPitch2;
   public transient NumberSetting ticksExistedSetting;
   public transient BooleanSetting rayTraceSetting;
   public transient NumberSetting cracksizeSetting;
   public static float entityLivingBase23;
   public transient ModeSetting aACSetting;
   transient Random random;

   @Override
   public void renderOverlay() {
      if (this.isEnabled()) {
         EntityLivingBase living = this.aACSetting.is("Single") ? this.entityLivingBase3 : entityLivingBase2;
         if (living != null && this.targetESPSetting.isEnabled()) {
            if (this.oldSetting.is("Old")) {
               if (this.aACSetting.is("Single") && this.entityLivingBase3.getDistanceToEntity(mc.thePlayer) >= this.rangeSetting.getValue()) {
                  return;
               }

               double amountD = living.lastTickPosX + (living.posX - living.lastTickPosX) * mc.timer.renderPartialTicks;
               double amountD2 = living.lastTickPosY + (living.posY - living.lastTickPosY) * mc.timer.renderPartialTicks;
               double amountD3 = living.lastTickPosZ + (living.posZ - living.lastTickPosZ) * mc.timer.renderPartialTicks;
               KillAuraChestESP.handleAxisAlignedBB(
                  new AxisAlignedBB(
                     amountD
                        - (this.aACSetting.is("Single") ? this.entityLivingBase3 : entityLivingBase2).width / 2.0F
                        - (0.05)
                        - amountD
                        + (amountD - RenderManager.renderPosX),
                     amountD2 - amountD2 + (amountD2 - RenderManager.renderPosY),
                     amountD3 - living.width / 2.0F - (0.05) - amountD3 + (amountD3 - RenderManager.renderPosZ),
                     amountD + living.width / 2.0F + (0.05) - amountD + (amountD - RenderManager.renderPosX),
                     amountD2 + living.height + (0.1) - amountD2 + (amountD2 - RenderManager.renderPosY),
                     amountD3 + living.width / 2.0F + (0.05) - amountD3 + (amountD3 - RenderManager.renderPosZ)
                  ),
                  living.hurtTime == 0 ? new Color(0, 255, 0, 80).getRGB() : new Color(255, 0, 0, 80).getRGB()
               );
            } else {
               GL11.glPushMatrix();
               GL11.glDisable(3553);
               GL11.glEnable(3042);
               GL11.glDepthMask(false);
               GL11.glBlendFunc(770, 771);
               GL11.glEnable(2848);
               double deltaX = living.lastTickPosX + (living.posX - living.lastTickPosX) * mc.timer.renderPartialTicks - RenderManager.renderPosX;
               double amountD4 = living.lastTickPosY + (living.posY - living.lastTickPosY) * mc.timer.renderPartialTicks - RenderManager.renderPosY + (0.20000000298023224);
               double deltaZ = living.lastTickPosZ + (living.posZ - living.lastTickPosZ) * mc.timer.renderPartialTicks - RenderManager.renderPosZ;
               float amountF = 0.75F;
               float amountF2 = 3.0F;
               ArrayList list = new ArrayList();

               for (float amountF3 = 0.0F; amountF3 < 6.314601233715482; amountF3 = (float)(amountF3 + (6.283185307179586) / (amountF * 80.0F))) {
                  list.add(new Vec3(amountF * Math.cos(amountF3) + deltaX, amountD4, amountF * Math.sin(amountF3) + deltaZ));
               }

               int color = this.targetColorSetting.getColor();
               float amountF4 = (color >> 16 & 0xFF) / 255.0F;
               float amountF5 = (color >> 8 & 0xFF) / 255.0F;
               float amountF6 = (color & 0xFF) / 255.0F;
               float amountF7 = (float)(System.currentTimeMillis() % 1000L) / 1000.0F;
               amountF7 = (amountF7 > 0.5F ? 1.0F - amountF7 : amountF7) * 2.0F;
               float amountF8 = living.height - 0.2F;
               amountF7 = (float)(((-0.5)) * (Math.cos((Math.PI - 0.0) * amountF7) - (1.0)));
               GL11.glLineWidth(amountF2);
               GL11.glDisable(2884);
               GlStateManager.shadeModel(7425);
               GlStateManager.disableAlpha();
               GL11.glEnable(2881);
               GL11.glBegin(5);
               int value = 0;

               for (Vec3 vec : (java.lang.Iterable<net.minecraft.util.Vec3>) (java.lang.Iterable<?>) (list)) {
                  GlStateManager.color(amountF4, amountF5, amountF6, 0.0F);
                  GL11.glVertex3d(vec.xCoord, vec.yCoord + amountF7 * amountF8 - (0.5), vec.zCoord);
                  GlStateManager.color(amountF4, amountF5, amountF6, 0.55F * amountF7);
                  GL11.glVertex3d(vec.xCoord, vec.yCoord + amountF7 * amountF8, vec.zCoord);
                  value++;
               }

               GL11.glEnd();
               value = 0;
               GL11.glBegin(5);

               for (Vec3 vec2 : (java.lang.Iterable<net.minecraft.util.Vec3>) (java.lang.Iterable<?>) (list)) {
                  GlStateManager.color(amountF4, amountF5, amountF6, 0.55F * (1.0F - amountF7));
                  GL11.glVertex3d(vec2.xCoord, vec2.yCoord + amountF7 * amountF8, vec2.zCoord);
                  GlStateManager.color(amountF4, amountF5, amountF6, 0.0F);
                  GL11.glVertex3d(vec2.xCoord, vec2.yCoord + amountF7 * amountF8 + (0.5), vec2.zCoord);
                  value++;
               }

               GL11.glEnd();
               GL11.glLineWidth(2.0F);
               GL11.glBegin(3);
               GlStateManager.color(amountF4, amountF5, amountF6, 0.8F);

               for (Vec3 vec3 : (java.lang.Iterable<net.minecraft.util.Vec3>) (java.lang.Iterable<?>) (list)) {
                  GL11.glVertex3d(vec3.xCoord, vec3.yCoord + amountF7 * amountF8, vec3.zCoord);
               }

               GL11.glEnd();
               GL11.glEnable(2884);
               GlStateManager.enableAlpha();
               GlStateManager.shadeModel(7424);
               GL11.glDisable(2881);
               GL11.glDepthMask(true);
               GL11.glDisable(2848);
               GL11.glDisable(3042);
               GL11.glEnable(3553);
               GL11.glLineWidth(1.0F);
               GL11.glPopMatrix();
            }
         }
      }
   }

   public void onRender2D(EventRender2D eventRender2D) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (!eventRender2D.isPre()) {
         EntityLivingBase living2 = this.aACSetting.is("Single") ? this.entityLivingBase3 : entityLivingBase2;
         if (living2 != null) {
            if (this.advancedSetting.is("Simple")) {
               if (this.aACSetting.is("Single") && this.entityLivingBase3.getDistanceToEntity(mc.thePlayer) >= this.rangeSetting.getValue()) {
                  return;
               }

               ScaledResolution scaledRes = new ScaledResolution(mc);
               FontManager.customFontRenderer28
                  .resolveIndex9(
                     living2.getName(),
                     scaledRes.getScaledWidth() / 2 - FontManager.customFontRenderer28.resolveIndex4(living2.getName()) / 2,
                     scaledRes.getScaledHeight() / 2 - FontManager.customFontRenderer28.getHeight(),
                     -1
                  );
               if (!Float.isFinite(KillAuraCubecraftUtil.isActive2() ? ((EntityPlayer)living2).getCubeCraftHealth() : ((EntityPlayer)living2).getHealth())) {
                  return;
               }

               GlStateManager.pushMatrix();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               mc.getTextureManager().bindTexture(Gui.icons);
               GlStateManager.enableBlend();
               if (living2 instanceof EntityPlayer) {
                  EntityPlayer player2 = (EntityPlayer)living2;
                  int value = MathHelper.ceiling_float_int(KillAuraCubecraftUtil.isActive2() ? living2.getCubeCraftHealth() : living2.getHealth());
                  boolean condition = mc.ingameGUI.healthUpdateCounter > mc.ingameGUI.updateCounter
                     && (mc.ingameGUI.healthUpdateCounter - mc.ingameGUI.updateCounter) / 3L % 2L == 1L;
                  if (value < player2.getHealth() && player2.hurtResistantTime > 0) {
                     mc.ingameGUI.lastSystemTime = Minecraft.getSystemTime();
                     mc.ingameGUI.healthUpdateCounter = mc.ingameGUI.updateCounter + 20;
                  } else if (value > player2.getHealth() && player2.hurtResistantTime > 0) {
                     mc.ingameGUI.lastSystemTime = Minecraft.getSystemTime();
                     mc.ingameGUI.healthUpdateCounter = mc.ingameGUI.updateCounter + 10;
                  }

                  if (Minecraft.getSystemTime() - mc.ingameGUI.lastSystemTime > 1000L) {
                     mc.ingameGUI.lastSystemTime = Minecraft.getSystemTime();
                  }

                  this.random2.setSeed(mc.ingameGUI.updateCounter * 312871);
                  IAttributeInstance iAttributeInstance = player2.getEntityAttribute(SharedMonsterAttributes.maxHealth);
                  int value2 = scaledRes.getScaledWidth() / 2 - 91;
                  scaledRes.getScaledWidth();
                  int value3 = scaledRes.getScaledHeight() - 39;
                  float attributeValue = (float)iAttributeInstance.getAttributeValue();
                  float absorptionAmount = player2.getAbsorptionAmount();
                  int value4 = MathHelper.ceiling_float_int((attributeValue + absorptionAmount) / 2.0F / 10.0F);
                  int maxVal = Math.max(10 - (value4 - 2), 3);
                  float amountF = absorptionAmount;
                  int totalArmorValue = player2.getTotalArmorValue();
                  int value5 = -1;
                  if (player2.isPotionActive(Potion.regeneration)) {
                     value5 = mc.ingameGUI.updateCounter % MathHelper.ceiling_float_int(attributeValue + 5.0F);
                  }

                  for (int idx = 0; idx < 10; idx++) {
                     if (totalArmorValue > 0) {
                        
                     }
                  }

                  for (int idx2 = MathHelper.ceiling_float_int((attributeValue + absorptionAmount) / 2.0F) - 1; idx2 >= 0; idx2--) {
                     byte byteData = 16;
                     if (player2.isPotionActive(Potion.poison)) {
                        byteData += 36;
                     } else if (player2.isPotionActive(Potion.wither)) {
                        byteData += 72;
                     }

                     byte byteData2 = 0;
                     if (condition) {
                        byteData2 = 1;
                     }

                     int value6 = MathHelper.ceiling_float_int((idx2 + 1) / 10.0F) - 1;
                     int value7 = value2 + idx2 % 10 * 8;
                     int value8 = value3 - value6 * maxVal;
                     if (value <= 4) {
                        value8 += this.random2.nextInt(2);
                     }

                     if (idx2 == value5) {
                        value8 -= 2;
                     }

                     byte byteData3 = 0;
                     if (player2.worldObj.getWorldInfo().isHardcoreModeEnabled()) {
                        byteData3 = 5;
                     }

                     int value9 = scaledRes.getScaledHeight() / 2 - 42;
                     Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, 16 + byteData2 * 9, 9 * byteData3, 9, 9);
                     if (condition) {
                        if (idx2 * 2 + 1 < player2.getHealth()) {
                           Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, byteData + 54, 9 * byteData3, 9, 9);
                        }

                        if (idx2 * 2 + 1 == player2.getHealth()) {
                           Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, byteData + 63, 9 * byteData3, 9, 9);
                        }
                     }

                     if (amountF > 0.0F) {
                        if (amountF == absorptionAmount && absorptionAmount % 2.0F == 1.0F) {
                           Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, byteData + 153, 9 * byteData3, 9, 9);
                        } else {
                           Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, byteData + 144, 9 * byteData3, 9, 9);
                        }

                        amountF -= 2.0F;
                     } else {
                        if (idx2 * 2 + 1 < value) {
                           Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, byteData + 36, 9 * byteData3, 9, 9);
                        }

                        if (idx2 * 2 + 1 == value) {
                           Gui.gui.drawTexturedModalRect(value7 + 51, value8 - value9, byteData + 45, 9 * byteData3, 9, 9);
                        }
                     }
                  }
               }

               GlStateManager.popMatrix();
            }

            boolean hasAnimationTimer62 = false;
            if (this.advancedSetting.is("Advanced")) {
               if (!this.aACSetting.is("Single") || !(this.entityLivingBase3.getDistanceToEntity(mc.thePlayer) >= this.rangeSetting.getValue())) {
                  hasAnimationTimer62 = true;
               }

               if (living2 != null) {
                  entityLivingBase = living2;
               }

               if (entityLivingBase == null) {
                  return;
               }

               ScaledResolution scaledRes2 = new ScaledResolution(mc);
               int value10 = (scaledRes2.getScaledWidth() / 2 + scaledRes2.getScaledHeight() / 2) / 11;
               float amountF2 = entityLivingBase.floatValue * mc.timer.elapsedPartialTicks
                  + entityLivingBase.floatValue10 * (1.0F - mc.timer.elapsedPartialTicks);
               int value11 = (int)(172.0F * this.animationTimer.getOutput()) << 24;
               int value12 = (int)(this.animationTimer.getOutput() * 255.0F) << 24;
               int value13 = value12 | 16777215;
               GlStateManager.pushMatrix();
               GlStateManager.color(1.0F, 1.0F, 1.0F, this.animationTimer.getOutput());
               GuiScreen.processFloat4(
                  scaledRes2.getScaledWidth() / 2 + value10 + 100, scaledRes2.getScaledHeight() / 2 + value10 + 32.5F, this.animationTimer.getOutput() / 4.0F + 0.75F
               );
               GlStateManager.disableAlpha();
               GlStateManager.enableBlend();
               mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/targetadvancedbg.png"));
               Gui.processDouble10(
                  scaledRes2.getScaledWidth() / 2 + value10 - 15.5F,
                  scaledRes2.getScaledHeight() / 2 + value10 - 15.5F,
                  0.0,
                  0.0,
                  231.5,
                  108.5,
                  231.5,
                  108.5
               );
               Gui.processDouble9(
                  (double)(scaledRes2.getScaledWidth() / 2 + value10),
                  (double)(scaledRes2.getScaledHeight() / 2 + value10),
                  (double)(scaledRes2.getScaledWidth() / 2 + value10 + 200),
                  (double)(scaledRes2.getScaledHeight() / 2 + value10 + 75),
                  value11
               );
               Gui.processDouble9(
                  scaledRes2.getScaledWidth() / 2 + value10
                     + (KillAuraCubecraftUtil.isActive2() ? (Float.isFinite(amountF2) ? amountF2 : entityLivingBase.getCubeCraftHealth()) : amountF2)
                        / 20.0F
                        * 200.0F,
                  scaledRes2.getScaledHeight() / 2 + value10 + 75,
                  scaledRes2.getScaledWidth() / 2 + value10 + 200,
                  scaledRes2.getScaledHeight() / 2 + value10 + 77,
                  value11
               );
               HudRendererMinecraftUtil.renderFlag2(false);
               Gui.processDouble9(
                  scaledRes2.getScaledWidth() / 2 + value10,
                  scaledRes2.getScaledHeight() / 2 + value10 + 75,
                  scaledRes2.getScaledWidth() / 2 + value10
                     + (KillAuraCubecraftUtil.isActive2() ? (Float.isFinite(amountF2) ? amountF2 : entityLivingBase.getCubeCraftHealth()) : amountF2)
                        / 20.0F
                        * 200.0F,
                  scaledRes2.getScaledHeight() / 2 + value10 + 77,
                  -1
               );
               HudRendererMinecraftUtil.renderFlag4(true);
               mc.ingameGUI
                  .processDouble8(
                     scaledRes2.getScaledWidth() / 2 + value10,
                     scaledRes2.getScaledHeight() / 2 + value10 + 75,
                     scaledRes2.getScaledWidth() / 2 + value10 + 125,
                     scaledRes2.getScaledHeight() / 2 + value10 + 77,
                     value12 | 0xFF0000,
                     value12 | 16776960,
                     value12 | 0xFF0000,
                     value12 | 16776960
                  );
               mc.ingameGUI
                  .processDouble8(
                     scaledRes2.getScaledWidth() / 2 + value10 + 125,
                     scaledRes2.getScaledHeight() / 2 + value10 + 75,
                     scaledRes2.getScaledWidth() / 2 + value10 + 200,
                     scaledRes2.getScaledHeight() / 2 + value10 + 77,
                     value12 | 16776960,
                     value12 | 0xFF00,
                     value12 | 16776960,
                     value12 | 0xFF00
                  );
               HudRendererMinecraftUtil.renderOverlay2();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.enableDepth();

               for (KillAuraHelperUtil killAuraHelperUtil : this.entries2) {
                  if (killAuraHelperUtil.active) {
                     break;
                  }

                  float amountF3 = killAuraHelperUtil.factor2 * mc.timer.renderPartialTicks + killAuraHelperUtil.factor10 * (1.0F - mc.timer.renderPartialTicks);
                  float amountF4 = killAuraHelperUtil.factor12 * mc.timer.renderPartialTicks + killAuraHelperUtil.factor7 * (1.0F - mc.timer.renderPartialTicks);
                  float amountF5 = killAuraHelperUtil.factor9 * mc.timer.renderPartialTicks + killAuraHelperUtil.factor11 * (1.0F - mc.timer.renderPartialTicks);
                  float amountF6 = scaledRes2.getScaledWidth() / 2 + value10
                     + amountF3
                     + FontManager.customFontRenderer2.resolveIndex4(String.valueOf(killAuraHelperUtil.factor6)) / 2.0F;
                  float amountF7 = scaledRes2.getScaledHeight() / 2 + value10 + 40 + amountF4 + FontManager.customFontRenderer2.getHeight() / 2.0F;
                  GlStateManager.translate(amountF6, amountF7, 0.0F);
                  GlStateManager.rotate(amountF5, 0.0F, 0.0F, 50.0F);
                  GlStateManager.translate(-amountF6, -amountF7, 0.0F);
                  Color color2 = Color.getHSBColor(Math.max(0.0F, Math.min(1.0F, killAuraHelperUtil.factor)) / 2.8333333F, 1.0F, 1.0F);
                  float amountF8 = killAuraHelperUtil.factor3 / killAuraHelperUtil.factor13;
                  float amountF9 = amountF8 > 0.75 ? 1.0F - (float)((amountF8 - (0.75)) / (0.25)) : 1.0F;
                  Color color3 = new Color(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, amountF9);
                  FontManager.customFontRenderer2
                     .resolveIndex6(
                        String.valueOf(killAuraHelperUtil.factor6),
                        amountF6,
                        amountF7,
                        Render2DUtil.transformIndex3(color3.getRGB(), this.animationTimer.getOutput())
                     );
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GlStateManager.translate(amountF6, amountF7, 0.0F);
                  GlStateManager.rotate(-amountF5, 0.0F, 0.0F, 50.0F);
                  GlStateManager.translate(-amountF6, -amountF7, 0.0F);
               }

               this.entries2.removeIf((java.util.function.Predicate<intent.zeroday.util.module.KillAuraHelperUtil>) KillAura::canAcceptKillAuraHelperUtil);
               GuiInventory.processInt(
                  scaledRes2.getScaledWidth() / 2 + value10 + 25,
                  scaledRes2.getScaledHeight() / 2 + value10 + 65,
                  30.0F * this.animationTimer.getOutput(),
                  25.0F
                     - (
                        entityLivingBase.prevRotationYaw
                           + (entityLivingBase.rotationYaw - entityLivingBase.prevRotationYaw) * mc.timer.renderPartialTicks
                     ),
                  25.0F
                     - (
                        entityLivingBase.prevRotationPitch
                           + (entityLivingBase.rotationPitch - entityLivingBase.prevRotationPitch) * mc.timer.renderPartialTicks
                     ),
                  entityLivingBase
               );
               GlStateManager.disableDepth();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer20
                  .resolveIndex6(entityLivingBase.getName(), scaledRes2.getScaledWidth() / 2 + value10 + 50, scaledRes2.getScaledHeight() / 2 + value10 + 8, value13);
               if (entityLivingBase instanceof EntityPlayer) {
                  String str = this.resolveString2((EntityPlayer)entityLivingBase);
                  if (str != null && !str.equals("-1") && !str.equals("0")) {
                     FontManager.customFontRenderer17
                        .resolveIndex6(
                           str + "ms",
                           scaledRes2.getScaledWidth() / 2 + value10 + 50 + 150 - FontManager.customFontRenderer17.resolveIndex4(str + "ms") - 8,
                           scaledRes2.getScaledHeight() / 2 + value10 + 8,
                           value13
                        );
                  } else {
                     FontManager.customFontRenderer17
                        .resolveIndex6(
                           "eID " + entityLivingBase.getEntityId(),
                           scaledRes2.getScaledWidth() / 2
                              + value10
                              + 50
                              + 150
                              - FontManager.customFontRenderer17.resolveIndex4("eID " + entityLivingBase.getEntityId())
                              - 8,
                           scaledRes2.getScaledHeight() / 2 + value10 + 8,
                           value13
                        );
                  }
               }

               float amountF10 = 0.0F;
               if (entityLivingBase.getHeldItem() != null) {
                  if (entityLivingBase.getHeldItem().getItem() instanceof ItemSword) {
                     float amountF11 = 4.0F
                        + BestSword.resolveAngle(entityLivingBase.getHeldItem())
                        + ((ItemSword)entityLivingBase.getHeldItem().getItem()).getDamageVsEntity();
                     amountF10 = amountF11;
                  }
               } else {
                  amountF10 = 0.0F;
               }

               float amountF12 = (amountF10 / 2.0F + 0.5F)
                  * (!entityLivingBase.onGround && entityLivingBase.lastTickPosY > entityLivingBase.posY ? 1.5F : 1.0F);
               amountF12 = this.active2 ? amountF12 / 2.0F : amountF12;
               amountF12 = this.resolveAngle2(mc.thePlayer, amountF12);
               amountF10 = 0.0F;
               if (mc.thePlayer.getHeldItem() != null) {
                  if (mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
                     float amountF13 = 4.0F
                        + BestSword.resolveAngle(mc.thePlayer.getHeldItem())
                        + ((ItemSword)mc.thePlayer.getHeldItem().getItem()).getDamageVsEntity();
                     amountF10 = amountF13;
                  }
               } else {
                  amountF10 = 0.0F;
               }

               float amountF14 = (amountF10 / 2.0F + 0.5F)
                  * (
                     (mc.thePlayer.onGround || !(mc.thePlayer.lastTickPosY > mc.thePlayer.posY)) && (!Criticals.activeState || !mc.thePlayer.onGround)
                        ? 1.0F
                        : 1.5F
                  );
               if (entityLivingBase instanceof EntityPlayer) {
                  amountF14 = ((EntityPlayer)entityLivingBase).isBlocking() ? amountF14 / 2.0F : amountF14;
                  amountF14 = this.resolveAngle2((EntityPlayer)entityLivingBase, amountF14);
               } else {
                  amountF14 = entityLivingBase.isEating() ? amountF14 / 2.0F : amountF14;
               }

               float amountF15 = scaledRes2.getScaledWidth() / 2 + value10 + 50 + 12;
               float amountF16 = scaledRes2.getScaledHeight() / 2 + value10 + 32 + 2;
               byte byteData4 = 120;
               byte byteData5 = 0;
               int minVal = Math.min(
                  360,
                  (int)(
                     (entityLivingBase.hurtResistantTime - (mc.timer.renderPartialTicks - 1.0F) - 10.0F)
                        / entityLivingBase.maxHurtResistantTime
                        * 2.0F
                        * 360.0F
                  )
               );
               KillAuraChestESP.renderDistance4(
                  amountF15,
                  amountF16,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(byteData4 / 360.0F, 0.6F, 0.3F),
                  Color.HSBtoRGB(byteData4 / 360.0F, 0.6F, 0.3F),
                  -180 + minVal,
                  360 - minVal,
                  this.animationTimer.getOutput()
               );
               KillAuraChestESP.renderDistance4(
                  amountF15,
                  amountF16,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(byteData4 / 360.0F, 0.6F, 0.9F),
                  Color.HSBtoRGB(byteData5 / 360.0F, 0.8F, 0.9F),
                  -180.0F,
                  minVal,
                  this.animationTimer.getOutput()
               );
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               String str2 = String.valueOf(entityLivingBase.hurtResistantTime);
               FontManager.customFontRenderer36
                  .resolveIndex8(str2, amountF15 - 0.5F - FontManager.customFontRenderer36.getStringWidth(str2) / 2.0F, amountF16 - 3.0F, value13);
               amountF15 += 24.0F;
               minVal = Math.min(360, (int)(mc.thePlayer.computeFloatFromEntity(entityLivingBase) / 6.0F * 360.0F));
               KillAuraChestESP.renderDistance4(
                  amountF15,
                  amountF16,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(0.0F, 0.6F, 0.3F),
                  Color.HSBtoRGB(0.0F, 0.6F, 0.3F),
                  -180 + minVal,
                  360 - minVal,
                  this.animationTimer.getOutput()
               );
               KillAuraChestESP.renderDistance4(
                  amountF15,
                  amountF16,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(0.0F, 0.8F, 0.9F),
                  Color.HSBtoRGB(0.0F, 0.6F, 0.9F),
                  -180.0F,
                  minVal,
                  this.animationTimer.getOutput()
               );
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               str2 = String.valueOf(SpeedUtil.transformDistance3(entityLivingBase.getDistanceToEntity(mc.thePlayer), 1));
               FontManager.customFontRenderer36
                  .resolveIndex8(str2, amountF15 - 0.5F - FontManager.customFontRenderer36.getStringWidth(str2) / 2.0F, amountF16 - 3.0F, value13);
               amountF15 += 24.0F;
               minVal = 180
                  - (int)Math.min(
                     360.0F,
                     -entityLivingBase.prevRotationYaw
                        - (entityLivingBase.rotationYaw - entityLivingBase.prevRotationYaw) * mc.timer.renderPartialTicks
                  );
               KillAuraChestESP.renderDistance6(
                  amountF15,
                  amountF16,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(0.0F, 0.0F, 0.5F),
                  Color.HSBtoRGB(0.0F, 0.0F, 0.5F),
                  -180.0F,
                  360.0F,
                  this.animationTimer.getOutput()
               );
               Render2DUtil.a_(minVal, amountF15, amountF16);
               GL11.glColor4f(1.0F, 1.0F, 1.0F, this.animationTimer.getOutput());
               mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/compass_arrow.png"));
               Gui.processDouble10(amountF15 - 1.0F, amountF16 - 9.0F, 0.0, 0.0, 2.5, 3.0, 2.5, 3.0);
               Render2DUtil.b_(minVal, amountF15, amountF16);
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               int value14 = (int)ZeroDayClient.computeObjectFromClass(Speed.class).resolveAngle(-entityLivingBase.rotationYaw + 180.0F, 0.0, 360.0);
               if (value14 < 225 && value14 > 135) {
                  String str3 = "S";
               } else if (value14 < 315 && value14 > 225) {
                  String str4 = "E";
               } else if (value14 < 135 && value14 > 45) {
                  String str5 = "W";
               } else {
                  String str6 = "N";
               }

               FontManager.customFontRenderer10
                  .resolveIndex8(
                     String.valueOf(value14) + "\u00b0",
                     amountF15 - 0.25F - FontManager.customFontRenderer10.getStringWidth(String.valueOf(value14) + "\u00b0") / 2.0F,
                     amountF16 - 1.0F,
                     value13
                  );
               this.hasHealth = amountF14 * mc.thePlayer.getHealth()
                  > amountF12 * (KillAuraCubecraftUtil.isActive2() ? entityLivingBase.getCubeCraftHealth() : entityLivingBase.getHealth());
               GlStateManager.pushMatrix();
               GuiScreen.processFloat4(scaledRes2.getScaledWidth() / 2 + value10 + 50, scaledRes2.getScaledHeight() / 2 + value10 + 54, this.animationTimer6.getOutput());
               FontManager.customFontRenderer20
                  .resolveIndex6(
                     "Winning",
                     scaledRes2.getScaledWidth() / 2 + value10 + 50,
                     scaledRes2.getScaledHeight() / 2 + value10 + 54,
                     Render2DUtil.transformIndex3(value13, this.animationTimer6.getOutput())
                  );
               GlStateManager.popMatrix();
               GlStateManager.pushMatrix();
               GuiScreen.processFloat4(
                  scaledRes2.getScaledWidth() / 2 + value10 + 50, scaledRes2.getScaledHeight() / 2 + value10 + 54, 1.0F - this.animationTimer6.getOutput()
               );
               FontManager.customFontRenderer20
                  .resolveIndex6(
                     "Losing",
                     scaledRes2.getScaledWidth() / 2 + value10 + 50,
                     scaledRes2.getScaledHeight() / 2 + value10 + 54,
                     Render2DUtil.transformIndex3(value13, 1.0F - this.animationTimer6.getOutput())
                  );
               GlStateManager.popMatrix();
               GlStateManager.popMatrix();
            }

            this.hasAnimationTimer62 = hasAnimationTimer62;
         } else {
            boolean hasAnimationTimer2 = false;
            if (entityLivingBase != null && this.advancedSetting.is("Advanced")) {
               if (!this.aACSetting.is("Single") || !(this.entityLivingBase3.getDistanceToEntity(mc.thePlayer) >= this.rangeSetting.getValue())) {
                  hasAnimationTimer2 = false;
               }

               if (living2 != null) {
                  entityLivingBase = living2;
               }

               if (entityLivingBase == null) {
                  return;
               }

               ScaledResolution scaledRes3 = new ScaledResolution(mc);
               int value15 = (scaledRes3.getScaledWidth() / 2 + scaledRes3.getScaledHeight() / 2) / 11;
               float amountF17 = entityLivingBase.floatValue * mc.timer.elapsedPartialTicks
                  + entityLivingBase.floatValue10 * (1.0F - mc.timer.elapsedPartialTicks);
               int value16 = (int)(172.0F * this.animationTimer.getOutput()) << 24;
               int value17 = (int)(this.animationTimer.getOutput() * 255.0F) << 24;
               int value18 = value17 | 16777215;
               GlStateManager.pushMatrix();
               GlStateManager.color(1.0F, 1.0F, 1.0F, this.animationTimer.getOutput());
               GuiScreen.processFloat4(
                  scaledRes3.getScaledWidth() / 2 + value15 + 100, scaledRes3.getScaledHeight() / 2 + value15 + 32.5F, this.animationTimer.getOutput() / 4.0F + 0.75F
               );
               GlStateManager.disableAlpha();
               GlStateManager.enableBlend();
               mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/targetadvancedbg.png"));
               Gui.processDouble10(
                  scaledRes3.getScaledWidth() / 2 + value15 - 15.5F,
                  scaledRes3.getScaledHeight() / 2 + value15 - 15.5F,
                  0.0,
                  0.0,
                  231.5,
                  108.5,
                  231.5,
                  108.5
               );
               Gui.processDouble9(
                  (double)(scaledRes3.getScaledWidth() / 2 + value15),
                  (double)(scaledRes3.getScaledHeight() / 2 + value15),
                  (double)(scaledRes3.getScaledWidth() / 2 + value15 + 200),
                  (double)(scaledRes3.getScaledHeight() / 2 + value15 + 75),
                  value16
               );
               Gui.processDouble9(
                  scaledRes3.getScaledWidth() / 2 + value15
                     + (KillAuraCubecraftUtil.isActive2() ? (Float.isFinite(amountF17) ? amountF17 : entityLivingBase.getCubeCraftHealth()) : amountF17)
                        / 20.0F
                        * 200.0F,
                  scaledRes3.getScaledHeight() / 2 + value15 + 75,
                  scaledRes3.getScaledWidth() / 2 + value15 + 200,
                  scaledRes3.getScaledHeight() / 2 + value15 + 77,
                  value16
               );
               HudRendererMinecraftUtil.renderFlag2(false);
               Gui.processDouble9(
                  scaledRes3.getScaledWidth() / 2 + value15,
                  scaledRes3.getScaledHeight() / 2 + value15 + 75,
                  scaledRes3.getScaledWidth() / 2 + value15
                     + (KillAuraCubecraftUtil.isActive2() ? (Float.isFinite(amountF17) ? amountF17 : entityLivingBase.getCubeCraftHealth()) : amountF17)
                        / 20.0F
                        * 200.0F,
                  scaledRes3.getScaledHeight() / 2 + value15 + 77,
                  -1
               );
               HudRendererMinecraftUtil.renderFlag4(true);
               mc.ingameGUI
                  .processDouble8(
                     scaledRes3.getScaledWidth() / 2 + value15,
                     scaledRes3.getScaledHeight() / 2 + value15 + 75,
                     scaledRes3.getScaledWidth() / 2 + value15 + 125,
                     scaledRes3.getScaledHeight() / 2 + value15 + 77,
                     value17 | 0xFF0000,
                     value17 | 16776960,
                     value17 | 0xFF0000,
                     value17 | 16776960
                  );
               mc.ingameGUI
                  .processDouble8(
                     scaledRes3.getScaledWidth() / 2 + value15 + 125,
                     scaledRes3.getScaledHeight() / 2 + value15 + 75,
                     scaledRes3.getScaledWidth() / 2 + value15 + 200,
                     scaledRes3.getScaledHeight() / 2 + value15 + 77,
                     value17 | 16776960,
                     value17 | 0xFF00,
                     value17 | 16776960,
                     value17 | 0xFF00
                  );
               HudRendererMinecraftUtil.renderOverlay2();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.enableDepth();

               for (KillAuraHelperUtil killAuraHelperUtil2 : this.entries2) {
                  if (killAuraHelperUtil2.active) {
                     break;
                  }

                  float amountF18 = killAuraHelperUtil2.factor2 * mc.timer.renderPartialTicks + killAuraHelperUtil2.factor10 * (1.0F - mc.timer.renderPartialTicks);
                  float amountF19 = killAuraHelperUtil2.factor12 * mc.timer.renderPartialTicks + killAuraHelperUtil2.factor7 * (1.0F - mc.timer.renderPartialTicks);
                  float amountF20 = killAuraHelperUtil2.factor9 * mc.timer.renderPartialTicks + killAuraHelperUtil2.factor11 * (1.0F - mc.timer.renderPartialTicks);
                  float amountF21 = scaledRes3.getScaledWidth() / 2 + value15
                     + amountF18
                     + FontManager.customFontRenderer2.resolveIndex4(String.valueOf(killAuraHelperUtil2.factor6)) / 2.0F;
                  float amountF22 = scaledRes3.getScaledHeight() / 2 + value15 + 40 + amountF19 + FontManager.customFontRenderer2.getHeight() / 2.0F;
                  GlStateManager.translate(amountF21, amountF22, 0.0F);
                  GlStateManager.rotate(amountF20, 0.0F, 0.0F, 50.0F);
                  GlStateManager.translate(-amountF21, -amountF22, 0.0F);
                  Color color4 = Color.getHSBColor(Math.max(0.0F, Math.min(1.0F, killAuraHelperUtil2.factor)) / 2.8333333F, 1.0F, 1.0F);
                  float amountF23 = killAuraHelperUtil2.factor3 / killAuraHelperUtil2.factor13;
                  float amountF24 = amountF23 > 0.75 ? 1.0F - (float)((amountF23 - (0.75)) / (0.25)) : 1.0F;
                  Color color5 = new Color(color4.getRed() / 255.0F, color4.getGreen() / 255.0F, color4.getBlue() / 255.0F, amountF24);
                  FontManager.customFontRenderer2
                     .resolveIndex6(
                        String.valueOf(killAuraHelperUtil2.factor6),
                        amountF21,
                        amountF22,
                        Render2DUtil.transformIndex3(color5.getRGB(), this.animationTimer.getOutput())
                     );
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GlStateManager.translate(amountF21, amountF22, 0.0F);
                  GlStateManager.rotate(-amountF20, 0.0F, 0.0F, 50.0F);
                  GlStateManager.translate(-amountF21, -amountF22, 0.0F);
               }

               this.entries2.removeIf((java.util.function.Predicate<intent.zeroday.util.module.KillAuraHelperUtil>) KillAura::canAcceptKillAuraHelperUtil);
               GuiInventory.processInt(
                  scaledRes3.getScaledWidth() / 2 + value15 + 25,
                  scaledRes3.getScaledHeight() / 2 + value15 + 65,
                  30.0F * this.animationTimer.getOutput(),
                  25.0F
                     - (
                        entityLivingBase.prevRotationYaw
                           + (entityLivingBase.rotationYaw - entityLivingBase.prevRotationYaw) * mc.timer.renderPartialTicks
                     ),
                  25.0F
                     - (
                        entityLivingBase.prevRotationPitch
                           + (entityLivingBase.rotationPitch - entityLivingBase.prevRotationPitch) * mc.timer.renderPartialTicks
                     ),
                  entityLivingBase
               );
               GlStateManager.disableDepth();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer20
                  .resolveIndex6(entityLivingBase.getName(), scaledRes3.getScaledWidth() / 2 + value15 + 50, scaledRes3.getScaledHeight() / 2 + value15 + 8, value18);
               if (entityLivingBase instanceof EntityPlayer) {
                  String str7 = this.resolveString2((EntityPlayer)entityLivingBase);
                  if (str7 != null && !str7.equals("-1") && !str7.equals("0")) {
                     FontManager.customFontRenderer17
                        .resolveIndex6(
                           str7 + "ms",
                           scaledRes3.getScaledWidth() / 2 + value15 + 50 + 150 - FontManager.customFontRenderer17.resolveIndex4(str7 + "ms") - 8,
                           scaledRes3.getScaledHeight() / 2 + value15 + 8,
                           value18
                        );
                  } else {
                     FontManager.customFontRenderer17
                        .resolveIndex6(
                           "eID " + entityLivingBase.getEntityId(),
                           scaledRes3.getScaledWidth() / 2
                              + value15
                              + 50
                              + 150
                              - FontManager.customFontRenderer17.resolveIndex4("eID " + entityLivingBase.getEntityId())
                              - 8,
                           scaledRes3.getScaledHeight() / 2 + value15 + 8,
                           value18
                        );
                  }
               }

               float amountF25 = 0.0F;
               if (entityLivingBase.getHeldItem() != null) {
                  if (entityLivingBase.getHeldItem().getItem() instanceof ItemSword) {
                     float amountF26 = 4.0F
                        + BestSword.resolveAngle(entityLivingBase.getHeldItem())
                        + ((ItemSword)entityLivingBase.getHeldItem().getItem()).getDamageVsEntity();
                     amountF25 = amountF26;
                  }
               } else {
                  amountF25 = 0.0F;
               }

               float amountF27 = (amountF25 / 2.0F + 0.5F)
                  * (!entityLivingBase.onGround && entityLivingBase.lastTickPosY > entityLivingBase.posY ? 1.5F : 1.0F);
               amountF27 = this.active2 ? amountF27 / 2.0F : amountF27;
               amountF27 = this.resolveAngle2(mc.thePlayer, amountF27);
               amountF25 = 0.0F;
               if (mc.thePlayer.getHeldItem() != null) {
                  if (mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
                     float amountF28 = 4.0F
                        + BestSword.resolveAngle(mc.thePlayer.getHeldItem())
                        + ((ItemSword)mc.thePlayer.getHeldItem().getItem()).getDamageVsEntity();
                     amountF25 = amountF28;
                  }
               } else {
                  amountF25 = 0.0F;
               }

               float amountF29 = (amountF25 / 2.0F + 0.5F)
                  * (
                     (mc.thePlayer.onGround || !(mc.thePlayer.lastTickPosY > mc.thePlayer.posY)) && (!Criticals.activeState || !mc.thePlayer.onGround)
                        ? 1.0F
                        : 1.5F
                  );
               if (entityLivingBase instanceof EntityPlayer) {
                  amountF29 = ((EntityPlayer)entityLivingBase).isBlocking() ? amountF29 / 2.0F : amountF29;
                  amountF29 = this.resolveAngle2((EntityPlayer)entityLivingBase, amountF29);
               } else {
                  amountF29 = entityLivingBase.isEating() ? amountF29 / 2.0F : amountF29;
               }

               float amountF30 = scaledRes3.getScaledWidth() / 2 + value15 + 50 + 12;
               float amountF31 = scaledRes3.getScaledHeight() / 2 + value15 + 32 + 2;
               byte byteData6 = 120;
               byte byteData7 = 0;
               int minVal2 = Math.min(
                  360,
                  (int)(
                     (entityLivingBase.hurtResistantTime - (mc.timer.renderPartialTicks - 1.0F) - 10.0F)
                        / entityLivingBase.maxHurtResistantTime
                        * 2.0F
                        * 360.0F
                  )
               );
               KillAuraChestESP.renderDistance4(
                  amountF30,
                  amountF31,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(byteData6 / 360.0F, 0.6F, 0.3F),
                  Color.HSBtoRGB(byteData6 / 360.0F, 0.6F, 0.3F),
                  -180 + minVal2,
                  360 - minVal2,
                  this.animationTimer.getOutput()
               );
               KillAuraChestESP.renderDistance4(
                  amountF30,
                  amountF31,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(byteData6 / 360.0F, 0.6F, 0.9F),
                  Color.HSBtoRGB(byteData7 / 360.0F, 0.8F, 0.9F),
                  -180.0F,
                  minVal2,
                  this.animationTimer.getOutput()
               );
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               String str8 = String.valueOf(entityLivingBase.hurtResistantTime);
               FontManager.customFontRenderer36
                  .resolveIndex8(str8, amountF30 - 0.5F - FontManager.customFontRenderer36.getStringWidth(str8) / 2.0F, amountF31 - 3.0F, value18);
               amountF30 += 24.0F;
               minVal2 = Math.min(360, (int)(mc.thePlayer.computeFloatFromEntity(entityLivingBase) / 6.0F * 360.0F));
               KillAuraChestESP.renderDistance4(
                  amountF30,
                  amountF31,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(0.0F, 0.6F, 0.3F),
                  Color.HSBtoRGB(0.0F, 0.6F, 0.3F),
                  -180 + minVal2,
                  360 - minVal2,
                  this.animationTimer.getOutput()
               );
               KillAuraChestESP.renderDistance4(
                  amountF30,
                  amountF31,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(0.0F, 0.8F, 0.9F),
                  Color.HSBtoRGB(0.0F, 0.6F, 0.9F),
                  -180.0F,
                  minVal2,
                  this.animationTimer.getOutput()
               );
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               str8 = String.valueOf(SpeedUtil.transformDistance3(entityLivingBase.getDistanceToEntity(mc.thePlayer), 1));
               FontManager.customFontRenderer36
                  .resolveIndex8(str8, amountF30 - 0.5F - FontManager.customFontRenderer36.getStringWidth(str8) / 2.0F, amountF31 - 3.0F, value18);
               amountF30 += 24.0F;
               minVal2 = 180
                  - (int)Math.min(
                     360.0F,
                     -entityLivingBase.prevRotationYaw
                        - (entityLivingBase.rotationYaw - entityLivingBase.prevRotationYaw) * mc.timer.renderPartialTicks
                  );
               KillAuraChestESP.renderDistance6(
                  amountF30,
                  amountF31,
                  9.0F,
                  4.0F,
                  Color.HSBtoRGB(0.0F, 0.0F, 0.5F),
                  Color.HSBtoRGB(0.0F, 0.0F, 0.5F),
                  -180.0F,
                  360.0F,
                  this.animationTimer.getOutput()
               );
               Render2DUtil.a_(minVal2, amountF30, amountF31);
               GL11.glColor4f(1.0F, 1.0F, 1.0F, this.animationTimer.getOutput());
               mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/compass_arrow.png"));
               Gui.processDouble10(amountF30 - 1.0F, amountF31 - 9.0F, 0.0, 0.0, 2.5, 3.0, 2.5, 3.0);
               Render2DUtil.b_(minVal2, amountF30, amountF31);
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               int value19 = (int)ZeroDayClient.computeObjectFromClass(Speed.class).resolveAngle(-entityLivingBase.rotationYaw + 180.0F, 0.0, 360.0);
               if (value19 < 225 && value19 > 135) {
                  String str9 = "S";
               } else if (value19 < 315 && value19 > 225) {
                  String str10 = "E";
               } else if (value19 < 135 && value19 > 45) {
                  String str11 = "W";
               } else {
                  String str12 = "N";
               }

               FontManager.customFontRenderer10
                  .resolveIndex8(
                     String.valueOf(value19) + "\u00b0",
                     amountF30 - 0.25F - FontManager.customFontRenderer10.getStringWidth(String.valueOf(value19) + "\u00b0") / 2.0F,
                     amountF31 - 1.0F,
                     value18
                  );
               this.hasHealth = amountF29 * mc.thePlayer.getHealth()
                  > amountF27 * (KillAuraCubecraftUtil.isActive2() ? entityLivingBase.getCubeCraftHealth() : entityLivingBase.getHealth());
               GlStateManager.pushMatrix();
               GuiScreen.processFloat4(scaledRes3.getScaledWidth() / 2 + value15 + 50, scaledRes3.getScaledHeight() / 2 + value15 + 54, this.animationTimer6.getOutput());
               FontManager.customFontRenderer20
                  .resolveIndex6(
                     "Winning",
                     scaledRes3.getScaledWidth() / 2 + value15 + 50,
                     scaledRes3.getScaledHeight() / 2 + value15 + 54,
                     Render2DUtil.transformIndex3(value18, this.animationTimer6.getOutput())
                  );
               GlStateManager.popMatrix();
               GlStateManager.pushMatrix();
               GuiScreen.processFloat4(
                  scaledRes3.getScaledWidth() / 2 + value15 + 50, scaledRes3.getScaledHeight() / 2 + value15 + 54, 1.0F - this.animationTimer6.getOutput()
               );
               FontManager.customFontRenderer20
                  .resolveIndex6(
                     "Losing",
                     scaledRes3.getScaledWidth() / 2 + value15 + 50,
                     scaledRes3.getScaledHeight() / 2 + value15 + 54,
                     Render2DUtil.transformIndex3(value18, 1.0F - this.animationTimer6.getOutput())
                  );
               GlStateManager.popMatrix();
               GlStateManager.popMatrix();
            }

            this.hasAnimationTimer62 = hasAnimationTimer2;
         }
      }
   }

   public static final float transformAngle(float amountF, float amountF2) {
      float amountF3 = Math.abs(amountF2 - amountF) % 360.0F;
      return amountF3 > 180.0F ? 360.0F - amountF3 : amountF3;
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      
      
      
      
      
      
      if (this.aACSetting.is("AAC")) {
         Entity entity2 = null;
         entity2 = ZeroDayClient.getKillAuraSOUTHWidget()
            .resolveEntity(
               this.rangeSetting.getValue(),
               360.0F,
               this.rayTraceSetting.isEnabled(),
               (int)this.ticksExistedSetting.getValue(),
               this.invisiblesSetting.isEnabled() ? 1 : 0,
               this.neutralsSetting.canAcceptString3("Players") ? 1 : 0,
               this.neutralsSetting.canAcceptString3("Monsters") ? 1 : 0,
               this.neutralsSetting.canAcceptString3("Animals") ? 1 : 0,
               this.neutralsSetting.canAcceptString3("Neutrals") ? 1 : 0
            );
         if (entity2.isEntityAlive()) {
            if (entity2 != null) {
               EntityPlayerSP player3 = mc.thePlayer;
               player3.rotationPitch = (float)(player3.rotationPitch + ZeroDayClient.getKillAuraSOUTHWidget().resolveAngle2(entity2) / (1.5));
               EntityPlayerSP player4 = mc.thePlayer;
               player4.rotationYaw = (float)(player4.rotationYaw + ZeroDayClient.getKillAuraSOUTHWidget().resolveAngle5(entity2) / (1.5));
            }

            this.targetYaw2++;
            if (this.targetYaw2 >= 5 + this.random.nextInt(4) - this.random.nextInt(4)) {
               if (mc.objectMouseOver.typeOfHit == MovingObjectType.ENTITY && (!Team.activeState || !KillAuraEntityUtil.canAcceptEntity(this.entityLivingBase3))) {
                  ZeroDayClient.getKillAuraSOUTHWidget().sendEntityLivingBase((EntityLivingBase)mc.objectMouseOver.entityHit);
                  this.resetState2();
               }

               if (this.autoBlockSetting.isEnabled()
                  && mc.thePlayer.isSwingInProgress
                  && mc.thePlayer.inventory.getCurrentItem() != null
                  && !mc.thePlayer.isBlocking()
                  && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
                  mc.thePlayer.setItemInUse(mc.thePlayer.inventory.getCurrentItem(), mc.thePlayer.inventory.getCurrentItem().getMaxItemUseDuration());
                  this.resetState2();
               } else if (this.autoBlockSetting.isEnabled()
                  && mc.thePlayer.isSwingInProgress
                  && mc.thePlayer.inventory.getCurrentItem() != null
                  && !mc.thePlayer.isBlocking()
                  && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
                  mc.thePlayer.setItemInUse(mc.thePlayer.inventory.getCurrentItem(), mc.thePlayer.inventory.getCurrentItem().getMaxItemUseDuration());
                  this.resetState2();
               }

               this.targetYaw2 = 1;
            }

            if (this.autoBlockSetting.isEnabled() && this.hasTargetZ && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
               mc.thePlayer
                  .sendQueue
                  .addToSendQueue(
                     new C07PacketPlayerDigging(
                        Action.RELEASE_USE_ITEM,
                        ZeroDayClient.getKillAuraSOUTHWidget().resolveBlockPos(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ),
                        ZeroDayClient.getKillAuraSOUTHWidget().resolveEnumFacing((int)mc.thePlayer.posX, (int)mc.thePlayer.posY, (int)mc.thePlayer.posZ)
                     )
                  );
               this.hasTargetZ = false;
               this.resetState2();
            }

            if (!this.autoBlockSetting.isEnabled() && mc.thePlayer.isUsingItem() && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
               mc.thePlayer
                  .sendQueue
                  .addToSendQueue(
                     new C07PacketPlayerDigging(
                        Action.RELEASE_USE_ITEM,
                        ZeroDayClient.getKillAuraSOUTHWidget().resolveBlockPos(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ),
                        ZeroDayClient.getKillAuraSOUTHWidget().resolveEnumFacing((int)mc.thePlayer.posX, (int)mc.thePlayer.posY, (int)mc.thePlayer.posZ)
                     )
                  );
               this.resetState2();
            }
         }
      }
   }

   public String resolveString(Object... objArr) {
      String[] textArr = new String[objArr.length];

      for (int idx = 0; idx < objArr.length; idx++) {
         textArr[idx] = String.valueOf(objArr[idx]);
      }

      return new Gson().toJson(textArr);
   }

   public void sendEntityLivingBase(EntityLivingBase living3) {
      
      
      
      
      double amountD = Math.abs(mc.thePlayer.moveForward) + Math.abs(mc.thePlayer.moveStrafing);
      if (Speed.hasMotionZ
         && ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.is("Mineplex")
         && amountD != 0.0
         && !mc.thePlayer.isInWater()
         && !mc.thePlayer.isSneaking()) {
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
      }

      if (!this.noSwingSetting.isEnabled()) {
         mc.thePlayer.swingItem();
      } else {
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C0APacketAnimation());
      }

      mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(living3, net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK));
      if (Speed.hasMotionZ
         && ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.is("Mineplex")
         && amountD != 0.0
         && !mc.thePlayer.isInWater()
         && !mc.thePlayer.isSneaking()
         && mc.thePlayer.onGround
         && mc.thePlayer.getHeldItem() != null) {
         for (int idx = 36; idx < 45; idx++) {
            if (mc.thePlayer.inventoryContainer.getSlot(idx).getStack() == null) {
               mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(idx - 36));
               break;
            }
         }
      }

      EventKillAuraEntity eventKillAuraEntity = new EventKillAuraEntity(living3).fire();
   }

   private static final boolean canAcceptKillAuraHelperUtil(KillAuraHelperUtil killAuraHelperUtil3) {
      return killAuraHelperUtil3.active;
   }

   private void handleIndex(int value, int value2) {
      
      
      mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, value2, 2, mc.thePlayer);
   }

   

   private static final boolean canAcceptEntityLivingBase(EntityLivingBase living4) {
      return !TargetCommand.entries2.contains(living4.getName());
   }

   double transformDistance(double posX, double posY, double posZ) {
      double amountD = posZ - posY;
      double amountD2 = posX - posY;
      return amountD2 - Math.floor(amountD2 / amountD) * amountD + posY;
   }

   public KillAura() {
      super("KillAura", "Destroy surrounding entities effortlessly.", 0, -1113857, Category.COMBAT);
      
      
      
      this.destroySurroundingArrayList = new ArrayList<>();
      this.random = new Random();
      this.rangeSetting = new NumberSetting("Range", 4.0, 1.0, 7.0, 0.1, this);
      this.sSetting = new ClampedNumberSetting("Attack Speed", 8.0, 18.0, 1.0, 20.0, 1.0, "/s", this);
      this.neutralsSetting = new MultiBooleanSetting(
         "Entities",
         this,
         new KillAuraMapEntry<>("Players", true),
         new KillAuraMapEntry<>("Monsters", false),
         new KillAuraMapEntry<>("Animals", false),
         new KillAuraMapEntry<>("Neutrals", false)
      );
      this.autoBlockSetting = new BooleanSetting("AutoBlock", false, this);
      this.autoDisableSetting = new BooleanSetting("AutoDisable", true, this);
      this.rayTraceSetting = new BooleanSetting("Ray Trace", true, this);
      this.noSwingSetting = new BooleanSetting("NoSwing", false, this);
      this.targetESPSetting = new BooleanSetting("Target ESP", true, this);
      this.oldSetting = new ModeSetting("Theme", "Jello", this, (java.util.function.Supplier<java.lang.Boolean>) this::getBoolean2, "Jello", "Old");
      this.targetColorSetting = new ColorSetting("Target Color", -1, this, (java.util.function.Supplier<java.lang.Boolean>) this::getBoolean);
      this.advancedSetting = new ModeSetting("Display", this, "Simple", "Off", "Advanced");
      this.deadSetting = new BooleanSetting("Dead", false, this);
      this.invisiblesSetting = new BooleanSetting("Invisibles", false, this);
      this.corpsesSetting = new BooleanSetting("Corpses", false, this);
      this.aACSetting = new ModeSetting("Mode", this, "Switch", "Tick", "AAC");
      this.fakeHitSetting = new NumberSetting("Fake Hit", 0.0, 0.0, 100.0, 1.0, "%", this);
      this.ticksExistedSetting = new NumberSetting("Ticks Existed", 0.0, 0.0, 200.0, 1.0, this);
      this.fOVSetting = new NumberSetting("FOV", 180.0, 1.0, 180.0, 1.0, "\u00b0", this);
      this.turnSpeedSetting = new NumberSetting("Turn Speed", 3.0, 0.0, 10.0, 1.0, this);
      this.cracksizeSetting = new NumberSetting("Cracksize", 1.0, 0.0, 5.0, 1.0, this);
      this.random2 = new Random();
      this.entityLivingBase3 = null;
      this.timerUtil = new TimerUtil();
      this.entries2 = Lists.newArrayList();
      this.animationTimer = new AnimationTimer();
      this.animationTimer6 = new AnimationTimer();
      this.updateState13();
   }

   public boolean canAcceptEntityLivingBase2(EntityLivingBase living5) {
      
      
      
      
      
      return (!living5.isDead || this.corpsesSetting.isActive())
         && mc.thePlayer.getDistanceToEntity(living5) <= this.rangeSetting.getValue()
         && (this.deadSetting.isEnabled() || !living5.isPlayerSleeping())
         && this.canAcceptEntityLivingBase3(living5, this.fOVSetting.getValue())
         && living5 != null
         && (KillAuraCubecraftUtil.isActive2() || living5.isEntityAlive())
         && living5 != mc.thePlayer
         && !AntiBot.entries.contains(living5)
         && (
            TargetCommand.hasEmpty
               ? TargetCommand.canAcceptEntity(living5)
               : living5 instanceof EntityOtherPlayerMP && this.neutralsSetting.canAcceptString3("Players")
                  || living5 instanceof EntityAnimal && this.neutralsSetting.canAcceptString3("Animals")
                  || canAcceptObject((Object)living5) && this.neutralsSetting.canAcceptString3("Neutrals")
                  || living5 instanceof EntityMob && this.neutralsSetting.canAcceptString3("Monsters")
         )
         && living5.ticksExisted > this.ticksExistedSetting.getValue()
         && (KillAuraCubecraftUtil.isActive2() || living5.getHealth() != 0.0 || this.corpsesSetting.isActive())
         && !this.canAcceptEntityLivingBase2(living5)
         && (!Team.activeState || !KillAuraEntityUtil.canAcceptEntity(living5));
   }

   public static final float resolveAngle(double amountD, double amountD2) {
      return (float)(Math.random() * (amountD - amountD2) + amountD2);
   }

   public static final void sendVec3(Vec3 vec4, Vec3 vec5, double amountD) {
      
      
      double distance = Math.sqrt(
         (vec5.xCoord - vec4.xCoord) * (vec5.xCoord - vec4.xCoord)
            + (vec5.yCoord - vec4.yCoord) * (vec5.yCoord - vec4.yCoord)
            + (vec5.zCoord - vec4.zCoord) * (vec5.zCoord - vec4.zCoord)
      );
      if (distance > amountD) {
         double amountD2 = Math.round(distance / amountD + (0.49999999999)) - 1L;
         double xCoord = vec4.xCoord;
         double yCoord = vec4.yCoord;
         double zCoord = vec4.zCoord;

         for (int idx = 1; idx < amountD2; idx++) {
            xCoord += (vec5.xCoord - vec4.xCoord) / amountD2;
            zCoord += (vec5.zCoord - vec4.zCoord) / amountD2;
            yCoord += (vec5.yCoord - vec4.yCoord) / amountD2;
            new BlockPos(xCoord, yCoord, zCoord);
            mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(xCoord, yCoord, zCoord, true));
         }

         mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(vec5.xCoord, vec5.yCoord, vec5.zCoord, true));
      } else {
         mc.thePlayer.sendQueue.addToSendQueue(new C04PacketPlayerPosition(vec5.xCoord, vec5.yCoord, vec5.zCoord, true));
      }
   }

   public void updateState2() {
      
      
      
      
      

      for (Entity entity3 : mc.theWorld.loadedEntityList) {
         if (entity3 instanceof EntityLivingBase
            && this.canAcceptEntityLivingBase2((EntityLivingBase)entity3)
            && entity3.getDistanceToEntity(mc.thePlayer) <= this.rangeSetting.getValue()
            && (!entity3.isDead || this.corpsesSetting.isActive())
            && (KillAuraCubecraftUtil.isActive2() || ((EntityLivingBase)entity3).getHealth() != 0.0F || this.corpsesSetting.isActive())
            && (this.invisiblesSetting.isEnabled() || this.rayTraceSetting.isEnabled() || !entity3.isInvisible())) {
            if (this.entityLivingBase3 == null) {
               this.entityLivingBase3 = (EntityLivingBase)entity3;
            }

            if (entity3.getDistanceToEntity(mc.thePlayer) < this.entityLivingBase3.getDistanceToEntity(mc.thePlayer)) {
               this.entityLivingBase3 = (EntityLivingBase)entity3;
            }
         }
      }
   }

   private EntityLivingBase getEntityLivingBase() {
      
      
      double amountD = (Double.MAX_VALUE) + 6.2291696E8;
      EntityLivingBase living6 = null;

      for (Object target : mc.theWorld.loadedEntityList) {
         if (target instanceof EntityLivingBase) {
            EntityLivingBase living7 = (EntityLivingBase)target;
            if (living7.getDistanceToEntity(mc.thePlayer) < amountD && this.canAcceptEntityLivingBase2(living7)) {
               living6 = living7;
               amountD = living7.getDistanceToEntity(mc.thePlayer);
            }
         }
      }

      return living6;
   }

   public void sendEntity(Entity entity4, boolean enabled) {
      
      
      
      
      
      
      mc.thePlayer.swingItem();
      if (enabled) {
         Criticals.sendPacketUpdate();
      } else {
         mc.getNetHandler().getNetworkManager().processPacket2(new C03PacketPlayer(true));
      }

      mc.getNetHandler()
         .getNetworkManager()
         .sendPacket(new C02PacketUseEntity(entity4, net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK));

      try {
         if (mc.thePlayer.getCurrentEquippedItem().isItemEnchanted()) {
            mc.thePlayer.onEnchantmentCritical(entity4);
         }
      } catch (Exception ex) {
      }

      EventKillAuraEntity eventKillAuraEntity2 = new EventKillAuraEntity(entity4).fire();
   }

   

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      if (this.aACSetting.is("Tick")) {
         if (eventMotion.getState() == EventState.PRE) {
            entityLivingBase2 = this.getEntityLivingBase();
            if (this.canAcceptEntityLivingBase2(entityLivingBase2)) {
               hasEntityLivingBase2 = true;
               float[] floatValArr = RotationJitterUtil.resolveAngleArray5(entityLivingBase2);
               entityLivingBase23 = floatValArr[0];
               targetPitch2 = floatValArr[1] - 8.0F;
               activeState = false;
               eventMotion.setYaw(resolveAngleArray(entityLivingBase2)[0]);
               eventMotion.setPitch(resolveAngleArray(entityLivingBase2)[1]);
               this.resetState2();
               this.entityLivingBase22 = eventMotion.getYaw();
               this.factor3 = eventMotion.getPitch();
            } else {
               hasEntityLivingBase2 = false;
            }
         } else {
            double amountD = 1.0E9;
            EntityLivingBase living8 = null;

            for (Object target : mc.theWorld.loadedEntityList) {
               if (target instanceof EntityLivingBase) {
                  EntityLivingBase living9 = (EntityLivingBase)target;
                  if (!(living9.getDistanceToEntity(mc.thePlayer) >= amountD) && this.canAcceptEntityLivingBase2(living9)) {
                     amountD = living9.getDistanceToEntity(mc.thePlayer);
                     living8 = living9;
                  }
               }
            }

            boolean condition = living8 != null
               && this.autoBlockSetting.isEnabled()
               && mc.thePlayer.getDistanceToEntity(living8) < 3.2F
               && mc.thePlayer.getHeldItem() != null
               && mc.thePlayer.getHeldItem().getItem() != null
               && mc.thePlayer.getHeldItem().getItem() instanceof ItemSword;
            if (condition && living8.getDistanceToEntity(mc.thePlayer) < 8.0F) {
               PlayerControllerMP playerControllerMP = mc.playerController;
               playerControllerMP.sendUseItem(mc.thePlayer, mc.theWorld, mc.thePlayer.inventory.getCurrentItem());
               this.resetState2();
            }

            if (this.canAcceptEntityLivingBase2(entityLivingBase2) && KillAuraHelperEntry.canAcceptTime(469L)) {
               if (!this.autoBlockSetting.isEnabled()) {
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.resetState2();
               }

               if (this.autoBlockSetting.isEnabled()) {
                  this.handleIndex(9, mc.thePlayer.inventory.currentItem);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.handleIndex(9, mc.thePlayer.inventory.currentItem);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.sendEntityLivingBase(entityLivingBase2);
                  this.resetState2();
               }

               entityLivingBase2 = null;
               KillAuraHelperEntry.updateState();
            }
         }
      }
   }

   public void sendEntityLivingBase2(EntityLivingBase living10, boolean enabled) {
      
      
      
      
      EventKillAuraEntity eventKillAuraEntity3 = new EventKillAuraEntity(living10).fire();
      double amountD = Math.abs(mc.thePlayer.moveForward) + Math.abs(mc.thePlayer.moveStrafing);
      if (Speed.hasMotionZ
         && ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.is("Mineplex")
         && amountD != 0.0
         && !mc.thePlayer.isInWater()
         && !mc.thePlayer.isSneaking()) {
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
      }

      mc.thePlayer.swingItem();
      mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(living10, net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK));
      if (Speed.hasMotionZ
         && ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.is("Mineplex")
         && amountD != 0.0
         && !mc.thePlayer.isInWater()
         && !mc.thePlayer.isSneaking()
         && mc.thePlayer.onGround
         && mc.thePlayer.getHeldItem() != null) {
         for (int idx = 36; idx < 45; idx++) {
            if (mc.thePlayer.inventoryContainer.getSlot(idx).getStack() == null) {
               mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(idx - 36));
               break;
            }
         }
      }
   }

   public static final int transformIndex(int value, int value2) {
      return (int)(value2 + (float)Math.random() * (value - value2));
   }

   public void sendEntityLivingBase3(EntityLivingBase living11) {
      
      
      
      if (mc.thePlayer.inventory.getCurrentItem() != null
         && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword
         && mc.thePlayer.getDistanceToEntity(living11) < 3.2F
         && !hasDistanceToEntity) {
         hasDistanceToEntity = true;
         mc.thePlayer
            .sendQueue
            .addToSendQueue(
               new C08PacketPlayerBlockPlacement(
                  new BlockPos(
                     -100.0F + this.random.nextFloat() * 200.0F,
                     -100.0F + this.random.nextFloat() * 200.0F,
                     -100.0F + this.random.nextFloat() * 200.0F
                  ),
                  255,
                  mc.thePlayer.getHeldItem(),
                  0.1F,
                  2.0F,
                  0.1F
               )
            );
      }
   }

   private Boolean getBoolean() {
      return this.targetESPSetting.isActive() && this.oldSetting.is("Jello");
   }

   public boolean canAcceptEntityLivingBase3(EntityLivingBase living12, double amountD) {
      double amountD2 = transformAngle(mc.thePlayer.rotationYaw, ESPEnumFacingUtil.resolveAngleArray4(living12)[0]);
      double amountD3;
      return amountD2 > 0.0 && amountD2 < amountD || -(amountD3 = amountD * (0.5)) < amountD2 && amountD2 < 0.0;
   }

   boolean canAcceptEntityLivingBase4(EntityLivingBase living13) {
      
      
      
      
      
      
      boolean enabled = this.neutralsSetting.canAcceptString3("Players");
      boolean enabled2 = this.neutralsSetting.canAcceptString3("Animals");
      boolean enabled3 = this.neutralsSetting.canAcceptString3("Neutrals");
      boolean activeState = Team.activeState;
      if (mc.thePlayer.isEntityAlive() && !(living13 instanceof EntityPlayerSP) && mc.thePlayer.getDistanceToEntity(living13) <= 40.0F) {
         if (living13.isPlayerSleeping()) {
            return false;
         }

         if (GuiZeroGuiZero.canAcceptString(living13.getName())) {
            return false;
         }

         if (AntiBot.entries.contains(living13)) {
            return false;
         }

         if (living13 instanceof EntityPlayer) {
            if (enabled) {
               EntityPlayer player5 = (EntityPlayer)living13;
               if ((player5.isEntityAlive() || player5.getHealth() != 0.0 || this.corpsesSetting.isActive())
                  && (Team.activeState && KillAuraEntityUtil.canAcceptEntity(player5) || !activeState)
                  && (this.rayTraceSetting.isEnabled() || !player5.isInvisible())
                  && !GuiZeroGuiZero.canAcceptString(player5.getName())) {
                  return true;
               }

               return false;
            }
         } else if (!living13.isEntityAlive()) {
            return false;
         }

         if (living13 instanceof EntityMob && enabled2) {
            return true;
         }

         if ((living13 instanceof EntityAnimal || living13 instanceof EntityVillager) && enabled2) {
            return true;
         }

         if (canAcceptObject((Object)living13) && enabled3) {
            return true;
         }
      }

      return false;
   }

   public static final float[] resolveAngleArray(Entity entity5) {
      double deltaX = entity5.posX - mc.thePlayer.posX;
      double deltaZ = entity5.posZ - mc.thePlayer.posZ;
      double amountD = entity5.posY - (3.5) + entity5.getEyeHeight() - mc.thePlayer.posY + mc.thePlayer.getEyeHeight();
      double amountD2 = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float angleDeg = (float)Math.toDegrees(-Math.atan(deltaX / deltaZ));
      float amountF = (float)(-Math.toDegrees(Math.atan(amountD / amountD2)));
      Random random3 = new Random();
      float amountF2 = random3.nextFloat() * 6.0F - 3.0F;
      float amountF3 = random3.nextFloat() * 6.0F - 3.0F;
      if (deltaZ < 0.0 && deltaX < 0.0) {
         angleDeg = (float)(90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX)));
      } else if (deltaZ < 0.0 && deltaX > 0.0) {
         angleDeg = (float)((-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX)));
      }

      return new float[]{
         angleDeg + amountF2 >= -180.0F && angleDeg + amountF2 <= 180.0F && Float.isFinite(angleDeg + amountF2) ? angleDeg + amountF2 : angleDeg,
         amountF + amountF3 >= -90.0F && amountF + amountF3 <= 90.0F && Float.isFinite(amountF + amountF3) ? amountF + amountF3 : amountF
      };
   }

   @Override
   public void onEnable() {
      
      
      
      hasAnimationTimer6 = true;
      hasThePlayer = false;
      entityLivingBase2 = null;
      activeState = false;
      if (Speed.hasMotionZ && ZeroDayClient.computeObjectFromClass(Speed.class).lowHopSetting.is("Mineplex")) {
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
         this.resetState2();
      }

      if (ZeroDayClient.computeObjectFromClass(Fly.class).vanillaSetting.is("CubeCraft")
         && (Fly.hasCapabilities || Timer.timerSpeed != 1.0F || Timer.timerSpeed != 1.0F && !mc.thePlayer.onGround)) {
         GuiZeroCustomUtil.handleString("Module Conflict", "KillAura may not be enabled while CubeCraft gliding", 2000L, GuiZeroModeType.IMPORTANT);
         this.toggle();
      }

      if (mc.thePlayer != null) {
         hasDistanceToEntity = mc.thePlayer.isBlocking();
         entityLivingBase23 = mc.thePlayer.rotationYaw;
         factor = targetYaw3;
         factor2 = targetPitch;
         targetYaw3 = (float)this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
         targetYaw = (float)this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
         entityLivingBase23 = (float)this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
         targetPitch = mc.thePlayer.rotationPitch;
         targetPitch2 = mc.thePlayer.rotationPitch;
      }
   }

   protected float resolveAngle2(EntityPlayer player6, float amountF) {
      int value = 25 - player6.getTotalArmorValue();
      float amountF2 = amountF * value;
      return amountF2 / 25.0F;
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      this.animationTimer6.interpolate(this.hasHealth ? 1 : 0, 2.0F);
      this.animationTimer.interpolate(this.hasAnimationTimer62 ? 1 : 0, 2.0F);

      for (KillAuraHelperUtil killAuraHelperUtil4 : this.entries2) {
         if (killAuraHelperUtil4.active) {
            break;
         }

         killAuraHelperUtil4.updateState();
      }
   }

   public static final double resolveDistance(Entity entity6) {
      Minecraft mcClient = mc;
      double deltaX = entity6.posX - mcClient.thePlayer.posX;
      double deltaY = entity6.posY - mcClient.thePlayer.posY;
      double deltaZ = entity6.posZ - mcClient.thePlayer.posZ;
      if (deltaY > (-0.2)) {
         deltaY = entity6.posY - (mcClient.thePlayer.posY + (1.0));
      } else if (deltaY < 0.3) {
         deltaY = entity6.posY + (1.0) - mcClient.thePlayer.posY;
      }

      return deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ;
   }

   public void sendPacketUpdate() {
      
      
      if (mc.thePlayer.inventory.getCurrentItem() != null && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword && hasDistanceToEntity) {
         hasDistanceToEntity = false;
         mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
      }
   }

   @Override
   public void updateState() {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (this.isEnabled()) {
         if (!hasAnimationTimer6) {
            this.toggle();
         }

         if (KillAuraCubecraftUtil.isActive2()) {
            for (Object target : mc.theWorld.loadedEntityList) {
               if (target instanceof EntityPlayer && !((EntityPlayer)target).isInvisible() && ((EntityPlayer)target).getDistanceToEntity(mc.thePlayer) < 10.0F
                  )
                {
                  Scoreboard scoreboard2 = ((EntityPlayer)target).getWorldScoreboard();
                  ScoreObjective scoreObjective = scoreboard2.getObjectiveInDisplaySlot(2);
                  if (scoreObjective != null) {
                     Score score = scoreboard2.getValueFromObjective(((EntityPlayer)target).getName(), scoreObjective);
                     if (scoreObjective.getDisplayName().contains("\u2764")) {
                        ((EntityPlayer)target).setCubeCraftHealth(score.getScorePoints() * 2);
                     }
                  }
               }
            }
         }

         this.setDisplayName(
            "KillAura \u00a77R: "
               + GuiZeroUtil.transformDistance(this.rangeSetting.getValue(), 1)
               + " APS: "
               + this.sSetting.getMinValue()
               + " - "
               + this.sSetting.getMaxValue()
         );
         if (mc.thePlayer.ticksExisted <= 6 && this.autoDisableSetting.isEnabled()) {
            ZeroDayClient.updateString2("KillAura Disabled on \u00a7aRespawn");
            this.toggle();
         }

         if (this.aACSetting.is("Single")) {
            if (this.autoBlockSetting.isEnabled()
               && hasEntityLivingBase2
               && mc.thePlayer.getHeldItem() != null
               && mc.thePlayer.getHeldItem().getItem() != null
               && mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
               mc.playerController.sendUseItem(mc.thePlayer, mc.theWorld, mc.thePlayer.inventory.getCurrentItem());
               this.resetState2();
            }

            float amountF = (float)((1000.0) / this.sSetting.getRandomValue());
            if (this.timerUtil.hasTimeElapsed((long)amountF, true)) {
               for (Object entityLivingBase3 : mc.theWorld.loadedEntityList) {
                  if (entityLivingBase3 instanceof EntityLivingBase
                     && hasAnimationTimer6
                     && ((this.entityLivingBase3 = (EntityLivingBase)entityLivingBase3).getName() != mc.thePlayer.getName() || this.entityLivingBase3 != mc.thePlayer)) {
                     float distance = mc.thePlayer.getDistanceToEntity(this.entityLivingBase3);
                     if (!(distance >= this.rangeSetting.getValue())
                        && (this.invisiblesSetting.isEnabled() || this.rayTraceSetting.isEnabled() || !this.entityLivingBase3.isInvisible())
                        && this.entityLivingBase3.isEntityAlive()
                        && !GuiZeroGuiZero.canAcceptString(this.entityLivingBase3.getName())
                        && (!Team.activeState || !KillAuraEntityUtil.canAcceptEntity(this.entityLivingBase3))
                        && !this.entityLivingBase3.isPlayerSleeping()) {
                        if (this.canAcceptEntityLivingBase2(this.entityLivingBase3)) {
                           hasEntityLivingBase2 = true;
                        }

                        this.updateState2();
                        if (this.canAcceptEntityLivingBase2(this.entityLivingBase3)) {
                           name2 = this.entityLivingBase3.getName();
                           health = this.entityLivingBase3.getHealth();
                           if (this.entityLivingBase3.canEntityBeSeen(mc.thePlayer)) {
                              hasThePlayer = true;
                              if (!Team.activeState || !KillAuraEntityUtil.canAcceptEntity(this.entityLivingBase3)) {
                                 if (!mc.thePlayer.onGround && !(mc.thePlayer.motionX > 0.4) && !(mc.thePlayer.motionX < (-0.4))) {
                                    ;
                                 }

                                 float[] floatValArr2 = RotationJitterUtil.resolveAngleArray5(this.entityLivingBase3);
                                 entityLivingBase23 = floatValArr2[0];
                                 targetPitch2 = floatValArr2[1] - 8.0F;
                                 activeState = false;
                                 boolean blocking = mc.thePlayer.isBlocking();
                                 if (!this.noSwingSetting.isEnabled()) {
                                    mc.thePlayer.swingItem();
                                    this.resetState2();
                                 } else {
                                    mc.thePlayer.sendQueue.addToSendQueueSilent(new C0APacketAnimation());
                                    this.resetState2();
                                 }

                                 if (blocking) {
                                    mc.thePlayer
                                       .sendQueue
                                       .addToSendQueue(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, new BlockPos(0, 0, 0), EnumFacing.UP));
                                    this.resetState2();
                                 }

                                 mc.thePlayer
                                    .sendQueue
                                    .addToSendQueue(
                                       new C02PacketUseEntity(this.entityLivingBase3, net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK)
                                    );
                                 this.resetState2();
                                 if (activeState2) {
                                    for (int idx = 0; idx < this.cracksizeSetting.getValue(); idx++) {
                                       mc.effectRenderer.emitParticleAtEntity(this.entityLivingBase3, EnumParticleTypes.CRIT_MAGIC);
                                       mc.thePlayer.onCriticalHit(this.entityLivingBase3);
                                    }
                                 }

                                 EventKillAuraEntity eventKillAuraEntity4 = new EventKillAuraEntity(this.entityLivingBase3).fire();
                                 return;
                              }
                           }
                        }
                     } else {
                        mc.thePlayer.getDistanceToEntity(this.entityLivingBase3);
                        hasEntityLivingBase2 = false;
                     }
                  }
               }
            }
         }
      }
   }

   public String resolveString2(EntityPlayer player7) {
      NetworkPlayerInfo networkPlayerInfo = mc.thePlayer.sendQueue.getPlayerInfo(player7.getName());
      int value = networkPlayerInfo != null ? networkPlayerInfo.getResponseTime() : -1;
      return String.valueOf(value);
   }

   public boolean canAcceptEntityLivingBase5(EntityLivingBase living14) {
      
      
      
      
      
      
      return living14 == null
         ? false
         : (!living14.isDead || this.corpsesSetting.isActive())
            && (!this.rayTraceSetting.isEnabled() || mc.thePlayer.canEntityBeSeen(living14))
            && (KillAuraCubecraftUtil.isActive2() || living14.isEntityAlive())
            && (this.deadSetting.isEnabled() || !living14.isPlayerSleeping())
            && this.canAcceptEntityLivingBase3(living14, this.fOVSetting.getValue())
            && living14 != mc.thePlayer
            && !AntiBot.entries.contains(living14)
            && (
               TargetCommand.hasEmpty
                  ? TargetCommand.canAcceptEntity(living14)
                  : living14 instanceof EntityOtherPlayerMP && this.neutralsSetting.canAcceptString3("Players")
                     || living14 instanceof EntityAnimal && this.neutralsSetting.canAcceptString3("Animals")
                     || living14 instanceof EntityMob && this.neutralsSetting.canAcceptString3("Monsters")
                     || canAcceptObject((Object)living14) && this.neutralsSetting.canAcceptString3("Neutrals")
            )
            && living14.getDistanceToEntity(mc.thePlayer) <= (mc.thePlayer.canEntityBeSeen(living14) ? this.rangeSetting.getValue() : 3.0)
            && (!living14.isInvisible() || this.rayTraceSetting.isEnabled())
            && living14.ticksExisted > this.ticksExistedSetting.getValue()
            && !GuiZeroGuiZero.canAcceptString(living14.getName())
            && (!Team.activeState || !KillAuraEntityUtil.canAcceptEntity(living14));
   }

   @Override
   public void onDisable() {
      
      this.animationTimer.setImmediate(0.0F);
      this.animationTimer6.setImmediate(0.0F);
      hasAnimationTimer6 = false;
      hasThePlayer = false;
      this.destroySurroundingArrayList.clear();
      if (hasDistanceToEntity && mc.thePlayer.inventory.getCurrentItem() != null && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
         mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
         hasDistanceToEntity = false;
         this.resetState2();
      }

      activeState = false;
      hasEntityLivingBase2 = false;
      entityLivingBase23 = mc.thePlayer.rotationYaw;
      targetPitch2 = mc.thePlayer.rotationPitch;
      this.targetYaw2 = 0;
      if (this.autoBlockSetting.isEnabled()) {
         mc.thePlayer.itemInUseCount = 0;
      }
   }

   static {
      players = "players";
      activeState2 = true;
      entries = new ArrayList<>();
   }




   public static final boolean canAcceptObject(Object target) {
      return target instanceof EntitySquid
         || target instanceof EntityVillager
         || target instanceof EntitySlime
         || target instanceof EntityIronGolem
         || target instanceof EntityBat;
   }

   private Boolean getBoolean2() {
      return this.targetESPSetting.isActive();
   }

   public static final boolean canAcceptDistance(double amountD, double amountD2, double amountD3, double amountD4) {
      
      
      double amountD5 = Math.round(Math.sqrt(mc.thePlayer.getDistanceSq(amountD, amountD2, amountD3)) / amountD4 + (0.49999999999)) - 1L;
      double posX = mc.thePlayer.posX;
      double posY = mc.thePlayer.posY;
      double posZ = mc.thePlayer.posZ;

      for (int idx = 1; idx < amountD5; idx++) {
         posX += (amountD - mc.thePlayer.posX) / amountD5;
         posZ += (amountD3 - mc.thePlayer.posZ) / amountD5;
         posY += (amountD2 - mc.thePlayer.posY) / amountD5;
         Math.round(posY + (0.49999999999));
         BlockPos pos = new BlockPos(posX, posY, posZ);
         BlockPos pos2 = new BlockPos(posX, posY + (1.0), posZ);
         if (!(mc.theWorld.getBlockState(pos).getBlock() instanceof BlockPressurePlate)
            && !(mc.theWorld.getBlockState(pos).getBlock() instanceof BlockPressurePlate)
            && (!mc.theWorld.getBlockState(pos).getBlock().isTranslucent() || !mc.theWorld.getBlockState(pos2).getBlock().isTranslucent())) {
            return false;
         }
      }

      return true;
   }

   private boolean canAcceptEntity(Entity entity7) {
      return entity7 instanceof EntityPlayer && GuiZeroGuiZero.canAcceptString(entity7.getName());
   }

   public void onMotion2(EventMotion eventMotion2) {
      
      
      
      
      
      
      
      
      
      if (this.aACSetting.is("Switch")) {
         if (entityLivingBase2 != null
            && mc.thePlayer.inventory.getCurrentItem() != null
            && this.autoBlockSetting.isEnabled()
            && mc.thePlayer.getDistanceToEntity(entityLivingBase2) < 3.2F
            && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
            mc.thePlayer.itemInUseCount = 1;
         }

         if (eventMotion2.getState() != EventState.PRE) {
            if ((this.autoBlockSetting.isEnabled() || mc.thePlayer.isBlocking()) && entityLivingBase2 != null) {
               this.sendEntityLivingBase3(entityLivingBase2);
               this.resetState2();
            }
         } else {
            this.destroySurroundingArrayList.clear();

            for (Entity entity8 : mc.theWorld.loadedEntityList) {
               if (entity8 instanceof EntityLivingBase) {
                  EntityLivingBase living15 = (EntityLivingBase)entity8;
                  if (this.canAcceptEntityLivingBase5(living15)) {
                     this.destroySurroundingArrayList.add(living15);
                  }
               }
            }

            if (TargetCommand.hasEmpty) {
               boolean enabled = false;

               for (Entity entity9 : this.destroySurroundingArrayList) {
                  if (TargetCommand.entries2.contains(entity9.getName())) {
                     enabled = true;
                  }
               }

               if (enabled) {
                  this.destroySurroundingArrayList.removeIf((java.util.function.Predicate<net.minecraft.entity.EntityLivingBase>) KillAura::canAcceptEntityLivingBase);
               }
            }

            if (!this.destroySurroundingArrayList.isEmpty()) {
               double amountD = (Double.MAX_VALUE) - 4.2589238E8;
               EntityLivingBase living16 = null;

               for (int idx = 0; idx < this.destroySurroundingArrayList.size(); idx++) {
                  EntityLivingBase living17 = this.destroySurroundingArrayList.get(idx);
                  if (!this.canAcceptEntityLivingBase5(living17)) {
                     this.destroySurroundingArrayList.remove(living17);
                  }

                  if (living17.getDistanceToEntity(mc.thePlayer) < amountD && living17.getDistanceToEntity(mc.thePlayer) < this.rangeSetting.getValue()) {
                     living16 = living17;
                     amountD = living17.getDistanceToEntity(mc.thePlayer);
                  }
               }

               entityLivingBase2 = living16;
            } else {
               targetYaw3 = (float)this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
               targetYaw = (float)this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
               entityLivingBase23 = (float)this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
               targetPitch = mc.thePlayer.rotationPitch;
               targetPitch2 = mc.thePlayer.rotationPitch;
               hasEntityLivingBase2 = false;
               entityLivingBase2 = null;
            }

            if (this.canAcceptEntityLivingBase5(entityLivingBase2)) {
               hasEntityLivingBase2 = true;
               float[] floatValArr3 = RotationJitterUtil.resolveAngleArray5(entityLivingBase2);
               entityLivingBase23 = (float)this.transformDistance(floatValArr3[0], (-180.0), 180.0);
               targetPitch2 = floatValArr3[1] - 8.0F;
               if (entityLivingBase23 >= 0.0F && entityLivingBase23 <= 180.0F) {
                  factor = targetYaw3;
               } else {
                  factor = targetYaw;
               }

               factor2 = targetPitch;
               if (this.turnSpeedSetting.getValue() > 0.0 && this.turnSpeedSetting.getValue() < 10.0) {
                  if (entityLivingBase23 >= 0.0F && entityLivingBase23 <= 180.0F) {
                     if (targetYaw3 > entityLivingBase23) {
                        targetYaw3 = (float)(
                           targetYaw3 + ((entityLivingBase23 - targetYaw3) / (4.25 - this.turnSpeedSetting.getValue() / (3.0)) + (0.1))
                        );
                     } else if (targetYaw3 < entityLivingBase23) {
                        targetYaw3 = (float)(
                           targetYaw3 + ((entityLivingBase23 - targetYaw3) / (4.25 - this.turnSpeedSetting.getValue() / (3.0)) + (0.1))
                        );
                     }

                     targetYaw = -entityLivingBase23;
                  } else {
                     if (targetYaw > entityLivingBase23) {
                        targetYaw = (float)(
                           targetYaw
                              + ((entityLivingBase23 - targetYaw) / (4.25 - this.turnSpeedSetting.getValue() / (3.0)) + (0.1))
                        );
                     } else if (targetYaw < entityLivingBase23) {
                        targetYaw = (float)(
                           targetYaw
                              + ((entityLivingBase23 - targetYaw) / (4.25 - this.turnSpeedSetting.getValue() / (3.0)) + (0.1))
                        );
                     }

                     targetYaw3 = -entityLivingBase23;
                  }

                  if (targetPitch > targetPitch2) {
                     targetPitch = (float)(
                        targetPitch
                           + ((targetPitch2 - targetPitch) / (4.25 - this.turnSpeedSetting.getValue() / (3.0)) + (0.1))
                     );
                  } else if (targetPitch < targetPitch2) {
                     targetPitch = (float)(
                        targetPitch
                           + ((targetPitch2 - targetPitch) / (4.25 - this.turnSpeedSetting.getValue() / (3.0)) + (0.1))
                     );
                  }
               }

               if (this.turnSpeedSetting.getValue() > 0.0 && this.turnSpeedSetting.getValue() < 10.0) {
                  Random random4 = new Random();
                  float amountF = (random4.nextInt(800) - 400.0F) / 100.0F;
                  float amountF2 = (random4.nextInt(600) - 300.0F) / 100.0F;
                  float amountF3 = entityLivingBase23 >= 0.0F && entityLivingBase23 <= 180.0F ? targetYaw3 : targetYaw;
                  float amountF4 = targetPitch;
                  eventMotion2.setYaw(amountF3 + amountF >= -180.0F && amountF3 + amountF <= 180.0F && Float.isFinite(amountF3 + amountF) ? amountF3 + amountF : amountF3);
                  eventMotion2.setPitch(amountF4 + amountF2 >= -90.0F && amountF4 + amountF2 <= 90.0F && Float.isFinite(amountF4 + amountF2) ? amountF4 + amountF2 : amountF4);
                  this.resetState2();
                  this.entityLivingBase22 = eventMotion2.getYaw();
                  this.factor3 = eventMotion2.getPitch();
                  boolean condition = ZeroDayClient.getKillAuraSOUTHWidget().isActive()
                     && Criticals.activeState
                     && ZeroDayClient.computeObjectFromClass(Criticals.class).legitSetting.is("Hypixel")
                     && !Speed.hasMotionZ
                     && !Fly.hasCapabilities
                     && mc.thePlayer.fallDistance < 1.0F
                     && !mc.gameSettings.keyBindJump.isKeyDown();
                  if (condition) {
                     if (this.keyDown >= 1) {
                        this.keyDown = 0;
                     } else {
                        this.keyDown++;
                     }
                  }
               } else {
                  float[] floatValArr4 = resolveAngleArray(entityLivingBase2);
                  eventMotion2.setYaw(floatValArr4[0]);
                  eventMotion2.setPitch(floatValArr4[1]);
                  this.resetState2();
                  this.entityLivingBase22 = eventMotion2.getYaw();
                  this.factor3 = eventMotion2.getPitch();
               }

               activeState = false;
            }

            if (!Scaffold.hasHotbarSlot || Scaffold.hotbarSlot == 0) {
               Random random5 = new Random();
               float amountF5 = (float)((1000.0) / this.sSetting.getRandomValue());
               boolean enabled2 = true;
               if (this.turnSpeedSetting.getValue() > 0.0 && this.turnSpeedSetting.getValue() < 10.0) {
                  mc.entityRenderer
                     .processFloat(
                        1.0F,
                        entityLivingBase23 >= 0.0F && entityLivingBase23 <= 180.0F ? targetYaw3 : targetYaw,
                        targetPitch,
                        factor,
                        factor2
                     );
                  if (mc.movingObjectPosition.entityHit != entityLivingBase2 && this.rayTraceSetting.isEnabled()) {
                     entityLivingBase2 = (EntityLivingBase)mc.movingObjectPosition.entityHit;
                  }

                  if (this.rayTraceSetting.isEnabled() && (mc.movingObjectPosition == null || entityLivingBase2 == null)) {
                     enabled2 = false;
                  }
               }

               if (enabled2 && entityLivingBase2 != null && KillAuraHelperEntry.canAcceptTime((long)amountF5)) {
                  if ((this.autoBlockSetting.isEnabled() || mc.thePlayer.isBlocking()) && hasDistanceToEntity && entityLivingBase2 != null) {
                     this.sendPacketUpdate();
                     this.resetState2();
                  }

                  if (this.fakeHitSetting.getValue() > 0.0) {
                     if (random5.nextInt(100) < this.fakeHitSetting.getValue()) {
                        if (!this.noSwingSetting.isEnabled()) {
                           mc.thePlayer.swingItem();
                           this.resetState2();
                        } else {
                           mc.thePlayer.sendQueue.addToSendQueueSilent(new C0APacketAnimation());
                           this.resetState2();
                        }
                     } else {
                        this.sendEntityLivingBase2(entityLivingBase2, this.autoBlockSetting.isEnabled());
                        this.resetState2();
                     }
                  } else {
                     this.sendEntityLivingBase2(entityLivingBase2, this.autoBlockSetting.isEnabled());
                     this.resetState2();
                  }

                  if (activeState2) {
                     for (int idx2 = 0; idx2 < this.cracksizeSetting.getValue(); idx2++) {
                        mc.effectRenderer.emitParticleAtEntity(entityLivingBase2, EnumParticleTypes.CRIT_MAGIC);
                        mc.thePlayer.onCriticalHit(entityLivingBase2);
                     }
                  }

                  this.destroySurroundingArrayList.remove(entityLivingBase2);
                  KillAuraHelperEntry.updateState();
               }
            }
         }

         if (entityLivingBase2 == null || !hasEntityLivingBase2) {
            if (mc.thePlayer.itemInUseCount == 1
               && mc.thePlayer.inventory.getCurrentItem() != null
               && this.autoBlockSetting.isEnabled()
               && mc.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword) {
               mc.thePlayer.itemInUseCount = 0;
            }

            if (hasDistanceToEntity && this.autoBlockSetting.isEnabled()) {
               this.sendPacketUpdate();
               this.resetState2();
            }
         }
      }
   }
}
