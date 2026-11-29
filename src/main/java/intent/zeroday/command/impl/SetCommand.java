package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.setting.impl.StringSetting;

public final class SetCommand extends Command {
   public static boolean activeState;
   
   
   public static boolean activeState2;
   public static boolean activeState3;
   
   public static boolean activeState4;

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "set <module> <valueName> <value>";
   }

   @Override
   public String getName() {
      return "set";
   }

   static {
      activeState2 = true;
      activeState4 = false;
      activeState3 = false;
      activeState = false;
   }




   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;

      for (Module module2 : ZeroDayClient.getModules()) {
         if (textArr[0].equalsIgnoreCase(module2.getName())) {
            for (Setting setting2 : module2.getSettings()) {
               if (setting2 instanceof NumberSetting) {
                  NumberSetting numberSetting = (NumberSetting)setting2;
                  if (textArr[1].equalsIgnoreCase(numberSetting.getMode())) {
                     try {
                        double amountD = Double.parseDouble(textArr[2]);
                        numberSetting.setValue(amountD);
                        ZeroDayClient.updateString2("Set " + numberSetting.getMode() + " to " + amountD);
                     } catch (Exception ex) {
                        ZeroDayClient.updateString2("Failed to set " + numberSetting.getMode() + " to " + textArr[2]);
                     }

                     enabled = true;
                  }
               }

               if (setting2 instanceof BooleanSetting) {
                  BooleanSetting booleanSetting = (BooleanSetting)setting2;
                  if (textArr[1].equalsIgnoreCase(booleanSetting.getMode())) {
                     try {
                        boolean enabled2 = Boolean.parseBoolean(textArr[2]);
                        booleanSetting.setEnabled(enabled2);
                        ZeroDayClient.updateString2("Set " + booleanSetting.getMode() + " to " + booleanSetting.isEnabled());
                     } catch (Exception ex2) {
                        ZeroDayClient.updateString2("Failed to set " + booleanSetting.getMode() + " to " + textArr[2]);
                     }

                     enabled = true;
                  }
               }

               if (setting2 instanceof ModeSetting) {
                  ModeSetting modeSetting = (ModeSetting)setting2;
                  if (textArr[1].equalsIgnoreCase(modeSetting.getNameText())) {
                     if (modeSetting.canAcceptString(textArr[2])) {
                        ZeroDayClient.updateString2("Set " + modeSetting.getNameText() + " to " + modeSetting.getMode());
                     } else {
                        ZeroDayClient.updateString2("Failed to find setting " + textArr[2]);
                     }

                     enabled = true;
                  }
               }
            }
         }
      }

      if (textArr[0].equalsIgnoreCase("ZeroDay")) {
         for (Setting setting3 : CommandManager.entries) {
            if (setting3 instanceof NumberSetting) {
               NumberSetting numberSetting2 = (NumberSetting)setting3;
               if (textArr[1].equalsIgnoreCase(numberSetting2.getMode())) {
                  try {
                     double amountD2 = Double.parseDouble(textArr[2]);
                     numberSetting2.setValue(amountD2);
                     ZeroDayClient.updateString2("Set " + numberSetting2.getMode() + " to " + amountD2);
                  } catch (Exception ex3) {
                     ZeroDayClient.updateString2("Failed to set " + numberSetting2.getMode() + " to " + textArr[2]);
                  }

                  enabled = true;
               }
            }

            if (setting3 instanceof BooleanSetting) {
               BooleanSetting booleanSetting2 = (BooleanSetting)setting3;
               if (textArr[1].equalsIgnoreCase(booleanSetting2.getMode())) {
                  try {
                     boolean enabled3 = Boolean.parseBoolean(textArr[2]);
                     booleanSetting2.setEnabled(enabled3);
                     ZeroDayClient.updateString2("Set " + booleanSetting2.getMode() + " to " + booleanSetting2.isEnabled());
                  } catch (Exception ex4) {
                     ZeroDayClient.updateString2("Failed to set " + booleanSetting2.getMode() + " to " + textArr[2]);
                  }

                  enabled = true;
               }
            }

            if (setting3 instanceof ModeSetting) {
               ModeSetting modeSetting2 = (ModeSetting)setting3;
               if (textArr[1].equalsIgnoreCase(modeSetting2.getNameText())) {
                  if (modeSetting2.canAcceptString(textArr[2])) {
                     ZeroDayClient.updateString2("Set " + modeSetting2.getNameText() + " to " + modeSetting2.getMode());
                  } else {
                     ZeroDayClient.updateString2("Failed to find setting " + textArr[2]);
                  }

                  enabled = true;
               }
            }

            if (setting3 instanceof StringSetting) {
               StringSetting stringSetting = (StringSetting)setting3;
               if (textArr[1].equalsIgnoreCase(stringSetting.getMode())) {
                  stringSetting.updateString(textArr[2]);
                  ZeroDayClient.updateString2("Set " + stringSetting.getMode() + " to " + stringSetting.getValue());
                  enabled = true;
               }
            }
         }
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "set <module> <valueName> <value>");
      } else {
         if (!enabled) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "set <module> <valueName> <value>");
         }
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Settings";
   }

   
}
