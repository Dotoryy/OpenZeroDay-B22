package intent.zeroday.util;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public final class HttpPipelineExtEntry {
   private transient int count;
   private transient String nameText;
   private transient String nameText2;
   public static int count2;
   public static int count3;
   public static int count4;

   public boolean isActive() {
      return (this.count & 1) != 0;
   }

   public String getNameText2() {
      return this.nameText2;
   }

   public boolean isActive2() {
      
      int value = this.count & 2;
      if (value != 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public HttpPipelineExtEntry(String nameText2, String nameText, int count) {
      this.nameText2 = nameText2;
      this.nameText = nameText;
      this.count = count;
   }

   public boolean isActive3() {
      return (this.count & 4) != 0;
   }

   public String getString() {
      
      return this.isActive3() ? "Mirror location forced by user to: " + this.nameText : "Selected mirror: " + this.nameText2;
   }

   public String getNameText() {
      return this.nameText;
   }

   public HttpURLConnection resolveHttpURLConnection(String str) throws MalformedURLException, IOException {
      
      HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(this.nameText + '/' + str).openConnection();
      httpURLConnection.setConnectTimeout(30000);
      httpURLConnection.setReadTimeout(15000);
      httpURLConnection.setRequestProperty("User-Agent", "MCEF");
      return httpURLConnection;
   }

   public int getCount() {
      return this.count;
   }
}
