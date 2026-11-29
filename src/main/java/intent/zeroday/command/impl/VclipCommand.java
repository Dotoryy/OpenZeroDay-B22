package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.Minecraft;

public final class VclipCommand extends Command {
   private transient double coordVal = 0.5;
   private transient TimerUtil timerUtil = new TimerUtil();
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Clip Vertically";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      String str3 = textArr[0];
      float amountF = Float.parseFloat(str3);
      
      Minecraft.getMinecraft().thePlayer.setEntityBoundingBox(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().offset(0.0, amountF, 0.0));
      
      ZeroDayClient.updateString2("VClipped: " + str3 + " Blocks");
      String str4 = textArr[0];
      if (!str4.equalsIgnoreCase("help")) {
            return;
         }

         str4 = "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "vclip <value>";

      ZeroDayClient.updateString2(str4);
   }

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "vclip <value>";
   }

   

   @Override
   public String getName() {
      return "vclip";
   }
}
