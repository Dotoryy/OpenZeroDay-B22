package intent.zeroday.util;

import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public final class AimbotMinecraftUtil {
   public static float targetYaw;
   public static boolean activeState;
   public static Minecraft minecraft = Minecraft.getMinecraft();
   public static float targetPitch;

   public static final EntityLivingBase resolveEntityLivingBase(String str) {
      
      
      EntityLivingBase living = null;
      Minecraft.getMinecraft();

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living2 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living2.isDead) {
            Minecraft.getMinecraft();
            if (Minecraft.getMinecraft().thePlayer.canEntityBeSeen(living2) && living == null && living2.getName().equals(str)) {
               living = living2;
            }
         }
      }

      return living;
   }

   public static final EntityLivingBase resolveEntityLivingBase2(String str) {
      EntityLivingBase living3 = null;
      Minecraft.getMinecraft();

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living4 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living4.isDead && living3 == null && living4.getName().equals(str)) {
            living3 = living4;
         }
      }

      return living3;
   }

   public static final float[] resolveAngleArray(EntityPlayer player2, Entity entity2) {
      double deltaX = entity2.posX - player2.posX;
      double deltaY = entity2.posY + entity2.getEyeHeight() - (player2.posY + player2.getEyeHeight());
      double deltaZ = entity2.posZ - player2.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      return new float[]{amountF, amountF2};
   }

   public static final void handleEntity(Entity entity3, float amountF, float amountF2) {
      Minecraft.getMinecraft();
      double deltaX = entity3.posX - minecraft.thePlayer.posX;
      Minecraft.getMinecraft();
      double deltaZ = entity3.posZ - minecraft.thePlayer.posZ;
      double deltaY;
      if (entity3 instanceof EntityLivingBase) {
         EntityLivingBase living5 = (EntityLivingBase)entity3;
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         deltaY = living5.posY + living5.getEyeHeight() - (minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight());
      } else {
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         deltaY = (entity3.getEntityBoundingBox().minY + entity3.getEntityBoundingBox().maxY) / (2.0)
            - (minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight());
      }

      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF3 = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF4 = (float)(-(Math.atan2(deltaY - (entity3 instanceof EntityPlayer ? 0.5F : 0.0F), amountD) * (180.0) / (3.141592653589793)));
      Minecraft.getMinecraft();
      targetPitch = transformAngle(minecraft.thePlayer.rotationPitch, amountF4, amountF2);
      Minecraft.getMinecraft();
      targetYaw = transformAngle(minecraft.thePlayer.rotationYaw, amountF3, amountF);
      Minecraft.getMinecraft();
      minecraft.thePlayer.rotationYawHead = targetYaw;
   }

   public static final float transformAngle(float amountF, float amountF2, float amountF3) {
      float angleDeg = MathHelper.wrapAngleTo180_float(amountF2 - amountF);
      if (angleDeg > amountF3) {
         angleDeg = amountF3;
      }

      if (angleDeg < -amountF3) {
         angleDeg = -amountF3;
      }

      return amountF + angleDeg;
   }

   public static final float[] resolveAngleArray2(EntityPlayer player3, Entity entity4) {
      double deltaX = entity4.posX - player3.posX;
      double deltaY = entity4.posY - (1.0);
      double deltaZ = entity4.posZ - player3.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (Math.PI - 0.0)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      return new float[]{amountF, amountF2};
   }

   public static final synchronized void updateEntityLivingBase(EntityLivingBase living6) {
      float[] floatValArr = resolveAngleArray3(living6);
      if (floatValArr != null) {
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         Minecraft.getMinecraft().thePlayer.rotationYaw = transformAngle2(Minecraft.getMinecraft().thePlayer.prevRotationYaw, floatValArr[0], 55.0F);
         Minecraft.getMinecraft();
         Minecraft.getMinecraft().thePlayer.rotationPitch = floatValArr[1];
      }
   }

   public static final synchronized void updateEntity(Entity entity5) {
      float[] floatValArr2 = resolveAngleArray3(entity5);
      if (floatValArr2 != null) {
         Minecraft.getMinecraft();
         targetYaw = transformAngle2(Minecraft.getMinecraft().thePlayer.prevRotationYaw, floatValArr2[0], 55.0F);
         targetPitch = floatValArr2[1];
         activeState = true;
      }
   }

   public static final EntityLivingBase resolveEntityLivingBase3(boolean enabled, boolean enabled2) {
      
      
      
      EntityLivingBase living7 = null;
      Minecraft.getMinecraft();

      for (Object target : minecraft.theWorld.loadedEntityList) {
         EntityLivingBase living8 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living8.isDead && living8.getHealth() > 0.0F) {
            Minecraft.getMinecraft();
            if (minecraft.thePlayer.canEntityBeSeen(living8)) {
               Minecraft.getMinecraft();
               if (!living8.getName().equals(minecraft.thePlayer.getName())) {
                  if (living7 != null) {
                     Minecraft.getMinecraft();
                     Minecraft.getMinecraft();
                     minecraft.thePlayer.getDistanceToEntity(living8);
                     minecraft.thePlayer.getDistanceToEntity(living7);
                  } else {
                     living7 = living8;
                  }
               }
            }
         }
      }

      return living7;
   }

   public static final EntityLivingBase resolveEntityLivingBase4(boolean enabled) {
      
      
      EntityLivingBase living9 = null;
      Minecraft.getMinecraft();

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living10 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living10.isDead && living10.getHealth() > 0.0F) {
            if (living9 != null) {
               Minecraft.getMinecraft();
               Minecraft.getMinecraft();
               Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living10);
               Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living9);
            } else {
               living9 = living10;
            }
         }
      }

      return living9;
   }

   public static final int resolveIndex(Entity entity6) {
      float[] floatValArr3 = resolveAngleArray3(entity6);
      if (floatValArr3 != null) {
         Minecraft.getMinecraft();
         float yawDelta = minecraft.thePlayer.rotationYaw - floatValArr3[0];
         Minecraft.getMinecraft();
         float pitchDelta = minecraft.thePlayer.rotationPitch - floatValArr3[1];
         float amountF = MathHelper.sqrt_float(yawDelta * yawDelta + pitchDelta * pitchDelta);
         return (int)amountF;
      } else {
         return -1;
      }
   }

   public static final float[] resolveAngleArray3(Entity entity7) {
      
      if (entity7 == null) {
         return null;
      }

      Minecraft.getMinecraft();
      double deltaX = entity7.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaY;
      if (entity7 instanceof EntityLivingBase) {
         EntityLivingBase living11 = (EntityLivingBase)entity7;
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         deltaY = living11.posY + living11.getEyeHeight() * (0.9) - (minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight());
      } else {
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         deltaY = (entity7.boundingBox.minY + entity7.boundingBox.maxY) / (2.0)
            - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      }

      Minecraft.getMinecraft();
      double deltaZ = entity7.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      float[] floatValArr4 = new float[2];
      floatValArr4[0] = minecraft.thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(floatValArr4[0] - minecraft.thePlayer.rotationYaw);
      float[] floatValArr5 = floatValArr4;
      floatValArr5[1] = minecraft.thePlayer.rotationPitch + MathHelper.wrapAngleTo180_float(floatValArr5[1] - minecraft.thePlayer.rotationPitch);
      return floatValArr5;
   }

   public static final ArrayList resolveArrayList(boolean enabled, float amountF) {
      
      
      
      ArrayList list = new ArrayList();
      Minecraft.getMinecraft();

      for (Object target : minecraft.theWorld.loadedEntityList) {
         EntityLivingBase living12 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living12.isDead && living12.getHealth() > 0.0F) {
            Minecraft.getMinecraft();
            if (minecraft.thePlayer.canEntityBeSeen(living12)) {
               Minecraft.getMinecraft();
               if (!living12.getName().equals(minecraft.thePlayer.getName())) {
                  Minecraft.getMinecraft();
                  if (minecraft.thePlayer.getDistanceToEntity(living12) <= amountF) {
                     list.add(living12);
                  }
               }
            }
         }
      }

      return list;
   }

   public static final EntityLivingBase transformEntityLivingBase(EntityLivingBase living13) {
      
      
      
      EntityLivingBase living14 = null;
      Minecraft.getMinecraft();

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living15 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && target != living13 && !living15.isDead && living15.getHealth() > 0.0F) {
            Minecraft.getMinecraft();
            if (Minecraft.getMinecraft().thePlayer.canEntityBeSeen(living15)) {
               if (living14 != null) {
                  Minecraft.getMinecraft();
                  Minecraft.getMinecraft();
                  Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living15);
                  Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living14);
               } else {
                  living14 = living15;
               }
            }
         }
      }

      return living14;
   }

   public static final EntityLivingBase resolveEntityLivingBase5(UUID uuiD) {
      EntityLivingBase living16 = null;
      Minecraft.getMinecraft();

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living17 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living17.isDead && living16 == null && living17.getUniqueID().equals(uuiD)) {
            living16 = living17;
         }
      }

      return living16;
   }

   private static final float transformAngle2(float amountF, float amountF2, float amountF3) {
      float amountF4 = amountF2 - amountF;
      if (amountF4 > amountF3) {
         amountF4 = amountF3;
      } else if (amountF4 < -amountF3) {
         amountF4 = -amountF3;
      }

      return amountF + amountF4;
   }
}
