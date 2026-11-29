package intent.zeroday.irc.protocol;

import intent.zeroday.irc.IrcConnection;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InterruptedIOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.Socket;
import java.util.StringTokenizer;

public final class IrcThreadThread extends Thread {
   private transient IrcConnection ircConnection;
   public static int count;
   private transient BufferedReader bufferedReader;
   private transient boolean active;
   private transient BufferedWriter bufferedWriter;
   private transient Socket socket;
   private transient boolean hasIrcConnection;

   public void updateString(String str) {
      
      
      IrcConnectionThread.writeIrcConnection(this.ircConnection, this.bufferedWriter, str);
   }

   public boolean isHasIrcConnection() {
      return this.hasIrcConnection;
   }

   public void updateState() {
      try {
         this.active = true;
         this.socket.close();
      } catch (Exception ex) {
      }
   }

   public IrcThreadThread(IrcConnection ircConnection2, Socket socket2, BufferedReader bufferedReader2, BufferedWriter bufferedWriter2) {
      super();
      
      this.ircConnection = null;
      this.socket = null;
      this.bufferedReader = null;
      this.bufferedWriter = null;
      this.hasIrcConnection = true;
      this.active = false;
      this.ircConnection = ircConnection2;
      this.socket = socket2;
      this.bufferedReader = bufferedReader2;
      this.bufferedWriter = bufferedWriter2;
      this.setName(this.getClass() + "-Thread");
   }

   @Override
   public void run() {
      
      
      

      try {
         boolean enabled = true;

         while (enabled) {
            try {
               String str = null;

               while (true) {
                  String str2 = str = this.bufferedReader.readLine();

                  label79: {
                     try {
                        if (str2 == null) {
                           break label79;
                        }
                     } catch (Throwable err) {
                        throw err;
                     }

                     try {
                        this.ircConnection.updateString3(str);
                     } catch (Throwable err2) {
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        err2.printStackTrace(printWriter);
                        printWriter.flush();
                        StringTokenizer stringTokenizer = new StringTokenizer(stringWriter.toString(), "\r\n");
                        synchronized (this.ircConnection) {
                           this.ircConnection.writeString2("### Your implementation of PircBot is faulty and you have");
                           this.ircConnection.writeString2("### allowed an uncaught Exception or Error to propagate in your");
                           this.ircConnection.writeString2("### code. It may be possible for PircBot to continue operating");
                           this.ircConnection.writeString2("### normally. Here is the stack trace that was produced: -");
                           this.ircConnection.writeString2("### ");

                           while (stringTokenizer.hasMoreTokens()) {
                              this.ircConnection.writeString2("### " + stringTokenizer.nextToken());
                           }
                        }
                     }
                     continue;
                  }

                  if (str == null) {
                     enabled = false;
                  }
                  break;
               }
            } catch (InterruptedIOException interruptedIOException) {
               this.updateString("PING " + System.currentTimeMillis() / 1000L);
            }
         }
      } catch (Exception ex2) {
      }

      try {
         this.socket.close();
      } catch (Exception ex3) {
      }

      if (!this.active) {
         this.ircConnection.writeString2("*** Disconnected.");
         this.hasIrcConnection = false;
         this.ircConnection.resetState2();
      }
   }
}
