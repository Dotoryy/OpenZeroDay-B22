package intent.zeroday.irc.protocol;
import intent.zeroday.irc.protocol.IrcConnectionIrcSEND;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;

public final class IrcPortsThread extends Thread {
   private transient boolean active;
   public transient IrcConnectionIrcSEND ircConnectionIrcSEND;

   @Override
   public void run() {
        Exception exception;
        block32: {
            
            
            BufferedInputStream bufferedInputStream = null;
            exception = null;
            
            try {
                ServerSocket serverSocket;
                block31: {
                    try {
                        serverSocket = null;
                        int[] nArray = IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).getIndexArray();
                        if (nArray == null) {
                            serverSocket = new ServerSocket(0);
                            break block31;
                        }
                        int value = 0;
                        while (value < nArray.length) {
                            try {
                                serverSocket = new ServerSocket(nArray[value]);
                                break;
                            }
                            catch (Exception exception2) {
                                ++value;
                            }
                        }
                        if (serverSocket != null) break block31;
                        throw new IOException("All ports returned by getDccPorts() are in use.");
                    }
                    catch (Exception exception3) {
                        exception = exception3;
                        try {
                            bufferedInputStream.close();
                            IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).close();
                        }
                        catch (Exception exception4) {}
                        break block32;
                    }
                }
                serverSocket.setSoTimeout(IrcConnectionIrcSEND.resolveIndex2(this.ircConnectionIrcSEND));
                IrcConnectionIrcSEND.handleIrcConnectionIrcSEND4(this.ircConnectionIrcSEND, serverSocket.getLocalPort());
                InetAddress inetAddress = IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).getInetAddress();
                if (inetAddress == null) {
                    inetAddress = IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).getInetAddress2();
                }
                byte[] byArray = inetAddress.getAddress();
                long timestampMs = IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).resolveTime(byArray);
                String replace = IrcConnectionIrcSEND.resolveFile(this.ircConnectionIrcSEND).getName().replace(' ', '_');
                replace = replace.replace('\t', '_');
                {
                    if (this.active) {
                        IrcConnectionIrcSEND.resolveIrcSENDHandler(this.ircConnectionIrcSEND).updateIrcConnectionIrcSEND2(this.ircConnectionIrcSEND);
                    }
                    IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).handleString3(IrcConnectionIrcSEND.resolveString(this.ircConnectionIrcSEND), "DCC SEND " + replace + " " + timestampMs + " " + IrcConnectionIrcSEND.resolveIndex(this.ircConnectionIrcSEND) + " " + IrcConnectionIrcSEND.resolveFile(this.ircConnectionIrcSEND).length());
                    IrcConnectionIrcSEND.handleIrcConnectionIrcSEND2(this.ircConnectionIrcSEND, serverSocket.accept());
                    IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).setSoTimeout(30000);
                    IrcConnectionIrcSEND.handleIrcConnectionIrcSEND(this.ircConnectionIrcSEND, System.currentTimeMillis());
                    if (this.active) {
                        IrcConnectionIrcSEND.resolveIrcSENDHandler(this.ircConnectionIrcSEND).updateIrcConnectionIrcSEND(this.ircConnectionIrcSEND);
                    }
                    serverSocket.close();
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).getOutputStream());
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).getInputStream());
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(IrcConnectionIrcSEND.resolveFile(this.ircConnectionIrcSEND)));
                    if (IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) > 0L) {
                        long timestampMs2 = 0L;
                        while (timestampMs2 < IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND)) {
                            timestampMs2 += bufferedInputStream.skip(IrcConnectionIrcSEND.resolveTime2(this.ircConnectionIrcSEND) - timestampMs2);
                        }
                    }
                    byte[] byArray2 = new byte[1024];
                    byte[] byArray3 = new byte[4];
                    int value2 = 0;
                    while ((value2 = bufferedInputStream.read(byArray2, 0, byArray2.length)) != -1) {
                        bufferedOutputStream.write(byArray2, 0, value2);
                        bufferedOutputStream.flush();
                        bufferedInputStream2.read(byArray3, 0, byArray3.length);
                        IrcConnectionIrcSEND zDClass833 = this.ircConnectionIrcSEND;
                        IrcConnectionIrcSEND.handleIrcConnectionIrcSEND3(zDClass833, IrcConnectionIrcSEND.resolveTime2(zDClass833) + (long)value2);
                        IrcConnectionIrcSEND.updateIrcConnectionIrcSEND(this.ircConnectionIrcSEND);
                    }
                }
            }
            catch (Throwable throwable) {
                try {
                    bufferedInputStream.close();
                    IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).close();
                }
                catch (Exception exception5) {
                }
                throw $zdSneaky(throwable);
            }
            try {
                bufferedInputStream.close();
                IrcConnectionIrcSEND.resolveSocket(this.ircConnectionIrcSEND).close();
            }
            catch (Exception exception6) {
                // empty catch block
            }
        }
        IrcConnectionIrcSEND.resolveIrcConnection(this.ircConnectionIrcSEND).handleIrcConnectionIrcSEND(this.ircConnectionIrcSEND, exception);
    }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> RuntimeException $zdSneaky(Throwable t) throws E { throw (E)t; }

   public IrcPortsThread(IrcConnectionIrcSEND ircConnectionIrcSEND2, boolean active) {
      super();
      this.ircConnectionIrcSEND = ircConnectionIrcSEND2;
      this.active = active;
      
   }
}
