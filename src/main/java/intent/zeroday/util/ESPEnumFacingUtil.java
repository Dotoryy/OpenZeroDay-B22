package intent.zeroday.util;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public final class ESPEnumFacingUtil {
   public static final float[] resolveAngleArray(int posX, int posY, int posZ, EnumFacing enumFacing) {
      
      
      Minecraft mcClient = Minecraft.getMinecraft();
      EntitySnowball entitySnowball = new EntitySnowball(mcClient.theWorld);
      entitySnowball.posX = posX + (0.5);
      entitySnowball.posY = posY + (0.5);
      entitySnowball.posZ = posZ + (0.5);
      return resolveAngleArray8(entitySnowball);
   }

   public static final float[] resolveAngleArray2(Entity entity2) {
      
      if (entity2 == null) {
         return null;
      }

      double deltaX = entity2.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity2.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY;
      if (entity2 instanceof EntityLivingBase) {
         EntityLivingBase living = (EntityLivingBase)entity2;
         deltaY = living.posY + (living.getEyeHeight() - (0.4)) - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      } else {
         deltaY = (entity2.boundingBox.minY + entity2.boundingBox.maxY) / (2.0)
            - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      }

      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = ((float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F) * transformIndex(-5, 5);
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (Math.PI + 0.0)) * transformIndex(-15, 15);
      return new float[]{amountF, amountF2};
   }

   public static final float[] resolveAngleArray3(EventMotionBlockPos eventMotionBlockPos) {
      double deltaX = eventMotionBlockPos.getCoordVal3() + (0.5) - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = eventMotionBlockPos.getCoordVal2() + (0.5) - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY = (eventMotionBlockPos.getCoordVal() + (0.5)) / (2.0) - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793));
      return new float[]{amountF, amountF2};
   }

   public static final float[] resolveAngleArray4(Entity entity3) {
      if (entity3 == null) {
         return null;
      }

      double deltaX = entity3.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity3.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY;
      if (entity3 instanceof EntityLivingBase) {
         EntityLivingBase living2 = (EntityLivingBase)entity3;
         deltaY = living2.posY + (living2.getEyeHeight() - (0.4)) - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      } else {
         deltaY = (entity3.boundingBox.minY + entity3.boundingBox.maxY) / (2.0)
            - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      }

      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (Math.PI - 0.0));
      return new float[]{amountF, amountF2};
   }

   public static final float[] resolveAngleArray5(EventMotionBlockPos eventMotionBlockPos2) {
      double deltaX = eventMotionBlockPos2.getCoordVal3() + (0.5) - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = eventMotionBlockPos2.getCoordVal2() + (0.5) - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY = (eventMotionBlockPos2.getCoordVal() + (0.5)) / (2.0) - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (Math.PI + 0.0)) * transformIndex(-5, 5) - 90.0F;
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)) * transformIndex(-20, 20);
      return new float[]{amountF, amountF2};
   }

   public static final int transformIndex(int value, int value2) {
      return value + new Random().nextInt(value2 - value);
   }

   public static final float[] resolveAngleArray6(int posX, int posY, int posZ) {
      
      
      Minecraft mcClient2 = Minecraft.getMinecraft();
      EntitySnowball entitySnowball2 = new EntitySnowball(mcClient2.theWorld);
      entitySnowball2.posX = posX + (0.5);
      entitySnowball2.posY = posY + (0.5);
      entitySnowball2.posZ = posZ + (0.5);
      return resolveAngleArray8(entitySnowball2);
   }

   public static final float[] resolveAngleArray7(BlockPos pos) {
      Minecraft mcClient3 = Minecraft.getMinecraft();
      double deltaX = pos.getX() - mcClient3.thePlayer.posX;
      double deltaY = pos.getY() - (mcClient3.thePlayer.posY + mcClient3.thePlayer.getEyeHeight());
      double deltaZ = pos.getZ() - mcClient3.thePlayer.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (Math.PI - 0.0)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      return new float[]{amountF, amountF2};
   }

   public static final float resolveAngle(Entity entity4) {
      Minecraft mcClient4 = Minecraft.getMinecraft();
      double deltaX = entity4.posX - mcClient4.thePlayer.posX;
      double deltaZ = entity4.posZ - mcClient4.thePlayer.posZ;
      double deltaY = entity4.posY - (1.6) + entity4.getEyeHeight() - (0.4) - mcClient4.thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(mcClient4.thePlayer.rotationPitch - (float)amountD2);
   }

   public static final float resolveAngle2(Entity entity5) {
      Minecraft mcClient5 = Minecraft.getMinecraft();
      double deltaX = entity5.posX - mcClient5.thePlayer.posX;
      double deltaZ = entity5.posZ - mcClient5.thePlayer.posZ;
      double amountD = deltaZ < 0.0 && deltaX < 0.0
         ? 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX))
         : (deltaZ < 0.0 && deltaX > 0.0 ? (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX)) : Math.toDegrees(-Math.atan(deltaX / deltaZ)));
      return MathHelper.wrapAngleTo180_float(-mcClient5.thePlayer.rotationYaw - (float)amountD);
   }

   public static final float[] resolveAngleArray8(Entity entity6) {
      Minecraft mcClient6 = Minecraft.getMinecraft();
      return new float[]{resolveAngle2(entity6) + mcClient6.thePlayer.rotationYaw, resolveAngle(entity6) + mcClient6.thePlayer.rotationPitch};
   }
}
