package intent.zeroday.util;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public final class CustomHelper {
   public transient long lastTimeMs;
   public transient List<Class<?>> entries;
   public static Minecraft minecraft;
   public transient GuiZeroModeType guiZeroModeType;
   public transient AnimationTimer animationTimer;
   public transient String nameText;
   public transient AnimationTimer animationTimer2;
   public transient String nameText2;
   public transient float customField;
   public transient TimerUtil timerUtil;
   public transient int customField2;
   public transient float customFontRenderer34;
   

   public boolean isActive() {
      return this.timerUtil.hasTimeElapsed(this.lastTimeMs, false);
   }

   static {
      minecraft = Minecraft.getMinecraft();
   }

   public CustomHelper(String nameText2, String nameText, long lastTimeMs, GuiZeroModeType guiZeroModeType2, Class... classValArr) {
      
      
      
      this.animationTimer2 = new AnimationTimer();
      
      this.animationTimer = new AnimationTimer();
      this.timerUtil = new TimerUtil();
      this.nameText2 = nameText2;
      this.nameText = nameText;
      this.lastTimeMs = lastTimeMs;
      this.guiZeroModeType = guiZeroModeType2;
      if (classValArr != null) {
         this.entries = Arrays.asList(classValArr);
      }

      this.timerUtil.reset();
      boolean enabled = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).defaultSetting.getMode().equals("Custom");
      ScaledResolution scaledRes = new ScaledResolution(minecraft);
      this.customField = Math.min(
         scaledRes.getScaledWidth() / 2.0F,
         Math.max(
            HudRendererMinecraftHelper.resolveIndex(nameText, FontManager.customFontRenderer34, enabled), HudRendererMinecraftHelper.resolveIndex(nameText2, FontManager.customFontRenderer21, enabled)
         )
      );
      List list = FontManager.customFontRenderer34.resolveList(nameText, this.customField);
      this.customField2 = list.size();

      for (String str : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
         int customFontRenderer34 = 0;
         if ((customFontRenderer34 = HudRendererMinecraftHelper.resolveIndex(str, FontManager.customFontRenderer34, enabled)) > this.customFontRenderer34) {
            this.customFontRenderer34 = customFontRenderer34;
         }
      }

      this.customFontRenderer34 = Math.max(this.customFontRenderer34, HudRendererMinecraftHelper.resolveIndex(nameText2, FontManager.customFontRenderer21, enabled));
   }

   public CustomHelper(String str, String str2, GuiZeroModeType guiZeroModeType3, Class... classValArr2) {
      this(str, str2, 1000L, guiZeroModeType3, classValArr2);
      
      
   }

   
}
