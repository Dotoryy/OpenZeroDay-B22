package intent.zeroday.module.impl.meme;

import intent.zeroday.event.impl.EventKillAuraEntity;
import intent.zeroday.event.impl.EventRenderWorld;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

public final class SuperheroFX extends Module {
   transient List<String> fatalityList;
   public static ArrayList<SuperheroFX$GuiModernHelperEntry> entries = new ArrayList<>();
   public transient NumberSetting amountMultiplierSetting;
   private transient TimerUtil superherofxTimerUtil;
   public static boolean activeState = false;
   public transient BooleanSetting alwaysFaceSetting;
   public transient Random random;

   public void onKillAuraEntity(EventKillAuraEntity eventKillAuraEntity) {
      
      if (this.superherofxTimerUtil.hasTimeElapsed((long)((750.0) / this.amountMultiplierSetting.getValue()), true)) {
         if (((EntityLivingBase)eventKillAuraEntity.getEntity2()).getHealth() == 0.0F) {
            entries.add(
               new SuperheroFX$GuiModernHelperEntry(
                  this,
                  eventKillAuraEntity.getEntity2().posX + KillAura.resolveAngle((-1.0), 1.0),
                  eventKillAuraEntity.getEntity2().posY + eventKillAuraEntity.getEntity2().getEyeHeight() / 3.0F + KillAura.resolveAngle(0.0, 1.0),
                  eventKillAuraEntity.getEntity2().posZ + KillAura.resolveAngle((-1.0), 1.0),
                  mc.thePlayer.rotationYaw,
                  mc.thePlayer.rotationPitch,
                  6,
                  mc.thePlayer.ticksExisted,
                  new Random().nextInt(7)
               )
            );
         } else {
            entries.add(
               new SuperheroFX$GuiModernHelperEntry(
                  this,
                  eventKillAuraEntity.getEntity2().posX + KillAura.resolveAngle((-1.0), 1.0),
                  eventKillAuraEntity.getEntity2().posY + eventKillAuraEntity.getEntity2().getEyeHeight() / 3.0F + KillAura.resolveAngle(0.0, 1.0),
                  eventKillAuraEntity.getEntity2().posZ + KillAura.resolveAngle((-1.0), 1.0),
                  mc.thePlayer.rotationYaw,
                  mc.thePlayer.rotationPitch,
                  new Random().nextInt(6),
                  mc.thePlayer.ticksExisted,
                  new Random().nextInt(7)
               )
            );
         }
      }
   }

   private static final boolean canAcceptSuperheroFXGuiModernHelperEntry(SuperheroFX$GuiModernHelperEntry guiModernHelperEntry) {
      return (mc.thePlayer.ticksExisted - guiModernHelperEntry.offsetPx2) * (0.02) > 1.0;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public float transformAngle(float amountF) {
      return amountF;
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      for (SuperheroFX$GuiModernHelperEntry guiModernHelperEntry2 : entries) {
         guiModernHelperEntry2.updateState();
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
      entries.clear();
   }

   public SuperheroFX() {
      super("SuperheroFX", "Spontaneously creates text particles describing the situation.", 0, -37376, Category.MEME);
      
      
      
      this.superherofxTimerUtil = new TimerUtil();
      this.random = new Random();
      this.amountMultiplierSetting = new NumberSetting("Amount Multiplier", 1.0, 0.5, 15.0, 0.5, this);
      this.fatalityList = Arrays.asList("KAPOW", "WHAM", "BAM", "SMASH", "KABOOM", "ZAP", "FATALITY");
      this.alwaysFaceSetting = new BooleanSetting("Always Face", true, this);
      this.updateState13();
   }

   public void onRenderWorld(EventRenderWorld eventRenderWorld) {
      
      if (mc.thePlayer.ticksExisted < 5) {
         entries.clear();
      }

      for (SuperheroFX$GuiModernHelperEntry guiModernHelperEntry3 : entries) {
         this.renderSuperheroFXGuiModernHelperEntry(
            guiModernHelperEntry3,
            guiModernHelperEntry3.coordVal,
            guiModernHelperEntry3.coordVal6,
            guiModernHelperEntry3.coordVal3,
            guiModernHelperEntry3.offsetPx,
            guiModernHelperEntry3.offsetPx2,
            guiModernHelperEntry3.offsetPx3
         );
      }

      entries.removeIf(SuperheroFX::canAcceptSuperheroFXGuiModernHelperEntry);
   }

   public void renderSuperheroFXGuiModernHelperEntry(SuperheroFX$GuiModernHelperEntry guiModernHelperEntry4, double posX, double posY, double posZ, int posX2, int posY2, int posZ2) {
      
      
      
      
      posX += guiModernHelperEntry4.coordVal4 * this.transformAngle(guiModernHelperEntry4.superheroFXHelper.getAngle());
      posY += guiModernHelperEntry4.coordVal2 * this.transformAngle(guiModernHelperEntry4.superheroFXHelper.getAngle());
      posZ += guiModernHelperEntry4.coordVal5 * this.transformAngle(guiModernHelperEntry4.superheroFXHelper.getAngle());
      
      GL11.glPushMatrix();
      Render2DUtil.B_();
      GL11.glDisable(2884);
      float amountF = 0.0315F;
      float amountF2 = mc.thePlayer.ticksExisted * mc.timer.renderPartialTicks + (mc.thePlayer.ticksExisted - 1) * (1.0F - mc.timer.renderPartialTicks);
      GL11.glTranslated(
         posX - RenderManager.renderPosX,
         posY - RenderManager.renderPosY + this.transformAngle(guiModernHelperEntry4.superheroFXHelper.getAngle()),
         posZ - RenderManager.renderPosZ
      );
      GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      if (mc.gameSettings.thirdPersonView == 2) {
         GL11.glRotatef(-RenderManager.playerViewY, 0.0F, 1.0F, 0.0F);
         GL11.glRotatef(-RenderManager.playerViewX, 1.0F, 0.0F, 0.0F);
      } else if (!this.alwaysFaceSetting.isActive()) {
         GlStateManager.rotate(-guiModernHelperEntry4.renderPos3, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(guiModernHelperEntry4.renderPos, 1.0F, 0.0F, 0.0F);
      } else {
         GlStateManager.rotate(-mc.thePlayer.rotationYaw, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(mc.thePlayer.rotationPitch, 1.0F, 0.0F, 0.0F);
      }

      GL11.glScalef(-amountF / 4.0F, -amountF / 4.0F, amountF / 4.0F);
      GL11.glTranslatef(0.0F, FontManager.customFontRenderer11.getHeight() / 2.0F, 0.0F);
      GL11.glScalef(guiModernHelperEntry4.guiModernHelper.getAngle(), guiModernHelperEntry4.guiModernHelper.getAngle(), 1.0F);
      GL11.glTranslatef(0.0F, -FontManager.customFontRenderer11.getHeight() / 2.0F, 0.0F);
      GL11.glRotatef(guiModernHelperEntry4.renderPos4 * this.transformAngle(guiModernHelperEntry4.superheroFXHelper.getAngle()), 0.0F, 0.0F, 1.0F);
      GlStateManager.disableLighting();
      GlStateManager.depthMask(false);
      GlStateManager.disableAlpha();
      GL11.glDisable(2929);
      int minVal = (int)Math.min(255.0F, Math.max(0.0F, this.transformAngle(guiModernHelperEntry4.superheroFXHelper.getAngle()) * 255.0F));
      Color color = new Color(255, 0, 0, 255 - minVal);
      Color color2 = new Color(0, 255, 255, 255 - minVal);
      Color color3 = new Color(255, 90, 0, 255 - minVal);
      Color color4 = new Color(255, 255, 0, 255 - minVal);
      Color color5 = new Color(255, 0, 255, 255 - minVal);
      Color color6 = new Color(0, 255, 0, 255 - minVal);
      Color color7 = new Color(0, 90, 255, 255 - minVal);
      float amountF3 = FontManager.customFontRenderer11.resolveIndex4(this.fatalityList.get(posX2)) / 2.0F;
      FontManager.customFontRenderer11
         .resolveIndex6(
            this.fatalityList.get(posX2),
            -amountF3 - 1.0F,
            1.0F,
            posZ2 == 0
               ? color2.getRGB()
               : (
                  posZ2 == 1
                     ? color3.getRGB()
                     : (
                        posZ2 == 2
                           ? color4.getRGB()
                           : (posZ2 == 3 ? color5.getRGB() : (posZ2 == 4 ? color.getRGB() : (posZ2 == 5 ? color7.getRGB() : color6.getRGB())))
                     )
               )
         );
      GL11.glEnable(2929);
      GlStateManager.depthMask(true);
      GlStateManager.enableLighting();
      GlStateManager.enableAlpha();
      Render2DUtil.renderOverlay2();
      GL11.glEnable(2884);
      GL11.glPopMatrix();
   }
}
