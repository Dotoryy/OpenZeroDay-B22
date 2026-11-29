package intent.zeroday.ui.screen;

import java.io.File;
import javax.swing.filechooser.FileFilter;

// $VF: synthetic class
public final class GuiZeroDevelopManager$1 extends FileFilter {
   transient GuiZeroDevelopManager guiZeroDevelopManager;

   GuiZeroDevelopManager$1(GuiZeroDevelopManager guiZeroDevelopManager2) {
      super();
      this.guiZeroDevelopManager = guiZeroDevelopManager2;
      
   }

   @Override
   public boolean accept(File file) {
      
      boolean directory = file.isDirectory();
      if (directory) {
            return true;
         }

         directory = file.getName().toLowerCase().endsWith(".class");

      return directory;
   }

   @Override
   public String getDescription() {
      return "Java Class File (*.class)";
   }
}
