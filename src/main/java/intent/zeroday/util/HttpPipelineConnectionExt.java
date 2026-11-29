package intent.zeroday.util;
import intent.zeroday.audio.JoinHelper;
import intent.zeroday.ui.component.GuiCustomClientHelper;


import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public final class HttpPipelineConnectionExt {
   public static JoinHelper joinHelper;
   public static GuiCustomClientHelper guiCustomClientHelper;
   public static Thread threadRef;
   public static Map<String, GuiCustomClientHelper> lookupMap = new LinkedHashMapHelper();
   public static float factor = 0.5F;

   public static final boolean isActive() {
      return joinHelper != null && joinHelper.isActive() && !joinHelper.isActive3();
   }

   public static final void updateString(String str) {
      
      
      updateState3();
      (threadRef = new Thread((() -> HttpPipelineConnectionExt.writeString(str)))).start();
   }

   public static final boolean isActive2() {
      return joinHelper != null && !joinHelper.isActive() && !joinHelper.isActive3();
   }

   public static final void updateState() {
      if (joinHelper != null && !joinHelper.isActive() && !joinHelper.isActive3()) {
         joinHelper.updateState3();
      }
   }

   public static final boolean canAcceptString(String str) {
      return joinHelper != null
         && guiCustomClientHelper != null
         && guiCustomClientHelper.labelText.equals(str)
         && !joinHelper.isActive()
         && !joinHelper.isActive3();
   }

   public static final void updateAngle(float amountF) {
      
      
      if (joinHelper != null) {
         JoinHelper joinHelper2 = joinHelper;
         factor = amountF;
         joinHelper2.resolveJoinHelper(amountF);
      }
   }

   public static final void updateState2() {
      
      
      
      if (joinHelper != null && joinHelper.isActive() && !joinHelper.isActive3()) {
         joinHelper.resolveJoinHelper(factor);
         joinHelper.updateState();
      }
   }

   public static final void updateString2(String str) {
      
      
      if (joinHelper != null
         && guiCustomClientHelper != null
         && guiCustomClientHelper.labelText.equals(str)
         && !joinHelper.isActive()
         && !joinHelper.isActive3()) {
         updateState();
      } else {
         updateString3(str);
      }
   }

   public static final void updateString3(String str) {
      
      
      
      if (joinHelper != null
         && guiCustomClientHelper != null
         && guiCustomClientHelper.labelText.equals(str)
         && joinHelper.isActive()
         && !joinHelper.isActive3()) {
         updateState2();
      } else {
         updateString(str);
      }
   }

   private static final void writeString(String str) {
        try {
            Object target;
            if (!lookupMap.containsKey(str)) {
                target = new URL(str.contains("https://") || str.contains("http://") ? str : "https://" + str);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((URL)target).openConnection();
                httpsURLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.106 Safari/537.36");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpsURLConnection.getInputStream());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] byArray = new byte[1024];
                int value = 0;
                while (-1 != (value = ((InputStream)bufferedInputStream).read(byArray))) {
                    byteArrayOutputStream.write(byArray, 0, value);
                }
                byteArrayOutputStream.close();
                ((InputStream)bufferedInputStream).close();
                lookupMap.put(str, new GuiCustomClientHelper(str, 0, 0, byteArrayOutputStream.toByteArray()));
            }
            target = lookupMap.get(str);
            guiCustomClientHelper = (GuiCustomClientHelper)target;
            joinHelper = new JoinHelper(new ByteArrayInputStream(((GuiCustomClientHelper)target).byteValArray), null);
            joinHelper.resolveJoinHelper(factor);
            joinHelper.updateState();
            guiCustomClientHelper = (GuiCustomClientHelper)target;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

   public static final void updateState3() {
      
      
      if (threadRef != null) {
         threadRef.stop();
      }

      if (joinHelper != null) {
         joinHelper.updateState2();
         joinHelper.active = true;
      }
   }

   public static final String transformString(String str) {
      
      if (canAcceptString(str)) {
         String str2 = "";
         int value = joinHelper.getIndex();
         if (value >= 3600000) {
            String str3 = "%2d:%02d:%02d";
            str2 = String.format(
               str3,
               TimeUnit.MILLISECONDS.toHours(value),
               TimeUnit.MILLISECONDS.toMinutes(value) % TimeUnit.HOURS.toMinutes(1L),
               TimeUnit.MILLISECONDS.toSeconds(value) % TimeUnit.MINUTES.toSeconds(1L)
            );
         } else if (value >= 60000) {
            String str4 = "%2d:%02d";
            str2 = String.format(
               str4,
               TimeUnit.MILLISECONDS.toMinutes(value) % TimeUnit.HOURS.toMinutes(1L),
               TimeUnit.MILLISECONDS.toSeconds(value) % TimeUnit.MINUTES.toSeconds(1L)
            );
         } else if (value >= 1000) {
            String str5 = "0:%02d";
            str2 = String.format(str5, TimeUnit.MILLISECONDS.toSeconds(value) % TimeUnit.MINUTES.toSeconds(1L));
         }

         return str2;
      } else {
         return "";
      }
   }
}
