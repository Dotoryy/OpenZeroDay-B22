package intent.zeroday.util.module;
import intent.zeroday.ui.component.GuiZeroHelperEntry;

import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.GuiShadersExtUtil;
import intent.zeroday.util.GuiFalseZeroDevelop;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class PickBlockFriendsUtil {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void updateState() {
      
      
      
      
      
      List list2 = GuiShadersExtUtil.resolveList(GuiFalseZeroDevelop.getFile2() + File.separator + "Friends.txt");
      
      ArrayList list = new ArrayList();
      list.add(GuiShadersExtUtil.getString());
      
      Iterator iter = GuiZeroGuiZero.itemList.iterator();
      

      while (true) {
         Object target;
         if (!iter.hasNext()) {
            target = GuiFalseZeroDevelop.getFile2() + File.separator + "Friends.txt";
            GuiShadersExtUtil.writeString4((String)target, list);
               return;
         } else {
            target = iter.next();
         }

         GuiZeroHelperEntry guiZeroHelperEntry = (GuiZeroHelperEntry)target;
         list.add(String.valueOf(guiZeroHelperEntry.labelText) + ":" + guiZeroHelperEntry.labelText2);
      }
   }

   public static final void initialize() {
        
        
        
        List list = GuiShadersExtUtil.resolveList(GuiFalseZeroDevelop.getFile2() + File.separator + "Friends.txt");
        
        Iterator iterator = list.iterator();
        boolean enabled = true;
        block2: while (true) {
            block7: {
                if ((!enabled || (enabled = false))) {
                    String str = (String)iterator.next();
                    try {
                        String str2 = str;
                        String str3 = "#";
                        if (str2.startsWith(str3)) break block7;
                            str2 = str;
                            str3 = ":";
                        String str4 = str2.split(str3)[0];
                        String str5 = str.split(":")[1];
                        GuiZeroGuiZero.handleString(str4, str5);
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
            }
            do {
                if (iterator.hasNext()) continue block2;
            } while (false);
            break;
        }
    }
}
