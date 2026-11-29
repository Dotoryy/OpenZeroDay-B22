package intent.zeroday.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

public final class ConfigTemplateParser {
   
   private transient ArrayList<String> entries = new ArrayList<>();
   public static String nameText;
   private transient HashMap<String, String> lookupMap = new HashMap<>();
   private transient String[] textValueArray;

   static {
      nameText = "=";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public HashMap getHashMap() {
      
      
      String[] textArr = this.textValueArray;
      int length = this.textValueArray.length;
      
      int value = 0;
      if ((value >= length)) {
         return this.lookupMap;
      }

      label45:
      while (true) {
         String str = textArr[value];
         str = str.substring(str.indexOf("_") + 1, str.lastIndexOf("<"));
         Iterator iter = this.entries.iterator();
         boolean next;
         next = iter.hasNext();

         while (true) {
            while (next) {
               String str2 = (String)iter.next();
               next = str.startsWith("key");
               if (next) {
                     this.lookupMap.put(str2, this.transformString(str));
                  }

                  next = iter.hasNext();
            }

            if (++value >= length) {
                  break label45;
               }
               break;

            
         }
      }

      return this.lookupMap;
   }

   

   public void updateStringArray(String... textArr2) {
      this.entries.addAll(Arrays.asList(textArr2));
   }

   public ConfigTemplateParser(String[] textArr3) {
      this.textValueArray = textArr3;
   }

   private String transformString(String str) {
      return str.substring(str.indexOf(">") + 1);
   }
}
