package intent.zeroday.wdl.handler;

import intent.zeroday.ui.screen.GuiWdlSaveProgress;
import intent.zeroday.wdl.WDLManager;

public final class WDLManagerRunnableTask implements Runnable {
   private transient GuiWdlSaveProgress guiWdlSaveProgress;

   public WDLManagerRunnableTask(GuiWdlSaveProgress guiWdlSaveProgress2) {
      this.guiWdlSaveProgress = guiWdlSaveProgress2;
      
   }

   @Override
   public void run() {
      
      WDLManager.minecraft.displayGuiScreen(this.guiWdlSaveProgress);
   }
}
