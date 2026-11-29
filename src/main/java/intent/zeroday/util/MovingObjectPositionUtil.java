package intent.zeroday.util;
import baritone.api.utils.PlayerRotation;


import net.minecraft.entity.Entity;
import baritone.api.utils.BaritoneRotationUtil;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class MovingObjectPositionUtil {
   private MovingObjectPositionUtil() {
   }

   public static final MovingObjectPosition resolveMovingObjectPosition(Entity entity2, PlayerRotation rotation, double amountD) {
      
      
      Vec3 vec = entity2.getPositionEyes(1.0F);
      Vec3 vec2 = BaritoneRotationUtil.resolveVec3(rotation);
      Vec3 vec3 = vec.addVector(vec2.xCoord * amountD, vec2.yCoord * amountD, vec2.zCoord * amountD);
      return entity2.worldObj.rayTraceBlocks(vec, vec3, false, false, true);
   }
}
