package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.meme.Speak;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.File;
import java.util.Arrays;

public final class SpeakCommand extends Command {
   
   
   

   


   

   @Override
   public String getName() {
      return "speak";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change AutoSpeak Settings";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      boolean enabled = false;
      if (textArr[0].equalsIgnoreCase("normal")) {
         enabled = true;
         
         
         ((Speak)ZeroDayClient.resolveModule("Speak")).globalSetting.setEnabled(false);
         
         
         ZeroDayClient.updateString2("Speak: Normal");
         CommandManager.updateState2();
      }

      if (textArr[0].equalsIgnoreCase("global")) {
         ((Speak)ZeroDayClient.resolveModule("Speak")).globalSetting.setEnabled(true);
         
         enabled = true;
         
         ZeroDayClient.updateString2("Speak: Global");
         CommandManager.updateState2();
      }

      if (textArr[0].equalsIgnoreCase("add") && !textArr[1].isEmpty()) {
         Speak speak = (Speak)ZeroDayClient.resolveModule("Speak");
         if (!Speak.copyOnWriteArrayList.contains(textArr[1])) {
            speak = (Speak)ZeroDayClient.resolveModule("Speak");
            Speak.copyOnWriteArrayList.add(textArr[1]);
            ZeroDayClient.updateString2("Added \"" + textArr[1] + "\" to the custom speech list");
            
            
            File file = GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages");
            Speak speak2 = (Speak)ZeroDayClient.resolveModule("Speak");
            GuiFalseZeroDevelop.writeFile(file, Speak.copyOnWriteArrayList, true);
         } else {
            ZeroDayClient.updateString2("\"" + textArr[1] + "\" is already in custom speech list");
         }

         enabled = true;
      }

      if (textArr[0].equalsIgnoreCase("remove") && !textArr[1].isEmpty()) {
         Speak speak3 = (Speak)ZeroDayClient.resolveModule("Speak");
         if (Speak.copyOnWriteArrayList.contains(textArr[1])) {
            speak3 = (Speak)ZeroDayClient.resolveModule("Speak");
            Speak.copyOnWriteArrayList.remove(textArr[1]);
            ZeroDayClient.updateString2("Removed \"" + textArr[1] + "\" from the custom speech list");
            
            
            File file2 = GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages");
            Speak speak4 = (Speak)ZeroDayClient.resolveModule("Speak");
            GuiFalseZeroDevelop.writeFile(file2, Speak.copyOnWriteArrayList, true);
         } else {
            ZeroDayClient.updateString2("\"" + textArr[1] + "\" wasn't in custom speech list");
         }

         enabled = true;
      }

      if (textArr[0].equalsIgnoreCase("clear")) {
         Speak speak5 = (Speak)ZeroDayClient.resolveModule("Speak");
         int count = Speak.copyOnWriteArrayList.size();
         speak5 = (Speak)ZeroDayClient.resolveModule("Speak");
         Speak.copyOnWriteArrayList.clear();
         ZeroDayClient.updateString2("Cleared custom speech list | Removed " + count + " phrase" + (count == 1 ? "" : "s"));
         
         
         GuiFalseZeroDevelop.writeFile(GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages"), Arrays.asList(""), true);
         enabled = true;
      }

      if (!enabled) {
         ZeroDayClient.updateString2(
            "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "speak <normal/global> | speak <add/remove> <msg> | speak clear"
         );
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2(
            "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "speak <normal/global> | speak <add/remove> <msg> | speak clear"
         );
      }
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "speak <normal/global> | speak <add/remove> <msg> | speak clear";
   }
}
