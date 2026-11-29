package intent.zeroday.audio;
import javax.sound.sampled.Control;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.FloatControl.Type;
import javax.swing.JPanel;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.Line;

public final class JoinHelper extends JPanel {
   public transient boolean active;
   private static long lastTimeMs;
   private transient volatile int sourceDataLine2;
   public transient InputStream inputStream;
   public transient boolean hasLogger = false;
   public transient Runnable runnable;
   private transient boolean active2 = true;
   private transient volatile Thread threadRef;
   private transient volatile int count;
   private transient volatile SourceDataLine sourceDataLine;
   private static Logger logger = Logger.getLogger(JoinHelper.class.getName());

   public boolean isActive() {
      synchronized (this) {
         return this.hasLogger;
      }
   }

   public void updateState() {
      
      
      synchronized (this) {
         if (this.hasLogger) {
            this.hasLogger = false;
            this.notifyAll();
            return;
         }
      }

      this.updateState2();
      synchronized (this) {
         this.active2 = false;
      }

      if (this.threadRef == null) {
         this.threadRef = new Thread(this::syncStorage);
         this.threadRef.start();
      }
   }

   public void updateState2() {
      
      synchronized (this) {
         this.hasLogger = false;
         this.active2 = true;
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

   public JoinHelper resolveJoinHelper(float count) {
      
      count *= 100.0F;
      if (!(count < 0.0F) && !(count > 100.0F)) {
         this.count = (int)count;
         return this;
      } else {
         throw new IllegalArgumentException("Wrong value for volume, must be in interval [0..100].");
      }
   }

   public JoinHelper(InputStream inputStream2, Runnable runnable2) {
      this.active = false;
      this.count = 50;
      this.threadRef = null;
      this.sourceDataLine = null;
      this.sourceDataLine2 = 0;
      this.inputStream = inputStream2;
      this.runnable = runnable2;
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

   public int getIndex() {
      int value = 0;
      if (this.sourceDataLine != null) {
         value = (int)(this.sourceDataLine.getMicrosecondPosition() / 1000L);
      }

      return value;
   }

   public boolean isActive2() {
      synchronized (this) {
         if (!this.hasLogger) {
            try {
               if (!this.active2) {
                  return true;
               }
            } catch (RuntimeException runtimeException) { throw runtimeException; }
         }

         return false;
      }
   }

   public boolean isActive3() {
      synchronized (this) {
         return this.active2;
      }
   }

   public void updateState3() {
      if (this.isActive2()) {
         synchronized (this) {
            this.hasLogger = true;
            this.notifyAll();
         }
      }
   }

   private void writeObjectInputStream(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
      objectInputStream.defaultReadObject();
   }

   private void syncStorage() {
        try {
            System.out.println("Playing");
            Mp3BitstreamReader bitstream = new Mp3BitstreamReader(this.inputStream);
            Mp3StreamDecoder mp3StreamDecoder = new Mp3StreamDecoder();
            while (!this.active) {
                synchronized (this) {
                    if (this.active2) {
                        break;
                    }
                    if (this.hasLogger) {
                        if (this.sourceDataLine != null) {
                            this.sourceDataLine.flush();
                        }
                        this.sourceDataLine2 = this.count;
                        try {
                            this.wait();
                        }
                        catch (InterruptedException interruptedException) {
                            logger.log(Level.SEVERE, "wait() failed", interruptedException);
                        }
                        continue;
                    }
                }
                try {
                    Mp3AudioDecoder header = bitstream.getMp3AudioDecoder2();
                    if (header == null) break;
                    if (this.sourceDataLine == null) {
                        int value = header.getIndex4();
                        int value2 = header.getCount11() == 3 ? 1 : 2;
                        AudioFormat audioFormat = new AudioFormat(value, 16, value2, true, false);
                        Line line = AudioSystem.getLine(new DataLine.Info(SourceDataLine.class, audioFormat));
                        this.sourceDataLine = (SourceDataLine)line;
                        this.sourceDataLine.open(audioFormat);
                        this.sourceDataLine.start();
                        this.sourceDataLine2 = 0;
                        this.handleSourceDataLine(this.sourceDataLine, 0);
                    }
                    Mp3SampleBuffer mp3SampleBuffer = (Mp3SampleBuffer)mp3StreamDecoder.resolveMp3OutputBuffer(header, bitstream);
                    short[] sArray = mp3SampleBuffer.getShortValArray();
                    int value3 = 0;
                    int value4 = mp3SampleBuffer.getIndex();
                    if (this.sourceDataLine2 != this.count) {
                        if (this.sourceDataLine2 > this.count) {
                            this.sourceDataLine2 -= 10;
                            if (this.sourceDataLine2 < this.count) {
                                this.sourceDataLine2 = this.count;
                            }
                        } else {
                            this.sourceDataLine2 += 10;
                            if (this.sourceDataLine2 > this.count) {
                                this.sourceDataLine2 = this.count;
                            }
                        }
                        this.handleSourceDataLine(this.sourceDataLine, this.sourceDataLine2);
                    }
                    this.sourceDataLine.write(this.resolveByteArray(sArray, value3, value4), 0, value4 * 2);
                    bitstream.resetState();
                }
                catch (Exception exception) {
                    logger.log(Level.WARNING, "unexpected problems while playing " + this.toString(), exception);
                    break;
                }
            }
            if (this.sourceDataLine == null) {
                logger.log(Level.INFO, "source is null because first frame is null, so probably the file is not a mp3");
            } else {
                synchronized (this) {
                    if (!this.active2) {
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
            }
            catch (Exception exception) {
                logger.log(Level.WARNING, "error closing the sound stream", exception);
            }
        }
        finally {
            if (this.inputStream != null) {
                try {
                    this.inputStream.close();
                }
                catch (Exception exception) {
                    logger.log(Level.WARNING, "error closing the input stream", exception);
                }
            }
        }
        synchronized (this) {
            this.hasLogger = false;
            this.active2 = true;
            if (this.runnable != null) {
                this.runnable.run();
            }
        }
        this.threadRef = null;
    }

   public int getCount() {
      return this.count;
   }
}
