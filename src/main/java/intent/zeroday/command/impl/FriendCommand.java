package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.PickBlockFriendsUtil;

public final class FriendCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "friend";
   }

   


   

   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      String str3 = textArr[1];
      if (textArr[0].equalsIgnoreCase("add")) {
         String str4 = textArr[2];
         enabled = true;
         if (GuiZeroGuiZero.canAcceptString(str3)) {
            ZeroDayClient.updateString2("That person is already friended!");
         } else {
            enabled = true;
            GuiZeroGuiZero.handleString(str3, str4);
            ZeroDayClient.updateString2(String.valueOf(str3) + " added as " + str4);
            PickBlockFriendsUtil.updateState();
         }
      }

      if (textArr[0].equalsIgnoreCase("del")) {
         if (!GuiZeroGuiZero.canAcceptString(str3)) {
            enabled = true;
            ZeroDayClient.updateString2("That person is not friended!");
         } else {
            enabled = true;
            GuiZeroGuiZero.updateString(str3);
            ZeroDayClient.updateString2(String.valueOf(str3) + " removed from friends list");
            PickBlockFriendsUtil.updateState();
         }
      }

      if (!enabled) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "friend <add/del> <name> <alias>");
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "friend <add/del> <name> <alias>");
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Friend Settings";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "friend <add/del> <name> <alias>";
   }
}
