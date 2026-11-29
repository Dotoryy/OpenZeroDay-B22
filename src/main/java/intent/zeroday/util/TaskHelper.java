package intent.zeroday.util;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

public final class TaskHelper extends JFrame implements IAssetTaskCallback {
   private transient JProgressBar jProgressBar;
   private transient JLabel preparingJLabel;

   @Override
   public void updateDistance(double amountD) {
      int value = (int)FontRendererExt.transformDistance(amountD, 0.0, 100.0);
   }

   @Override
   public void updateString(String str) {
      
      MCEFUtil.processString3("Task changed to \"%s\"", str);
   }

   public TaskHelper() {
      super();
      
      this.preparingJLabel = new JLabel("Preparing...");
      this.jProgressBar = new JProgressBar();
   }

   @Override
   public void resetState() {
   }
}
