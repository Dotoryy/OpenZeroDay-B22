package intent.zeroday.util.module;
import intent.zeroday.ui.component.AsciiBitmapFont;


import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import intent.zeroday.util.RotationJitterUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;

public final class SpeedEntityLivingBase {
   public static boolean activeState;
   public static float factor;
   public static float factor2;

   public static final void renderDistance(double amountD) {
      AsciiBitmapFont.getMovementInput();
      double moveForward = MovementInput.moveForward;
      AsciiBitmapFont.getMovementInput();
      double moveStrafe = MovementInput.moveStrafe;
      float angle = AsciiBitmapFont.getAngle();
      if (moveForward == 0.0 && moveStrafe == 0.0) {
         Minecraft.getMinecraft().thePlayer.motionX = 0.0;
         Minecraft.getMinecraft().thePlayer.motionZ = 0.0;
      } else {
         if (moveForward != 0.0) {
            if (moveStrafe > 0.0) {
               angle += moveForward > 0.0 ? -45 : 45;
            } else if (moveStrafe < 0.0) {
               angle += moveForward > 0.0 ? 45 : -45;
            }

            moveStrafe = 0.0;
            if (moveForward > 0.0) {
               moveForward = 1.0;
            } else if (moveForward < 0.0) {
               moveForward = (-1.0);
            }
         }

         Minecraft.getMinecraft().thePlayer.motionX = moveForward * amountD * Math.cos(Math.toRadians(angle + 90.0F))
            + moveStrafe * amountD * Math.sin(Math.toRadians(angle + 90.0F));
         Minecraft.getMinecraft().thePlayer.motionZ = moveForward * amountD * Math.sin(Math.toRadians(angle + 90.0F))
            - moveStrafe * amountD * Math.cos(Math.toRadians(angle + 90.0F));
      }
   }

   public static final EntityLivingBase getEntityLivingBase() {
      
      
      
      EntityLivingBase living = null;

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living2 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP)
            && !living2.isDead
            && !(living2.getHealth() <= 0.0F)
            && Minecraft.getMinecraft().thePlayer.canEntityBeSeen(living2)
            && !living2.getName().equals(Minecraft.getMinecraft().thePlayer.getName())
            && (living == null || !(Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living2) >= Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living)))
            )
          {
            living = living2;
         }
      }

      return living;
   }

   public static final float transformAngle(float amountF, float amountF2, float amountF3) {
      float amountF4 = amountF2 - amountF;
      if (amountF4 > amountF3) {
         amountF4 = amountF3;
      } else if (amountF4 < -amountF3) {
         amountF4 = -amountF3;
      }

      return amountF + amountF4;
   }

   public static final boolean isActive() {
      
      
      return !Minecraft.getMinecraft()
         .theWorld
         .getCollidingBoundingBoxes(
            Minecraft.getMinecraft().thePlayer,
            Minecraft.getMinecraft()
               .thePlayer
               .getEntityBoundingBox()
               .offset(0.0, 0.5, 0.0)
               .expand(0.0, 0.5, 0.0)
         )
         .isEmpty();
   }

   public static final int resolveIndex(Entity entity2) {
      float[] floatValArr = resolveAngleArray(entity2);
      if (floatValArr != null) {
         float yawDelta = Minecraft.getMinecraft().thePlayer.rotationYaw - floatValArr[0];
         float pitchDelta = Minecraft.getMinecraft().thePlayer.rotationPitch - floatValArr[1];
         float amountF = MathHelper.sqrt_float(yawDelta * yawDelta + pitchDelta * pitchDelta);
         return (int)amountF;
      } else {
         return -1;
      }
   }

   public static final EntityLivingBase resolveEntityLivingBase(String str) {
      
      
      EntityLivingBase living3 = null;

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living4 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP)
            && !living4.isDead
            && Minecraft.getMinecraft().thePlayer.canEntityBeSeen(living4)
            && living3 == null
            && living4.getName().equals(str)) {
            living3 = living4;
         }
      }

      return living3;
   }

   public static final EntityLivingBase resolveEntityLivingBase2(UUID uuiD) {
      EntityLivingBase living5 = null;

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living6 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living6.isDead && living5 == null && living6.getUniqueID().equals(uuiD)) {
            living5 = living6;
         }
      }

      return living5;
   }

   public static final float[] resolveAngleArray(Entity entity3) {
      
      if (entity3 == null) {
         return null;
      }

      double deltaX = entity3.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaY;
      if (entity3 instanceof EntityLivingBase) {
         EntityLivingBase living7 = (EntityLivingBase)entity3;
         deltaY = living7.posY + living7.getEyeHeight() * (0.9) - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      } else {
         deltaY = (entity3.boundingBox.minY + entity3.boundingBox.maxY) / (2.0)
            - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      }

      double deltaZ = entity3.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793));
      return new float[]{
         Minecraft.getMinecraft().thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(amountF - Minecraft.getMinecraft().thePlayer.rotationYaw),
         Minecraft.getMinecraft().thePlayer.rotationPitch + MathHelper.wrapAngleTo180_float(amountF2 - Minecraft.getMinecraft().thePlayer.rotationPitch)
      };
   }

   public static final EntityLivingBase resolveEntityLivingBase3(boolean enabled) {
      
      
      EntityLivingBase living8 = null;

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living9 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP)
            && !living9.isDead
            && !(living9.getHealth() <= 0.0F)
            && (living8 == null || !(Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living9) >= Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living8)))
            )
          {
            living8 = living9;
         }
      }

      return living8;
   }

   public static final float[] resolveAngleArray2(Entity entity4) {
      return new float[]{
         resolveAngle2(entity4) + Minecraft.getMinecraft().thePlayer.rotationYaw, resolveAngle4(entity4) + Minecraft.getMinecraft().thePlayer.rotationPitch
      };
   }

   public static final EntityLivingBase resolveEntityLivingBase4(String str) {
      EntityLivingBase living10 = null;

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living11 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP) && !living11.isDead && living10 == null && living11.getName().equals(str)) {
            living10 = living11;
         }
      }

      return living10;
   }

   public static final void updateEntityLivingBase(EntityLivingBase living12) {
      float[] floatValArr2 = RotationJitterUtil.resolveAngleArray5(living12);
      if (floatValArr2 != null) {
         Minecraft.getMinecraft().thePlayer.rotationYaw = floatValArr2[0] + new Random().nextFloat() * 2.0F - 1.0F;
         Minecraft.getMinecraft().thePlayer.rotationPitch = floatValArr2[1] - 0.0F + new Random().nextFloat() * 2.0F - 1.0F;
      }
   }

   public static final float resolveAngle(EntityLivingBase living13) {
      float[] floatValArr3 = resolveAngleArray((Entity)living13);
      if (floatValArr3 != null) {
         float yawDelta = Minecraft.getMinecraft().thePlayer.rotationYaw - floatValArr3[0];
         float amountF = Minecraft.getMinecraft().thePlayer.rotationPitch - floatValArr3[1] + 8.0F;
         float amountF2 = MathHelper.sqrt_float(yawDelta * yawDelta + amountF * amountF);
         if (yawDelta > -10.0F && yawDelta < 10.0F && amountF > 3.0F && amountF < 44.0F) {
            return 999999.0F;
         }
      }

      return -1.0F;
   }

   public static final float resolveAngle2(Entity entity5) {
      Minecraft mcClient = Minecraft.getMinecraft();
      double deltaX = entity5.posX - mcClient.thePlayer.posX;
      double deltaZ = entity5.posZ - mcClient.thePlayer.posZ;
      double amountD;
      if (deltaZ < 0.0 && deltaX < 0.0) {
         amountD = 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else if (deltaZ < 0.0 && deltaX > 0.0) {
         amountD = (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else {
         amountD = Math.toDegrees(-Math.atan(deltaX / deltaZ));
      }

      return MathHelper.wrapAngleTo180_float(-(mcClient.thePlayer.rotationYaw - (float)amountD));
   }

   public static final ArrayList resolveArrayList(boolean enabled, float amountF) {
      
      
      
      ArrayList list = new ArrayList();

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living14 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP)
            && !living14.isDead
            && !(living14.getHealth() <= 0.0F)
            && Minecraft.getMinecraft().thePlayer.canEntityBeSeen(living14)
            && !living14.getName().equals(Minecraft.getMinecraft().thePlayer.getName())
            && !(Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living14) > amountF)) {
            list.add(living14);
         }
      }

      return list;
   }

   public static final float resolveAngle3(EntityLivingBase living15) {
      float[] floatValArr4 = resolveAngleArray((Entity)living15);
      if (floatValArr4 != null) {
         float yawDelta = Minecraft.getMinecraft().thePlayer.rotationYaw - floatValArr4[0];
         float amountF = Minecraft.getMinecraft().thePlayer.rotationPitch - floatValArr4[1] + 8.0F;
         float amountF2 = MathHelper.sqrt_float(yawDelta * yawDelta + amountF * amountF);
         if (yawDelta > -40.0F && yawDelta < 40.0F && amountF > -5.0F && amountF < 40.0F) {
            return 999999.0F;
         }
      }

      return -1.0F;
   }

   public static final EntityLivingBase transformEntityLivingBase(EntityLivingBase living16) {
      
      
      
      EntityLivingBase living17 = null;

      for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
         EntityLivingBase living18 = (EntityLivingBase)target;
         if (!(target instanceof EntityPlayerSP)
            && target != living16
            && !living18.isDead
            && !(living18.getHealth() <= 0.0F)
            && Minecraft.getMinecraft().thePlayer.canEntityBeSeen(living18)
            && (
               living17 == null || !(Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living18) >= Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living17))
            )) {
            living17 = living18;
         }
      }

      return living17;
   }

   public static final float resolveAngle4(Entity entity6) {
      Minecraft mcClient2 = Minecraft.getMinecraft();
      double deltaX = entity6.posX - mcClient2.thePlayer.posX;
      double deltaZ = entity6.posZ - mcClient2.thePlayer.posZ;
      double deltaY = entity6.posY - (1.6) + entity6.getEyeHeight() - (0.4) - mcClient2.thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(mcClient2.thePlayer.rotationPitch - (float)amountD2);
   }

   public static final float[] resolveAngleArray3(int posX, int posY, int posZ, EnumFacing enumFacing) {
      
      
      EntitySnowball entitySnowball = new EntitySnowball(Minecraft.getMinecraft().theWorld);
      entitySnowball.posX = posX + (0.5);
      entitySnowball.posY = posY + (0.5);
      entitySnowball.posZ = posZ + (0.5);
      EntitySnowball entitySnowball2 = entitySnowball;
      entitySnowball2.posX = entitySnowball2.posX + enumFacing.getDirectionVec().getX() * (0.25);
      entitySnowball2.posY = entitySnowball2.posY + enumFacing.getDirectionVec().getY() * (0.25);
      entitySnowball2.posZ = entitySnowball2.posZ + enumFacing.getDirectionVec().getZ() * (0.25);
      return resolveAngleArray2(entitySnowball);
   }

   public static final float transformAngle2(float amountF, float amountF2) {
      float amountF3 = Math.abs(amountF2 - amountF) % 360.0F;
      return amountF3 > 180.0F ? 360.0F - amountF3 : amountF3;
   }
}
