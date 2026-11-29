package intent.zeroday.util;

import com.google.common.io.Files;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class GuiFalseZeroDevelop {
   
   
   

   public static final File getFile() {
      
      File file = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/ZeroDevelop");
      if (!file.exists()) {
         file.mkdir();
      }

      return file;
   }

   

   public static final File getFile2() {
      
      File file2 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay");
      if (!file2.exists()) {
         file2.mkdir();
      }

      return file2;
   }

   public static final File resolveFile(String str) {
      
      File file3 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Configs");
      File file4 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Configs/" + str + ".txt");
      
      File file5 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Configs/" + str + ".json");
      
      boolean enabled = file4.exists();
      if (enabled && !file5.exists()) {
            try {
               Files.move(file4, file5);
               file4.delete();
               file4.deleteOnExit();
            } catch (IOException ioException) {
               ioException.printStackTrace();
            }
         }

         enabled = file3.exists();

      if (!enabled) {
         file3.mkdir();
      }

      return file5;
   }

   public static final File getFile3() {
      
      File file6 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/AutoBuild");
      if (!file6.exists()) {
         file6.mkdir();
      }

      return file6;
   }

   public static final File getFile4() {
      
      File file7 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Browser");
      if (!file7.exists()) {
         file7.mkdir();
      }

      return file7;
   }

   public static final File resolveFile3(String str) {
      
      
      File file8 = new File(getFile2(), String.format("%s.txt", str));
      if (!file8.exists()) {
         try {
            file8.createNewFile();
         } catch (IOException ioException2) {
         }
      }

      return file8;
   }

   public static final File getFile5() {
      
      File file9 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/cache");
      if (!file9.exists()) {
         file9.mkdir();
      }

      return file9;
   }

   public static final File getFile10() {
      
      File file10 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Assets");
      if (!file10.exists()) {
         file10.mkdir();
      }

      return file10;
   }

   public static final File resolveFile4(String str) {
      
      
      File file11 = new File(getFile2(), String.format("%s.json", str));
      File file12 = new File(getFile2(), String.format("%s.txt", str));
      if (file12.exists() && !file11.exists()) {
         try {
            Files.move(file12, file11);
            file12.delete();
            file12.deleteOnExit();
         } catch (IOException ioException3) {
            ioException3.printStackTrace();
         }
      }

      if (!file11.exists()) {
         try {
            file11.createNewFile();
         } catch (IOException ioException4) {
         }
      }

      return file11;
   }

   public static final File getFile6() {
      
      File file13 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Profiles");
      if (!file13.exists()) {
         file13.mkdir();
      }

      return file13;
   }

   

   public static final File getFile7() {
      
      File file14 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Configs");
      if (!file14.exists()) {
         file14.mkdir();
      }

      return file14;
   }

   public static final File getFile8() {
      
      File file15 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/Videos");
      if (!file15.exists()) {
         file15.mkdir();
      }

      return file15;
   }

   public static final List<String> resolveList(File file16) {
      ArrayList list = new ArrayList();
      BufferedReader bufferedReader = null;

      try {
         bufferedReader = new BufferedReader(new FileReader(file16));

         String readLine;
         while ((readLine = bufferedReader.readLine()) != null) {
            list.add(readLine);
         }
      } catch (IOException ioException5) {
         ioException5.printStackTrace();
      } finally {
         try {
            if (bufferedReader != null) {
               bufferedReader.close();
            }
         } catch (IOException ioException6) {
            ioException6.printStackTrace();
         }
      }

      return list;
   }

   public static final File resolveFile2(String str) {
      
      
      return new File(getFile2(), String.format("%s.txt", str));
   }

   

   public static final void writeFile(File file17, List<String> list, boolean enabled) {
      BufferedWriter bufferedWriter = null;

      try {
         BufferedWriter bufferedWriter2;
         BufferedWriter bufferedWriter3;
         FileWriter fileWriter;
         FileWriter fileWriter2;
         File file18;
         boolean enabled2;
         label85: {
            try {
              bufferedWriter2 = null;
               bufferedWriter3 = bufferedWriter2;
              fileWriter = null;
               fileWriter2 = fileWriter;
               file18 = file17;
               if (enabled) {
                  enabled2 = false;
                  break label85;
               }
            } catch (RuntimeException runtimeException) { throw runtimeException; }

            enabled2 = true;
         }

         fileWriter = new FileWriter(file18, enabled2);
         bufferedWriter2 = new BufferedWriter(fileWriter);
         bufferedWriter = bufferedWriter2;

         for (String str : list) {
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.newLine();
         }
      } catch (IOException ioException7) {
         try {
            if (bufferedWriter != null) {
               bufferedWriter.close();
            }
         } catch (IOException ioException8) {
         }
      } finally {
         try {
            if (bufferedWriter != null) {
               bufferedWriter.close();
            }
         } catch (IOException ioException9) {
         }
      }
   }

   public static final File getFile9() {
      
      File file19 = new File(Minecraft.getMinecraft().mcDataDir, "ZeroDay/ZeroBot");
      if (!file19.exists()) {
         file19.mkdir();
      }

      return file19;
   }
}
