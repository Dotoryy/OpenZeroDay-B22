package intent.zeroday.audio;
import intent.zeroday.util.ThreadHandler;


import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;

public final class GuiMusicGuiMusic {
   
   public static float renderPos;
   
   public static boolean hasGuiMusicHttpPipeline = false;
   public static boolean activeState = true;
   public static GuiMusicHttpPipeline guiMusicHttpPipeline;
   public static boolean activeState2 = false;
   
   public static boolean activeState3;

   

   public static final void updateString(String str) {
      
      
      ChatComponentText chatComponentText = new ChatComponentText("");
      chatComponentText.appendSibling(new ChatComponentText("[").setChatStyle(new ChatStyle().setColor(EnumChatFormatting.GRAY)));
      chatComponentText.appendSibling(new ChatComponentText("Music").setChatStyle(new ChatStyle().setColor(EnumChatFormatting.RED)));
      chatComponentText.appendSibling(new ChatComponentText("] ").setChatStyle(new ChatStyle().setColor(EnumChatFormatting.GRAY)));
      chatComponentText.appendSibling(new ChatComponentText(str).setChatStyle(new ChatStyle().setColor(EnumChatFormatting.YELLOW)));
      Minecraft.getMinecraft().thePlayer.addChatMessage(chatComponentText);
   }

   

   public static final void updateState() {
      if (guiMusicHttpPipeline != null) {
         guiMusicHttpPipeline.updateState4();
         hasGuiMusicHttpPipeline = false;
         activeState3 = true;
      }
   }

   public static final void updateString2(String str) {
      
      
      updateState2();
      new ThreadHandler(str).start();
   }

   public static final void updateAngle(float amountF) {
      
      
      
      renderPos = amountF;
      
      if ((guiMusicHttpPipeline != null)) {
         guiMusicHttpPipeline.resolveGuiMusicHttpPipeline7((int)renderPos);
      }
   }

   public static final void updateState2() {
      
      
      
      GuiMusicHttpPipeline guiMusicHttpPipeline2 = guiMusicHttpPipeline;
      if (guiMusicHttpPipeline == null) {
            return;
         }

         guiMusicHttpPipeline2 = guiMusicHttpPipeline;

      guiMusicHttpPipeline2.updateState();
      guiMusicHttpPipeline = null;
      hasGuiMusicHttpPipeline = false;
      activeState3 = false;
   }

   

   public static final void updateState3() {
      
      
      
      
      GuiMusicHttpPipeline guiMusicHttpPipeline3 = guiMusicHttpPipeline;
      if (guiMusicHttpPipeline == null) {
            return;
         }

         updateAngle(renderPos);
         guiMusicHttpPipeline3 = guiMusicHttpPipeline;

      guiMusicHttpPipeline3.updateState2();
      hasGuiMusicHttpPipeline = true;
      activeState3 = false;
   }
}
