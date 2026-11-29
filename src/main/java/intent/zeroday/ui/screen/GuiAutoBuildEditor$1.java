package intent.zeroday.ui.screen;
import intent.zeroday.ui.screen.GuiAutoBuildEditor;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.File;


// $VF: synthetic class
public final class GuiAutoBuildEditor$1 extends Thread {
   transient GuiAutoBuildEditor guiAutoBuildEditor;
   

   

   GuiAutoBuildEditor$1(GuiAutoBuildEditor guiAutoBuildEditor2) {
      super();
      this.guiAutoBuildEditor = guiAutoBuildEditor2;
      
   }

   

   @Override
   public void run() {
        File[] fileArray;
        
        File[] fileArray2 = fileArray = GuiFalseZeroDevelop.getFile3().listFiles();
        int length = fileArray.length;
        
        int value = 0;
        boolean enabled = true;
        do {
            if ((enabled && !(enabled = false))) continue;
            File file = fileArray2[value];
            boolean enabled2 = file.getName().contains(".DS_Store");
            if ((!enabled2)) {
                try {
                    enabled2 = this.guiAutoBuildEditor.entries.add(this.guiAutoBuildEditor.resolveGuiAutoHelper(file));
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            ++value;
        } while (value < length);
    }
}
