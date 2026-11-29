package intent.zeroday.irc.protocol;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.net.Socket;

import java.io.File;

public final class IrcDccSendThread extends Thread {
   private transient boolean active;
   public transient IrcConnectionIrcSEND ircConnectionIrcSEND;
   private transient File dataFile;

   public IrcDccSendThread(IrcConnectionIrcSEND ircConnectionIrcSEND2, File file, boolean active) {
      super();
      this.ircConnectionIrcSEND = ircConnectionIrcSEND2;
      this.dataFile = file;
      this.active = active;
      
   }

   @Override
   public void run() {
      
      BufferedOutputStream bufferedOutputStream = null;
      Exception exception = null;

      try {
         int[] intValArr = IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).resolveIndexArray(IrcConnectionIrcSEND.resolveTime(this.ircConnectionIrcSEND));
         String str = intValArr[0] + "." + intValArr[1] + "." + intValArr[2] + "." + intValArr[3];
         IrcConnectionIrcSEND.handleIrcConnectionIrcSEND2(this.ircConnectionIrcSEND, new Socket(str, IrcConnectionIrcSEND.resolveIndex(this.ircConnectionIrcSEND)));
         IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).setSoTimeout(30000);
         IrcConnectionIrcSEND.handleIrcConnectionIrcSEND(this.ircConnectionIrcSEND, System.currentTimeMillis());
         IrcConnectionIrcSEND.resolveIrcSENDHandler(this.ircConnectionIrcSEND).updateIrcConnectionIrcSEND(this.ircConnectionIrcSEND);
         BufferedInputStream bufferedInputStream = new BufferedInputStream(IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).getInputStream());
         BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).getOutputStream());
         bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.dataFile.getCanonicalPath(), this.active));
         byte[] byteValArr = new byte[1024];
         byte[] byteValArr2 = new byte[4];
         int value = 0;

         while ((value = bufferedInputStream.read(byteValArr, 0, byteValArr.length)) != -1) {
            try {
               bufferedOutputStream.write(byteValArr, 0, value);
               IrcConnectionIrcSEND.handleIrcConnectionIrcSEND3(this.ircConnectionIrcSEND, IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) + value);
               byteValArr2[0] = (byte)(IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) >> 24 & 255L);
               byteValArr2[1] = (byte)(IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) >> 16 & 255L);
               byteValArr2[2] = (byte)(IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) >> 8 & 255L);
               byteValArr2[3] = (byte)(IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) >> 0 & 255L);
               bufferedOutputStream2.write(byteValArr2);
               bufferedOutputStream2.flush();
            } catch (Exception ex) {
               throw ex;
            }

            IrcConnectionIrcSEND.updateIrcConnectionIrcSEND(this.ircConnectionIrcSEND);
         }

         bufferedOutputStream.flush();
      } catch (Exception ex2) {
         exception = ex2;
      } finally {
         try {
            bufferedOutputStream.close();
            IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).close();
         } catch (Exception ex3) {
         }
      }

      IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).handleIrcConnectionIrcSEND(this.ircConnectionIrcSEND, exception);
   }
}
