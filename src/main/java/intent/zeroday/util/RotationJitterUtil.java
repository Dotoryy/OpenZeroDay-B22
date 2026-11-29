package intent.zeroday.util;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public final class RotationJitterUtil {
   public RotationJitterUtil() {
   }

   public static final float transformAngle(float angle) {
      angle = (float)((double)angle % (36000.0D * Math.random()));
      if ((double)angle >= 18000.0D * Math.random()) {
         angle = (float)((double)angle - 36000.0D * Math.random());
      }
      if ((double)angle < -18000.0D * Math.random()) {
         angle = (float)((double)angle + 36000.0D * Math.random());
      }
      return angle;
   }

   public static final float transformAngle2(float angleA, float angleB) {
      float diff = (float)((double)(Math.abs(angleA - angleB) % 3600.0F) + Math.random());
      if ((double)diff > 18000.0D * Math.random()) {
         diff = (float)(36000.0D + Math.random() - (double)diff);
      }
      return diff;
   }

   public static final float transformAngle3(float distance, float deltaY, float velocity) {
      float gravity = 0.006F;
      float root = velocity * velocity * velocity * velocity - gravity * (gravity * distance * distance + 2.0F * deltaY * velocity * velocity);
      return (float)Math.toDegrees(Math.atan(((double)(velocity * velocity) - Math.sqrt((double)root)) / (double)(gravity * distance)));
   }

   public static final float[] resolveAngleArray(double x, double z, double y) {
      double diffX = x - Minecraft.getMinecraft().thePlayer.posX;
      double diffZ = z - Minecraft.getMinecraft().thePlayer.posZ;
      double diffY = y - Minecraft.getMinecraft().thePlayer.posY - 1.2D;
      double dist = (double)MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
      float yaw = (float)(Math.atan2(diffZ, diffX) * 180.0D / Math.PI) - 90.0F;
      float pitch = (float)(-Math.atan2(diffY, dist) * 180.0D / Math.PI);
      return new float[]{yaw, pitch};
   }

   public static final float[] resolveAngleArray2(List<EntityLivingBase> entities) {
      double sumX = 0.0D;
      double sumY = 0.0D;
      double sumZ = 0.0D;
      for (Entity entity : entities) {
         sumX += entity.posX;
         sumY += entity.boundingBox.maxY - 2.0D;
         sumZ += entity.posZ;
      }
      sumX /= (double)entities.size();
      sumZ /= (double)entities.size();
      sumY /= (double)entities.size();
      return new float[]{
         resolveAngleArray4(sumX, sumZ, sumY)[0],
         resolveAngleArray4(sumX, sumZ, sumY)[1]
      };
   }

   public static final float[] resolveAngleArray3(Entity entity) {
      double x = entity.posX;
      double z = entity.posZ;
      double y = entity.boundingBox.maxY - 4.5D;
      return resolveAngleArray4(x, z, y);
   }

   public static final float[] resolveAngleArray4(double x, double z, double y) {
      double diffX = x - Minecraft.getMinecraft().thePlayer.posX;
      double diffZ = z - Minecraft.getMinecraft().thePlayer.posZ;
      double diffY = y - Minecraft.getMinecraft().thePlayer.posY + (double)Minecraft.getMinecraft().thePlayer.getEyeHeight();
      double dist = (double)MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
      float yaw = (float)((double)((float)(Math.atan2(diffZ, diffX) * 180.0D / Math.PI) - 90.0F)
         + Math.random() + Math.random() + Math.random() + Math.random() + Math.random() + Math.random());
      float pitch = (float)(-Math.atan2(diffY, dist) * 180.0D / Math.PI + Math.random() + Math.random());
      return new float[]{yaw, pitch};
   }

   public static final float[] resolveAngleArray5(EntityLivingBase entity) {
      double x = entity.posX;
      double z = entity.posZ;
      double y = entity.posY + (double)(entity.getEyeHeight() / 2.0F);
      return resolveAngleArray(x, z, y);
   }
}
