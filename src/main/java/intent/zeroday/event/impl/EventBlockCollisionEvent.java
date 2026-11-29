package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public final class EventBlockCollisionEvent extends Event<EventBlockCollisionEvent> {
   public transient AxisAlignedBB axisAlignedBB;
   public transient Block block;
   public transient int count;
   public transient int count2;
   public transient BlockPos blockPos;
   public transient int count3;

   public void setAxisAlignedBB(AxisAlignedBB box) {
      this.axisAlignedBB = box;
   }

   public void setBlockPos(BlockPos pos) {
      this.blockPos = pos;
   }

   public double getDistance() {
      return this.count3;
   }

   public AxisAlignedBB getAxisAlignedBB() {
      return this.axisAlignedBB;
   }

   public double getDistance2() {
      return this.count2;
   }

   public void setBlock(Block block2) {
      this.block = block2;
   }

   public Block getBlock() {
      return this.block;
   }

   public EventBlockCollisionEvent(Block block3, AxisAlignedBB box2, BlockPos pos2, int count2, int count, int count3) {
      this.block = block3;
      this.axisAlignedBB = box2;
      this.blockPos = pos2;
      this.count2 = count2;
      this.count = count;
      this.count3 = count3;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   public double getDistance3() {
      return this.count;
   }
}
