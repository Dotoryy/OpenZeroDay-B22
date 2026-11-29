package intent.zeroday.irc.protocol;

import intent.zeroday.irc.IrcConnection;
import java.io.BufferedWriter;

public final class IrcConnectionThread extends Thread {
   private transient IrcConnectionRaceHelper ircConnectionRaceHelper;
   private transient IrcConnection ircConnection;

   public static final void writeIrcConnection(IrcConnection ircConnection2, BufferedWriter bufferedWriter, String str) {
      label29: {
         
         
         String str2 = str;
         if (str.length() <= ircConnection2.getIndex() - 2) {
               break label29;
            }

            str2 = str.substring(0, ircConnection2.getIndex() - 2);

         str = str2;
      }

      synchronized (bufferedWriter) {
         try {
            bufferedWriter.write(str + "\r\n");
            bufferedWriter.flush();
            ircConnection2.writeString2(">>>" + str);
         } catch (Exception ex) {
         }
      }
   }

   public IrcConnectionThread(IrcConnection ircConnection3, IrcConnectionRaceHelper ircConnectionRaceHelper2) {
      super();
      
      this.ircConnection = null;
      this.ircConnectionRaceHelper = null;
      this.ircConnection = ircConnection3;
      this.ircConnectionRaceHelper = ircConnectionRaceHelper2;
      this.setName(this.getClass() + "-Thread");
   }

   @Override
   public void run() {
      
      
      

      try {
         boolean enabled = true;

         while (enabled) {
            try {
               Thread.sleep(this.ircConnection.getLastTimeMs());
            } catch (RuntimeException runtimeException) { throw runtimeException; }

            String str = (String)this.ircConnectionRaceHelper.getObject();

            if (str != null) {
               this.ircConnection.updateString10(str);
               continue;
            }

            enabled = false;
         }
      } catch (InterruptedException interruptedException) {
      }
   }
}
