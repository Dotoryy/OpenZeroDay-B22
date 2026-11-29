package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.ZeroCloseableHelper;
import intent.zeroday.util.HttpPipelineReceiverExt;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import javaFlacEncoder.FLACFileWriter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.text.WordUtils;

public final class Zero extends Module {
   transient HttpPipelineReceiverExt aizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt;
   public static boolean activeState = false;
   transient Thread threadRef;
   public transient TimerUtil timerUtil;
   public static boolean activeState2;
   public static boolean activeState3 = false;
   public static List<String> seeList = Arrays.asList("be:b", "see:c");
   public static Thread threadRef2;
   public static float debugFPS;
   public static Thread threadRef3;
   public static volatile boolean hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt;
   transient ZeroCloseableHelper zeroCloseableHelper;
   public static String threadRef22 = "";

   @Override
   public void updateState() {
      if (this.isEnabled()) {
         ;
      }
   }

   public Zero() {
      super("Zero", "Zero is your personal voice assistant.", 0, -597760, Category.PLAYER);
      
      
      
      
      this.aizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt = new HttpPipelineReceiverExt("AIzaSyBOti4mM-6x9WDnZIjIeyEU21OpBXqWBgw");
      this.timerUtil = new TimerUtil();
      this.updateState13();
      this.active12 = true;
   }

   @Override
   public void onEnable() {
      
      activeState2 = false;
      debugFPS = 0.0F;
      mc.thePlayer.playSound("random.levelup", 2.0F, 0.7F);
      if (this.zeroCloseableHelper == null) {
         this.zeroCloseableHelper = new ZeroCloseableHelper(FLACFileWriter.FLAC);
      } else {
         this.zeroCloseableHelper.updateState();
      }

      if (mc.theWorld != null) {
         this.aizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt.setAutoText("en");
         hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt = true;
         this.threadRef = new Zero$1(this);
         this.threadRef.start();
         this.aizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt.updateZeroZeroHelperApi(new Zero$2(this));
      }
   }

   public void onRender2D(EventRender2D eventRender2D) {
      
      
      
      
      
      
      
      
      
      
      if (!eventRender2D.isPre()) {
         if (activeState2) {
            if (debugFPS > 0.0F) {
               Minecraft.getMinecraft();
               debugFPS = (float)(debugFPS + (0.1 - debugFPS) / (5 * Minecraft.getDebugFPS() * (0.04)));
            }

            if (debugFPS < 2.0F) {
               EventBus.unregister(this);
               activeState2 = false;
            }
         }

         if (debugFPS > 205.0F || Float.isNaN(debugFPS) || Float.isInfinite(debugFPS)) {
            debugFPS = 0.0F;
         }

         if (debugFPS < 205.0F && !activeState2) {
            Minecraft.getMinecraft();
            debugFPS = (float)(debugFPS + (205.0F - debugFPS) / (5 * Minecraft.getDebugFPS() * (0.04)));
         }

         mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/assistantbg.png"));
         GlStateManager.enableBlend();
         GlStateManager.color(0.0F, 0.0F, 0.0F, 0.7F);
         GlStateManager.disableAlpha();
         Gui.processDouble10(debugFPS - 211.0F, 150.0, 0.0, 0.0, 211.0, 61.0, 211.0, 61.0);
         if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            FontManager.customFontRenderer15
               .resolveIndex10(
                  "Zero Assistant",
                  debugFPS / 2.0F - FontManager.customFontRenderer15.resolveIndex4("Zero Assistant") / 2 + debugFPS - 206.0F,
                  160.0F,
                  -1
               );
            int value = 0;

            for (int idx = 0; idx < WordUtils.wrap(threadRef22, 40, "**", true).length(); idx++) {
               if (WordUtils.wrap(threadRef22, 40, "**", true).charAt(idx) == "**".toCharArray()[0]) {
                  value++;
               }
            }

            String wrap = WordUtils.wrap(threadRef22, 40, "**", true);

            for (int idx2 = 0; idx2 < value + 1; idx2++) {
               String str = wrap.split(Pattern.quote("**"))[idx2];
               FontManager.customFontRenderer15.resolveIndex9(str, 5.0F, 175 + idx2 * 10, -1);
            }
         } else {
            mc.fontRendererObj
               .computeIntFromString(
                  "Zero Assistant",
                  (int)(debugFPS / 2.0F - mc.fontRendererObj.getStringWidth("Zero Assistant") / 2) + (int)debugFPS - 205,
                  160.0F,
                  -1
               );
            int value2 = 0;

            for (int idx3 = 0; idx3 < WordUtils.wrap(threadRef22, 40, "**", true).length(); idx3++) {
               if (WordUtils.wrap(threadRef22, 40, "**", true).charAt(idx3) == "**".toCharArray()[0]) {
                  value2++;
               }
            }

            String wrap2 = WordUtils.wrap(threadRef22, 40, "**", true);

            for (int idx4 = 0; idx4 < value2 + 1; idx4++) {
               String str2 = wrap2.split(Pattern.quote("**"))[idx4];
               mc.fontRendererObj.drawStringWithShadow(str2, 5.0F, 175 + idx4 * 10, -1);
            }
         }
      }
   }

   @Override
   public void onDisable() {
      
      activeState2 = true;
      this.zeroCloseableHelper.close();
      mc.thePlayer.playSound("note.harp", 2.0F, 0.7F);
      hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt = false;
      this.aizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt.updateState();

      try {
         this.threadRef.stop();
         threadRef3.stop();
         threadRef2.stop();
      } catch (Exception ex) {
         ex.printStackTrace();
      }

      threadRef22 = "";
   }
}
