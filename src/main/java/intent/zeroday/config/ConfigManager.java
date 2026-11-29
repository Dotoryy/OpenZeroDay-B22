package intent.zeroday.config;
import java.lang.reflect.Type;
import java.util.Iterator;

import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.setting.impl.ColorSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.setting.impl.StringSetting;
import intent.zeroday.auth.model.ConfigManagerDataModel;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.ConfigManagerDataHelper;
import intent.zeroday.util.ConfigManagerDataUtil;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public final class ConfigManager {
   
   
   

   

   public void updateString(String str) throws IOException {
      
      
      
      
      this.handleFile(GuiFalseZeroDevelop.resolveFile(str), this.getString());
   }

   private static final void handleSetting(Setting setting2, String str) {
      ((MultiBooleanSetting)setting2).handleString2(str, false);
   }

   public void updateConfigManagerDataUtil(ConfigManagerDataUtil configManagerDataUtil) {
        int length;
        String[] stringArray;
        for (Module module : ZeroDayClient.modules) {
            try {
                for (ConfigManagerDataModel configManagerDataModel : configManagerDataUtil.modules) {
                    if (!configManagerDataModel.name.equals(module.name)) continue;
                    for (Setting setting : module.settings) {
                        for (Object target : configManagerDataModel.settings) {
                            String str;
                            if (!((ConfigManagerDataHelper)target).name.equals(setting.nameText3)) continue;
                            if (setting instanceof BooleanSetting) {
                                ((BooleanSetting)setting).active = (Boolean)((ConfigManagerDataHelper)target).value;
                            }
                            if (setting instanceof NumberSetting) {
                                ((NumberSetting)setting).coordVal4 = (Double)((ConfigManagerDataHelper)target).value;
                            }
                            if (setting instanceof StringSetting) {
                                ((StringSetting)setting).updateString((String)((ConfigManagerDataHelper)target).value);
                            }
                            if (setting instanceof ColorSetting) {
                                ((ColorSetting)setting).setColor(Double.valueOf((Double)((ConfigManagerDataHelper)target).value).intValue());
                            }
                            if (setting instanceof ClampedNumberSetting) {
                                ((ClampedNumberSetting)setting).coordVal3 = Double.parseDouble(((String)((ConfigManagerDataHelper)target).value).split(":")[0]);
                                ((ClampedNumberSetting)setting).coordVal = Double.parseDouble(((String)((ConfigManagerDataHelper)target).value).split(":")[1]);
                            }
                            if (setting instanceof ModeSetting) {
                                stringArray = ((ModeSetting)setting).getModes();
                                length = stringArray.length;
                                int value = 0;
                                while (value < length) {
                                    str = stringArray[value];
                                    if (str.equals((String)((ConfigManagerDataHelper)target).value)) {
                                        ((ModeSetting)setting).canAcceptString(str);
                                        break;
                                    }
                                    ++value;
                                }
                            }
                            if (!(setting instanceof MultiBooleanSetting)) continue;
                            str = (String)((ConfigManagerDataHelper)target).value;
                            String[] stringArray2 = str.split(":");
                            ((MultiBooleanSetting)setting).entries.forEach(str2 -> ConfigManager.handleSetting2(setting, str2));
                            String[] stringArray3 = stringArray2;
                            int length2 = stringArray2.length;
                            int value2 = 0;
                            while (value2 < length2) {
                                String str3 = stringArray3[value2];
                                ((MultiBooleanSetting)setting).handleString2(str3, true);
                                ++value2;
                            }
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        for (ConfigManagerDataModel globalModel : configManagerDataUtil.modules) {
            if (!globalModel.name.equals("ZeroDay")) continue;
            for (Setting globalSetting : CommandManager.entries) {
                for (ConfigManagerDataHelper savedSetting : globalModel.settings) {
                    Object target2;
                    if (!savedSetting.name.equals(globalSetting.nameText3)) continue;
                    if (globalSetting instanceof BooleanSetting) {
                        ((BooleanSetting)globalSetting).active = (Boolean)savedSetting.value;
                    }
                    if (globalSetting instanceof NumberSetting) {
                        ((NumberSetting)globalSetting).coordVal4 = (Double)savedSetting.value;
                    }
                    if (globalSetting instanceof StringSetting) {
                        ((StringSetting)globalSetting).updateString((String)savedSetting.value);
                    }
                    if (globalSetting instanceof ColorSetting) {
                        ((ColorSetting)globalSetting).setColor(Double.valueOf((Double)savedSetting.value).intValue());
                    }
                    if (globalSetting instanceof ClampedNumberSetting) {
                        ((ClampedNumberSetting)globalSetting).coordVal3 = Double.parseDouble(((String)savedSetting.value).split(":")[0]);
                        ((ClampedNumberSetting)globalSetting).coordVal = Double.parseDouble(((String)savedSetting.value).split(":")[1]);
                    }
                    if (globalSetting instanceof ModeSetting) {
                        String[] stringArray4 = ((ModeSetting)globalSetting).getModes();
                        int length3 = stringArray4.length;
                        int value3 = 0;
                        while (value3 < length3) {
                            target2 = stringArray4[value3];
                            if (((String)target2).equals((String)savedSetting.value)) {
                                ((ModeSetting)globalSetting).canAcceptString((String)target2);
                                break;
                            }
                            ++value3;
                        }
                    }
                    if (!(globalSetting instanceof MultiBooleanSetting)) continue;
                    target2 = (String)savedSetting.value;
                    String[] stringArray5 = ((String)target2).split(":");
                    ((MultiBooleanSetting)globalSetting).entries.forEach(str4 -> ConfigManager.handleSetting6(globalSetting, str4));
                    stringArray = stringArray5;
                    length = stringArray5.length;
                    int value4 = 0;
                    while (value4 < length) {
                        String str5 = stringArray[value4];
                        ((MultiBooleanSetting)globalSetting).handleString2(str5, true);
                        ++value4;
                    }
                }
            }
        }
    }

   

   public String resolveString(File file) throws IOException {
      StringBuilder builder = new StringBuilder();

      for (String str : Files.readLines(file, StandardCharsets.UTF_8)) {
         builder.append(str).append("\n");
      }

      return builder.toString();
   }

   private static final void handleSetting2(Setting setting3, String str) {
      ((MultiBooleanSetting)setting3).handleString2(str, false);
   }

   public void initialize() {
      
      

      try {
         if (ZeroDayClient.configFile2.exists()) {
            this.handleConfigManagerDataUtil(this.resolveConfigManagerDataUtil(this.resolveString(ZeroDayClient.configFile2)), true, true, true);
         }
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   public void updateConfigManagerDataUtil2(ConfigManagerDataUtil configManagerDataUtil) {
        int length;
        String[] stringArray;
        for (Module module : ZeroDayClient.modules) {
            try {
                for (ConfigManagerDataModel configManagerDataModel : configManagerDataUtil.modules) {
                    if (!configManagerDataModel.name.equals(module.name)) continue;
                    if (!module.active12 && configManagerDataModel.toggled != module.isEnabled()) {
                        module.toggle();
                    }
                    for (Setting setting : module.settings) {
                        for (Object target : configManagerDataModel.settings) {
                            String str;
                            if (!((ConfigManagerDataHelper)target).name.equals(setting.nameText3)) continue;
                            if (setting instanceof BooleanSetting) {
                                ((BooleanSetting)setting).active = (Boolean)((ConfigManagerDataHelper)target).value;
                            }
                            if (setting instanceof NumberSetting) {
                                ((NumberSetting)setting).coordVal4 = (Double)((ConfigManagerDataHelper)target).value;
                            }
                            if (setting instanceof StringSetting) {
                                ((StringSetting)setting).updateString((String)((ConfigManagerDataHelper)target).value);
                            }
                            if (setting instanceof ColorSetting) {
                                ((ColorSetting)setting).setColor(Double.valueOf((Double)((ConfigManagerDataHelper)target).value).intValue());
                            }
                            if (setting instanceof ClampedNumberSetting) {
                                ((ClampedNumberSetting)setting).coordVal3 = Double.parseDouble(((String)((ConfigManagerDataHelper)target).value).split(":")[0]);
                                ((ClampedNumberSetting)setting).coordVal = Double.parseDouble(((String)((ConfigManagerDataHelper)target).value).split(":")[1]);
                            }
                            if (setting instanceof ModeSetting) {
                                stringArray = ((ModeSetting)setting).getModes();
                                length = stringArray.length;
                                int value = 0;
                                while (value < length) {
                                    str = stringArray[value];
                                    if (str.equals((String)((ConfigManagerDataHelper)target).value)) {
                                        ((ModeSetting)setting).canAcceptString(str);
                                        break;
                                    }
                                    ++value;
                                }
                            }
                            if (!(setting instanceof MultiBooleanSetting)) continue;
                            str = (String)((ConfigManagerDataHelper)target).value;
                            String[] stringArray2 = str.split(":");
                            ((MultiBooleanSetting)setting).entries.forEach(str2 -> ConfigManager.handleSetting(setting, str2));
                            String[] stringArray3 = stringArray2;
                            int length2 = stringArray2.length;
                            int value2 = 0;
                            while (value2 < length2) {
                                String str3 = stringArray3[value2];
                                ((MultiBooleanSetting)setting).handleString2(str3, true);
                                ++value2;
                            }
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        for (ConfigManagerDataModel globalModel : configManagerDataUtil.modules) {
            if (!globalModel.name.equals("ZeroDay")) continue;
            for (Setting globalSetting : CommandManager.entries) {
                for (ConfigManagerDataHelper savedSetting : globalModel.settings) {
                    Object target2;
                    if (!savedSetting.name.equals(globalSetting.nameText3)) continue;
                    if (globalSetting instanceof BooleanSetting) {
                        ((BooleanSetting)globalSetting).active = (Boolean)savedSetting.value;
                    }
                    if (globalSetting instanceof NumberSetting) {
                        ((NumberSetting)globalSetting).coordVal4 = (Double)savedSetting.value;
                    }
                    if (globalSetting instanceof StringSetting) {
                        ((StringSetting)globalSetting).updateString((String)savedSetting.value);
                    }
                    if (globalSetting instanceof ColorSetting) {
                        ((ColorSetting)globalSetting).setColor(Double.valueOf((Double)savedSetting.value).intValue());
                    }
                    if (globalSetting instanceof ClampedNumberSetting) {
                        ((ClampedNumberSetting)globalSetting).coordVal3 = Double.parseDouble(((String)savedSetting.value).split(":")[0]);
                        ((ClampedNumberSetting)globalSetting).coordVal = Double.parseDouble(((String)savedSetting.value).split(":")[1]);
                    }
                    if (globalSetting instanceof ModeSetting) {
                        String[] stringArray4 = ((ModeSetting)globalSetting).getModes();
                        int length3 = stringArray4.length;
                        int value3 = 0;
                        while (value3 < length3) {
                            target2 = stringArray4[value3];
                            if (((String)target2).equals((String)savedSetting.value)) {
                                ((ModeSetting)globalSetting).canAcceptString((String)target2);
                                break;
                            }
                            ++value3;
                        }
                    }
                    if (!(globalSetting instanceof MultiBooleanSetting)) continue;
                    target2 = (String)savedSetting.value;
                    String[] stringArray5 = ((String)target2).split(":");
                    ((MultiBooleanSetting)globalSetting).entries.forEach(str4 -> ConfigManager.handleSetting4(globalSetting, str4));
                    stringArray = stringArray5;
                    length = stringArray5.length;
                    int value4 = 0;
                    while (value4 < length) {
                        String str5 = stringArray[value4];
                        ((MultiBooleanSetting)globalSetting).handleString2(str5, true);
                        ++value4;
                    }
                }
            }
        }
    }

   public ConfigManagerDataUtil resolveConfigManagerDataUtil(String str) {
      Gson gson2 = new Gson();
      return (ConfigManagerDataUtil)gson2.fromJson(str, ConfigManagerDataUtil.class);
   }

   public void writeString(String str) throws IOException {
      
      
      
      if (GuiFalseZeroDevelop.resolveFile(str).exists()) {
         this.handleConfigManagerDataUtil(this.resolveConfigManagerDataUtil(this.resolveString(GuiFalseZeroDevelop.resolveFile(str))), true, true, true);
      }
   }

   private static final void handleSetting3(Setting setting4, String str) {
      ((MultiBooleanSetting)setting4).handleString2(str, false);
   }

   private static final void handleSetting4(Setting setting5, String str) {
      ((MultiBooleanSetting)setting5).handleString2(str, false);
   }

   public String getString() {
      
      ConfigManagerDataUtil configManagerDataUtil3 = new ConfigManagerDataUtil();

      for (Module module2 : ZeroDayClient.modules) {
         ConfigManagerDataModel configManagerDataModel2 = new ConfigManagerDataModel();

         for (Setting setting6 : module2.settings) {
            ConfigManagerDataHelper configManagerDataHelper = new ConfigManagerDataHelper();
            configManagerDataHelper.name = setting6.nameText3;
            if (setting6 instanceof BooleanSetting) {
               configManagerDataHelper.value = ((BooleanSetting)setting6).isEnabled();
            }

            if (setting6 instanceof NumberSetting) {
               configManagerDataHelper.value = ((NumberSetting)setting6).getValue();
            }

            if (setting6 instanceof ColorSetting) {
               configManagerDataHelper.value = ((ColorSetting)setting6).getColor();
            }

            if (setting6 instanceof StringSetting) {
               configManagerDataHelper.value = ((StringSetting)setting6).getValue();
            }

            if (setting6 instanceof ClampedNumberSetting) {
               configManagerDataHelper.value = ((ClampedNumberSetting)setting6).getMinValue() + ":" + ((ClampedNumberSetting)setting6).getMaxValue();
            }

            if (setting6 instanceof ModeSetting) {
               configManagerDataHelper.value = ((ModeSetting)setting6).getMode();
            }

            if (setting6 instanceof MultiBooleanSetting) {
               configManagerDataHelper.value = ((MultiBooleanSetting)setting6).getString();
            }

            configManagerDataModel2.settings.add(configManagerDataHelper);
         }

         configManagerDataModel2.name = module2.name;
         configManagerDataModel2.keyBind = module2.keyBind;
         configManagerDataModel2.toggled = module2.enabled;
         if (module2.hiddenSetting != null) {
            configManagerDataModel2.hidden = module2.hiddenSetting.isActive();
         }

         configManagerDataUtil3.modules.add(configManagerDataModel2);
      }

      ConfigManagerDataModel configManagerDataModel3 = new ConfigManagerDataModel();

      for (Setting setting7 : CommandManager.entries) {
         ConfigManagerDataHelper configManagerDataHelper2 = new ConfigManagerDataHelper();
         configManagerDataHelper2.name = setting7.nameText3;
         if (setting7 instanceof BooleanSetting) {
            configManagerDataHelper2.value = ((BooleanSetting)setting7).isEnabled();
         }

         if (setting7 instanceof NumberSetting) {
            configManagerDataHelper2.value = ((NumberSetting)setting7).getValue();
         }

         if (setting7 instanceof ModeSetting) {
            configManagerDataHelper2.value = ((ModeSetting)setting7).getMode();
         }

         if (setting7 instanceof ColorSetting) {
            configManagerDataHelper2.value = ((ColorSetting)setting7).getColor();
         }

         if (setting7 instanceof StringSetting) {
            configManagerDataHelper2.value = ((StringSetting)setting7).getValue();
         }

         if (setting7 instanceof ClampedNumberSetting) {
            configManagerDataHelper2.value = ((ClampedNumberSetting)setting7).getMinValue() + ":" + ((ClampedNumberSetting)setting7).getMaxValue();
         }

         if (setting7 instanceof MultiBooleanSetting) {
            configManagerDataHelper2.value = ((MultiBooleanSetting)setting7).getString();
         }

         configManagerDataModel3.settings.add(configManagerDataHelper2);
      }

      configManagerDataModel3.name = "ZeroDay";
      configManagerDataUtil3.modules.add(configManagerDataModel3);
      Gson gson3 = new GsonBuilder().setPrettyPrinting().create();
      return gson3.toJson(configManagerDataUtil3, ConfigManagerDataUtil.class);
   }

   public void handleFile(File file2, String str) throws IOException {
      
      Files.write(str, file2, Charset.forName("UTF-8"));
   }

   public void writeString2(String str, boolean enabled, boolean enabled2, boolean enabled3) throws IOException {
      
      
      
      if (GuiFalseZeroDevelop.resolveFile(str).exists()) {
         this.handleConfigManagerDataUtil(this.resolveConfigManagerDataUtil(this.resolveString(GuiFalseZeroDevelop.resolveFile(str))), enabled, enabled2, enabled3);
      }
   }

   private static final void handleSetting5(Setting setting8, String str) {
      ((MultiBooleanSetting)setting8).handleString2(str, false);
   }

   public void handleConfigManagerDataUtil(ConfigManagerDataUtil configManagerDataUtil, boolean enabled, boolean enabled2, boolean enabled3) {
        int length;
        String[] stringArray;
        Iterator iterator = ZeroDayClient.modules.iterator();
        while (iterator.hasNext()) {
            Iterator iterator2 = iterator;
            Module module = (Module)iterator2.next();
            if (configManagerDataUtil == null) continue;
            try {
                List list = configManagerDataUtil.modules;
                if (list == null) continue;
                for (ConfigManagerDataModel configManagerDataModel : configManagerDataUtil.modules) {
                    boolean enabled4 = configManagerDataModel.name.equals(module.name);
                    if (!enabled4) continue;
                    if (enabled2) {
                        module.keyBind = configManagerDataModel.keyBind;
                    }
                    if (module.hiddenSetting != null) {
                        module.hiddenSetting.active = configManagerDataModel.hidden;
                    }
                    if (!module.active12 && enabled && configManagerDataModel.toggled != module.isEnabled()) {
                        module.toggle();
                    }
                    if (!enabled3) continue;
                    for (Setting modSetting : module.settings) {
                        for (Object target : configManagerDataModel.settings) {
                            String str;
                            if (!((ConfigManagerDataHelper)target).name.equals(modSetting.nameText3)) continue;
                            if (modSetting instanceof BooleanSetting) {
                                ((BooleanSetting)modSetting).active = (Boolean)((ConfigManagerDataHelper)target).value;
                            }
                            if (modSetting instanceof NumberSetting) {
                                ((NumberSetting)modSetting).coordVal4 = (Double)((ConfigManagerDataHelper)target).value;
                            }
                            if (modSetting instanceof ColorSetting) {
                                ((ColorSetting)modSetting).setColor(Double.valueOf((Double)((ConfigManagerDataHelper)target).value).intValue());
                            }
                            if (modSetting instanceof ClampedNumberSetting) {
                                ((ClampedNumberSetting)modSetting).coordVal3 = Double.parseDouble(((String)((ConfigManagerDataHelper)target).value).split(":")[0]);
                                ((ClampedNumberSetting)modSetting).coordVal = Double.parseDouble(((String)((ConfigManagerDataHelper)target).value).split(":")[1]);
                            }
                            if (modSetting instanceof ModeSetting) {
                                stringArray = ((ModeSetting)modSetting).getModes();
                                length = stringArray.length;
                                int value = 0;
                                while (value < length) {
                                    str = stringArray[value];
                                    if (str.equals((String)((ConfigManagerDataHelper)target).value)) {
                                        ((ModeSetting)modSetting).canAcceptString(str);
                                        break;
                                    }
                                    ++value;
                                }
                            }
                            if (!(modSetting instanceof MultiBooleanSetting)) continue;
                            str = (String)((ConfigManagerDataHelper)target).value;
                            String[] stringArray2 = str.split(":");
                            ((MultiBooleanSetting)modSetting).entries.forEach(str2 -> ConfigManager.handleSetting5(modSetting, str2));
                            String[] stringArray3 = stringArray2;
                            int length2 = stringArray2.length;
                            int value2 = 0;
                            while (value2 < length2) {
                                String str3 = stringArray3[value2];
                                ((MultiBooleanSetting)modSetting).handleString2(str3, true);
                                ++value2;
                            }
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        ConfigManagerDataUtil configManagerDataUtil2 = configManagerDataUtil;
        if (configManagerDataUtil2 != null && configManagerDataUtil.modules != null && enabled3) {
            for (ConfigManagerDataModel globalModel : configManagerDataUtil.modules) {
                if (!globalModel.name.equals("ZeroDay")) continue;
                for (Setting globalSetting : CommandManager.entries) {
                    for (ConfigManagerDataHelper savedSetting : globalModel.settings) {
                        Object target2;
                        if (!savedSetting.name.equals(globalSetting.nameText3)) continue;
                        if (globalSetting instanceof BooleanSetting) {
                            ((BooleanSetting)globalSetting).active = (Boolean)savedSetting.value;
                        }
                        if (globalSetting instanceof NumberSetting) {
                            ((NumberSetting)globalSetting).coordVal4 = (Double)savedSetting.value;
                        }
                        if (globalSetting instanceof StringSetting) {
                            ((StringSetting)globalSetting).updateString((String)savedSetting.value);
                        }
                        if (globalSetting instanceof ColorSetting) {
                            ((ColorSetting)globalSetting).setColor(Double.valueOf((Double)savedSetting.value).intValue());
                        }
                        if (globalSetting instanceof ClampedNumberSetting) {
                            ((ClampedNumberSetting)globalSetting).coordVal3 = Double.parseDouble(((String)savedSetting.value).split(":")[0]);
                            ((ClampedNumberSetting)globalSetting).coordVal = Double.parseDouble(((String)savedSetting.value).split(":")[1]);
                        }
                        if (globalSetting instanceof ModeSetting) {
                            String[] stringArray4 = ((ModeSetting)globalSetting).getModes();
                            int length3 = stringArray4.length;
                            int value3 = 0;
                            while (value3 < length3) {
                                target2 = stringArray4[value3];
                                if (((String)target2).equals((String)savedSetting.value)) {
                                    ((ModeSetting)globalSetting).canAcceptString((String)target2);
                                    break;
                                }
                                ++value3;
                            }
                        }
                        if (!(globalSetting instanceof MultiBooleanSetting)) continue;
                        target2 = (String)savedSetting.value;
                        String[] stringArray5 = ((String)target2).split(":");
                        ((MultiBooleanSetting)globalSetting).entries.forEach(str4 -> ConfigManager.handleSetting3(globalSetting, str4));
                        stringArray = stringArray5;
                        length = stringArray5.length;
                        int value4 = 0;
                        while (value4 < length) {
                            String str5 = stringArray[value4];
                            ((MultiBooleanSetting)globalSetting).handleString2(str5, true);
                            ++value4;
                        }
                    }
                }
            }
        }
    }

   

   public void syncStorage() {
      
      
      

      try {
         this.handleFile(ZeroDayClient.configFile2, this.getString());
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }
   }

   private static final void handleSetting6(Setting setting9, String str) {
      ((MultiBooleanSetting)setting9).handleString2(str, false);
   }
}
