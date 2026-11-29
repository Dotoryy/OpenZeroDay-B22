package intent.zeroday.util;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;
import net.minecraft.util.Util.EnumOS;
import org.lwjgl.Sys;

public abstract class GuiShadersExtUtil {
   
   
   

   

   public static String getString() {
      
      return "#Last Updated: " + new SimpleDateFormat("yyyy.MM.dd").format(new Date()) + " at " + new SimpleDateFormat("HH:mm:ss").format(new Date());
   }

   public static void writeString(String str) {
      
      

      try {
         File file2 = new File(Minecraft.getMinecraft().mcDataDir, String.valueOf(str) + ".txt");
         if (!file2.exists()) {
            PrintWriter printWriter = new PrintWriter(new FileWriter(file2));
            printWriter.println();
            printWriter.close();
         }

         FileWriter fileWriter = new FileWriter(file2);
         fileWriter.append(getString());
         fileWriter.close();
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   

   public static void writeFile(File file3) {
      
      
      writeString5(file3.getPath());
   }

   public static void writeString2(String str) {
      
      
      

      try {
         File file4 = new File(GuiFalseZeroDevelop.getFile2(), String.valueOf(str) + ".txt");
         if (!file4.exists()) {
            PrintWriter printWriter2 = new PrintWriter(new FileWriter(file4));
            printWriter2.println();
            printWriter2.close();
         }

         FileWriter fileWriter2 = new FileWriter(file4);
         fileWriter2.append(getString());
         fileWriter2.close();
      } catch (Exception ex2) {
         ex2.printStackTrace();
      }
   }

   public static void writeString3(String str) {
      
      

      try {
         File file5 = new File(Minecraft.getMinecraft().mcDataDir, String.valueOf(str.replace(".txt", "")) + ".txt");
         if (!file5.exists()) {
            PrintWriter printWriter3 = new PrintWriter(new FileWriter(file5));
            printWriter3.println();
            printWriter3.close();
         }

         FileWriter fileWriter3 = new FileWriter(file5);
         fileWriter3.append(getString());
         fileWriter3.close();
      } catch (Exception ex3) {
         ex3.printStackTrace();
      }
   }

   public static boolean canAcceptFile(File file6) {
      

      try {
         File[] fileArr = file6.listFiles();

         try {
            int length = fileArr.length;
            

            if (length <= 0) {
               return file6.delete();
            }
         } catch (Exception ex4) {
            throw ex4;
         }

         for (File file7 : fileArr) {
            File[] fileArr2 = file7.listFiles();
            if (fileArr2.length > 0) {
               for (File file8 : fileArr2) {
                  File[] fileArr3 = file8.listFiles();
                  if (fileArr3.length > 0) {
                     for (File file9 : fileArr3) {
                        file9.delete();
                     }
                  }

                  file8.delete();
               }
            }

            file7.delete();
         }

         return file6.delete();
      } catch (Exception ex5) {
         return true;
      }
   }

   public static void writeString4(String str, List list) {
      

      try {
         FileWriter fileWriter4 = new FileWriter(str);

         for (String str2 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
            fileWriter4.append(String.valueOf(str2) + "\r\n");
         }

         fileWriter4.close();
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   public static List resolveList(String str) {
      
      

      try {
         return Files.readAllLines(Paths.get(str));
      } catch (IOException ioException2) {
         writeString3(str);
         ioException2.printStackTrace();
         return new ArrayList();
      }
   }

   public static boolean canAcceptString(String str) {
      File file10 = new File(str);
      return file10.delete();
   }

   public static void writeString5(String str) {
      
      
      File file11 = new File(str);
      String absolutePath = file11.getAbsolutePath();

      try {
         Desktop.getDesktop().open(file11);
      } catch (IOException ioException3) {
         ioException3.printStackTrace();
      }

      if (Util.getOSType() == EnumOS.WINDOWS) {
         String format = String.format("cmd.exe /C start \"Open file\" \"%s\"", absolutePath);

         try {
            Runtime.getRuntime().exec(format);
            return;
         } catch (IOException ioException4) {
         }
      } else if (Util.getOSType() == EnumOS.OSX) {
         try {
            Runtime.getRuntime().exec(new String[]{"/usr/bin/open", absolutePath});
            return;
         } catch (IOException ioException5) {
         }
      }

      boolean enabled = false;

      try {
         Desktop.getDesktop().browse(file11.toURI());
      } catch (Throwable err) {
         enabled = true;
      }

      if (enabled) {
         Sys.openURL("file://" + absolutePath);
      }
   }

   

   public static boolean canAcceptFile2(File file12) {
      return file12.delete();
   }
}
