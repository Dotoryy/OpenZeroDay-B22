package intent.zeroday.util;

import java.io.File;

public final class CouldnHelperUtil {
   private transient boolean active = false;
   private transient String nameText;
   private transient String nameText2;
   private transient String nameText3;

   public CouldnHelperUtil(String nameText, String str, String nameText3) {
      this.nameText = nameText;
      this.nameText2 = str.trim();
      this.nameText3 = nameText3;
   }

   public boolean canAcceptAssetTaskCallback(IAssetTaskCallback assetTaskCallback) {
      
      
      
      
      String str = "";
      
      if (this.active) {
         str = str + ".gz";
      }

      File file = new File(HttpUtilsExt.absolutePath, this.nameText);
      File file2 = file.getParentFile();
      boolean enabled = file2.exists();
      if (!enabled && !file2.mkdirs()) {
            MCEFUtil.processString2(
               "Couldn't create directory %s... ignoring this error, but this might cause some issues later...", file2.getAbsolutePath()
            );
         }

         enabled = FontRendererExt.canAcceptString2("1.11/" + this.nameText3 + '/' + this.nameText + str, file, this.active, assetTaskCallback);

      return enabled;
   }

   public boolean canAcceptAssetTaskCallback2(IAssetTaskCallback assetTaskCallback) {
      
      
      
      FontRendererExt.transformAssetTaskCallback(assetTaskCallback).updateString("Extracting " + this.nameText);
      return FontRendererExt.canAcceptFile(new File(HttpUtilsExt.absolutePath, this.nameText), new File(HttpUtilsExt.absolutePath));
   }

   public static final File resolveFile(String str) {
      return new File(HttpUtilsExt.absolutePath, str);
   }

   public void updateState() {
      this.active = true;
      this.nameText = this.nameText.substring(0, this.nameText.length() - 3);
   }

   public boolean isActive() {
      
      
      
      
      File file3 = new File(HttpUtilsExt.absolutePath, this.nameText);
      File file4 = file3;
         if (!file4.exists()) {
            return false;
         } else {
            String str = FontRendererExt.resolveString(file3);
            String str2 = str;
            if (str2 == null) {
               MCEFUtil.processString2("Couldn't hash file %s; assuming it doesn't exist.", file3.getAbsolutePath());
               return false;
            } else {
               return str.equalsIgnoreCase(this.nameText2);
            }
         }
   }

   public String getNameText() {
      return this.nameText;
   }
}
