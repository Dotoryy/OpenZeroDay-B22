package intent.zeroday.util;
import intent.zeroday.ui.component.GuiSlideAnimationTimer;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.module.impl.player.RemoteDesktop;
import intent.zeroday.module.impl.player.Scaffold;
import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.src.Config;
import net.minecraft.util.ScreenShotHelper;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public final class RemoteDesktopUpdateImage extends HttpServlet {
   public transient Map<Integer, Integer> lookupMap;
   private transient String nameText = "This is some heavy resource that will be served in an async way";
   private static IntBuffer intBuffer;
   private static int[] intValueArray;

   private static final void updateState() {
      
      ZeroDayClient.computeObjectFromClass(Scaffold.class).toggle();
   }

   private static final void updateState2() {
      Minecraft.getMinecraft().gameSettings.keyBindUseItem.pressed = false;
   }

   private static final void updateFlag(boolean enabled) {
      Minecraft.getMinecraft().gameSettings.keyBindJump.pressed = enabled;
   }

   private static final void writeFlag(boolean enabled) {
      
      if (Minecraft.getMinecraft().currentScreen != null) {
         try {
            Minecraft.getMinecraft().currentScreen.keyTyped(' ', 203);
         } catch (IOException ioException) {
            ioException.printStackTrace();
         }
      } else {
         Minecraft.getMinecraft().gameSettings.keyBindLeft.pressed = enabled;
      }
   }

   private static final void updateState3() {
      Minecraft.getMinecraft().gameSettings.keyBindPickBlock.pressed = false;
   }

   private static final void updateString(String str) {
      

      try {
         ZeroDayClient.updateIndex(Keyboard.getKeyIndex(str.toUpperCase()));
      } catch (Exception ex) {
      }
   }

   private static final void updateState4() {
      
      Minecraft.getMinecraft().rightClickMouse();
      Minecraft.getMinecraft().gameSettings.keyBindUseItem.pressed = true;
   }

   private static final void updateState5() {
      
      Minecraft.getMinecraft().middleClickMouse();
      Minecraft.getMinecraft().gameSettings.keyBindPickBlock.pressed = true;
   }

   private static final void updateState6() {
      
      ZeroDayClient.computeObjectFromClass(Speed.class).toggle();
   }

   public void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
      
      
      boolean condition = httpServletRequest.getParameter("updateImage") != null;
      boolean condition2 = httpServletRequest.getParameter("input") != null;
      boolean condition3 = httpServletRequest.getParameter("click") != null;
      boolean condition4 = httpServletRequest.getParameter("swipe") != null;
      boolean condition5 = httpServletRequest.getParameter("key") != null;
      boolean condition6 = httpServletRequest.getParameter("chat") != null;
      if (condition6) {
         String parameter = httpServletRequest.getParameter("message");
         ZeroDayClient.updateString(parameter);
      }

      if (condition5) {
         String parameter2 = httpServletRequest.getParameter("letter");
         if (parameter2 != null && parameter2.length() == 1) {
            try {
               RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.updateString(parameter2));
            } catch (Exception ex2) {
            }
         }
      }

      if (condition3) {
         double amountD = Double.parseDouble(httpServletRequest.getParameter("x"));
         double amountD2 = Double.parseDouble(httpServletRequest.getParameter("y"));
         boolean enabled = Boolean.parseBoolean(httpServletRequest.getParameter("pressed"));
         RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.renderDistance(amountD, amountD2, enabled));
      }

      if (condition4) {
         double amountD3 = Double.parseDouble(httpServletRequest.getParameter("x"));
         double amountD4 = Double.parseDouble(httpServletRequest.getParameter("y"));
         if (Minecraft.getMinecraft().thePlayer != null) {
            GuiScreen guiScreen = Minecraft.getMinecraft().currentScreen;
            if (guiScreen == null) {
               EntityPlayerSP player2 = Minecraft.getMinecraft().thePlayer;
               player2.rotationYaw = (float)(player2.rotationYaw - amountD3 * (2.0));
               player2 = Minecraft.getMinecraft().thePlayer;
               player2.rotationPitch = (float)(player2.rotationPitch - amountD4 * (2.0));
            } else {
               GuiSlideAnimationTimer.dWheel = amountD4 > 0.0 ? -2 : (amountD4 < 0.0 ? 2 : 0);
            }
         }
      }

      if (condition2) {
         String parameter3 = httpServletRequest.getParameter("key");
         boolean enabled2 = Boolean.parseBoolean(httpServletRequest.getParameter("press"));
         String str = parameter3;
         switch (parameter3.hashCode()) {
            case 65:
               if (str.equals("A")) {
                  RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.writeFlag(enabled2));
               }
               break;
            case 68:
               if (str.equals("D")) {
                  RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.writeFlag3(enabled2));
               }
               break;
            case 76:
               if (str.equals("L")) {
                  if (enabled2) {
                     RemoteDesktop.entries.add(RemoteDesktopUpdateImage::updateState7);
                  } else {
                     RemoteDesktop.entries.add(RemoteDesktopUpdateImage::updateState9);
                  }
               }
               break;
            case 77:
               if (str.equals("M")) {
                  if (enabled2) {
                     RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState5);
                  } else {
                     RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState3);
                  }
               }
               break;
            case 82:
               if (str.equals("R")) {
                  if (enabled2) {
                     RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState4);
                  } else {
                     RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState2);
                  }
               }
               break;
            case 83:
               if (str.equals("S")) {
                  RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.writeFlag2(enabled2));
               }
               break;
            case 87:
               if (str.equals("W")) {
                  RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.writeFlag4(enabled2));
               }
               break;
            case 2390:
               if (str.equals("KA") && enabled2) {
                  RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState8);
               }
               break;
            case 2640:
               if (str.equals("SC") && enabled2) {
                  RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState);
               }
               break;
            case 68949:
               if (str.equals("ESC") && enabled2) {
                  RemoteDesktop.entries.add(RemoteDesktopUpdateImage::syncStorage);
               }
               break;
            case 82311:
               if (str.equals("SPD") && enabled2) {
                  RemoteDesktop.entries.add((java.lang.Runnable) RemoteDesktopUpdateImage::updateState6);
               }
               break;
            case 79100134:
               if (str.equals("SPACE")) {
                  RemoteDesktop.entries.add(() -> RemoteDesktopUpdateImage.updateFlag(enabled2));
               }
         }
      }

      PrintWriter printWriter = httpServletResponse.getWriter();
      String nameText = RemoteDesktop.nameText;
      if (condition) {
         printWriter.println(nameText);
      } else {
         printWriter.println(
            "<!DOCTYPE html>\r\n<html>\r\n<head>\r\n  <meta charset=\"utf-8\">\r\n  <title>Remote Connect</title>\r\n<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=0\"> \r\n  <link href=\"https://intent.store/css/normalize.css\" rel=\"stylesheet\" type=\"text/css\">\r\n  <link href=\"https://intent.store/css/webflow.css\" rel=\"stylesheet\" type=\"text/css\">\r\n<link rel=\"icon\" href=\"https://intent.store/zeroday/favicon.ico\" type=\"image/x-icon\">\r\n  <!-- [if lt IE 9]><script src=\"https://cdnjs.cloudflare.com/ajax/libs/html5shiv/3.7.3/html5shiv.min.js\" type=\"text/javascript\"></script><![endif] -->\r\n  <script type=\"text/javascript\">!function(o,c){var n=c.documentElement,t=\" w-mod-\";n.className+=t+\"js\",(\"ontouchstart\"in o||o.DocumentTouch&&c instanceof DocumentTouch)&&(n.className+=t+\"touch\")}(window,document);</script>\r\n</head>\r\n<body>\r\n<style>\r\n\r\n.disable-dbl-tap-zoom {\r\n  touch-action: manipulation;\r\n}.w-layout-grid {\r\n  display: -ms-grid;\r\n  display: grid;\r\n  grid-auto-columns: 1fr;\r\n  -ms-grid-columns: 1fr 1fr;\r\n  grid-template-columns: 1fr 1fr;\r\n  -ms-grid-rows: auto auto;\r\n  grid-template-rows: auto auto;\r\n  grid-row-gap: 16px;\r\n  grid-column-gap: 16px;\r\n}\r\n\r\n.text-field {\r\n  width: 80%;\r\n  height: 32px;\r\n  margin-bottom: 0px;\r\n  padding-right: 0px;\r\n  padding-left: 8px;\r\n  border: 0px solid #000;\r\n  border-radius: 8px;\r\n  background-color: hsla(0, 0%, 100%, 0.5);\r\n  -webkit-transition: background-color 200ms ease;\r\n  transition: background-color 200ms ease;\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n  font-size: 16px;\r\n}\r\n\r\n.text-field:hover {\r\n  background-color: hsla(0, 0%, 100%, 0.6);\r\n}\r\n\r\n.text-field:focus {\r\n  border-color: #b6b6b6;\r\n  background-color: hsla(0, 0%, 100%, 0.65);\r\n  color: #fff;\r\n}\r\n\r\n.text-field::-webkit-input-placeholder {\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n}\r\n\r\n.text-field:-ms-input-placeholder {\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n}\r\n\r\n.text-field::-ms-input-placeholder {\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n}\r\n\r\n.text-field::placeholder {\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n}\r\n\r\n.form-block {\r\n  margin-bottom: 0px;\r\n}\r\n\r\n.main-overlay {\r\n  position: fixed;\r\n  left: 0%;\r\n  top: 0%;\r\n  right: 0%;\r\n  bottom: 0%;\r\n  display: -webkit-box;\r\n  display: -webkit-flex;\r\n  display: -ms-flexbox;\r\n  display: flex;\r\n  padding: 36px;\r\n  -webkit-box-pack: justify;\r\n  -webkit-justify-content: space-between;\r\n  -ms-flex-pack: justify;\r\n  justify-content: space-between;\r\n  -webkit-box-align: end;\r\n  -webkit-align-items: flex-end;\r\n  -ms-flex-align: end;\r\n  align-items: flex-end;\r\n}\r\n\r\nbody { -webkit-user-select: none; /* Safari */        \r\n-moz-user-select: none; /* Firefox */\r\n-ms-user-select: none; /* IE10+/Edge */\r\nuser-select: none; -webkit-touch-callout: none !important; }\r\nform {-webkit-user-select: none; /* Safari */        \r\n-moz-user-select: none; /* Firefox */\r\n-ms-user-select: none; /* IE10+/Edge */\r\nuser-select: none; } a { -webkit-user-select: none !important; }.move-controls {-webkit-user-select: none; /* Safari */        \r\n-moz-user-select: none; /* Firefox */\r\n-ms-user-select: none; /* IE10+/Edge */\r\nuser-select: none; \r\n  display: -webkit-box;\r\n  display: -webkit-flex;\r\n  display: -ms-flexbox;\r\n  display: flex;\r\n  -webkit-box-orient: vertical;\r\n  -webkit-box-direction: normal;\r\n  -webkit-flex-direction: column;\r\n  -ms-flex-direction: column;\r\n  flex-direction: column;\r\n  -webkit-box-pack: center;\r\n  -webkit-justify-content: center;\r\n  -ms-flex-pack: center;\r\n  justify-content: center;\r\n  -webkit-box-align: center;\r\n  -webkit-align-items: center;\r\n  -ms-flex-align: center;\r\n  align-items: center;\r\n}\r\n\r\n.key-name {\r\n  -webkit-transition: background-color 200ms ease;\r\n  transition: background-color 200ms ease;\r\n -ms-transition: background-color 200ms ease;\r\n  display: -webkit-box;\r\n  display: -webkit-flex;\r\n  display: -ms-flexbox;\r\n  display: flex;\r\n  width: 100%;\r\n  height: 100%;\r\n  min-height: 80px;\r\n  margin-top: 0px;\r\n  margin-bottom: 0px;\r\n  -webkit-box-pack: center;\r\n  -webkit-justify-content: center;\r\n  -ms-flex-pack: center;\r\n  justify-content: center;\r\n  -webkit-box-align: center;\r\n  -webkit-align-items: center;\r\n  -ms-flex-align: center;\r\n  align-items: center;\r\n  border-radius: 20px;\r\n  background-color: rgba(41, 41, 41, 0.75);\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n}\r\n\r\n\r\n.key-name:active {\r\n  background-color: rgba(41, 41, 41, 0.9);\r\n}\r\n\r\n.grid {\r\n  width: 300px;\r\n  margin-bottom: 12px;\r\n  justify-items: center;\r\n  -webkit-box-align: center;\r\n  -webkit-align-items: center;\r\n  -ms-flex-align: center;\r\n  align-items: center;\r\n  grid-column-gap: 16px;\r\n  -ms-grid-columns: 1fr 1fr 1fr;\r\n  grid-template-columns: 1fr 1fr 1fr;\r\n}\r\n\r\n.text-field-2 {\r\n  padding: 24px;\r\n  border: 0px solid #000;\r\n  border-radius: 20px;\r\n  background-color: rgba(41, 41, 41, 0.75);\r\n  font-family: 'SF UI', sans-serif;\r\n  color: #fff;\r\n  font-size: 20px;\r\n  font-weight: 700;\r\n}\r\n\r\n.text-field-2::-webkit-input-placeholder {\r\n  color: #fff;\r\n}\r\n\r\n.text-field-2:-ms-input-placeholder {\r\n  color: #fff;\r\n}\r\n\r\n.text-field-2::-ms-input-placeholder {\r\n  color: #fff;\r\n}\r\n\r\n.text-field-2::placeholder {\r\n  color: #fff;\r\n}\r\n\r\n@media screen and (max-width: 991px) {\r\n  .key-name {\r\n    min-height: 60px;\r\n    min-width: 60px;\r\n    font-size: 24px;\r\n    line-height: 24px;\r\n  }\r\n\r\n  .grid {\r\n    width: 100px;\r\n  }\r\n\r\n  .grid.vertical {\r\n    -webkit-box-pack: end;\r\n    -webkit-justify-content: end;\r\n    -ms-flex-pack: end;\r\n    justify-content: end;\r\n  }\r\n\r\n  .text-field-2 {\r\n    padding: 12px;\r\n    font-size: 12px;\r\n    line-height: 12px;\r\n  }\r\n}\r\n\r\n@media screen and (max-width: 767px) {\r\n  .main-overlay {\r\n    padding: 24px;\r\n  }\r\n\r\n  .key-name {\r\n    width: auto;\r\n    min-width: auto;\r\n    padding: 8px 12px;\r\n    font-size: 16px;\r\n    line-height: 16px;\r\n  }\r\n\r\n  .grid.vertical {\r\n    width: auto;\r\n    grid-auto-flow: row;\r\n    -ms-grid-columns: 1fr;\r\n    grid-template-columns: 1fr;\r\n  }\r\n\r\n  .text-field-2 {\r\n    padding: 6px;\r\n  }\r\n}\r\n\r\n</style>\r\n<img id=\"image\" src=\"\">\r\n  <div class=\"main-overlay\" ontouchstart=\"imageClick(true)\" ontouchend=\"imageClick(false)\">\r\n    <div class=\"move-controls\">\r\n      <form><div class=\"w-layout-grid grid\">\r\n        <div></div>\r\n        <h1 class=\"key-name\">W</h1>\r\n        <div></div>\r\n        <h1 class=\"key-name\">A</h1>\r\n        <h1 class=\"key-name\">S</h1>\r\n        <h1 class=\"key-name\">D</h1>\r\n      </div>\r\n      \r\n    </div></form>\r\n\t <form>\r\n    <input type=\"text\" class=\"text-field-2 w-input\" onkeypress=\"onKey()\" maxlength=\"256\" name=\"Open-Keyboard\" placeholder=\"Open Keyboard\" id=\"Open-Keyboard\">\r\n\t<input type=\"text\" class=\"text-field-2 w-input\" maxlength=\"256\" name=\"Chat\" placeholder=\"Send Chat Message\" id=\"Chat\">\r\n<h1 class=\"key-name\">ESC</h1>\t</form>\r\n    <div class=\"move-controls\">\r\n      <form><div class=\"w-layout-grid grid vertical\">\r\n        <div></div>\r\n        <div></div>\r\n        <div></div>\r\n        <h1 class=\"key-name\">L</h1>\r\n        <h1 class=\"key-name\">M</h1>\r\n        <h1 class=\"key-name\">R</h1>\r\n        <h1 class=\"key-name\">KA</h1>\r\n        <h1 class=\"key-name\">SC</h1>\r\n        <h1 class=\"key-name\">SPD</h1>\r\n      </div><h1 class=\"key-name\">SPACE</h1>\r\n    </div></form>\r\n  </div>\r\n  <script src=\"https://d3e54v103j8qbb.cloudfront.net/js/jquery-3.5.1.min.dc5e7f18c8.js?site=5cae7aabcef5b5429ef90bef\" type=\"text/javascript\" integrity=\"sha256-9/aliU8dGd2tb6OSsuzixeV4y/faTqgFtohetphbbj0=\" crossorigin=\"anonymous\"></script>\r\n  <!-- [if lte IE 9]><script src=\"https://cdnjs.cloudflare.com/ajax/libs/placeholders/3.0.2/placeholders.min.js\"></script><![endif] -->\r\n  <script>\r\n    function imageClick(pressed){\r\n        \r\n        var mouseX = event.changedTouches[0].clientX;\r\n        var mouseY = event.changedTouches[0].clientY;\t\t\r\n\t\tvar width = Math.min($(\"#image\").width(), window.innerWidth);\r\n\t\tvar height = Math.min($(\"#image\").height(), window.innerHeight);\r\n\t\t\r\n\t\tvar relativeX = mouseX / width;\r\n\t\tvar relativeY = mouseY / height;\r\n\t\t\r\n\t\tconsole.log(relativeX + \" \"+  relativeY);\r\n       \r\n\t\tvar query = \"?click&x=\" + relativeX + \"&y=\" + relativeY +\"&pressed=\" + pressed;\r\n\t   $.ajax\r\n            ({\r\n              type: 'get',\r\n\t\t\t   url: query,\r\n\t\t\t   success: function (response) \r\n              { }\r\n            });       \r\n    }\r\n  </script>\r\n</body>\r\n"
         );
         printWriter.println(
            "<script>var isTouchDevice = 'ontouchstart' in document.documentElement;$(\".key-name\").bind((!isTouchDevice ? 'mousedown' : '') + ' touchstart', (e) => {/*console.log(e.target.innerHTML);*/handleInput(e.target.innerHTML, true);});$(\".key-name\").bind((!isTouchDevice ? 'mouseup' : '') + ' touchend', (e) => {e.preventDefault();/*console.log(e.target.innerHTML);*/handleInput(e.target.innerHTML, false);});function onKey(){\r\n\tvar query = \"?key&letter=\" + event.key;\r\n\t   $.ajax\r\n            ({\r\n              type: 'get',\r\n\t\t\t   url: query,\r\n\t\t\t   success: function (response) \r\n              { }\r\n            });\r\n\t\t\t\r\n\tevent.target.value = \"\";\r\n\t\r\n\tvar target = event.target;\r\n\tsetTimeout(() => {\r\n\t\ttarget.value = \"\";\r\n\t}, 50);\r\n} document.addEventListener('touchstart', handleTouchStart, false);        \r\ndocument.addEventListener('touchmove', handleTouchMove, false);\r\n\r\nvar xDown = null;                                                        \r\nvar yDown = null;\r\n\r\nfunction getTouches(evt) {\r\n  return evt.touches ||             // browser API\r\n         evt.originalEvent.touches; // jQuery\r\n}                                                     \r\n\r\nfunction handleTouchStart(evt) {\r\n    const firstTouch = getTouches(evt)[0];                                      \r\n    xDown = firstTouch.clientX;                                      \r\n    yDown = firstTouch.clientY;                                      \r\n};                                                \r\n\r\n $(\"#Chat\").on('keyup', function (e) {\r\n    if (e.key === 'Enter' || e.keyCode === 13) {\r\n        var message = document.getElementById(\"Chat\").value;\r\n\t\tvar query = \"?chat&message=\" + message;\r\n\t\t$.ajax\r\n            ({\r\n              type: 'get',\r\n\t\t\t   url: query,\r\n\t\t\t   success: function (response) \r\n              { }\r\n            });\r\n\t\tdocument.getElementById(\"Chat\").value = \"\";\r\n    }\r\n}); function handleTouchMove(evt) {\r\n    if ( ! xDown || ! yDown ) {\r\n        return;\r\n    }\r\n\r\n    var xUp = evt.touches[0].clientX;                                    \r\n    var yUp = evt.touches[0].clientY;\r\n\r\n    var xDiff = xDown - xUp;\r\n    var yDiff = yDown - yUp;\r\n\t\r\n\tvar query = \"?swipe&x=\" + xDiff + \"&y=\" + yDiff;\r\n\t   $.ajax\r\n            ({\r\n              type: 'get',\r\n\t\t\t   url: query,\r\n\t\t\t   success: function (response) \r\n              { }\r\n            });\r\n\r\n    if ( Math.abs( xDiff ) > Math.abs( yDiff ) ) {/*most significant*/\r\n        if ( xDiff > 0 ) {\r\n            /* left swipe */ \r\n        } else {\r\n            /* right swipe */\r\n        }                       \r\n    } else {\r\n        if ( yDiff > 0 ) {\r\n            /* up swipe */ \r\n        } else { \r\n            /* down swipe */\r\n        }                                                                 \r\n    }\r\n    /* reset values */\r\n    xDown = null;\r\n    yDown = null;                                             \r\n};setInterval(() => {$.ajax\r\n            ({\r\n              type: 'get',\r\n\t\t\t   url: '?updateImage',              success: function (response) \r\n              {\r\n                  document.getElementById(\"image\").src = response;\r\n              }\r\n            });}, 150);function handleInput(key, press){\r\n\t\tvar query = \"?input&key=\" + key + \"&press=\" + press;\r\n\t\t$.ajax\r\n            ({\r\n              type: 'get',\r\n\t\t\t   url: query,\r\n\t\t\t   success: function (response) \r\n              { }\r\n            });\r\n\t}</script>"
         );
         printWriter.println("</html>");
      }
   }

   public RemoteDesktopUpdateImage() {
      this.lookupMap = new HashMap<>();
      this.lookupMap.put(8, 14);
      this.lookupMap.put(32, 57);
      this.lookupMap.put(9, 15);
      this.lookupMap.put(13, 28);
      this.lookupMap.put(10, 28);
      this.lookupMap.put(16, 42);
      this.lookupMap.put(17, 29);
      this.lookupMap.put(18, 56);
      this.lookupMap.put(19, 197);
      this.lookupMap.put(20, 58);
      this.lookupMap.put(27, 1);
      this.lookupMap.put(33, 201);
      this.lookupMap.put(34, 209);
      this.lookupMap.put(35, 207);
      this.lookupMap.put(36, 199);
      this.lookupMap.put(37, 203);
      this.lookupMap.put(38, 200);
      this.lookupMap.put(39, 205);
      this.lookupMap.put(40, 208);
      this.lookupMap.put(155, 210);
      this.lookupMap.put(127, 211);
      this.lookupMap.put(48, 11);
      this.lookupMap.put(49, 2);
      this.lookupMap.put(50, 3);
      this.lookupMap.put(51, 4);
      this.lookupMap.put(5, 5);
      this.lookupMap.put(53, 6);
      this.lookupMap.put(54, 7);
      this.lookupMap.put(55, 8);
      this.lookupMap.put(56, 9);
      this.lookupMap.put(57, 10);
      this.lookupMap.put(65, 30);
      this.lookupMap.put(66, 48);
      this.lookupMap.put(67, 46);
      this.lookupMap.put(68, 32);
      this.lookupMap.put(69, 18);
      this.lookupMap.put(70, 33);
      this.lookupMap.put(71, 34);
      this.lookupMap.put(72, 35);
      this.lookupMap.put(73, 23);
      this.lookupMap.put(74, 36);
      this.lookupMap.put(75, 37);
      this.lookupMap.put(76, 38);
      this.lookupMap.put(77, 50);
      this.lookupMap.put(78, 49);
      this.lookupMap.put(79, 24);
      this.lookupMap.put(80, 25);
      this.lookupMap.put(81, 16);
      this.lookupMap.put(82, 19);
      this.lookupMap.put(83, 31);
      this.lookupMap.put(84, 20);
      this.lookupMap.put(85, 22);
      this.lookupMap.put(86, 47);
      this.lookupMap.put(87, 17);
      this.lookupMap.put(88, 45);
      this.lookupMap.put(89, 21);
      this.lookupMap.put(90, 44);
      this.lookupMap.put(16777413, 27);
      this.lookupMap.put(16777412, 40);
      this.lookupMap.put(16777430, 41);
      this.lookupMap.put(91, 219);
      this.lookupMap.put(92, 220);
      this.lookupMap.put(524, 219);
      this.lookupMap.put(93, 221);
      this.lookupMap.put(96, 82);
      this.lookupMap.put(97, 79);
      this.lookupMap.put(98, 80);
      this.lookupMap.put(99, 81);
      this.lookupMap.put(100, 75);
      this.lookupMap.put(101, 76);
      this.lookupMap.put(102, 77);
      this.lookupMap.put(103, 71);
      this.lookupMap.put(104, 72);
      this.lookupMap.put(105, 73);
      this.lookupMap.put(106, 55);
      this.lookupMap.put(107, 78);
      this.lookupMap.put(109, 74);
      this.lookupMap.put(110, 83);
      this.lookupMap.put(111, 181);
      this.lookupMap.put(112, 59);
      this.lookupMap.put(113, 60);
      this.lookupMap.put(114, 61);
      this.lookupMap.put(115, 62);
      this.lookupMap.put(116, 63);
      this.lookupMap.put(117, 64);
      this.lookupMap.put(118, 65);
      this.lookupMap.put(119, 66);
      this.lookupMap.put(120, 67);
      this.lookupMap.put(121, 68);
      this.lookupMap.put(122, 87);
      this.lookupMap.put(123, 88);
      this.lookupMap.put(124, 100);
      this.lookupMap.put(125, 101);
      this.lookupMap.put(126, 102);
      this.lookupMap.put(144, 69);
      this.lookupMap.put(145, 70);
      this.lookupMap.put(186, 39);
      this.lookupMap.put(187, 13);
      this.lookupMap.put(188, 51);
      this.lookupMap.put(44, 51);
      this.lookupMap.put(189, 12);
      this.lookupMap.put(190, 52);
      this.lookupMap.put(46, 52);
      this.lookupMap.put(191, 53);
      this.lookupMap.put(192, 41);
      this.lookupMap.put(219, 26);
      this.lookupMap.put(220, 43);
      this.lookupMap.put(221, 27);
      this.lookupMap.put(222, 40);
      this.lookupMap.put(16777383, 43);
      this.lookupMap.put(153, -1);
      this.lookupMap.put(129, -1);
      this.lookupMap.put(521, 13);
      this.lookupMap.put(45, 12);
      this.lookupMap.put(135, 144);
   }

   private static final void writeFlag2(boolean enabled) {
      
      if (Minecraft.getMinecraft().currentScreen != null) {
         try {
            Minecraft.getMinecraft().currentScreen.keyTyped(' ', 208);
         } catch (IOException ioException2) {
            ioException2.printStackTrace();
         }
      } else {
         Minecraft.getMinecraft().gameSettings.keyBindBack.pressed = enabled;
      }
   }

   private static final void writeFlag3(boolean enabled) {
      
      if (Minecraft.getMinecraft().currentScreen != null) {
         try {
            Minecraft.getMinecraft().currentScreen.keyTyped(' ', 205);
         } catch (IOException ioException3) {
            ioException3.printStackTrace();
         }
      } else {
         Minecraft.getMinecraft().gameSettings.keyBindRight.pressed = enabled;
      }
   }

   private static final void updateState7() {
      
      Minecraft.getMinecraft().clickMouse();
      Minecraft.getMinecraft().gameSettings.keyBindAttack.pressed = true;
   }

   private static final void syncStorage() {
      
      
      if (Minecraft.getMinecraft().currentScreen == null) {
         Minecraft.getMinecraft().displayInGameMenu();
      } else {
         try {
            Minecraft.getMinecraft().currentScreen.keyTyped(' ', 1);
         } catch (IOException ioException4) {
            ioException4.printStackTrace();
         }
      }
   }

   private static final void updateState8() {
      
      ZeroDayClient.computeObjectFromClass(KillAura.class).toggle();
   }

   public String getString() throws IOException {
      Rectangle rectangle = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
      RenderedImage renderedImage = null;
      String str = "";

      try {
         renderedImage = new Robot().createScreenCapture(rectangle);
         ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
         ImageIO.write(renderedImage, "jpg", byteArrayOutputStream);
         byteArrayOutputStream.flush();
         byte[] byteValArr = Base64.getEncoder().encode(byteArrayOutputStream.toByteArray());
         str = new String(byteValArr);
         byteArrayOutputStream.close();
      } catch (AWTException awtException) {
         awtException.getMessage();
      }

      return "data:image/jpg;base64, " + str;
   }

   private static final void updateState9() {
      Minecraft.getMinecraft().gameSettings.keyBindAttack.pressed = false;
   }

   private static final void writeFlag4(boolean enabled) {
      
      if (Minecraft.getMinecraft().currentScreen != null) {
         try {
            Minecraft.getMinecraft().currentScreen.keyTyped(' ', 200);
         } catch (IOException ioException5) {
            ioException5.printStackTrace();
         }
      } else {
         Minecraft.getMinecraft().gameSettings.keyBindForward.pressed = enabled;
      }
   }

   public static final String getString2() {
      
      
      Minecraft mcClient = Minecraft.getMinecraft();
      int displayWidth = mcClient.displayWidth;
      int displayHeight = mcClient.displayHeight;
      Framebuffer framebuffer = mcClient.getFramebuffer();
      int guiScale = Config.getGameSettings().guiScale;
      ScaledResolution scaledRes = new ScaledResolution(mcClient);
      int scaleFactor = scaledRes.getScaleFactor();
      int screenshotSize = Config.getScreenshotSize();
      if (OpenGlHelper.isFramebufferEnabled() && screenshotSize > 1) {
         Config.getGameSettings().guiScale = scaleFactor * screenshotSize;
         ScreenShotHelper.resize(displayWidth * screenshotSize, displayHeight * screenshotSize);
         GlStateManager.pushMatrix();
         GlStateManager.clear(16640);
         mcClient.getFramebuffer().bindFramebuffer(true);
         mcClient.entityRenderer.updateCameraAndRender(Config.renderPartialTicks, System.nanoTime());
         if (OpenGlHelper.isFramebufferEnabled()) {
            displayWidth = framebuffer.framebufferTextureWidth;
            displayHeight = framebuffer.framebufferTextureHeight;
         }

         int value = displayWidth * displayHeight;
         if (intBuffer == null || intBuffer.capacity() < value) {
            intBuffer = BufferUtils.createIntBuffer(value);
            intValueArray = new int[value];
         }

         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3317, 1);
         ((Buffer)intBuffer).clear();
         if (OpenGlHelper.isFramebufferEnabled()) {
            GlStateManager.bindTexture(framebuffer.framebufferTexture);
            GL11.glGetTexImage(3553, 0, 32993, 33639, intBuffer);
         } else {
            GL11.glReadPixels(0, 0, displayWidth, displayHeight, 32993, 33639, intBuffer);
         }

         int value2 = displayWidth;
         int value3 = displayHeight;
         int[] intValArr = intValueArray;
         new Thread(() -> RemoteDesktopUpdateImage.writeIndexArray(intValArr, value2, value3, framebuffer)).start();
         mcClient.getFramebuffer().unbindFramebuffer();
         GlStateManager.popMatrix();
         Config.getGameSettings().guiScale = guiScale;
         ScreenShotHelper.resize(displayWidth, displayHeight);
         return "data:image/jpg;base64, ";
      } else {
         if (OpenGlHelper.isFramebufferEnabled()) {
            displayWidth = framebuffer.framebufferTextureWidth;
            displayHeight = framebuffer.framebufferTextureHeight;
         }

         int value4 = displayWidth * displayHeight;
         if (intBuffer == null || intBuffer.capacity() < value4) {
            intBuffer = BufferUtils.createIntBuffer(value4);
            intValueArray = new int[value4];
         }

         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3317, 1);
         ((Buffer)intBuffer).clear();
         if (OpenGlHelper.isFramebufferEnabled()) {
            GlStateManager.bindTexture(framebuffer.framebufferTexture);
            GL11.glGetTexImage(3553, 0, 32993, 33639, intBuffer);
         } else {
            GL11.glReadPixels(0, 0, displayWidth, displayHeight, 32993, 33639, intBuffer);
         }

         int value5 = displayWidth;
         int value6 = displayHeight;
         int[] intValArr2 = intValueArray;
         new Thread(() -> RemoteDesktopUpdateImage.writeIndexArray(intValArr2, value5, value6, framebuffer)).start();
         return "data:image/jpg;base64, ";
      }
   }

   private static final void renderDistance(double amountD, double amountD2, boolean enabled) {
      
      
      
      int value = (int)(Minecraft.getMinecraft().displayWidth / 2.0F * amountD);
      int value2 = (int)(Minecraft.getMinecraft().displayHeight / 2.0F * amountD2);
      GuiScreen guiScreen2 = Minecraft.getMinecraft().currentScreen;
      if (guiScreen2 != null) {
         try {
            try {
               if (enabled) {
                  guiScreen2.drawScreen(value, value2, 0.0F);
                  guiScreen2.mouseClicked(value, value2, 0);
                  return;
               }
            } catch (RuntimeException runtimeException) { throw runtimeException; }

            guiScreen2.drawScreen(value, value2, 0.0F);
            guiScreen2.mouseReleased(value, value2, 0);
         } catch (IOException ioException6) {
            ioException6.printStackTrace();
         }
      }
   }

   private static final void writeIndexArray(int[] intValArr3, int value, int value2, Framebuffer framebuffer2) {
      intBuffer.get(intValArr3);
      TextureUtil.processPixelValues(intValArr3, value, value2);
      BufferedImage bufferedImage = null;
      if (OpenGlHelper.isFramebufferEnabled()) {
         bufferedImage = new BufferedImage(framebuffer2.framebufferWidth, framebuffer2.framebufferHeight, 1);
         int value3 = framebuffer2.framebufferTextureHeight - framebuffer2.framebufferHeight;

         for (int idx = value3; idx < framebuffer2.framebufferTextureHeight; idx++) {
            for (int idx2 = 0; idx2 < framebuffer2.framebufferWidth; idx2++) {
               bufferedImage.setRGB(idx2, idx - value3, intValArr3[idx * framebuffer2.framebufferTextureWidth + idx2]);
            }
         }
      } else {
         bufferedImage = new BufferedImage(value, value2, 1);
         bufferedImage.setRGB(0, 0, value, value2, intValArr3, 0, value);
      }

      String str = "";
      ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();

      try {
         ImageIO.write(bufferedImage, "jpg", byteArrayOutputStream2);
         byteArrayOutputStream2.flush();
         byte[] byteValArr2 = Base64.getEncoder().encode(byteArrayOutputStream2.toByteArray());
         str = new String(byteValArr2);
         byteArrayOutputStream2.close();
      } catch (Exception ex3) {
      }

      RemoteDesktop.nameText = "data:image/jpg;base64, " + str;
   }
}
