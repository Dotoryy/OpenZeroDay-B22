package intent.zeroday.audio;
import intent.zeroday.util.MainmenuHelper;

import javax.sound.sampled.Control;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.FloatControl.Type;
import javax.swing.JPanel;
import intent.zeroday.ZeroDayClient;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.Line;

public final class GuiMusicHttpPipeline extends JPanel {
   public static URL urL;
   
   private transient volatile boolean expanded;
   private transient boolean hasSourceDataLine;
   private transient boolean expanded2;
   
   private transient volatile boolean expanded3;
   private transient List<Object> entries = new ArrayList<>();
   
   private static long lastTimeMs;
   private transient volatile int random2;
   private static Random random;
   private transient volatile SourceDataLine sourceDataLine;
   private transient volatile int offsetPx;
   private transient volatile int sourceDataLine2;
   private static Logger logger;
   private transient volatile Thread threadRef;

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline(InputStream inputStream2) {
      synchronized (this) {
         this.entries.add(inputStream2);
         return this;
      }
   }

   private void writeObjectInputStream(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
      objectInputStream.defaultReadObject();
   }

   public void updateState() {
      
      synchronized (this) {
         this.hasSourceDataLine = false;
         this.expanded2 = true;
         GuiMusicGuiMusic.activeState = true;
         this.notifyAll();
      }

      if (this.threadRef != null) {
         try {
            this.threadRef.join();
         } catch (InterruptedException interruptedException2) {
            logger.log(Level.SEVERE, "join() failed", interruptedException2);
         }
      }
   }

   static {
      logger = Logger.getLogger(GuiMusicHttpPipeline.class.getName());
      random = new Random();
   }




   public boolean isActive() {
      synchronized (this) {
         return this.hasSourceDataLine;
      }
   }

   public void updateState2() {
      
      
      synchronized (this) {
         if (this.hasSourceDataLine) {
            this.hasSourceDataLine = false;
            this.notifyAll();
            return;
         }
      }

      this.updateState();
      if (this.entries.size() != 0) {
         synchronized (this) {
            this.expanded2 = false;
            GuiMusicGuiMusic.activeState = false;
         }

         if (this.threadRef == null) {
            this.threadRef = new Thread(this::syncStorage);
            this.threadRef.start();
         }
      }
   }

   public GuiMusicHttpPipeline(File file) {
      super();
      
      
      this.entries = new ArrayList<>();
      this.hasSourceDataLine = false;
      this.expanded2 = true;
      this.offsetPx = 50;
      this.expanded = false;
      this.expanded3 = true;
      this.threadRef = null;
      this.random2 = 0;
      this.sourceDataLine = null;
      this.sourceDataLine2 = 0;
      this.resolveGuiMusicHttpPipeline6(file);
   }

   public void updateState3() {
      
      
      this.updateIndex(-1);
   }

   public GuiMusicHttpPipeline(URL... urLArr) {
      this.hasSourceDataLine = false;
      this.expanded2 = true;
      this.offsetPx = 50;
      this.expanded = false;
      this.expanded3 = true;
      this.threadRef = null;
      this.random2 = 0;
      this.sourceDataLine = null;
      this.sourceDataLine2 = 0;
      URL[] urLArr2 = urLArr;
      int length = urLArr.length;

      for (int idx = 0; idx < length; idx++) {
         URL urL2 = urLArr2[idx];
         this.resolveGuiMusicHttpPipeline3(urL2);
      }
   }

   private byte[] resolveByteArray(short[] shortValArr, int value, int value2) {
      byte[] byteValArr = new byte[value2 * 2];
      int value3 = 0;

      while (value2-- > 0) {
         short shortData = shortValArr[value++];
         byteValArr[value3++] = (byte)shortData;
         byteValArr[value3++] = (byte)(shortData >>> 8);
      }

      return byteValArr;
   }

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline2(File file2, boolean enabled) {
      
      
      if (file2.isFile()) {
         if (file2.getName().endsWith(".mp3")) {
            synchronized (this) {
               this.entries.add(file2);
            }
         }
      } else {
         if (!file2.isDirectory()) {
            throw new IllegalArgumentException("WTF is this? ( " + file2 + " )");
         }

         File[] fileArr = file2.listFiles();
         File[] fileArr2 = fileArr;
         int length = fileArr.length;

         for (int idx = 0; idx < length; idx++) {
            File file3 = fileArr2[idx];
            if (file3.isFile() || enabled) {
               this.resolveGuiMusicHttpPipeline2(file3, enabled);
            }
         }
      }

      return this;
   }

   public boolean isExpanded() {
      return this.expanded;
   }

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline3(URL urL3) {
      synchronized (this) {
         this.entries.add(urL3);
         return this;
      }
   }

   private void updateIndex(int value) {
      
      
      
      if (this.entries.size() != 0) {
         boolean active2 = this.isActive2();
         if (this.expanded) {
            this.random2 = random.nextInt(this.entries.size());
         } else {
            this.random2 += value;
            if (this.random2 > this.entries.size() - 1) {
               if (this.expanded3) {
                  this.random2 = 0;
               } else {
                  this.random2 = this.entries.size() - 1;
                  active2 = false;
               }
            } else if (this.random2 < 0) {
               if (this.expanded3) {
                  this.random2 = this.entries.size() - 1;
               } else {
                  this.random2 = 0;
                  active2 = false;
               }
            }
         }

         this.updateState();
         if (active2) {
            this.updateState2();
         }
      }
   }

   public int getOffsetPx() {
      return this.offsetPx;
   }

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline4(boolean expanded) {
      this.expanded = expanded;
      return this;
   }

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline5(boolean expanded3) {
      this.expanded3 = expanded3;
      return this;
   }

   public boolean isActive2() {
      synchronized (this) {
         if (!this.hasSourceDataLine) {
            try {
               if (!this.expanded2) {
                  return true;
               }
            } catch (RuntimeException runtimeException) { throw runtimeException; }
         }

         return false;
      }
   }

   public boolean isActive3() {
      synchronized (this) {
         return this.expanded2;
      }
   }

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline6(File file4) {
      
      
      this.resolveGuiMusicHttpPipeline2(file4, true);
      return this;
   }

   private void handleSourceDataLine(SourceDataLine sourceDataLine2, int value) {
      

      try {
         FloatControl floatControl = (FloatControl)sourceDataLine2.getControl(Type.MASTER_GAIN);
         BooleanControl booleanControl = (BooleanControl)sourceDataLine2.getControl(javax.sound.sampled.BooleanControl.Type.MUTE);

         try {
            if (value == 0) {
               booleanControl.setValue(true);
               return;
            }
         } catch (Exception ex) {
            throw ex;
         }

         booleanControl.setValue(false);
         floatControl.setValue((float)(Math.log(value / (100.0)) / Math.log(10.0) * (20.0)));
      } catch (Exception ex2) {
         logger.log(Level.WARNING, "unable to set the volume to the provided source", ex2);
      }
   }

   

   

   public GuiMusicHttpPipeline resolveGuiMusicHttpPipeline7(int offsetPx) {
      
      if (offsetPx >= 0 && offsetPx <= 100) {
         this.offsetPx = offsetPx;
         return this;
      } else {
         throw new IllegalArgumentException("Wrong value for volume, must be in interval [0..100].");
      }
   }

   private void syncStorage() {
        InputStream inputStream = null;
        ByteArrayInputStream byteArrayInputStream = null;
        if (urL != null) {
            try {
                URL targetUrl = urL;
                HttpsURLConnection conn = (HttpsURLConnection)targetUrl.openConnection();
                conn.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.106 Safari/537.36");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(conn.getInputStream());
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] byArray = new byte[1024];
                int value;
                while (-1 != (value = bufferedInputStream.read(byArray))) {
                    bos.write(byArray, 0, value);
                }
                bos.close();
                bufferedInputStream.close();
                byte[] byArray2 = bos.toByteArray();
                byteArrayInputStream = new ByteArrayInputStream(byArray2);
                System.out.println("Song Loaded " + byArray2.length);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        try {
            Object item;
            synchronized (this) {
                item = this.entries.get(this.random2);
            }
            if (item instanceof InputStream) {
                inputStream = (InputStream)item;
            } else if (item instanceof File) {
                inputStream = new FileInputStream((File)item);
            } else {
                if (!(item instanceof URL)) {
                    throw new IOException("this is impossible; how come the play list contains this kind of object? :: " + item.getClass());
                }
                inputStream = byteArrayInputStream;
            }
            System.out.println("Playing");
            Mp3BitstreamReader bitstream = new Mp3BitstreamReader(inputStream);
            Mp3StreamDecoder decoder = new Mp3StreamDecoder();
            while (true) {
                synchronized (this) {
                    if (this.expanded2) {
                        break;
                    }
                    if (this.hasSourceDataLine) {
                        if (this.sourceDataLine != null) {
                            this.sourceDataLine.flush();
                        }
                        this.sourceDataLine2 = this.offsetPx;
                        try {
                            this.wait();
                        } catch (InterruptedException interruptedException) {
                            logger.log(Level.SEVERE, "wait() failed", interruptedException);
                        }
                        continue;
                    }
                }
                try {
                    Mp3AudioDecoder header = bitstream.getMp3AudioDecoder2();
                    if (header == null) break;
                    if (this.sourceDataLine == null) {
                        int sampleRate = header.getIndex4();
                        int channels = header.getCount11() == 3 ? 1 : 2;
                        AudioFormat audioFormat = new AudioFormat(sampleRate, 16, channels, true, false);
                        Line line = AudioSystem.getLine(new DataLine.Info(SourceDataLine.class, audioFormat));
                        this.sourceDataLine = (SourceDataLine)line;
                        this.sourceDataLine.open(audioFormat);
                        this.sourceDataLine.start();
                        this.sourceDataLine2 = 0;
                        this.handleSourceDataLine(this.sourceDataLine, 0);
                    }
                    Mp3SampleBuffer pcmOut = (Mp3SampleBuffer)decoder.resolveMp3OutputBuffer(header, bitstream);
                    short[] sArray = pcmOut.getShortValArray();
                    int value2 = 0;
                    int value3 = pcmOut.getIndex();
                    if (this.sourceDataLine2 != this.offsetPx) {
                        if (this.sourceDataLine2 > this.offsetPx) {
                            this.sourceDataLine2 -= 10;
                            if (this.sourceDataLine2 < this.offsetPx) {
                                this.sourceDataLine2 = this.offsetPx;
                            }
                        } else {
                            this.sourceDataLine2 += 10;
                            if (this.sourceDataLine2 > this.offsetPx) {
                                this.sourceDataLine2 = this.offsetPx;
                            }
                        }
                        this.handleSourceDataLine(this.sourceDataLine, this.sourceDataLine2);
                    }
                    this.sourceDataLine.write(this.resolveByteArray(sArray, value2, value3), 0, value3 * 2);
                    bitstream.resetState();
                } catch (Exception exception) {
                    logger.log(Level.WARNING, "unexpected problems while playing " + this.toString(), exception);
                    break;
                }
            }
            if (this.sourceDataLine == null) {
                this.hasSourceDataLine = false;
                this.expanded2 = true;
                GuiMusicGuiMusic.activeState = true;
                if (!GuiMusicGuiMusic.activeState2 && ZeroDayClient.guiMusicPlayer != null) {
                    ZeroDayClient.guiMusicPlayer.updateState2();
                }
                MainmenuHelper.hasGuiMusicHttpPipeline = false;
                GuiMusicGuiMusic.activeState2 = false;
                logger.log(Level.INFO, "source is null because first frame is null, so probably the file is not a mp3");
            } else {
                synchronized (this) {
                    if (!this.expanded2) {
                        this.sourceDataLine.drain();
                    } else {
                        this.sourceDataLine.flush();
                    }
                }
                this.sourceDataLine.stop();
                this.sourceDataLine.close();
                this.sourceDataLine = null;
            }
            try {
                bitstream.syncStorage2();
            } catch (Exception exception) {
                logger.log(Level.WARNING, "error closing the sound stream", exception);
            }
        } catch (IOException iOException) {
            logger.log(Level.SEVERE, "unable to open the input stream", iOException);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception exception) {
                    logger.log(Level.WARNING, "error closing the input stream", exception);
                }
            }
        }
        boolean notifyFinished;
        synchronized (this) {
            notifyFinished = !this.expanded2;
            this.hasSourceDataLine = false;
            this.expanded2 = true;
            GuiMusicGuiMusic.activeState = true;
            if (!GuiMusicGuiMusic.activeState2 && ZeroDayClient.guiMusicPlayer != null) {
                ZeroDayClient.guiMusicPlayer.updateState2();
            }
            MainmenuHelper.hasGuiMusicHttpPipeline = false;
            GuiMusicGuiMusic.activeState2 = false;
        }
        this.threadRef = null;
        if (notifyFinished) {
            this.updateState5();
        }
    }

   public GuiMusicHttpPipeline(URL urL4) {
      this.hasSourceDataLine = false;
      this.expanded2 = true;
      this.offsetPx = 50;
      this.expanded = false;
      this.expanded3 = true;
      this.threadRef = null;
      this.random2 = 0;
      this.sourceDataLine = null;
      this.sourceDataLine2 = 0;
      this.resolveGuiMusicHttpPipeline3(urL4);
      urL = urL4;
   }

   public void updateState4() {
      if (this.isActive2()) {
         synchronized (this) {
            this.hasSourceDataLine = true;
            this.notifyAll();
         }
      }
   }

   public boolean isExpanded3() {
      return this.expanded3;
   }

   public int getIndex() {
      int value = 0;
      if (this.sourceDataLine != null) {
         value = (int)(this.sourceDataLine.getMicrosecondPosition() / 1000L);
      }

      return value;
   }

   public GuiMusicHttpPipeline(InputStream inputStream3) {
      this.hasSourceDataLine = false;
      this.expanded2 = true;
      this.offsetPx = 50;
      this.expanded = false;
      this.expanded3 = true;
      this.threadRef = null;
      this.random2 = 0;
      this.sourceDataLine = null;
      this.sourceDataLine2 = 0;
      this.resolveGuiMusicHttpPipeline(inputStream3);
   }

   public void updateState5() {
      
      
      this.updateIndex(1);
   }

   public GuiMusicHttpPipeline(File... fileArr3) {
      super();
      
      
      this.entries = new ArrayList<>();
      this.hasSourceDataLine = false;
      this.expanded2 = true;
      this.offsetPx = 50;
      this.expanded = false;
      this.expanded3 = true;
      this.threadRef = null;
      this.random2 = 0;
      this.sourceDataLine = null;
      this.sourceDataLine2 = 0;
      File[] fileArr4 = fileArr3;
      int length = fileArr3.length;

      for (int idx = 0; idx < length; idx++) {
         File file5 = fileArr4[idx];
         this.resolveGuiMusicHttpPipeline6(file5);
      }
   }
}
