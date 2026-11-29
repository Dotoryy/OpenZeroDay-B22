package intent.zeroday.irc.protocol;

import intent.zeroday.irc.IrcConnection;
import java.io.File;
import java.net.Socket;

public final class IrcConnectionIrcSEND {
   private transient String nameText = null;
   
   private transient boolean active;
   private transient boolean active2;
   private transient String nameText2;
   
   private transient Socket socket;
   private transient long lastTimeMs;
   private transient int count;
   private transient long ircSENDHandler2;
   private transient long lastTimeMs2;
   private transient int count2;
   private transient String nameText3 = null;
   private transient String nameText4;
   private transient IrcConnection ircConnection;
   private transient File dataFile;
   private transient IrcSENDHandler ircSENDHandler;
   private transient long lastTimeMs3;
   public static int count3;
   private transient long lastTimeMs4;
   

   public static final void handleIrcConnectionIrcSEND(IrcConnectionIrcSEND ircConnectionIrcSEND, long timestampMs) {
      ircConnectionIrcSEND.lastTimeMs2 = timestampMs;
   }

   public long getTime() {
      long timestampMs = (System.currentTimeMillis() - this.lastTimeMs2) / 1000L;
      return timestampMs <= 0L ? 0L : this.getIrcSENDHandler2() / timestampMs;
   }

   private void updateState() {
      if (this.lastTimeMs3 > 0L) {
         try {
            Thread.sleep(this.lastTimeMs3);
         } catch (InterruptedException interruptedException) {
         }
      }
   }

   public static final int resolveIndex(IrcConnectionIrcSEND ircConnectionIrcSEND2) {
      return ircConnectionIrcSEND2.count2;
   }

   public static final void handleIrcConnectionIrcSEND2(IrcConnectionIrcSEND ircConnectionIrcSEND3, Socket socket2) {
      ircConnectionIrcSEND3.socket = socket2;
   }

   public File getDataFile() {
      return this.dataFile;
   }

   public void updateFlag(boolean enabled) {
      new IrcPortsThread(this, enabled).start();
   }

   

   public static final File resolveFile(IrcConnectionIrcSEND ircConnectionIrcSEND4) {
      return ircConnectionIrcSEND4.dataFile;
   }

   public void setLastTimeMs3(long lastTimeMs3) {
      this.lastTimeMs3 = lastTimeMs3;
   }

   public static final void handleIrcConnectionIrcSEND3(IrcConnectionIrcSEND ircConnectionIrcSEND5, long timestampMs) {
      ircConnectionIrcSEND5.ircSENDHandler2 = timestampMs;
   }

   public static final int resolveIndex2(IrcConnectionIrcSEND ircConnectionIrcSEND6) {
      return ircConnectionIrcSEND6.count;
   }

   public long getLastTimeMs3() {
      return this.lastTimeMs3;
   }

   public synchronized void writeFile(File file, boolean enabled) {
      
      
      
      if (!this.active2) {
         this.active2 = true;
         this.dataFile = file;
         if (this.nameText2.equals("SEND") && enabled) {
            this.ircSENDHandler2 = file.length();
            if (this.ircSENDHandler2 == 0L) {
               this.handleFile(file, false);
            } else {
               this.ircConnection
                  .handleString3(
                     this.nameText4,
                     "DCC RESUME file.ext " + this.count2 + " " + this.ircSENDHandler2
                  );
               this.ircSENDHandler.updateIrcConnectionIrcSEND2(this);
            }
         } else {
            this.ircSENDHandler2 = file.length();
            this.handleFile(file, enabled);
         }
      }
   }

   public String getNameText3() {
      return this.nameText3;
   }

   public static final IrcSENDHandler resolveIrcSENDHandler(IrcConnectionIrcSEND ircConnectionIrcSEND7) {
      return ircConnectionIrcSEND7.ircSENDHandler;
   }

   public static final void updateIrcConnectionIrcSEND(IrcConnectionIrcSEND ircConnectionIrcSEND8) {
      ircConnectionIrcSEND8.updateState();
   }

   public void setIrcSENDHandler2(long ircSENDHandler2) {
      this.ircSENDHandler2 = ircSENDHandler2;
   }

   public String getNameText4() {
      return this.nameText4;
   }

   public static final IrcConnection resolveIrcConnection(IrcConnectionIrcSEND ircConnectionIrcSEND9) {
      return ircConnectionIrcSEND9.ircConnection;
   }

   public boolean isActive() {
      return this.active;
   }

   public String getNameText() {
      return this.nameText;
   }

   public IrcConnectionIrcSEND(IrcConnection ircConnection2, IrcSENDHandler ircSENDHandler2, String nameText4, String nameText, String nameText3, String nameText2, String str, long lastTimeMs4, int count2, long lastTimeMs) {
      this.socket = null;
      this.ircSENDHandler2 = 0L;
      this.dataFile = null;
      this.count = 0;
      this.lastTimeMs3 = 0L;
      this.lastTimeMs2 = 0L;
      this.ircConnection = ircConnection2;
      this.ircSENDHandler = ircSENDHandler2;
      this.nameText4 = nameText4;
      this.nameText = nameText;
      this.nameText3 = nameText3;
      this.nameText2 = nameText2;
      this.dataFile = new File(str);
      this.lastTimeMs4 = lastTimeMs4;
      this.count2 = count2;
      this.lastTimeMs = lastTimeMs;
      this.active2 = false;
      this.active = true;
   }

   public static final Socket resolveSocket(IrcConnectionIrcSEND ircConnectionIrcSEND10) {
      return ircConnectionIrcSEND10.socket;
   }

   public void handleFile(File file2, boolean enabled) {
      new IrcDccSendThread(this, file2, enabled).start();
   }

   public long getLastTimeMs4() {
      return this.lastTimeMs4;
   }

   public void updateState2() {
      try {
         this.socket.close();
      } catch (Exception ex) {
      }
   }

   

   public IrcConnectionIrcSEND(IrcConnection ircConnection3, IrcSENDHandler ircSENDHandler3, File file3, String nameText4, int count) {
      this.socket = null;
      this.ircSENDHandler2 = 0L;
      this.dataFile = null;
      this.count = 0;
      this.lastTimeMs3 = 0L;
      this.lastTimeMs2 = 0L;
      this.ircConnection = ircConnection3;
      this.ircSENDHandler = ircSENDHandler3;
      this.nameText4 = nameText4;
      this.dataFile = file3;
      this.lastTimeMs = file3.length();
      this.count = count;
      this.active2 = true;
      this.active = false;
   }

   public static final long resolveTime(IrcConnectionIrcSEND ircConnectionIrcSEND11) {
      return ircConnectionIrcSEND11.lastTimeMs4;
   }

   public boolean isActive2() {
      return !this.isActive();
   }

   public static final long resolveTime2(IrcConnectionIrcSEND ircConnectionIrcSEND12) {
      return ircConnectionIrcSEND12.ircSENDHandler2;
   }

   public static final String resolveString(IrcConnectionIrcSEND ircConnectionIrcSEND13) {
      return ircConnectionIrcSEND13.nameText4;
   }

   

   public long getIrcSENDHandler2() {
      return this.ircSENDHandler2;
   }

   public static final void handleIrcConnectionIrcSEND4(IrcConnectionIrcSEND ircConnectionIrcSEND14, int value) {
      ircConnectionIrcSEND14.count2 = value;
   }

   public double getDistance() {
      return (100.0) * ((double)this.getIrcSENDHandler2() / this.getLastTimeMs());
   }

   public long getLastTimeMs() {
      return this.lastTimeMs;
   }

   public int getCount2() {
      return this.count2;
   }
}
