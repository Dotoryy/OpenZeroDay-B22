package intent.zeroday.util;
import intent.zeroday.browser.MCEFHelper;


import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

public final class GuiClientCefBrowser {
   public static boolean activeState;
   public static boolean activeState2;
   public static String[] textValueArray;
   public static boolean activeState3;
   public static boolean activeState4;
   public static String labelText;
   public static boolean activeState5;
   public static String labelText2;
   public static boolean activeState6;
   
   public static String labelText3;
   
   public static MCEFHelper mcefHelper;
   public static SSLSocketFactory sslSocketFactory;
   
   public static GuiClientCefBrowser guiClientCefBrowser;
   public static boolean activeState7;

   public static final void updateState() {
      
      
      
      MCEFUtil.processString3("Minecraft shutdown hook called!");
      mcefHelper.renderOverlay();
   }

   private static final void updateState2() {
      
      
      

      try {
         CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
         Certificate certificate = certificateFactory.generateCertificate(GuiClientCefBrowser.class.getResourceAsStream("/assets/mcef/letsencryptauthorityx3.crt"));
         KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
         keyStore.load(null, null);
         keyStore.setCertificateEntry("letsencrypt", certificate);
         TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
         trustManagerFactory.init(keyStore);
         SSLContext sslContext = SSLContext.getInstance("TLS");
         sslContext.init(null, trustManagerFactory.getTrustManagers(), new SecureRandom());
         sslSocketFactory = sslContext.getSocketFactory();
         MCEFUtil.processString3("Successfully loaded Let's Encrypt certificate");
      } catch (Throwable err) {
         MCEFUtil.handleString("Could not import Let's Encrypt certificate!! HTTPS downloads WILL fail...");
         err.printStackTrace();
      }
   }

   

   public void updateState3() {
      
      
      
      MCEFUtil.processString3("Now initializing MCEF v%s...", "1.11");
      mcefHelper.syncStorage();
   }

   

   public void initialize() {
      
      
      
      
      MCEFUtil.processString3("Loading MCEF config...");
      activeState3 = false;
      activeState = true;
      activeState4 = true;
      textValueArray = new String[]{
         "--disable-gpu",
         "--off-screen-frame-rate=60",
         "--enable-widevine-cdm=1",
         "--enable-media-stream"
      };
      activeState5 = false;
      activeState7 = true;
      labelText2 = null;
      activeState2 = true;
      labelText = "https://youtube.com";
      activeState6 = false;
      mcefHelper.updateState();
   }

   static {
      labelText3 = "1.11";
      labelText2 = null;
      textValueArray = new String[0];
      guiClientCefBrowser = new GuiClientCefBrowser();
      mcefHelper = new HttpUtilsExt();
   }



}
