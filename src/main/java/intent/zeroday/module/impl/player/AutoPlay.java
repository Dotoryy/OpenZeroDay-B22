package intent.zeroday.module.impl.player;

import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.module.AutoPlayMinecraftUtil;
import intent.zeroday.util.module.AutoPlayMinecraftHelper;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.process.IMineProcess;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.util.BlockPos;
import net.minecraft.util.StringUtils;

public final class AutoPlay extends Module {
   public transient String unformattedText;
   public transient TimerUtil timerUtil;
   public transient NumberSetting msSetting;
   public transient ModeSetting minecraftSetting;
   public transient boolean active;
   public transient String prefix;
   public transient boolean active2;

   public boolean canAcceptBlock(Block block2) {
      return AutoPlayMinecraftHelper.resolveIndex5(Item.getItemFromBlock(block2)) > 0;
   }

   public boolean canAcceptItem(Item item2, int value) {
      return AutoPlayMinecraftHelper.resolveIndex5(item2) >= value;
   }

   public void onPacket(EventPacket eventPacket) {
      
      
      if (this.minecraftSetting.getMode().equals("Hypixel")) {
         if (eventPacket.getPacket() instanceof S3EPacketTeams) {
            String stripControlCodes = StringUtils.stripControlCodes(((S3EPacketTeams)eventPacket.getPacket()).getPrefix());
            if (stripControlCodes.equals("Mode: Normal")) {
               this.prefix = "normal";
            }

            if (stripControlCodes.equals("Mode: Insane")) {
               this.prefix = "insane";
            }

            if (stripControlCodes.equals("Mode: Mega")) {
               this.unformattedText = "mega";
               this.prefix = "normal";
            }

            if (stripControlCodes.equals("Teams left")) {
               this.unformattedText = "teams";
            }
         }

         if (eventPacket.getPacket() instanceof S45PacketTitle) {
            if (((S45PacketTitle)eventPacket.getPacket()).getMessage() == null) {
               return;
            }

            String stripControlCodes2 = StringUtils.stripControlCodes(((S45PacketTitle)eventPacket.getPacket()).getMessage().getUnformattedText());
            if ((stripControlCodes2.endsWith("YOU DIED!") || stripControlCodes2.endsWith("GAME END") || stripControlCodes2.endsWith("VICTORY!") || stripControlCodes2.endsWith("You are now a spectator!"))
               && this.unformattedText != null
               && this.prefix != null
               && this.timerUtil.hasTimeElapsed(1000L, true)) {
               GuiZeroCustomUtil.handleString(
                  "AutoPlay",
                  "Joining new "
                     + this.prefix.substring(0, 1).toUpperCase()
                     + this.prefix.substring(1)
                     + " "
                     + this.unformattedText.substring(0, 1).toUpperCase()
                     + this.unformattedText.substring(1)
                     + " game"
                     + (
                        this.msSetting.getValue() > 0.0
                           ? " in " + (float)Math.round(this.msSetting.getValue() * (10.0)) / 10000.0F + " seconds"
                           : ""
                     ),
                  2000L,
                  GuiZeroModeType.INFO
               );
               this.handlePacket(new C01PacketChatMessage("/play " + this.unformattedText + "_" + this.prefix), (int)(this.msSetting.getValue() / (50.0)));
               this.resetState2();
            }

            stripControlCodes2.contains("Normal");
            stripControlCodes2.contains("Insane");
         }

         if (eventPacket.getPacket() instanceof S02PacketChat) {
            String stripControlCodes3 = StringUtils.stripControlCodes(((S02PacketChat)eventPacket.getPacket()).getChatComponent().getUnformattedText());
            stripControlCodes3.startsWith("                                  SkyWars");
            if (stripControlCodes3.equals("Teaming is not allowed on Solo mode!")) {
               this.unformattedText = "solo";
            }
         }
      }
   }

   public boolean canAcceptItem2(Item item3) {
      return AutoPlayMinecraftHelper.resolveIndex5(item3) > 0;
   }

   @Override
   public void onDisable() {
   }

   public void updateState2() {
      
      
      
      
      if (mc.objectMouseOver != null) {
         BlockPos pos = mc.objectMouseOver.getBlockPos();
         if (pos != null) {
            Block block3 = mc.theWorld.getBlockState(pos).getBlock();
            ItemStack stack = mc.thePlayer.getCurrentEquippedItem();

            for (int idx = 0; idx < 45; idx++) {
               if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
                  ItemStack stack2 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
                  Item item4 = stack2.getItem();
                  if (item4 instanceof ItemTool) {
                     float strVsBlock = stack2.getStrVsBlock(block3);
                     float amountF = stack == null ? 1.0F : stack.getStrVsBlock(block3);
                     if (strVsBlock > amountF && idx < 36) {
                        mc.playerController.syncCurrentPlayItem();
                        AutoPlayMinecraftHelper.handleIndex(idx, mc.thePlayer.inventory.currentItem);
                        mc.playerController.syncCurrentPlayItem();
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean canAcceptBlock2(Block block4, int value) {
      return AutoPlayMinecraftHelper.resolveIndex5(Item.getItemFromBlock(block4)) >= value;
   }

   public IMineProcess getMineProcess() {
      return BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getMineProcess();
   }

   public int resolveIndex(Item item5) {
      return AutoPlayMinecraftHelper.resolveIndex5(item5);
   }

   public int resolveIndex2(Block block5) {
      return AutoPlayMinecraftHelper.resolveIndex3(Item.getItemFromBlock(block5));
   }

   public boolean canAcceptItem3(Item item6) {
      return AutoPlayMinecraftHelper.resolveIndex3(item6) > 0;
   }

   public int resolveIndex3(Block block6) {
      return AutoPlayMinecraftHelper.resolveIndex5(Item.getItemFromBlock(block6));
   }

   @Override
   public void onEnable() {
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      
      
      
      
      
      
      
      super.onMinecraft2(eventMinecraft);
      if (mc.thePlayer == null || mc.theWorld == null) {
         return;
      }
      if (!this.minecraftSetting.getMode().equals("Hypixel")) {
         this.updateState2();
         if (this.resolveIndex(Items.diamond) < 8 && this.canAcceptItem3(Items.iron_pickaxe)) {
            if (!this.getMineProcess().isActive2()) {
               this.getMineProcess().handleIndex2(32, Blocks.diamond_ore);
            }
         } else if (this.resolveIndex(Items.iron_ingot) > 8 && this.resolveIndex(Items.iron_pickaxe) < 2 && !AutoPlayMinecraftUtil.isActive()) {
            if (!AutoPlayMinecraftHelper.canAcceptItem(Items.iron_pickaxe)) {
               if (this.resolveIndex3(Blocks.planks) >= 2 && this.resolveIndex(Items.stick) < 2) {
                  AutoPlayMinecraftHelper.canAcceptItem2(Items.stick);
               }
            } else {
               AutoPlayMinecraftHelper.canAcceptItem2(Items.iron_pickaxe);
            }
         } else if (this.resolveIndex(Items.coal) > 8
            && this.resolveIndex(Items.iron_ingot) <= 16
            && this.canAcceptItem3(Item.getItemFromBlock(Blocks.furnace))) {
            if (!this.getMineProcess().isActive2()) {
               AutoPlayMinecraftUtil.canAcceptItem(Items.iron_ingot);
            }
         } else if (this.canAcceptItem3(Item.getItemFromBlock(Blocks.furnace)) && this.resolveIndex(Items.coal) <= 8) {
            if (!this.getMineProcess().isActive2()) {
               this.getMineProcess().handleIndex2(16, Blocks.coal_ore);
            }
         } else if (!this.canAcceptItem3(Item.getItemFromBlock(Blocks.furnace)) && this.resolveIndex3(Blocks.cobblestone) >= 8) {
            if (!this.getMineProcess().isActive2()) {
               AutoPlayMinecraftHelper.canAcceptItem2(Item.getItemFromBlock(Blocks.furnace));
            }
         } else if (this.canAcceptItem3(Items.stone_pickaxe) && this.resolveIndex3(Blocks.iron_ore) < 12 && this.resolveIndex(Items.iron_ingot) < 8) {
            if (!this.getMineProcess().isActive2()) {
               this.getMineProcess().handleIndex2(24, Blocks.iron_ore);
            }
         } else if (!this.canAcceptItem3(Items.stone_pickaxe) && this.resolveIndex3(Blocks.cobblestone) >= 24) {
            if (!this.getMineProcess().isActive2()) {
               if (!AutoPlayMinecraftHelper.canAcceptItem(Items.stone_pickaxe)) {
                  if (this.resolveIndex3(Blocks.planks) >= 2 && this.resolveIndex(Items.stick) < 2) {
                     AutoPlayMinecraftHelper.canAcceptItem2(Items.stick);
                  }
               } else {
                  AutoPlayMinecraftHelper.canAcceptItem2(Items.stone_pickaxe);
               }
            }
         } else if (this.canAcceptItem3(Items.wooden_pickaxe) && this.resolveIndex3(Blocks.cobblestone) < 24) {
            if (!this.getMineProcess().isActive2()) {
               this.getMineProcess().handleIndex2(32, Blocks.stone);
            }
         } else if (this.canAcceptBlock(Blocks.crafting_table)
            && !this.canAcceptItem3(Items.wooden_pickaxe)
            && AutoPlayMinecraftHelper.canAcceptItem(Items.wooden_pickaxe)
            && !this.canAcceptItem3(Items.stone_pickaxe)) {
            if (!this.getMineProcess().isActive2()) {
               if (!AutoPlayMinecraftHelper.canAcceptItem(Items.wooden_pickaxe)) {
                  if (this.resolveIndex3(Blocks.planks) >= 2 && this.resolveIndex(Items.stick) < 2) {
                     AutoPlayMinecraftHelper.canAcceptItem2(Items.stick);
                  }
               } else {
                  AutoPlayMinecraftHelper.canAcceptItem2(Items.wooden_pickaxe);
               }
            }
         } else if (!this.canAcceptBlock(Blocks.crafting_table) && this.resolveIndex3(Blocks.planks) >= 8) {
            AutoPlayMinecraftHelper.canAcceptItem2(Item.getItemFromBlock(Blocks.crafting_table));
         } else if (this.resolveIndex2(Blocks.planks) < 12 && this.resolveIndex3(Blocks.log) >= 4) {
            AutoPlayMinecraftHelper.canAcceptItem2(Item.getItemFromBlock(Blocks.planks));
         } else if (this.resolveIndex3(Blocks.planks) < 12
            && this.resolveIndex3(Blocks.log) < 8
            && !this.getMineProcess().isActive2()) {
            this.getMineProcess().handleIndex2(8, Blocks.log);
         }
      }
   }

   public AutoPlay() {
      super("AutoPlay", "Play automatically.", 0, -16640, Category.PLAYER);
      
      
      
      this.minecraftSetting = new ModeSetting("Mode", this, "Hypixel", "Minecraft");
      this.msSetting = new NumberSetting("Delay", 100.0, 0.0, 5000.0, 50.0, "ms", this);
      this.timerUtil = new TimerUtil();
      this.updateState13();
   }
}
