package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.GuiShadersExtUtil;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class ConfigCommand extends Command {
   
   
   public static boolean activeState;
   transient ArrayList<String> entries = new ArrayList<>();
   public static String nameText;
   
   public static String empty;
   public static String empty2;
   public static String empty3;

   @Override
   public String getName() {
      return "config";
   }

   public static final void writeString(String str) {
      
      
      
      nameText = str;

      try {
         ZeroDayClient.configManager.writeString(str);
      } catch (IOException ioException) {
         
         
         GuiZeroCustomUtil.handleString2("Error Loading Config", ioException.toString(), GuiZeroModeType.IMPORTANT);
         ioException.printStackTrace();
      }
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      
      
      
      boolean enabled = false;
      CommandManager.updateState2();
      if (textArr[0].equalsIgnoreCase("save")) {
         enabled = false;
         if (!textArr[1].isEmpty() && textArr[1].equalsIgnoreCase(textArr[1])) {
            enabled = true;
            empty = textArr[1];
            nameText = empty;
            List list = GuiShadersExtUtil.resolveList(GuiFalseZeroDevelop.resolveFile(empty).getAbsolutePath());
            if (!list.isEmpty() && list != null && empty != null && !activeState) {
               ZeroDayClient.updateString2("Config \u00a7a" + empty + " \u00a7falready exists, repeat command to overwrite.");
               empty2 = empty;
               activeState = true;
            } else {
               ZeroDayClient.updateString2(
                  !activeState ? "Saved Config as \u00a7a" + empty : "Overwrote and saved Config as \u00a7a" + empty
               );
               activeState = false;
               writeString3(empty);
            }
         }
      } else if (textArr[0].equalsIgnoreCase("load") && !textArr[1].isEmpty()) {
         enabled = true;
         empty3 = textArr[1];
         nameText = empty3;
         writeString(empty3);
         ZeroDayClient.updateString2("Loaded Profile \u00a7a" + empty3);
      }

      if (!enabled) {
         ZeroDayClient.updateString2(
            "Usage: "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "config save <name> | "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "config load <name>"
         );
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2(
            "Usage: "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "config save <name> | "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "config load <name>"
         );
      }
   }

   static {
      activeState = false;
   }




   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "config save <name> | " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "config load <name>";
   }

   

   @Override
   public String getDescription(long timestampMs) {
      return "Allows user to load/save bind/toggle configs";
   }

   public static final void writeString2(String str, boolean enabled, boolean enabled2, boolean enabled3) {
      
      
      
      nameText = str;

      try {
         ZeroDayClient.configManager.writeString2(str, enabled, enabled2, enabled3);
      } catch (IOException ioException2) {
         
         
         GuiZeroCustomUtil.handleString2("Error Loading Config", ioException2.toString(), GuiZeroModeType.IMPORTANT);
         ioException2.printStackTrace();
      }
   }

   public static final void writeString3(String str) {
      
      
      
      nameText = str;

      try {
         ZeroDayClient.configManager.updateString(str);
         new Thread(ConfigCommand::updateState).start();
      } catch (IOException ioException3) {
         
         
         GuiZeroCustomUtil.handleString2("Error Saving Config", ioException3.toString(), GuiZeroModeType.IMPORTANT);
         ioException3.printStackTrace();
      }
   }

   private static final void updateState() {
      
      ZeroDayClient.initialize3();
   }

   
}
