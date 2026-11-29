package intent.zeroday.util;

import intent.zeroday.ZeroDayClient;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public final class AltsUtil {
   
   public static String nameText;
   public static String nameText2;
   public static String nameText3;
   public static String products;
   public static String nameText4;
   
   public static String nameText5;
   
   public static String nameText6;

   public static final String transformString(String str) {
      try {
         return URLEncoder.encode(str, StandardCharsets.UTF_8.toString());
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
         throw new RuntimeException(unsupportedEncodingException.getCause());
      }
   }

   

   

   public static final String getString() {
      
      return "https://api.alts.top/products";
   }

   static {
      nameText2 = "order?";
      nameText6 = "order=";
      nameText4 = "https://api.alts.top/";
      products = "products";
      nameText = "email=";
      nameText5 = "ZeroDay/b" + ZeroDayClient.clientBuildVersion;
   }




   public static final String transformString2(String str, String str2) {
      
      return "https://api.alts.top/order?order=" + transformString(str) + "&" + "email=" + transformString(str2);
   }
}
