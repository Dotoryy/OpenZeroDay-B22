package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

// $VF: synthetic class
public final class GuiLinkedWorlds$Entry {
   public transient String labelText;
   private transient List<String> entries;
   public transient String labelText2;

   public List getList() {
      
      
      
      List list = this.entries;
      if (this.entries == null) {
            this.entries = new ArrayList<>();
            this.entries.add("Defined dimensions:");
            File file = new File(WDLManager.minecraft.mcDataDir, "saves");
            File file2 = new File(file, WDLManager.transformString(this.labelText));
            File[] fileArr = file2.listFiles();
            if (fileArr != null) {
               File[] fileArr2 = fileArr;
               int length = fileArr.length;

               for (int idx = 0; idx < length; idx++) {
                  File file3 = fileArr2[idx];
                  if (file3.listFiles() != null && file3.listFiles().length != 0) {
                     if (file3.getName().equals("region")) {
                        this.entries.add(" * Overworld (#0)");
                     } else if (file3.getName().startsWith("DIM")) {
                        String substring = file3.getName().substring(3);
                        if (substring.equals("-1")) {
                           this.entries.add(" * Nether (#-1)");
                        } else if (substring.equals("1")) {
                           this.entries.add(" * The End (#1)");
                        } else {
                           this.entries.add(" * #" + substring);
                        }
                     }
                  }
               }
            }
         }

         list = this.entries;

      return list;
   }

   public GuiLinkedWorlds$Entry(String labelText, String labelText2) {
      this.labelText = labelText;
      this.labelText2 = labelText2;
   }
}
