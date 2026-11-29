package intent.zeroday.irc;

import intent.zeroday.irc.protocol.IrcConnectionRaceHelper;
import intent.zeroday.irc.protocol.IrcConnectionIrcConnection;
import intent.zeroday.irc.protocol.IrcThreadThread;
import intent.zeroday.irc.protocol.IrcConnectionException;
import intent.zeroday.irc.protocol.IrcConnectionHelper;
import intent.zeroday.irc.protocol.IrcSENDHandler;
import intent.zeroday.irc.protocol.IrcConnectionIdentThread;
import intent.zeroday.irc.protocol.IrcReplyConstants;
import intent.zeroday.irc.protocol.IrcConnectionMustHelper;
import intent.zeroday.irc.protocol.IrcConnectionThread;
import intent.zeroday.irc.protocol.IrcConnectionIrcSEND;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;

public abstract class IrcConnection implements IrcReplyConstants {
   private static int count;
   private static int count2;
   private transient String somethingText3;
   private static int count3;
   private transient String bytes;
   private transient String nameText;
   private transient boolean active;
   private transient String nameText2;
   private transient String somethingText;
   private transient String somethingText4;
   private transient Hashtable hashtable;
   private transient IrcConnectionThread ircConnectionThread;
   
   private static int count4;
   private transient long lastTimeMs;
   
   private transient int count5;
   private transient boolean active2;
   private transient IrcConnectionRaceHelper ircConnectionRaceHelper;
   public static String nameText3;
   private transient IrcSENDHandler ircSENDHandler;
   private transient String somethingText2;
   
   private transient InetAddress inetAddress;
   private transient String nameText4;
   private transient IrcThreadThread ircThreadThread;
   private transient Hashtable hashtable2;
   private transient int[] intValueArray;
   private transient InetAddress inetAddress2;
   private transient String youOughtText;

   public void updateString(String bytes) throws UnsupportedEncodingException {
      "".getBytes(bytes);
      this.bytes = bytes;
   }

   protected void handleString(String str, String str2, String str3, String str4) {
   }

   public long resolveTime(byte[] byteValArr) {
      
      if (byteValArr.length != 4) {
         throw new IllegalArgumentException("byte array must be of length 4");
      }

      long timestampMs = 0L;
      long timestampMs2 = 1L;

      for (int idx = 3; idx >= 0; idx--) {
         int value = (byteValArr[idx] + 256) % 256;
         timestampMs += value * timestampMs2;
         timestampMs2 *= 256L;
      }

      return timestampMs;
   }

   protected void handleString2(String str, String str2, String str3, String str4) {
   }

   public final void handleString3(String str, String str2) {
      
      this.ircConnectionRaceHelper.updateObject("PRIVMSG " + str + " :\u0001" + str2 + "\u0001");
   }

   public void setInetAddress(InetAddress inetAddress3) {
      this.inetAddress = inetAddress3;
   }

   protected final IrcConnectionMustHelper resolveIrcConnectionMustHelper(String str, long timestampMs, int value) {
      
      throw new RuntimeException("dccAcceptChatRequest is deprecated, please use onIncomingChatRequest");
   }

   public final String[] getStringArray() {
      String[] textArr = new String[0];
      synchronized (this.hashtable) {
         textArr = new String[this.hashtable.size()];
         Enumeration enumeration2 = this.hashtable.keys();

         for (int idx = 0; idx < textArr.length; idx++) {
            textArr[idx] = (String)enumeration2.nextElement();
         }

         return textArr;
      }
   }

   public final void handleString4(String str, String str2) {
      
      
      this.updateString10("MODE " + str + " " + str2);
   }

   private final void handleString5(String toLowerCase, IrcConnectionHelper ircConnectionHelper) {
      toLowerCase = toLowerCase.toLowerCase();
      synchronized (this.hashtable) {
         Hashtable hashtable3 = (Hashtable)this.hashtable.get(toLowerCase);
         if (hashtable3 == null) {
            hashtable3 = new Hashtable();
            this.hashtable.put(toLowerCase, hashtable3);
         }

         hashtable3.put(ircConnectionHelper, ircConnectionHelper);
      }
   }

   public final void handleString6(String str, String str2) {
      
      
      this.updateString10("INVITE " + str + " :" + str2);
   }

   public final IrcConnectionHelper[] resolveIrcConnectionHelperArray(String toLowerCase) {
      toLowerCase = toLowerCase.toLowerCase();
      IrcConnectionHelper[] ircConnectionHelperArr = new IrcConnectionHelper[0];
      synchronized (this.hashtable) {
         Hashtable hashtable4 = (Hashtable)this.hashtable.get(toLowerCase);
         if (hashtable4 != null) {
            ircConnectionHelperArr = new IrcConnectionHelper[hashtable4.size()];
            Enumeration enumeration3 = hashtable4.elements();

            for (int idx = 0; idx < ircConnectionHelperArr.length; idx++) {
               IrcConnectionHelper ircConnectionHelper2 = (IrcConnectionHelper)enumeration3.nextElement();
               ircConnectionHelperArr[idx] = ircConnectionHelper2;
            }
         }

         return ircConnectionHelperArr;
      }
   }

   protected void handleString7(String str, String str2, String str3, String str4, String str5) {
   }

   public final void updateString2(String str) {
      
      
      this.updateString10("JOIN " + str);
   }

   protected void handleString8(String str, String str2, String str3, String str4) {
   }

   protected void handleString9(String str, String str2, String str3, String str4, String str5) {
   }

   protected void handleIndex(int value, String str) {
   }

   public final void handleString10(String str, String str2) {
      
      
      this.handleString4(str, "-o " + str2);
   }

   public final IrcConnectionMustHelper resolveIrcConnectionMustHelper2(String str, int value) {
      
      
      
      IrcConnectionMustHelper ircConnectionMustHelper = null;

      try {
         ServerSocket serverSocket = null;
         int[] intValArr = this.getIndexArray();
         if (intValArr == null) {
            serverSocket = new ServerSocket(0);
         } else {
            for (int idx = 0; idx < intValArr.length; idx++) {
               try {
                  serverSocket = new ServerSocket(intValArr[idx]);
                  break;
               } catch (Exception ex) {
               }
            }

            try {
               if (serverSocket == null) {
                  throw new IOException("All ports returned by getDccPorts() are in use.");
               }
            } catch (Exception ex2) {
               throw ex2;
            }
         }

         serverSocket.setSoTimeout(value);
         int localPort = serverSocket.getLocalPort();
         InetAddress inetAddress4 = this.getInetAddress();
         if (inetAddress4 == null) {
            inetAddress4 = this.getInetAddress2();
         }

         byte[] byteValArr2 = inetAddress4.getAddress();
         long timestampMs = this.resolveTime(byteValArr2);
         this.handleString3(str, "DCC CHAT chat " + timestampMs + " " + localPort);
         Socket socket = serverSocket.accept();
         serverSocket.close();
         ircConnectionMustHelper = new IrcConnectionMustHelper(this, str, socket);
      } catch (Exception ex3) {
      }

      return ircConnectionMustHelper;
   }

   public final void handleString11(String str, String str2) {
      
      
      this.handleString23(str, str2, "");
   }

   public void updateString3(String str) {
      
      
      
      
      
      
      
      
      
      
      
      this.writeString2(str);
      if (str.startsWith("PING ")) {
         this.updateString14(str.substring(5));
      } else {
         String str2 = "";
         String str3 = "";
         String str4 = "";
         StringTokenizer stringTokenizer = new StringTokenizer(str);
         String nextToken = stringTokenizer.nextToken();
         String nextToken2 = stringTokenizer.nextToken();
         String str5 = null;
         int value = nextToken.indexOf("!");
         int value2 = nextToken.indexOf("@");
         if (nextToken.startsWith(":")) {
            if (value > 0 && value2 > 0 && value < value2) {
               str2 = nextToken.substring(1, value);
               str3 = nextToken.substring(value + 1, value2);
               str4 = nextToken.substring(value2 + 1);
            } else {
               if (!stringTokenizer.hasMoreTokens()) {
                  this.updateString6(str);
                  return;
               }

               String str6 = nextToken2;
               int value3 = -1;

               try {
                  value3 = Integer.parseInt(str6);
               } catch (NumberFormatException numberFormatException) {
               }

               if (value3 != -1) {
                  String str7 = str6;
                  String substring = str.substring(str.indexOf(str7, nextToken.length()) + 4, str.length());
                  this.handleIndex2(value3, substring);
                  return;
               }

               str2 = nextToken;
               str5 = str6;
            }
         }

         nextToken2 = nextToken2.toUpperCase();
         if (str2.startsWith(":")) {
            str2 = str2.substring(1);
         }

         if (str5 == null) {
            str5 = stringTokenizer.nextToken();
         }

         if (str5.startsWith(":")) {
            str5 = str5.substring(1);
         }

         if (nextToken2.equals("PRIVMSG") && str.indexOf(":\u0001") > 0 && str.endsWith("\u0001")) {
            String substring2 = str.substring(str.indexOf(":\u0001") + 2, str.length() - 1);
            if (substring2.equals("VERSION")) {
               this.handleString56(str2, str3, str4, str5);
            } else if (substring2.startsWith("ACTION ")) {
               this.handleString66(str2, str3, str4, str5, substring2.substring(7));
            } else if (substring2.startsWith("PING ")) {
               this.handleString59(str2, str3, str4, str5, substring2.substring(5));
            } else if (substring2.equals("TIME")) {
               this.handleString21(str2, str3, str4, str5);
            } else if (substring2.equals("FINGER")) {
               this.handleString18(str2, str3, str4, str5);
            } else if ((stringTokenizer = new StringTokenizer(substring2)).countTokens() >= 5 && stringTokenizer.nextToken().equals("DCC")) {
               boolean enabled = this.ircSENDHandler.canAcceptString(str2, str3, str4, substring2);
               if (!enabled) {
                  this.updateString6(str);
               }
            } else {
               this.updateString6(str);
            }
         } else if (nextToken2.equals("PRIVMSG") && this.nameText2.indexOf(str5.charAt(0)) >= 0) {
            this.handleString31(str5, str2, str3, str4, str.substring(str.indexOf(" :") + 2));
         } else if (nextToken2.equals("PRIVMSG")) {
            this.handleString64(str2, str3, str4, str.substring(str.indexOf(" :") + 2));
         } else if (nextToken2.equals("JOIN")) {
            String str8 = str5;
            this.handleString5(str8, new IrcConnectionHelper("", str2));
            this.handleString(str8, str2, str3, str4);
         } else if (nextToken2.equals("PART")) {
            this.resolveIrcConnectionHelper(str5, str2);
            if (str2.equals(this.getSomethingText4())) {
               this.updateString7(str5);
            }

            this.handleString37(str5, str2, str3, str4);
         } else if (nextToken2.equals("NICK")) {
            String str9 = str5;
            this.handleString45(str2, str9);
            if (str2.equals(this.getSomethingText4())) {
               this.setSomethingText4(str9);
            }

            this.handleString20(str2, str3, str4, str9);
         } else if (nextToken2.equals("NOTICE")) {
            this.handleString25(str2, str3, str4, str5, str.substring(str.indexOf(" :") + 2));
         } else if (nextToken2.equals("QUIT")) {
            if (str2.equals(this.getSomethingText4())) {
               this.updateState4();
            } else {
               this.updateString9(str2);
            }

            this.handleString42(str2, str3, str4, str.substring(str.indexOf(" :") + 2));
         } else if (nextToken2.equals("KICK")) {
            String nextToken3 = stringTokenizer.nextToken();
            if (nextToken3.equals(this.getSomethingText4())) {
               this.updateString7(str5);
            }

            this.resolveIrcConnectionHelper(str5, nextToken3);
            this.handleString34(str5, str2, str3, str4, nextToken3, str.substring(str.indexOf(" :") + 2));
         } else if (nextToken2.equals("MODE")) {
            String substring3 = str.substring(str.indexOf(str5, 2) + str5.length() + 1);
            if (substring3.startsWith(":")) {
               substring3 = substring3.substring(1);
            }

            this.handleString15(str5, str2, str3, str4, substring3);
         } else if (nextToken2.equals("TOPIC")) {
            this.handleString39(str5, str.substring(str.indexOf(" :") + 2), str2, System.currentTimeMillis(), true);
         } else if (nextToken2.equals("INVITE")) {
            this.handleString40(str5, str2, str3, str4, str.substring(str.indexOf(" :") + 2));
         } else {
            this.updateString6(str);
         }
      }
   }

   public final void setSomethingText(String somethingText) {
      this.somethingText = somethingText;
   }

   protected void handleString12(String str, IrcConnectionHelper[] ircConnectionHelperArr2) {
   }

   protected void handleString13(String str, String str2, String str3, String str4) {
   }

   public final void updateString4(String str) {
      
      
      this.updateString10("QUIT :" + str);
   }

   public final void updateTime(long lastTimeMs) {
      
      if (lastTimeMs < 0L) {
         throw new IllegalArgumentException("Cannot have a negative time.");
      }

      this.lastTimeMs = lastTimeMs;
   }

   protected void handleString14(String str, String str2, String str3, String str4) {
   }

   public final synchronized boolean isActive() {
      return this.ircThreadThread != null && this.ircThreadThread.isHasIrcConnection();
   }

   static {
      nameText3 = "1.5.0";
   }




   public final void updateState() {
      
      
      this.updateString4("");
   }

   private final void handleString15(String str, String str2, String str3, String str4, String str5) {
      
      
      if (this.nameText2.indexOf(str.charAt(0)) >= 0) {
         String str6 = str;
         StringTokenizer stringTokenizer2 = new StringTokenizer(str5);
         String[] textArr2 = new String[stringTokenizer2.countTokens()];

         for (int idx = 0; stringTokenizer2.hasMoreTokens(); idx++) {
            textArr2[idx] = stringTokenizer2.nextToken();
         }

         char charCode = ' ';
         int value = 1;

         for (int idx2 = 0; idx2 < textArr2[0].length(); idx2++) {
            char charCode2 = textArr2[0].charAt(idx2);
            if (charCode2 == '+' || charCode2 == '-') {
               charCode = charCode2;
            } else if (charCode2 == 'o') {
               if (charCode == '+') {
                  this.handleString60(str6, 1, textArr2[value]);
                  this.handleString16(str6, str2, str3, str4, textArr2[value]);
               } else {
                  this.handleString60(str6, 2, textArr2[value]);
                  this.handleString27(str6, str2, str3, str4, textArr2[value]);
               }

               value++;
            } else if (charCode2 == 'v') {
               if (charCode == '+') {
                  this.handleString60(str6, 3, textArr2[value]);
                  this.handleString54(str6, str2, str3, str4, textArr2[value]);
               } else {
                  this.handleString60(str6, 4, textArr2[value]);
                  this.handleString9(str6, str2, str3, str4, textArr2[value]);
               }

               value++;
            } else if (charCode2 == 'k') {
               if (charCode == '+') {
                  this.handleString53(str6, str2, str3, str4, textArr2[value]);
               } else {
                  this.handleString36(str6, str2, str3, str4, textArr2[value]);
               }

               value++;
            } else if (charCode2 == 'l') {
               if (charCode == '+') {
                  this.handleString48(str6, str2, str3, str4, Integer.parseInt(textArr2[value]));
                  value++;
               } else {
                  this.handleString22(str6, str2, str3, str4);
               }
            } else if (charCode2 == 'b') {
               if (charCode == '+') {
                  this.handleString7(str6, str2, str3, str4, textArr2[value]);
               } else {
                  this.handleString19(str6, str2, str3, str4, textArr2[value]);
               }

               value++;
            } else if (charCode2 == 't') {
               if (charCode == '+') {
                  this.handleString47(str6, str2, str3, str4);
               } else {
                  this.handleString8(str6, str2, str3, str4);
               }
            } else if (charCode2 == 'n') {
               if (charCode == '+') {
                  this.handleString2(str6, str2, str3, str4);
               } else {
                  this.handleString41(str6, str2, str3, str4);
               }
            } else if (charCode2 == 'i') {
               if (charCode == '+') {
                  this.handleString14(str6, str2, str3, str4);
               } else {
                  this.handleString28(str6, str2, str3, str4);
               }
            } else if (charCode2 == 'm') {
               if (charCode == '+') {
                  this.handleString55(str6, str2, str3, str4);
               } else {
                  this.handleString29(str6, str2, str3, str4);
               }
            } else if (charCode2 == 'p') {
               if (charCode == '+') {
                  this.handleString44(str6, str2, str3, str4);
               } else {
                  this.handleString38(str6, str2, str3, str4);
               }
            } else if (charCode2 == 's') {
               if (charCode == '+') {
                  this.handleString24(str6, str2, str3, str4);
               } else {
                  this.handleString13(str6, str2, str3, str4);
               }
            }
         }

         this.handleString51(str6, str2, str3, str4, str5);
      } else {
         String str7 = str;
         this.handleString58(str7, str2, str3, str4, str5);
      }
   }

   public final String getNameText() {
      return this.nameText;
   }

   public String getBytes() {
      return this.bytes;
   }

   public int[] getIndexArray() {
      return this.intValueArray != null && this.intValueArray.length != 0 ? (int[])this.intValueArray.clone() : null;
   }

   protected void handleString16(String str, String str2, String str3, String str4, String str5) {
   }

   public final void handleString17(String str, String str2) {
      
      
      this.updateString10("PART " + str + " :" + str2);
   }

   protected void handleString18(String str, String str2, String str3, String str4) {
      
      
      this.updateString10("NOTICE " + str + " :\u0001FINGER " + this.youOughtText + "\u0001");
   }

   protected void handleString19(String str, String str2, String str3, String str4, String str5) {
   }

   protected void handleString20(String str, String str2, String str3, String str4) {
   }

   

   protected void handleString21(String str, String str2, String str3, String str4) {
      
      
      this.updateString10("NOTICE " + str + " :\u0001TIME " + new Date().toString() + "\u0001");
   }

   protected void handleString22(String str, String str2, String str3, String str4) {
   }

   public final void handleString23(String str, String str2, String str3) {
      
      
      this.updateString10("KICK " + str + " " + str2 + " :" + str3);
   }

   protected void handleString24(String str, String str2, String str3, String str4) {
   }

   public void handleIrcConnectionIrcSEND(IrcConnectionIrcSEND ircConnectionIrcSEND, Exception exception) {
   }

   protected void handleString25(String str, String str2, String str3, String str4, String str5) {
   }

   public final IrcConnectionIrcSEND resolveIrcConnectionIrcSEND(File file, String str, int value) {
      IrcConnectionIrcSEND ircConnectionIrcSEND2 = new IrcConnectionIrcSEND(this, this.ircSENDHandler, file, str, value);
      ircConnectionIrcSEND2.updateFlag(true);
      return ircConnectionIrcSEND2;
   }

   public final void handleString26(String str, String str2) {
      
      
      this.handleString4(str, "-v " + str2);
   }

   protected void handleString27(String str, String str2, String str3, String str4, String str5) {
   }

   private final void setSomethingText4(String somethingText4) {
      this.somethingText4 = somethingText4;
   }

   protected final void handleFile(File file2, long timestampMs, int value, int value2) {
      
      throw new RuntimeException("dccReceiveFile is deprecated, please use onIncomingFileTransfer");
   }

   private final void handleIndex2(int value, String str) {
      
      if (value == 322) {
         int value2 = str.indexOf(32);
         int value3 = str.indexOf(32, value2 + 1);
         int value4 = str.indexOf(32, value3 + 1);
         int value5 = str.indexOf(58);
         String substring = str.substring(value2 + 1, value3);
         int value6 = 0;

         try {
            value6 = Integer.parseInt(str.substring(value3 + 1, value4));
         } catch (NumberFormatException numberFormatException2) {
         }

         String substring2 = str.substring(value5 + 1);
         this.handleString50(substring, value6, substring2);
      } else if (value == 332) {
         int value7 = str.indexOf(32);
         int value8 = str.indexOf(32, value7 + 1);
         int value9 = str.indexOf(58);
         String substring3 = str.substring(value7 + 1, value8);
         String substring4 = str.substring(value9 + 1);
         this.hashtable2.put(substring3, substring4);
         this.handleString52(substring3, substring4);
      } else if (value == 333) {
         StringTokenizer stringTokenizer3 = new StringTokenizer(str);
         stringTokenizer3.nextToken();
         String nextToken = stringTokenizer3.nextToken();
         String nextToken2 = stringTokenizer3.nextToken();
         long timestampMs = 0L;

         try {
            timestampMs = Long.parseLong(stringTokenizer3.nextToken()) * 1000L;
         } catch (NumberFormatException numberFormatException3) {
         }

         String hashtable2 = (String)this.hashtable2.get(nextToken);
         this.hashtable2.remove(nextToken);
         this.handleString39(nextToken, hashtable2, nextToken2, timestampMs, false);
      } else if (value == 353) {
         int value10 = str.indexOf(" :");
         String substring5 = str.substring(str.lastIndexOf(32, value10 - 1) + 1, value10);
         StringTokenizer stringTokenizer4 = new StringTokenizer(str.substring(str.indexOf(" :") + 2));

         while (stringTokenizer4.hasMoreTokens()) {
            String nextToken3 = stringTokenizer4.nextToken();
            String str2 = "";
            if (nextToken3.startsWith("@")) {
               str2 = "@";
            } else if (nextToken3.startsWith("+")) {
               str2 = "+";
            } else if (nextToken3.startsWith(".")) {
               str2 = ".";
            }

            nextToken3 = nextToken3.substring(str2.length());
            this.handleString5(substring5, new IrcConnectionHelper(str2, nextToken3));
         }
      } else if (value == 366) {
         String substring6 = str.substring(str.indexOf(32) + 1, str.indexOf(" :"));
         IrcConnectionHelper[] ircConnectionHelperArr3 = this.resolveIrcConnectionHelperArray(substring6);
         this.handleString12(substring6, ircConnectionHelperArr3);
      }

      this.handleIndex(value, str);
   }

   protected void handleString28(String str, String str2, String str3, String str4) {
   }

   public final void updateString5(String str) {
      
      
      this.updateString10("PART " + str);
   }

   protected void handleString29(String str, String str2, String str3, String str4) {
   }

   public int[] resolveIndexArray(long timestampMs) {
      int[] intValArr2 = new int[4];

      for (int idx = 3; idx >= 0; idx--) {
         intValArr2[idx] = (int)(timestampMs % 256L);
         timestampMs /= 256L;
      }

      return intValArr2;
   }

   public final void handleString30(String str, String str2) {
      
      
      this.updateString10("MODE " + str + " -b " + str2);
   }

   protected void handleString31(String str, String str2, String str3, String str4, String str5) {
   }

   public final void handleString32(String str, String str2) {
      
      this.ircConnectionRaceHelper.updateObject("NOTICE " + str + " :" + str2);
   }

   protected final void setSomethingText2(String somethingText2) {
      this.somethingText2 = somethingText2;
   }

   public final synchronized void writeString(String nameText4, int count5, String nameText) throws IOException, IrcConnectionException, IrcConnectionIrcConnection {
      
      
      
      
      
      this.nameText4 = nameText4;
      this.count5 = count5;
      this.nameText = nameText;
      if (this.isActive()) {
         throw new IOException("The PircBot is already connected to an IRC server.  Disconnect first.");
      }

      this.updateState4();
      Socket socket2 = new Socket(nameText4, count5);
      this.writeString2("*** Connected to server.");
      this.inetAddress2 = socket2.getLocalAddress();
      Reader reader = null;
      Writer writer = null;
      if (this.getBytes() != null) {
         reader = new InputStreamReader(socket2.getInputStream(), this.getBytes());
         writer = new OutputStreamWriter(socket2.getOutputStream(), this.getBytes());
      } else {
         reader = new InputStreamReader(socket2.getInputStream());
         writer = new OutputStreamWriter(socket2.getOutputStream());
      }

      BufferedReader bufferedReader = new BufferedReader(reader);
      BufferedWriter bufferedWriter = new BufferedWriter(writer);
      if (nameText != null && !nameText.equals("")) {
         IrcConnectionThread.writeIrcConnection(this, bufferedWriter, "PASS " + nameText);
      }

      String somethingText = this.getSomethingText();
      IrcConnectionThread.writeIrcConnection(this, bufferedWriter, "NICK " + somethingText);
      IrcConnectionThread.writeIrcConnection(this, bufferedWriter, "USER " + this.getSomethingText2() + " 8 * :" + this.getHhuexrex());
      this.ircThreadThread = new IrcThreadThread(this, socket2, bufferedReader, bufferedWriter);
      String str = null;
      int value = 1;

      while (true) {
         label58: {
            if ((str = bufferedReader.readLine()) != null) {
               this.updateString3(str);
               int value2 = str.indexOf(" ");
               int value3 = str.indexOf(" ", value2 + 1);
               if (value3 < 0) {
                  break label58;
               }

               String substring = str.substring(value2 + 1, value3);
               if (!substring.equals("004")) {
                  if (substring.equals("433")) {
                     if (!this.active) {
                        socket2.close();
                        this.ircThreadThread = null;
                        throw new IrcConnectionIrcConnection(str);
                     }

                     somethingText = this.getSomethingText() + ++value;
                     IrcConnectionThread.writeIrcConnection(this, bufferedWriter, "NICK " + somethingText);
                  } else if (!substring.equals("439") && (substring.startsWith("5") || substring.startsWith("4"))) {
                     socket2.close();
                     this.ircThreadThread = null;
                     throw new IrcConnectionException("Could not log into the IRC server: " + str);
                  }
                  break label58;
               }
            }

            this.writeString2("*** Logged onto server.");
            socket2.setSoTimeout(300000);
            this.ircThreadThread.start();
            if (this.ircConnectionThread == null) {
               this.ircConnectionThread = new IrcConnectionThread(this, this.ircConnectionRaceHelper);
               this.ircConnectionThread.start();
            }

            this.resetState();
            return;
         }

         this.setSomethingText4(somethingText);
      }
   }

   public final void handleString33(String str, String str2) {
      
      
      this.handleString4(str, "+o " + str2);
   }

   protected void handleString34(String str, String str2, String str3, String str4, String str5, String str6) {
   }

   public final void handleString35(String str, String str2) {
      
      this.ircConnectionRaceHelper.updateObject("PRIVMSG " + str + " :" + str2);
   }

   private final IrcConnectionHelper resolveIrcConnectionHelper(String toLowerCase, String str) {
      toLowerCase = toLowerCase.toLowerCase();
      IrcConnectionHelper ircConnectionHelper3 = new IrcConnectionHelper("", str);
      synchronized (this.hashtable) {
         Hashtable hashtable5 = (Hashtable)this.hashtable.get(toLowerCase);
         return hashtable5 != null ? (IrcConnectionHelper)hashtable5.remove(ircConnectionHelper3) : null;
      }
   }

   protected void handleString36(String str, String str2, String str3, String str4, String str5) {
   }

   protected void updateString6(String str) {
   }

   public final int getCount5() {
      return this.count5;
   }

   protected void handleString37(String str, String str2, String str3, String str4) {
   }

   protected void handleString38(String str, String str2, String str3, String str4) {
   }

   protected void resetState() {
   }

   private final void updateString7(String toLowerCase) {
      toLowerCase = toLowerCase.toLowerCase();
      synchronized (this.hashtable) {
         this.hashtable.remove(toLowerCase);
      }
   }

   public void updateIrcConnectionMustHelper(IrcConnectionMustHelper ircConnectionMustHelper2) {
   }

   protected void handleString39(String str, String str2, String str3, long timestampMs, boolean enabled) {
   }

   public final int getIndex() {
      return 512;
   }

   protected void handleString40(String str, String str2, String str3, String str4, String str5) {
   }

   @Override
   public boolean equals(Object target) {
      if (target instanceof IrcConnection) {
         IrcConnection ircConnection = (IrcConnection)target;
         return ircConnection == this;
      } else {
         return false;
      }
   }

   protected void handleString41(String str, String str2, String str3, String str4) {
   }

   public final void updateString8(String str) {
      
      
      this.updateString10("NICKSERV IDENTIFY " + str);
   }

   public void updateIrcConnectionIrcSEND(IrcConnectionIrcSEND ircConnectionIrcSEND3) {
   }

   protected void handleString42(String str, String str2, String str3, String str4) {
   }

   public void resetState2() {
   }

   protected void handleString43(String str, String str2, String str3, long timestampMs, int value) {
   }

   protected void handleString44(String str, String str2, String str3, String str4) {
   }

   public final long getLastTimeMs() {
      return this.lastTimeMs;
   }

   public final String getSomethingText() {
      return this.somethingText;
   }

   private final void updateString9(String str) {
      synchronized (this.hashtable) {
         Enumeration enumeration4 = this.hashtable.keys();

         while (enumeration4.hasMoreElements()) {
            String nextElement = (String)enumeration4.nextElement();
            this.resolveIrcConnectionHelper(nextElement, str);
         }
      }
   }

   public void setActive(boolean active) {
      this.active = active;
   }

   

   public final String getNameText4() {
      return this.nameText4;
   }

   public final synchronized void updateString10(String str) {
      
      
      if (this.isActive()) {
         this.ircThreadThread.updateString(str);
      }
   }

   public synchronized void updateState2() {
      this.ircConnectionThread.interrupt();
      this.ircThreadThread.updateState();
   }

   public void writeString2(String str) {
      if (this.active2) {
         System.out.println(System.currentTimeMillis() + " " + str);
      }
   }

   private final void handleString45(String str, String str2) {
      synchronized (this.hashtable) {
         Enumeration enumeration5 = this.hashtable.keys();

         while (enumeration5.hasMoreElements()) {
            String nextElement = (String)enumeration5.nextElement();
            IrcConnectionHelper ircConnectionHelper4 = this.resolveIrcConnectionHelper(nextElement, str);
            if (ircConnectionHelper4 != null) {
               ircConnectionHelper4 = new IrcConnectionHelper(ircConnectionHelper4.getNameText3(), str2);
               this.handleString5(nextElement, ircConnectionHelper4);
            }
         }
      }
   }

   protected void handleString46(String str, String str2, String str3, String str4, long timestampMs, int value, int value2) {
   }

   protected void handleString47(String str, String str2, String str3, String str4) {
   }

   protected void handleString48(String str, String str2, String str3, String str4, int value) {
   }

   public final void updateString11(String str) {
      
      
      if (str == null) {
         this.updateString10("LIST");
      } else {
         this.updateString10("LIST " + str);
      }
   }

   public final void handleString49(String str, String str2) {
      
      
      this.updateString10("TOPIC " + str + " :" + str2);
   }

   public final void updateString12(String str) {
      
      
      this.updateString10("NICK " + str);
   }

   protected void handleString50(String str, int value, String str2) {
   }

   protected void handleString51(String str, String str2, String str3, String str4, String str5) {
   }

   protected void handleString52(String str, String str2) {
   }

   public final void updateState3() {
      
      
      this.updateString11(null);
   }

   public final int getIndex2() {
      return this.ircConnectionRaceHelper.getIndex();
   }

   protected void handleString53(String str, String str2, String str3, String str4, String str5) {
   }

   public final String getSomethingText2() {
      return this.somethingText2;
   }

   protected void handleString54(String str, String str2, String str3, String str4, String str5) {
   }

   private final void updateState4() {
      synchronized (this.hashtable) {
         this.hashtable = new Hashtable();
      }
   }

   protected void handleString55(String str, String str2, String str3, String str4) {
   }

   protected void handleString56(String str, String str2, String str3, String str4) {
      
      
      this.updateString10("NOTICE " + str + " :\u0001VERSION " + this.somethingText3 + "\u0001");
   }

   public final synchronized void handleString57(String str, int value) throws IOException, IrcConnectionException, IrcConnectionIrcConnection {
      
      
      this.writeString(str, value, null);
   }

   protected void handleString58(String str, String str2, String str3, String str4, String str5) {
   }

   protected void handleString59(String str, String str2, String str3, String str4, String str5) {
      
      
      this.updateString10("NOTICE " + str + " :\u0001PING " + str5 + "\u0001");
   }

   public final String getHhuexrex() {
      return this.somethingText3;
   }

   protected final void setHhuexrex(String somethingText3) {
      this.somethingText3 = somethingText3;
   }

   public final synchronized void updateState5() throws IOException, IrcConnectionException, IrcConnectionIrcConnection {
      
      
      if (this.getNameText4() == null) {
         throw new IrcConnectionException("Cannot reconnect to an IRC server because we were never connected to one previously!");
      }

      this.writeString(this.getNameText4(), this.getCount5(), this.getNameText());
   }

   @Override
   public String toString() {
      return "Version{"
         + this.somethingText3
         + "}"
         + " Connected{"
         + this.isActive()
         + "}"
         + " Server{"
         + this.nameText4
         + "}"
         + " Port{"
         + this.count5
         + "}"
         + " Password{"
         + this.nameText
         + "}";
   }

   private final void handleString60(String toLowerCase, int value, String str) {
        
        toLowerCase = toLowerCase.toLowerCase();
        Hashtable hashtable = this.hashtable;
        synchronized (hashtable) {
            Hashtable hashtable2 = (Hashtable)this.hashtable.get(toLowerCase);
            IrcConnectionHelper zDClass335 = null;
            if (hashtable2 != null) {
                Enumeration enumeration = hashtable2.elements();
                while (enumeration.hasMoreElements()) {
                    IrcConnectionHelper zDClass3352 = (IrcConnectionHelper)enumeration.nextElement();
                    if (!zDClass3352.getNameText().equalsIgnoreCase(str)) continue;
                    if (value == 1) {
                        if (zDClass3352.isActive2()) {
                            zDClass335 = new IrcConnectionHelper("@+", str);
                            continue;
                        }
                        zDClass335 = new IrcConnectionHelper("@", str);
                        continue;
                    }
                    if (value == 2) {
                        if (zDClass3352.isActive2()) {
                            zDClass335 = new IrcConnectionHelper("+", str);
                            continue;
                        }
                        zDClass335 = new IrcConnectionHelper("", str);
                        continue;
                    }
                    if (value == 3) {
                        if (zDClass3352.isActive()) {
                            zDClass335 = new IrcConnectionHelper("@+", str);
                            continue;
                        }
                        zDClass335 = new IrcConnectionHelper("+", str);
                        continue;
                    }
                    if (value != 4) continue;
                    if (zDClass3352.isActive()) {
                        zDClass335 = new IrcConnectionHelper("@", str);
                        continue;
                    }
                    zDClass335 = new IrcConnectionHelper("", str);
                }
            }
            if (zDClass335 != null) {
                hashtable2.put(zDClass335, zDClass335);
            } else {
                zDClass335 = new IrcConnectionHelper("", str);
                hashtable2.put(zDClass335, zDClass335);
            }
            return;
        }
    }

   public final void handleString61(String str, String str2) {
      
      
      this.handleString3(str, "ACTION " + str2);
   }

   public final void handleString62(String str, String str2) {
      
      
      this.updateString10("MODE " + str + " +b " + str2);
   }

   public final synchronized void updateString13(String str) {
      
      if (str == null) {
         throw new NullPointerException("Cannot send null messages to server");
      }

      if (this.isActive()) {
         this.ircConnectionRaceHelper.updateObject(str);
      }
   }

   public final void handleString63(String str, String str2) {
      
      
      this.updateString2(str + " " + str2);
   }

   protected void handleString64(String str, String str2, String str3, String str4) {
   }

   public final void handleString65(String str, String str2) {
      
      
      this.handleString4(str, "+v " + str2);
   }

   public final void updateState6() {
      
      
      new IrcConnectionIdentThread(this, this.getSomethingText2());
   }

   public final String getYouOughtText() {
      return this.youOughtText;
   }

   public void updateIndexArray(int[] intValArr3) {
      if (intValArr3 != null && intValArr3.length != 0) {
         this.intValueArray = (int[])intValArr3.clone();
      } else {
         this.intValueArray = null;
      }
   }

   public final synchronized void updateState7() {
      
      
      this.updateState();
   }

   protected void handleString66(String str, String str2, String str3, String str4, String str5) {
   }

   protected void updateString14(String str) {
      
      
      this.updateString10("PONG " + str);
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }

   public String getSomethingText4() {
      return this.somethingText4;
   }

   protected final void setYouOughtText(String youOughtText) {
      this.youOughtText = youOughtText;
   }

   public InetAddress getInetAddress() {
      return this.inetAddress;
   }

   public InetAddress getInetAddress2() {
      return this.inetAddress2;
   }

   public final synchronized void updateString15(String str) throws IOException, IrcConnectionException, IrcConnectionIrcConnection {
      
      
      this.writeString(str, 6667, null);
   }

   public IrcConnection() {
      
      this.ircThreadThread = null;
      this.ircConnectionThread = null;
      this.bytes = null;
      this.inetAddress2 = null;
      this.nameText4 = null;
      this.count5 = -1;
      this.nameText = null;
      this.ircConnectionRaceHelper = new IrcConnectionRaceHelper();
      this.lastTimeMs = 100L;
      this.hashtable = new Hashtable();
      this.hashtable2 = new Hashtable();
      this.ircSENDHandler = new IrcSENDHandler(this);
      this.intValueArray = null;
      this.inetAddress = null;
      this.active = false;
      this.active2 = false;
      this.somethingText = "Something";
      this.somethingText4 = this.somethingText;
      this.somethingText2 = "Something";
      this.somethingText3 = "Something";
      this.youOughtText = "You ought to be arrested for fingering a Something user!";
      this.nameText2 = "#&+!";
   }

   public final void setActive2(boolean active2) {
      this.active2 = active2;
   }
}
