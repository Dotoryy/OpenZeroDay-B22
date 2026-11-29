package intent.zeroday.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public final class ClientUtil {
   public static final Class<?> resolveClass(Type type) {
      
      boolean matchesType = type instanceof Class;
      if (matchesType) {
            return (Class<?>)type;
         }

         matchesType = type instanceof ParameterizedType;

      return matchesType ? (Class)((ParameterizedType)type).getRawType() : null;
   }

   private ClientUtil() {
   }
}
