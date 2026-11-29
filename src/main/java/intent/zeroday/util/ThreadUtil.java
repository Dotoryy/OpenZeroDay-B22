package intent.zeroday.util;
import intent.zeroday.irc.protocol.IrcConnectionMustHelper;
import intent.zeroday.irc.protocol.IrcSENDHandler;


public final class ThreadUtil extends Thread {
   public transient IrcSENDHandler ircSENDHandler;
   private transient IrcConnectionMustHelper ircConnectionMustHelper;

   @Override
   public void run() {
      IrcSENDHandler.resolveIrcConnection(this.ircSENDHandler).updateIrcConnectionMustHelper(this.ircConnectionMustHelper);
   }

   public ThreadUtil(IrcSENDHandler ircSENDHandler2, IrcConnectionMustHelper ircConnectionMustHelper2) {
      super();
      this.ircSENDHandler = ircSENDHandler2;
      this.ircConnectionMustHelper = ircConnectionMustHelper2;
      
   }
}
