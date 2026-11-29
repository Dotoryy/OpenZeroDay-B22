package intent.zeroday.command.impl;

import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C01PacketChatMessage;

public final class SayCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "say";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new C01PacketChatMessage(str2.split("say ")[1]));
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Echoes what you say without triggering client commands";
   }

   

   @Override
   public String getName() {
      return "say";
   }

   
}
