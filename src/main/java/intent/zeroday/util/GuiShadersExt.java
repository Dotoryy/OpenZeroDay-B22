package intent.zeroday.util;
import com.google.common.io.Files;
import intent.zeroday.ui.screen.GuiCustomWidget;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiCustomAnimationTimer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Base64;

import java.io.File;
import java.util.function.BiConsumer;

public final class GuiShadersExt extends GuiCustomAnimationTimer {
   public transient int offsetPx5 = 30;
   public transient Process process;
   public transient File bytes;
   public transient boolean hasAbsolutePath;
   public transient int offsetPx6;
   public transient String labelText;
   public transient String labelText2;
   public transient String labelText3;
   public transient String absolutePath;
   public transient boolean hasProcess;
   public transient String labelText4;
   public transient float errorStream;
   public transient int offsetPx7;
   public transient String labelText5;
   public transient String labelText6;
   public transient Thread threadRef;
   public transient boolean expanded4;
   public transient int offsetPx8 = 8;
   public transient float timestampMs;

   public void syncStorage() {
      if (!this.hasAbsolutePath) {
         if (this.threadRef != null && this.threadRef.isAlive()) {
            this.process.destroyForcibly();
         }

         if (this.bytes.exists()) {
            this.bytes.delete();
         }

         this.hasProcess = false;
         this.hasAbsolutePath = false;
      }
   }

   public String resolveString(int value) {
      
      int value2 = value / 3600;
      int value3 = value / 60;
      int value4 = value % 60;
      return String.format("%2d:%02d:%02d.000", value2, value3, value4);
   }

   public GuiShadersExt resolveGuiShadersExt(int offsetPx5, int offsetPx8, boolean expanded4, int offsetPx7) {
      if (offsetPx5 > 0) {
         this.offsetPx5 = offsetPx5;
      }

      if (offsetPx8 > 0) {
         this.offsetPx8 = offsetPx8;
      }

      if (offsetPx7 > 0) {
         this.offsetPx7 = offsetPx7;
      }

      this.expanded4 = expanded4;
      return this;
   }

   @Override
   public String getUrl2() {
      return this.absolutePath == null
         ? (this.absolutePath = "file://" + this.bytes.getAbsolutePath().replace(".zd", ".zdi"))
         : this.absolutePath;
   }

   private static final void updateProcess(Process process2) {
      if (process2 != null) {
         process2.destroyForcibly();
      }
   }

   public void handleFile(File file3, BiConsumer<Float, Float> biConsumer3, BiConsumer<Boolean, File> biConsumer4) {
      if (!this.hasProcess) {
         this.hasProcess = true;
         (this.threadRef = new Thread((java.lang.Runnable) (() -> this.writeFile(file3, biConsumer4, biConsumer3)))).start();
      }
   }

   public GuiShadersExt(String labelText2) {
      this.expanded4 = true;
      this.labelText2 = labelText2;
   }

   public int resolveIndex(String str) {
      
      int value = Integer.parseInt(str.split(":")[0]);
      int value2 = Integer.parseInt(str.split(":")[1]);
      int value3 = Integer.parseInt(str.split(":")[2].split("\\.")[0]);
      return value * 60 * 60 + value2 * 60 + value3;
   }

   private void writeFile(File file, BiConsumer biConsumer, BiConsumer biConsumer2) {
        
        
        
        
        try {
            Object target;
            boolean enabled;
            String format;
            File file2;
            block37: {
                file2 = this.bytes = new File(file, String.valueOf(Base64.getEncoder().encodeToString(this.labelText6.getBytes())) + ".zd");
                if (file2.exists()) {
                    if (biConsumer == null) return;
                    biConsumer.accept(false, file2);
                    return;
                }
                file.mkdirs();
                format = String.format("ffmpeg -i \"%s\" -c:v libvpx-vp9 -crf %s -speed %s -b:v 0 -b:a 128k %s-c:a libopus %s\"%s\"", this.labelText2, this.offsetPx5, this.offsetPx8, this.offsetPx7 > 0 ? "-fs " + this.offsetPx7 + "M " : "", this.expanded4 ? "-deadline realtime " : "", file2.getAbsolutePath().replace(".zd", ".webm"));
                enabled = false;
                this.process = null;
                try {
                    this.process = Runtime.getRuntime().exec(format);
                }
                catch (IOException iOException) {
                    if (!iOException.getMessage().contains("The system cannot find the file specified")) break block37;
                    GuiZeroCustomUtil.handleString("Transcode Error", "FFmpeg is either not installed, or not included in your system path.", 2000L, GuiZeroModeType.IMPORTANT, GuiCustomWidget.class);
                    enabled = true;
                }
            }
            Process process = this.process;
            Thread thread = new Thread(() -> GuiShadersExt.updateProcess(process));
            Runtime.getRuntime().addShutdownHook(thread);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            String str = null;
            String str2 = "";
            int value = 0;
            long timestampMs = 0L;
            float amountF = 0.0f;
            
            if (!enabled) {
                while ((str = bufferedReader.readLine()) != null) {
                    if (str.contains("is not recognized")) {
                        GuiZeroCustomUtil.handleString("Transcode Error", "FFmpeg is either not installed, or not included in your system path.", 2000L, GuiZeroModeType.IMPORTANT, GuiCustomWidget.class);
                        enabled = true;
                        break;
                    }
                    if (str.contains("Duration: ")) {
                        String str3 = str.split("Duration: ")[1].split(",")[0];
                        value = this.resolveIndex(str3);
                    }
                    if (!str.contains("time=")) continue;
                    target = str.split("time=")[1].split(" ")[0];
                    float amountF2 = (float)Math.round((float)this.resolveIndex((String)target) / (float)value * 10000.0f) / 100.0f;
                    this.errorStream = amountF2 / 100.0f;
                    if (timestampMs == 0L) {
                        timestampMs = System.currentTimeMillis();
                    } else {
                        long elapsedMs = System.currentTimeMillis() - timestampMs;
                        float amountF3 = this.errorStream - amountF;
                        this.timestampMs = (float)Math.round((float)elapsedMs / this.errorStream * (1.0f - this.errorStream) / 100.0f) / 10.0f;
                        amountF = this.errorStream;
                        
                    }
                    if (biConsumer2 == null) continue;
                    biConsumer2.accept(Float.valueOf(this.errorStream), Float.valueOf(this.timestampMs));
                }
            }
            if (!enabled) {
                format = String.format("ffmpeg -i \"%s\" -ss %s -vframes 1 -deadline realtime \"%s\"", file2.getAbsolutePath().replace(".zd", ".webm"), this.resolveString(value / 10), file2.getAbsolutePath().replace(".zd", ".jpg"));
                target = Runtime.getRuntime().exec(format);
                bufferedReader = new BufferedReader(new InputStreamReader(((Process)target).getErrorStream()));
                while ((str = bufferedReader.readLine()) != null) {
                }
                if (new File(file2.getAbsolutePath().replace(".zd", ".webm")).exists()) {
                    Files.move((File)new File(file2.getAbsolutePath().replace(".zd", ".webm")), (File)file2);
                    if (new File(file2.getAbsolutePath().replace(".zd", ".jpg")).exists()) {
                        Files.move((File)new File(file2.getAbsolutePath().replace(".zd", ".jpg")), (File)new File(file2.getAbsolutePath().replace(".zd", ".zdi")));
                    }
                }
            }
            this.hasAbsolutePath = true;
            this.hasProcess = false;
            if (biConsumer == null) return;
            Runtime.getRuntime().removeShutdownHook(thread);
            biConsumer.accept(!enabled, file2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            if (biConsumer == null) return;
            biConsumer.accept(false, null);
        }
    }

   public void updateFile(File file4) {
      this.handleFile2(file4, null);
   }

   public void handleFile2(File file5, BiConsumer<Float, Float> biConsumer5) {
      this.handleFile(file5, biConsumer5, null);
   }
}
