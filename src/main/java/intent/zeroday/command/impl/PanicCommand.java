package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import java.util.Iterator;

public final class PanicCommand extends Command {
   
   
   

   


   

   @Override
   public String getDescription(long timestampMs) {
      return "Disable all modules";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      Iterator iter = ZeroDayClient.modules.iterator();
      

      while (true) {
         Object target;
         if (!iter.hasNext()) {
            target = "Disabled all modules.";
            ZeroDayClient.updateString2("Disabled all modules.");
               return;
         } else {
            target = iter.next();
         }

         Module module2 = (Module)target;
         module2.setEnabled(false);
      }
   }

   

   @Override
   public String getName() {
      return "panic";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "panic";
   }
}
