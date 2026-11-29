package intent.zeroday.util;
import intent.zeroday.browser.CefResourceResult;
import intent.zeroday.browser.ICefByteOutStream;
import intent.zeroday.browser.ICefResourceProvider;
import intent.zeroday.browser.ICefResponseInfo;


import java.io.IOException;
import java.io.InputStream;

public final class DefaultResourcePackExt implements ICefResourceProvider {
   private transient InputStream inputStream;
   
   private transient String inputStream2 = null;
   
   

   @Override
   public boolean canAcceptCefByteOutStream(ICefByteOutStream cefByteOutStream) {
      try {
         int value = this.inputStream.read(cefByteOutStream.getByteValArray(), 0, cefByteOutStream.getCount());

         try {
            if (value <= 0) {
               this.inputStream.close();
            }
         } catch (RuntimeException runtimeException) { throw runtimeException; }

         try {
            cefByteOutStream.updateIndex(Math.max(value, 0));
            if (value > 0) {
               return true;
            }
         } catch (RuntimeException runtimeException2) { throw runtimeException2; }

         return false;
      } catch (IOException ioException) {
         ioException.printStackTrace();
         return false;
      }
   }

   

   

   @Override
   public CefResourceResult resolveCefResourceResult(String substring) {
      
      
      
      substring = substring.substring("mod://".length());
      int value = substring.indexOf(47);
      
      if (value < 0) {
         return CefResourceResult.NOT_HANDLED;
      }

      String transformString = this.transformString(substring.substring(0, value));
      String transformString2 = this.transformString(substring.substring(value + 1));
      String str = transformString;
      if (transformString.length() > 0 && transformString2.length() > 0 && transformString.charAt(0) != '.' && transformString2.charAt(0) != '.') {
            this.inputStream = DefaultResourcePackExt.class
               .getResourceAsStream("/assets/" + transformString.toLowerCase() + "/html/" + transformString2.toLowerCase());
            if (this.inputStream == null) {
               MCEFUtil.processString2("Resource " + substring + " NOT found!");
               return CefResourceResult.NOT_HANDLED;
            }

            this.inputStream2 = null;
            value = transformString2.lastIndexOf(46);
            if (value >= 0 && value < transformString2.length() - 2) {
               this.inputStream2 = GuiClientCefBrowser.mcefHelper.transformString(transformString2.substring(value + 1));
            }

            return CefResourceResult.HANDLED_CONTINUE;
         }

         str = "Invalid URL " + substring;

      MCEFUtil.processString2(str);
      return CefResourceResult.NOT_HANDLED;
   }

   public DefaultResourcePackExt() {
      this.inputStream = null;
   }

   @Override
   public void updateCefResponseInfo(ICefResponseInfo cefResponseInfo) {
      if (this.inputStream2 != null) {
         cefResponseInfo.updateString2(this.inputStream2);
      }

      cefResponseInfo.updateIndex(200);
      cefResponseInfo.updateString("OK");
      cefResponseInfo.updateIndex2(-1);
   }

   private String transformString(String str) {
      int value = 0;

      while (value < str.length() && str.charAt(value) == '/') {
         value++;
      }

      return str.substring(value);
   }

   
}
