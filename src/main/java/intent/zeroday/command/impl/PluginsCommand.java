package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.util.TimerUtil;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;

public final class PluginsCommand extends Command {
   
   
   private transient boolean hasMatches;
   private transient TimerUtil timerUtil = new TimerUtil();
   

   @Override
   public String getName() {
      return "plugins";
   }

   public PluginsCommand() {
      this.hasMatches = false;
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "plugins";
   }

   public void onPacket(EventPacket eventPacket) {
      
      
      
      if (eventPacket.getPacket() instanceof S3APacketTabComplete && this.hasMatches && !this.timerUtil.hasTimeElapsed(10000L, true)) {
         S3APacketTabComplete s3APacketTabComplete = (S3APacketTabComplete)eventPacket.getPacket();
         ArrayList list = new ArrayList();
         String[] textArr = s3APacketTabComplete.getMatches();

         for (String str : textArr) {
            String[] textArr2 = str.split(":");
            String replaceAll;
            if (textArr2.length > 1 && !list.contains(replaceAll = textArr2[0].replaceAll("/", ""))) {
               list.add(replaceAll);
            }
         }

         

         for (String str2 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
            
         }

         if (list.size() > 1) {
            ZeroDayClient.updateString2("\u00a7aSuccess, Found Plugins\u00a7f: " + list);
         }

         if (list.size() < 1) {
            ZeroDayClient.updateString2("\u00a7cFailed\u00a7f, this server is incompatible with the .plugins exploit.");
            ZeroDayClient.updateString2("Trying alternate method...");
            ZeroDayClient.updateString("/bukkit:plugins");
         }

         this.hasMatches = false;
      }
   }

   

   @Override
   public String getDescription(long timestampMs) {
      return "Displays plugin list";
   }

   

   @Override
   public void execute(String str, String[] textArr3, String str2) throws Exception {
      
      
      
      EventBus.register(this);
      ZeroDayClient.updateString2("Attempting to scrape Plugin List...");
      Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete("/"));
      this.hasMatches = true;
      this.timerUtil.reset();
   }
}
