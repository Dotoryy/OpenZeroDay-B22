package intent.zeroday.util;

import intent.zeroday.event.Event;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;

public final class EventBusHelper {
   public transient Map<BiConsumer<Object, Event<?>>, Object> lookupMap = new ConcurrentHashMap<>();

   public Map<BiConsumer<Object, Event<?>>, Object> getLookupMap() {
      return this.lookupMap;
   }

   public EventBusHelper(BiConsumer<Object, Event<?>> biConsumer, Object target) {
      this.lookupMap.put(biConsumer, target);
   }

   public void updateBiConsumer(BiConsumer<Object, Event<?>> biConsumer2) {
      this.lookupMap.remove(biConsumer2);
   }

   public void setLookupMap(Map<BiConsumer<Object, Event<?>>, Object> map) {
      this.lookupMap = map;
   }

   public void handleBiConsumer(BiConsumer<Object, Event<?>> biConsumer3, Object target) {
      this.lookupMap.put(biConsumer3, target);
   }

   public void updateState() {
      this.lookupMap.clear();
   }
}
