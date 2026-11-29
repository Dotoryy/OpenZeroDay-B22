package baritone.api.utils;
import intent.zeroday.util.ItemStackUtil;


import baritone.pathing.BaritoneCore;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.potion.Potion;

public final class BaritoneEntityPlayerSP {
   private transient EntityPlayerSP entityPlayerSP;
   private transient Function<Block, Double> function;
   private transient Map<Block, Double> lookupMap = new HashMap<>();

   public BaritoneEntityPlayerSP(EntityPlayerSP player) {
      this.entityPlayerSP = player;
      if (BaritoneCore.getBaritoneSettings().considerPotionEffects.value) {
         double distance = this.getDistance();
         Function<Double, Double> function2 = (Double doubleVal2) -> BaritoneEntityPlayerSP.resolveDouble(distance, doubleVal2);
         this.function = function2.compose((java.util.function.Function<net.minecraft.block.Block, java.lang.Double>) this::resolveDistance3);
      } else {
         this.function = (java.util.function.Function<net.minecraft.block.Block, java.lang.Double>) this::resolveDistance3;
      }
   }

   private int resolveIndex(ItemStack stack) {
      if (stack != null && stack.getItem() instanceof ItemTool) {
         ItemTool itemTool = (ItemTool)stack.getItem();
         return ToolMaterial.valueOf(itemTool.getToolMaterialName()).ordinal();
      } else {
         return -1;
      }
   }

   public double resolveDistance(IBlockState state2) {
      return this.lookupMap.computeIfAbsent(state2.getBlock(), this.function);
   }

   private static final Double resolveDouble(double amountD, Double doubleVal) {
      return amountD * doubleVal;
   }

   private double resolveDistance2(Block block2) {
      return BaritoneCore.getBaritoneSettings().blocksToAvoidBreaking.value.contains(block2) ? 0.1 : 1.0;
   }

   private double getDistance() {
      double amountD = 1.0;
      if (this.entityPlayerSP.isPotionActive(Potion.digSpeed)) {
         amountD *= 1.0 + (this.entityPlayerSP.getActivePotionEffect(Potion.digSpeed).getAmplifier() + 1) * (0.2);
      }

      if (this.entityPlayerSP.isPotionActive(Potion.digSlowdown)) {
         switch (this.entityPlayerSP.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) {
            case 0:
               amountD *= 0.3;
               break;
            case 1:
               amountD *= 0.09;
               break;
            case 2:
               amountD *= 0.0027;
               break;
            default:
               amountD *= 8.1E-4;
         }
      }

      return amountD;
   }

   public byte resolveByte(Block block3) {
      
      
      byte byteData = 0;
      double amountD = (Double.NEGATIVE_INFINITY) + 1.957672713E9;
      int value = Integer.MIN_VALUE;
      IBlockState state3 = block3.getDefaultState();

      for (byte byteData2 = 0; byteData2 < 9; byteData2++) {
         ItemStack stack2 = this.entityPlayerSP.inventory.getStackInSlot(byteData2);
         double amountD2 = resolveDistance4(stack2, state3);
         if (amountD2 > amountD) {
            amountD = amountD2;
            byteData = byteData2;
            value = this.resolveIndex(stack2);
         } else if (amountD2 == amountD) {
            int value2 = this.resolveIndex(stack2);
            if (value2 < value) {
               amountD = amountD2;
               byteData = byteData2;
               value = value2;
            }
         }
      }

      return byteData;
   }

   private double resolveDistance3(Block block4) {
      
      
      ItemStack stack3 = this.entityPlayerSP.inventory.getStackInSlot(this.resolveByte(block4));
      return resolveDistance4(stack3, block4.getDefaultState()) * this.resolveDistance2(block4);
   }

   public static final double resolveDistance4(ItemStack stack4, IBlockState state4) {
      
      
      
      float blockHardness = state4.getBlock().getBlockHardness(null, null);
      if (!(blockHardness < 0.0F)) {
            ItemStack stack5 = stack4;
            if (stack5 != null) {
               float strVsBlock = stack4.getStrVsBlock(state4.getBlock());
               float amountF;
               int value = (amountF = strVsBlock - 1.0F) == 0.0F ? 0 : (amountF < 0.0F ? -1 : 1);
               if (value > 0) {
                  int enchantmentLevel = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, stack4);
                  if (enchantmentLevel > 0 && !ItemStackUtil.canAcceptItemStack(stack4)) {
                     strVsBlock += enchantmentLevel * enchantmentLevel + 1;
                  }
               }

               strVsBlock /= blockHardness;
               if (!state4.getBlock().getMaterial().isToolNotRequired()) {
                  boolean enabled = ItemStackUtil.canAcceptItemStack(stack4);
                  if (enabled || !stack4.canHarvestBlock(state4.getBlock())) {
                     return strVsBlock / 100.0F;
                  }
               }

               return strVsBlock / 30.0F;
            }
         }

         return (-1.0);
   }
}
