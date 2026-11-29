package intent.zeroday.browser;
import intent.zeroday.util.FontRendererExt;
import intent.zeroday.util.HttpUtilsExt;
import intent.zeroday.util.MCEFUtil;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

public final class CefBrowserUtil {
   public static final boolean canAcceptFile(File file) {
      

      try {
         try {
            if (Runtime.getRuntime().exec(new String[]{"chmod", "+x", file.getAbsolutePath()}).waitFor() == 0) {
               return true;
            }
         } catch (RuntimeException runtimeException) { throw runtimeException; }

         return false;
      } catch (IOException | InterruptedException ex) {
         return false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void renderOverlay() throws Throwable {
      
      
      
      
      
      String[] textArr = getStringArray();
      BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(getFile()));
      
      bufferedWriter.write("#!/bin/sh\n");
      bufferedWriter.write("MCEF_ROOT=\"" + HttpUtilsExt.absolutePath + "\"\n");
      bufferedWriter.write("JAVA_ROOT=\"" + System.getProperty("java.home") + "/bin\"\n\n");
      String[] textArr2 = textArr;
      int length = textArr.length;
      int value = 0;
      

      while (true) {
         String[] textArr3;
         if (value >= length) {
            bufferedWriter.write("\n\n");
            textArr3 = textArr2 = textArr;
            length = textArr.length;

               for (int idx = 0; idx < length; idx++) {
                  String str = textArr2[idx];
                  bufferedWriter.write("ln -s \"$MCEF_ROOT/" + str + "\" \"$JAVA_ROOT/" + str + "\"\n");
               }

               bufferedWriter.write("\n\n");
               FontRendererExt.updateObject(bufferedWriter);
               return;
         } else {
            textArr3 = textArr2;
         }

         String str2 = textArr3[value];
         bufferedWriter.write("rm -f \"$JAVA_ROOT/" + str2 + "\"\n");
         value++;
      }
   }

   private static final String transformString(String str) {
      
      
      String[] textArr4 = getStringArray2();
      String[] textArr5 = textArr4;
      int length = textArr4.length;

      for (int idx = 0; idx < length; idx++) {
         String str2 = textArr5[idx];
         File file2 = new File(str2, str);
         if (file2.exists()) {
            return file2.getAbsolutePath();
         }
      }

      return null;
   }

   private static final boolean isActive() {
      
      
      File file3 = new File(System.getProperty("java.home"), "bin");
      String[] textArr6 = getStringArray();
      String[] textArr7 = textArr6;
      int length = textArr6.length;

      for (int idx = 0; idx < length; idx++) {
         String str = textArr7[idx];
         if (!new File(file3, str).exists()) {
            return false;
         }
      }

      return true;
   }

   private static final String getString() {
      
      
      String transformString2 = transformString("gksudo");
      return transformString2 == null ? transformString("gksu") : transformString2;
   }

   public static final boolean isActive2() {
      
      
      
      
      
      
      String str = getString();
      if (str == null) {
         return false;
      }

      try {
         if (!canAcceptFile(getFile())) {
            MCEFUtil.handleString("chmod failed!");
            return false;
         }

         if (Runtime.getRuntime().exec(new String[]{str, getFile().getAbsolutePath()}).waitFor() != 0) {
            MCEFUtil.handleString("gksudo failed!");
            return false;
         }

         for (int idx = 0; idx < 6; idx++) {
            try {
               if (isActive()) {
                  break;
               }
            } catch (Throwable err) {
               throw err;
            }

            try {
               Thread.sleep(1000L);
            } catch (Throwable err2) {
            }
         }

         return true;
      } catch (IOException | InterruptedException ex2) {
         ex2.printStackTrace();
         return false;
      }
   }

   private static final String[] getStringArray() {
      
      return new String[]{"icudtl.dat", "natives_blob.bin", "snapshot_blob.bin", "v8_context_snapshot.bin"};
   }

   private static final String[] getStringArray2() {
      
      return new String[]{"/bin", "/usr/bin", "/usr/sbin", "/usr/local/bin", "/usr/local/sbin"};
   }

   public static final boolean canAcceptFileArray(File[] fileArr) {
      
      
      
      
      
      
      
      
      File[] fileArr2 = fileArr;
      int length = fileArr.length;

      for (int idx = 0; idx < length; idx++) {
         File file4 = fileArr2[idx];
         if (file4.exists() && !canAcceptFile(file4)) {
            MCEFUtil.processString2("Couldn't give execution access to %s", file4.getAbsolutePath());
         }
      }

      if (isActive()) {
         return true;
      }

      try {
         renderOverlay();
      } catch (Throwable err3) {
         
         
         MCEFUtil.handleString("Could not apply linux patch:");
         err3.printStackTrace();
         return false;
      }

      int value = JOptionPane.showConfirmDialog(
         null,
         "An existing bug in JCEF requires some files to be copied\ninto the Java home directory in order to make MCEF working.\nThis operations requires root privileges.\nDo you want MCEF to try to do it automatically?",
         "MCEF Linux",
         0
      );
      if (value != 0) {
         JOptionPane.showMessageDialog(
            null, "MCEF will enter virtual mode.\nA script containing the patch was generated here:\n" + getFile().getAbsolutePath(), "MCEF Linux", 1
         );
         return false;
      } else {
         return isActive2();
      }
   }

   public static final File getFile() {
      
      return new File(HttpUtilsExt.absolutePath, "mcefLinuxPatch.sh");
   }
}
