package intent.zeroday.util;
import intent.zeroday.ui.component.GuiZeroHelperHandler;


import intent.zeroday.ZeroDayClient;
import java.io.File;
import java.util.Iterator;

public final class ThreadEntry extends Thread {
   

   @Override
   public void run() {
      
      
      

      for (GuiZeroHelperHandler guiZeroHelperHandler : ZeroDayClient.guiZeroDevelopManager.entries2) {
         if (guiZeroHelperHandler.expanded) {
            GuiFalseZeroDevelop.writeFile(new File(GuiFalseZeroDevelop.getFile(), guiZeroHelperHandler.labelText + ".txt"), VertexFormatElementHelper.resolveList(guiZeroHelperHandler), true);
         }
      }
   }

   

   

   public ThreadEntry() {
   }
}
