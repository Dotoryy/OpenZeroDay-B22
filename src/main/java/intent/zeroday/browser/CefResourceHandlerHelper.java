package intent.zeroday.browser;

import org.cef.callback.CefCallback;
import org.cef.handler.CefResourceHandlerAdapter;
import org.cef.misc.IntRef;
import org.cef.misc.StringRef;
import org.cef.network.CefRequest;
import org.cef.network.CefResponse;

public final class CefResourceHandlerHelper extends CefResourceHandlerAdapter {
   private static int[] intValueArray;
   private transient ICefResourceProvider cefResourceProvider;

   public CefResourceHandlerHelper(ICefResourceProvider cefResourceProvider) {
      this.cefResourceProvider = cefResourceProvider;
   }

   @Override
   public boolean readResponse(byte[] byteValArr, int value, IntRef intRef, CefCallback cefCallback) {
      return this.cefResourceProvider.canAcceptCefByteOutStream(new CefByteOutStream(byteValArr, value, intRef));
   }

   @Override
   public boolean processRequest(CefRequest cefRequest, CefCallback cefCallback2, long timestampMs) {
      
      
      CefResourceResult cefResourceResult = this.cefResourceProvider.resolveCefResourceResult(cefRequest.getURL());
      
      int value = getIndexArray()[cefResourceResult.ordinal()];
      switch (value) {
            case 2:
               cefCallback2.Continue();
               return true;
            case 3:
               cefCallback2.cancel();
               return true;
            default:
               value = 0;
         }

      return (((value) & 1) != 0);
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }
      
      

      int[] intValArr = new int[CefResourceResult.values().length];

      try {
         intValArr[CefResourceResult.HANDLED_CANCEL.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[CefResourceResult.HANDLED_CONTINUE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[CefResourceResult.NOT_HANDLED.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   @Override
   public void getResponseHeaders(CefResponse cefResponse, IntRef intRef2, StringRef stringRef, long timestampMs) {
      
      this.cefResourceProvider.updateCefResponseInfo(new CefResponseInfo(cefResponse, intRef2, stringRef));
   }
}
