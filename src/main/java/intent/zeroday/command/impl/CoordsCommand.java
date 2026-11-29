package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public final class CoordsCommand extends Command {
   
   
   

   

   


   

   

   @Override
   public String getName() {
      return "coords";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "coords";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      StringSelection stringSelection = new StringSelection(
         (int)Minecraft.getMinecraft().thePlayer.posX + " " + (int)Minecraft.getMinecraft().thePlayer.posY + " " + (int)Minecraft.getMinecraft().thePlayer.posZ
      );
      Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
      clipboard.setContents(stringSelection, null);
      ZeroDayClient.updateString2(
         "Your coordinates are \u00a7b"
            + (int)Minecraft.getMinecraft().thePlayer.posX
            + " "
            + (int)Minecraft.getMinecraft().thePlayer.posY
            + " "
            + (int)Minecraft.getMinecraft().thePlayer.posZ
            + "\u00a7r and were copied to clipboard!"
      );
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Copy coordinates to clipboard";
   }
}
