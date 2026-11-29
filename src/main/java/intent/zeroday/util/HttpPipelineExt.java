package intent.zeroday.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;

public final class HttpPipelineExt {
   public transient List<GuiDownloadsHelper> entries;
   public transient String message;
   public transient String nameText;
   public transient String nameText2;

   public HttpPipelineExt(String nameText2, String nameText) {
      
      
      this.entries = new ArrayList<>();
      this.nameText2 = nameText2;
      this.nameText = nameText;

      try {
         this.syncStorage();
      } catch (IOException | MissingException err) {
         if (err instanceof MissingException) {
            this.message = err.getMessage();
         }

         err.printStackTrace();
      }
   }

   public void syncStorage() throws IOException, MissingException {
      
      
      
      URL urL = new URL(AltsUtil.transformString2(this.nameText2, this.nameText));
      
      HttpsURLConnection httpsURLConnection = (HttpsURLConnection)urL.openConnection();
      httpsURLConnection.addRequestProperty("User-Agent", AltsUtil.nameText5);
      int responseCode;
      if ((responseCode = httpsURLConnection.getResponseCode()) != 200) {
         throw new MissingException(responseCode);
      }

      BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8"));

      label27:
      while (true) {
         String readLine = bufferedReader.readLine();
         String str = readLine;

         String str2;
         do {
            str2 = str;
            if (readLine == null) {
               return;
               
            }

            readLine = str2;
            str = ":";
         } while (false);

         String[] textArr = str2.split(":");
         if (textArr.length >= 2) {
            String str3 = textArr[0];
            String substring = str2.substring(str3.length() + 1);
            this.entries.add(new GuiDownloadsHelper(str3, substring));
         }
      }
   }
}
