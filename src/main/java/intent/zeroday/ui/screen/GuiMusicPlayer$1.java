package intent.zeroday.ui.screen;


// $VF: synthetic class
public final class GuiMusicPlayer$1 implements Runnable {
   transient GuiMusicPlayer guiMusicPlayer;

   GuiMusicPlayer$1(GuiMusicPlayer guiMusicPlayer2) {
      this.guiMusicPlayer = guiMusicPlayer2;
      
   }

   @Override
   public void run() {
      
      
      
      
      
      
      

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException interruptedException) {
         interruptedException.printStackTrace();
      }

      String str = GuiMusicPlayer.labelText + ": - :" + GuiMusicPlayer.labelText4 + ":" + GuiMusicPlayer.labelText3;
      if (GuiMusicPlayer.trapNationText.equals("Trap Nation")) {
         if (this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries2) != null) {
            this.guiMusicPlayer.handleDistance2(0.0, this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries2));
         }
      } else if (GuiMusicPlayer.trapNationText.equals("Chill Nation")) {
         if (this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries) != null) {
            this.guiMusicPlayer.handleDistance(0.0, this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries));
         }
      } else if (GuiMusicPlayer.trapNationText.equals("NoCopyrightSounds")) {
         if (this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries3) != null) {
            this.guiMusicPlayer.handleDistance3(0.0, this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries3));
         }
      } else if (GuiMusicPlayer.trapNationText.equals("Trap Town")) {
         if (this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries6) != null) {
            this.guiMusicPlayer.handleDistance6(0.0, this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries6));
         }
      } else if (GuiMusicPlayer.trapNationText.equals("Vevo")) {
         if (this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries7) != null) {
            this.guiMusicPlayer.handleDistance4(0.0, this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries7));
         }
      } else if (GuiMusicPlayer.trapNationText.equals("G*59 Records") && this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries8) != null) {
         this.guiMusicPlayer.handleDistance5(0.0, this.guiMusicPlayer.transformString(str, GuiMusicPlayer.entries8));
      }
   }
}
