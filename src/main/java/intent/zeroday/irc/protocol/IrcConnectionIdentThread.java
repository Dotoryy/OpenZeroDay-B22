package intent.zeroday.irc.protocol;

import intent.zeroday.irc.IrcConnection;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

public final class IrcConnectionIdentThread extends Thread {
   private transient ServerSocket serverSocket;
   private transient IrcConnection ircConnection;
   private transient String nameText;
   
   
   

   

   @Override
   public void run() {
      

      label31: {
         try {
            label35: {
               Socket socket = this.serverSocket.accept();
               socket.setSoTimeout(60000);
               BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
               BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
               String readLine = bufferedReader.readLine();

               try {
                  

                  if (readLine == null) {
                     break label35;
                  }
               } catch (Exception ex) {
                  throw ex;
               }

               this.ircConnection.writeString2("*** Ident request received: " + readLine);
               readLine = readLine + " : USERID : UNIX : " + this.nameText;
               bufferedWriter.write(readLine + "\r\n");
               bufferedWriter.flush();
               this.ircConnection.writeString2("*** Ident reply sent: " + readLine);
               bufferedWriter.close();
            }
         } catch (Exception ex2) {
         }

         try {
            this.serverSocket.close();
         } catch (Exception ex3) {
         }
      }

      this.ircConnection.writeString2("*** The Ident server has been shut down.");
   }

   


   

   

   public IrcConnectionIdentThread(IrcConnection ircConnection2, String nameText) {
      super();
      
      this.serverSocket = null;
      this.ircConnection = ircConnection2;
      this.nameText = nameText;

      try {
         this.serverSocket = new ServerSocket(113);
         this.serverSocket.setSoTimeout(60000);
      } catch (Exception ex4) {
         this.ircConnection.writeString2("*** Could not start the ident server on port 113.");
         return;
      }

      this.ircConnection.writeString2("*** Ident server running on port 113 for the next 60 seconds...");
      this.setName(this.getClass() + "-Thread");
      this.start();
   }
}
