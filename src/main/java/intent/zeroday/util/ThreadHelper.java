package intent.zeroday.util;
import intent.zeroday.audio.GuiMusicHttpPipeline;


public final class ThreadHelper extends Thread {
   public transient MainmenuHelper mainmenuHelper;

   @Override
   public void run() {
      
      

      try {
         MainmenuHelper.guiMusicHttpPipeline = new GuiMusicHttpPipeline(this.mainmenuHelper.inputStream);
         float amountF = 50.0F;
         MainmenuHelper.guiMusicHttpPipeline.resolveGuiMusicHttpPipeline5(false);
         MainmenuHelper.updateAngle(amountF);
         MainmenuHelper.guiMusicHttpPipeline.updateState2();
         MainmenuHelper.hasGuiMusicHttpPipeline = true;
         MainmenuHelper.activeState2 = false;
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   public ThreadHelper(MainmenuHelper mainmenuHelper2) {
      super();
      this.mainmenuHelper = mainmenuHelper2;
      
   }
}
