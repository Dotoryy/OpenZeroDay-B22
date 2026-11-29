package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;

public final class DamageCommand extends Command {
   
   
   
   public transient Minecraft minecraft = Minecraft.getMinecraft();

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      ZeroDayClient.updateString2("Damaged: " + Float.parseFloat(textArr[0]));
      
      CommandManager.updateState2();
      if (this.minecraft.thePlayer != null) {
         for (int idx = 0; idx < 70.0F * Float.parseFloat(textArr[0]); idx++) {
            this.minecraft
               .thePlayer
               .sendQueue
               .addToSendQueue(
                  new C04PacketPlayerPosition(
                     this.minecraft.thePlayer.posX, this.minecraft.thePlayer.posY + (0.06), this.minecraft.thePlayer.posZ, false
                  )
               );
            this.minecraft
               .thePlayer
               .sendQueue
               .addToSendQueue(
                  new C04PacketPlayerPosition(this.minecraft.thePlayer.posX, this.minecraft.thePlayer.posY, this.minecraft.thePlayer.posZ, false)
               );
         }

         this.minecraft
            .thePlayer
            .sendQueue
            .addToSendQueue(
               new C04PacketPlayerPosition(
                  this.minecraft.thePlayer.posX, this.minecraft.thePlayer.posY + (0.1), this.minecraft.thePlayer.posZ, false
               )
            );
      }

      ZeroDayClient.minecraft
         .thePlayer
         .sendQueue
         .addToSendQueue(
            new C04PacketPlayerPosition(
               ZeroDayClient.minecraft.thePlayer.posX, ZeroDayClient.minecraft.thePlayer.posY, ZeroDayClient.minecraft.thePlayer.posZ, true
            )
         );
      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "damage <amount>");
      }
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "damage <amount>";
   }

   @Override
   public String getName() {
      return "damage";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Damage yourself by spoofing fall";
   }

   

   


   

   
}
