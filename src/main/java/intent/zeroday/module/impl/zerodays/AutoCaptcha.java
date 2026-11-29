package intent.zeroday.module.impl.zerodays;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventChat;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class AutoCaptcha extends Module {
   public static boolean activeState = false;

   @Override
   public void onDisable() {
   }

   @Override
   public void onEnable() {
   }

   public AutoCaptcha() {
      super("AutoCaptcha", "Complete CaptchaX challenges automatically.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateState13();
   }

   public void onChat(EventChat eventChat) {
      
      
      
      
      
      
      String unformattedText = eventChat.iChatComponent.getUnformattedText();
      boolean enabled = unformattedText.contains("Please reverse the letters of the following code");
         if (enabled) {
            int value = unformattedText.indexOf("Please reverse the letters of the following code");
         }

         boolean enabled2 = unformattedText.contains("Please \u00a76sneak");
         if (enabled2) {
            mc.gameSettings.keyBindSneak.pressed = true;
            this.resetState2();
         }

         boolean enabled3 = unformattedText.contains("Please \u00a76jump");
         if (enabled3 && mc.thePlayer.onGround) {
            mc.thePlayer.jump();
            this.resetState2();
         }

         boolean enabled4 = unformattedText.contains("Please \u00a76drop");
         if (enabled4) {
            mc.thePlayer.dropOneItem(GuiScreen.isCtrlKeyDown());
            this.resetState2();
         }

         boolean enabled5 = unformattedText.contains("Please move to the \u00a76");
         if (enabled5) {
            int value2 = Integer.valueOf("" + unformattedText.split("Please move to the \u00a76")[1].charAt(0));
            mc.thePlayer.inventory.currentItem = value2 - 1;
            this.resetState2();
         }

         label132: {
            if (!unformattedText.contains("Click on the \u00a76")) {
               boolean enabled6 = unformattedText.contains("Please click on the \u00a76");
               if (!enabled6) {
                  break label132;
               }
            }

            String str = unformattedText.split("on the \u00a76")[1].split("\u00a7")[0];
            String str2 = str;
            if (Minecraft.getMinecraft().currentScreen != null && Minecraft.getMinecraft().currentScreen instanceof GuiChest) {
               GuiChest guiChest = (GuiChest)Minecraft.getMinecraft().currentScreen;

               for (int idx = 0; idx < guiChest.lowerChestInventory.getSizeInventory(); idx++) {
                  ItemStack stack = guiChest.lowerChestInventory.getStackInSlot(idx);
                  if (stack.getDisplayName().equalsIgnoreCase(str2)) {
                     mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, idx, 0, 0, mc.thePlayer);
                     mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, idx, 0, 0, mc.thePlayer);
                     this.resetState2();
                  }
               }
            }
         }

         boolean enabled7 = unformattedText.contains("numbers: \u00a76");
         if (enabled7) {
            String str3 = unformattedText.split("numbers: \u00a76")[1].split("\u00a7")[0];
            String[] textArr = str3.split("  ");
            int[] intValArr = new int[3];
            int value3 = 0;
            String[] textArr2 = textArr;
            int length = textArr.length;

            for (int idx2 = 0; idx2 < length; idx2++) {
               String str4 = textArr2[idx2];
               intValArr[value3] = Integer.valueOf(str4);
               value3++;
            }

            Arrays.sort(intValArr);
            String str5 = "";
            int[] intValArr2 = intValArr;
            int length2 = intValArr.length;

            for (int idx3 = 0; idx3 < length2; idx3++) {
               int value4 = intValArr2[idx3];
               str5 = str5 + value4 + " ";
            }

            str5 = str5.substring(0, str5.length() - 1);
            ZeroDayClient.updateString(str5);
            this.resetState2();
         }

         boolean enabled8 = unformattedText.contains("Please solve the following equation: \u00a76");
         if (enabled8) {
            String str6 = unformattedText.split("Please solve the following equation: \u00a76")[1].split("\u00a7")[0];
            if (str6.contains("+")) {
               ZeroDayClient.updateString("" + (Integer.valueOf(str6.split(" ")[0]) + Integer.valueOf(str6.split(" ")[2])));
               this.resetState2();
            }

            if (str6.contains("-")) {
               ZeroDayClient.updateString("" + (Integer.valueOf(str6.split(" ")[0]) - Integer.valueOf(str6.split(" ")[2])));
               this.resetState2();
            }
         }

         boolean enabled9 = unformattedText.contains("Type what (\u00a7r\u00a7");
         if (enabled9) {
            char charCode = unformattedText.split("Type what \\(\u00a7r\u00a7")[1].charAt(0);
            switch (charCode) {
               case '0':
                  ZeroDayClient.updateString("black");
                  break;
               case '1':
                  ZeroDayClient.updateString("dark blue");
                  break;
               case '2':
                  ZeroDayClient.updateString("dark green");
                  break;
               case '3':
                  ZeroDayClient.updateString("dark turquoise");
                  break;
               case '4':
                  ZeroDayClient.updateString("dark red");
                  break;
               case '5':
                  ZeroDayClient.updateString("purple");
                  break;
               case '6':
                  ZeroDayClient.updateString("orange");
                  break;
               case '7':
                  ZeroDayClient.updateString("light gray");
                  break;
               case '8':
                  ZeroDayClient.updateString("dark gray");
                  break;
               case '9':
                  ZeroDayClient.updateString("light blue");
                  break;
               case 'a':
                  ZeroDayClient.updateString("light green");
                  break;
               case 'b':
                  ZeroDayClient.updateString("light turquoise");
                  break;
               case 'c':
                  ZeroDayClient.updateString("light red");
                  break;
               case 'd':
                  ZeroDayClient.updateString("magenta");
                  break;
               case 'e':
                  ZeroDayClient.updateString("light yellow");
                  break;
               case 'f':
                  ZeroDayClient.updateString("white");
            }

            this.resetState2();
         }

         boolean enabled10 = unformattedText.contains("on the different item");
         if (enabled10 && Minecraft.getMinecraft().currentScreen != null && Minecraft.getMinecraft().currentScreen instanceof GuiChest) {
            GuiChest guiChest2 = (GuiChest)Minecraft.getMinecraft().currentScreen;

            for (int idx4 = 0; idx4 < guiChest2.lowerChestInventory.getSizeInventory(); idx4++) {
               ItemStack stack2 = guiChest2.lowerChestInventory.getStackInSlot(idx4);
               if (stack2.getItem() == Item.getItemFromBlock(Blocks.emerald_block)) {
                  mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, idx4, 0, 0, mc.thePlayer);
                  mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, idx4, 0, 0, mc.thePlayer);
                  this.resetState2();
               }
            }
         }

         if (unformattedText.contains("Please reverse the letters of the following code: \u00a76")) {
            StringBuilder builder = new StringBuilder();
            builder.append(unformattedText.split("Please reverse the letters of the following code: \u00a76")[1].split("\u00a7")[0]);
            builder = builder.reverse();
            ZeroDayClient.updateString(builder.toString());
            this.resetState2();
         }
   }
}
