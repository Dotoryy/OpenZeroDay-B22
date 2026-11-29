package intent.zeroday.util;
import intent.zeroday.audio.GuiMusicHttpPipeline;


import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public final class MainmenuHelper {
   public transient InputStream inputStream;
   public static boolean activeState;
   public static GuiMusicHttpPipeline guiMusicHttpPipeline;
   public static float factor;
   
   public static boolean hasGuiMusicHttpPipeline;
   public static boolean activeState2;
   public static boolean activeState3;

   public static final void updateState() {
      if (guiMusicHttpPipeline != null) {
         guiMusicHttpPipeline.updateState4();
         hasGuiMusicHttpPipeline = false;
         activeState2 = true;
      }
   }

   public static final void updateState2() {
      
      
      
      
      GuiMusicHttpPipeline guiMusicHttpPipeline2 = guiMusicHttpPipeline;
      if (guiMusicHttpPipeline == null) {
            return;
         }

         updateAngle(factor);
         guiMusicHttpPipeline2 = guiMusicHttpPipeline;

      guiMusicHttpPipeline2.updateState2();
      hasGuiMusicHttpPipeline = true;
      activeState2 = false;
   }

   static {
      hasGuiMusicHttpPipeline = false;
      activeState3 = true;
      activeState = false;
   }

   public static final void updateAngle(float amountF) {
      
      
      factor = amountF;
      if (guiMusicHttpPipeline != null) {
         guiMusicHttpPipeline.resolveGuiMusicHttpPipeline7((int)factor);
      }
   }

   public static final void updateState3() {
      
      
      
      GuiMusicHttpPipeline guiMusicHttpPipeline3 = guiMusicHttpPipeline;
      if (guiMusicHttpPipeline == null) {
            return;
         }

         guiMusicHttpPipeline3 = guiMusicHttpPipeline;

      guiMusicHttpPipeline3.updateState();
      guiMusicHttpPipeline = null;
      hasGuiMusicHttpPipeline = false;
      activeState2 = false;
   }

   public void syncStorage() {
      
      
      
      
      
      updateState3();
      
      if (this.inputStream == null) {
            try {
               this.inputStream = Minecraft.getMinecraft().mcDefaultResourcePack.getInputStream(new ResourceLocation("ZeroDay/mainmenu/zeroday_main_menu.mp3"));
            } catch (IOException ioException) {
               ioException.printStackTrace();
            }
         }

         new ThreadHelper(this).start();
   }

   
}
