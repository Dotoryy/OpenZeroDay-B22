package intent.zeroday.util;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Module;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

public final class RunnableTaskHelper implements Runnable {
   private transient String nameText;

   public RunnableTaskHelper(String nameText) {
      this.nameText = nameText;
      
   }

   @Override
   public void run() {
        try {
            String readLine;
            URL uRL = new URL(this.nameText);
            ArrayList<String> list = new ArrayList<String>();
            URLConnection uRLConnection = uRL.openConnection();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream()));
            while ((readLine = bufferedReader.readLine()) != null) {
                list.add(readLine);
            }
            for (String str : list) {
                String[] stringArray = str.split(":");
                String str2 = stringArray[0];
                String str3 = stringArray[1];
                String str4 = stringArray[2];
                int value = Integer.parseInt(str3);
                for (Module module : ZeroDayClient.getModules()) {
                    if (!str2.contains(module.getName())) continue;
                    module.keyBind = value;
                    if (str4.contains("true") && !module.isEnabled()) {
                        module.toggle();
                    }
                    if (!str4.contains("false") || !module.isEnabled()) continue;
                    module.toggle();
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}
