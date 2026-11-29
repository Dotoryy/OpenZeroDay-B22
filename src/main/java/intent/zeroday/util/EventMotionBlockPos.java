package intent.zeroday.util;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;

public final class EventMotionBlockPos {
   private transient float factor;
   public transient double coordVal;
   public transient double coordVal2;
   public transient double coordVal3;
   private transient float factor2;

   public double getCoordVal3() {
      return this.coordVal3;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos(double coordVal2) {
      this.coordVal2 = coordVal2;
      return this;
   }

   public static final EventMotionBlockPos resolveEventMotionBlockPos2(BlockPos pos) {
      return new EventMotionBlockPos(pos.getX(), pos.getY(), pos.getZ());
   }

   public EventMotionBlockPos resolveEventMotionBlockPos3(double posX, double posY, double posZ) {
      this.coordVal3 += posX;
      this.coordVal += posY;
      this.coordVal2 += posZ;
      return this;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos4(double coordVal) {
      this.coordVal = coordVal;
      return this;
   }

   public double getCoordVal2() {
      return this.coordVal2;
   }

   public EventMotionBlockPos(int coordVal3, int coordVal, int coordVal2) {
      this.coordVal3 = coordVal3;
      this.coordVal = coordVal;
      this.coordVal2 = coordVal2;
      this.factor = 0.0F;
      this.factor2 = 0.0F;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos5(double coordVal3) {
      this.coordVal3 = coordVal3;
      return this;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos6(int posX, int posY, int posZ) {
      this.coordVal3 -= posX;
      this.coordVal -= posY;
      this.coordVal2 -= posZ;
      return this;
   }

   public Block getBlock() {
      
      
      return Minecraft.getMinecraft().theWorld.getBlockState(this.getBlockPos()).getBlock();
   }

   public EventMotionBlockPos(double coordVal3, double coordVal, double coordVal2) {
      this.coordVal3 = coordVal3;
      this.coordVal = coordVal;
      this.coordVal2 = coordVal2;
      this.factor = 0.0F;
      this.factor2 = 0.0F;
   }

   public double getCoordVal() {
      return this.coordVal;
   }

   public float getFactor2() {
      return this.factor2;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos7(double posX, double posY, double posZ) {
      this.coordVal3 -= posX;
      this.coordVal -= posY;
      this.coordVal2 -= posZ;
      return this;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos8(float factor2) {
      this.factor2 = factor2;
      return this;
   }

   public float getFactor() {
      return this.factor;
   }

   public BlockPos getBlockPos() {
      return new BlockPos(this.getCoordVal3(), this.getCoordVal(), this.getCoordVal2());
   }

   public EventMotionBlockPos(double coordVal3, double coordVal, double coordVal2, float factor, float factor2) {
      this.coordVal3 = coordVal3;
      this.coordVal = coordVal;
      this.coordVal2 = coordVal2;
      this.factor = factor;
      this.factor2 = factor2;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos9(int posX, int posY, int posZ) {
      this.coordVal3 += posX;
      this.coordVal += posY;
      this.coordVal2 += posZ;
      return this;
   }

   public EventMotionBlockPos resolveEventMotionBlockPos10(float factor) {
      this.factor = factor;
      return this;
   }
}
