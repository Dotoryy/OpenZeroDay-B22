package intent.zeroday.util;
import intent.zeroday.audio.GuiMusicGuiMusic;
import intent.zeroday.audio.GuiMusicHttpPipeline;


import intent.zeroday.ZeroDayClient;
import java.net.URL;

public final class ThreadHandler extends Thread {
   private transient String nameText;

   @Override
   public void run() {
      
      

      try {
         URL urL = new URL(this.nameText);
         GuiMusicGuiMusic.guiMusicHttpPipeline = new GuiMusicHttpPipeline(urL);
         float amountF = 0.014925373F * ZeroDayClient.guiMusicPlayer.scaledHeight * 100.0F;
         GuiMusicGuiMusic.guiMusicHttpPipeline.resolveGuiMusicHttpPipeline5(false);
         GuiMusicGuiMusic.updateAngle(amountF);
         GuiMusicGuiMusic.guiMusicHttpPipeline.updateState2();
         GuiMusicGuiMusic.hasGuiMusicHttpPipeline = true;
         GuiMusicGuiMusic.activeState3 = false;
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   public ThreadHandler(String nameText) {
      super();
      this.nameText = nameText;
      
   }
}
