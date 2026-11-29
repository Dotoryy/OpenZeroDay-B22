package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventBlockCollisionEvent;
import intent.zeroday.event.impl.EventPushOutOf;
import intent.zeroday.event.impl.EventPlayerLivingUtil;
import intent.zeroday.event.impl.EventPlayerIsEntity;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.util.AxisAlignedBB;

public final class HclipCommand extends Command {
   private transient double coordVal = 0.5;
   
   private transient double coordVal2 = 0.5;
   
   
   private transient TimerUtil timerUtil = new TimerUtil();

   public void onPushOutOf(EventPushOutOf eventPushOutOf) {
      eventPushOutOf.setCancelled(true);
   }

   

   

   public void onBlockCollision(EventBlockCollisionEvent eventBlockCollisionEvent) {
      if (eventBlockCollisionEvent.getAxisAlignedBB() != null && eventBlockCollisionEvent.getAxisAlignedBB().maxY > Minecraft.getMinecraft().thePlayer.boundingBox.minY) {
         eventBlockCollisionEvent.setAxisAlignedBB((AxisAlignedBB)null);
      }
   }

   @Override
   public String getName() {
      return "hclip";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hclip <x/z> <value> | move <blocks>";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Clip Horizontally";
   }

   public void onPlayerLivingUtil(EventPlayerLivingUtil eventPlayerLivingUtil) {
      if (this.timerUtil.hasTimeElapsed(100L, false)) {
         EventBus.unregister(this);
      }
   }

   private void onPlayerIsEntity(EventPlayerIsEntity eventPlayerIsEntity) {
      eventPlayerIsEntity.setCancelled(true);
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("move");
      boolean enabled3;
      if (enabled2) {
            EventBus.register(this);
            this.timerUtil.reset();
            enabled = true;
            String str3 = textArr[1];
            float amountF = Float.parseFloat(str3);
            double yaw = Minecraft.getMinecraft().thePlayer.rotationYaw;
            Minecraft.getMinecraft()
               .thePlayer
               .setEntityBoundingBox(
                  Minecraft.getMinecraft()
                     .thePlayer
                     .getEntityBoundingBox()
                     .offset(
                        Float.parseFloat(str3) * Math.cos(Math.toRadians(yaw + (90.0))),
                        0.0,
                        Float.parseFloat(str3) * Math.sin(Math.toRadians(yaw + (90.0)))
                     )
               );
            ZeroDayClient.updateString2("HClipped: " + str3 + " Blocks");
         }

         enabled3 = textArr[0].equalsIgnoreCase("x");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            enabled = true;
            String str4 = textArr[1];
            float amountF2 = Float.parseFloat(str4);
            Minecraft.getMinecraft()
               .thePlayer
               .setEntityBoundingBox(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().offset(amountF2, 0.0, 0.0));
            ZeroDayClient.updateString2("HClipped: " + str4 + " Blocks X");
         }

         enabled5 = textArr[0].equalsIgnoreCase("z");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            enabled = true;
            String str5 = textArr[1];
            float amountF3 = Float.parseFloat(str5);
            Minecraft.getMinecraft()
               .thePlayer
               .setEntityBoundingBox(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().offset(0.0, 0.0, amountF3));
            ZeroDayClient.updateString2("HClipped: " + str5 + " Blocks Z");
         }

         enabled7 = enabled;

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (!enabled8) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hclip <x/z> <value> | move <blocks>");
         }

         enabled9 = textArr[0].equalsIgnoreCase("help");

      if (enabled9) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hclip <x/z> <value> | move <blocks>");
      }
   }
}
