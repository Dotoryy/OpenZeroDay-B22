package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.entity.Entity;

public final class EventKillAuraEntity extends Event<EventKillAuraEntity> {
   private transient Entity entity;
   private transient Entity entity2;

   public EventKillAuraEntity(Entity entity3) {
      this.entity2 = entity3;
   }

   public Entity getEntity() {
      return this.entity;
   }

   public Entity getEntity2() {
      return this.entity2;
   }
}
