package intent.zeroday.wdl;

import intent.zeroday.wdl.handler.GuiWdlApi;
import intent.zeroday.wdl.handler.GuiWdlApiEntry;
import intent.zeroday.wdl.WDLManager;
import java.io.File;
import java.lang.annotation.Annotation;

public final class WDLModInfo<T extends GuiWdlApi> {
   public transient String nameText;
   public transient String nameText2;
   public transient T guiWdlApi;

   public String getString() {
      
      
      
      
      
      StringBuilder builder = new StringBuilder();
      builder.append("Id: ").append(this.nameText).append('\n');
      builder.append("Version: ").append(this.nameText2).append('\n');
      if (this.guiWdlApi instanceof GuiWdlApiEntry) {
         GuiWdlApiEntry guiWdlApiEntry = (GuiWdlApiEntry)this.guiWdlApi;
         String str = guiWdlApiEntry.getString2();
         String str2 = guiWdlApiEntry.getString4();
         String[] textArr = guiWdlApiEntry.getStringArray();
         String str3 = guiWdlApiEntry.getString();
         String str4 = guiWdlApiEntry.getString3();
         if (str != null && !str.isEmpty()) {
            builder.append("Display name: ").append(str).append('\n');
         }

         if (str2 != null && !str2.isEmpty()) {
            builder.append("Main author: ").append(str2).append('\n');
         }

         if (textArr != null && textArr.length > 0) {
            builder.append("Authors: ");

            for (int idx = 0; idx < textArr.length; idx++) {
               if (!textArr[idx].equals(str2)) {
                  if (idx <= textArr.length - 2) {
                     builder.append(", ");
                  } else if (idx == textArr.length - 1) {
                     builder.append(", and ");
                  } else {
                     builder.append('\n');
                  }
               }
            }
         }

         if (str3 != null && !str3.isEmpty()) {
            builder.append("URL: ").append(str3).append('\n');
         }

         if (str4 != null && !str4.isEmpty()) {
            builder.append("Description: \n").append(str4).append('\n');
         }
      }

      builder.append("Main class: ").append(this.guiWdlApi.getClass().getName()).append('\n');
      builder.append("Containing file: ");

      try {
         String path = new File(this.guiWdlApi.getClass().getProtectionDomain().getCodeSource().getLocation().toURI()).getPath();
         
         
         String property = System.getProperty("user.name");
         path = path.replace(property, "<USERNAME>");
         builder.append(path);
      } catch (Exception ex) {
         builder.append("Unknown (").append(ex.toString()).append(')');
      }

      builder.append('\n');
      Class[] classValArr = this.guiWdlApi.getClass().getInterfaces();
      builder.append("Implemented interfaces (").append(classValArr.length).append(")\n");

      for (int idx2 = 0; idx2 < classValArr.length; idx2++) {
         builder.append(idx2).append(": ").append(classValArr[idx2].getName()).append('\n');
      }

      builder.append("Superclass: ").append(this.guiWdlApi.getClass().getSuperclass().getName()).append('\n');
      ClassLoader classLoader = this.guiWdlApi.getClass().getClassLoader();
      builder.append("Classloader: ").append(classLoader);
      if (classLoader != null) {
         builder.append(" (").append(classLoader.getClass().getName()).append(')');
      }

      builder.append('\n');
      Annotation[] annotationArr = this.guiWdlApi.getClass().getAnnotations();
      builder.append("Annotations (").append(annotationArr.length).append(")\n");

      for (int idx3 = 0; idx3 < annotationArr.length; idx3++) {
         builder.append(idx3).append(": ").append(annotationArr[idx3].toString()).append(" (").append(annotationArr[idx3].annotationType().getName()).append(")\n");
      }

      return builder.toString();
   }

   public WDLModInfo(String str, String str2, GuiWdlApi guiWdlApi2, WDLModInfo wdlModInfo) {
      this(str, str2, (T)guiWdlApi2);
   }

   public boolean isActive() {
      
      return WDLManager.properties4.getProperty("Extensions." + this.nameText + ".enabled", "true").equals("true");
   }

   public void updateState() {
      
      
      
      this.updateFlag(!this.isActive());
   }

   private WDLModInfo(String nameText, String nameText2, T t) {
      this.nameText = nameText;
      this.nameText2 = nameText2;
      this.guiWdlApi = (T)t;
   }

   public void updateFlag(boolean enabled) {
      
      
      WDLManager.properties4.setProperty("Extensions." + this.nameText + ".enabled", Boolean.toString(enabled));
      WDLManager.syncStorage3();
   }

   public String getString2() {
      
      
      if (this.guiWdlApi instanceof GuiWdlApiEntry) {
         String str = ((GuiWdlApiEntry)this.guiWdlApi).getString2();
         if (str != null && !str.isEmpty()) {
            return str;
         }
      }

      return this.nameText;
   }

   @Override
   public String toString() {
      return this.nameText + "v" + this.nameText2 + " (" + this.guiWdlApi.toString() + "/" + this.guiWdlApi.getClass().getName() + ")";
   }
}
