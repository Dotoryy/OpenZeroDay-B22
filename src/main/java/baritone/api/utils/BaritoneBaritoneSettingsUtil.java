package baritone.api.utils;
import intent.zeroday.ui.component.GuiZeroEntityPlayer;


import baritone.api.BaritoneSettings;
import baritone.pathing.SettingsUtil;

public final class BaritoneBaritoneSettingsUtil {
   private static BaritoneSettings baritoneSettings;
   private static GuiZeroEntityPlayer guiZeroEntityPlayer = new BaritoneProviderImpl();

   public static final BaritoneSettings getBaritoneSettings() {
      return baritoneSettings;
   }

   static {
      
      
      baritoneSettings = new BaritoneSettings();
      SettingsUtil.writeBaritoneSettings3(baritoneSettings);
   }

   public static final GuiZeroEntityPlayer getGuiZeroEntityPlayer() {
      return guiZeroEntityPlayer;
   }
}
