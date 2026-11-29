package intent.zeroday.util;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.apache.commons.lang3.Validate;

public final class AbstractListHelper<E> extends AbstractList<E> {
   private transient E valueRef;
   private transient List<E> entries;

   @Override
   public void clear() {
      if (this.valueRef == null) {
            super.clear();
         } else {
            for (int idx = 0; idx < this.size(); idx++) {
               this.set(idx, this.valueRef);
            }
         }
   }

   @Override
   public int size() {
      return this.entries.size();
   }

   public static final <E> AbstractListHelper<E> resolveAbstractListHelper(int value, E e) {
      Validate.notNull(e);
      Object[] objArr = new Object[value];
      Arrays.fill(objArr, e);
      return new AbstractListHelper<>(Arrays.asList((E[])objArr), (E)e);
   }

   public static final <E> AbstractListHelper<E> resolveAbstractListHelper2(E e2, E... eArr) {
      return new AbstractListHelper<>(Arrays.asList((E[])eArr), (E)e2);
   }

   public AbstractListHelper(List<E> list, @Nullable E e3) {
      this.entries = list;
      this.valueRef = (E)e3;
   }

   @Nonnull
   @Override
   public E get(int value) {
      return this.entries.get(value);
   }

   public static final <E> AbstractListHelper<E> getAbstractListHelper() {
      return new AbstractListHelper<>();
   }

   @Override
   public E set(int value, E e4) {
      Validate.notNull(e4);
      return this.entries.set(value, (E)e4);
   }

   @Override
   public void add(int value, E e5) {
      Validate.notNull(e5);
      this.entries.add(value, (E)e5);
   }

   @Override
   public E remove(int value) {
      return this.entries.remove(value);
   }

   public AbstractListHelper() {
      this(new ArrayList<>(), null);
   }
}
