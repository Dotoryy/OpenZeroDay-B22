package intent.zeroday.irc.protocol;
import intent.zeroday.util.ThreadUtil;
import intent.zeroday.irc.protocol.IrcConnectionMustHelper;
import intent.zeroday.irc.protocol.IrcConnectionIrcSEND;
import java.util.StringTokenizer;

import intent.zeroday.irc.IrcConnection;
import java.util.Vector;

public final class IrcSENDHandler {
   private transient Vector vector = new Vector();
   private transient IrcConnection ircConnection;

   public boolean canAcceptString(String str, String str2, String str3, String str4) {
        
        StringTokenizer stringTokenizer = new StringTokenizer(str4);
        
        stringTokenizer.nextToken();
        String nextToken = stringTokenizer.nextToken();
        String nextToken2 = stringTokenizer.nextToken();
        
        if (nextToken.equals("SEND")) {
            long timestampMs = Long.parseLong(stringTokenizer.nextToken());
            int value = Integer.parseInt(stringTokenizer.nextToken());
            long timestampMs2 = -1L;
            try {
                timestampMs2 = Long.parseLong(stringTokenizer.nextToken());
            }
            catch (Exception exception) {
                // empty catch block
            }
            IrcConnectionIrcSEND zDClass833 = new IrcConnectionIrcSEND(this.ircConnection, this, str, str2, str3, nextToken, nextToken2, timestampMs, value, timestampMs2);
            this.ircConnection.updateIrcConnectionIrcSEND(zDClass833);
            return true;
        }
        if (nextToken.equals("RESUME")) {
            int value2 = Integer.parseInt(stringTokenizer.nextToken());
            long timestampMs3 = Long.parseLong(stringTokenizer.nextToken());
            IrcConnectionIrcSEND zDClass833 = null;
            Vector vector = this.vector;
            synchronized (vector) {
                int value3 = 0;
                while (value3 < this.vector.size()) {
                    zDClass833 = (IrcConnectionIrcSEND)this.vector.elementAt(value3);
                    if (zDClass833.getNameText4().equals(str) && zDClass833.getCount2() == value2) {
                        this.vector.removeElementAt(value3);
                        break;
                    }
                    ++value3;
                }
            }
            if (zDClass833 == null) return true;
            zDClass833.setIrcSENDHandler2(timestampMs3);
            this.ircConnection.handleString3(str, "DCC ACCEPT file.ext " + value2 + " " + timestampMs3);
            return true;
        }
        if (!nextToken.equals("ACCEPT")) {
            if (!nextToken.equals("CHAT")) return false;
            long timestampMs4 = Long.parseLong(stringTokenizer.nextToken());
            int value4 = Integer.parseInt(stringTokenizer.nextToken());
            IrcConnectionMustHelper zDClass666 = new IrcConnectionMustHelper(this.ircConnection, str, str2, str3, timestampMs4, value4);
            new ThreadUtil(this, zDClass666).start();
            return true;
        }
        int value5 = Integer.parseInt(stringTokenizer.nextToken());
        long timestampMs5 = Long.parseLong(stringTokenizer.nextToken());
        IrcConnectionIrcSEND zDClass833 = null;
        Vector vector = this.vector;
        synchronized (vector) {
            int value6 = 0;
            while (value6 < this.vector.size()) {
                zDClass833 = (IrcConnectionIrcSEND)this.vector.elementAt(value6);
                if (zDClass833.getNameText4().equals(str) && zDClass833.getCount2() == value5) {
                    this.vector.removeElementAt(value6);
                    break;
                }
                ++value6;
            }
        }
        if (zDClass833 == null) return true;
        zDClass833.handleFile(zDClass833.getDataFile(), true);
        return true;
    }

   public void updateIrcConnectionIrcSEND(IrcConnectionIrcSEND ircConnectionIrcSEND) {
      this.vector.removeElement(ircConnectionIrcSEND);
   }

   public IrcSENDHandler(IrcConnection ircConnection2) {
      this.ircConnection = ircConnection2;
   }

   public static final IrcConnection resolveIrcConnection(IrcSENDHandler ircSENDHandler) {
      return ircSENDHandler.ircConnection;
   }

   public void updateIrcConnectionIrcSEND2(IrcConnectionIrcSEND ircConnectionIrcSEND2) {
      synchronized (this.vector) {
         this.vector.addElement(ircConnectionIrcSEND2);
      }
   }
}
