package intent.zeroday.ui.component;

import java.util.Map.Entry;

public final class GuiZeroMapEntry<K, V> implements Entry<K, V> {
   private transient K valueRef;
   private transient V valueRef2;

   @Override
   public V getValue() {
      return this.valueRef2;
   }

   public K transformObject(K k) {
      return this.valueRef = (K)k;
   }

   public GuiZeroMapEntry(K k2, V v) {
      this.valueRef = (K)k2;
      this.valueRef2 = (V)v;
   }

   @Override
   public V setValue(V v2) {
      return this.valueRef2 = (V)v2;
   }

   @Override
   public K getKey() {
      return this.valueRef;
   }
}
