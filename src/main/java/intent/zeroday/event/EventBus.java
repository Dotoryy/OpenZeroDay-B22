package intent.zeroday.event;

import intent.zeroday.util.EventBusHelper;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;

public final class EventBus {
   
   
   public transient Map<Class<? extends Event<?>>, EventBusHelper> listenerRegistry = new HashMap<>();
   
   public static EventBus eventBus = new EventBus();

   public void handleClass(Class<? extends Event<?>> targetClass, BiConsumer<Object, Event<?>> biConsumer) {
      if (this.listenerRegistry.containsKey(targetClass)) {
         this.listenerRegistry.get(targetClass).updateBiConsumer(biConsumer);
      }
   }

   public static final void unregister(Object target) {
      Object target2 = target;
         if (target2 != null) {
            Method[] methodArr;
            int length = (methodArr = target.getClass().getDeclaredMethods()).length;

            for (int idx = 0; idx < length; idx++) {
               Method method = methodArr[idx];
               int value = method.getModifiers() & 8;
               if (value == 0) {
                  int length2 = method.getParameterTypes().length;
                  if (length2 == 1) {
                     boolean assignableFrom = Event.class.isAssignableFrom(method.getParameterTypes()[0]);
                     if (assignableFrom) {
                        boolean annotationPresent = method.isAnnotationPresent(EventTarget.class);
                        if (!annotationPresent && eventBus.listenerRegistry.containsKey(method.getParameterTypes()[0])) {
                           EventBusHelper eventBusHelper = eventBus.listenerRegistry.get(method.getParameterTypes()[0]);
                           if (eventBusHelper.lookupMap.containsValue(target)) {
                              HashMap map = new HashMap();
                              Iterator iter = eventBusHelper.lookupMap.entrySet().iterator();

                              while (iter.hasNext()) {
                                 Iterator iter2 = iter;
                                 Entry mapEntry = (Entry)iter2.next();
                                 if (mapEntry.getValue() == target) {
                                    map.put((BiConsumer)mapEntry.getKey(), method.getParameterTypes()[0]);
                                 }
                              }

                              for (Entry mapEntry2 : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (map.entrySet())) {
                                 eventBus.handleClass((Class<? extends Event<?>>)mapEntry2.getValue(), (BiConsumer<Object, Event<?>>)mapEntry2.getKey());
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
   }

   

   

   public void post(Event<?> event2) {
      if (this.listenerRegistry.containsKey(event2.getClass())) {
         Map map = this.listenerRegistry.get(event2.getClass()).getLookupMap();

         for (Entry mapEntry : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (map.entrySet())) {
            try {
               ((BiConsumer)mapEntry.getKey()).accept(mapEntry.getValue(), event2);
            } catch (Throwable err2) {
               err2.printStackTrace();
            }
         }
      }
   }

   

   private BiConsumer resolveBiConsumer(Class targetClass, Method method2) throws Throwable {
      
      Lookup lookup2 = MethodHandles.lookup();
      CallSite callSite = LambdaMetafactory.metafactory(
         lookup2,
         "accept",
         MethodType.methodType(BiConsumer.class),
         MethodType.methodType(void.class, Object.class, Object.class),
         lookup2.findVirtual(targetClass, method2.getName(), MethodType.methodType(void.class, method2.getParameterTypes()[0])),
         MethodType.methodType(void.class, targetClass, method2.getParameterTypes()[0])
      );
      return (BiConsumer)callSite.getTarget().invokeExact();
   }

   public BiConsumer resolveBiConsumer2(Class targetClass, Method method3) {
      
      

      try {
         return this.resolveBiConsumer(targetClass, method3);
      } catch (Throwable err3) {
         err3.printStackTrace();
         return null;
      }
   }

   public static final void syncStorage() {
      
      
      Class targetClass = null;

      try {
         targetClass = Class.forName(new Throwable().getStackTrace()[1].getClassName());
      } catch (ClassNotFoundException classNotFoundException) {
         System.err.println("Unable to subscribe to event from class inference.");
         classNotFoundException.printStackTrace();
         return;
      }

      Method[] methodArr2;
      int length = (methodArr2 = targetClass.getDeclaredMethods()).length;

      for (int idx = 0; idx < length; idx++) {
         Method method4 = methodArr2[idx];
         if ((method4.getModifiers() & 8) == 0
            && method4.getParameterTypes().length == 1
            && Event.class.isAssignableFrom(method4.getParameterTypes()[0])
            && !method4.isAnnotationPresent(EventTarget.class)) {
            method4.setAccessible(true);
            BiConsumer biConsumer2 = eventBus.resolveBiConsumer2(targetClass, method4);
            eventBus.handleClass2((Class<? extends Event<?>>)method4.getParameterTypes()[0], biConsumer2, null);
         }
      }
   }

   public static final void register(Object target) {
      
      
      Method[] methodArr3;
      int length = (methodArr3 = target.getClass().getDeclaredMethods()).length;

      for (int idx = 0; idx < length; idx++) {
         Method method5 = methodArr3[idx];
         if ((method5.getModifiers() & 8) == 0
            && method5.getParameterTypes().length == 1
            && Event.class.isAssignableFrom(method5.getParameterTypes()[0])
            && !method5.isAnnotationPresent(EventTarget.class)) {
            BiConsumer biConsumer3 = eventBus.resolveBiConsumer2(target.getClass(), method5);
            eventBus.handleClass2((Class<? extends Event<?>>)method5.getParameterTypes()[0], biConsumer3, target);
         }
      }
   }

   public void handleClass2(Class<? extends Event<?>> targetClass, BiConsumer<Object, Event<?>> biConsumer4, Object target) {
      if (this.listenerRegistry.containsKey(targetClass)) {
         this.listenerRegistry.get(targetClass).handleBiConsumer(biConsumer4, target);
      } else {
         this.listenerRegistry.put(targetClass, new EventBusHelper(biConsumer4, target));
      }
   }
}
