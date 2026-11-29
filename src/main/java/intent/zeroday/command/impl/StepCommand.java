package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.movement.Step;

public final class StepCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "step mode <legit/old/spider/2blockncp>";
   }

   

   


   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Step Settings";
   }

   @Override
   public String getName() {
      return "step";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("mode");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("old")) {
               ((Step)ZeroDayClient.resolveModule("Step")).blockncpModeSetting.canAcceptString("Old");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Step Mode: Old");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("legit")) {
               ((Step)ZeroDayClient.resolveModule("Step")).blockncpModeSetting.canAcceptString("Legit");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Step Mode: Legit");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("spider")) {
               ((Step)ZeroDayClient.resolveModule("Step")).blockncpModeSetting.canAcceptString("Spider");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Step Mode: Spider");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("2blockncp")) {
               ((Step)ZeroDayClient.resolveModule("Step")).blockncpModeSetting.canAcceptString("2BlockNCP");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Step Mode: 2BlockNCP");
               CommandManager.updateState2();
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "step mode <legit/old/spider/2blockncp>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "step mode <legit/old/spider/2blockncp>");
      }
   }
}
