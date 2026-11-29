package intent.zeroday.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;

public final class ZeroDayPanelHelper {
   

   

   public String[] getStringArray() {
      java.util.ArrayList list;
      
      
      

      try {
         File file = new File(GuiFalseZeroDevelop.getFile2(), "panel.c");
         FileReader fileReader = new FileReader(file);
         BufferedReader bufferedReader = new BufferedReader(fileReader);
         ArrayList list2 = new ArrayList();
         Object target = null;

         while (true) {
            String str = (String)(target = bufferedReader.readLine());

            label26: {
               try {
                  if (str == null) {
                     bufferedReader.close();
                     list = list2;
                     return (java.lang.String[]) (list2.toArray(new String[list2.size()]));
                     
                  }
               } catch (Exception ex) {
                  throw ex;
               }

               list = list2;
            }

            list.add(target);
         }
      } catch (Exception ex2) {
         return new String[]{""};
      }
   }

   public void resetState() {
   }

   

   public void updateState() {
      if (Minecraft.getMinecraft().currentScreen != null) {
         ;
      }
   }
}
