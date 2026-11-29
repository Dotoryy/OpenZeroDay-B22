package intent.zeroday.ui.component;
import intent.zeroday.util.CustomHelper;
import intent.zeroday.util.GuiFeaturesHelperUtil;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.font.FontManager;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public final class GuiZeroCustomUtil {
   public static List<CustomHelper> entries = new CopyOnWriteArrayList<>();
   public static Minecraft minecraft = Minecraft.getMinecraft();

   public static final void updateGuiScreen(GuiScreen guiScreen) {
      ArrayList list = new ArrayList();
      float amountF = 0.0F;

      for (CustomHelper customHelper : entries) {
         boolean condition = customHelper.entries == null || customHelper.entries.isEmpty();
         boolean enabled = !condition;
         boolean condition2 = enabled
               && minecraft.currentScreen != null
               && customHelper.entries.contains(minecraft.currentScreen.getClass())
            || condition;
         boolean condition3 = condition && guiScreen == null || enabled && condition2 && guiScreen != null && customHelper.entries.contains(guiScreen.getClass());
         if (condition3) {
            if (customHelper.isActive() && customHelper.animationTimer2.getOutput() >= 1.95) {
               list.add(customHelper);
            }

            customHelper.animationTimer.interpolate(amountF, 2.0F);
            customHelper.animationTimer2.interpolate(customHelper.isActive() ? 2 : 1, 2.0F);
            amountF += customHelper.customField2 >= 2 ? 4.5F : 3.5F;
         }
      }

      entries.removeAll(list);
   }

   public static final void handleString(String str, String str2, long timestampMs, GuiZeroModeType guiZeroModeType2, Class... classValArr) {
      
      
      entries.add(new CustomHelper(str, str2, timestampMs, guiZeroModeType2, classValArr));
   }

   public static final int transformIndex(int value, float amountF) {
      Color color2 = new Color(value);
      return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), (int)(amountF * (value >> 24 & 0xFF))).getRGB();
   }

   public static final void renderGuiScreen(GuiScreen guiScreen2, float amountF) {
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(minecraft);
      float amountF2 = scaledRes.getScaledWidth() / 2.0F;
      boolean enabled = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).defaultSetting.getMode().equals("Custom");

      for (CustomHelper customHelper2 : entries) {
         boolean condition = customHelper2.entries == null || customHelper2.entries.isEmpty();
         boolean enabled2 = !condition;
         boolean condition2 = enabled2
               && minecraft.currentScreen != null
               && customHelper2.entries.contains(minecraft.currentScreen.getClass())
            || condition;
         boolean condition3 = condition && guiScreen2 == null || enabled2 && condition2 && guiScreen2 != null && customHelper2.entries.contains(guiScreen2.getClass());
         if (condition3) {
            float output = customHelper2.animationTimer2.getOutput();
            float amountF3 = customHelper2.isActive() ? 2.0F - output : output;
            float output2 = customHelper2.animationTimer.getOutput();
            float amountF4 = 28 + (customHelper2.customField2 - 1) * 10;
            float amountF5 = Math.round((amountF2 - customHelper2.customFontRenderer34 / 2.0F) * 2.0F) / 2.0F - 13.0F;
            float amountF6 = Math.round(output2 * 10.0F * 2.0F) / 2.0F;
            HudRendererMinecraftUtil.renderFlag2(false);
            Gui.processFloat6(
               amountF5 - 2.0F + (output > 1.0F ? output - 1.0F : 0.0F) * (customHelper2.customFontRenderer34 + 10.0F + 20.0F),
               60.0F + amountF6,
               (customHelper2.customFontRenderer34 + 10.0F + 20.0F) * amountF3,
               amountF4,
               -13750738
            );
            HudRendererMinecraftUtil.renderFlag4(true);
            Gui.processFloat6(amountF5 - 2.0F, 60.0F + amountF6, 2.0F, amountF4, transformIndex(-16731837, amountF));
            Gui.processFloat6(amountF5, 60.0F + amountF6, customHelper2.customFontRenderer34 + 8.0F + 20.0F, amountF4, transformIndex(-13750738, amountF));
            minecraft.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/notification-sheet.png"));
            GlStateManager.enableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, amountF);
            Gui.processDouble10(
               amountF5 + 4.0F,
               60.0F + amountF6 + 4.0F + (customHelper2.customField2 - 1) * 10 / 2.0F + 2.0F,
               customHelper2.guiZeroModeType.ordinal() * 16,
               0.0,
               16.0,
               16.0,
               128.0,
               16.0
            );
            HudRendererMinecraftHelper.renderString5(customHelper2.nameText2, amountF5 + 3.5F + 20.0F, 60.0F + amountF6 + 4.5F, transformIndex(-1, amountF), FontManager.customFontRenderer21, enabled);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer34
               .resolveAngle3(
                  customHelper2.nameText,
                  amountF5 + 3.5F + 20.0F,
                  60.0F + amountF6 + 13.0F + 4.5F,
                  customHelper2.customField,
                  transformIndex(-1, amountF),
                  10.0F,
                  2,
                  new GuiFeaturesHelperUtil(enabled)
               );
            HudRendererMinecraftUtil.renderOverlay2();
         }
      }
   }

   public static final void handleString2(String str, String str2, GuiZeroModeType guiZeroModeType3, Class... classValArr2) {
      
      
      entries.add(new CustomHelper(str, str2, guiZeroModeType3, classValArr2));
   }
}
