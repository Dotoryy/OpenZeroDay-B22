package intent.zeroday.ui.screen;

import java.io.File;
import javax.swing.filechooser.FileFilter;

// $VF: synthetic class
public final class GuiDownloads$1 extends FileFilter {
   transient GuiDownloads guiDownloads;

   GuiDownloads$1(GuiDownloads guiDownloads2) {
      super();
      this.guiDownloads = guiDownloads2;
      
   }

   @Override
   public String getDescription() {
      return "Text File (*.txt)";
   }

   @Override
   public boolean accept(File file) {
      
      boolean directory = file.isDirectory();
      if (directory) {
            return true;
         }

         directory = file.getName().toLowerCase().endsWith(".txt");

      return directory;
   }
}
