package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import intent.zeroday.util.EventMotionBlockPos;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;

public final class EventBlockCollision extends Event<EventBlockCollision> {
   private transient EventMotionBlockPos eventMotionBlockPos;
   private transient AxisAlignedBB axisAlignedBB;
   private transient Block block;
   private transient Entity entity;

   public Block getBlock() {
      return this.block;
   }

   public EventMotionBlockPos getEventMotionBlockPos() {
      return this.eventMotionBlockPos;
   }

   public AxisAlignedBB getAxisAlignedBB() {
      return this.axisAlignedBB;
   }

   public EventBlockCollision(Entity entity2, EventMotionBlockPos eventMotionBlockPos2, AxisAlignedBB box, Block block2) {
      this.entity = entity2;
      this.eventMotionBlockPos = eventMotionBlockPos2;
      this.axisAlignedBB = box;
      this.block = block2;
   }

   public void setAxisAlignedBB(AxisAlignedBB box2) {
      this.axisAlignedBB = box2;
   }

   public Entity getEntity() {
      return this.entity;
   }
}
