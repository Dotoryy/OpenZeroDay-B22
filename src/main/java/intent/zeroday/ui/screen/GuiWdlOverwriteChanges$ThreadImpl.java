package intent.zeroday.ui.screen;
import intent.zeroday.ui.screen.GuiWdlOverwriteChanges;
import intent.zeroday.wdl.handler.WdlMessageType;
import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.GuiWdlBackupUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import net.minecraft.client.resources.I18n;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

// $VF: synthetic class
public final class GuiWdlOverwriteChanges$ThreadImpl extends Thread {
   private transient DateFormat yyyyDateFormat;
   private transient boolean expanded;
   transient GuiWdlOverwriteChanges guiWdlOverwriteChanges;

   public GuiWdlOverwriteChanges$ThreadImpl(GuiWdlOverwriteChanges guiWdlOverwriteChanges2, boolean expanded) {
      super();
      
      this.guiWdlOverwriteChanges = guiWdlOverwriteChanges2;
      this.yyyyDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
      this.expanded = expanded;
   }

   @Override
   public void run() {
        
        
        
        
        
        
        
        
        try {
            try {
                String str = String.valueOf(WDLManager.transformString(WDLManager.worldDownloaderERROR)) + "_" + this.yyyyDateFormat.format(new Date()) + "_user" + (this.expanded ? ".zip" : "");
                if (this.expanded) {
                    GuiWdlOverwriteChanges.handleGuiWdlOverwriteChanges2(this.guiWdlOverwriteChanges, I18n.format("wdl.gui.overwriteChanges.backingUp.zip", str));
                } else {
                    GuiWdlOverwriteChanges.handleGuiWdlOverwriteChanges2(this.guiWdlOverwriteChanges, I18n.format("wdl.gui.overwriteChanges.backingUp.folder", str));
                }
                File file = WDLManager.saveHandler.getWorldDirectory();
                File file2 = new File(file.getParentFile(), str);
                if (file2.exists()) {
                    throw new IOException("Backup target (" + file2 + ") already exists!");
                }
                if (this.expanded) {
                    GuiWdlBackupUtil.writeFile4(file, file2, this.guiWdlOverwriteChanges);
                    return;
                }
                GuiWdlBackupUtil.writeFile3(file, file2, this.guiWdlOverwriteChanges);
                return;
            }
            catch (Exception exception) {
                WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.generalError.failedToSetUpEntityUI", new Object[0]);
                return;
            }
        }
        finally {
            GuiWdlOverwriteChanges.handleGuiWdlOverwriteChanges(this.guiWdlOverwriteChanges, false);
            WDLManager.activeState2 = true;
            GuiWdlOverwriteChanges.resolveMinecraft(this.guiWdlOverwriteChanges).displayGuiScreen(null);
            WDLManager.syncStorage();
        }
    }
}
