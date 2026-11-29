package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.entity.Entity;

public final class EventEntityMoveEntity extends Event<EventEntityMoveEntity> {
   private transient Entity entity;
   private transient float stepHeight;

   public void setStepHeight(float stepHeight) {
      this.stepHeight = stepHeight;
   }

   public EventEntityMoveEntity(Entity entity2, float stepHeight) {
      this.entity = entity2;
      this.stepHeight = stepHeight;
   }

   public Entity getEntity() {
      return this.entity;
   }

   public float getStepHeight() {
      return this.stepHeight;
   }
}
