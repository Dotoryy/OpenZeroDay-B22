package intent.zeroday.util;
import intent.zeroday.browser.ICefResourceProvider;


public final class ReflectClassState {
   private transient boolean active;
   private transient boolean active2;
   private transient boolean active3;
   private transient boolean active4;
   private transient Class<? extends ICefResourceProvider> componentRef;
   private transient boolean active5;
   private transient boolean active6;
   private transient boolean active7;

   public static final boolean canAcceptReflectClassState(ReflectClassState reflectClassState) {
      return reflectClassState.active5;
   }

   private ReflectClassState(Class<? extends ICefResourceProvider> componentRef, boolean active5, boolean active4, boolean active7, boolean active, boolean active6, boolean active3, boolean active2) {
      this.componentRef = componentRef;
      this.active5 = active5;
      this.active4 = active4;
      this.active7 = active7;
      this.active = active;
      this.active6 = active6;
      this.active3 = active3;
      this.active2 = active2;
   }

   public static final boolean canAcceptReflectClassState2(ReflectClassState reflectClassState) {
      return reflectClassState.active7;
   }

   public ReflectClassState(Class targetClass, boolean enabled, boolean enabled2, boolean enabled3, boolean enabled4, boolean enabled5, boolean enabled6, boolean enabled7, ReflectClassState reflectClassState) {
      this(targetClass, enabled, enabled2, enabled3, enabled4, enabled5, enabled6, enabled7);
   }

   public static final Class resolveClass(ReflectClassState reflectClassState) {
      return reflectClassState.componentRef;
   }

   public static final boolean canAcceptReflectClassState3(ReflectClassState reflectClassState) {
      return reflectClassState.active;
   }

   public static final boolean canAcceptReflectClassState4(ReflectClassState reflectClassState) {
      return reflectClassState.active4;
   }

   public static final boolean canAcceptReflectClassState5(ReflectClassState reflectClassState) {
      return reflectClassState.active6;
   }

   public static final boolean canAcceptReflectClassState6(ReflectClassState reflectClassState) {
      return reflectClassState.active3;
   }

   public static final boolean canAcceptReflectClassState7(ReflectClassState reflectClassState) {
      return reflectClassState.active2;
   }
}
