package intent.zeroday.wdl.handler;
import intent.zeroday.ui.component.GuiCustomApi;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

public final class GuiWdlBackupUtil {
   private static DateFormat yyyyDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
   private static int[] intValueArray;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static final void writeFile(File file, ZipOutputStream zipOutputStream, int value, GuiCustomApi guiCustomApi) throws IOException {
      
      
      
      
      File[] fileArr;
      int length = (fileArr = file.listFiles()).length;
      
      int value2 = 0;
      if ((value2 < length)) {
         do {
            File file2 = fileArr[value2];
            boolean file3 = file2.isFile();
            if (file3) {
                  String substring = file2.getPath().substring(value);
                  guiCustomApi.updateString(substring);
                  ZipEntry zipEntry = new ZipEntry(substring);
                  zipOutputStream.putNextEntry(zipEntry);
                  FileInputStream fileInputStream = new FileInputStream(file2);

                  try {
                     IOUtils.copy(fileInputStream, zipOutputStream);
                  } finally {
                     fileInputStream.close();
                  }

                  zipOutputStream.closeEntry();
                  value2++;
                  continue;
               }

               file3 = file2.isDirectory();

            if (file3) {
               writeFile(file2, zipOutputStream, value, guiCustomApi);
            }

            value2++;
         } while (value2 < length);
      }
   }

   private static final int resolveIndex(File file3) {
      if (!file3.isDirectory()) {
         return 0;
      }

      int value = 0;
      File[] fileArr2;
      int length = (fileArr2 = file3.listFiles()).length;

      for (int idx = 0; idx < length; idx++) {
         File file4 = fileArr2[idx];
         if (file4.isDirectory()) {
            value += resolveIndex(file4);
         } else {
            value++;
         }
      }

      return value;
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[WdlNoneType.values().length];

      try {
         intValArr[WdlNoneType.FOLDER.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[WdlNoneType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[WdlNoneType.ZIP.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   private GuiWdlBackupUtil() {
   }

   private static final void writeFile2(File file5, File file6, int value, GuiCustomApi guiCustomApi2) throws IOException {
      
      
      
      if (file5.isDirectory()) {
         if (!file6.exists()) {
            file6.mkdir();
         }

         String[] textArr;
         int length = (textArr = file5.list()).length;

         for (int idx = 0; idx < length; idx++) {
            String str = textArr[idx];
            writeFile2(new File(file5, str), new File(file6, str), value, guiCustomApi2);
         }
      } else {
         guiCustomApi2.updateString(file6.getPath().substring(value));
         FileUtils.copyFile(file5, file6, true);
      }
   }

   public static final void writeFile3(File file7, File file8, GuiCustomApi guiCustomApi3) throws IOException {
      
      
      guiCustomApi3.updateIndex(resolveIndex(file7));
      writeFile2(file7, file8, file7.getPath().length() + 1, guiCustomApi3);
   }

   public static final void writeFile4(File file9, File file10, GuiCustomApi guiCustomApi4) throws IOException {
      
      
      guiCustomApi4.updateIndex(resolveIndex(file9));
      FileOutputStream fileOutputStream = null;
      ZipOutputStream zipOutputStream2 = null;

      try {
         fileOutputStream = new FileOutputStream(file10);

         try {
            zipOutputStream2 = new ZipOutputStream(fileOutputStream);
            writeFile(file9, zipOutputStream2, file9.getPath().length() + 1, guiCustomApi4);
         } finally {
            zipOutputStream2.close();
         }
      } finally {
         fileOutputStream.close();
      }
   }

   public static final void writeFile5(File file11, String str, WdlNoneType wdlNoneType, GuiCustomApi guiCustomApi5) throws IOException {
      
      
      
      
      String str2 = str + "_" + yyyyDateFormat.format(new Date());
      
      switch (getIndexArray()[wdlNoneType.ordinal()]) {
         case 1:
            return;
         case 2:
            File file12 = new File(file11.getParentFile(), str2);
            File file13 = file12;
            File file14;
            if (file13.exists()) {
                  throw new IOException("Backup folder (" + file12 + ") already exists!");
               }

               file14 = file11;

            writeFile3(file14, file12, guiCustomApi5);
            return;
         case 3:
            File file15 = new File(file11.getParentFile(), str2 + ".zip");
            File file16 = file15;
            File file17;
            if (file16.exists()) {
                  throw new IOException("Backup file (" + file15 + ") already exists!");
               }

               file17 = file11;

            writeFile4(file17, file15, guiCustomApi5);
            return;
      }
   }
}
