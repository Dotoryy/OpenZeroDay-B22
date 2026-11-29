package intent.zeroday.ui.hud;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventClientTick;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.module.impl.player.MurdererFinder;
import intent.zeroday.module.impl.player.Scaffold;
import intent.zeroday.module.impl.render.Compass;
import intent.zeroday.module.impl.render.Draw3DPlayer;
import intent.zeroday.module.impl.render.Effects;
import intent.zeroday.module.impl.render.Hotbar;
import intent.zeroday.module.impl.render.Keystrokes;
import intent.zeroday.module.impl.render.Radar;
import intent.zeroday.module.impl.render.XTurtle;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.screen.GuiCustomWidget;
import intent.zeroday.ui.screen.GuiDiscordIntegrated;
import intent.zeroday.ui.screen.GuiZeroDevelopManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.HudRendererGuiWidget;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.ui.component.HudRendererClientHelper5Helper;
import intent.zeroday.ui.component.HudRendererHelper;
import intent.zeroday.util.module.KillAuraChestESP;
import intent.zeroday.ui.component.HudRendererHelperUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.irc.protocol.IRCChatHelper;
import intent.zeroday.ui.component.HudRendererHelperEntry;
import intent.zeroday.ui.component.HudRendererThemeHelper;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;
import intent.zeroday.ui.component.GuiTabCategoryHelper;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.util.Timer;
import org.lwjgl.opengl.GL11;

public final class HudRenderer extends GuiScreen {
   private static ArrayList<Long> entries = new ArrayList<>();
   transient TimerUtil timerUtil;
   transient boolean expanded;
   public static int offsetPx;
   public transient int offsetPx2;
   public static double coordVal;
   public transient int offsetPx3;
   transient HudRendererHelperEntry hudRendererHelperEntry;
   transient int offsetPx4;
   private static HudRendererHelperUtil hudRendererHelperUtil = new HudRendererHelperUtil();
   public static double coordVal2;
   public static List<AnimationTimer> entries2 = Arrays.asList(
      new AnimationTimer(), new AnimationTimer(), new AnimationTimer(), new AnimationTimer(), new AnimationTimer(), new AnimationTimer(), new AnimationTimer()
   );
   public static double coordVal3;
   public static boolean activeState;
   transient boolean expanded2;
   public transient AnimationTimer animationTimer;
   public static boolean activeState2;
   public static int offsetPx5;
   public static double coordVal4;
   public transient AnimationTimer animationTimer2;
   public static HudRendererClientHelper5Helper hudRendererClientHelper5Helper = new HudRendererClientHelper5Helper();
   public static int offsetPx6;
   public static double coordVal5;
   public static int offsetPx7;
   public static long lastTimeMs;
   public static int offsetPx8;
   public static int offsetPx9;
   public transient AnimationTimer animationTimer4;
   public transient AnimationTimer animationTimer3;
   transient int offsetPx10;
   public static int offsetPx11;
   public static int offsetPx12;
   public static HudRendererClientHelper5Helper hudRendererClientHelper5Helper2 = new HudRendererClientHelper5Helper();
   public static HudRendererClientHelper5Helper hudRendererClientHelper5Helper3 = new HudRendererClientHelper5Helper();
   transient int offsetPx13;
   public static long lastTimeMs2;
   public static boolean activeState3;
   public transient TimerUtil timerUtil2;
   public static String label;
   public static boolean activeState4;
   public static int offsetPx14;
   public static double coordVal6;
   transient int offsetPx15;
   public static double coordVal7;
   public static int offsetPx16;
   public static double packet = 20.0;
   public static double coordVal8;
   public static double coordVal9;
   public static int offsetPx17;
   transient int offsetPx18;
   public static double coordVal10;
   public static boolean activeState5;
   public static double coordVal11;
   public transient double coordVal12;
   public static HudRendererClientHelper5Helper hudRendererClientHelper5Helper4 = new HudRendererClientHelper5Helper();
   public transient int offsetPx19;
   public transient AnimationTimer animationTimer5;
   public static double coordVal13;
   public transient HudRendererHelper hudRendererHelper;
   public static int offsetPx20;
   public static boolean activeState6;
   public static int offsetPx21;
   public transient AnimationTimer animationTimer6;
   public static AnimationTimer animationTimer7 = new AnimationTimer();
   public static TimerUtil timerUtil3 = new TimerUtil();
   public transient AnimationTimer animationTimer8;
   public transient int offsetPx22;
   public static HudRendererClientHelper5Helper hudRendererClientHelper5Helper5 = new HudRendererClientHelper5Helper();
   transient ItemStack itemStack;
   public static double coordVal14;
   public transient HudRendererHelper hudRendererHelper2;
   public static int offsetPx23;
   public static double astolfodaySetting;
   transient boolean expanded3;
   public static HudRendererGuiWidget hudRendererGuiWidget = new HudRendererGuiWidget();
   public static String label2;
   public static double coordVal15;
   public static double coordVal16;

   public void renderItemStack(ItemStack stack, int value, int value2, boolean enabled) {
      
      
      if (enabled) {
         FontManager.customFontRenderer15.resolveIndex9(String.valueOf(stack.getMaxDamage() - stack.getItemDamage()), value, value2, -1);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void renderOverlay() {
      Object target = null;
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes;
      EventRender2D eventRender2D;
      boolean enabled;
      label476: {
         label475: {
            
            label479: {
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               
               scaledRes = new ScaledResolution(this.mc);
               
               eventRender2D = new EventRender2D(scaledRes).setPre().fire();
               GuiScreen guiScreen = this.mc.currentScreen;
               GuiScreen guiScreen2;
               if (guiScreen == null) {
                     break label479;
                  }

                  guiScreen2 = this.mc.currentScreen;

               boolean matchesType = guiScreen2 instanceof GuiZeroDevelopManager;
               

               if (matchesType) {
                  break label475;
               }
            }

            GuiZeroCustomUtil.renderGuiScreen(null, 1.0F);
         }

         enabled = ZeroDayClient.hotbar.armorSetting.isEnabled();
      }

      label463: {
         if (enabled) {
            PlayerCapabilities playerCapabilities = this.mc.thePlayer.capabilities;
            

            if (!playerCapabilities.isCreativeMode) {
               if (this.mc.currentScreen instanceof GuiChat) {
                  float value = (float)ZeroDayClient.hotbar.armorXSetting.getValue();
                  float value2 = (float)ZeroDayClient.hotbar.armorYSetting.getValue();
                  HudRendererMinecraftUtil.renderFlag2(false);
                  Gui.processDouble9(
                     value + (hudRendererGuiWidget.getIndex() / 2 + 9),
                     value2 + (hudRendererGuiWidget.getIndex2() - 56),
                     value + 80.0F + (hudRendererGuiWidget.getIndex() / 2 + 9),
                     value2 + 18.0F + (hudRendererGuiWidget.getIndex2() - 56),
                     -1
                  );
                  HudRendererMinecraftUtil.renderFlag4(false);
                  Gui.processDouble9(
                     value + (hudRendererGuiWidget.getIndex() / 2 + 9) - 2.0F,
                     value2 + (hudRendererGuiWidget.getIndex2() - 56) - 2.0F,
                     value + 80.0F + (hudRendererGuiWidget.getIndex() / 2 + 9) + 2.0F,
                     value2 + 18.0F + (hudRendererGuiWidget.getIndex2() - 56) + 2.0F,
                     -1174405120
                  );
                  HudRendererMinecraftUtil.renderOverlay2();
                  Gui.processDouble9(
                     value + (hudRendererGuiWidget.getIndex() / 2 + 9),
                     value2 + (hudRendererGuiWidget.getIndex2() - 56),
                     value + 80.0F + (hudRendererGuiWidget.getIndex() / 2 + 9),
                     value2 + 18.0F + (hudRendererGuiWidget.getIndex2() - 56),
                     1879048192
                  );
               }

               this.renderOverlay4();
            }
         }

         GlStateManager.disableAlpha();
         target = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      }

      intent.zeroday.module.impl.render.Gui gui3 = (intent.zeroday.module.impl.render.Gui)target;
      Hotbar hotbar2 = ZeroDayClient.hotbar;
      intent.zeroday.module.impl.render.ArrayList list2 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.ArrayList.class);
      boolean enabled2 = gui3.showGUISetting.isEnabled();
      if (enabled2) {
            if (!this.mc.gameSettings.showDebugInfo) {
               this.renderOverlay2();
            }

            String value3 = ZeroDayClient.gui2.zeroDaySetting.getValue();
            String str = "b" + ZeroDayClient.clientBuildVersion;
            Calendar calendar = Calendar.getInstance();
            int value4 = calendar.get(11);
            int value5 = calendar.get(12);
            boolean condition = list2.arrayWaveSetting.isEnabled() && (gui3.chillSetting.is("Chill") || gui3.chillSetting.is("Rainbow"));
            int value6 = calendar.get(9);
            String str2 = value5 < 10 ? "0" + value5 : "" + value5;
            String str3 = value4 > 12 ? "" + (value4 - 12) : (value4 == 0 ? "12" : "" + value4);
            String str4 = value6 < 1 ? "AM" : "PM";
            String str5 = str3 + ":" + str2 + " " + str4;
            if (gui3.defaultSetting.is(label2)) {
               GL11.glPushMatrix();
               GlStateManager.enableBlend();
               if (!this.mc.gameSettings.showDebugInfo) {
                  if (XTurtle.activeState2) {
                     GlStateManager.color(1.0F, 1.0F, 1.0F);
                     this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/minixturtle.png"));
                     Gui.processDouble10(17.0, 8.5, 0.0, 0.0, 50.0, 22.5, 50.0, 22.5);
                     Color color2 = new Color(ZeroDayClient.getIndex());
                     if (!gui3.chillSetting.is("Green")) {
                        GlStateManager.enableBlend();
                        GlStateManager.color(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F);
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/minixturtlecolor.png"));
                        Gui.processDouble10(17.0, 8.5, 0.0, 0.0, 50.0, 22.5, 50.0, 22.5);
                        GlStateManager.color(1.0F, 1.0F, 1.0F);
                     }
                  } else if (gui3.oldImageSetting.is("Old Image")) {
                     GlStateManager.color(1.0F, 1.0F, 1.0F, (float)(gui3.logoOpacitySetting.getValue() / (100.0)));
                     this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/logo-small.png"));
                     Gui.processDouble10(7.0, 7.0, 0.0, 0.0, 70.0, 51.5, 70.0, 51.5);
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  } else if (gui3.oldImageSetting.is("Image")) {
                     GlStateManager.color(1.0F, 1.0F, 1.0F, (float)(gui3.logoOpacitySetting.getValue() / (100.0)));
                     this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/ui/hud_logo_small.png"));
                     Gui.processDouble10((-10.0), 7.0, 0.0, 0.0, 175.0, 69.0, 175.0, 69.0);
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  } else if (gui3.astolfodaySetting.is("Jello")) {
                     this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/theme-assets/Jello/Logo.png"));
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 0.5F);
                     Gui.processDouble10(9.0, 11.5, 0.0, 0.0, 94.5, 25.5, 94.5, 25.5);
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                     FontManager.customFontRenderer16.resolveIndex10(str, 9.0F, 36.5F, -1862270977);
                  } else if (condition) {
                     FontManager.customFontRenderer28.resolveAngle2(value3, 4.0F, 16.0F, 0);
                  } else {
                     FontManager.customFontRenderer28.resolveIndex9(value3, 4.0F, 16.0F, ZeroDayClient.getIndex());
                  }
               }

               GuiCustomWidget.renderOverlay();
               GL11.glPopMatrix();
               if (!this.mc.gameSettings.showDebugInfo
                  && (!gui3.astolfodaySetting.is("Jello") || !gui3.oldImageSetting.is("Text"))
                  && !gui3.oldImageSetting.is("Image")) {
                  FontManager.customFontRenderer15
                     .resolveIndex9(
                        str,
                        FontManager.customFontRenderer28.resolveIndex4(gui3.oldImageSetting.is("Old Image") ? "ZeroDay" : value3) + 5,
                        12.0F,
                        -1
                     );
               }
            } else if (XTurtle.activeState2) {
               GlStateManager.enableBlend();
               GlStateManager.color(1.0F, 1.0F, 1.0F);
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/minixturtle.png"));
               Gui.processDouble10(17.0, 8.5, 0.0, 0.0, 50.0, 22.5, 50.0, 22.5);
               Color color3 = new Color(ZeroDayClient.getIndex());
               if (!gui3.chillSetting.is("Green")) {
                  GlStateManager.enableBlend();
                  GlStateManager.color(color3.getRed() / 255.0F, color3.getGreen() / 255.0F, color3.getBlue() / 255.0F);
                  this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/minixturtlecolor.png"));
                  Gui.processDouble10(17.0, 8.5, 0.0, 0.0, 50.0, 22.5, 50.0, 22.5);
                  GlStateManager.color(1.0F, 1.0F, 1.0F);
               }
            } else if (gui3.oldImageSetting.is("Old Image")) {
               GlStateManager.disableAlpha();
               GlStateManager.color(1.0F, 1.0F, 1.0F, (float)(gui3.logoOpacitySetting.getValue() / (100.0)));
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/logo-small.png"));
               Gui.processDouble10(7.0, 7.0, 0.0, 0.0, 70.0, 51.5, 70.0, 51.5);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.fontRenderer.drawStringWithShadow(str, 77.0F, 12.0F, -1);
            } else if (gui3.oldImageSetting.is("Image")) {
               GlStateManager.disableAlpha();
               GlStateManager.color(1.0F, 1.0F, 1.0F, (float)(gui3.logoOpacitySetting.getValue() / (100.0)));
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/ui/hud_logo_small.png"));
               Gui.processDouble10((-10.0), 7.0, 0.0, 0.0, 175.0, 69.0, 175.0, 69.0);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               GL11.glPushMatrix();
               GL11.glScalef(1.7F, 1.7F, 1.0F);
               FontManager.fontRenderer.drawStringWithShadow(value3, 4.0F, 10.0F, ZeroDayClient.getIndex());
               GL11.glScalef(1.0F, 1.0F, 1.0F);
               GL11.glPopMatrix();
               FontManager.fontRenderer
                  .drawStringWithShadow(str, (FontManager.fontRenderer.getStringWidth(value3) + 4) * 1.7F - 1.0F, 12.0F, -1);
            }

            if (Scaffold.hasHotbarSlot && Scaffold.hasStackSize) {
               if (gui3.defaultSetting.is(label2)) {
                  FontManager.customFontRenderer15
                     .resolveIndex9(
                        "\u00a7cOUT OF BLOCKS",
                        scaledRes.getScaledWidth() / 2 - FontManager.customFontRenderer15.resolveIndex4("\u00a7cOUT OF BLOCKS") / 2,
                        scaledRes.getScaledHeight() / 2 - FontManager.customFontRenderer15.getHeight() / 2,
                        -1
                     );
               } else {
                  FontManager.fontRenderer
                     .drawStringWithShadow(
                        "\u00a7cOUT OF BLOCKS",
                        scaledRes.getScaledWidth() / 2 - FontManager.fontRenderer.getStringWidth("\u00a7cOUT OF BLOCKS") / 2,
                        scaledRes.getScaledHeight() / 2 - FontManager.fontRenderer.FONT_HEIGHT / 2,
                        -1
                     );
               }
            }

            if (MurdererFinder.activeState2) {
               Gui.processInt14(
                  scaledRes.getScaledWidth() - 112, scaledRes.getScaledHeight() - 105, scaledRes.getScaledWidth() - 42, scaledRes.getScaledHeight() - 25, -1870100344
               );
               if (gui3.defaultSetting.is(label2)) {
                  FontManager.customFontRenderer15.resolveIndex9("Danger:", scaledRes.getScaledWidth() - 104, scaledRes.getScaledHeight() - 100, -1);
                  FontManager.customFontRenderer15
                     .resolveIndex9("Distance: " + MurdererFinder.distanceToEntity, scaledRes.getScaledWidth() - 108, scaledRes.getScaledHeight() - 58, -1);
                  FontManager.customFontRenderer15.resolveIndex9("Speed: " + MurdererFinder.aiMoveSpeed2, scaledRes.getScaledWidth() - 108, scaledRes.getScaledHeight() - 48, -1);
                  FontManager.customFontRenderer15
                     .resolveIndex9("MaxTime: " + MurdererFinder.coordVal + "s", scaledRes.getScaledWidth() - 108, scaledRes.getScaledHeight() - 38, -1);
               } else {
                  FontManager.fontRenderer.drawStringWithShadow("Danger:", scaledRes.getScaledWidth() - 104, scaledRes.getScaledHeight() - 100, -1);
                  FontManager.fontRenderer
                     .drawStringWithShadow("Distance: " + MurdererFinder.distanceToEntity, scaledRes.getScaledWidth() - 108, scaledRes.getScaledHeight() - 58, -1);
                  FontManager.fontRenderer
                     .drawStringWithShadow("Speed: " + MurdererFinder.aiMoveSpeed2, scaledRes.getScaledWidth() - 108, scaledRes.getScaledHeight() - 48, -1);
                  FontManager.fontRenderer
                     .drawStringWithShadow("MaxTime: " + MurdererFinder.coordVal + "s", scaledRes.getScaledWidth() - 108, scaledRes.getScaledHeight() - 38, -1);
               }

               Gui.processInt14(
                  scaledRes.getScaledWidth() - 100, scaledRes.getScaledHeight() - 90, scaledRes.getScaledWidth() - 70, scaledRes.getScaledHeight() - 60, -1442840576
               );
               Gui.processInt14(
                  scaledRes.getScaledWidth() - 97,
                  scaledRes.getScaledHeight() - 87,
                  scaledRes.getScaledWidth() - 73,
                  scaledRes.getScaledHeight() - 63,
                  MurdererFinder.empty == "yes" ? -65536 : (MurdererFinder.empty == "half" ? -256 : -16711936)
               );
            }

            if (!this.mc.gameSettings.showDebugInfo
               && (hotbar2.zeroDaySetting.is("Default") || hotbar2.zeroDaySetting.is("German"))
               && ZeroDayClient.hotbar.timeSetting.isEnabled()) {
               if (gui3.defaultSetting.is(label2)) {
                  GL11.glPushMatrix();
                  FontManager.customFontRenderer28
                     .resolveIndex9(
                        str5,
                        scaledRes.getScaledWidth() - FontManager.customFontRenderer15.resolveIndex4(str5) - 33,
                        scaledRes.getScaledHeight() - FontManager.customFontRenderer15.getHeight() - 12,
                        16777215
                     );
                  GL11.glPopMatrix();
               } else {
                  GL11.glPushMatrix();
                  GL11.glScalef(1.7F, 1.7F, 1.0F);
                  FontManager.fontRenderer
                     .drawStringWithShadow(
                        str5,
                        scaledRes.getScaledWidth() / 1.7F - FontManager.fontRenderer.getStringWidth(str5) - 2.0F,
                        scaledRes.getScaledHeight() / 1.7F - FontManager.fontRenderer.FONT_HEIGHT - 1.0F,
                        16777215
                     );
                  GL11.glScalef(1.0F, 1.0F, 1.0F);
                  GL11.glPopMatrix();
               }
            }

            double posX = this.mc.thePlayer.posX;
            double posY = this.mc.thePlayer.posY;
            double posZ = this.mc.thePlayer.posZ;
            int value7 = (int)posX;
            int value8 = (int)posY;
            int value9 = (int)posZ;
            int value10 = Integer.valueOf(Minecraft.getDebugFPS());

            int responseTime;
            try {
               responseTime = this.mc.getNetHandler().getPlayerInfo(this.mc.thePlayer.getUniqueID()).getResponseTime();
            } catch (Exception ex) {
               responseTime = 0;
            }

            BlockPos pos = new BlockPos(
               this.mc.getRenderViewEntity().posX, this.mc.getRenderViewEntity().getEntityBoundingBox().minY, this.mc.getRenderViewEntity().posZ
            );
            int value11 = Integer.valueOf(pos.getX() & 15);
            int value12 = Integer.valueOf(pos.getY() & 15);
            int value13 = Integer.valueOf(pos.getZ() & 15);
            float amountF = (float)Math.round(
                  Math.hypot(this.mc.thePlayer.posX - this.mc.thePlayer.prevPosX, this.mc.thePlayer.posZ - this.mc.thePlayer.prevPosZ)
                     * (10.0)
                     * (20.0)
                     * Timer.timerSpeed
               )
               / 10.0F;
            if (hotbar2.zeroDaySetting.is("ZeroDay")) {
               float amountF2 = 2.0F;
               float amountF3 = amountF2;
               float elapsedMs = scaledRes.getScaledHeight() - amountF2 - 16.0F - GuiChat.animationTimer.getOutput() * 6.0F - 0.5F;
               Object[][] objArr = new Object[][]{
                  {"X Y Z", value7 + " " + value8 + " " + value9, hotbar2.coordsSetting.isEnabled()},
                  {"CHUNK", value11 + " " + value12 + " " + value13, hotbar2.chunkSetting.isEnabled()},
                  {"PING", responseTime, hotbar2.pingSetting.isEnabled()},
                  {"BPS", amountF, hotbar2.bPSSetting.isEnabled()},
                  {"TPS", packet, hotbar2.tPSSetting.isEnabled()},
                  {"FPS", value10, hotbar2.fPSSetting.isEnabled()},
                  {
                        hotbar2.usernameSetting.isEnabled() && ZeroDayClient.username != null ? ZeroDayClient.username : "UID",
                        ZeroDayClient.clientUid,
                        hotbar2.uIDSetting.isEnabled() || hotbar2.usernameSetting.isEnabled()
                  },
                  {
                        "IRC",
                        IRCChatHelper.connectedPropertiesExt != null
                           ? GuiDiscordIntegrated.transformString("user", IRCChatHelper.connectedPropertiesExt.getAsInt4())
                              + (
                                 IRCChatHelper.connectedPropertiesExt.getAsInt4() == IRCChatHelper.connectedPropertiesExt.getAsInt3()
                                    ? ""
                                    : " | " + IRCChatHelper.connectedPropertiesExt.getAsInt3() + " total"
                              )
                           : "Not connected",
                        hotbar2.iRCSetting.isEnabled()
                  }
               };
               
               int value14 = this.mc.currentScreen instanceof GuiChat ? 1 : 2;
               float[] floatValArr = new float[value14];
               int value15 = 0;
               Object[][] objArr2 = objArr;
               int length = objArr.length;

               for (int idx = 0; idx < length; idx++) {
                  Object[] objArr3 = objArr2[idx];
                  String str6 = (String)objArr3[0];
                  String str7 = String.valueOf(objArr3[1]);
                  boolean enabled3 = (Boolean)objArr3[2];
                  if (enabled3) {
                     int value16 = value15 % value14;
                     float amountF4 = value16 * (FontManager.customFontRenderer29.getHeight() + amountF2 * 1.75F);
                     int value17 = Render2DUtil.transformIndex3(ZeroDayClient.transformIndex((int)(value15 / 2.0F)), 0.65F);
                     float amountF5 = floatValArr[value16] + amountF2;
                     int value18 = HudRendererMinecraftHelper.resolveIndex(str6, FontManager.customFontRenderer29, gui3.defaultSetting.is(label2));
                     float amountF6 = elapsedMs + amountF4 - 3.0F;
                     Render2DUtil.handleAngle2(
                        amountF3 + floatValArr[value16],
                        amountF6,
                        amountF2 * 2.0F + value18,
                        FontManager.customFontRenderer29.getHeight() + amountF2 * 1.75F,
                        -1440274649
                     );
                     HudRendererMinecraftHelper.renderString7(
                        str6,
                        amountF3 + amountF5,
                        amountF6 + amountF2 + 0.5F,
                        -1,
                        FontManager.customFontRenderer29,
                        gui3.defaultSetting.is(label2)
                     );
                     amountF5 += amountF2;
                     amountF5 += value18;
                     int value19 = HudRendererMinecraftHelper.resolveIndex(str7, FontManager.customFontRenderer29, gui3.defaultSetting.is(label2));
                     Render2DUtil.handleAngle2(
                        amountF3 + amountF5, amountF6, amountF2 * 2.0F + value19, FontManager.customFontRenderer29.getHeight() + amountF2 * 1.75F, value17
                     );
                     Render2DUtil.handleAngle2(
                        amountF3 + amountF5,
                        amountF6,
                        amountF2 * 2.0F + value19,
                        FontManager.customFontRenderer29.getHeight() + amountF2 * 1.75F,
                        805306368
                     );
                     amountF5 += amountF2;
                     HudRendererMinecraftHelper.renderString7(
                        str7,
                        amountF3 + amountF5,
                        amountF6 + amountF2 + 0.5F,
                        -1,
                        FontManager.customFontRenderer29,
                        gui3.defaultSetting.is(label2)
                     );
                     amountF5 += value19;
                     amountF5 += amountF2;
                     floatValArr[value16] += amountF5 - floatValArr[value16];
                     value15++;
                  }
               }

               if (hotbar2.timeSetting.isActive()) {
                  float amountF7 = 6.0F;
                  float amountF8 = FontManager.customFontRenderer7.resolveIndex4(str5);
                  String str8 = str5.split(" ")[0];
                  String str9 = str5.split(" ")[1];
                  float amountF9 = scaledRes.getScaledWidth() - FontManager.customFontRenderer7.resolveIndex4(str5) - amountF7 - 1.0F;
                  float elapsedMs2 = scaledRes.getScaledHeight() - FontManager.customFontRenderer7.getHeight()
                     - amountF7
                     - GuiChat.animationTimer.getOutput() * 12.0F;
                  int value20 = Render2DUtil.transformIndex3(ZeroDayClient.transformIndex(0), 0.65F);
                  Render2DUtil.handleAngle2(
                     amountF9 - 2.0F,
                     elapsedMs2 - 2.0F,
                     FontManager.customFontRenderer7.resolveIndex4(str8) + 3.5F,
                     FontManager.customFontRenderer7.getHeight() + 2.5F,
                     -1440274649
                  );
                  Render2DUtil.handleAngle2(
                     amountF9 - 2.0F + FontManager.customFontRenderer7.resolveIndex4(str8) + 3.5F,
                     elapsedMs2 - 2.0F,
                     FontManager.customFontRenderer7.resolveIndex4(str9) + 4.5F,
                     FontManager.customFontRenderer7.getHeight() + 2.5F,
                     value20
                  );
                  Render2DUtil.handleAngle2(
                     amountF9 - 2.0F + FontManager.customFontRenderer7.resolveIndex4(str8) + 3.5F,
                     elapsedMs2 - 2.0F,
                     FontManager.customFontRenderer7.resolveIndex4(str9) + 4.5F,
                     FontManager.customFontRenderer7.getHeight() + 2.5F,
                     805306368
                  );
                  FontManager.customFontRenderer7.resolveIndex2(str5, (double)amountF9, elapsedMs2, -1);
               }
            }

            if (!hotbar2.zeroDaySetting.is("ZeroDay")) {
               boolean enabled4 = hotbar2.fPSSetting.isEnabled();
               boolean enabled5 = hotbar2.chunkSetting.isEnabled();
               boolean enabled6 = hotbar2.coordsSetting.isEnabled();
               boolean enabled7 = hotbar2.pingSetting.isEnabled();
               boolean enabled8 = hotbar2.bPSSetting.isEnabled();
               boolean enabled9 = hotbar2.tPSSetting.isEnabled();
               boolean enabled10 = hotbar2.uIDSetting.isEnabled();
               boolean enabled11 = hotbar2.usernameSetting.isEnabled();
               boolean enabled12 = hotbar2.iRCSetting.isEnabled();
               if (enabled6) {
                  this.renderScaledResolution5(scaledRes, value7, value8, value9);
               }

               HudRendererMinecraftHelper.renderString4(
                  (enabled4 ? "FPS: \u00a7f" + value10 + " " : "")
                     + (enabled7 ? "\u00a7rPING: \u00a7f" + responseTime + " " : "")
                     + (enabled8 ? "\u00a7rBPS: \u00a7f" + amountF + " " : "")
                     + (enabled5 ? "\u00a7rCHUNK: \u00a7f" + value11 + " " + value12 + " " + value13 + " " : "")
                     + (enabled9 ? "\u00a7rTPS: \u00a7f" + Math.round(packet * (10.0)) / (10.0) : ""),
                  3.0F,
                  scaledRes.getScaledHeight() - this.mc.fontRendererObj.FONT_HEIGHT - 1,
                  ZeroDayClient.getIndex(),
                  FontManager.customFontRenderer15,
                  gui3.defaultSetting.is(label2)
               );
            }
         }

         enabled = Effects.activeState;

      if (enabled) {
         this.renderScaledResolution3(scaledRes);
      }

      float amountF10 = 1.0F;
      boolean staticFlag4 = ZeroDayClient.enabledState;
      if (staticFlag4) {
            this.renderScaledResolution6(scaledRes);
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         enabled = Compass.activeState;

      boolean enabled13 = enabled;
      if (enabled13 && !this.mc.gameSettings.keyBindPlayerList.isKeyDown()) {
            GlStateManager.enableBlend();
            GlStateManager.disableAlpha();
            if ((!gui3.astolfodaySetting.is("Jello") || ZeroDayClient.computeObjectFromClass(Compass.class).jelloSetting.is("ZeroDay"))
               && !ZeroDayClient.computeObjectFromClass(Compass.class).jelloSetting.is("Jello")) {
               this.renderScaledResolution4(scaledRes);
            } else {
               HudRendererThemeHelper.hudRendererThemeHelper.renderScaledResolution(scaledRes);
            }
         }

         enabled = Keystrokes.activeState;

      boolean enabled14 = enabled;
      if (enabled14) {
            GlStateManager.enableBlend();
            GlStateManager.disableAlpha();
            this.renderScaledResolution(scaledRes);
         }

         enabled = Radar.activeState;

      boolean enabled15 = enabled;
      if (enabled15) {
            GlStateManager.enableBlend();
            GlStateManager.disableAlpha();
            this.renderScaledResolution2(scaledRes);
         }

         enabled = gui3.showGUISetting.isEnabled();

      if (enabled) {
         ArrayList list3 = new ArrayList();
         Iterator iter = ZeroDayClient.getModules().iterator();
         

         while (true) {
            Object target2;
            if (!iter.hasNext()) {
               Collections.sort(list3, new HudRenderer$ComparatorImpl());
               ModeSetting modeSetting = list2.sigmaSetting;
               if (modeSetting.is("Jello")) {
                     for (Module module2 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list3)) {
                        if ((!list2.sigmaSetting.is("ZeroDay") ? module2.isEnabled() && !module2.hiddenSetting.isActive() : module2.isEnabled5())
                           && !module2.getName().contains("SlideGUI")
                           && !module2.getName().contains("ClickGUI")
                           && !module2.getName().contains("Music")) {
                           String name = module2.getName();
                           String stripControlCodes = StringUtils.stripControlCodes(module2.getDisplayName().substring(name.length()));
                           GlStateManager.enableBlend();
                           GlStateManager.disableAlpha();
                           GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                           this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/theme-assets/Jello/ArrayListBackground.png"));
                           GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                           Gui.processDouble10(
                              scaledRes.getScaledWidth()
                                 - FontManager.customFontRenderer5.resolveIndex4(name)
                                 - FontManager.customFontRenderer16.resolveIndex4(stripControlCodes)
                                 - 5
                                 - 8
                                 - 2
                                 - 1,
                              amountF10 + 2.0F - 2.5F - 1.5F - 1.5F - 1.5F - 6.0F - 1.0F,
                              0.0,
                              0.0,
                              FontManager.customFontRenderer5.resolveIndex4(module2.getDisplayName()) * 1 + 20 + 10,
                              38.5,
                              FontManager.customFontRenderer5.resolveIndex4(module2.getDisplayName()) * 1 + 20 + 10,
                              38.5
                           );
                           amountF10 += 12.75F;
                        }
                     }
                  }

                  amountF10 = 1.0F;
                  if (list2.sigmaSetting.is("Sigma")) {
                     amountF10 += 0.5F;
                  }

                  List list = (java.util.List) (list3.stream().filter((java.util.function.Predicate<intent.zeroday.module.Module>) Module::isEnabled).collect(Collectors.toList()));
                  boolean enabled16 = gui3.defaultSetting.is(label2);

                  for (Module module3 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list3)) {
                     if ((
                           !list2.sigmaSetting.is("ZeroDay") && !list2.sigmaSetting.is("Astolfoday")
                              ? module3.isEnabled() && !module3.hiddenSetting.isActive()
                              : !(module3.animationTimer2.getOutput() < 0.001) && !module3.hiddenSetting.isActive()
                        )
                        && !module3.getName().contains("SlideGUI")
                        && !module3.getName().contains("ClickGUI")
                        && !module3.getName().contains("Music")) {
                        if (list2.sigmaSetting.is("Sigma")) {
                           GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                           int value21 = resolveIndex4(module3, (int)amountF10 / 2);
                           int value22 = list.indexOf(module3);
                           int value23 = value22 >= list.size() - 1
                              ? scaledRes.getScaledWidth()
                              : scaledRes.getScaledWidth()
                                 - HudRendererMinecraftHelper.resolveIndex(
                                    ((Module)list.get(value22 + 1)).getDisplayName().replace("\u00a77", "\u00a7f"),
                                    FontManager.customFontRenderer29,
                                    gui3.defaultSetting.is(label2)
                                 )
                                 - 3;
                           float amountF11 = HudRendererMinecraftHelper.resolveIndex(
                              module3.getDisplayName().replace("\u00a77", "\u00a7f"),
                              FontManager.customFontRenderer29,
                              gui3.defaultSetting.is(label2)
                           );
                           float amountF12 = 1.0F;
                           float amountF13 = -1.0F;
                           Gui.processDouble9(
                              scaledRes.getScaledWidth() - amountF11 - 3.5F - 0.5F,
                              amountF10 - 1.0F - 0.5F,
                              scaledRes.getScaledWidth() - 0.5F - amountF11 - 2.5F,
                              amountF10 - 1.0F + 10.0F - 0.5F,
                              value21
                           );
                           Gui.processDouble9(
                              scaledRes.getScaledWidth() - amountF11 - 2.5F - 0.5F,
                              amountF10 - 1.0F - 0.5F,
                              scaledRes.getScaledWidth(),
                              amountF10 - 1.0F + 10.0F - 0.5F,
                              -1610612736
                           );
                           Gui.processDouble9(
                              scaledRes.getScaledWidth() - amountF11 - 3.5F - 0.5F,
                              amountF10 - 1.0F + 9.5F - 0.5F,
                              value23,
                              amountF10 - 1.0F + 10.5F - 0.5F,
                              value21
                           );
                           HudRendererMinecraftHelper.renderString(
                              module3.getDisplayName(),
                              scaledRes.getScaledWidth() - amountF11 - amountF12 - 0.5F,
                              amountF10 - amountF13,
                              value21,
                              FontManager.customFontRenderer29,
                              gui3.defaultSetting.is(label2)
                           );
                           amountF10 += 10.0F;
                        } else if (list2.sigmaSetting.is("Astolfo")) {
                           GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                           float amountF14 = (amountF10 + (float)(System.currentTimeMillis() % 10000L) / 7.7F) / 2.5F;
                           float amountF15 = amountF14 % 130.0F > 65.0F ? 130.0F - amountF14 * 2.0F % 130.0F : amountF14 * 2.0F % 130.0F;
                           int rgbColor = Color.HSBtoRGB((206.0F + amountF15) / 360.0F, 0.55F, 1.0F);
                           float amountF16 = HudRendererMinecraftHelper.resolveIndex(
                              module3.getDisplayName().replace("\u00a77", "\u00a7f"),
                              FontManager.customFontRenderer32,
                              gui3.defaultSetting.is(label2)
                           );
                           float amountF17 = 2.5F;
                           float amountF18 = 3.5F;
                           float amountF19 = -1.0F;
                           Gui.processDouble9(
                              scaledRes.getScaledWidth() - 1,
                              amountF10 - 1.5F - 0.5F - amountF19,
                              scaledRes.getScaledWidth(),
                              amountF10 - 1.5F + 11.0F - 0.5F - amountF19,
                              rgbColor
                           );
                           Gui.processDouble9(
                              scaledRes.getScaledWidth() - amountF16 - amountF17 - amountF18 - 0.5F,
                              amountF10 - 1.5F - 0.5F - amountF19,
                              scaledRes.getScaledWidth() - 1,
                              amountF10 - 1.5F + 11.0F - 0.5F - amountF19,
                              1879048192
                           );
                           HudRendererMinecraftHelper.renderString(
                              module3.getDisplayName(),
                              scaledRes.getScaledWidth() - amountF16 - amountF18 - 0.5F,
                              0.5F + amountF10 - amountF19,
                              rgbColor,
                              FontManager.customFontRenderer32,
                              gui3.defaultSetting.is(label2)
                           );
                           amountF10 += 11.0F;
                        } else if (list2.sigmaSetting.is("Flux")) {
                           GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                           Gui.processDouble9(
                              scaledRes.getScaledWidth() - 1,
                              2.0F + amountF10,
                              scaledRes.getScaledWidth(),
                              2.0F + amountF10 + 12.0F,
                              resolveIndex4(module3, (int)amountF10 / 2)
                           );
                           Gui.processDouble9(
                              scaledRes.getScaledWidth()
                                    - HudRendererMinecraftHelper.resolveIndex(
                                       module3.getDisplayName().replace("\u00a77", "\u00a7f"),
                                       FontManager.customFontRenderer6,
                                       gui3.defaultSetting.is(label2)
                                    )
                                 - 7.5F,
                              2.0F + amountF10,
                              scaledRes.getScaledWidth() - 1,
                              2.0F + amountF10 + 12.0F,
                              -1728053248
                           );
                           HudRendererMinecraftHelper.renderString7(
                              module3.getDisplayName().replace("\u00a77", "\u00a7f"),
                              scaledRes.getScaledWidth()
                                 - HudRendererMinecraftHelper.resolveIndex(
                                    module3.getDisplayName().replace("\u00a77", "\u00a7f"),
                                    FontManager.customFontRenderer6,
                                    gui3.defaultSetting.is(label2)
                                 )
                                 - 5,
                              5.5F + amountF10,
                              resolveIndex4(module3, (int)amountF10 / 2),
                              FontManager.customFontRenderer6,
                              gui3.defaultSetting.is(label2)
                           );
                           amountF10 += 12.0F;
                        } else if (list2.sigmaSetting.is("Jello")) {
                           String name2 = module3.getName();
                           String stripControlCodes2 = StringUtils.stripControlCodes(module3.getDisplayName().substring(name2.length()));
                           FontManager.customFontRenderer5
                              .resolveIndex10(
                                 name2,
                                 scaledRes.getScaledWidth()
                                    - FontManager.customFontRenderer5.resolveIndex4(name2)
                                    - FontManager.customFontRenderer16.resolveIndex4(stripControlCodes2)
                                    - 5,
                                 amountF10 + 7.5F,
                                 -1
                              );
                           FontManager.customFontRenderer16
                              .resolveIndex10(
                                 stripControlCodes2,
                                 scaledRes.getScaledWidth() - FontManager.customFontRenderer16.resolveIndex4(stripControlCodes2) - 5,
                                 amountF10 + 7.5F,
                                 -1
                              );
                           amountF10 += 12.75F;
                        } else {
                           float amountF20 = module3.animationTimer2.getOutput() * 10.0F;
                           float amountF21 = (1.0F - module3.animationTimer2.getOutput())
                              * (HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) + 6);
                           int value24 = (int)(amountF10 / (1.3));
                           if (!list2.offSetting.is("Off")) {
                              processDouble9(
                                 scaledRes.getScaledWidth() - HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) - 3
                                    + amountF21,
                                 amountF10 - 1.0F,
                                 scaledRes.getScaledWidth() + amountF21,
                                 amountF10 - 1.0F + amountF20,
                                 list2.offSetting.is("Chill") ? -1728053248 : -872415232
                              );
                           }

                           if (list2.arraylistBoxesSetting.isEnabled()) {
                              GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                              processDouble9(
                                 scaledRes.getScaledWidth() - HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) - 5
                                    + amountF21,
                                 amountF10 - 1.0F,
                                 scaledRes.getScaledWidth() - HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) - 3
                                    + amountF21,
                                 amountF10 - 1.0F + amountF20,
                                 this.resolveIndex3(module3, value24)
                              );
                           }

                           GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                           if (!list2.candySetting.is("Chill") && !list2.candySetting.is("Rainbow") && !list2.candySetting.is("Candy")) {
                              HudRendererMinecraftHelper.renderString4(
                                 module3.getDisplayName(),
                                 scaledRes.getScaledWidth() - HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) - 1
                                    + amountF21,
                                 amountF10,
                                 resolveIndex4(module3, value24),
                                 FontManager.customFontRenderer15,
                                 enabled16
                              );
                           } else if (list2.arrayWaveSetting.isEnabled()) {
                              HudRendererMinecraftHelper.renderString3(
                                 module3.getDisplayName(),
                                 scaledRes.getScaledWidth() - HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) - 1
                                    + amountF21,
                                 amountF10,
                                 value24,
                                 FontManager.customFontRenderer15,
                                 enabled16
                              );
                           } else {
                              HudRendererMinecraftHelper.renderString4(
                                 module3.getDisplayName(),
                                 scaledRes.getScaledWidth() - HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), FontManager.customFontRenderer15, enabled16) - 1
                                    + amountF21,
                                 amountF10,
                                 resolveIndex4(module3, value24),
                                 FontManager.customFontRenderer15,
                                 enabled16
                              );
                           }

                           amountF10 += amountF20;
                        }
                     }
                  }
                  break;

               
            } else {
               target2 = iter.next();
            }

            Module module4 = (Module)target2;
            list3.add(module4);
         }
      }

      eventRender2D.setPost().fire();
   }

   private int resolveIndex2(String str) {
      
      
      float amountF = this.resolveAngle(Integer.valueOf(str));
      int minVal = (int)Math.min(
         255.0F,
         Math.max(
            1.0F,
            Math.abs(
                  -255.0F
                     + (
                        !String.valueOf(str).contains("-")
                           ? (amountF + Float.valueOf(str) * 2.0F) / 2.0F / 90.0F * 255.0F
                           : -((amountF + Float.valueOf(str) * 2.0F) / 2.0F / 90.0F * 255.0F)
                     )
               )
               + 4.0F
         )
      );
      if (minVal == 32) {
         minVal = 31;
      }

      if (minVal == 66) {
         minVal = 64;
      }

      if (minVal == 67) {
         minVal = 65;
      }

      if (minVal == 35) {
         minVal = 34;
      }

      return new Color(255, 255, 255, minVal).getRGB();
   }

   public HudRenderer() {
      super();
      
      
      this.hudRendererHelperEntry = new HudRendererHelperEntry();
      this.timerUtil = new TimerUtil();
      this.hudRendererHelper = new HudRendererHelper(0.0F, 0.0F, 0.0F, 0.0F);
      this.hudRendererHelper2 = new HudRendererHelper(200.0F, 175.0F, 0.0F, 0.0F);
      this.itemStack = new ItemStack(Item.getItemById(262));
      this.animationTimer2 = new AnimationTimer();
      this.timerUtil2 = new TimerUtil();
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer6 = new AnimationTimer();
      this.animationTimer8 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.mc = Minecraft.getMinecraft();
      EventBus.register(this);
   }

   public void handleString(String str, float amountF, float amountF2, float amountF3, float amountF4, float amountF5) {
      
      
      
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation(str));
      Gui.processDouble10(amountF, amountF2, 0.0, 0.0, amountF3, amountF4, amountF3, amountF4);
   }

   public int resolveIndex3(Module module5, int value) {
      
      
      intent.zeroday.module.impl.render.ArrayList list = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.ArrayList.class);
      return list.candySetting.is("Rainbow")
         ? GuiModernRainbowUtil.resolveColor5(value * 50000000L, 1.0F).getRGB()
         : (
            list.candySetting.is("German")
               ? module5.getCount9() + -16776960
               : (
                  list.candySetting.is("Solid")
                     ? ZeroDayClient.getIndex()
                     : (
                        list.candySetting.is("Chill")
                           ? GuiModernRainbowUtil.resolveColor2(value * 40000000L, 1.0F).getRGB()
                           : (list.candySetting.is("Candy") ? GuiModernRainbowUtil.resolveColor(value * 40000000L, 1.0F).getRGB() : module5.getCount8())
                     )
               )
         );
   }

   public void renderIndex(int value, int value2) {
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui4 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      boolean enabled = gui4.defaultSetting.is(label2);
      float amountF = !gui4.oldImageSetting.is("Image") && !gui4.oldImageSetting.is("Old Image") ? 0.0F : 30.5F;
      processFloat6((float)3.0F, (float)(35.0F + amountF), (float)54.0F, (float)86.0F, -1728053248);
      int value3 = 0;
      Category[] categoryArr;
      int length = (categoryArr = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category = categoryArr[idx];
         if (category != Category.DEVELOP) {
            boolean condition = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == value3;
            if (condition) {
               processFloat6((float)4.0F, (float)(37.0F + value3 * 12.0F + amountF), (float)1.5F, (float)9.0F, ZeroDayClient.getIndex());
            }

            HudRendererMinecraftHelper.renderString7(category.getNameText(), 7.5F, 39.5F + value3 * 12 + amountF, -16777216, FontManager.customFontRenderer6, enabled);
            HudRendererMinecraftHelper.renderString7(
               category.getNameText(), 7.0F, 39.0F + value3 * 12 + amountF, condition ? -1 : -3355444, FontManager.customFontRenderer6, enabled
            );
            value3++;
         }
      }

      value3 = 0;
      int offsetPx = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx();
      if (ZeroDayClient.hudRendererCategoryHelper.lookupMap5.get(offsetPx)) {
         ArrayList list = ZeroDayClient.resolveArrayList(Category.values()[offsetPx]);
         length = 0;
         int value4 = 0;

         for (Module module6 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            if (HudRendererMinecraftHelper.resolveIndex(module6.getName(), FontManager.customFontRenderer6, enabled) > length) {
               length = HudRendererMinecraftHelper.resolveIndex(module6.getName(), FontManager.customFontRenderer6, enabled);
            }

            value4++;
         }

         processFloat6(58.0F, 35.0F + amountF, length + 9, value4 * 12 + 1, -1728053248);
         int value5 = ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]);

         for (Module module7 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            boolean condition2 = value5 == value3;
            if (condition2) {
               processFloat6((float)59.0F, (float)(37.0F + value3 * 12.0F + amountF), (float)1.5F, (float)9.0F, ZeroDayClient.getIndex());
            }

            HudRendererMinecraftHelper.renderString7(module7.getName(), 62.5F, 39.5F + value3 * 12 + amountF, -16777216, FontManager.customFontRenderer6, enabled);
            HudRendererMinecraftHelper.renderString7(
               module7.getName(), 62.0F, 39.0F + value3 * 12 + amountF, module7.isEnabled() ? -1 : -3355444, FontManager.customFontRenderer6, enabled
            );
            value3++;
         }
      }
   }

   public void renderOverlay2() {
      
      
      
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui5 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      if (!gui5.offSetting.is("Off")) {
         if (gui5.astolfodaySetting.is("ZeroDay")) {
            this.renderIndex2(ZeroDayClient.getIndex());
         } else if (!gui5.astolfodaySetting.is("Zues")) {
            if (gui5.astolfodaySetting.is("Flux")) {
               this.renderIndex(ZeroDayClient.getIndex(), ZeroDayClient.getIndex2());
            } else if (gui5.astolfodaySetting.is("Astolfo") || gui5.astolfodaySetting.is("Astolfoday")) {
               this.renderIndex4(ZeroDayClient.getIndex(), ZeroDayClient.getIndex2());
            } else if (gui5.astolfodaySetting.is("Jello")) {
               this.renderIndex3(ZeroDayClient.getIndex(), ZeroDayClient.getIndex2());
            } else if (gui5.astolfodaySetting.is("Sigma")) {
               this.renderIndex5(ZeroDayClient.getIndex(), ZeroDayClient.getIndex2());
            }
         }
      }
   }

   public void renderItemStack2(ItemStack stack2) {
      
      
      
      int value = 0;
      hudRendererGuiWidget.renderItemStack2(stack2, 2.0F, value * 14);
      this.renderItemStack(stack2, 20, value * 14 + 5, true);
      value++;
   }

   public static final void renderOverlay3() {
      
      GuiZeroCustomUtil.updateGuiScreen(null);
      if (ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).astolfodaySetting.is("Jello")) {
         animationTimer7.interpolate(ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() * 15.2F, 2.0F);
         int value = 0;

         for (AnimationTimer animationTimer9 : entries2) {
            if (value == ZeroDayClient.hudRendererCategoryHelper.getOffsetPx()) {
               animationTimer9.interpolate(7.0F, 2.0F);
            } else {
               animationTimer9.interpolate(0.0F, 2.0F);
            }

            value++;
         }
      }

      if (ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).astolfodaySetting.is("ZeroDay")) {
         astolfodaySetting = coordVal4;
         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 0 && coordVal4 > 0.0) {
            coordVal4 = coordVal4 + ((0.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 1 && coordVal4 > 13.0) {
            coordVal4 = coordVal4 + ((13.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 2 && coordVal4 > 26.0) {
            coordVal4 = coordVal4 + ((26.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 3 && coordVal4 > 39.0) {
            coordVal4 = coordVal4 + ((39.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 4 && coordVal4 > 52.0) {
            coordVal4 = coordVal4 + ((52.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 5 && coordVal4 > 65.0) {
            coordVal4 = coordVal4 + ((65.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 6 && coordVal4 > 78.0) {
            coordVal4 = coordVal4 + ((78.0 - coordVal4) / (3.0) + (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 0 && coordVal4 < 0.0) {
            coordVal4 = coordVal4 + ((0.0 - coordVal4) / (3.0) - (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 1 && coordVal4 < 13.0) {
            coordVal4 = coordVal4 + ((13.0 - coordVal4) / (3.0) - (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 2 && coordVal4 < 26.0) {
            coordVal4 = coordVal4 + ((26.0 - coordVal4) / (3.0) - (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 3 && coordVal4 < 39.0) {
            coordVal4 = coordVal4 + ((39.0 - coordVal4) / (3.0) - (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 4 && coordVal4 < 52.0) {
            coordVal4 = coordVal4 + ((52.0 - coordVal4) / (3.0) - (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 5 && coordVal4 < 65.0) {
            coordVal4 = coordVal4 + ((65.0 - coordVal4) / (3.0) - (0.01));
         }

         if (ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == 6 && coordVal4 < 78.0) {
            coordVal4 = coordVal4 + ((78.0 - coordVal4) / (3.0) - (0.01));
         }

         int value2 = 0;

         for (AnimationTimer animationTimer10 : entries2) {
            if (value2 == ZeroDayClient.hudRendererCategoryHelper.getOffsetPx()) {
               animationTimer10.interpolate(13.0F, 3.0F);
            } else {
               animationTimer10.interpolate(0.0F, 3.0F);
            }

            value2++;
         }
      }

      ZeroDayClient.hudRendererCategoryHelper.renderPos8 = ZeroDayClient.hudRendererCategoryHelper.timerUtil32;
      ZeroDayClient.hudRendererCategoryHelper.renderPos2 = ZeroDayClient.hudRendererCategoryHelper.renderPos9;
      ZeroDayClient.hudRendererCategoryHelper.renderPos7 = ZeroDayClient.hudRendererCategoryHelper.renderPos6;
      ZeroDayClient.hudRendererCategoryHelper.renderPos3 = ZeroDayClient.hudRendererCategoryHelper.renderPos;
      ZeroDayClient.hudRendererCategoryHelper.renderPos5 = ZeroDayClient.hudRendererCategoryHelper.renderPos4;
      if (GuiTabCategoryHelper.offsetPx > 0) {
         GuiTabCategoryHelper.offsetPx--;
      }

      ZeroDayClient.hudRendererCategoryHelper.timerUtil32 = ZeroDayClient.hudRendererCategoryHelper.timerUtil32
         + (0.0F - ZeroDayClient.hudRendererCategoryHelper.timerUtil32) / 3.0F;
      ZeroDayClient.hudRendererCategoryHelper.renderPos9 = ZeroDayClient.hudRendererCategoryHelper.renderPos9
         + (0.0F - ZeroDayClient.hudRendererCategoryHelper.renderPos9) / 3.0F;
      ZeroDayClient.hudRendererCategoryHelper.renderPos6 = ZeroDayClient.hudRendererCategoryHelper.renderPos6 + (0.0F - ZeroDayClient.hudRendererCategoryHelper.renderPos6) / 3.0F;
      ZeroDayClient.hudRendererCategoryHelper.renderPos = ZeroDayClient.hudRendererCategoryHelper.renderPos + (0.0F - ZeroDayClient.hudRendererCategoryHelper.renderPos) / 3.0F;
      ZeroDayClient.hudRendererCategoryHelper.renderPos4 = ZeroDayClient.hudRendererCategoryHelper.renderPos4 + (0.0F - ZeroDayClient.hudRendererCategoryHelper.renderPos4) / 3.0F;
   }

   public static final void updateState() {
      
      
      
      
      
      
      
      if (KillAuraCubecraftUtil.isActive2()) {
         ZeroDayClient.guiClickGui.id = 1;
         GuiClickGui.updateState();
         ZeroDayClient.entries3.clear();
         ZeroDayClient.initialize2();
         ZeroDayClient.guiClickGui = new GuiClickGui();
         ZeroDayClient.guiClickGui.id = 1;

         for (Module module8 : ZeroDayClient.getModules()) {
            if (!module8.entries3.contains(Module$StateType.GWEN) && !module8.entries3.isEmpty() && module8.isEnabled()) {
               module8.toggle();
            }
         }
      } else if (KillAuraCubecraftUtil.isActive5()) {
         ZeroDayClient.guiClickGui.id = 0;
         GuiClickGui.updateState();
         ZeroDayClient.entries3.clear();
         ZeroDayClient.initialize2();
         ZeroDayClient.guiClickGui = new GuiClickGui();
         ZeroDayClient.guiClickGui.id = 0;

         for (Module module9 : ZeroDayClient.getModules()) {
            if (!module9.entries3.contains(Module$StateType.WATCHDOG) && !module9.entries3.isEmpty() && module9.isEnabled()) {
               module9.toggle();
            }
         }
      } else if (KillAuraCubecraftUtil.isActive()) {
         ZeroDayClient.guiClickGui.id = 4;
         GuiClickGui.updateState();
         ZeroDayClient.entries3.clear();
         ZeroDayClient.initialize2();
         ZeroDayClient.guiClickGui = new GuiClickGui();
         ZeroDayClient.guiClickGui.id = 4;

         for (Module module10 : ZeroDayClient.getModules()) {
            if (!module10.entries3.contains(Module$StateType.CUBECRAFT) && !module10.entries3.isEmpty() && module10.isEnabled()) {
               module10.toggle();
            }
         }
      } else {
         ZeroDayClient.guiClickGui.id = 5;
         GuiClickGui.updateState();
         ZeroDayClient.entries3.clear();
         ZeroDayClient.initialize2();
         ZeroDayClient.guiClickGui = new GuiClickGui();
         ZeroDayClient.guiClickGui.id = 5;
      }
   }

   public void renderIndex2(int value) {
      
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui6 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      GL11.glColor4d(0.0, 0.0, 0.0, 0.699999988079071);
      GlStateManager.enableBlend();
      float amountF = !gui6.oldImageSetting.is("Image") && !gui6.oldImageSetting.is("Old Image") ? 0.0F : 30.5F;
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/TabGuiBox.png"));
      Gui.processDouble10((-12.0), 21.5F + amountF, 0.0, 0.0, 108.0, 123.0, 108.0, 123.0);
      float amountF2 = value >> 16 & 0xFF;
      float amountF3 = value >> 8 & 0xFF;
      float amountF4 = value & 0xFF;
      amountF2 /= 255.0F;
      amountF3 /= 255.0F;
      amountF4 /= 255.0F;
      GlStateManager.color(amountF2, amountF3, amountF4, 0.8F);
      this.mc
         .getTextureManager()
         .bindTexture(new ResourceLocation(gui6.offSetting.is("Lowkey") ? "ZeroDay/TabGuiChillSelect.png" : "ZeroDay/TabGuiSelect.png"));
      float amountF5 = (float)(coordVal4 * this.mc.timer.renderPartialTicks + astolfodaySetting * (1.0F - this.mc.timer.renderPartialTicks));
      Gui.processDouble10(4.0, 36.0F + amountF5 + amountF, 0.0, 0.0, 76.0, 13.0, 76.0, 13.0);
      int value2 = 0;
      Category[] categoryArr2;
      int length = (categoryArr2 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category2 = categoryArr2[idx];
         if (category2 != Category.DEVELOP) {
            HudRendererMinecraftHelper.renderString4(
               category2.getNameText(),
               9.0F + entries2.get(value2).getOutput(),
               39 + value2 * 13 + amountF,
               -1,
               FontManager.customFontRenderer15,
               gui6.defaultSetting.is(label2)
            );
            value2++;
         }
      }

      int value3 = 0;
      int offsetPx = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx();
      if (ZeroDayClient.hudRendererCategoryHelper.lookupMap5.get(offsetPx)) {
         float amountF6 = ZeroDayClient.hudRendererCategoryHelper.renderPos9 * this.mc.timer.renderPartialTicks
            + ZeroDayClient.hudRendererCategoryHelper.renderPos2 * (1.0F - this.mc.timer.renderPartialTicks);
         float amountF7 = ZeroDayClient.hudRendererCategoryHelper.renderPos6 * this.mc.timer.renderPartialTicks
            + ZeroDayClient.hudRendererCategoryHelper.renderPos7 * (1.0F - this.mc.timer.renderPartialTicks);
         float amountF8 = ZeroDayClient.hudRendererCategoryHelper.timerUtil32 * this.mc.timer.renderPartialTicks
            + ZeroDayClient.hudRendererCategoryHelper.renderPos8 * (1.0F - this.mc.timer.renderPartialTicks);
         ArrayList list = ZeroDayClient.resolveArrayList(Category.values()[offsetPx]);
         int value4 = offsetPx == 0 ? 156 : (offsetPx == 1 ? 145 : (offsetPx == 2 ? 145 : (offsetPx == 3 ? 170 : (offsetPx == 4 ? 152 : (offsetPx == 5 ? 152 : 152)))));
         GlStateManager.color(0.0F, 0.0F, 0.0F, 0.7F);
         GlStateManager.enableBlend();
         GlStateManager.enableAlpha();
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/roundtabguitab" + (offsetPx + 1) + ".png"));
         Gui.processDouble10(
            81.0,
            35.0F + amountF,
            0.0,
            0.0,
            (double)ZeroDayClient.hudRendererCategoryHelper.getIndex() - amountF8,
            2 + list.size() * 13,
            ZeroDayClient.hudRendererCategoryHelper.getIndex(),
            2 + list.size() * 13
         );
         int count = list.size();

         for (int idx2 = 0; idx2 < count; idx2++) {
            if (ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]) == value3) {
               HudRendererMinecraftUtil.renderFlag2(false);
               processDouble9(value4 + 1 - amountF8 + 10.0F, 35.0F + amountF, 81.0, 37 + list.size() * 13 + amountF, -1442840576);
               HudRendererMinecraftUtil.renderFlag4(true);
               GlStateManager.color(amountF2, amountF3, amountF4, 0.8F);
               GlStateManager.enableBlend();
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/tabguichillmodselector.png"));
               Gui.processDouble10(
                  82.0,
                  36 + ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]) * 13
                     + (
                        ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]) != 0
                              && ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]) != 19
                           ? amountF6 - amountF7
                           : 0.0F
                     )
                     + amountF,
                  0.0,
                  0.0,
                  (double)(ZeroDayClient.hudRendererCategoryHelper.getIndex() - 2) - amountF8,
                  13.0,
                  ZeroDayClient.hudRendererCategoryHelper.getIndex() - 2,
                  13.0
               );
               HudRendererMinecraftUtil.renderOverlay2();
            }

            value3++;
         }

         HudRendererMinecraftUtil.renderFlag2(false);
         processDouble9(value4 + 1 - amountF8 + 10.0F, 35.0F + amountF, 81.0, 37 + list.size() * 13 + amountF, -1442840576);
         HudRendererMinecraftUtil.renderFlag4(true);
         value3 = 0;

         for (Module module11 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            HudRendererMinecraftHelper.renderString4(
               module11.getName(),
               85.0F,
               39 + 13 * value3 + amountF,
               module11.isEnabled() ? value : -1,
               FontManager.customFontRenderer15,
               gui6.defaultSetting.is(label2)
            );
            value3++;
         }

         HudRendererMinecraftUtil.renderOverlay2();
      }
   }

   public void renderScaledResolution(ScaledResolution scaledRes2) {
      
      
      
      
      
      
      
      
      
      
      Keystrokes keystrokes = ZeroDayClient.computeObjectFromClass(Keystrokes.class);
      intent.zeroday.module.impl.render.Gui gui7 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      int value = (int)keystrokes.keystrokesSetting.getValue();
      int value2 = (int)keystrokes.numberSetting.getValue();
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/keystrokebackground.png"));
      Gui.processDouble10(value - (16.5), value2 - (16.5), 0.0, 0.0, 133.5, 133.5, 133.5, 133.5);
      Gui.processDouble9((double)(value + 35), (double)value2, (double)(value + 35 + 30), (double)(value2 + 30), -1308622848);
      if (gui7.defaultSetting.is(label2)) {
         FontManager.customFontRenderer20
            .resolveIndex10(
               "W",
               value + 35 + 15 - FontManager.customFontRenderer20.resolveIndex4("W") / 2 - 0.5F,
               value2 + 15 - FontManager.customFontRenderer20.getHeight() / 2 + 1.5F,
               -1
            );
      } else {
         FontManager.fontRenderer
            .computeIntFromString(
               "W",
               value + 35 + 15 - FontManager.fontRenderer.getStringWidth("W") / 2,
               value2 + 15 - FontManager.fontRenderer.FONT_HEIGHT / 2,
               -1
            );
      }

      Gui.processDouble9((double)(value + 35), (double)(value2 + 30 + 5), (double)(value + 35 + 30), (double)(value2 + 30 + 5 + 30), -1308622848);
      if (gui7.defaultSetting.is(label2)) {
         FontManager.customFontRenderer20
            .resolveIndex10(
               "S",
               value + 35 + 15 - FontManager.customFontRenderer20.resolveIndex4("S") / 2 - 0.5F,
               value2 + 30 + 5 + 15 - FontManager.customFontRenderer20.getHeight() / 2 + 1.5F,
               -1
            );
      } else {
         FontManager.fontRenderer
            .computeIntFromString(
               "S",
               value + 35 + 15 - FontManager.fontRenderer.getStringWidth("S") / 2,
               value2 + 30 + 5 + 15 - FontManager.fontRenderer.FONT_HEIGHT / 2,
               -1
            );
      }

      Gui.processDouble9((double)value, (double)(value2 + 30 + 5), (double)(value + 30), (double)(value2 + 30 + 5 + 30), -1308622848);
      if (gui7.defaultSetting.is(label2)) {
         FontManager.customFontRenderer20
            .resolveIndex10(
               "A",
               value + 15 - FontManager.customFontRenderer20.resolveIndex4("A") / 2 - 0.5F,
               value2 + 30 + 5 + 15 - FontManager.customFontRenderer20.getHeight() / 2 + 1.5F,
               -1
            );
      } else {
         FontManager.fontRenderer
            .computeIntFromString(
               "A",
               value + 15 - FontManager.fontRenderer.getStringWidth("A") / 2,
               value2 + 30 + 5 + 15 - FontManager.fontRenderer.FONT_HEIGHT / 2,
               -1
            );
      }

      Gui.processDouble9((double)(value + 70), (double)(value2 + 30 + 5), (double)(value + 30 + 70), (double)(value2 + 30 + 5 + 30), -1308622848);
      if (gui7.defaultSetting.is(label2)) {
         FontManager.customFontRenderer20
            .resolveIndex10(
               "D",
               value + 70 + 15 - FontManager.customFontRenderer20.resolveIndex4("D") / 2,
               value2 + 30 + 5 + 15 - FontManager.customFontRenderer20.getHeight() / 2 + 1.5F,
               -1
            );
      } else {
         FontManager.fontRenderer
            .computeIntFromString(
               "D",
               value + 70 + 15 - FontManager.fontRenderer.getStringWidth("D") / 2,
               value2 + 30 + 5 + 15 - FontManager.fontRenderer.FONT_HEIGHT / 2,
               -1
            );
      }

      Gui.processDouble9((double)value, (double)(value2 + 65 + 5), (double)(value + 30 + 70), (double)(value2 + 65 + 5 + 30), -1308622848);
      if (gui7.defaultSetting.is(label2)) {
         FontManager.customFontRenderer20
            .resolveIndex10(
               "SPACE",
               value + 35 + 15 - FontManager.customFontRenderer20.resolveIndex4("SPACE") / 2 - 0.5F,
               value2 + 65 + 5 + 15 - FontManager.customFontRenderer20.getHeight() / 2 + 1.5F,
               -1
            );
      } else {
         FontManager.fontRenderer
            .computeIntFromString(
               "SPACE",
               value + 35 + 15 - FontManager.fontRenderer.getStringWidth("SPACE") / 2,
               value2 + 65 + 5 + 15 - FontManager.fontRenderer.FONT_HEIGHT / 2,
               -1
            );
      }

      GlStateManager.disableAlpha();
      HudRendererMinecraftUtil.renderFlag2(false);
      Gui.processDouble9((double)(value + 35), (double)value2, (double)(value + 35 + 30), (double)(value2 + 30), -1308622848);
      HudRendererMinecraftUtil.renderFlag4(true);
      GlStateManager.enableBlend();
      hudRendererClientHelper5Helper5.renderOverlay2();
      HudRendererMinecraftUtil.renderOverlay2();
      HudRendererMinecraftUtil.renderFlag2(false);
      Gui.processDouble9((double)value, (double)(value2 + 30 + 5), (double)(value + 30), (double)(value2 + 30 + 5 + 30), -1308622848);
      HudRendererMinecraftUtil.renderFlag4(true);
      GlStateManager.enableBlend();
      hudRendererClientHelper5Helper2.renderOverlay2();
      HudRendererMinecraftUtil.renderOverlay2();
      HudRendererMinecraftUtil.renderFlag2(false);
      Gui.processDouble9((double)(value + 35), (double)(value2 + 30 + 5), (double)(value + 35 + 30), (double)(value2 + 30 + 5 + 30), -1308622848);
      HudRendererMinecraftUtil.renderFlag4(true);
      GlStateManager.enableBlend();
      hudRendererClientHelper5Helper.renderOverlay2();
      HudRendererMinecraftUtil.renderOverlay2();
      HudRendererMinecraftUtil.renderFlag2(false);
      Gui.processDouble9((double)(value + 70), (double)(value2 + 30 + 5), (double)(value + 30 + 70), (double)(value2 + 30 + 5 + 30), -1308622848);
      HudRendererMinecraftUtil.renderFlag4(true);
      GlStateManager.enableBlend();
      hudRendererClientHelper5Helper4.renderOverlay2();
      HudRendererMinecraftUtil.renderOverlay2();
      HudRendererMinecraftUtil.renderFlag2(false);
      Gui.processDouble9((double)value, (double)(value2 + 65 + 5), (double)(value + 30 + 70), (double)(value2 + 65 + 5 + 30), -1308622848);
      HudRendererMinecraftUtil.renderFlag4(true);
      GlStateManager.enableBlend();
      hudRendererClientHelper5Helper3.renderOverlay2();
      HudRendererMinecraftUtil.renderOverlay2();
      if (this.mc.currentScreen instanceof GuiChat) {
         HudRendererMinecraftUtil.renderFlag2(false);
         Gui.processDouble9((double)(-5 + value), (double)(-5 + value2), (double)(105 + value), (double)(105 + value2), -1);
         HudRendererMinecraftUtil.renderFlag4(false);
         Gui.processDouble9((double)(-7 + value), (double)(-7 + value2), (double)(107 + value), (double)(107 + value2), -1174405120);
         HudRendererMinecraftUtil.renderOverlay2();
         Gui.processDouble9((double)(-5 + value), (double)(-5 + value2), (double)(105 + value), (double)(105 + value2), 1879048192);
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/leftclick.png"));
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.enableBlend();
         Gui.processDouble10(20 + value, 20 + value2, 0.0, 0.0, 60.0, 60.0, 60.0, 60.0);
      }
   }

   public static final int resolveIndex4(Module module12, int value) {
      
      
      intent.zeroday.module.impl.render.ArrayList list = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.ArrayList.class);
      return list.candySetting.is("Rainbow")
         ? GuiModernRainbowUtil.resolveColor5(value * 50000000L, 1.0F).getRGB()
         : (
            list.candySetting.is("German")
               ? module12.getCount9()
               : (
                  list.candySetting.is("Solid")
                     ? ZeroDayClient.getIndex()
                     : (
                        list.candySetting.is("Chill")
                           ? GuiModernRainbowUtil.resolveColor2(value * 40000000L, 1.0F).getRGB()
                           : (list.candySetting.is("Candy") ? GuiModernRainbowUtil.resolveColor(value * 40000000L, 1.0F).getRGB() : module12.getCount8())
                     )
               )
         );
   }

   public void renderScaledResolution2(ScaledResolution scaledRes3) {
      
      
      
      
      
      
      
      Radar radar = ZeroDayClient.computeObjectFromClass(Radar.class);
      float value = (int)radar.numberSetting.getValue();
      float value2 = (int)radar.numberSetting2.getValue();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/radar background.png"));
      Gui.processDouble10(value - 0.5F, value2 - 0.5F, 0.0, 0.0, 150.0, 150.0, 150.0, 150.0);
      GlStateManager.pushMatrix();
      if (radar.scannerSetting.isEnabled()) {
         GlStateManager.translate(value + 12.5F + 62.0F, value2 + 12.5F + 62.0F, 0.0F);
         GlStateManager.rotate((float)(System.nanoTime() / ((2.0E7) / radar.speedSetting.getValue()) % (360.0)), 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-(value + 12.5F + 62.0F), -(value2 + 12.5F + 62.0F), 0.0F);
         Minecraft.getMinecraft()
            .getTextureManager()
            .bindTexture(new ResourceLocation(radar.redSetting.is("Green") ? "ZeroDay/radar fill.png" : "ZeroDay/red radar fill.png"));
         Gui.processDouble10(value + 12.0F, value2 + 12.0F, 0.0, 0.0, 125.0, 125.0, 125.0, 125.0);
      } else {
         KillAuraChestESP.renderDistance5(
            value + 75.0F - 0.5F,
            value2 + 75.0F - 0.5F,
            62.0F,
            radar.redSetting.is("Green") ? -14193359 : -9502720,
            radar.redSetting.is("Green") ? -14193359 : -9502720
         );
      }

      GlStateManager.popMatrix();
      GlStateManager.pushMatrix();
      HudRendererMinecraftUtil.renderFlag2(false);
      KillAuraChestESP.renderDistance5(value + 75.0F - 0.5F, value2 + 75.0F - 0.5F, 62.0F, -1, -1);
      HudRendererMinecraftUtil.renderFlag4(true);
      GlStateManager.translate(value + 75.0F, value2 + 75.0F, 0.0F);
      GlStateManager.rotate(-this.mc.thePlayer.rotationYaw % 360.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(-(value + 75.0F), -(value2 + 75.0F), 0.0F);
      if (radar.shortSetting.is("Long")) {
         for (EntityPlayer player2 : this.mc.theWorld.playerEntities) {
            if (player2 != this.mc.thePlayer) {
               boolean enabled = false;
               if (!GuiPlayerTabOverlay.fetchList().contains(player2)
                  && (player2.getHealth() != 20.0F || player2.getName().length() != 9 || player2.getTotalArmorValue() != 0 || player2.isInvisible())
                  && player2.getEntityId() != -1337
                  && player2.getEntityId() != -69) {
                  enabled = true;
               }

               if (!enabled) {
                  float amountF = (float)(player2.posX * this.mc.timer.renderPartialTicks + player2.lastTickPosX * (1.0F - this.mc.timer.renderPartialTicks));
                  float amountF2 = (float)(player2.posZ * this.mc.timer.renderPartialTicks + player2.lastTickPosZ * (1.0F - this.mc.timer.renderPartialTicks));
                  float amountF3 = radar.edgeFadeSetting.isActive() ? Math.min(2.0F, Math.max(50.0F / player2.getDistanceToEntity(this.mc.thePlayer), 1.0F)) : 2.0F;
                  int value3 = radar.edgeFadeSetting.isActive() ? Color.HSBtoRGB(0.0F, 0.0F, amountF3 - 1.0F) : -1;
                  this.mc.getRenderManager();
                  this.mc.getRenderManager();
                  double amountD = value;
                  double amountD2 = RenderManager.renderPosX - amountF;
                  double amountD3 = amountD;
                  amountD = amountD3 + amountD2 * 1 + (75.0);
                  double amountD4 = value2;
                  double amountD5 = RenderManager.renderPosZ - amountF2;
                  double amountD6 = amountD4;
                  double amountD7 = amountD;
                  KillAuraChestESP.renderDistance5(amountD7, amountD6 + amountD5 * 1 + (75.0), amountF3, value3, value3);
               }
            }
         }

         HudRendererMinecraftUtil.renderOverlay2();
         GlStateManager.popMatrix();
         KillAuraChestESP.renderDistance5(value + 75.0F - 0.25F, value2 + 75.0F - 0.25F, 2.5F, -1, -1);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (radar.ringsSetting.isEnabled()) {
            Minecraft.getMinecraft()
               .getTextureManager()
               .bindTexture(new ResourceLocation(radar.redSetting.is("Green") ? "ZeroDay/radar rings.png" : "ZeroDay/red radar rings.png"));
            Gui.processDouble10(value + 12.0F, value2 + 12.0F, 0.0, 0.0, 125.0, 125.0, 125.0, 125.0);
         }

         if (this.mc.currentScreen instanceof GuiChat) {
            HudRendererMinecraftUtil.renderFlag2(false);
            Gui.processDouble9(-5.0F + value + 10.0F, -5.0F + value2 + 10.0F, 130.0F + value + 15.0F, 130.0F + value2 + 15.0F, -1);
            HudRendererMinecraftUtil.renderFlag4(false);
            Gui.processDouble9(-7.0F + value + 10.0F, -7.0F + value2 + 10.0F, 132.0F + value + 15.0F, 132.0F + value2 + 15.0F, -1174405120);
            HudRendererMinecraftUtil.renderOverlay2();
            Gui.processDouble9(-5.0F + value + 10.0F, -5.0F + value2 + 10.0F, 130.0F + value + 15.0F, 130.0F + value2 + 15.0F, 1879048192);
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/leftclick.png"));
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.enableBlend();
            Gui.processDouble10(45.0F + value, 45.0F + value2, 0.0, 0.0, 60.0, 60.0, 60.0, 60.0);
         }
      } else {
         for (EntityPlayer player3 : this.mc.theWorld.playerEntities) {
            if (player3 != this.mc.thePlayer) {
               boolean enabled2 = false;
               if (!GuiPlayerTabOverlay.fetchList().contains(player3)
                  && (player3.getHealth() != 20.0F || player3.getName().length() != 9 || player3.getTotalArmorValue() != 0 || player3.isInvisible())
                  && player3.getEntityId() != -1337
                  && player3.getEntityId() != -69) {
                  enabled2 = true;
               }

               if (!enabled2) {
                  float amountF4 = (float)(player3.posX * this.mc.timer.renderPartialTicks + player3.lastTickPosX * (1.0F - this.mc.timer.renderPartialTicks));
                  float amountF5 = (float)(player3.posZ * this.mc.timer.renderPartialTicks + player3.lastTickPosZ * (1.0F - this.mc.timer.renderPartialTicks));
                  float amountF6 = radar.edgeFadeSetting.isActive() ? Math.min(2.0F, Math.max(50.0F / player3.getDistanceToEntity(this.mc.thePlayer), 1.0F)) : 2.0F;
                  int value4 = radar.edgeFadeSetting.isActive() ? Color.HSBtoRGB(0.0F, 0.0F, amountF6 - 1.0F) : -1;
                  this.mc.getRenderManager();
                  this.mc.getRenderManager();
                  double amountD8 = value;
                  double amountD9 = RenderManager.renderPosX - amountF4;
                  double amountD10 = amountD8;
                  amountD8 = amountD10 + amountD9 * 2 + (75.0);
                  double amountD11 = value2;
                  double amountD12 = RenderManager.renderPosZ - amountF5;
                  double amountD13 = amountD11;
                  double amountD14 = amountD8;
                  KillAuraChestESP.renderDistance5(amountD14, amountD13 + amountD12 * 2 + (75.0), amountF6, value4, value4);
               }
            }
         }

         HudRendererMinecraftUtil.renderOverlay2();
         GlStateManager.popMatrix();
         KillAuraChestESP.renderDistance5(value + 75.0F - 0.25F, value2 + 75.0F - 0.25F, 2.5F, -1, -1);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (radar.ringsSetting.isEnabled()) {
            Minecraft.getMinecraft()
               .getTextureManager()
               .bindTexture(new ResourceLocation(radar.redSetting.is("Green") ? "ZeroDay/radar rings.png" : "ZeroDay/red radar rings.png"));
            Gui.processDouble10(value + 12.0F, value2 + 12.0F, 0.0, 0.0, 125.0, 125.0, 125.0, 125.0);
         }

         if (this.mc.currentScreen instanceof GuiChat) {
            HudRendererMinecraftUtil.renderFlag2(false);
            Gui.processDouble9(-5.0F + value + 10.0F, -5.0F + value2 + 10.0F, 130.0F + value + 15.0F, 130.0F + value2 + 15.0F, -1);
            HudRendererMinecraftUtil.renderFlag4(false);
            Gui.processDouble9(-7.0F + value + 10.0F, -7.0F + value2 + 10.0F, 132.0F + value + 15.0F, 132.0F + value2 + 15.0F, -1174405120);
            HudRendererMinecraftUtil.renderOverlay2();
            Gui.processDouble9(-5.0F + value + 10.0F, -5.0F + value2 + 10.0F, 130.0F + value + 15.0F, 130.0F + value2 + 15.0F, 1879048192);
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/leftclick.png"));
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.enableBlend();
            Gui.processDouble10(45.0F + value, 45.0F + value2, 0.0, 0.0, 60.0, 60.0, 60.0, 60.0);
         }
      }
   }

   public void renderScaledResolution3(ScaledResolution scaledRes4) {
      
      
      
      
      
      
      
      
      
      
      if (this.mc.currentScreen instanceof GuiChat) {
         HudRendererMinecraftUtil.renderFlag2(false);
         Gui.processDouble9(
            (double)(offsetPx20 + (hudRendererGuiWidget.getIndex() - 150)),
            (double)(offsetPx23
               + hudRendererGuiWidget.getIndex2()
               - (FontManager.customFontRenderer20.getHeight() + 2)
               - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
               - 14),
            (double)(offsetPx20 + hudRendererGuiWidget.getIndex()),
            (double)(offsetPx23 + hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12),
            -1
         );
         HudRendererMinecraftUtil.renderFlag4(false);
         Gui.processDouble9(
            (double)(offsetPx20 + (hudRendererGuiWidget.getIndex() - 150) - 2),
            (double)(offsetPx23
               + hudRendererGuiWidget.getIndex2()
               - (FontManager.customFontRenderer20.getHeight() + 2)
               - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
               - 14
               - 2),
            (double)(offsetPx20 + hudRendererGuiWidget.getIndex() + 2),
            (double)(offsetPx23 + hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12 + 2),
            -1174405120
         );
         HudRendererMinecraftUtil.renderOverlay2();
         Gui.processDouble9(
            (double)(offsetPx20 + (hudRendererGuiWidget.getIndex() - 150)),
            (double)(offsetPx23
               + hudRendererGuiWidget.getIndex2()
               - (FontManager.customFontRenderer20.getHeight() + 2)
               - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
               - 14),
            (double)(offsetPx20 + hudRendererGuiWidget.getIndex()),
            (double)(offsetPx23 + hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12),
            1879048192
         );
      }

      intent.zeroday.module.impl.render.Gui gui8 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      if (gui8.defaultSetting.is(label2)) {
         byte byteData = 1;
         int value = scaledRes4.getScaledHeight() - (FontManager.customFontRenderer20.getHeight() + 2) - 26 + offsetPx23;

         for (Object target : this.mc.thePlayer.getActivePotionEffects()) {
            PotionEffect potionEffect = (PotionEffect)target;
            Potion potion2 = Potion.potionTypes[potionEffect.getPotionID()];
            String str = "";
            switch (potionEffect.getAmplifier()) {
               case 1:
                  str = " II";
                  break;
               case 2:
                  str = " III";
                  break;
               case 3:
                  str = " IV";
            }

            String str2 = String.valueOf(I18n.format(potion2.getName())) + str + "\u00a7f " + Potion.getDurationString(potionEffect);
            float amountF = scaledRes4.getScaledWidth()
               - (
                  Math.abs(offsetPx20) > scaledRes4.getScaledWidth() / 2
                     ? 150
                     : FontManager.customFontRenderer20.resolveIndex4(str2) + 3
               )
               + offsetPx20;
            FontManager.customFontRenderer20
               .resolveIndex9(str2, amountF - (Draw3DPlayer.activeState ? 45 : 0), value + 1, ZeroDayClient.transformIndex(byteData));
            value -= FontManager.customFontRenderer20.getHeight() + 5;
            byteData += 5;
         }
      } else {
         int value2 = scaledRes4.getScaledHeight() - (FontManager.fontRenderer.FONT_HEIGHT + 2) - 26 + offsetPx23;
         byte byteData2 = 1;

         for (Object target2 : this.mc.thePlayer.getActivePotionEffects()) {
            PotionEffect potionEffect2 = (PotionEffect)target2;
            Potion potion3 = Potion.potionTypes[potionEffect2.getPotionID()];
            String str3 = "";
            switch (potionEffect2.getAmplifier()) {
               case 1:
                  str3 = " II";
                  break;
               case 2:
                  str3 = " III";
                  break;
               case 3:
                  str3 = " IV";
            }

            String str4 = String.valueOf(I18n.format(potion3.getName())) + str3 + "\u00a7f " + Potion.getDurationString(potionEffect2);
            float amountF2 = scaledRes4.getScaledWidth() - (FontManager.fontRenderer.getStringWidth(str4) * 1.5F + 3.0F) + offsetPx20;
            GL11.glPushMatrix();
            GlStateManager.translate(amountF2, value2 + 1, 0.0F);
            GL11.glScalef(1.5F, 1.5F, 1.0F);
            GlStateManager.translate(-amountF2, -(value2 + 1), 0.0F);
            FontManager.fontRenderer
               .drawStringWithShadow(str4, amountF2 - (Draw3DPlayer.activeState ? 30 : 0), value2 + 1, ZeroDayClient.transformIndex(byteData2));
            GL11.glPopMatrix();
            value2 -= FontManager.fontRenderer.FONT_HEIGHT + 5;
            byteData2 += 5;
         }
      }
   }

   public float resolveAngle(int value) {
      
      return ((Speed)ZeroDayClient.resolveModule("Speed")).resolveAngle(-this.mc.thePlayer.rotationYaw / 2.0F, -90 + value, 90 + value) * 2.0F;
   }

   public static final void onPacket(EventPacket eventPacket) {
      if (eventPacket.getPacket() instanceof S03PacketTimeUpdate) {
         entries.add(Math.max(1000L, hudRendererHelperUtil.getTime()));
         long timestampMs = 0L;
         if (entries.size() > 5) {
            entries.remove(0);
         }

         for (long timestampMs2 : entries) {
            timestampMs += timestampMs2;
         }

         long timestampMs3 = timestampMs / entries.size();
         packet = (20.0) / timestampMs3 * (1000.0);
         hudRendererHelperUtil.updateState();
      }
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      intent.zeroday.module.impl.render.Gui gui9 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      this.animationTimer2.interpolate(GuiChat.staticFlag ? 1 : 0, 1.5F);
      if (Keystrokes.activeState) {
         hudRendererClientHelper5Helper5.renderOverlay();
         hudRendererClientHelper5Helper2.renderOverlay();
         hudRendererClientHelper5Helper.renderOverlay();
         hudRendererClientHelper5Helper4.renderOverlay();
         hudRendererClientHelper5Helper3.renderOverlay();
      }

      GuiChat.animationTimer.interpolate(this.mc.currentScreen instanceof GuiChat ? 1 : 0, 2.0F);
      if (gui9.astolfodaySetting.is("Jello")) {
         Color color4 = GuiModernRainbowUtil.transformColor(new Color(this.offsetPx2), new Color(this.offsetPx3));
         Color color5 = GuiModernRainbowUtil.transformColor(new Color(this.offsetPx19), new Color(this.offsetPx22));
         this.animationTimer4.interpolate(color4.getRed() / 255.0F, 5.0F);
         this.animationTimer6.interpolate(color4.getGreen() / 255.0F, 5.0F);
         this.animationTimer8.interpolate(color4.getBlue() / 255.0F, 5.0F);
         this.animationTimer.interpolate(color5.getRed() / 255.0F, 5.0F);
         this.animationTimer5.interpolate(color5.getGreen() / 255.0F, 5.0F);
         this.animationTimer3.interpolate(color5.getBlue() / 255.0F, 5.0F);
      }

      for (Module module13 : ZeroDayClient.getModules()) {
         module13.animationTimer2.interpolate(module13.isEnabled() ? 1 : 0, 2.0F);
      }
   }

   public void renderIndex3(int value, int value2) {
      
      
      
      
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui10 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      boolean enabled = gui10.defaultSetting.is(label2);
      float amountF = !gui10.oldImageSetting.is("Image") && !gui10.oldImageSetting.is("Old Image") ? 11.5F : 30.5F;
      GlStateManager.enableBlend();
      GlStateManager.disableAlpha();
      this.handleString("ZeroDay/theme-assets/Jello/TabGuiShadow.png", 0.5F, 33.5F + amountF, 84.0F, 117.0F, 1.0F);
      HudRendererMinecraftUtil.renderFlag2(false);
      processDouble9(5.0, 38.0F + amountF, 80.0, 146.0F + amountF, -1);
      int offsetPx = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx();
      if (ZeroDayClient.hudRendererCategoryHelper.lookupMap5.get(offsetPx)) {
         ArrayList list = ZeroDayClient.resolveArrayList(Category.values()[offsetPx]);
         processDouble9(85.0, 38.0F + amountF, 170.0, 38 + 15 * list.size() + 2.5F + amountF, -1);
      }

      HudRendererMinecraftUtil.renderFlag4(true);
      EntityRendererExt.renderAngle2(0.0F, 0.0F, 100.0F, 100.0F, Minecraft.getDebugFPS() < 200 ? 15 : (Minecraft.getDebugFPS() < 400 ? 20 : 30), 1.0F, 0.0F);
      HudRendererMinecraftUtil.renderOverlay2();
      GlStateManager.disableAlpha();
      GlStateManager.enableBlend();
      this.handleString("ZeroDay/theme-assets/Jello/SelectedRectangle.png", 5.0F, 38.0F + animationTimer7.getOutput() + amountF, 75.0F, 17.0F, 1.0F);
      int value3 = 0;
      Category[] categoryArr3;
      int length = (categoryArr3 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category3 = categoryArr3[idx];
         if (category3 != Category.DEVELOP) {
            HudRendererMinecraftHelper.renderString7(
               category3.getNameText(),
               11.0F + entries2.get(value3).getOutput(),
               43.5F + value3 * 15 + amountF,
               -1,
               FontManager.customFontRenderer5,
               enabled
            );
            value3++;
         }
      }

      value3 = 0;
      offsetPx = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx();
      if (ZeroDayClient.hudRendererCategoryHelper.lookupMap5.get(offsetPx)) {
         ArrayList list2 = ZeroDayClient.resolveArrayList(Category.values()[offsetPx]);
         GlStateManager.enableBlend();
         GlStateManager.disableAlpha();
         int value4 = 0;
         length = 0;

         for (Module module14 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list2)) {
            if (HudRendererMinecraftHelper.resolveIndex(module14.getName(), FontManager.customFontRenderer5, enabled) > value4) {
               value4 = HudRendererMinecraftHelper.resolveIndex(module14.getName(), FontManager.customFontRenderer5, enabled);
            }

            if (length == 0) {
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/theme-assets/Jello/TabGuiWideShadow.png"));
               Gui.processDouble10(80.5, 33.5F + amountF, 0.0, 0.0, 94.0, 20.0, 94.0, 86.0);
            } else if (length == list2.size() - 1) {
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/theme-assets/Jello/TabGuiWideShadow.png"));
               Gui.processDouble10(
                  80.5, 33.5F + 15 * length + 5.0F + amountF, 0.0, 64.5, 94.0, 20.0, 94.0, 86.0
               );
            } else {
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/theme-assets/Jello/TabGuiWideShadow.png"));
               Gui.processDouble10(80.5, 33.5F + 15 * length + 5.0F + amountF, 0.0, 30.0, 94.0, 15.0, 94.0, 86.0);
            }

            length++;
         }

         int value5 = ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]);
         this.handleString("ZeroDay/theme-assets/Jello/SelectedRectangle.png", 85.0F, 38 + value5 * 15 + amountF, 85.0F, 17.0F, 1.0F);

         for (Module module15 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list2)) {
            HudRendererMinecraftHelper.renderString7(
               module15.getName(),
               90.5F,
               43.5F + value3 * 15 + amountF,
               -1,
               module15.isEnabled() ? FontManager.customFontRenderer16 : FontManager.customFontRenderer5,
               enabled
            );
            value3++;
         }
      }
   }

   public void renderScaledResolution4(ScaledResolution scaledRes5) {
      
      
      
      
      
      
      
      
      
      
      
      GlStateManager.disableAlpha();
      GlStateManager.enableBlend();
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/shadow.png"));
      Gui.processDouble10(
         scaledRes5.getScaledWidth() / 2 - (183.25), (-12.5), 0.0, 0.0, 366.5, 79.5, 366.5, 79.5
      );
      FontManager.customFontRenderer15
         .resolveIndex10(
            "" + (int)((Speed)ZeroDayClient.resolveModule("Speed")).resolveAngle(-this.mc.thePlayer.rotationYaw + 180.0F, 0.0, 360.0),
            scaledRes5.getScaledWidth() / 2
               - FontManager.customFontRenderer15
                     .resolveIndex4(
                        "" + (int)((Speed)ZeroDayClient.resolveModule("Speed")).resolveAngle(-this.mc.thePlayer.rotationYaw + 180.0F, 0.0, 360.0)
                     )
                  / 2
               - 1,
            5.0F,
            -1
         );
      Gui.processDouble9(scaledRes5.getScaledWidth() / 2 - 0.75F, 12.0, scaledRes5.getScaledWidth() / 2 + 0.75F, 18.5, -1);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer
         .resolveIndex10(
            "W",
            0.0F + this.resolveAngle(-45) + 90.0F + scaledRes5.getScaledWidth() / 2 - FontManager.customFontRenderer.resolveIndex4("W") / 2,
            22.0F,
            this.resolveIndex5(45.0F, 0.0F)
         );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (scaledRes5.getScaledWidth() / 2
            - (0.0F + this.resolveAngle(-90) + 180.0F + scaledRes5.getScaledWidth() / 2 - FontManager.customFontRenderer.resolveIndex4("N") / 2)
         < 0.0F) {
         FontManager.customFontRenderer
            .resolveIndex10(
               "N",
               0.0F + this.resolveAngle(-90) + 180.0F + scaledRes5.getScaledWidth() / 2 - FontManager.customFontRenderer.resolveIndex4("N") / 2,
               22.0F,
               this.resolveIndex2("-90")
            );
      } else {
         FontManager.customFontRenderer
            .resolveIndex10(
               "N",
               0.0F + this.resolveAngle(-90) + 180.0F + scaledRes5.getScaledWidth() / 2 - FontManager.customFontRenderer.resolveIndex4("N") / 2,
               22.0F,
               this.resolveIndex2("90")
            );
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer
         .resolveIndex10(
            "E",
            0.0F + this.resolveAngle(-135) + 270.0F + scaledRes5.getScaledWidth() / 2 - FontManager.customFontRenderer.resolveIndex4("E") / 2,
            22.0F,
            this.resolveIndex5(-45.0F, 0.0F)
         );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (scaledRes5.getScaledWidth() / 2
            - (
               0.0F
                  + this.resolveAngle(-180)
                  + 360.0F
                  + scaledRes5.getScaledWidth() / 2
                  - FontManager.customFontRenderer.resolveIndex4("S") / 2
            )
         < 0.0F) {
         FontManager.customFontRenderer
            .resolveIndex10(
               "S",
               0.0F
                  + this.resolveAngle(-180)
                  + 360.0F
                  + scaledRes5.getScaledWidth() / 2
                  - FontManager.customFontRenderer.resolveIndex4("S") / 2,
               22.0F,
               this.resolveIndex2("0")
            );
      } else {
         FontManager.customFontRenderer
            .resolveIndex10(
               "S",
               0.0F
                  + this.resolveAngle(-180)
                  + 360.0F
                  + scaledRes5.getScaledWidth() / 2
                  - FontManager.customFontRenderer.resolveIndex4("S") / 2,
               22.0F,
               this.resolveIndex2("-0")
            );
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer2
         .resolveIndex10(
            "SW",
            0.0F
               + this.resolveAngle(-23)
               + 90.0F
               - 45.0F
               + scaledRes5.getScaledWidth() / 2
               - FontManager.customFontRenderer2.resolveIndex4("SW") / 2,
            22 + FontManager.customFontRenderer2.getHeight() / 2 - 3,
            this.resolveIndex5(22.0F, 45.0F)
         );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer2
         .resolveIndex10(
            "NW",
            0.0F
               + this.resolveAngle(-68)
               + 180.0F
               - 45.0F
               + scaledRes5.getScaledWidth() / 2
               - FontManager.customFontRenderer2.resolveIndex4("NW") / 2,
            22 + FontManager.customFontRenderer2.getHeight() / 2 - 3,
            this.resolveIndex5(67.0F, -45.0F)
         );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer2
         .resolveIndex10(
            "NE",
            0.0F
               + this.resolveAngle(-113)
               + 270.0F
               - 45.0F
               + scaledRes5.getScaledWidth() / 2
               - FontManager.customFontRenderer2.resolveIndex4("NE") / 2,
            22 + FontManager.customFontRenderer2.getHeight() / 2 - 3,
            this.resolveIndex5(-67.0F, 45.0F)
         );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer2
         .resolveIndex10(
            "SE",
            0.0F
               + this.resolveAngle(-158)
               + 360.0F
               - 45.0F
               + scaledRes5.getScaledWidth() / 2
               - FontManager.customFontRenderer2.resolveIndex4("SE") / 2,
            22 + FontManager.customFontRenderer2.getHeight() / 2 - 3,
            this.resolveIndex5(-22.0F, -45.0F)
         );
   }

   public void renderScaledResolution5(ScaledResolution scaledRes6, int posX, int posY, int posZ) {
      
      
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui11 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      boolean enabled = gui11.defaultSetting.is(label2);
      if (ZeroDayClient.hotbar.zeroDaySetting.is("German")) {
         processDouble9(
            0.0,
            scaledRes6.getScaledHeight() - this.mc.fontRendererObj.FONT_HEIGHT - 18 - this.animationTimer2.getOutput() * 5.0F + 5.0F,
            enabled
               ? FontManager.customFontRenderer15.resolveIndex4("X: \u00a7f" + posX + " \u00a7rY: \u00a7f" + posY + " \u00a7rZ: \u00a7f" + posZ + 6)
               : this.mc.fontRendererObj.getStringWidth("X: \u00a7f" + posX + " \u00a7rY: \u00a7f" + posY + " \u00a7rZ: \u00a7f" + posZ + 6),
            scaledRes6.getScaledHeight() - this.mc.fontRendererObj.FONT_HEIGHT - 13,
            -1879048192
         );
      }

      if (enabled) {
         FontManager.customFontRenderer15
            .resolveIndex9(
               "X: \u00a7f" + posX + " \u00a7rY: \u00a7f" + posY + " \u00a7rZ: \u00a7f" + posZ,
               3.0F,
               scaledRes6.getScaledHeight() - this.mc.fontRendererObj.FONT_HEIGHT - 11 - this.animationTimer2.getOutput() * 5.0F,
               ZeroDayClient.getIndex()
            );
      } else {
         this.mc
            .fontRendererObj
            .drawStringWithShadow(
               "X: \u00a7f" + posX + " \u00a7rY: \u00a7f" + posY + " \u00a7rZ: \u00a7f" + posZ,
               3.0F,
               scaledRes6.getScaledHeight() - this.mc.fontRendererObj.FONT_HEIGHT - 11 - this.animationTimer2.getOutput() * 5.0F,
               ZeroDayClient.getIndex()
            );
      }
   }

   public void renderScaledResolution6(ScaledResolution scaledRes7) {
      
      
      
      Gui.processInt14(0, 0, scaledRes7.getScaledWidth(), scaledRes7.getScaledHeight(), -16777216);
      GL11.glPushMatrix();
      GL11.glScalef(6.0F, 6.0F, 1.0F);
      FontManager.fontRenderer
         .drawStringWithShadow(
            "xDY Zll".replace("BU", "xD").replace("xD", "BU").replace("ERODAY", "ll").replace("ll", "ERODAY"),
            scaledRes7.getScaledWidth() / 30,
            scaledRes7.getScaledHeight() / 17,
            -28672
         );
      GL11.glScalef(1.0F, 1.0F, 1.0F);
      GL11.glPopMatrix();
      GL11.glPushMatrix();
      GL11.glScalef(2.5F, 2.5F, 1.0F);
      FontManager.fontRenderer
         .drawStringWithShadow(
            "CRBDED OIRSION".replace("VE", "OI").replace("OI", "VE").replace("ACK", "BD").replace("BD", "ACK"),
            scaledRes7.getScaledWidth() / 10,
            scaledRes7.getScaledHeight() / 4.6F,
            16777215
         );
      GL11.glScalef(1.0F, 1.0F, 1.0F);
      GL11.glPopMatrix();
   }

   public void renderIndex4(int value, int value2) {
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui12 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      boolean enabled = gui12.defaultSetting.is(label2);
      float amountF = !gui12.oldImageSetting.is("Image") && !gui12.oldImageSetting.is("Old Image") ? 0.0F : 30.5F;
      processFloat6((float)0.0F, (float)(39.0F + amountF), (float)57.0F, (float)76.5F, -1728053248);
      int value3 = 0;
      Category[] categoryArr4;
      int length = (categoryArr4 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category4 = categoryArr4[idx];
         if (category4 != Category.DEVELOP) {
            boolean condition = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == value3;
            if (condition) {
               processFloat6((float)0.0F, (float)(35.0F + value3 * 11.0F + 4.0F + amountF), (float)57.0F, (float)10.5F, ZeroDayClient.getIndex());
            }

            String nameText = category4.getNameText();
            String str;
            float amountF2;
            if (condition) {
               str = nameText;
               amountF2 = 5.5F;
            } else {
               str = nameText;
               amountF2 = 0.0F;
            }

            HudRendererMinecraftHelper.renderString7(
               str, amountF2 + 2.5F + 0.5F, 37.5F + value3 * 11 + 4.0F + amountF, -16777216, FontManager.customFontRenderer32, enabled
            );
            String nameText2 = category4.getNameText();
            if (condition) {
               str = nameText2;
               amountF2 = 5.5F;
            } else {
               str = nameText2;
               amountF2 = 0.0F;
            }

            HudRendererMinecraftHelper.renderString7(
               str, amountF2 + 2.5F, 37.0F + value3 * 11 + 4.0F + amountF, -1, FontManager.customFontRenderer32, enabled
            );
            value3++;
         }
      }

      value3 = 0;
      int offsetPx = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx();
      if (ZeroDayClient.hudRendererCategoryHelper.lookupMap5.get(offsetPx)) {
         ArrayList list = ZeroDayClient.resolveArrayList(Category.values()[offsetPx]);
         length = 0;
         int value4 = 0;

         for (Module module16 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            if (HudRendererMinecraftHelper.resolveIndex(module16.getName(), FontManager.customFontRenderer32, enabled) > length) {
               length = HudRendererMinecraftHelper.resolveIndex(module16.getName(), FontManager.customFontRenderer32, enabled);
            }

            value4++;
         }

         processFloat6((float)60.0F, (float)(39.0F + amountF), (float)(length + 9 + 5.5F), (float)(value4 * 11 - 0.5F), -1728053248);
         int value5 = ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[offsetPx]);

         for (Module module17 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            boolean condition2 = value5 == value3;
            if (condition2) {
               processFloat6(
                  (float)60.0F, (float)(39.0F + value3 * 11.0F + amountF), (float)(length + 9 + 5.5F), (float)10.5F, ZeroDayClient.getIndex()
               );
            }

            String name = module17.getName();
            String str2;
            float amountF3;
            if (condition2) {
               str2 = name;
               amountF3 = 5.5F;
            } else {
               str2 = name;
               amountF3 = 0.0F;
            }

            HudRendererMinecraftHelper.renderString7(
               str2, amountF3 + 5.0F + 54.0F + 2.5F + 0.5F, 37.5F + value3 * 11 + 4.0F + amountF, -16777216, FontManager.customFontRenderer32, enabled
            );
            String name2 = module17.getName();
            if (condition2) {
               str2 = name2;
               amountF3 = 5.5F;
            } else {
               str2 = name2;
               amountF3 = 0.0F;
            }

            HudRendererMinecraftHelper.renderString7(
               str2,
               amountF3 + 5.0F + 54.0F + 2.5F,
               37.0F + value3 * 11 + 4.0F + amountF,
               module17.isEnabled() ? -1 : -3355444,
               FontManager.customFontRenderer32,
               enabled
            );
            value3++;
         }
      }
   }

   public void renderIndex5(int value, int value2) {
      
      
      
      
      
      intent.zeroday.module.impl.render.Gui gui13 = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);
      boolean enabled = gui13.defaultSetting.is(label2);
      float amountF = !gui13.oldImageSetting.is("Image") && !gui13.oldImageSetting.is("Old Image") ? 0.0F : 30.5F;
      int value3 = timerUtil3.getRelativeElapsedMs() > 2000L ? Math.min(70, (int)timerUtil3.getRelativeElapsedMs() - 2000) : 0;
      int value4 = 0;
      int value5 = 0;
      Category[] categoryArr5;
      int length = (categoryArr5 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category5 = categoryArr5[idx];
         if (category5 != Category.DEVELOP) {
            if (HudRendererMinecraftHelper.resolveIndex(category5.getNameText(), FontManager.customFontRenderer29, enabled) > value4) {
               value4 = HudRendererMinecraftHelper.resolveIndex(category5.getNameText(), FontManager.customFontRenderer29, enabled);
            }

            value5++;
         }
      }

      processFloat6(1.5F, 39.0F + amountF, value4 + 9, value5 * 11.26F - 0.5F, 160 - value3 << 24);
      processFloat6(
         2.0F,
         39.5F + ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() * 11.26F + amountF,
         value4 + 8,
         10.0F,
         224 - value3 << 24 | ZeroDayClient.getIndex() & 16777215
      );
      int value6 = 0;
      Category[] categoryArr6;
      int length2 = (categoryArr6 = Category.values()).length;

      for (int idx2 = 0; idx2 < length2; idx2++) {
         Category category6 = categoryArr6[idx2];
         if (category6 != Category.DEVELOP) {
            boolean condition = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx() == value6;
            HudRendererMinecraftHelper.renderString(
               category6.getNameText(),
               (condition ? 2 : 0) + 4.5F,
               37.0F + value6 * 11.26F + 5.0F + amountF,
               255 - value3 << 24 | 16777215,
               FontManager.customFontRenderer29,
               enabled
            );
            value6++;
         }
      }

      value6 = 0;
      int value7 = value4;
      length = ZeroDayClient.hudRendererCategoryHelper.getOffsetPx();
      if (ZeroDayClient.hudRendererCategoryHelper.lookupMap5.get(length)) {
         ArrayList list = ZeroDayClient.resolveArrayList(Category.values()[length]);
         value4 = 0;
         value5 = 0;

         for (Module module18 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            if (HudRendererMinecraftHelper.resolveIndex(module18.getName(), FontManager.customFontRenderer29, enabled) > value4) {
               value4 = HudRendererMinecraftHelper.resolveIndex(module18.getName(), FontManager.customFontRenderer29, enabled);
            }

            value5++;
         }

         processFloat6(1.5F + value7 + 9.0F + 2.5F, 39.0F + amountF, value4 + 9, value5 * 11.26F - 0.5F, 160 - value3 << 24);
         int value8 = ZeroDayClient.hudRendererCategoryHelper.resolveIndex(Category.values()[length]);

         for (Module module19 : (java.lang.Iterable<intent.zeroday.module.Module>) (java.lang.Iterable<?>) (list)) {
            boolean condition2 = value8 == value6;
            if (condition2) {
               processFloat6(
                  1.5F + value7 + 9.0F + 3.0F, 39.5F + value6 * 11.26F + amountF, value4 + 8, 10.0F, 224 - value3 << 24 | ZeroDayClient.getIndex() & 16777215
               );
            }

            HudRendererMinecraftHelper.renderString(
               module19.getName(),
               3 + (condition2 ? 2 : 0) + 1.5F + value7 + 9.0F + 2.5F,
               37.0F + value6 * 11.26F + 5.0F + amountF,
               module19.isEnabled() ? 255 - value3 << 24 | 16777215 : 255 - value3 << 24 | 12566463,
               FontManager.customFontRenderer29,
               enabled
            );
            value6++;
         }
      }
   }

   public Boolean resolveBoolean(int value) {
      return value == -1 ? this.mc.thePlayer.inventory.getCurrentItem() != null : this.mc.thePlayer.inventory.armorItemInSlot(value) != null;
   }

   public void renderOverlay4() {
      
      
      ScaledResolution scaledRes8 = new ScaledResolution(Minecraft.getMinecraft());
      ZeroDayClient.hotbar.armorXSetting.setCoordVal(scaledRes8.getScaledWidth() - hudRendererGuiWidget.getIndex() / 2 - 90);
      ZeroDayClient.hotbar.armorXSetting.setCoordVal2(-scaledRes8.getScaledWidth() + hudRendererGuiWidget.getIndex() / 2 - 9);
      ZeroDayClient.hotbar.armorXSetting.setValue(ZeroDayClient.hotbar.armorXSetting.getValue());
      ZeroDayClient.hotbar.armorYSetting.setCoordVal(scaledRes8.getScaledHeight() - hudRendererGuiWidget.getIndex2() + 38);
      ZeroDayClient.hotbar.armorYSetting.setCoordVal2(-hudRendererGuiWidget.getIndex2() + 56);
      ZeroDayClient.hotbar.armorYSetting.setValue(ZeroDayClient.hotbar.armorYSetting.getValue());
      float value = (float)ZeroDayClient.hotbar.armorXSetting.getValue();
      float value2 = (float)ZeroDayClient.hotbar.armorYSetting.getValue();
      if (this.resolveBoolean(2)) {
         ItemStack stack3 = this.mc.thePlayer.inventory.armorItemInSlot(2);
         hudRendererGuiWidget.renderItemStack2(
            stack3, hudRendererGuiWidget.getIndex() / 2 + 25 + value, hudRendererGuiWidget.getIndex2() - 56 + value2
         );
      }

      if (this.resolveBoolean(3)) {
         ItemStack stack4 = this.mc.thePlayer.inventory.armorItemInSlot(3);
         hudRendererGuiWidget.renderItemStack2(
            stack4, hudRendererGuiWidget.getIndex() / 2 + 9 + value, hudRendererGuiWidget.getIndex2() - 56 + value2
         );
      }

      if (this.resolveBoolean(0)) {
         ItemStack stack5 = this.mc.thePlayer.inventory.armorItemInSlot(0);
         hudRendererGuiWidget.renderItemStack2(
            stack5, hudRendererGuiWidget.getIndex() / 2 + 57 + value, hudRendererGuiWidget.getIndex2() - 56 + value2
         );
      }

      if (this.resolveBoolean(1)) {
         ItemStack stack6 = this.mc.thePlayer.inventory.armorItemInSlot(1);
         hudRendererGuiWidget.renderItemStack2(
            stack6, hudRendererGuiWidget.getIndex() / 2 + 41 + value, hudRendererGuiWidget.getIndex2() - 56 + value2
         );
      }

      ItemStack stack7 = this.mc.thePlayer.getHeldItem();
      hudRendererGuiWidget.renderItemStack2(
         stack7, hudRendererGuiWidget.getIndex() / 2 + 73 + value, hudRendererGuiWidget.getIndex2() - 56 + value2
      );
   }

   public int resolveIndex5(float amountF, float amountF2) {
      
      
      float amountF3 = this.resolveAngle((int)amountF + (int)amountF2);
      int minVal = (int)Math.min(
         255.0F,
         Math.max(
            1.0F,
            Math.abs(
                  -255.0F
                     + (!String.valueOf(amountF).contains("-") ? (amountF3 + amountF * 2.0F) / 2.0F / 90.0F * 255.0F : -((amountF3 + amountF * 2.0F) / 2.0F / 90.0F * 255.0F))
               )
               + 4.0F
         )
      );
      if (minVal == 32) {
         minVal = 31;
      }

      if (minVal == 66) {
         minVal = 65;
      }

      if (minVal == 67) {
         minVal = 66;
      }

      if (minVal == 35) {
         minVal = 34;
      }

      return new Color(255, 255, 255, minVal).getRGB();
   }

   public void renderItemStack3(ItemStack stack8, int value, int value2) {
      
      
      
      
      RenderHelper.enableGUIStandardItemLighting();
      this.mc.getRenderItem().processItemStack(stack8, value, value2);
      this.mc.getRenderItem().processFontRenderer2(this.mc.fontRendererObj, stack8, value, value2, "");
      this.mc.getRenderItem().processFontRenderer3(this.mc.fontRendererObj, stack8, value, value2);
      GlStateManager.disableLighting();
   }

   public void onClientTick(EventClientTick eventClientTick) {
      if (Keystrokes.activeState) {
         Keystrokes keystrokes2 = ZeroDayClient.computeObjectFromClass(Keystrokes.class);
         int value = (int)keystrokes2.keystrokesSetting.getValue();
         int value2 = (int)keystrokes2.numberSetting.getValue();
         if (eventClientTick.getTickCount() == this.mc.gameSettings.keyBindForward.getKeyCode()) {
            hudRendererClientHelper5Helper5.handleDistance(value + 35 + 15, value2 + 15, 40.0, 6.0);
         }

         if (eventClientTick.getTickCount() == this.mc.gameSettings.keyBindLeft.getKeyCode()) {
            hudRendererClientHelper5Helper2.handleDistance(value + 15, value2 + 30 + 5 + 15, 40.0, 6.0);
         }

         if (eventClientTick.getTickCount() == this.mc.gameSettings.keyBindBack.getKeyCode()) {
            hudRendererClientHelper5Helper.handleDistance(value + 35 + 15, value2 + 30 + 5 + 15, 40.0, 6.0);
         }

         if (eventClientTick.getTickCount() == this.mc.gameSettings.keyBindRight.getKeyCode()) {
            hudRendererClientHelper5Helper4.handleDistance(value + 70 + 15, value2 + 30 + 5 + 15, 40.0, 6.0);
         }

         if (eventClientTick.getTickCount() == this.mc.gameSettings.keyBindJump.getKeyCode()) {
            hudRendererClientHelper5Helper3.handleDistance(value + 35 + 15, value2 + 65 + 5 + 15, 80.0, 6.0);
         }
      }
   }
}
