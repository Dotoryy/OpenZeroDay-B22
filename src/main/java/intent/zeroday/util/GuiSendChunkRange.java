package intent.zeroday.util;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;

public final class GuiSendChunkRange {
   public transient int offsetPx;
   public transient int offsetPx2;
   public transient int offsetPx3;
   public transient String labelText;
   public transient int offsetPx4;

   public GuiSendChunkRange(String labelText, int offsetPx, int offsetPx2, int offsetPx3, int offsetPx4) {
      
      this.labelText = labelText;
         if (offsetPx > offsetPx3) {
            this.offsetPx3 = offsetPx3;
            this.offsetPx = offsetPx;
         } else {
            this.offsetPx3 = offsetPx;
            this.offsetPx = offsetPx3;
         }

         if (offsetPx2 > offsetPx4) {
            this.offsetPx4 = offsetPx4;
            this.offsetPx2 = offsetPx2;
         } else {
            this.offsetPx4 = offsetPx2;
            this.offsetPx2 = offsetPx4;
         }
   }

   public static final GuiSendChunkRange resolveGuiSendChunkRange(ByteArrayDataInput byteArrayDataInput) {
      String readUTF = byteArrayDataInput.readUTF();
      int value = byteArrayDataInput.readInt();
      int value2 = byteArrayDataInput.readInt();
      int value3 = byteArrayDataInput.readInt();
      int value4 = byteArrayDataInput.readInt();
      return new GuiSendChunkRange(readUTF, value, value2, value3, value4);
   }

   public void updateByteArrayDataOutput(ByteArrayDataOutput byteArrayDataOutput) {
      byteArrayDataOutput.writeUTF(this.labelText);
      byteArrayDataOutput.writeInt(this.offsetPx3);
      byteArrayDataOutput.writeInt(this.offsetPx4);
      byteArrayDataOutput.writeInt(this.offsetPx);
      byteArrayDataOutput.writeInt(this.offsetPx2);
   }

   @Override
   public String toString() {
      return "ChunkRange [tag="
         + this.labelText
         + ", x1="
         + this.offsetPx3
         + ", z1="
         + this.offsetPx4
         + ", x2="
         + this.offsetPx
         + ", z2="
         + this.offsetPx2
         + "]";
   }
}
