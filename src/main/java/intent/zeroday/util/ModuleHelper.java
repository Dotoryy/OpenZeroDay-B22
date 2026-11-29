package intent.zeroday.util;

import intent.zeroday.event.Event;
import java.util.function.BiConsumer;

public final class ModuleHelper {
   public transient Object valueRef;
   public transient Class<? extends Event<?>> componentRef;
   public transient BiConsumer<Object, Event<?>> biConsumer;

   public ModuleHelper(Class<? extends Event<?>> componentRef, Object valueRef, BiConsumer<Object, Event<?>> biConsumer2) {
      this.componentRef = componentRef;
      this.valueRef = valueRef;
      this.biConsumer = biConsumer2;
   }
}
