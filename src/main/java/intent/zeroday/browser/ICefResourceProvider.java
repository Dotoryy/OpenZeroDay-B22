package intent.zeroday.browser;

public interface ICefResourceProvider {
   CefResourceResult resolveCefResourceResult(String str);

   void updateCefResponseInfo(ICefResponseInfo cefResponseInfo);

   boolean canAcceptCefByteOutStream(ICefByteOutStream cefByteOutStream);
}
