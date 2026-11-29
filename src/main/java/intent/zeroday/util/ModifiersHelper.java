package intent.zeroday.util;

import java.lang.reflect.Field;

public final class ModifiersHelper {
   private transient Class<?> componentRef;
   
   private transient String nameText;

   public void processString(String str, Object target) throws NoSuchFieldException, IllegalAccessException {
      
      Field field = this.componentRef.getDeclaredField(str);
      field.setAccessible(true);
      Field field2 = Field.class.getDeclaredField("modifiers");
      field2.setAccessible(true);
      field2.setInt(field, field.getModifiers() & -17);
      field.set(null, target);
   }

   

   public ModifiersHelper(String str) {
      try {
         this.componentRef = Class.forName(str);
      } catch (ClassNotFoundException classNotFoundException) {
         classNotFoundException.printStackTrace();
      }
   }

   
}
