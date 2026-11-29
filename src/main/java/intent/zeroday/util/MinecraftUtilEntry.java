package intent.zeroday.util;
import intent.zeroday.ui.component.GuiBackViaMCP;


import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public final class MinecraftUtilEntry {
   private static Minecraft minecraft = Minecraft.getMinecraft();

   public static final boolean canAcceptItemBlock(
      ItemBlock itemBlock, ItemStack stack, EntityPlayer player2, World world2, BlockPos pos, EnumFacing enumFacing, float amountF, float amountF2, float amountF3
   ) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      IBlockState state2 = world2.getBlockState(pos);
      Block block2 = state2.getBlock();
      if (!block2.isReplaceable(world2, pos)) {
         pos = pos.offset(enumFacing);
      }

      if (stack.stackSize == 0) {
         return false;
      }

      if (!player2.canPlayerEdit(pos, enumFacing, stack)) {
         return false;
      }

      if (world2.canBlockBePlaced(itemBlock.getBlock(), pos, false, enumFacing, null, stack)) {
         int metadata = itemBlock.getMetadata(stack.getMetadata());
         IBlockState state3 = itemBlock.getBlock().onBlockPlaced(world2, pos, enumFacing, amountF, amountF2, amountF3, metadata, player2);
         if (world2.setBlockState(pos, state3, 3)) {
            state3 = world2.getBlockState(pos);
            if (state3.getBlock() == itemBlock.getBlock()) {
               ItemBlock.setTileEntityNBT(world2, player2, pos, stack);
               itemBlock.getBlock().onBlockPlacedBy(world2, pos, state3, player2, stack);
            }

            if (GuiBackViaMCP.getGuiBackViaMCP().getOffsetPx() != 47) {
               minecraft.theWorld
                  .playSoundAtPos(
                     pos.add(0.5, 0.5, 0.5),
                     itemBlock.getBlock().stepSound.getPlaceSound(),
                     (itemBlock.getBlock().stepSound.getVolume() + 1.0F) / 2.0F,
                     itemBlock.getBlock().stepSound.getFrequency() * 0.8F,
                     false
                  );
            } else {
               world2.playSoundEffect(
                  pos.getX() + 0.5F,
                  pos.getY() + 0.5F,
                  pos.getZ() + 0.5F,
                  itemBlock.getBlock().stepSound.getPlaceSound(),
                  (itemBlock.getBlock().stepSound.getVolume() + 1.0F) / 2.0F,
                  itemBlock.getBlock().stepSound.getFrequency() * 0.8F
               );
            }

            stack.stackSize--;
         }

         return true;
      } else {
         return false;
      }
   }

   public static final boolean canAcceptWorld(World world3, BlockPos pos2, boolean enabled) {
      
      
      
      
      
      
      IBlockState state4 = world3.getBlockState(pos2);
      Block block3 = state4.getBlock();
      world3.playAuxSFX(2001, pos2, Block.getStateId(state4));
      if (block3.getMaterial() == Material.air) {
         return false;
      }

      if (enabled) {
         block3.dropBlockAsItem(world3, pos2, state4, 0);
      }

      return world3.setBlockState(pos2, Blocks.air.getDefaultState(), 3);
   }
}
