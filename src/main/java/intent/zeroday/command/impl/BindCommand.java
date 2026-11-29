package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import java.util.ArrayList;
import org.lwjgl.input.Keyboard;

public final class BindCommand extends Command {
   
   
   

   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Allows user to change keybind of module";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      if (textArr[0].equalsIgnoreCase("del")) {
         enabled = true;

         for (Module module2 : ZeroDayClient.getModules()) {
            if (module2.getName().equalsIgnoreCase(textArr[1])) {
               module2.setKeyBind(0);
               ZeroDayClient.updateString2("\u00a7a" + module2.getName() + "\u00a7f has been unbound");
            }
         }
      } else if (textArr[0].equalsIgnoreCase("clear")) {
         enabled = true;

         for (Module module3 : ZeroDayClient.getModules()) {
            module3.setKeyBind(0);
         }

         ZeroDayClient.updateString2("All keys cleared");
      } else if (textArr[0].equalsIgnoreCase("list")) {
         enabled = true;
         ArrayList list = new ArrayList();

         for (Module module4 : ZeroDayClient.getModules()) {
            if (module4.getKeyBind() != 0) {
               list.add("\u00a7f[\u00a7a" + module4.getName() + " \u00a7f: \u00a7a" + Keyboard.getKeyName(module4.getKeyBind()) + "\u00a7f]");
            }
         }

         ZeroDayClient.updateString2("Binds: " + String.valueOf(list).replace("]]", "]").replace("[\u00a7f[", "[").replace(",", ""));
         list.clear();
      } else {
         textArr[1] = textArr[1].toUpperCase();
         int keyIndex = Keyboard.getKeyIndex(textArr[1]);
         enabled = true;
         boolean enabled2 = false;

         for (Module module5 : ZeroDayClient.getModules()) {
            if (textArr[0].equalsIgnoreCase(module5.getName())) {
               module5.setKeyBind(Keyboard.getKeyIndex(Keyboard.getKeyName(keyIndex)));
               enabled2 = true;
               ZeroDayClient.updateString2("\u00a7a" + module5.getName() + "\u00a7f has been bound to " + textArr[1]);
               break;
            }
         }

         if (!enabled2) {
            ZeroDayClient.updateString2("Couldn't find module \"" + textArr[0] + "\"");
         }
      }

      if (!enabled) {
         ZeroDayClient.updateString2("Usage: " + this.getSyntax());
      }
   }

   @Override
   public String getName() {
      return "bind";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bind <Module> <Key> | .bind del <Module> | .bind clear | .bind list";
   }
}
