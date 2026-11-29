package intent.zeroday.command;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.AmbienceCommand;
import intent.zeroday.command.impl.AntibotCommand;
import intent.zeroday.command.impl.AnticheatCommand;
import intent.zeroday.command.impl.ArraylistCommand;
import intent.zeroday.command.impl.BarCommand;
import intent.zeroday.command.impl.BindCommand;
import intent.zeroday.command.impl.BlockCommand;
import intent.zeroday.command.impl.BlurCommand;
import intent.zeroday.command.impl.BowCommand;
import intent.zeroday.command.impl.ChestespCommand;
import intent.zeroday.command.impl.ClearkeyCommand;
import intent.zeroday.command.impl.ColorCommand;
import intent.zeroday.command.impl.ConfigCommand;
import intent.zeroday.command.impl.ControllerCommand;
import intent.zeroday.command.impl.CoordsCommand;
import intent.zeroday.command.impl.CubecraftCommand;
import intent.zeroday.command.impl.DamageCommand;
import intent.zeroday.command.impl.ESPCommand;
import intent.zeroday.command.impl.EatCommand;
import intent.zeroday.command.impl.FontCommand;
import intent.zeroday.command.impl.FriendCommand;
import intent.zeroday.command.impl.GuiCommand;
import intent.zeroday.command.impl.HclipCommand;
import intent.zeroday.command.impl.HelpCommand;
import intent.zeroday.command.impl.HitCommand;
import intent.zeroday.command.impl.HitboxesCommand;
import intent.zeroday.command.impl.HudCommand;
import intent.zeroday.command.impl.HurtCommand;
import intent.zeroday.command.impl.HypixelCommand;
import intent.zeroday.command.impl.ImgurCommand;
import intent.zeroday.command.impl.InfoCommand;
import intent.zeroday.command.impl.InvmoveCommand;
import intent.zeroday.command.impl.KaCommand;
import intent.zeroday.command.impl.KillauraCommand;
import intent.zeroday.command.impl.MineplexCommand;
import intent.zeroday.command.impl.NameCommand;
import intent.zeroday.command.impl.PanicCommand;
import intent.zeroday.command.impl.PluginsCommand;
import intent.zeroday.command.impl.PrefixCommand;
import intent.zeroday.command.impl.ReachCommand;
import intent.zeroday.command.impl.SayCommand;
import intent.zeroday.command.impl.SelectCommand;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.command.impl.SetCommand;
import intent.zeroday.command.impl.SneakCommand;
import intent.zeroday.command.impl.SpeakCommand;
import intent.zeroday.command.impl.SpeedCommand;
import intent.zeroday.command.impl.StepCommand;
import intent.zeroday.command.impl.StreamermodeCommand;
import intent.zeroday.command.impl.TCommand;
import intent.zeroday.command.impl.TabguiCommand;
import intent.zeroday.command.impl.TargetCommand;
import intent.zeroday.command.impl.ThemeCommand;
import intent.zeroday.command.impl.TimerCommand;
import intent.zeroday.command.impl.ToggleCommand;
import intent.zeroday.command.impl.TracersCommand;
import intent.zeroday.command.impl.VclipCommand;
import intent.zeroday.command.impl.WaypointsCommand;
import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ToggleableNumberSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.setting.impl.StringSetting;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.module.HelpCommandBlurHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public final class CommandManager {
   
   private static File settings;
   
   public static List<Setting> entries;
   public static TargetCommand targetCommand;
   public static HelpCommandBlurHelper helpCommandBlurHelper;
   private transient ArrayList<Command> entries2;
   

   static {
      settings = GuiFalseZeroDevelop.resolveFile4("Settings");
      entries = new ArrayList<>();
      helpCommandBlurHelper = new HelpCommandBlurHelper();
   }




   public CommandManager() {
      
      
      this.updateState();
      this.entries2 = new ArrayList<>();
      this.updateCommand(new BindCommand());
      this.updateCommand(new ToggleCommand());
      this.updateCommand(new KillauraCommand());
      this.updateCommand(new TCommand());
      this.updateCommand(new TabguiCommand());
      this.updateCommand(targetCommand = new TargetCommand());
      this.updateCommand(new HelpCommand());
      this.updateCommand(new SayCommand());
      this.updateCommand(new GuiCommand());
      this.updateCommand(new ConfigCommand());
      this.updateCommand(new InfoCommand());
      this.updateCommand(new ColorCommand());
      this.updateCommand(new BlurCommand());
      this.updateCommand(new ClearkeyCommand());
      this.updateCommand(new ArraylistCommand());
      this.updateCommand(new SelectCommand());
      this.updateCommand(new FriendCommand());
      this.updateCommand(new NameCommand());
      this.updateCommand(new VclipCommand());
      this.updateCommand(new HclipCommand());
      this.updateCommand(new AnticheatCommand());
      this.updateCommand(new SetCommand());
      this.updateCommand(new CoordsCommand());
      this.updateCommand(new KaCommand());
      this.updateCommand(new HurtCommand());
      this.updateCommand(new ReachCommand());
      this.updateCommand(new AmbienceCommand());
      this.updateCommand(new ChestespCommand());
      this.updateCommand(new HitboxesCommand());
      this.updateCommand(new WaypointsCommand());
      this.updateCommand(new ImgurCommand());
      this.updateCommand(new HudCommand());
      this.updateCommand(new PluginsCommand());
      this.updateCommand(new MineplexCommand());
      this.updateCommand(new StreamermodeCommand());
      this.updateCommand(new SelfdestructCommand());
      this.updateCommand(new PanicCommand());
      this.updateCommand(new PrefixCommand());
      this.updateCommand(new ControllerCommand());
      this.updateCommand(new HitCommand());
      this.updateCommand(new BarCommand());
      this.updateCommand(new DamageCommand());
      this.updateCommand(new ThemeCommand());
      this.updateCommand(new EatCommand());
      this.updateCommand(new BowCommand());
      this.updateCommand(new CubecraftCommand());
      this.updateCommand(new HypixelCommand());
      this.updateCommand(new StepCommand());
      this.updateCommand(new SpeakCommand());
      this.updateCommand(new SneakCommand());
      this.updateCommand(new InvmoveCommand());
      this.updateCommand(new TimerCommand());
      this.updateCommand(new ESPCommand());
      this.updateCommand(new TracersCommand());
      this.updateCommand(new SpeedCommand());
      this.updateCommand(new AntibotCommand());
      this.updateCommand(new BlockCommand());
      this.updateCommand(new FontCommand());
   }

   public void updateState() {
      entries.add(helpCommandBlurHelper.zerodayModeSetting2);
      entries.add(helpCommandBlurHelper.zerodayModeSetting3);
      entries.add(helpCommandBlurHelper.blurBooleanSetting);
      entries.add(helpCommandBlurHelper.animationsBooleanSetting);
      entries.add(helpCommandBlurHelper.mainMenuBooleanSetting);
      entries.add(helpCommandBlurHelper.controllerStringSetting);
      entries.add(helpCommandBlurHelper.masterModeSetting);
      entries.add(helpCommandBlurHelper.prefixStringSetting);
      entries.add(helpCommandBlurHelper.imgurUploadBooleanSetting);
      entries.add(helpCommandBlurHelper.zerodayModeSetting);
      entries.add(helpCommandBlurHelper.espModeSetting);
   }

   

   public ArrayList<Command> getEntries2() {
      return this.entries2;
   }

   public void updateCommand(Command command2) {
      this.entries2.add(command2);
   }

   public void updateString(String str) {
      
      
      
      
      
      String[] textArr = str.split(" ");
      String str2 = textArr[0];
      String trim = str.substring(str2.length()).trim();
      String str3 = str;

      for (Command command3 : this.getEntries2()) {
         if (command3.getName().equalsIgnoreCase(str2)) {
            try {
               command3.execute(trim, trim.split(" "), str3);
            } catch (Exception ex) {
               
               
               ZeroDayClient.updateString2("Invalid Command Usage!");
               ZeroDayClient.updateString2(command3.getSyntax());
            }

            return;
         }
      }

      ZeroDayClient.updateString2("Command not found!");
   }

   

   public static final void syncStorage() {
      
      

      for (String str : GuiFalseZeroDevelop.resolveList(settings)) {
         String str2 = str.split(":")[0];
         String str3 = str.split(":")[1];
         if (str.split(":").length < 3) {
            return;
         }

         String str4 = str.split(":")[2];

         for (Module module2 : ZeroDayClient.getModules()) {
            if (str2.equalsIgnoreCase(module2.getName())) {
               for (Setting setting2 : module2.getSettings()) {
                  if (setting2 instanceof NumberSetting) {
                     NumberSetting numberSetting = (NumberSetting)setting2;
                     if (str3.equalsIgnoreCase(numberSetting.getMode())) {
                        try {
                           double amountD = Double.parseDouble(str4);
                           numberSetting.setValue(amountD);
                        } catch (Exception ex2) {
                        }
                     }
                  }

                  if (setting2 instanceof ToggleableNumberSetting) {
                     ToggleableNumberSetting toggleableNumberSetting = (ToggleableNumberSetting)setting2;
                     if (str3.equalsIgnoreCase(toggleableNumberSetting.getMode())) {
                        try {
                           double amountD2 = Double.parseDouble(str4);
                           toggleableNumberSetting.updateDistance(amountD2);
                           boolean enabled = Boolean.parseBoolean(str.split(":")[3]);
                           toggleableNumberSetting.setActive(enabled);
                        } catch (Exception ex3) {
                        }
                     }
                  }

                  if (setting2 instanceof BooleanSetting) {
                     BooleanSetting booleanSetting = (BooleanSetting)setting2;
                     if (str3.equalsIgnoreCase(booleanSetting.getMode())) {
                        try {
                           boolean enabled2 = Boolean.parseBoolean(str4);
                           booleanSetting.setEnabled(enabled2);
                        } catch (Exception ex4) {
                        }
                     }
                  }

                  if (setting2 instanceof ModeSetting) {
                     ModeSetting modeSetting = (ModeSetting)setting2;
                     if (str3.equalsIgnoreCase(modeSetting.getNameText())) {
                        modeSetting.canAcceptString(str4);
                     }
                  }

                  if (setting2 instanceof StringSetting) {
                     StringSetting stringSetting = (StringSetting)setting2;
                     if (str3.equalsIgnoreCase(stringSetting.getMode())) {
                        stringSetting.updateString(str4);
                     }
                  }
               }
            }
         }

         if (str2.equals("ZeroDay")) {
            for (Setting setting3 : entries) {
               if (setting3 instanceof NumberSetting) {
                  NumberSetting numberSetting2 = (NumberSetting)setting3;
                  if (str3.equalsIgnoreCase(numberSetting2.getMode())) {
                     try {
                        double amountD3 = Double.parseDouble(str4);
                        numberSetting2.setValue(amountD3);
                     } catch (Exception ex5) {
                     }
                  }
               }

               if (setting3 instanceof ToggleableNumberSetting) {
                  ToggleableNumberSetting toggleableNumberSetting2 = (ToggleableNumberSetting)setting3;
                  if (str3.equalsIgnoreCase(toggleableNumberSetting2.getMode())) {
                     try {
                        double amountD4 = Double.parseDouble(str4);
                        toggleableNumberSetting2.updateDistance(amountD4);
                        boolean enabled3 = Boolean.parseBoolean(str.split(":")[3]);
                        toggleableNumberSetting2.setActive(enabled3);
                     } catch (Exception ex6) {
                     }
                  }
               }

               if (setting3 instanceof BooleanSetting) {
                  BooleanSetting booleanSetting2 = (BooleanSetting)setting3;
                  if (str3.equalsIgnoreCase(booleanSetting2.getMode())) {
                     try {
                        boolean enabled4 = Boolean.parseBoolean(str4);
                        booleanSetting2.setEnabled(enabled4);
                     } catch (Exception ex7) {
                     }
                  }
               }

               if (setting3 instanceof ModeSetting) {
                  ModeSetting modeSetting2 = (ModeSetting)setting3;
                  if (str3.equalsIgnoreCase(modeSetting2.getNameText())) {
                     modeSetting2.canAcceptString(str4);
                  }
               }

               if (setting3 instanceof StringSetting) {
                  StringSetting stringSetting2 = (StringSetting)setting3;
                  if (str3.equalsIgnoreCase(stringSetting2.getMode())) {
                     stringSetting2.updateString(str4);
                  }
               }
            }
         }
      }

      System.out.println("Loaded Settings");
   }

   public static final void updateState2() {
      
      
      ArrayList list = new ArrayList();

      for (Module module3 : ZeroDayClient.getModules()) {
         for (Setting setting4 : module3.getSettings()) {
            if (setting4 instanceof NumberSetting) {
               NumberSetting numberSetting3 = (NumberSetting)setting4;
               list.add(module3.getName() + ":" + numberSetting3.getMode() + ":" + numberSetting3.getValue());
            }

            if (setting4 instanceof ToggleableNumberSetting) {
               ToggleableNumberSetting toggleableNumberSetting3 = (ToggleableNumberSetting)setting4;
               list.add(module3.getName() + ":" + toggleableNumberSetting3.getMode() + ":" + toggleableNumberSetting3.getDistance() + ":" + toggleableNumberSetting3.isActive());
            }

            if (setting4 instanceof BooleanSetting) {
               BooleanSetting booleanSetting3 = (BooleanSetting)setting4;
               list.add(module3.getName() + ":" + booleanSetting3.getMode() + ":" + booleanSetting3.isEnabled());
            }

            if (setting4 instanceof ModeSetting) {
               ModeSetting modeSetting3 = (ModeSetting)setting4;
               list.add(module3.getName() + ":" + modeSetting3.getNameText() + ":" + modeSetting3.getMode());
            }

            if (setting4 instanceof StringSetting) {
               StringSetting stringSetting3 = (StringSetting)setting4;
               list.add(module3.getName() + ":" + stringSetting3.getMode() + ":" + stringSetting3.getValue());
            }
         }
      }

      for (Setting setting5 : entries) {
         if (setting5 instanceof NumberSetting) {
            NumberSetting numberSetting4 = (NumberSetting)setting5;
            list.add("ZeroDay:" + numberSetting4.getMode() + ":" + numberSetting4.getValue());
         }

         if (setting5 instanceof ToggleableNumberSetting) {
            ToggleableNumberSetting toggleableNumberSetting4 = (ToggleableNumberSetting)setting5;
            list.add("ZeroDay:" + setting5.getMode() + ":" + toggleableNumberSetting4.getMode() + ":" + toggleableNumberSetting4.getDistance() + ":" + toggleableNumberSetting4.isActive());
         }

         if (setting5 instanceof BooleanSetting) {
            BooleanSetting booleanSetting4 = (BooleanSetting)setting5;
            list.add("ZeroDay:" + booleanSetting4.getMode() + ":" + booleanSetting4.isEnabled());
         }

         if (setting5 instanceof ModeSetting) {
            ModeSetting modeSetting4 = (ModeSetting)setting5;
            list.add("ZeroDay:" + modeSetting4.getNameText() + ":" + modeSetting4.getMode());
         }

         if (setting5 instanceof StringSetting) {
            StringSetting stringSetting4 = (StringSetting)setting5;
            list.add("ZeroDay:" + stringSetting4.getMode() + ":" + stringSetting4.getValue());
         }
      }

      GuiFalseZeroDevelop.writeFile(settings, list, true);
   }
}
