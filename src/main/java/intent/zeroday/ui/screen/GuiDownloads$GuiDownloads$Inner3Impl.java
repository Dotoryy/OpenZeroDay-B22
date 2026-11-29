package intent.zeroday.ui.screen;

import intent.zeroday.alt.AltAccountManager;
import intent.zeroday.util.GuiDownloadsHelper;
import intent.zeroday.util.HttpPipelineExt;
import intent.zeroday.util.GuiDownloadsHttpPipeline;
import intent.zeroday.auth.model.GuiApiAltsUtil;

// $VF: synthetic class
public final class GuiDownloads$GuiDownloads$Inner3Impl extends GuiDownloads$ThreadImpl {
   public transient String labelText;
   transient GuiDownloads guiDownloads;
   public transient String labelText2;

   public GuiDownloads$GuiDownloads$Inner3Impl(GuiDownloads guiDownloads2, String labelText2, String labelText) {
      super(guiDownloads2);
      
      
      this.guiDownloads = guiDownloads2;
      this.labelText2 = labelText2;
      this.labelText = labelText;
   }

   @Override
   public void run() {
      
      
      
      HttpPipelineExt httpPipelineExt = GuiDownloadsHttpPipeline.resolveHttpPipelineExt(this.labelText, this.labelText2);

      for (GuiDownloadsHelper guiDownloadsHelper : httpPipelineExt.entries) {
         GuiApiAltsUtil.updateAltAccountManager(new AltAccountManager(guiDownloadsHelper.getLabelText2(), guiDownloadsHelper.getLabelText()));
      }

      if (httpPipelineExt.message != null) {
         this.retreivingOrderText = "\u00a7cError! " + httpPipelineExt.message;
      } else {
         GuiApiAltsUtil.updateState();
         this.retreivingOrderText = "\u00a7aSucess! Imported " + httpPipelineExt.entries.size() + " alt" + (httpPipelineExt.entries.size() == 1 ? "" : "s");
      }

      try {
         Thread.sleep(1000L);
      } catch (InterruptedException interruptedException) {
         interruptedException.printStackTrace();
      }

      this.expanded = true;
   }
}
