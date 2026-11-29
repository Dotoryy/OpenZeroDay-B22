package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiAutoHelper;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.File;
import java.util.Iterator;

// $VF: synthetic class
public final class GuiAutoBuildEditor$2 extends Thread {
   
   transient GuiAutoBuildEditor guiAutoBuildEditor;

   GuiAutoBuildEditor$2(GuiAutoBuildEditor guiAutoBuildEditor2) {
      super();
      this.guiAutoBuildEditor = guiAutoBuildEditor2;
      
   }

   

   

   @Override
   public void run() {
      
      
      File[] fileArr = GuiFalseZeroDevelop.getFile3().listFiles();
      File[] fileArr2 = fileArr;
         int length = fileArr.length;

         for (int idx = 0; idx < length; idx++) {
            File file = fileArr2[idx];
            file.delete();
         }

         for (GuiAutoHelper guiAutoHelper : this.guiAutoBuildEditor.entries) {
            GuiFalseZeroDevelop.writeFile(new File(GuiFalseZeroDevelop.getFile3(), guiAutoHelper.labelText + ".txt"), this.guiAutoBuildEditor.resolveList(guiAutoHelper), true);
         }
   }
}
