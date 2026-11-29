package intent.zeroday.ui.component;
import intent.zeroday.util.GuiClientApi;
import intent.zeroday.util.GuiClientApiHelper;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.GuiClientGuiClient;
import intent.zeroday.util.TimerUtil;


import intent.zeroday.module.impl.render.HentaiExplorer;
import java.util.Base64;
import net.minecraft.client.renderer.GlStateManager;

public final class GuiCustomGuiShaders {
   public transient boolean hasOut;
   public transient boolean expanded;
   public transient int offsetPx;
   public transient int offsetPx2;
   public transient GuiClientApiHelper guiClientApiHelper;
   public transient String bytes;
   public transient TimerUtil timerUtil;
   public transient int textureID;

   public void handleIndex(int offsetPx2, int offsetPx) {
      this.guiClientApiHelper.resize(this.offsetPx2 = offsetPx2, this.offsetPx = offsetPx);
   }

   public void writeString(String str, boolean enabled, boolean enabled2, String str2) {
      
      
      if (!this.hasOut || !str.equals(this.bytes)) {
         if (this.bytes != null) {
            if (this.canAcceptString(this.bytes)) {
               this.bytes = null;
            } else if (!this.timerUtil.hasTimeElapsed(500L, true)) {
               return;
            }
         }

         String format = String.format(
            "<html>\r\n\t<style>\r\n\t\tbody {\r\n\t\t\tmargin: 0px;\r\n\t\t\tpadding: 0px;\r\n\t\t\tbackground-color: %s\r\n\t\t}\r\n\t\t.video {\r\n\t\t\theight: 100VH;\r\n\t\t\twidth: 100VW;\r\n\t\t\tmargin: 0px;\r\n\t\t\tpadding: 0px;\r\n\t\t}\r\n\t</style>\r\n\t<body>\r\n\t\t<video autoplay controls %s loop id=\"player\" src=\"%s\" class=\"video\">\r\n\t\t</video>\r\n\t</body>\r\n</html>",
            str2,
            enabled2 ? "muted" : "",
            str
         );
         String bytes = str.startsWith("file://") ? str : String.format("data:text/html;base64,%s", Base64.getEncoder().encodeToString(format.getBytes()));
         if (!this.canAcceptString(bytes)) {
            boolean condition = this.bytes == null;
            this.bytes = bytes;
            this.timerUtil.reset();
            if (!condition) {
               System.out.println("Loading URL " + bytes);
               this.updateString2(bytes);
               if (enabled) {
                  this.handleIndex3(5, 5);
                  this.hasOut = true;
               }
            }
         }
      }
   }

   public void updateAngle(float amountF) {
      
      this.guiClientApiHelper.runJS("document.getElementById(\"player\").volume = " + amountF + ";", null);
   }

   private void handleIndex2(int value, int value2) {
      try {
         Thread.sleep(200L);
      } catch (InterruptedException interruptedException) {
         interruptedException.printStackTrace();
      }

      this.handleIndex5(value, value2);
   }

   public void writeString2(String str, String str2) {
      
      if (!this.hasOut || !str.equals(this.bytes)) {
         if (this.bytes != null) {
            if (this.canAcceptString(this.bytes)) {
               this.bytes = null;
            } else if (!this.timerUtil.hasTimeElapsed(500L, true)) {
               return;
            }
         }

         String format = String.format(
            "<html>\r\n\t<style>\r\n\t\tbody {\r\n\t\t\tmargin: 0px;\r\n\t\t\tpadding: 0px;\r\n\t\t\tbackground-color: %s\r\n\t\t}\r\n\t\t.video {\r\n\t\t\theight: 100VH;\r\n\t\t\twidth: 100VW;\r\n\t\t\tmargin: 0px;\r\n\t\t\tpadding: 0px;\r\n\t\t}\r\n\t</style>\r\n\t<body>\r\n\t\t<img src=\"%s\" style='object-fit: contain;' class=\"video\">\r\n\t\t</img>\r\n\t</body>\r\n</html>",
            str2,
            str
         );
         
         
         String bytes = String.format("data:text/html;base64,%s", Base64.getEncoder().encodeToString(format.getBytes()));
         if (!this.canAcceptString(bytes)) {
            boolean condition = this.bytes == null;
            this.bytes = bytes;
            this.timerUtil.reset();
            if (!condition) {
               System.out.println("Loading URL " + bytes);
               this.updateString2(bytes);
               this.hasOut = true;
            }
         }
      }
   }

   public int getIndex() {
      return this.textureID != -1 ? this.textureID : (this.textureID = this.guiClientApiHelper.getTextureID());
   }

   public GuiCustomGuiShaders(String str) {
      
      
      this.textureID = -1;
      this.timerUtil = new TimerUtil();
      this.updateString(str);
   }

   public void handleIndex3(int value, int value2) {
      new Thread((java.lang.Runnable) (() -> this.handleIndex2(value, value2))).start();
   }

   public void updateString(String str) {
      
      
      if (this.guiClientApiHelper == null) {
         GuiClientApi guiClientApi = GuiClientGuiClient.getMcefHelper();
         if (guiClientApi == null) {
            return;
         }

         this.textureID = -1;
         this.guiClientApiHelper = guiClientApi.resolveGuiClientApiHelper(str == null ? GuiClientCefBrowser.labelText : str, false);
      }
   }

   public boolean canAcceptString(String str) {
      return this.getString().equals(str);
   }

   public void updateState() {
      
      
      if (HentaiExplorer.hentaiExplorer != null) {
         this.updateAngle((float)(HentaiExplorer.hentaiExplorer.volumeSetting.getValue() / (100.0)));
      }

      this.handleIndex5(5, 5);
   }

   public void renderOverlay() {
      GlStateManager.bindTexture(this.getIndex());
   }

   public void writeString3(String bytes) {
      
      if (!bytes.equals(this.bytes)) {
         if (!this.canAcceptString(bytes)) {
            boolean condition = this.bytes == null;
            this.bytes = bytes;
            if (!condition) {
               System.out.println("Loading URL " + bytes);
               this.updateString2(bytes);
               this.hasOut = false;
            }
         }
      }
   }

   public String getString() {
      return this.guiClientApiHelper.getURL();
   }

   public void updateString2(String str) {
      this.guiClientApiHelper.loadURL(str);
   }

   public void handleIndex4(int posX, int posY, int posZ) {
      this.guiClientApiHelper.injectMouseMove(posX, posY, 0, false);
      this.guiClientApiHelper.injectMouseButton(posX, posY, 0, posZ, true, 1);
      this.guiClientApiHelper.injectMouseButton(posX, posY, 0, posZ, false, 1);
      this.guiClientApiHelper.injectMouseMove(0, -10, 0, true);
   }

   public void handleIndex5(int value, int value2) {
      this.handleIndex4(value, value2, 1);
   }
}
