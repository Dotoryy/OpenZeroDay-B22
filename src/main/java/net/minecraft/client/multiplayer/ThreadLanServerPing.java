package net.minecraft.client.multiplayer;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ThreadLanServerPing extends Thread
{
    private static final AtomicInteger atomicInteger = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    private final String motd;
    private final DatagramSocket socket;
    private boolean isStopping = true;
    public final String address;

    public ThreadLanServerPing(String motd, String address) throws IOException
    {
        super("LanServerPinger #" + atomicInteger.incrementAndGet());
        this.motd = motd;
        this.address = address;
        this.setDaemon(true);
        this.socket = new DatagramSocket();
    }

    public void run()
    {
        String s = getPingResponse(this.motd, this.address);
        byte[] abyte = s.getBytes();

        while (!this.isInterrupted() && this.isStopping)
        {
            try
            {
                InetAddress inetaddress = InetAddress.getByName("224.0.2.60");
                DatagramPacket datagrampacket = new DatagramPacket(abyte, abyte.length, inetaddress, 4445);
                this.socket.send(datagrampacket);
            }
            catch (IOException ioexception)
            {
                logger.warn("LanServerPinger: " + ioexception.getMessage());
                break;
            }

            try
            {
                sleep(1500L);
            }
            catch (InterruptedException interruptedexception)
            {
                ;
            }
        }
    }

    public void interrupt()
    {
        super.interrupt();
        this.isStopping = false;
    }

    public static String getPingResponse(String str, String str2)
    {
        return "[MOTD]" + str + "[/MOTD][AD]" + str2 + "[/AD]";
    }

    public static String getMotdFromPingResponse(String str)
    {
        int i = str.indexOf("[MOTD]");

        if (i < 0)
        {
            return "missing no";
        }
        else
        {
            int j = str.indexOf("[/MOTD]", i + "[MOTD]".length());
            return j < i ? "missing no" : str.substring(i + "[MOTD]".length(), j);
        }
    }

    public static String getAdFromPingResponse(String str)
    {
        int i = str.indexOf("[/MOTD]");

        if (i < 0)
        {
            return null;
        }
        else
        {
            int j = str.indexOf("[/MOTD]", i + "[/MOTD]".length());

            if (j >= 0)
            {
                return null;
            }
            else
            {
                int k = str.indexOf("[AD]", i + "[/MOTD]".length());

                if (k < 0)
                {
                    return null;
                }
                else
                {
                    int l = str.indexOf("[/AD]", k + "[AD]".length());
                    return l < k ? null : str.substring(k + "[AD]".length(), l);
                }
            }
        }
    }
}
