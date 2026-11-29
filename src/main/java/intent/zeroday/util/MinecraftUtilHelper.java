package intent.zeroday.util;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public final class MinecraftUtilHelper {
   private static Minecraft minecraft = Minecraft.getMinecraft();

   public static final Block resolveBlock(BlockPos pos) {
      
      
      IBlockState state2 = minecraft.theWorld.getBlockState(pos);
      return state2.getBlock();
   }

   public static final void handleIndex(int posX, int posY, int posZ) {
        
        
        
        int idFromBlock = Block.getIdFromBlock(Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(posX, posY, posZ)).getBlock());
        int value = 0;
        float amountF = -1.0f;
        int value2 = 36;
        while (true) {
            block9: {
                ItemStack itemStack;
                if (value2 >= 45) {
                    if (amountF != -1.0f) {
                        Minecraft.getMinecraft().thePlayer.inventory.currentItem = value;
                        MinecraftUtilHelper.minecraft.playerController.updateController();
                    }
                    return;
                }
                try {
                    itemStack = Minecraft.getMinecraft().thePlayer.inventoryContainer.getSlot(value2).getStack();
                }
                catch (Exception exception) {
                    // empty catch block
                    break block9;
                }
                {
                    if (!(itemStack.getItem() instanceof ItemTool) && !(itemStack.getItem() instanceof ItemSword) && !(itemStack.getItem() instanceof ItemShears) || !(itemStack.getStrVsBlock(Block.getBlockById(idFromBlock)) > amountF)) break block9;
                    value = value2 - 36;
                    amountF = itemStack.getStrVsBlock(Block.getBlockById(idFromBlock));
                }
            }
            ++value2;
        }
    }

   public static final float[] resolveAngleArray(double posX, double posY, double posZ) {
      double amountD = posX - minecraft.thePlayer.posX + (0.5);
      double amountD2 = posZ - minecraft.thePlayer.posZ + (0.5);
      double deltaY = posY - (minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight() - (1.0));
      double amountD3 = MathHelper.sqrt_double(amountD * amountD + amountD2 * amountD2);
      float amountF = (float)(Math.atan2(amountD2, amountD) * (180.0) / (Math.PI - 0.0)) - 90.0F;
      return new float[]{amountF, (float)(-(Math.atan2(deltaY, amountD3) * (180.0) / (3.141592653589793)))};
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final EnumFacing resolveEnumFacing(BlockPos pos2) {
      
      
      
      
      EnumFacing[] enumFacingArr = new EnumFacing[]{EnumFacing.UP, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.DOWN};
      
      EnumFacing[] enumFacingArr2 = enumFacingArr;
      int length = enumFacingArr.length;
      int value = 0;
      if ((value >= length)) {
         return null;
      }

      do {
         EnumFacing enumFacing = enumFacingArr2[value];
         EntitySnowball entitySnowball = new EntitySnowball(minecraft.theWorld);
         entitySnowball.posX = pos2.getX() + (0.5);
         entitySnowball.posY = pos2.getY() + (0.5);
         entitySnowball.posZ = pos2.getZ() + (0.5);
         EntitySnowball entitySnowball2 = entitySnowball;
         entitySnowball2.posX = entitySnowball2.posX + enumFacing.getDirectionVec().getX() * (0.5);
         EntitySnowball entitySnowball3 = entitySnowball;
         entitySnowball3.posY = entitySnowball3.posY + enumFacing.getDirectionVec().getY() * (0.5);
         EntitySnowball entitySnowball4 = entitySnowball;
         entitySnowball4.posZ = entitySnowball4.posZ + enumFacing.getDirectionVec().getZ() * (0.5);
         if (minecraft.thePlayer.canEntityBeSeen(entitySnowball)) {
            return enumFacing;
         }
      } while (++value < length);

      return null;
   }

   public static final boolean canAcceptEntityPlayer(EntityPlayer player2) {
      
      
      
      

      for (int idx = MathHelper.floor_double(player2.boundingBox.minX); idx < MathHelper.floor_double(player2.boundingBox.maxX) + 1; idx++) {
         for (int idx2 = MathHelper.floor_double(player2.boundingBox.minY); idx2 < MathHelper.floor_double(player2.boundingBox.maxY) + 1; idx2++) {
            for (int idx3 = MathHelper.floor_double(player2.boundingBox.minZ); idx3 < MathHelper.floor_double(player2.boundingBox.maxZ) + 1; idx3++) {
               Block block2 = Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(idx, idx2, idx3)).getBlock();
               if (block2 != null && !(block2 instanceof BlockAir)) {
                  AxisAlignedBB box = block2.getCollisionBoundingBox(
                     minecraft.theWorld, new BlockPos(idx, idx2, idx3), minecraft.theWorld.getBlockState(new BlockPos(idx, idx2, idx3))
                  );
                  if (box != null && player2.boundingBox.intersectsWith(box)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public static final boolean isActive() {
      
      
      boolean enabled = false;
      int value = (int)(minecraft.thePlayer.boundingBox.minY - (0.01));

      for (int idx = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minX);
         idx < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minZ);
            idx2 < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxZ) + 1;
            idx2++
         ) {
            Block block3 = minecraft.theWorld.getBlockState(new BlockPos(idx, value, idx2)).getBlock();
            if (block3 != null && !(block3 instanceof BlockAir)) {
               if (!(block3 instanceof BlockLiquid)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled;
   }

   public static final Block resolveBlock2(Entity entity2, double amountD) {
      
      
      if (entity2 == null) {
         return null;
      }

      int minY = (int)entity2.getEntityBoundingBox().offset(0.0, amountD, 0.0).minY;

      for (int idx = MathHelper.floor_double(entity2.getEntityBoundingBox().minX); idx < MathHelper.floor_double(entity2.getEntityBoundingBox().maxX) + 1; idx++) {
         int floored = MathHelper.floor_double(entity2.getEntityBoundingBox().minZ);
         if (floored < MathHelper.floor_double(entity2.getEntityBoundingBox().maxZ) + 1) {
            return minecraft.theWorld.getBlockState(new BlockPos(idx, minY, floored)).getBlock();
         }
      }

      return null;
   }

   public static final boolean isActive2() {
      
      
      boolean enabled = false;
      int value = (int)(minecraft.thePlayer.boundingBox.minY - (1.0));

      for (int idx = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minX);
         idx < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minZ);
            idx2 < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxZ) + 1;
            idx2++
         ) {
            Block block4 = minecraft.theWorld.getBlockState(new BlockPos(idx, value, idx2)).getBlock();
            if (block4 != null && !(block4 instanceof BlockAir)) {
               if (!(block4 instanceof BlockLadder) && !(block4 instanceof BlockLadder)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled || minecraft.thePlayer.isOnLadder();
   }

   public static final boolean isActive3() {
      
      
      boolean enabled = false;
      int value = (int)(minecraft.thePlayer.boundingBox.minY - (1.0));

      for (int idx = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minX);
         idx < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minZ);
            idx2 < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxZ) + 1;
            idx2++
         ) {
            Block block5 = minecraft.theWorld.getBlockState(new BlockPos(idx, value, idx2)).getBlock();
            if (block5 != null && !(block5 instanceof BlockAir) && (block5 instanceof BlockPackedIce || block5 instanceof BlockIce)) {
               enabled = true;
            }
         }
      }

      return enabled;
   }

   public static final boolean isActive4() {
      
      
      boolean enabled = false;
      if (minecraft.thePlayer != null && minecraft.thePlayer.boundingBox != null) {
         int minY = (int)minecraft.thePlayer.boundingBox.minY;

         for (int idx = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minX);
            idx < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxX) + 1;
            idx++
         ) {
            for (int idx2 = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minZ);
               idx2 < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxZ) + 1;
               idx2++
            ) {
               Block block6 = minecraft.theWorld.getBlockState(new BlockPos(idx, minY, idx2)).getBlock();
               if (block6 != null && !(block6 instanceof BlockAir)) {
                  if (!(block6 instanceof BlockLiquid)) {
                     return false;
                  }

                  enabled = true;
               }
            }
         }

         return enabled;
      } else {
         return false;
      }
   }

   public static final boolean isActive5() {
      
      
      boolean enabled = false;
      int minY = (int)minecraft.thePlayer.boundingBox.minY;

      for (int idx = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minX);
         idx < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(minecraft.thePlayer.boundingBox.minZ);
            idx2 < MathHelper.floor_double(minecraft.thePlayer.boundingBox.maxZ) + 1;
            idx2++
         ) {
            Block block7 = minecraft.theWorld.getBlockState(new BlockPos(idx, minY, idx2)).getBlock();
            if (block7 != null && !(block7 instanceof BlockAir)) {
               if (!(block7 instanceof BlockLiquid)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled;
   }
}
