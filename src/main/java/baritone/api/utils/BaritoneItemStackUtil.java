package baritone.api.utils;
import baritone.api.event.BaritoneTickEvent;
import baritone.api.event.BaritoneTickType;
import intent.zeroday.util.AbstractListHelper;
import intent.zeroday.util.ItemStackUtil;


import baritone.pathing.BaritoneCore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;

public final class BaritoneItemStackUtil extends BaritoneBaritoneApiUtil {
   public static ItemStack itemStack = new ItemStack((Item)null);

   private int resolveIndex(Block block2, Class targetClass) {
      
      
      AbstractListHelper abstractListHelper = new AbstractListHelper<>(Arrays.asList((Object[])this.playerContext.player().inventory.mainInventory), ItemStack.class);
      int value = -1;
      double amountD = (-1.0);

      for (int idx = 0; idx < abstractListHelper.size(); idx++) {
         ItemStack stack = (ItemStack)abstractListHelper.get(idx);
         if (!ItemStackUtil.canAcceptItemStack(stack) && targetClass.isInstance(stack.getItem())) {
            double amountD2 = BaritoneEntityPlayerSP.resolveDistance4(stack, block2.getDefaultState());
            if (amountD2 > amountD) {
               amountD = amountD2;
               value = idx;
            }
         }
      }

      return value;
   }

   private static final boolean canAcceptItem(Item item2, ItemStack stack2) {
      return item2.equals(stack2.getItem());
   }

   private static final boolean canAcceptBlockState(IBlockState state2, ItemStack stack3) {
      return stack3.getItem() instanceof ItemBlock && ((ItemBlock)stack3.getItem()).getBlock().equals(state2.getBlock());
   }

   public boolean canAcceptFlag(boolean enabled, int posX, int posY, int posZ) {
      
      
      IBlockState state3 = this.baritoneCore.getBuilderProcess().resolveBlockState4(posX, posY, posZ);
      if (state3 != null && this.canAcceptFlag2(enabled, (ItemStack stack6) -> BaritoneItemStackUtil.canAcceptBlockState(state3, stack6))) {
         return true;
      }

      for (Item item3 : BaritoneCore.getBaritoneSettings().acceptableThrowawayItems.value) {
         if (this.canAcceptFlag2(enabled, (ItemStack stack7) -> BaritoneItemStackUtil.canAcceptItem2(item3, stack7))) {
            return true;
         }
      }

      return false;
   }

   private void handleIndex(int value, int value2) {
      
      
      this.playerContext
         .playerController()
         .resolveItemStack(
            this.playerContext.player().inventoryContainer.windowId,
            value < 9 ? value + 36 : value,
            value2,
            2,
            this.playerContext.player()
         );
   }

   @Override
   public void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
      
      
      if (BaritoneCore.getBaritoneSettings().allowInventory.value) {
         if (baritoneTickEvent.getBaritoneTickType() != BaritoneTickType.OUT) {
            if (this.playerContext.player().openContainer == this.playerContext.player().inventoryContainer) {
               if (this.getIndex() >= 9) {
                  this.handleIndex(this.getIndex(), 8);
               }

               int value = this.resolveIndex(Blocks.stone, ItemPickaxe.class);
               if (value >= 9) {
                  this.handleIndex(value, 0);
               }
            }
         }
      }
   }

   public boolean canAcceptFlag2(boolean enabled, Predicate<? super ItemStack> predicate) {
      EntityPlayerSP player = this.playerContext.player();

      for (byte byteData = 0; byteData < 9; byteData++) {
         ItemStack stack4 = player.inventory.mainInventory[byteData];
         if (stack4 != null && stack4.getItem() != null && predicate.test(stack4)) {
            if (enabled) {
               player.inventory.currentItem = byteData;
            }

            return true;
         }
      }

      return false;
   }

   private static final boolean canAcceptItem2(Item item4, ItemStack stack5) {
      return item4.equals(stack5.getItem());
   }

   public void handleIndex2(int value, Predicate predicate2) {
      
      
      OptionalInt optionalInt = this.resolveOptionalInt(predicate2);
      if (optionalInt.isPresent()) {
         this.handleIndex(value, optionalInt.getAsInt());
      }
   }

   public BaritoneItemStackUtil(BaritoneCore baritone) {
      super(baritone);
   }

   private int getIndex() {
      AbstractListHelper abstractListHelper2 = new AbstractListHelper<>(Arrays.asList((Object[])this.playerContext.player().inventory.mainInventory), ItemStack.class);

      for (int idx = 0; idx < abstractListHelper2.size(); idx++) {
         if (abstractListHelper2.get(idx) != null && BaritoneCore.getBaritoneSettings().acceptableThrowawayItems.value.contains(((ItemStack)abstractListHelper2.get(idx)).getItem())) {
            return idx;
         }
      }

      return -1;
   }

   public OptionalInt resolveOptionalInt(Predicate<Integer> predicate3) {
      
      ArrayList list = new ArrayList();

      for (int idx = 1; idx < 8; idx++) {
         if (this.playerContext.player().inventory.mainInventory[idx] == null && !predicate3.test(idx)) {
            list.add(idx);
         }
      }

      if (list.isEmpty()) {
         for (int idx2 = 1; idx2 < 8; idx2++) {
            if (!predicate3.test(idx2)) {
               list.add(idx2);
            }
         }
      }

      return list.isEmpty() ? OptionalInt.empty() : OptionalInt.of((Integer)list.get(new Random().nextInt(list.size())));
   }

   public boolean isActive() {
      for (Item item5 : BaritoneCore.getBaritoneSettings().acceptableThrowawayItems.value) {
         if (this.canAcceptFlag2(false, (ItemStack stack8) -> BaritoneItemStackUtil.canAcceptItem(item5, stack8))) {
            return true;
         }
      }

      return false;
   }
}
