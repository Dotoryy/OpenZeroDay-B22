package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.util.TimerUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;

public final class AnticheatCommand extends Command {
   private transient TimerUtil timerUtil = new TimerUtil();
   private transient boolean hasTimerUtil = false;
   public transient int sendQueue;
   
   public transient List<String> entries = new ArrayList<>();
   
   public transient String empty = "";
   

   

   public void onMinecraft(EventMinecraft eventMinecraft) {
      
      
      if (Minecraft.getMinecraft().thePlayer != null) {
         if (this.timerUtil.hasTimeElapsed(4000L, false) && this.hasTimerUtil) {
            this.hasTimerUtil = false;
            if (this.entries.isEmpty()) {
               ZeroDayClient.updateString("/ncp");
               new AnticheatCommand$1(this).start();
               new AnticheatCommand$2(this).start();
               ZeroDayClient.updateString2("\u00a77No AntiCheat Detected");
               EventBus.unregister(this);
            }
         }
      }
   }

   @Override
   public String getName() {
      return "anticheat";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Displays AntiCheat";
   }

   

   public void onPacket(EventPacket eventPacket) {
      
      
      
      if (eventPacket.getPacket() instanceof S3APacketTabComplete && this.hasTimerUtil && !this.timerUtil.hasTimeElapsed(10000L, true)) {
         S3APacketTabComplete s3APacketTabComplete = (S3APacketTabComplete)eventPacket.getPacket();
         String[] textArr = s3APacketTabComplete.getMatches();
         String[] textArr2 = textArr;
         int length = textArr.length;

         for (int idx = 0; idx < length; idx++) {
            String str = textArr2[idx];
            if ((str.contains("ncp") || str.contains("nocheatplus")) && !this.entries.contains("NoCheatPlus")) {
               this.entries.add("NoCheatPlus");
            }

            if ((str.contains("aac") || str.contains("aac:aac")) && !this.entries.contains("Advanced AntiCheat")) {
               this.entries.add("Advanced AntiCheat");
            }
         }

         if (this.sendQueue >= 2 && !this.entries.isEmpty()) {
            this.entries.forEach(this::updateString);
            this.empty = this.empty.substring(0, this.empty.length() - 2);
            ZeroDayClient.updateString2("\u00a7aAntiCheat" + (this.entries.size() == 1 ? "" : "s") + " Detected: \u00a7b" + this.empty);
            this.hasTimerUtil = false;
         }

         if (this.timerUtil.hasTimeElapsed(4000L, false) && this.hasTimerUtil) {
            this.hasTimerUtil = false;
            if (this.entries.isEmpty()) {
               ZeroDayClient.updateString2("\u00a77No AntiCheat Detected");
            }
         }

         if (this.sendQueue == 0) {
            Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete("/n"));
            this.sendQueue++;
         }

         if (this.sendQueue == 1) {
            Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete("/a"));
            this.sendQueue++;
         }
      }
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "anticheat";
   }

   private void updateString(String str) {
      this.empty = this.empty + str + ", ";
   }

   

   @Override
   public void execute(String str, String[] textArr3, String str2) throws Exception {
      
      
      
      EventBus.register(this);
      this.sendQueue = 0;
      this.entries = new ArrayList<>();
      this.empty = "";
      this.hasTimerUtil = true;
      ZeroDayClient.updateString2("\u00a7aSearching for AntiCheat...");
      Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete("/"));
      this.timerUtil.reset();
   }
}
