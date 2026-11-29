package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.ConfigCommand;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.ZeroHelper;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.ZeroZeroHelperApi;
import net.minecraft.client.gui.Gui;

// $VF: synthetic class
public final class Zero$2 implements ZeroZeroHelperApi {
   transient Zero zero;

   @Override
   public void writeZeroHelper(ZeroHelper zeroHelper) {
      
      
      
      
      

      try {
         String str = "";
         str = zeroHelper.getNameText();
         if (zeroHelper.getNameText() == null) {
            Zero.threadRef22 = zeroHelper.getNameText();
            Zero.threadRef22.contains("(");
            return;
         }

         if (str.contains("(")) {
            str = str.substring(0, str.indexOf(40));
         }

         if (!zeroHelper.getEntries().isEmpty()) {
            str = str + " (" + zeroHelper.getEntries().get(0) + ")";
         }

         Zero.threadRef22 = str;
         String str2 = "";
         str2 = Zero.threadRef22;
         str2 = str2.replace(")", "");
         str2 = str2.replace("(", "");
         str2 = str2.replace("  ", " ");
         if (str2.toLowerCase().contains("turn off 0") || str2.toLowerCase().contains("disable 0")) {
            ZeroDayClient.resolveModule("Zero").toggle();
         }

         if (str2.toLowerCase().contains("set") && str2.split(" ").length >= 4) {
            if (!str2.substring(1).equalsIgnoreCase("s")) {
               str2 = str2.substring(1);
            }

            for (Module module2 : ZeroDayClient.getModules()) {
               if (module2 != null && module2.getName().toLowerCase().equals(str2.toLowerCase().split(" ")[1]) && !module2.getName().equals("RearViewMirror")) {
                  if (module2.getSettingByName(str2.split(" ")[2]) != null && module2.getSettingByName(str2.split(" ")[2]) instanceof NumberSetting) {
                     ((NumberSetting)module2.getSettingByName(str2.split(" ")[2]))
                        .setValue(Double.valueOf(str2.split(" ")[str2.toLowerCase().contains("to") ? 4 : 3]));
                  }
                  break;
               }
            }
         }

         if (str2.toLowerCase().contains("turn on")) {
            str2 = str2.replace("turn on", "");
            str2 = str2.replace(" ", "");

            for (Module module3 : ZeroDayClient.getModules()) {
               if (module3 != null
                  && module3.getName().toLowerCase().equals(str2.toLowerCase())
                  && !module3.getName().equals("RearViewMirror")
                  && !ZeroDayClient.resolveModule(module3.getName()).isEnabled()) {
                  ZeroDayClient.resolveModule(module3.getName()).toggle();
                  break;
               }
            }
         }

         if (str2.toLowerCase().contains("enable")) {
            str2 = str2.replace("enable", "");
            str2 = str2.replace(" ", "");

            for (Module module4 : ZeroDayClient.getModules()) {
               if (module4 != null
                  && module4.getName().toLowerCase().equals(str2.toLowerCase())
                  && !module4.getName().equals("RearViewMirror")
                  && !ZeroDayClient.resolveModule(module4.getName()).isEnabled()) {
                  ZeroDayClient.resolveModule(module4.getName()).toggle();
                  break;
               }
            }
         }

         if (str2.toLowerCase().contains("turn off")) {
            str2 = str2.replace("turn off", "");
            str2 = str2.replace(" ", "");

            for (Module module5 : ZeroDayClient.getModules()) {
               if (module5 != null
                  && module5.getName().toLowerCase().equals(str2.toLowerCase())
                  && !module5.getName().equals("RearViewMirror")
                  && ZeroDayClient.resolveModule(module5.getName()).isEnabled()) {
                  ZeroDayClient.resolveModule(module5.getName()).toggle();
                  break;
               }
            }
         }

         if (str2.toLowerCase().contains("disable")) {
            str2 = str2.replace("disable", "");
            str2 = str2.replace(" ", "");

            for (Module module6 : ZeroDayClient.getModules()) {
               if (module6 != null
                  && module6.getName().toLowerCase().equals(str2.toLowerCase())
                  && !module6.getName().equals("RearViewMirror")
                  && ZeroDayClient.resolveModule(module6.getName()).isEnabled()) {
                  ZeroDayClient.resolveModule(module6.getName()).toggle();
                  break;
               }
            }
         }

         if (str2.toLowerCase().contains("set client to")) {
            str2 = str2.replace("set client to", "");
            String str3 = str2;
            str3 = str3.replace(" ", "");
            if ((str3.toLowerCase().contains("hypixel") || str3.toLowerCase().contains("mineplex") || str3.toLowerCase().contains("cubecraft"))
               && this.zero.timerUtil.hasTimeElapsed(1000L, true)) {
               ZeroDayClient.updateString("." + str3.toLowerCase());
            }
         }

         if (str2.toLowerCase().contains("configuration")) {
            str2 = str2.replace("configuration", "");
            str2 = str2.replace(" ", "");
            str2 = str2.replace("-", "");
            if (GuiFalseZeroDevelop.resolveFile(str2).exists()) {
               ConfigCommand.writeString(str2);
            }
         }

         if (str2.toLowerCase().contains("hide gui")) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).showGUISetting.setEnabled(false);
         }

         if (str2.toLowerCase().contains("show gui")) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).showGUISetting.setEnabled(true);
         }
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   Zero$2(Zero zero2) {
      this.zero = zero2;
      
   }
}
