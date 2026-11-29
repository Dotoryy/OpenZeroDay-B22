package intent.zeroday.irc.protocol;

import intent.zeroday.irc.IrcConnection;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public final class IrcConnectionMustHelper {
   private transient int count;
   private transient BufferedReader bufferedReader;
   private transient IrcConnection ircConnection;
   private transient String nameText;
   
   private transient boolean active;
   private transient String nameText2 = null;
   private transient String nameText3 = null;
   
   private transient BufferedWriter bufferedWriter;
   private transient long lastTimeMs = 0L;
   
   private transient Socket socket;

   public String getString() throws IOException {
      
      
      IrcConnectionMustHelper ircConnectionMustHelper = this;
      if (this.active) {
            throw new IOException("You must call the accept() method of the DccChat request before you can use it.");
         }

         ircConnectionMustHelper = this;

      return ircConnectionMustHelper.bufferedReader.readLine();
   }

   public String getNameText2() {
      return this.nameText2;
   }

   public String getNameText3() {
      return this.nameText3;
   }

   public void writeString(String str) throws IOException {
      
      
      IrcConnectionMustHelper ircConnectionMustHelper2 = this;
      if (this.active) {
            throw new IOException("You must call the accept() method of the DccChat request before you can use it.");
         }

         this.bufferedWriter.write(str + "\r\n");
         ircConnectionMustHelper2 = this;

      ircConnectionMustHelper2.bufferedWriter.flush();
   }

   public BufferedWriter getBufferedWriter() {
      return this.bufferedWriter;
   }

   

   public Socket getSocket() {
      return this.socket;
   }

   public synchronized void syncStorage() throws IOException {
      
      IrcConnectionMustHelper ircConnectionMustHelper3 = this;
      if (!this.active) {
            return;
         }

         this.active = false;
         ircConnectionMustHelper3 = this;

      int[] intValArr = ircConnectionMustHelper3.ircConnection.resolveIndexArray(this.lastTimeMs);
      String str = intValArr[0] + "." + intValArr[1] + "." + intValArr[2] + "." + intValArr[3];
      this.socket = new Socket(str, this.count);
      this.bufferedReader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
      this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(this.socket.getOutputStream()));
   }

   public long getLastTimeMs() {
      return this.lastTimeMs;
   }

   public void syncStorage2() throws IOException {
      
      if (this.active) {
         throw new IOException("You must call the accept() method of the DccChat request before you can use it.");
      }

      this.socket.close();
   }

   public String getNameText() {
      return this.nameText;
   }

   public BufferedReader getBufferedReader() {
      return this.bufferedReader;
   }

   public IrcConnectionMustHelper(IrcConnection ircConnection2, String nameText, Socket socket2) throws IOException {
      this.count = 0;
      this.ircConnection = ircConnection2;
      this.nameText = nameText;
      this.socket = socket2;
      this.bufferedReader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
      this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(this.socket.getOutputStream()));
      this.active = false;
   }

   

   public IrcConnectionMustHelper(IrcConnection ircConnection3, String nameText, String nameText2, String nameText3, long lastTimeMs, int count) {
      this.count = 0;
      this.ircConnection = ircConnection3;
      this.lastTimeMs = lastTimeMs;
      this.count = count;
      this.nameText = nameText;
      this.nameText2 = nameText2;
      this.nameText3 = nameText3;
      this.active = true;
   }

   
}
