package intent.zeroday.util.module;
import baritone.api.process.IGetToBlockProcess;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.utils.BaritoneMinecraftUtil;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.WindowClickHelper;


import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;

public final class AutoPlayMinecraftUtil {
   public static Minecraft minecraft = Minecraft.getMinecraft();
   public static TimerUtil timerUtil = new TimerUtil();
   public static List<WindowClickHelper> entries = new ArrayList<>();
   public static int thePlayer;
   public static boolean hasStack;

   public static final int resolveIndex(Item item2) {
      int value = 0;

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack != null && stack.getItem() == item2) {
            value += stack.stackSize;
         }
      }

      return value;
   }

   public static final int resolveIndex2(Item item3) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack2 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack2 != null && stack2.getItem() == item3) {
            return idx;
         }
      }

      return -1;
   }

   public static final int getIndex() {
      
      

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack3 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack3 != null && TileEntityFurnace.isItemFuel(stack3)) {
            return idx;
         }
      }

      return -1;
   }

   public static final void handleIndex(int value, int value2) {
      
      
      minecraft.playerController.windowClick(minecraft.thePlayer.inventoryContainer.windowId, value, value2, 2, minecraft.thePlayer);
   }

   public static final int resolveIndex3(Item item4) {
      int value = 0;

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack4 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack4 != null && stack4.getItem() == item4) {
            value += stack4.stackSize;
         }
      }

      if (minecraft.thePlayer.inventory.getItemStack() != null && minecraft.thePlayer.inventory.getItemStack().getItem() == item4) {
         value += minecraft.thePlayer.inventory.getItemStack().stackSize;
      }

      return value;
   }

   public static final boolean canAcceptItem(Item item5) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (hasStack) {
         if (minecraft.currentScreen == null
            && minecraft.objectMouseOver != null
            && minecraft.objectMouseOver.getBlockPos() != null
            && (
               minecraft.theWorld.getBlockState(minecraft.objectMouseOver.getBlockPos()).getBlock() == Blocks.furnace
                  || minecraft.theWorld.getBlockState(minecraft.objectMouseOver.getBlockPos()).getBlock() == Blocks.lit_furnace
            )) {
            minecraft.rightClickMouse();
         }

         if (!(minecraft.currentScreen instanceof GuiFurnace) || minecraft.currentScreen == null) {
            if (!getGetToBlockProcess().isActive2()) {
               getGetToBlockProcess().updateBlockArray(Blocks.furnace, Blocks.lit_furnace);
               if (!getGetToBlockProcess().isActive3() && resolveIndex3(Item.getItemFromBlock(Blocks.furnace)) > 0) {
                  handleIndex(resolveIndex2(Item.getItemFromBlock(Blocks.furnace)), 0);
                  BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getPathingBehavior2().isActive();
                  BaritoneMinecraftUtil.handleBlock(Blocks.furnace, 2);
               }
            }

            return true;
         }

         if (minecraft.currentScreen == null) {
            return false;
         }

         if (!(minecraft.currentScreen instanceof GuiFurnace)) {
            return false;
         }

         if (thePlayer <= entries.size() && timerUtil.hasReached(50.0F)) {
            if (thePlayer < entries.size()) {
               WindowClickHelper windowClickHelper = entries.get(thePlayer);
               minecraft.playerController
                  .windowClick(
                     getIndex2(),
                     windowClickHelper.count > 2 ? windowClickHelper.count - 6 : windowClickHelper.count,
                     windowClickHelper.count4,
                     windowClickHelper.count2,
                     minecraft.thePlayer
                  );
            }

            thePlayer++;
            timerUtil.reset();
         }

         if (thePlayer >= entries.size()
            && ((GuiContainer)minecraft.currentScreen).inventorySlots.getSlot(2).getStack() != null
            && timerUtil.hasReached(50.0F)) {
            minecraft.playerController.windowClick(getIndex2(), 2, 0, 1, minecraft.thePlayer);
            timerUtil.reset();
         }

         if (thePlayer >= entries.size()
            && ((GuiContainer)minecraft.currentScreen).inventorySlots.getSlot(2).getStack() == null
            && ((GuiContainer)minecraft.currentScreen).inventorySlots.getSlot(0).getStack() == null) {
            hasStack = false;
            thePlayer = 0;
            timerUtil.reset();
            entries.clear();
            if (minecraft.currentScreen != null && minecraft.currentScreen instanceof GuiContainer) {
               ((GuiContainer)minecraft.currentScreen).onGuiClosed();
            }

            minecraft.displayGuiScreen(null);
            return true;
         }
      }

      if (minecraft.currentScreen == null) {
         hasStack = false;
         thePlayer = 0;
         timerUtil.reset();
         entries.clear();
      }

      if (hasStack) {
         return true;
      }

      if (canAcceptItem2(item5)) {
         ItemStack stack5 = resolveItemStack3(item5);
         if (stack5 == null) {
            return false;
         }

         hasStack = true;
         timerUtil.reset();
         entries.clear();
         int value = resolveIndex2(stack5.getItem());
         int value2 = getIndex3();
         if (value2 == -1) {
            return false;
         }

         entries.add(new WindowClickHelper(0, value, 0, 0));
         entries.add(new WindowClickHelper(0, 0, 0, 0));
         entries.add(new WindowClickHelper(0, value2, 0, 0));
         if (getItemStack().stackSize == 1) {
            entries.add(new WindowClickHelper(0, 1, 0, 0));
         } else {
            for (int idx = 0; idx < Math.ceil(stack5.stackSize / (TileEntityFurnace.getItemBurnTime(getItemStack()) / 200.0F)); idx++) {
               entries.add(new WindowClickHelper(0, 1, 1, 0));
            }
         }

         entries.add(new WindowClickHelper(0, value2, 0, 0));
         timerUtil.reset();
      }

      return false;
   }

   public static final boolean canAcceptItem2(Item item6) {
      
      
      ArrayList newArrayList = Lists.newArrayList();

      for (Entry mapEntry : FurnaceRecipes.instance().getSmeltingList().entrySet()) {
         if (((ItemStack)mapEntry.getValue()).getItem() == item6 && mapEntry.getKey() != null && !newArrayList.contains(((ItemStack)mapEntry.getKey()).getItem())) {
            newArrayList.add(((ItemStack)mapEntry.getKey()).getItem());
         }
      }

      for (Item item7 : (java.lang.Iterable<net.minecraft.item.Item>) (java.lang.Iterable<?>) (newArrayList)) {
         if (resolveIndex3(item7) < 1) {
            return false;
         }
      }

      return getItemStack2() != null;
   }

   public static final int resolveIndex4(Item item8) {
      
      

      int value;
      for (value = 36; value <= 44; value++) {
         ItemStack stack6 = minecraft.thePlayer.inventoryContainer.getSlot(value).getStack();
         if (stack6 != null && stack6.getItem() == item8 && stack6.isStackable() || stack6 == null) {
            return value;
         }
      }

      return value;
   }

   public static final ItemStack getItemStack() {
      
      
      
      ItemStack stack7 = null;

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack8 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack8 != null && TileEntityFurnace.isItemFuel(stack8)) {
            if (stack7 == null) {
               stack7 = stack8;
            } else if (TileEntityFurnace.getItemBurnTime(stack7) < TileEntityFurnace.getItemBurnTime(stack8)) {
               stack7 = stack8;
            }
         }
      }

      return stack7;
   }

   public static final int getIndex2() {
      return ((GuiContainer)minecraft.currentScreen).inventorySlots.windowId;
   }

   public static final IGetToBlockProcess getGetToBlockProcess() {
      return BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getGetToBlockProcess();
   }

   public static final ItemStack resolveItemStack(int value) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack9 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (idx == value) {
            return stack9;
         }
      }

      return null;
   }

   public static final ItemStack resolveItemStack2(Item item9) {
      for (Entry mapEntry : FurnaceRecipes.instance().getSmeltingList().entrySet()) {
         if (((ItemStack)mapEntry.getValue()).getItem() == item9) {
            return (ItemStack)mapEntry.getKey();
         }
      }

      return null;
   }

   public static final int resolveIndex5(Item item10) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack10 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack10 != null && stack10.getItem() == item10 && stack10.stackSize < 64 || stack10 == null) {
            return idx;
         }
      }

      return -1;
   }

   public static final ItemStack resolveItemStack3(Item item11) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack11 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack11 != null) {
            for (Entry mapEntry : FurnaceRecipes.instance().getSmeltingList().entrySet()) {
               if (((ItemStack)mapEntry.getValue()).getItem() == item11 && ((ItemStack)mapEntry.getKey()).getItem() == stack11.getItem()) {
                  return stack11;
               }
            }
         }
      }

      return null;
   }

   public static final boolean isActive() {
      return minecraft.currentScreen != null && minecraft.currentScreen instanceof GuiFurnace;
   }

   public static final ItemStack getItemStack2() {
      
      

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack12 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack12 != null && TileEntityFurnace.isItemFuel(stack12)) {
            return stack12;
         }
      }

      return null;
   }

   public static final int resolveIndex6(Item item12) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack13 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack13 != null) {
            for (Entry mapEntry : FurnaceRecipes.instance().getSmeltingList().entrySet()) {
               if (((ItemStack)mapEntry.getValue()).getItem() == item12 && ((ItemStack)mapEntry.getKey()).getItem() == stack13.getItem()) {
                  return idx;
               }
            }
         }
      }

      return -1;
   }

   public static final int getIndex3() {
      
      
      
      ItemStack stack14 = null;
      int value = -1;

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack15 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack15 != null && TileEntityFurnace.isItemFuel(stack15)) {
            if (stack14 == null) {
               stack14 = stack15;
               value = idx;
            } else if (TileEntityFurnace.getItemBurnTime(stack14) < TileEntityFurnace.getItemBurnTime(stack15)) {
               stack14 = stack15;
               value = idx;
            }
         }
      }

      return value;
   }
}
