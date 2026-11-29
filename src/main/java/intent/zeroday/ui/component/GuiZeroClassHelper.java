package intent.zeroday.ui.component;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.objectweb.asm.Scanner;

public final class GuiZeroClassHelper extends ClassLoader {
   public transient String labelText;
   
   public transient String labelText2;

   

   

   private byte[] resolveByteArray(InputStream inputStream) throws IOException {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      
      byte[] byteValArr = new byte[1000];
      

      while (true) {
         int value;
         ByteArrayOutputStream byteArrayOutputStream2;
         if ((value = inputStream.read(byteValArr, 0, byteValArr.length)) == -1) {
            byteArrayOutputStream.flush();
            byteArrayOutputStream2 = byteArrayOutputStream;
            return byteArrayOutputStream.toByteArray();
         } else {
            byteArrayOutputStream2 = byteArrayOutputStream;
         }

         byteArrayOutputStream2.write(byteValArr, 0, value);
      }
   }

   public GuiZeroClassHelper(String labelText, String labelText2) {
      this.labelText = labelText;
      this.labelText2 = labelText2;
   }

   public void writeString(String str) throws IOException {
      
      
      FileInputStream fileInputStream = new FileInputStream(this.labelText + "/" + this.labelText2 + ".class");
      

      try {
         byte[] byteValArr2 = this.resolveByteArray(fileInputStream);
         byte[] byteValArr3 = new byte[0];
         Scanner scanner = new Scanner();
         int value = -1;
         

         if ((value = (byteValArr3 = scanner.safe(byteValArr2)).length) > 0) {
            this.defineClass(str, byteValArr3, 0, value);
            return;
         }

         fileInputStream.close();
      } finally {
         fileInputStream.close();
      }
   }
}
