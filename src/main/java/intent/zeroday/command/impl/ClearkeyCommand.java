package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import org.lwjgl.input.Keyboard;

public final class ClearkeyCommand extends Command {
   
   
   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "clearkey [Key]";
   }

   


   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      if (!textArr[0].isEmpty()) {
         textArr[0] = textArr[0].toUpperCase();
         int keyIndex = Keyboard.getKeyIndex(textArr[0]);
         enabled = true;
         int value = 0;

         for (Module module2 : ZeroDayClient.getModules()) {
            if (module2.keyBind == keyIndex) {
               module2.setKeyBind(0);
               value++;
            }
         }

         ZeroDayClient.updateString2("\u00a7aCleared " + value + " modules' binds for key " + textArr[0]);
      }

      if (!enabled) {
         ZeroDayClient.updateString2("Usage: " + this.getSyntax());
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Allows user to clear the binds associated with a key";
   }

   @Override
   public String getName() {
      return "clearkey";
   }

   
}
