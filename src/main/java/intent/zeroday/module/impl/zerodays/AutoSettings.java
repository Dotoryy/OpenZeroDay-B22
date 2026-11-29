package intent.zeroday.module.impl.zerodays;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.util.AutoSettingsServerToggles;
import intent.zeroday.util.AutoSettingsConfigurationUtil;

public final class AutoSettings extends Module {
   public static boolean enabled2;
   public static boolean activeState = false;
   public static boolean enabled3;
   public static boolean enabled4;
   transient boolean autosettingsField;

   public AutoSettings() {
      super("AutoSettings", "Automatically set ZeroDay settings to bypass popular servers.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.autosettingsField = true;
      this.updateState13();
   }

   @Override
   public void onEnable() {
      
      
      
      
      
      activeState = true;
      if (KillAuraCubecraftUtil.isActive5()) {
         AutoSettingsConfigurationUtil.updateString("https://zeroday.intent.store/ZeroDayProfiles/hypixel");

         for (Module module2 : ZeroDayClient.getModules()) {
            if (!module2.entries3.contains(Module$StateType.WATCHDOG) && !module2.entries3.isEmpty() && module2.isEnabled()) {
               module2.toggle();
            }
         }

         this.setDisplayName("AutoSettings \u00a77Hypixel");
         enabled4 = true;
         enabled2 = false;
         enabled3 = false;
         ZeroDayClient.updateString2(
            "\u00a7aAutoSettings \u00a7fset Client to Hypixel Standards. It is not recommended to change too many settings once enabled."
               + (
                  AutoSettingsServerToggles.count > 0
                     ? " Toggled off \u00a7c"
                        + AutoSettingsServerToggles.count
                        + " \u00a7fnon-bypassing module"
                        + (AutoSettingsServerToggles.count > 1 ? "s." : ".")
                     : ""
               )
         );
         AutoSettingsServerToggles.count = 0;
      }

      if (KillAuraCubecraftUtil.isActive2()) {
         AutoSettingsConfigurationUtil.updateString("https://zeroday.intent.store/ZeroDayProfiles/mineplex");

         for (Module module3 : ZeroDayClient.getModules()) {
            if (!module3.entries3.contains(Module$StateType.GWEN) && !module3.entries3.isEmpty() && module3.isEnabled()) {
               module3.toggle();
            }
         }

         this.setDisplayName("AutoSettings \u00a77Mineplex");
         enabled2 = true;
         enabled4 = false;
         enabled3 = false;
         ZeroDayClient.updateString2(
            "\u00a7aAutoSettings \u00a7fset Client to Mineplex Standards. It is not recommended to change too many settings once enabled."
               + (
                  AutoSettingsServerToggles.count > 0
                     ? " Toggled off \u00a7c"
                        + AutoSettingsServerToggles.count
                        + " \u00a7fnon-bypassing module"
                        + (AutoSettingsServerToggles.count > 1 ? "s." : ".")
                     : ""
               )
         );
         AutoSettingsServerToggles.count = 0;
      }

      if (KillAuraCubecraftUtil.isActive()) {
         AutoSettingsConfigurationUtil.updateString("https://zeroday.intent.store/ZeroDayProfiles/cubecraft");

         for (Module module4 : ZeroDayClient.getModules()) {
            if (!module4.entries3.contains(Module$StateType.CUBECRAFT) && !module4.entries3.isEmpty() && module4.isEnabled()) {
               module4.toggle();
            }
         }

         this.setDisplayName("AutoSettings \u00a77CubeCraft");
         enabled3 = true;
         enabled4 = false;
         enabled2 = false;
         ZeroDayClient.updateString2(
            "\u00a7aAutoSettings \u00a7fset Client to CubeCraft Standards. It is not recommended to change too many settings once enabled."
               + (
                  AutoSettingsServerToggles.count > 0
                     ? " Toggled off \u00a7c"
                        + AutoSettingsServerToggles.count
                        + " \u00a7fnon-bypassing module"
                        + (AutoSettingsServerToggles.count > 1 ? "s." : ".")
                     : ""
               )
         );
         AutoSettingsServerToggles.count = 0;
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      
      
      
      
      
      if (this.isEnabled()) {
         if (KillAuraCubecraftUtil.isActive5() && !enabled4 && mc.thePlayer.ticksExisted < 2) {
            AutoSettingsConfigurationUtil.updateString("https://zeroday.intent.store/ZeroDayProfiles/hypixel");

            for (Module module5 : ZeroDayClient.getModules()) {
               if (!module5.entries3.contains(Module$StateType.WATCHDOG) && !module5.entries3.isEmpty() && module5.isEnabled()) {
                  module5.toggle();
               }
            }

            this.setDisplayName("AutoSettings \u00a77Hypixel");
            enabled4 = true;
            enabled2 = false;
            enabled3 = false;
            ZeroDayClient.updateString2(
               "\u00a7aAutoSettings \u00a7fset Client to Hypixel Standards. It is not recommended to change too many settings once enabled."
                  + (
                     AutoSettingsServerToggles.count > 0
                        ? " Toggled off \u00a7c"
                           + AutoSettingsServerToggles.count
                           + " \u00a7fnon-bypassing module"
                           + (AutoSettingsServerToggles.count > 1 ? "s." : ".")
                        : ""
                  )
            );
            AutoSettingsServerToggles.count = 0;
         }

         if (KillAuraCubecraftUtil.isActive2() && !enabled2 && mc.thePlayer.ticksExisted < 2) {
            AutoSettingsConfigurationUtil.updateString("https://zeroday.intent.store/ZeroDayProfiles/mineplex");

            for (Module module6 : ZeroDayClient.getModules()) {
               if (!module6.entries3.contains(Module$StateType.GWEN) && !module6.entries3.isEmpty() && module6.isEnabled()) {
                  module6.toggle();
               }
            }

            this.setDisplayName("AutoSettings \u00a77Mineplex");
            enabled2 = true;
            enabled4 = false;
            enabled3 = false;
            ZeroDayClient.updateString2(
               "\u00a7aAutoSettings \u00a7fset Client to Mineplex Standards. It is not recommended to change too many settings once enabled."
                  + (
                     AutoSettingsServerToggles.count > 0
                        ? " Toggled off \u00a7c"
                           + AutoSettingsServerToggles.count
                           + " \u00a7fnon-bypassing module"
                           + (AutoSettingsServerToggles.count > 1 ? "s." : ".")
                        : ""
                  )
            );
            AutoSettingsServerToggles.count = 0;
         }

         if (KillAuraCubecraftUtil.isActive() && !enabled3 && mc.thePlayer.ticksExisted < 2) {
            AutoSettingsConfigurationUtil.updateString("https://zeroday.intent.store/ZeroDayProfiles/cubecraft");

            for (Module module7 : ZeroDayClient.getModules()) {
               if (!module7.entries3.contains(Module$StateType.CUBECRAFT) && !module7.entries3.isEmpty() && module7.isEnabled()) {
                  module7.toggle();
               }
            }

            this.setDisplayName("AutoSettings \u00a77CubeCraft");
            enabled3 = true;
            enabled4 = false;
            enabled2 = false;
            ZeroDayClient.updateString2(
               "\u00a7aAutoSettings \u00a7fset Client to CubeCraft Standards. It is not recommended to change too many settings once enabled."
                  + (
                     AutoSettingsServerToggles.count > 0
                        ? " Toggled off \u00a7c"
                           + AutoSettingsServerToggles.count
                           + " \u00a7fnon-bypassing module"
                           + (AutoSettingsServerToggles.count > 1 ? "s." : ".")
                        : ""
                  )
            );
            AutoSettingsServerToggles.count = 0;
         }
      }
   }
}
