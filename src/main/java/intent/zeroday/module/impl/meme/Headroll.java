package intent.zeroday.module.impl.meme;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Random;
import javax.xml.bind.DatatypeConverter;

public final class Headroll extends Module {
   transient int count;
   transient int count2;
   public static boolean activeState = false;
   public static float factor;
   public static boolean activeState2;
   transient Random unlocksTheRandom;

   public static final String getString() {
      

      try {
         Enumeration enumeration = NetworkInterface.getNetworkInterfaces();
         ArrayList list = new ArrayList();

         while (enumeration.hasMoreElements()) {
            byte[] byteValArr = ((NetworkInterface)enumeration.nextElement()).getHardwareAddress();
            if (byteValArr != null) {
               list.add(DatatypeConverter.printBase64Binary(byteValArr));
            }
         }

         StringBuilder builder = new StringBuilder();

         for (int idx = 0; idx < list.size(); idx++) {
            try {
               builder.append((String)list.get(idx));
            } catch (Exception ex) {
               throw ex;
            }

            try {
               if (idx + 1 < list.size()) {
                  builder.append("-");
               }
            } catch (Exception ex2) {
               throw ex2;
            }
         }

         Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(builder.toString()), null);
         return builder.toString();
      } catch (Exception ex3) {
         ex3.printStackTrace();
         return null;
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public Headroll() {
      super("Headroll", "Unlocks the clamp on your head's rotation.", 0, -1113857, Category.MEME);
      
      
      
      this.unlocksTheRandom = new Random();
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      String str = mc.isSingleplayer() ? "" : mc.getCurrentServerData().serverIP;
      if (str.equals("mineplex.com")) {
         ZeroDayClient.updateString2(
            "\u00a7c[WARNING] \u00a7fHeadroll MAY result in a kick/ban on mineplex/aac servers if you rotate your head too far. Use at your own risk."
         );
      }
   }
}
