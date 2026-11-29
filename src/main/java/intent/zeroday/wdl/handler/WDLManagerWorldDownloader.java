package intent.zeroday.wdl.handler;

import java.lang.reflect.Field;

public final class WDLManagerWorldDownloader {
   
   
   

   public static final void handleObject(Object target, Class targetClass, Object target2) {
      
      Class targetClass2;
      label20: {
         
         
         
         Object target3 = target;
         if (target instanceof Class) {
               targetClass2 = (Class)target;
               target = null;
               break label20;
            }

            target3 = target;

         targetClass2 = target3.getClass();
      }

      try {
         Field field = resolveField(targetClass2, targetClass);
         field.set(target, target2);
      } catch (Exception ex) {
         throw new RuntimeException("WorldDownloader: Couldn't set Field of type \"" + targetClass + "\" from object \"" + target + "\" to " + target2 + "!", ex);
      }
   }

   public static final Object transformObject(Object target, Class targetClass) {
      
      
      Class targetClass2;
      if (target instanceof Class) {
         targetClass2 = (Class)target;
         target = null;
      } else {
         targetClass2 = target.getClass();
      }

      try {
         Field field2 = resolveField(targetClass2, targetClass);
         return targetClass.cast(field2.get(target));
      } catch (Exception ex2) {
         throw new RuntimeException("WorldDownloader: Couldn't get Field of type \"" + targetClass + "\" from object \"" + target + "\" !", ex2);
      }
   }

   

   

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final Field resolveField(Class targetClass, Class targetClass2) {
      java.lang.reflect.Field field3;
      
      Field[] fieldArr = targetClass.getDeclaredFields();
      
      Field[] fieldArr2 = fieldArr;
      int length = fieldArr.length;
      
      int value = 0;
      if ((value >= length)) {
         throw new RuntimeException("WorldDownloader: Couldn't steal Field of type \"" + targetClass2 + "\" from class \"" + targetClass + "\" !");
      }

      while (true) {
         Field field4 = fieldArr2[value];
         field3 = field4;
         

         if (field4.getType().equals(targetClass2)) {
            try {
               field4.setAccessible(true);
               field3 = field4;
               break;
            } catch (Exception ex3) {
               throw new RuntimeException("WorldDownloader: Couldn't steal Field of type \"" + targetClass2 + "\" from class \"" + targetClass + "\" !", ex3);
            }
         }

         if (++value >= length) {
            throw new RuntimeException("WorldDownloader: Couldn't steal Field of type \"" + targetClass2 + "\" from class \"" + targetClass + "\" !");
         }
      }

      return field3;
   }

   

   public static final void handleObject2(Object target, Class targetClass, Class targetClass2, Object target2) {
      
      

      try {
         Field field5 = resolveField(targetClass, targetClass2);
         field5.set(target, target2);
      } catch (Exception ex4) {
         throw new RuntimeException(
            "WorldDownloader: Couldn't set Field of type \"" + targetClass2 + "\" from object \"" + target + "\" to " + target2 + "!",
            ex4
         );
      }
   }

   public static final Object transformObject2(Object target, Class targetClass, Class targetClass2) {
      
      

      try {
         Field field6 = resolveField(targetClass, targetClass2);
         return targetClass2.cast(field6.get(target));
      } catch (Exception ex5) {
         throw new RuntimeException("WorldDownloader: Couldn't get Field of type \"" + targetClass2 + "\" from object \"" + target + "\" !", ex5);
      }
   }
}
