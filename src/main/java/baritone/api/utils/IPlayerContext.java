package baritone.api.utils;

import baritone.api.utils.BetterBlockPos;
import java.util.Optional;
import net.minecraft.block.BlockSlab;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.World;

public interface IPlayerContext {
   IPlayerController playerController();

   default Vec3 playerHead() {
      return new Vec3(this.player().posX, this.player().posY + this.player().getEyeHeight(), this.player().posZ);
   }

   EntityPlayerSP player();

   default Optional getOptional() {
      
      
      
      
      MovingObjectPosition movingObjectPosition = this.objectMouseOver();
      

      MovingObjectPosition movingObjectPosition2 = movingObjectPosition;
      if (movingObjectPosition2 != null) {
         MovingObjectPosition movingObjectPosition3 = movingObjectPosition;
         if (movingObjectPosition3.typeOfHit == MovingObjectType.BLOCK) {
            return Optional.of(movingObjectPosition.getBlockPos());
         }
      }

      return Optional.empty();
   }

   default boolean canAcceptBlockPos(BlockPos pos) {
      
      
      return this.getOptional().equals(Optional.of(pos));
   }

   default BetterBlockPos playerFeet() {
      
      
      BetterBlockPos pos2 = new BetterBlockPos(this.player().posX, this.player().posY + 0.1251, this.player().posZ);
      return this.world().getBlockState(pos2).getBlock() instanceof BlockSlab ? pos2.upPos() : pos2;
   }

   World world();

   MovingObjectPosition objectMouseOver();

   default PlayerRotation playerRotations() {
      return new PlayerRotation(this.player().rotationYaw, this.player().rotationPitch);
   }

   ICachedWorldData getCachedWorldData();

   default Vec3 getVec3() {
      return new Vec3(this.player().posX, this.player().posY, this.player().posZ);
   }

   default Optional getOptional2() {
      
      
      
      
      MovingObjectPosition movingObjectPosition4 = this.objectMouseOver();
      

      MovingObjectPosition movingObjectPosition5 = movingObjectPosition4;
      if (movingObjectPosition5 != null) {
         MovingObjectPosition movingObjectPosition6 = movingObjectPosition4;
         if (movingObjectPosition6.typeOfHit == MovingObjectType.ENTITY) {
            return Optional.of(movingObjectPosition4.entityHit);
         }
      }

      return Optional.empty();
   }
}
