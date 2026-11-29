package intent.zeroday.util;
import intent.zeroday.util.ZeroHelper;
import intent.zeroday.util.StringJoinFormat;
import intent.zeroday.util.OccuredThread;
import intent.zeroday.util.HttpChunkSendThread;
import intent.zeroday.util.ThreadAudioFormat;
import intent.zeroday.util.ZeroZeroHelperApi;

import intent.zeroday.module.impl.player.Zero;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javaFlacEncoder.FLACFileWriter;
import javax.net.ssl.HttpsURLConnection;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.TargetDataLine;

public final class HttpPipelineReceiverExt {
   private transient String nameText;
   private static long lastTimeMs;
   
   
   private static int count;
   private transient List<ZeroZeroHelperApi> entries;
   private static String nameText2;
   private static byte[] byteValArray;
   private transient String autoText;
   private static long lastTimeMs2;
   

   

   public static final Scanner resolveScanner(HttpPipelineReceiverExt httpPipelineReceiverExt, String str) {
      
      
      return httpPipelineReceiverExt.resolveScanner2(str);
   }

   private Scanner resolveScanner2(String str) {
      
      int value = -1;

      try {
         URL urL = new URL(str);
         URLConnection urlConnection = urL.openConnection();

         try {
            if (!(urlConnection instanceof HttpsURLConnection)) {
               throw new IOException("URL is not an Https URL");
            }
         } catch (RuntimeException runtimeException) { throw runtimeException; }

         HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection)urlConnection;
         httpsURLConnection2.setAllowUserInteraction(false);
         httpsURLConnection2.setInstanceFollowRedirects(true);
         httpsURLConnection2.setRequestMethod("GET");
         httpsURLConnection2.connect();
         value = httpsURLConnection2.getResponseCode();
         if (value == 200) {
            return new Scanner(httpsURLConnection2.getInputStream(), "UTF-8");
         }

         System.out.println("Error: " + value);
      } catch (MalformedURLException malformedURLException2) {
         malformedURLException2.printStackTrace();
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }

      return null;
   }

   public HttpPipelineReceiverExt(String nameText) {
      
      this.entries = new ArrayList<>();
      this.autoText = "auto";
      this.nameText = nameText;
   }

   public synchronized void updateZeroZeroHelperApi(ZeroZeroHelperApi zeroZeroHelperApi) {
      this.entries.add(zeroZeroHelperApi);
   }

   public void handleFile(File file2, int value) throws IOException {
      
      
      this.handleByteArray(this.resolveByteArray(file2), value);
   }

   

   public synchronized void updateState() {
      this.entries.clear();
   }

   private void handleString(String str, ZeroHelper zeroHelper) {
      
      
      if (str != null && str.contains("\"result\"") && !str.equals("{\"result\":[]}")) {
         zeroHelper.getEntries().clear();
         if (str.contains("\"confidence\":")) {
            String transformString3 = StringJoinFormat.transformString3(str, "\"confidence\":", "}");
            zeroHelper.setNameText2(transformString3);
         } else {
            zeroHelper.setNameText2(String.valueOf(1));
         }

         String transformString2 = StringJoinFormat.transformString3(str, "[{\"transcript\":\"", "\"}],");
         if (transformString2 == null) {
            transformString2 = StringJoinFormat.transformString3(str, "[{\"transcript\":\"", "\",\"");
         }

         zeroHelper.setNameText(transformString2);
         zeroHelper.setActive(str.contains("\"final\":true"));
         String[] textArr = str.split("\\[\\{\"transcript\":\"");

         for (int idx = 2; idx < textArr.length; idx++) {
            String substring = textArr[idx].substring(0, textArr[idx].indexOf("\""));
            zeroHelper.getEntries().add(substring);
         }
      }
   }

   private Scanner resolveScanner3(String str, byte[][] byArray, int value) {
        
        byte[][] byArray2 = byArray;
        
        int value2 = -1;
        OutputStream outputStream = null;
        try {
            URL uRL = new URL(str);
            HttpsURLConnection httpsURLConnection = this.resolveHttpsURLConnection(value, uRL);
            outputStream = httpsURLConnection.getOutputStream();
            System.out.println("Starting to write");
            byte[][] byArray3 = byArray2;
            int length = byArray2.length;
            int value3 = 0;
            boolean enabled = true;
            do {
                if ((enabled && !(enabled = false))) continue;
                byte[] byArray4 = byArray3[value3];
                outputStream.write(byArray4);
                try {
                    Thread.sleep(1000L);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
                ++value3;
            } while (value3 < length);
            outputStream.write(byteValArray);
            System.out.println("IO WRITE DONE");
            value2 = httpsURLConnection.getResponseCode();
            int value4 = value2 / 100;
            int value5 = 2;
            if (value4 != value5) {
                    System.out.println("ERROR");
                }
                value4 = value2;
                value5 = 200;
            if (value4 == value5) {
                return new Scanner(httpsURLConnection.getInputStream(), "UTF-8");
            }
            System.out.println("HELP: " + value2);
            return null;
        }
        catch (MalformedURLException malformedURLException) {
            malformedURLException.printStackTrace();
            return null;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return null;
    }

   private Thread resolveThread(String str) {
      
      String str2 = str;
      Zero.threadRef2 = new OccuredThread(this, "Downstream Thread", str2);
      Zero.threadRef2.start();
      return Zero.threadRef2;
   }

   private byte[] resolveByteArray(File file3) throws IOException {
      return Files.readAllBytes(file3.toPath());
   }

   public void handleByteArray(byte[] byteValArr, int value) {
      
      
      
      
      if (byteValArr.length >= 1048576) {
         byte[][] byteValArr2 = this.transformByteArray(byteValArr);
         byte[][] byteValArr3 = byteValArr2;
         int length = byteValArr2.length;

         for (int idx = 0; idx < length; idx++) {
            byte[] byteValArr4 = byteValArr3[idx];
            this.handleByteArray(byteValArr4, value);
         }
      }

      long timestampMs = 10000000L + (long)(Math.random() * (9.0E14));
      String str = "https://www.google.com/speech-api/full-duplex/v1/down?maxresults=1&pair=" + timestampMs;
      String str2 = "https://www.google.com/speech-api/full-duplex/v1/up?lang="
         + this.autoText
         + "&lm=dictation&client=chromium&pair="
         + timestampMs
         + "&key="
         + this.nameText;
      this.resolveThread(str);
      this.handleString2(str2, this.transformByteArray(byteValArr), value);
   }

   public static final void handleHttpPipelineReceiverExt(HttpPipelineReceiverExt httpPipelineReceiverExt2, String str, TargetDataLine targetDataLine, int value) {
      
      
      httpPipelineReceiverExt2.writeString(str, targetDataLine, value);
   }

   private HttpsURLConnection resolveHttpsURLConnection(int value, URL urL2) throws IOException {
      
      URLConnection urlConnection2 = urL2.openConnection();
      if (!(urlConnection2 instanceof HttpsURLConnection)) {
         throw new IOException("URL is not an Https URL");
      }

      HttpsURLConnection httpsURLConnection3 = (HttpsURLConnection)urlConnection2;
      httpsURLConnection3.setAllowUserInteraction(false);
      httpsURLConnection3.setInstanceFollowRedirects(true);
      httpsURLConnection3.setRequestMethod("POST");
      httpsURLConnection3.setDoOutput(true);
      httpsURLConnection3.setChunkedStreamingMode(0);
      httpsURLConnection3.setRequestProperty("Transfer-Encoding", "chunked");
      httpsURLConnection3.setRequestProperty("Content-Type", "audio/x-flac; rate=" + value);
      httpsURLConnection3.connect();
      return httpsURLConnection3;
   }

   public static final void handleHttpPipelineReceiverExt2(HttpPipelineReceiverExt httpPipelineReceiverExt3, String str, ZeroHelper zeroHelper2) {
      
      
      httpPipelineReceiverExt3.handleString(str, zeroHelper2);
   }

   public static final Scanner resolveScanner4(HttpPipelineReceiverExt httpPipelineReceiverExt4, String str, byte[][] byteValArr5, int value) {
      
      
      return httpPipelineReceiverExt4.resolveScanner3(str, byteValArr5, value);
   }

   private Thread resolveThread2(String str, TargetDataLine targetDataLine2, AudioFormat audioFormat) throws IOException, LineUnavailableException {
      
      String str2 = str;
      TargetDataLine targetDataLine3 = targetDataLine2;
      AudioFormat audioFormat2 = audioFormat;
      if (!targetDataLine3.isOpen()) {
         targetDataLine3.open(audioFormat2);
         targetDataLine3.start();
      }

      Zero.threadRef3 = new ThreadAudioFormat(this, "Upstream Thread", str2, targetDataLine3, audioFormat2);
      Zero.threadRef3.start();
      return Zero.threadRef3;
   }

   public static final void handleHttpPipelineReceiverExt3(HttpPipelineReceiverExt httpPipelineReceiverExt5, ZeroHelper zeroHelper3) {
      
      
      httpPipelineReceiverExt5.updateZeroHelper(zeroHelper3);
   }

   public synchronized void updateZeroZeroHelperApi2(ZeroZeroHelperApi zeroZeroHelperApi2) {
      this.entries.remove(zeroZeroHelperApi2);
   }

   public void handleTargetDataLine(TargetDataLine targetDataLine4, AudioFormat audioFormat3) throws IOException, LineUnavailableException, InterruptedException {
      
      
      
      long timestampMs = 10000000L + (long)(Math.random() * (9.0E14));
      String str = "https://www.google.com/speech-api/full-duplex/v1/down?maxresults=1&pair=" + timestampMs;
      String str2 = "https://www.google.com/speech-api/full-duplex/v1/up?lang="
         + this.autoText
         + "&lm=dictation&client=chromium&pair="
         + timestampMs
         + "&key="
         + this.nameText
         + "&continuous=true&interim=true";
      Thread thread = this.resolveThread(str);
      Thread localVal = this.resolveThread2(str2, targetDataLine4, audioFormat3);

      try {
         thread.join();
         localVal.interrupt();
         localVal.join();
      } catch (InterruptedException interruptedException2) {
         thread.interrupt();
         thread.join();
         localVal.interrupt();
         localVal.join();
      }
   }

   public String getAutoText() {
      return this.autoText;
   }

   private synchronized void updateZeroHelper(ZeroHelper zeroHelper4) {
      
      
      if (Zero.hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt) {
         for (ZeroZeroHelperApi zeroZeroHelperApi3 : this.entries) {
            zeroZeroHelperApi3.writeZeroHelper(zeroHelper4);
         }
      }
   }

   static {
      nameText2 = "https://www.google.com/speech-api/full-duplex/v1/";
      byteValArray = new byte[]{48, 13, 10, 13, 10};
   }




   public void setAutoText(String autoText) {
      this.autoText = autoText;
   }

   private byte[][] transformByteArray(byte[] byteValArr6) {
      if (byteValArr6.length < 1048576) {
         byte[][] byteValArr7 = new byte[1][byteValArr6.length];
         System.arraycopy(byteValArr6, 0, byteValArr7[0], 0, byteValArr6.length);
         return byteValArr7;
      }

      int value = 524288;
      int value2 = (int)((double)byteValArr6.length / value) + 1;
      byte[][] byteValArr8 = new byte[value2][];
      int value3 = 0;

      for (int idx = 0; value3 < byteValArr6.length && idx < byteValArr8.length; idx++) {
         int value4 = byteValArr6.length - value3 < value ? byteValArr6.length - value3 : value;
         byteValArr8[idx] = new byte[value4];
         System.arraycopy(byteValArr6, value3, byteValArr8[idx], 0, value4);
         value3 += value;
      }

      return byteValArr8;
   }

   private void writeString(String str, TargetDataLine targetDataLine5, int value) {
      
      

      try {
         URL urL3 = new URL(str);
         HttpsURLConnection httpsURLConnection4 = this.resolveHttpsURLConnection(value, urL3);
         OutputStream outputStream2 = httpsURLConnection4.getOutputStream();
         System.out.println("Starting to write data to output...");
         AudioInputStream audioInputStream = new AudioInputStream(targetDataLine5);
         AudioSystem.write(audioInputStream, FLACFileWriter.FLAC, outputStream2);
         System.out.println("Upstream Closed...");
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }
   }

   private void handleString2(String str, byte[][] byteValArr9, int value) {
      
      String str2 = str;
      byte[][] byteValArr10 = byteValArr9;
      int value2 = value;
      new HttpChunkSendThread(this, "Upstream File Thread", str2, byteValArr10, value2).start();
   }
}
