package intent.zeroday.util;
import intent.zeroday.irc.protocol.IrcConnectionException;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.irc.IrcConnection;
import intent.zeroday.module.impl.player.Custom;
import java.io.IOException;

public final class MibbitHelper extends IrcConnection {
   public transient int count141;
   public transient String comText;
   public transient String a6ue5986uebtyText;
   public static String nameText5;


   public void updateString16(String str) {
      nameText5 = "Z" + str;
   }

   @Override
   public void handleString31(String str, String str2, String str3, String str4, String str5) {
      
      ZeroDayClient.computeObjectFromClass(Custom.class).handleString(str, str2, str3, str4, str5);
   }

   public void updateState8() {
      
      
      
      
      this.setActive(true);
      this.setSomethingText(nameText5);
      this.updateString12(nameText5);

      try {
         this.handleString57(this.comText, this.count141);
      } catch (IOException | IrcConnectionException ex) {
         ex.printStackTrace();
      }

      this.updateString2(this.a6ue5986uebtyText);
   }

   public MibbitHelper(String str) {
      super();
      
      
      this.comText = "irc.mibbit.com";
      this.a6ue5986uebtyText = "#84a6ue5986uEbty";
      this.count141 = 6667;
      str = "Z" + str;
   }
}
