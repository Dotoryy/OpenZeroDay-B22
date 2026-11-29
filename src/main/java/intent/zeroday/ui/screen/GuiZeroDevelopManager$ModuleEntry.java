package intent.zeroday.ui.screen;

import intent.zeroday.module.Module;
import java.io.File;

// $VF: synthetic class
public final class GuiZeroDevelopManager$ModuleEntry {
   public transient Module module;
   public transient boolean expanded;
   transient GuiZeroDevelopManager guiZeroDevelopManager;
   public transient File dataFile;
   public transient long lastTimeMs;

   public void updateState() {
      
      
      
      
      boolean enabled = this.module.enabled;
      
      int keyBind = this.module.keyBind;
      
      this.guiZeroDevelopManager.updateGuiZeroDevelopManagerModuleEntry(this);
      this.guiZeroDevelopManager.writeGuiZeroDevelopManagerModuleEntry(this);
      Module module2 = this.module;
      if (this.module != null && enabled) {
            this.module.toggle();
         }

         module2 = this.module;

      module2.keyBind = keyBind;
   }

   public GuiZeroDevelopManager$ModuleEntry(GuiZeroDevelopManager guiZeroDevelopManager2, Module module3, File file) {
      this.guiZeroDevelopManager = guiZeroDevelopManager2;
      
      this.module = module3;
      this.dataFile = file;
      this.lastTimeMs = file.lastModified();
   }
}
