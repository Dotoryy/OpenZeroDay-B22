package intent.zeroday.util.module;
import baritone.api.process.IGetToBlockProcess;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.utils.BaritoneMinecraftUtil;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.WindowClickHelperUtil;


import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;

public final class AutoPlayMinecraftHelper {
   public static int thePlayer;
   public static List<WindowClickHelperUtil> entries = new ArrayList<>();
   public static Minecraft minecraft = Minecraft.getMinecraft();
   public static TimerUtil timerUtil = new TimerUtil();
   public static boolean hasRecipeHeight;
   public static boolean hasCurrentScreen;

   public static final int resolveIndex(Item item2) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack != null && stack.getItem() == item2 || stack == null) {
            return idx;
         }
      }

      return -1;
   }

   public static final IGetToBlockProcess getGetToBlockProcess() {
      return BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getGetToBlockProcess();
   }

   public static final int getIndex() {
      return ((GuiContainer)minecraft.currentScreen).inventorySlots.windowId;
   }

   public static final void handleIndex(int value, int value2) {
      
      
      minecraft.playerController.windowClick(minecraft.thePlayer.inventoryContainer.windowId, value, value2, 2, minecraft.thePlayer);
   }

   public static final int resolveIndex2(ShapedRecipes shapedRecipes, Item item3) {
      int value = 0;
      ItemStack[] stackArr = shapedRecipes.recipeItems;
      int length = shapedRecipes.recipeItems.length;

      for (int idx = 0; idx < length; idx++) {
         ItemStack stack2 = stackArr[idx];
         if (stack2 != null && stack2.getItem() == item3) {
            value++;
         }
      }

      return value;
   }

   public static final int resolveIndex3(Item item4) {
      int value = 0;

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack3 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack3 != null && stack3.getItem() == item4) {
            value += stack3.stackSize;
         }
      }

      return value;
   }

   public static final IRecipe resolveRecipe(Item item5) {
      for (IRecipe iRecipe : CraftingManager.getInstance().getRecipeList()) {
         if (iRecipe.getRecipeOutput() != null && iRecipe.getRecipeOutput().getItem() != null && iRecipe.getRecipeOutput().getItem() == item5) {
            return iRecipe;
         }
      }

      return null;
   }

   public static final boolean canAcceptItem(Item item6) {
      IRecipe iRecipe2 = resolveRecipe(item6);
      if (iRecipe2 instanceof ShapedRecipes) {
         ShapedRecipes shapedRecipes2 = (ShapedRecipes)iRecipe2;
         ArrayList newArrayList = Lists.newArrayList();
         ItemStack[] stackArr2 = shapedRecipes2.recipeItems;
         int length = shapedRecipes2.recipeItems.length;

         for (int idx = 0; idx < length; idx++) {
            ItemStack stack4 = stackArr2[idx];
            if (stack4 != null && !newArrayList.contains(stack4.getItem())) {
               newArrayList.add(stack4.getItem());
            }
         }

         for (Item item7 : (java.lang.Iterable<net.minecraft.item.Item>) (java.lang.Iterable<?>) (newArrayList)) {
            if (resolveIndex5(item7) < resolveIndex2(shapedRecipes2, item7)) {
               return false;
            }
         }
      }

      return true;
   }

   public static final int resolveIndex4(Item item8) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack5 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack5 != null && stack5.getItem() == item8) {
            return idx;
         }
      }

      return -1;
   }

   public static final int resolveIndex5(Item item9) {
      int value = 0;

      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack6 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack6 != null && stack6.getItem() == item9) {
            value += stack6.stackSize;
         }
      }

      if (minecraft.thePlayer.inventory.getItemStack() != null && minecraft.thePlayer.inventory.getItemStack().getItem() == item9) {
         value += minecraft.thePlayer.inventory.getItemStack().stackSize;
      }

      return value;
   }

   public static final ItemStack resolveItemStack(int value) {
      for (int idx = 9; idx <= 44; idx++) {
         ItemStack stack7 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (idx == value) {
            return stack7;
         }
      }

      return null;
   }

   public static final int resolveIndex6(Item item10) {
      
      

      int value;
      for (value = 36; value <= 44; value++) {
         ItemStack stack8 = minecraft.thePlayer.inventoryContainer.getSlot(value).getStack();
         if (stack8 != null && stack8.getItem() == item10 && stack8.isStackable() || stack8 == null) {
            return value;
         }
      }

      return value;
   }

   public static final boolean canAcceptItem2(Item item11) {
      
      
      
      
      
      
      
      
      
      
      
      
      if (minecraft.currentScreen == null) {
            hasCurrentScreen = false;
            thePlayer = 0;
            timerUtil.reset();
            entries.clear();
         }

         boolean enabled = hasCurrentScreen;
         if (enabled) {
            if (hasRecipeHeight) {
               if (minecraft.currentScreen == null
                  && minecraft.objectMouseOver != null
                  && minecraft.objectMouseOver.getBlockPos() != null
                  && minecraft.theWorld.getBlockState(minecraft.objectMouseOver.getBlockPos()).getBlock() == Blocks.crafting_table) {
                  minecraft.rightClickMouse();
               }

               if (!(minecraft.currentScreen instanceof GuiCrafting)) {
                  if (!getGetToBlockProcess().isActive2()) {
                     getGetToBlockProcess().updateBlockArray(Blocks.crafting_table);
                     if (!getGetToBlockProcess().isActive3() && resolveIndex5(Item.getItemFromBlock(Blocks.crafting_table)) > 0) {
                        handleIndex(resolveIndex4(Item.getItemFromBlock(Blocks.crafting_table)), 0);
                        BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getPathingBehavior2().isActive();
                        BaritoneMinecraftUtil.handleBlock(Blocks.crafting_table, 2);
                     }
                  }

                  return true;
               }
            } else if (!(minecraft.currentScreen instanceof GuiInventory)) {
               minecraft.displayGuiScreen(new GuiInventory(minecraft.thePlayer));
               return true;
            }

            if (minecraft.currentScreen == null) {
               return false;
            }

            if (timerUtil.hasReached(50.0F) && thePlayer <= entries.size()) {
               if (thePlayer < entries.size()) {
                  WindowClickHelperUtil windowClickHelperUtil = entries.get(thePlayer);
                  minecraft.playerController
                     .windowClick(
                        getIndex(),
                        windowClickHelperUtil.count > 9 && hasRecipeHeight ? windowClickHelperUtil.count + 1 : windowClickHelperUtil.count,
                        windowClickHelperUtil.count4,
                        windowClickHelperUtil.count2,
                        minecraft.thePlayer
                     );
               }

               thePlayer++;
               timerUtil.reset();
            }

            if (thePlayer >= entries.size()) {
               hasCurrentScreen = false;
               thePlayer = 0;
               timerUtil.reset();
               if (minecraft.currentScreen != null && minecraft.currentScreen instanceof GuiContainer) {
                  ((GuiContainer)minecraft.currentScreen).onGuiClosed();
               }

               minecraft.displayGuiScreen(null);
               return true;
            }
         }

         boolean enabled2 = hasCurrentScreen;
         if (enabled2) {
            return true;
         }

         boolean enabled3 = canAcceptItem(item11);
         if (enabled3) {
            IRecipe iRecipe3 = resolveRecipe(item11);
            if (iRecipe3 == null) {
               return false;
            }

            hasCurrentScreen = true;
            timerUtil.reset();
            entries.clear();
            if (iRecipe3 instanceof ShapedRecipes) {
               ShapedRecipes shapedRecipes3 = (ShapedRecipes)iRecipe3;
               if (shapedRecipes3.recipeWidth <= 2 && shapedRecipes3.recipeHeight <= 2) {
                  hasRecipeHeight = false;
                  int value = 0;
                  int value2 = 0;
                  ItemStack[][] stackArr3 = new ItemStack[2][2];
                  ItemStack[] stackArr4 = shapedRecipes3.recipeItems;
                  int length = shapedRecipes3.recipeItems.length;

                  for (int idx = 0; idx < length; idx++) {
                     ItemStack stack9 = stackArr4[idx];
                     stackArr3[value][value2] = stack9;
                     if (++value2 > shapedRecipes3.recipeWidth - 1) {
                        value2 = 0;
                        value++;
                     }
                  }

                  
                  int value3 = 1;
                  ArrayList list = new ArrayList();
                  ItemStack[][] stackArr5 = stackArr3;
                  int length2 = stackArr3.length;

                  for (int idx2 = 0; idx2 < length2; idx2++) {
                     ItemStack[] stackArr6 = stackArr5[idx2];
                     ItemStack[] stackArr7 = stackArr6;
                     int length3 = stackArr6.length;

                     for (int idx3 = 0; idx3 < length3; idx3++) {
                        ItemStack stack10 = stackArr7[idx3];
                        value3 = 1;
                        if (stack10 != null && !list.contains(stack10.getItem())) {
                           list.add(stack10.getItem());
                           int value4 = resolveIndex4(stack10.getItem());
                           entries.add(new WindowClickHelperUtil(0, value4, 0, 0));
                           ItemStack[][] stackArr8 = stackArr3;
                           int length4 = stackArr3.length;

                           for (int idx4 = 0; idx4 < length4; idx4++) {
                              ItemStack[] stackArr9 = stackArr8[idx4];
                              ItemStack[] stackArr10 = stackArr9;
                              int length5 = stackArr9.length;

                              for (int idx5 = 0; idx5 < length5; idx5++) {
                                 ItemStack stack11 = stackArr10[idx5];
                                 if (stack11 != null && stack11.getItem() == stack10.getItem()) {
                                    entries.add(new WindowClickHelperUtil(0, value3, 1, 0));
                                 }

                                 value3++;
                              }
                           }

                           entries.add(new WindowClickHelperUtil(0, value4, 0, 0));
                        }
                     }
                  }

                  entries.add(new WindowClickHelperUtil(0, 0, 0, 0));
                  entries.add(new WindowClickHelperUtil(0, resolveIndex(item11), 0, 0));
               } else {
                  hasRecipeHeight = true;
                  int value5 = 0;
                  int value6 = 0;
                  ItemStack[][] stackArr11 = new ItemStack[3][3];
                  ItemStack[] stackArr12 = shapedRecipes3.recipeItems;
                  int length6 = shapedRecipes3.recipeItems.length;

                  for (int idx6 = 0; idx6 < length6; idx6++) {
                     ItemStack stack12 = stackArr12[idx6];
                     stackArr11[value5][value6] = stack12;
                     if (++value6 > shapedRecipes3.recipeWidth - 1) {
                        value6 = 0;
                        value5++;
                     }
                  }

                  
                  int value7 = 1;
                  ArrayList list2 = new ArrayList();
                  ItemStack[][] stackArr13 = stackArr11;
                  int length7 = stackArr11.length;

                  for (int idx7 = 0; idx7 < length7; idx7++) {
                     ItemStack[] stackArr14 = stackArr13[idx7];
                     ItemStack[] stackArr15 = stackArr14;
                     int length8 = stackArr14.length;

                     for (int idx8 = 0; idx8 < length8; idx8++) {
                        ItemStack stack13 = stackArr15[idx8];
                        value7 = 1;
                        if (stack13 != null && !list2.contains(stack13.getItem())) {
                           list2.add(stack13.getItem());
                           int value8 = resolveIndex4(stack13.getItem());
                           entries.add(new WindowClickHelperUtil(0, value8, 0, 0));
                           ItemStack[][] stackArr16 = stackArr11;
                           int length9 = stackArr11.length;

                           for (int idx9 = 0; idx9 < length9; idx9++) {
                              ItemStack[] stackArr17 = stackArr16[idx9];
                              ItemStack[] stackArr18 = stackArr17;
                              int length10 = stackArr17.length;

                              for (int idx10 = 0; idx10 < length10; idx10++) {
                                 ItemStack stack14 = stackArr18[idx10];
                                 if (stack14 != null && stack14.getItem() == stack13.getItem()) {
                                    entries.add(new WindowClickHelperUtil(0, value7, 1, 0));
                                 }

                                 value7++;
                              }
                           }

                           entries.add(new WindowClickHelperUtil(0, value8, 0, 0));
                        }
                     }
                  }

                  entries.add(new WindowClickHelperUtil(0, 0, 0, 0));
                  entries.add(new WindowClickHelperUtil(0, resolveIndex(item11), 0, 0));
               }
            }

            timerUtil.reset();
         }

         return false;
   }
}
