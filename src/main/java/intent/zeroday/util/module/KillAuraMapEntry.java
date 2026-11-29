package intent.zeroday.util.module;

import java.util.Map.Entry;

public final class KillAuraMapEntry<K, V> implements Entry<K, V> {
   private transient K valueRef;
   private transient V valueRef2;

   @Override
   public K getKey() {
      return this.valueRef;
   }

   @Override
   public V setValue(V v) {
      Object valueRef2 = this.valueRef2;
      this.valueRef2 = (V)v;
      return (V)valueRef2;
   }

   @Override
   public V getValue() {
      return this.valueRef2;
   }

   public KillAuraMapEntry(K k, V v2) {
      this.valueRef = (K)k;
      this.valueRef2 = (V)v2;
   }
}
