package intent.zeroday.module.impl.render;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.function.Supplier;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.entity.RenderManager;

import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ColorSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.util.ESPEnumFacingUtil;
import intent.zeroday.util.module.KillAuraChestESP;
import intent.zeroday.util.module.KillAuraMapEntry;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;
import org.lwjgl.util.vector.Vector3f;

public final class ESP extends Module {
   transient FloatBuffer floatBuffer;
   public transient BooleanSetting sleepersSetting;
   public transient ModeSetting customSetting;
   public transient BooleanSetting deathCheckSetting;
   transient FloatBuffer floatBuffer2;
   transient FloatBuffer floatBuffer3;
   public static boolean activeState = false;
   public transient BooleanSetting invisiblesSetting;
   public transient ColorSetting customColorSetting;
   transient IntBuffer intBuffer;
   public transient MultiBooleanSetting animalsSetting;
   public transient ModeSetting hollowSetting;

   public static final float transformAngle(float amountF, float amountF2) {
      float amountF3 = Math.abs(amountF2 - amountF) % 360.0F;
      return amountF3 > 180.0F ? 360.0F - amountF3 : amountF3;
   }

   public void renderOverlay2() {
        GlStateManager.pushMatrix();
        List list = ESP.mc.theWorld.loadedEntityList.stream().filter(this::canAcceptEntity3).filter(EntityLivingBase.class::isInstance).map(EntityLivingBase.class::cast).collect(Collectors.toList());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Color color;
            double amountD;
            double amountD2;
            double amountD3;
            double amountD4;
            float amountF;
            double[] dArray;
            EntityLivingBase entityLivingBase = (EntityLivingBase)iterator.next();
            if (entityLivingBase == ESP.mc.thePlayer) continue;
            try {
                if (entityLivingBase.isInvisible() && !this.invisiblesSetting.isEnabled() || !this.canAcceptEntity2((Entity)entityLivingBase)) continue;
                String formattedText = entityLivingBase.getDisplayName().getFormattedText();
                StringBuilder stringBuilder = new StringBuilder().append("\u00a7");
                formattedText.startsWith(stringBuilder.append(ESP.mc.thePlayer.getDisplayName().getFormattedText().charAt(1)).toString());
                float deltaX = (float)(entityLivingBase.lastTickPosX + (entityLivingBase.posX - entityLivingBase.lastTickPosX) * (double)ESP.mc.timer.renderPartialTicks - RenderManager.renderPosX);
                float deltaY = (float)(entityLivingBase.lastTickPosY + (entityLivingBase.posY - entityLivingBase.lastTickPosY) * (double)ESP.mc.timer.renderPartialTicks - RenderManager.renderPosY);
                float deltaZ = (float)(entityLivingBase.lastTickPosZ + (entityLivingBase.posZ - entityLivingBase.lastTickPosZ) * (double)ESP.mc.timer.renderPartialTicks - RenderManager.renderPosZ);
                double amountD5 = 0.4 + (double)entityLivingBase.getEyeHeight();
                double amountD6 = entityLivingBase.isSneaking() ? 0.2 : 0.0;
                int guiScale = ESP.mc.gameSettings.guiScale;
                ESP.mc.gameSettings.guiScale = 2;
                ESP.mc.entityRenderer.setupCameraTransform(ESP.mc.timer.renderPartialTicks, 0);
                ESP.mc.gameSettings.guiScale = guiScale;
                if (this.resolveVector3f(deltaX, deltaY += (float)(amountD5 - amountD6), deltaZ) == null || this.resolveVector3f(deltaX, deltaY - 0.5f - entityLivingBase.getEyeHeight(), deltaZ) == null) continue;
                Vector3f vector3f = this.resolveVector3f(deltaX, deltaY, deltaZ);
                Vector3f vector3f2 = this.resolveVector3f(deltaX, deltaY - 0.6f - entityLivingBase.getEyeHeight() + (entityLivingBase.isSneaking() ? 0.2f : 0.0f), deltaZ);
                if (vector3f.getZ() < 0.0f || vector3f.getZ() > 1.0f || vector3f2.getZ() < 0.0f || vector3f2.getZ() > 1.0f) continue;
                ESP.mc.gameSettings.guiScale = 2;
                ESP.mc.entityRenderer.setupOverlayRendering();
                ESP.mc.gameSettings.guiScale = guiScale;
                vector3f.setY((float)(Display.getHeight() / 2) - vector3f.getY());
                vector3f2.setY((float)(Display.getHeight() / 2) - vector3f2.getY());
                dArray = this.resolveDistanceArray((Entity)entityLivingBase, vector3f, vector3f2);
                amountF = (float)(dArray[2] - dArray[0]);
                amountD4 = dArray[3] - dArray[1];
                amountD3 = amountD4 / 20.0;
                amountD2 = dArray[1] + amountD4;
                amountD = dArray[0] + (double)amountF;
                color = Color.getHSBColor(Math.max(0.0f, Math.min(1.0f, Minecraft.getMinecraft().thePlayer.getDistanceToEntity((Entity)entityLivingBase) / 60.0f)) / 2.8333333f, 1.0f, 1.0f);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                continue;
            }
            Gui.processDouble9((double)(dArray[0] - 0.5), (double)(dArray[1] - 0.5), (double)(dArray[0] + (double)(amountF / 4.0f) + 0.5), (double)(dArray[1] + 1.0), (int)-16777216);
            Gui.processDouble9((double)(dArray[0] - 0.5), (double)(dArray[1] - 0.5), (double)(dArray[0] + 1.0), (double)(dArray[1] + amountD4 / 4.0 + 0.5), (int)-16777216);
            Gui.processDouble9((double)dArray[0], (double)dArray[1], (double)(dArray[0] + (double)(amountF / 4.0f)), (double)(dArray[1] + 0.5), (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)dArray[0], (double)dArray[1], (double)(dArray[0] + 0.5), (double)(dArray[1] + amountD4 / 4.0), (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)(amountD + 0.5), (double)(dArray[1] - 0.5), (double)(amountD - (double)(amountF / 4.0f) - 0.5), (double)(dArray[1] + 1.0), (int)-16777216);
            Gui.processDouble9((double)(amountD - 0.5), (double)(dArray[1] - 0.5), (double)(amountD + 1.0), (double)(dArray[1] + amountD4 / 4.0 + 0.5), (int)-16777216);
            Gui.processDouble9((double)amountD, (double)dArray[1], (double)(amountD - (double)(amountF / 4.0f)), (double)(dArray[1] + 0.5), (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)amountD, (double)dArray[1], (double)(amountD + 0.5), (double)(dArray[1] + amountD4 / 4.0), (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)(dArray[0] - 0.5), (double)(amountD2 - 0.5), (double)(dArray[0] + (double)(amountF / 4.0f) + 0.5), (double)(amountD2 + 1.0), (int)-16777216);
            Gui.processDouble9((double)(dArray[0] - 0.5), (double)(amountD2 - amountD4 / 4.0 - 0.5), (double)(dArray[0] + 1.0), (double)(amountD2 + 0.5), (int)-16777216);
            Gui.processDouble9((double)dArray[0], (double)amountD2, (double)(dArray[0] + (double)(amountF / 4.0f)), (double)(amountD2 + 0.5), (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)dArray[0], (double)(amountD2 - amountD4 / 4.0), (double)(dArray[0] + 0.5), (double)amountD2, (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)(dArray[2] - (double)(amountF / 4.0f)), (double)(dArray[3] - 0.5), (double)(dArray[2] + 1.0), (double)(dArray[3] + 1.0), (int)-16777216);
            Gui.processDouble9((double)(dArray[2] - 0.5), (double)(dArray[3] - amountD4 / 4.0 - 0.5), (double)(dArray[2] + 1.0), (double)(dArray[3] + 1.0), (int)-16777216);
            Gui.processDouble9((double)(dArray[2] - (double)(amountF / 4.0f) + 0.5), (double)dArray[3], (double)(dArray[2] + 0.5), (double)(dArray[3] + 0.5), (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            Gui.processDouble9((double)dArray[2], (double)(dArray[3] - amountD4 / 4.0), (double)(dArray[2] + 0.5), (double)dArray[3], (int)(this.customSetting.getMode().equals("Solid") ? ZeroDayClient.getIndex() : (this.customSetting.getMode().equals("Distance") ? color.getRGB() : GuiModernRainbowUtil.resolveColor5((long)40000000L, (float)1.0f).getRGB())));
            ESP.handleDistance(dArray[0] - 2.5, dArray[1] - 0.5, dArray[0] - 1.0, dArray[3] + 1.0, 1.5, 0, -16777216);
            ESP.handleDistance(dArray[0] - 2.0, dArray[3] - amountD3 * 20.0, dArray[0] - 1.5, dArray[3] + 0.5, 0.5, 0, -13421773);
            ESP.handleDistance(dArray[0] - 2.0, dArray[3] - amountD3 * (double)Math.min(20.0f, (KillAuraCubecraftUtil.isActive2() ? entityLivingBase.getCubeCraftHealth() : entityLivingBase.getHealth()) / entityLivingBase.getMaxHealth() * 20.0f), dArray[0] - 1.5, dArray[3] + 0.5, 0.5, 0, -16733696);
        }
        return;
    }

   public ESP() {
      super("ESP", "Draw an outline around entities.", 0, -597760, Category.RENDER);
      
      
      
      this.animalsSetting = new MultiBooleanSetting(
         "Entities", this, new KillAuraMapEntry<>("Players", true), new KillAuraMapEntry<>("Monsters", false), new KillAuraMapEntry<>("Animals", false)
      );
      this.hollowSetting = new ModeSetting("Mode", this, "Box", "Outline", "2D", "2DChroma", "Hollow");
      this.invisiblesSetting = new BooleanSetting("Invisibles", false, this);
      this.sleepersSetting = new BooleanSetting("Sleepers", false, this);
      this.deathCheckSetting = new BooleanSetting("Death Check", true, this);
      this.customSetting = new ModeSetting("Color", this, (java.util.function.Supplier<java.lang.Boolean>) this::getBoolean, "Rainbow", "Distance", "Client", "Custom");
      this.customColorSetting = new ColorSetting("Custom Color", -1, this, (java.util.function.Supplier<java.lang.Boolean>) this::getBoolean2);
      this.floatBuffer = GLAllocation.createDirectFloatBuffer(3);
      this.intBuffer = GLAllocation.createDirectIntBuffer(16);
      this.floatBuffer2 = GLAllocation.createDirectFloatBuffer(16);
      this.floatBuffer3 = GLAllocation.createDirectFloatBuffer(16);
      this.updateState13();
   }

   private Vector3f resolveVector3f(float amountF, float amountF2, float amountF3) {
      ((Buffer)this.floatBuffer).clear();
      ((Buffer)this.floatBuffer2).clear();
      ((Buffer)this.floatBuffer3).clear();
      ((Buffer)this.intBuffer).clear();
      GL11.glGetFloat(2982, this.floatBuffer2);
      GL11.glGetFloat(2983, this.floatBuffer3);
      GL11.glGetInteger(2978, this.intBuffer);
      return GLU.gluProject(amountF, amountF2, amountF3, this.floatBuffer2, this.floatBuffer3, this.intBuffer, this.floatBuffer)
         ? new Vector3f(this.floatBuffer.get(0) / 2.0F, this.floatBuffer.get(1) / 2.0F, this.floatBuffer.get(2))
         : null;
   }

   public void renderOverlay3() {
        
        
        
        
        
        
        
        
        
        
        
        GlStateManager.pushMatrix();
        for (EntityLivingBase entityLivingBase : (java.lang.Iterable<net.minecraft.entity.EntityLivingBase>) (java.lang.Iterable<?>) ((List)ESP.mc.theWorld.loadedEntityList.stream().filter((java.util.function.Predicate<net.minecraft.entity.Entity>) this::canAcceptEntity3).filter((java.util.function.Predicate<net.minecraft.entity.Entity>) EntityLivingBase.class::isInstance).map((java.util.function.Function<net.minecraft.entity.Entity, net.minecraft.entity.EntityLivingBase>) EntityLivingBase.class::cast).collect(Collectors.toList()))) {
            if (entityLivingBase != ESP.mc.thePlayer) {
                try {
                    if (entityLivingBase.isInvisible() && !this.invisiblesSetting.isEnabled()) {
                        continue;
                    }
                    if (!this.canAcceptEntity2((Entity)entityLivingBase)) {
                        continue;
                    }
                    final float deltaX = (float)(entityLivingBase.lastTickPosX + (entityLivingBase.posX - entityLivingBase.lastTickPosX) * ESP.mc.timer.renderPartialTicks - RenderManager.renderPosX);
                    final float deltaY = (float)(entityLivingBase.lastTickPosY + (entityLivingBase.posY - entityLivingBase.lastTickPosY) * ESP.mc.timer.renderPartialTicks - RenderManager.renderPosY);
                    final float deltaZ = (float)(entityLivingBase.lastTickPosZ + (entityLivingBase.posZ - entityLivingBase.lastTickPosZ) * ESP.mc.timer.renderPartialTicks - RenderManager.renderPosZ);
                    float amountF = 0.0f;
                    double amountD = 0.0;
                    double amountD2 = 0.0;
                    Label_0366: {
                        try {
                            amountF = deltaY;
                            amountD = 0.4 + entityLivingBase.getEyeHeight();
                            if (entityLivingBase.isSneaking()) {
                                amountD2 = 0.2;
                                break Label_0366;
                            }
                        }
                        catch (final Exception ex3) {
                            throw ex3;
                        }
                        amountD2 = 0.0;
                    }
                    final float amountF2 = amountF + (float)(amountD - amountD2);
                    final int particleSetting = ESP.mc.gameSettings.guiScale;
                    ESP.mc.gameSettings.guiScale = 2;
                    ESP.mc.entityRenderer.setupCameraTransform(ESP.mc.timer.renderPartialTicks, 0);
                    ESP.mc.gameSettings.guiScale = particleSetting;
                    if (this.resolveVector3f(deltaX, amountF2, deltaZ) == null || this.resolveVector3f(deltaX, amountF2 - 0.5f - entityLivingBase.getEyeHeight(), deltaZ) == null) {
                        continue;
                    }
                    final Vector3f vector3f3 = this.resolveVector3f(deltaX, amountF2, deltaZ);
                    float amountF3 = 0.0f;
                    float amountF4 = 0.0f;
                    float amountF5 = 0.0f;
                    Label_0510: {
                        try {
                            amountF3 = deltaX;
                            amountF4 = amountF2 - 0.6f - entityLivingBase.getEyeHeight();
                            if (entityLivingBase.isSneaking()) {
                                amountF5 = 0.2f;
                                break Label_0510;
                            }
                        }
                        catch (final Exception ex5) {
                            throw ex5;
                        }
                        amountF5 = 0.0f;
                    }
                    final Vector3f vector3f4 = this.resolveVector3f(amountF3, amountF4 + amountF5, deltaZ);
                    if (vector3f3.getZ() < 0.0f || vector3f3.getZ() > 1.0f || vector3f4.getZ() < 0.0f) {
                        continue;
                    }
                    if (vector3f4.getZ() > 1.0f) {
                        continue;
                    }
                    ESP.mc.gameSettings.guiScale = 2;
                    ESP.mc.entityRenderer.setupOverlayRendering();
                    ESP.mc.gameSettings.guiScale = particleSetting;
                    vector3f3.setY(Display.getHeight() / 2 - vector3f3.getY());
                    vector3f4.setY(Display.getHeight() / 2 - vector3f4.getY());
                    final double[] doubleValArr = this.resolveDistanceArray((Entity)entityLivingBase, vector3f3, vector3f4);
                    final float max = Math.max(0.5f, Math.min(1.5f, Math.round((10.0f - ESP.mc.thePlayer.getDistanceToEntity((Entity)entityLivingBase)) / 2.0f * 2.0f) / 2.0f));
                    final float amountF6 = (float)doubleValArr[2] - (float)doubleValArr[0];
                    final double amountD3 = doubleValArr[3] - doubleValArr[1];
                    final double amountD4 = amountD3 / (20.0);
                    final double amountD5 = doubleValArr[1] + amountD3;
                    final double amountD6 = doubleValArr[0] + amountF6;
                    final Color hsbColor = Color.getHSBColor(Math.max(0.0f, Math.min(1.0f, Minecraft.getMinecraft().thePlayer.getDistanceToEntity((Entity)entityLivingBase) / 60.0f)) / 2.8333333f, 1.0f, 1.0f);
                    double amountD7 = 0.0;
                    double amountD8 = 0.0;
                    double amountD9 = 0.0;
                    double amountD10 = 0.0;
                    int value = 0;
                    Label_1000: {
                        try {
                            Gui.processDouble9(doubleValArr[0] - (0.5), doubleValArr[1] - (0.5), doubleValArr[0] + amountF6 / 4.0f + max, doubleValArr[1] + (1.0), -16777216);
                            Gui.processDouble9(doubleValArr[0] - (0.5), doubleValArr[1] - (0.5), doubleValArr[0] + (0.5) + max, amountD5 + (1.0), -16777216);
                            amountD7 = doubleValArr[0];
                            amountD8 = doubleValArr[1];
                            amountD9 = doubleValArr[0] + amountF6 / 4.0f - (0.5) + max;
                            amountD10 = doubleValArr[1] + (0.5);
                            if (this.customSetting.getMode().equals("Solid")) {
                                value = ZeroDayClient.getIndex();
                                break Label_1000;
                            }
                        }
                        catch (final Exception ex8) {
                            throw ex8;
                        }
                        try {
                            if (this.customSetting.getMode().equals("Distance")) {
                                value = hsbColor.getRGB();
                                break Label_1000;
                            }
                        }
                        catch (final Exception ex9) {
                            throw ex9;
                        }
                        value = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0f).getRGB();
                    }
                    Gui.processDouble9(amountD7, amountD8, amountD9, amountD10, value);
                    Gui.processDouble9(amountD6 + (1.0), doubleValArr[1] - (0.5), doubleValArr[0] + (1.0), doubleValArr[1] + (0.5) + max, -16777216);
                    Gui.processDouble9(amountD6 - max, doubleValArr[1] + (0.5), amountD6 + (1.0), doubleValArr[3] + (1.0), -16777216);
                    Gui.processDouble9(doubleValArr[0] + (0.5), doubleValArr[3] - max, doubleValArr[2], doubleValArr[3] + (1.0), -16777216);
                    final float amountF7 = (ESP.mc.thePlayer.ticksExisted * ESP.mc.timer.renderPartialTicks + (ESP.mc.thePlayer.ticksExisted - 1) * (1.0f - ESP.mc.timer.renderPartialTicks)) / 30.0f;
                    final Color hsbColor2 = Color.getHSBColor(0.6666f + amountF7, 1.0f, 1.0f);
                    final Color hsbColor3 = Color.getHSBColor(0.8333f + amountF7, 1.0f, 1.0f);
                    final Color hsbColor4 = Color.getHSBColor(0.0f + amountF7, 1.0f, 1.0f);
                    Gui.gui.processDouble8(doubleValArr[0], doubleValArr[1], doubleValArr[0] + max, doubleValArr[1] + amountD3 / (2.0), hsbColor2.getRGB(), hsbColor2.getRGB(), hsbColor3.getRGB(), hsbColor3.getRGB());
                    Gui.gui.processDouble8(doubleValArr[0], doubleValArr[1] + amountD3 / (2.0), doubleValArr[0] + max, doubleValArr[1] + amountD3, hsbColor3.getRGB(), hsbColor3.getRGB(), hsbColor4.getRGB(), hsbColor4.getRGB());
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    final Color hsbColor5 = Color.getHSBColor(0.5f + amountF7, 1.0f, 1.0f);
                    Gui.gui.processDouble8(doubleValArr[0], doubleValArr[1], amountD6, doubleValArr[1] + max, hsbColor2.getRGB(), hsbColor5.getRGB(), hsbColor2.getRGB(), hsbColor5.getRGB());
                    final Color hsbColor6 = Color.getHSBColor(0.3333f + amountF7, 1.0f, 1.0f);
                    final Color hsbColor7 = Color.getHSBColor(0.163f + amountF7, 1.0f, 1.0f);
                    double amountD11 = 0.0;
                    double amountD12 = 0.0;
                    double amountD13 = 0.0;
                    float a = 0.0f;
                    float amountF8 = 0.0f;
                    Label_1870: {
                        try {
                            Gui.gui.processDouble8(amountD6 + (0.5) - max, doubleValArr[1], amountD6 + (0.5), doubleValArr[1] + amountD3 / (2.0), hsbColor5.getRGB(), hsbColor5.getRGB(), hsbColor6.getRGB(), hsbColor6.getRGB());
                            Gui.gui.processDouble8(amountD6 + (0.5) - max, doubleValArr[1] + amountD3 / (2.0), amountD6 + (0.5), doubleValArr[3] + (0.5), hsbColor6.getRGB(), hsbColor6.getRGB(), hsbColor7.getRGB(), hsbColor7.getRGB());
                            Gui.gui.processDouble8(doubleValArr[0], doubleValArr[3] + (0.5) - max, doubleValArr[2] + (0.5), doubleValArr[3] + (0.5), hsbColor4.getRGB(), hsbColor7.getRGB(), hsbColor4.getRGB(), hsbColor7.getRGB());
                            handleDistance(doubleValArr[0] - (2.0) - max, doubleValArr[1] - (0.5), doubleValArr[0] - (1.0), doubleValArr[3] + (1.0), 1.5, 0, -16777216);
                            handleDistance(doubleValArr[0] - (1.5) - max, doubleValArr[3] - amountD4 * (20.0), doubleValArr[0] - (1.5), doubleValArr[3] + (0.5), 0.5, 0, -13421773);
                            amountD11 = doubleValArr[0] - (1.5) - max;
                            amountD12 = doubleValArr[3];
                            amountD13 = amountD4;
                            a = 20.0f;
                            if (KillAuraCubecraftUtil.isActive2()) {
                                amountF8 = entityLivingBase.getCubeCraftHealth();
                                break Label_1870;
                            }
                        }
                        catch (final Exception ex10) {
                            throw ex10;
                        }
                        amountF8 = entityLivingBase.getHealth();
                    }
                    handleDistance(amountD11, amountD12 - amountD13 * Math.min(a, amountF8 / entityLivingBase.getMaxHealth() * 20.0f), doubleValArr[0] - (1.5), doubleValArr[3] + (0.5), 0.5, -16733696, -16733696);
                }
                catch (final Exception ex11) {
                    ex11.printStackTrace();
                }
            }
        }
    }

   public void onRender2D(EventRender2D eventRender2D) {
      
      
      if (!eventRender2D.isPost()) {
         if (this.hollowSetting.getMode().equals("2D")) {
            this.renderOverlay2();
            GlStateManager.popMatrix();
            GlStateManager.enableBlend();
            mc.entityRenderer.setupOverlayRendering();
         }

         if (this.hollowSetting.getMode().equals("2DChroma")) {
            this.renderOverlay3();
            GlStateManager.popMatrix();
            GlStateManager.enableBlend();
            mc.entityRenderer.setupOverlayRendering();
         }
      }
   }

   public int resolveIndex(Entity entity, int value) {
        
        switch (this.customSetting.getMode()) {
            case "Rainbow": {
                return GuiModernRainbowUtil.resolveColor5(40000000L + (long)(KillAura.transformAngle(ESP.mc.thePlayer.rotationYaw, ESPEnumFacingUtil.resolveAngleArray4(entity)[0]) * 5.0E7f), 1.0f).getRGB();
            }
            case "Distance": {
                return Color.getHSBColor(Math.max(0.0f, Math.min(1.0f, Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity) / 60.0f)) / 2.8333333f, 1.0f, 1.0f).getRGB();
            }
            case "Client": {
                return ZeroDayClient.getIndex();
            }
            case "Custom": {
                return this.customColorSetting.getColor();
            }
        }
        return -1;
    }

   public boolean canAcceptEntity(Entity entity2, double amountD) {
      double amountD2 = KillAura.transformAngle(mc.thePlayer.rotationYaw, ESPEnumFacingUtil.resolveAngleArray4(entity2)[0]);
      double amountD3;
      return amountD2 > 0.0 && amountD2 < amountD || -(amountD3 = amountD * (0.5)) < amountD2 && amountD2 < 0.0;
   }

   private Boolean getBoolean() {
      return this.hollowSetting.is("Box") || this.hollowSetting.is("Outline") || this.hollowSetting.is("Hollow");
   }

   public boolean canAcceptEntity2(Entity entity3) {
      return mc.gameSettings.thirdPersonView != 0 || this.canAcceptEntity(entity3, mc.gameSettings.fovSetting);
   }

   public boolean canAcceptEntity3(Entity entity4) {
      
      
      return entity4 instanceof EntityLivingBase
         && (
            this.animalsSetting.canAcceptString3("Players") && entity4 instanceof EntityPlayer
               || this.animalsSetting.canAcceptString3("Monsters") && entity4 instanceof EntityMob
               || this.animalsSetting.canAcceptString3("Animals") && entity4 instanceof EntityAnimal
         )
         && (this.sleepersSetting.isActive() || !(entity4 instanceof EntityPlayer) || !((EntityPlayer)entity4).isPlayerSleeping())
         && (this.invisiblesSetting.isActive() || !entity4.isInvisible())
         && this.canAcceptEntity2(entity4)
         && entity4 != mc.thePlayer
         && (!this.deathCheckSetting.isActive() || !entity4.isDead && ((EntityLivingBase)entity4).getHealth() > 0.0F);
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   private double[] resolveDistanceArray(Entity entity5, Vector3f vector3f5, Vector3f vector3f6) {
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(mc);
      double amountD = 0.0;
      double amountD2 = 0.0;
      double amountD3 = 0.0;
      double amountD4 = 0.0;
      if (entity5 instanceof EntityLivingBase) {
         double absDeltaX = Math.abs(scaledRes.getScaledWidth() / 2 - vector3f5.getX());
         double amountD5 = mc.entityRenderer.getFOVModifier(mc.timer.renderPartialTicks, mc.thePlayer.isInWater()) / 70.0F;
         double amountD6 = Display.getWidth() / (856.0);
         double amountD7 = mc.thePlayer.computeFloatFromEntity(entity5) / 10.0F;
         double amountD8 = absDeltaX / mc.thePlayer.computeFloatFromEntity(entity5);
         double amountD9 = (15.0)
               / amountD7
               / (this.hollowSetting.getMode().equals("2DChroma") ? amountD5 : amountD5)
               * (this.hollowSetting.getMode().equals("2DChroma") ? 1.0 : amountD6)
            + amountD8;
         vector3f6.getY();
         vector3f5.getY();
         amountD3 = vector3f5.getY();
         amountD4 = vector3f6.getY();
         if (vector3f6.getX() - amountD9 / (2.0) < vector3f5.getX() - amountD9 / (2.0)) {
            amountD = vector3f6.getX() - amountD9 / (2.0);
            amountD2 = vector3f5.getX() + amountD9 / (2.0);
         }

         if (vector3f5.getX() - amountD9 / (2.0) < vector3f6.getX() - amountD9 / (2.0)) {
            amountD = vector3f5.getX() - amountD9 / (2.0);
            amountD2 = vector3f6.getX() + amountD9 / (2.0);
         }
      }

      return new double[]{amountD, amountD3, amountD2, amountD4};
   }

   public static final void handleDistance(double amountD, double amountD2, double amountD3, double amountD4, double amountD5, int value, int value2) {
      
      
      double amountD6 = 0.0;
      if (amountD5 < 1.0) {
         amountD6 = 1.0;
      }

      net.minecraft.client.gui.Gui.processDouble9(amountD + amountD5, amountD2 + amountD5, amountD3 - amountD5, amountD4 - amountD5, value);
      net.minecraft.client.gui.Gui.processDouble9(amountD, amountD2 + (1.0) - amountD6, amountD + amountD5, amountD4, value2);
      net.minecraft.client.gui.Gui.processDouble9(amountD, amountD2, amountD3 - (1.0) + amountD6, amountD2 + amountD5, value2);
      net.minecraft.client.gui.Gui.processDouble9(amountD3 - amountD5, amountD2, amountD3, amountD4 - (1.0) + amountD6, value2);
      net.minecraft.client.gui.Gui.processDouble9(amountD + (1.0) - amountD6, amountD4 - amountD5, amountD3, amountD4, value2);
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   private Boolean getBoolean2() {
      return this.customSetting.isHasSupplier() && this.customSetting.is("Custom");
   }

   @Override
   public void renderOverlay() {
      
      
      
      if (this.isEnabled()) {
         if (this.hollowSetting.getMode().equals("Box") || this.hollowSetting.getMode().equals("Hollow")) {
            List list2 = mc.theWorld.loadedEntityList.stream().filter((java.util.function.Predicate<net.minecraft.entity.Entity>) this::canAcceptEntity3).collect(Collectors.toList());
            int value = 0;

            for (Entity entity6 : (java.lang.Iterable<net.minecraft.entity.Entity>) (java.lang.Iterable<?>) (list2)) {
               if (this.hollowSetting.is("Box")) {
                  KillAuraChestESP.renderEntity2(entity6, this.resolveIndex(entity6, value));
               } else {
                  KillAuraChestESP.renderEntity4(entity6, this.resolveIndex(entity6, value));
               }

               value++;
            }
         }
      }
   }
}
