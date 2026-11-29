package intent.zeroday.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class JndiUtil {
   

   public static final boolean canAcceptString(String str) {
      
      Pattern pattern = Pattern.compile("\\{jndi\\:ldap\\:\\/\\/[^}]*\\}");
      Matcher matcher2 = pattern.matcher(str);
      return matcher2.find();
   }

   

   
}
