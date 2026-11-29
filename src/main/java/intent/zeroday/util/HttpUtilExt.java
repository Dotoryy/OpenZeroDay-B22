package intent.zeroday.util;
import intent.zeroday.ui.component.GuiConfigException;


import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map.Entry;

public final class HttpUtilExt {
   private transient HashMap<String, Object> lookupMap = new HashMap<>();
   private transient URL urL;
   private transient OptionHelperUtil optionHelperUtil;

   public HttpUtilExt(OptionHelperUtil optionHelperUtil2) {
      this.optionHelperUtil = optionHelperUtil2;
   }

   protected HttpUtilExt resolveHttpUtilExt(String str, Object target) {
      this.lookupMap.put(str, target);
      return this;
   }

   protected HttpUtilExt resolveHttpUtilExt2(URL urL2) {
      this.urL = urL2;
      return this;
   }

   protected String[] getStringArray() {
      java.lang.String nextLine;
      java.lang.String str;
      
      

      try {
         StringBuffer stringBuffer = new StringBuffer("api_dev_key=" + this.optionHelperUtil.getNameText());

         for (Object target : this.lookupMap.entrySet()) {
            try {
               ;
            } catch (Exception ex) {
               throw ex;
            }

            Entry mapEntry = (Entry)target;
            stringBuffer.append("&" + (String)mapEntry.getKey() + "=" + mapEntry.getValue());
         }

         String toString = stringBuffer.toString();
         URL urL3 = this.urL;

         try {
            label76: {
               try {
                  if (urL3 != null) {
                     break label76;
                  }
               } catch (Exception ex2) {
                  throw ex2;
               }

               this.urL = new URL("http://pastebin.com/api/api_post.php");
            }
         } catch (Exception ex3) {
            throw ex3;
         }

         HttpURLConnection httpURLConnection = (HttpURLConnection)this.urL.openConnection();
         httpURLConnection.setDoOutput(true);
         httpURLConnection.setDoInput(true);
         httpURLConnection.setInstanceFollowRedirects(false);
         httpURLConnection.setRequestMethod("POST");
         httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         httpURLConnection.setRequestProperty("charset", "utf-8");
         httpURLConnection.setRequestProperty("Content-Length", "" + toString.getBytes().length);
         httpURLConnection.setUseCaches(false);
         DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
         dataOutputStream.writeBytes(toString);
         dataOutputStream.flush();
         dataOutputStream.close();
         httpURLConnection.disconnect();
         Scanner scanner = new Scanner(httpURLConnection.getInputStream());
         ArrayList list = new ArrayList();

         while (scanner.hasNext()) {
            try {
               nextLine = scanner.nextLine();
            } catch (Exception ex4) {
               throw ex4;
            }

            String str2 = nextLine;
            list.add(str2);
         }

         try {
            str = (String)list.get(0);
         } catch (Exception ex5) {
            throw ex5;
         }

         try {
            if (str.startsWith("Bad API request")) {
               throw new GuiConfigException((String)list.get(0));
            }
         } catch (Exception ex6) {
            throw ex6;
         }

         return (java.lang.String[]) (list.toArray(new String[list.size()]));
      } catch (Exception ex7) {
         ex7.printStackTrace();
         return null;
      }
   }
}
