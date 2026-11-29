package intent.zeroday.util;
import intent.zeroday.irc.protocol.IrcConnectionException;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.irc.IrcConnection;
import intent.zeroday.module.impl.render.Waypoints;
import java.io.IOException;

public final class WaypointsMibbitHelper extends IrcConnection {
   public static String nameText5;
   public transient int count141;
   public transient String comText;
   public transient String vb7ddtpps0nqos2eText;

   public WaypointsMibbitHelper(String str) {
      super();
      
      
      this.comText = "irc.mibbit.com";
      this.vb7ddtpps0nqos2eText = "#Vb7ddTpps0NqoS2e";
      this.count141 = 6667;
      str = "Z" + str;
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

      this.updateString2(this.vb7ddtpps0nqos2eText);
   }


   public void updateString16(String str) {
      nameText5 = "Z" + str;
   }

   @Override
   public void handleString31(String str, String str2, String str3, String str4, String str5) {
      
      ZeroDayClient.computeObjectFromClass(Waypoints.class).handleString(str, str2, str3, str4, str5);
   }
}
