package intent.zeroday.util;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public final class ChestStealEntityHelper {
   public static final float resolveAngle(Entity entity2) {
      double deltaX = entity2.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity2.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = deltaZ < 0.0 && deltaX < 0.0
         ? 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX))
         : (deltaZ < 0.0 && deltaX > 0.0 ? (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX)) : Math.toDegrees(-Math.atan(deltaX / deltaZ)));
      return MathHelper.wrapAngleTo180_float(-Minecraft.getMinecraft().thePlayer.rotationYaw - (float)amountD);
   }

   public static final float resolveAngle2(double posX, double posY, double posZ) {
      float deltaX = (float)(Minecraft.getMinecraft().thePlayer.posX - posX);
      float deltaY = (float)(Minecraft.getMinecraft().thePlayer.posY - posY);
      float deltaZ = (float)(Minecraft.getMinecraft().thePlayer.posZ - posZ);
      return transformAngle(deltaX, deltaY, deltaZ);
   }

   public static final boolean isActive() {
      
      
      if (Minecraft.getMinecraft().thePlayer == null) {
         return false;
      }

      boolean enabled = false;
      int minY = (int)Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().offset(0.0, (-0.01), 0.0).minY;

      for (int idx = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minX);
         idx < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minZ);
            idx2 < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxZ) + 1;
            idx2++
         ) {
            Block block2 = resolveBlock2(idx, minY, idx2);
            if (block2 != null && !(block2 instanceof BlockAir)) {
               if (!(block2 instanceof BlockIce) && !(block2 instanceof BlockPackedIce)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled;
   }

   public static final float resolveAngle3(Entity entity3) {
      double deltaX = entity3.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity3.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY = entity3.posY - (1.6) + entity3.getEyeHeight() - Minecraft.getMinecraft().thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(Minecraft.getMinecraft().thePlayer.rotationPitch - (float)amountD2);
   }

   public static final boolean canAcceptIndex(int posX, int posY, int posZ) {
      
      
      return resolveEnumFacing(new BlockPos(posX, posY, posZ)) != null;
   }

   public static final boolean isActive2() {
      
      
      boolean enabled = false;
      if (resolveBlock5(Minecraft.getMinecraft().thePlayer, 0.30000001192092896, 0.10000000149011612, 0.30000001192092896).getMaterial().isLiquid()
         && resolveBlock5(Minecraft.getMinecraft().thePlayer, (-0.30000001192092896), 0.10000000149011612, (-0.30000001192092896)).getMaterial().isLiquid()) {
         enabled = true;
      }

      return enabled;
   }

   public boolean isActive3() {
      
      
      
      

      for (int idx = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.boundingBox.minX);
         idx < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.boundingBox.maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.boundingBox.minY);
            idx2 < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.boundingBox.maxY) + 1;
            idx2++
         ) {
            for (int idx3 = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.boundingBox.minZ);
               idx3 < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.boundingBox.maxZ) + 1;
               idx3++
            ) {
               Block block3 = Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(idx, idx2, idx3)).getBlock();
               AxisAlignedBB box;
               if (block3 != null
                  && !(block3 instanceof BlockAir)
                  && (
                        box = block3.getCollisionBoundingBox(
                           Minecraft.getMinecraft().theWorld,
                           new BlockPos(idx, idx2, idx3),
                           Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(idx, idx2, idx3))
                        )
                     )
                     != null
                  && Minecraft.getMinecraft().thePlayer.boundingBox.intersectsWith(box)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static final float[] resolveAngleArray(Entity entity4) {
      return new float[]{
         resolveAngle(entity4) + Minecraft.getMinecraft().thePlayer.rotationYaw, resolveAngle3(entity4) + Minecraft.getMinecraft().thePlayer.rotationPitch
      };
   }

   public static final float transformAngle(float amountF, float amountF2, float amountF3) {
      return MathHelper.sqrt_float((amountF - 0.5F) * (amountF - 0.5F) + (amountF2 - 0.5F) * (amountF2 - 0.5F) + (amountF3 - 0.5F) * (amountF3 - 0.5F));
   }

   public static final float resolveAngle4(BlockPos pos) {
      return resolveAngle2(pos.getX(), pos.getY(), pos.getZ());
   }

   public static final Block resolveBlock(EntityPlayer player2, double amountD) {
      
      
      return resolveBlock3(new BlockPos(player2.posX, player2.posY + player2.height + amountD, player2.posZ));
   }

   public static final Block resolveBlock2(int posX, int posY, int posZ) {
      
      
      return Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(posX, posY, posZ)).getBlock();
   }

   public static final float[] resolveAngleArray2(int value, int value2, int value3, int value4, EnumFacing enumFacing) {
      
      
      EntitySnowball entitySnowball = new EntitySnowball(Minecraft.getMinecraft().theWorld);
      entitySnowball.posX = value + (0.5);
      entitySnowball.posY = value2 + (value4 == 2 ? 0.0 : 0.5);
      entitySnowball.posZ = value3 + (0.5);
      if (value4 == 1) {
         entitySnowball.posX = entitySnowball.posX + enumFacing.getDirectionVec().getX() * (0.25);
         entitySnowball.posY = entitySnowball.posY + enumFacing.getDirectionVec().getY() * (0.25);
         entitySnowball.posZ = entitySnowball.posZ + enumFacing.getDirectionVec().getZ() * (0.25);
      }

      return resolveAngleArray(entitySnowball);
   }

   public static final boolean isActive4() {
      
      
      if (Minecraft.getMinecraft().thePlayer == null) {
         return false;
      }

      boolean enabled = false;
      int minY = (int)Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().offset(0.0, 1.0, 0.0).minY;

      for (int idx = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minX);
         idx < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxX) + 1;
         idx++
      ) {
         for (int idx2 = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minZ);
            idx2 < MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxZ) + 1;
            idx2++
         ) {
            Block block4 = resolveBlock2(idx, minY, idx2);
            if (block4 != null && !(block4 instanceof BlockAir)) {
               if (!(block4 instanceof BlockLadder) && !(block4 instanceof BlockVine)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled || Minecraft.getMinecraft().thePlayer.isOnLadder();
   }

   public static final EnumFacing resolveEnumFacing(BlockPos pos2) {
      
      
      

      for (EnumFacing enumFacing2 : new EnumFacing[]{EnumFacing.UP, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.DOWN}) {
         EntitySnowball entitySnowball2 = new EntitySnowball(Minecraft.getMinecraft().theWorld);
         entitySnowball2.posX = pos2.getX() + (0.5);
         entitySnowball2.posY = pos2.getY() + (0.5);
         entitySnowball2.posZ = pos2.getZ() + (0.5);
         entitySnowball2.posX = entitySnowball2.posX + enumFacing2.getDirectionVec().getX() * (0.5);
         entitySnowball2.posY = entitySnowball2.posY + enumFacing2.getDirectionVec().getY() * (0.5);
         entitySnowball2.posZ = entitySnowball2.posZ + enumFacing2.getDirectionVec().getZ() * (0.5);
         if (Minecraft.getMinecraft().thePlayer.canEntityBeSeen(entitySnowball2)) {
            return enumFacing2;
         }
      }

      return null;
   }

   public static final Block resolveBlock3(BlockPos pos3) {
      
      
      return Minecraft.getMinecraft().theWorld.getBlockState(pos3).getBlock();
   }

   public static final Block resolveBlock4(EntityPlayer player3, double amountD) {
      
      
      return resolveBlock3(new BlockPos(player3.posX, player3.posY - amountD, player3.posZ));
   }

   public static final boolean canAcceptMaterial(Material material2, float amountF) {
      
      
      return resolveBlock5(Minecraft.getMinecraft().thePlayer, 0.3100000023841858, amountF, 0.3100000023841858).getMaterial() == material2
         && resolveBlock5(Minecraft.getMinecraft().thePlayer, (-0.3100000023841858), amountF, (-0.3100000023841858)).getMaterial() == material2
         && resolveBlock5(Minecraft.getMinecraft().thePlayer, (-0.3100000023841858), amountF, 0.3100000023841858).getMaterial() == material2
         && resolveBlock5(Minecraft.getMinecraft().thePlayer, 0.3100000023841858, amountF, (-0.3100000023841858)).getMaterial() == material2;
   }

   public static final Block resolveBlock5(EntityPlayer player4, double posX, double posY, double posZ) {
      
      
      return resolveBlock3(new BlockPos(player4.posX - posX, player4.posY - posY, player4.posZ - posZ));
   }
}
