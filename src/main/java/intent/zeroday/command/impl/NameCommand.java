package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import net.minecraft.client.Minecraft;

public final class NameCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "name";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Copy username to clipboard";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      String str3 = str2;
      str3 = str2.contains("uuid") ? Minecraft.getMinecraft().session.getPlayerID() : Minecraft.getMinecraft().session.getUsername();

      String str4 = str3;
      StringSelection stringSelection = new StringSelection(str4);
      Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
      clipboard.setContents(stringSelection, null);
      ZeroDayClient.updateString2("Your username is \u00a7b" + str4 + "\u00a7r and was copied to clipboard!");
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "name";
   }

   

   
}
