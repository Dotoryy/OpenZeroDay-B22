package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.client.gui.ScaledResolution;

public final class EventRender2D extends Event<EventRender2D> {
   public transient ScaledResolution scaledResolution;

   public void setScaledResolution(ScaledResolution scaledRes) {
      this.scaledResolution = scaledRes;
   }

   public ScaledResolution getScaledResolution() {
      return this.scaledResolution;
   }

   public EventRender2D(ScaledResolution scaledRes2) {
      this.scaledResolution = scaledRes2;
   }
}
