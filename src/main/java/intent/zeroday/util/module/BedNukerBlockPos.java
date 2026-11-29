package intent.zeroday.util.module;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class BedNukerBlockPos {
   public static float factor;
   public static float factor2;

   public static final boolean canAcceptBlockPos(BlockPos pos) {
      
      
      
      
      return resolveBlock(pos).canCollideCheck(resolveBlockState(pos), false);
   }

   public static final void updateVec3(Vec3 vec) {
      
      
      float[] floatValArr = resolveAngleArray6(vec);
      Minecraft.getMinecraft()
         .getNetHandler()
         .getNetworkManager()
         .processPacket2(new C05PacketPlayerLook(floatValArr[0], floatValArr[1], Minecraft.getMinecraft().thePlayer.onGround));
   }

   public static final float[] resolveAngleArray(BlockPos pos2) {
      
      
      EntitySnowball entitySnowball = new EntitySnowball(Minecraft.getMinecraft().theWorld, pos2.getX(), pos2.getY(), pos2.getZ());
      double deltaX = entitySnowball.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entitySnowball.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY = (entitySnowball.getEntityBoundingBox().minY + entitySnowball.getEntityBoundingBox().maxY) / (2.0)
         - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (Math.PI + 0.0)) - 90.0F;
      float amountF2 = (float)(-Math.atan2(deltaY, amountD) * (180.0) / (Math.PI + 0.0));
      float amountF3 = transformAngle(Minecraft.getMinecraft().thePlayer.rotationPitch, amountF2, 1000.0F);
      float amountF4 = transformAngle(Minecraft.getMinecraft().thePlayer.rotationYaw, amountF, 1000.0F);
      return new float[]{amountF, amountF2};
   }

   private static final float transformAngle(float amountF, float amountF2, float amountF3) {
      float angleDeg = MathHelper.wrapAngleTo180_float(amountF2 - amountF);
      if (angleDeg > amountF3) {
         angleDeg = amountF3;
      }

      if (angleDeg < -amountF3) {
         angleDeg = -amountF3;
      }

      return amountF + angleDeg;
   }

   public static final float[] resolveAngleArray2(double posX, double posY, double posZ, EnumFacing enumFacing) {
      
      
      EntitySnowball entitySnowball2 = new EntitySnowball(Minecraft.getMinecraft().theWorld);
      entitySnowball2.posX = posX + (0.5);
      entitySnowball2.posY = posY - (2.7035252353);
      entitySnowball2.posZ = posZ + (0.5);
      entitySnowball2.posX = entitySnowball2.posX + enumFacing.getDirectionVec().getX() * (0.25);
      entitySnowball2.posY = entitySnowball2.posY + enumFacing.getDirectionVec().getY() * (0.25);
      entitySnowball2.posZ = entitySnowball2.posZ + enumFacing.getDirectionVec().getZ() * (0.25);
      return resolveAngleArray4(entitySnowball2.posX, entitySnowball2.posY, entitySnowball2.posZ);
   }

   public static final float[] resolveAngleArray3(BlockPos pos3) {
      
      
      EnumFacing[] enumFacingArr = EnumFacing.values();
      
      int length = enumFacingArr.length;
      
      float amountF = 1.0F;
      float amountF2 = 1.0F;
      int value = length;
      if (length >= 0) {
            EnumFacing enumFacing2 = enumFacingArr[0];
            BlockPos pos4 = pos3.offset(enumFacing2);
            EnumFacing enumFacing3 = enumFacing2.getOpposite();
            Vec3 vec2 = new Vec3(pos4).addVector(0.5, 0.5, 0.5).add(new Vec3(enumFacing3.getDirectionVec()).computeVec3FromDouble(0.5).normalize());
            amountF = resolveAngleArray6(vec2)[0];
            amountF2 = resolveAngleArray6(vec2)[1];
            if (canAcceptBlockPos(pos4)) {
               return new float[]{amountF, amountF2};
            }

            vec2 = new Vec3(pos3).addVector(0.5, 0.5, 0.5).add(new Vec3(enumFacing2.getDirectionVec()).computeVec3FromDouble(0.5).normalize());
            amountF = resolveAngleArray6(vec2)[0];
            amountF2 = resolveAngleArray6(vec2)[1];
            return new float[]{amountF, amountF2};
         }

         value = 2;

      float[] floatValArr2 = new float[value];
      floatValArr2[0] = 1.0F;
      floatValArr2[1] = 1.0F;
      return floatValArr2;
   }

   public static final float resolveAngle(Entity entity2) {
      double deltaX = entity2.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity2.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY = entity2.posY - (1.6) + entity2.getEyeHeight() - Minecraft.getMinecraft().thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(Minecraft.getMinecraft().thePlayer.rotationPitch - (float)amountD2);
   }

   private static final float[] resolveAngleArray4(double posX, double posY, double posZ) {
      double deltaX = posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaY = posY - Minecraft.getMinecraft().thePlayer.posY;
      double deltaZ = posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      return new float[]{
         (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (Math.PI - 0.0)) - 90.0F,
         (float)(-Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793))
      };
   }

   public static final Vec3 getVec3() {
      return new Vec3(
         Minecraft.getMinecraft().thePlayer.posX,
         Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight(),
         Minecraft.getMinecraft().thePlayer.posZ
      );
   }

   public static final float[] resolveAngleArray5(int posX, int posY, int posZ, EnumFacing enumFacing4) {
      
      
      EntitySnowball entitySnowball3 = new EntitySnowball(Minecraft.getMinecraft().theWorld);
      entitySnowball3.posX = posX;
      entitySnowball3.posY = posY;
      entitySnowball3.posZ = posZ;
      EntitySnowball entitySnowball4 = entitySnowball3;
      entitySnowball4.posX = entitySnowball4.posX + enumFacing4.getDirectionVec().getX() * (0.25);
      EntitySnowball entitySnowball5 = entitySnowball3;
      entitySnowball5.posY = entitySnowball5.posY + enumFacing4.getDirectionVec().getY() * (0.25);
      EntitySnowball entitySnowball6 = entitySnowball3;
      entitySnowball6.posZ = entitySnowball6.posZ + enumFacing4.getDirectionVec().getZ() * (0.25);
      return resolveAngleArray7(entitySnowball3);
   }

   public static final float[] resolveAngleArray6(Vec3 vec3) {
      float[] floatValArr3;
      float[] floatValArr4;
      float angleDeg;
      byte byteData;
      label14: {
         
         Vec3 vec4 = getVec3();
         double amountD = vec3.xCoord - vec4.xCoord + (0.5);
         
         double amountD2 = vec3.yCoord - vec4.yCoord + (0.5);
         double amountD3 = vec3.zCoord - vec4.zCoord + (0.5);
         double distance = Math.sqrt(amountD * amountD + amountD3 * amountD3);
         float amountF = (float)Math.toDegrees(Math.atan2(amountD3, amountD)) - 90.0F;
         float amountF2 = (float)(-Math.atan2(amountD2, distance) * (180.0) / (Math.PI - 0.0));
         floatValArr3 = new float[2];
         floatValArr4 = floatValArr3;
         byteData = 0;
         angleDeg = MathHelper.wrapAngleTo180_float(amountF);
         floatValArr3[0] = angleDeg;
            floatValArr4 = floatValArr3;
            byteData = 1;
            if (Minecraft.getMinecraft().gameSettings.keyBindJump.pressed) {
               angleDeg = 90.0F;
               break label14;
            }

            angleDeg = amountF2;

         angleDeg = MathHelper.wrapAngleTo180_float(angleDeg);
      }

      floatValArr4[byteData] = angleDeg;
      return floatValArr3;
   }

   public static final float[] resolveAngleArray7(Entity entity3) {
      return new float[]{
         resolveAngle2(entity3) + Minecraft.getMinecraft().thePlayer.rotationYaw, resolveAngle(entity3) + Minecraft.getMinecraft().thePlayer.rotationPitch
      };
   }

   public static final Block resolveBlock(BlockPos pos5) {
      
      
      return Minecraft.getMinecraft().theWorld.getBlockState(pos5).getBlock();
   }

   public static final IBlockState resolveBlockState(BlockPos pos6) {
      
      
      return Minecraft.getMinecraft().theWorld.getBlockState(pos6);
   }

   public static final float resolveAngle2(Entity entity4) {
      double deltaX = entity4.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity4.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = deltaZ < 0.0 && deltaX < 0.0
         ? 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX))
         : (deltaZ < 0.0 && deltaX > 0.0 ? (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX)) : Math.toDegrees(-Math.atan(deltaX / deltaZ)));
      return MathHelper.wrapAngleTo180_float(-Minecraft.getMinecraft().thePlayer.rotationYaw - (float)amountD);
   }

   public static final float getAngle() {
      return MathHelper.wrapAngleTo180_float(Minecraft.getMinecraft().thePlayer.rotationPitch) - factor;
   }

   public static final float getAngle2() {
      return MathHelper.wrapAngleTo180_float(Minecraft.getMinecraft().thePlayer.rotationYaw) - factor2;
   }
}
