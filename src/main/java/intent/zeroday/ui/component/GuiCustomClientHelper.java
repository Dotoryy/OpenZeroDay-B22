package intent.zeroday.ui.component;

import java.io.ByteArrayInputStream;
import javazoom.jl.decoder.Bitstream;
import javazoom.jl.decoder.BitstreamException;
import javazoom.jl.decoder.Header;

public final class GuiCustomClientHelper {
   public transient byte[] byteValArray;
   
   public transient CustomWidgetBounds customWidgetBounds;
   public transient int offsetPx;
   public transient int offsetPx2;
   public transient String labelText;

   public String getString() {
      
      

      CustomWidgetBounds customWidgetBounds = this.customWidgetBounds;
      if (customWidgetBounds != null) {
         CustomWidgetBounds customWidgetBounds2 = this.customWidgetBounds;
         if (customWidgetBounds2.nameText != null) {
            return this.customWidgetBounds.nameText;
         }
      }

      return "0:00";
   }

   

   public GuiCustomClientHelper(String labelText, int offsetPx, int offsetPx2, byte[] byteValArr) {
      this.labelText = labelText;
      this.offsetPx = offsetPx;
      this.offsetPx2 = offsetPx2;
      this.byteValArray = byteValArr;
      this.customWidgetBounds = resolveCustomWidgetBounds(this);
   }

   public void updateCustomWidgetBounds(CustomWidgetBounds customWidgetBounds) {
      
      GuiCustomClientHelper guiCustomClientHelper = this;
      if (this.customWidgetBounds != null) {
            return;
         }

         guiCustomClientHelper = this;

      guiCustomClientHelper.customWidgetBounds = customWidgetBounds;
   }

   

   public static final CustomWidgetBounds resolveCustomWidgetBounds(GuiCustomClientHelper guiCustomClientHelper2) {
      Bitstream bitstream = new Bitstream(new ByteArrayInputStream(guiCustomClientHelper2.byteValArray));
      Header header = null;

      try {
         header = bitstream.readFrame();
      } catch (BitstreamException bitstreamException) {
         bitstreamException.printStackTrace();
      }

      long length = guiCustomClientHelper2.byteValArray.length;
      int value = (int)header.total_ms((int)length);
      int value2 = value / 1000 % 60;
      int value3 = value / 1000 / 60;
      return new CustomWidgetBounds(value, value2, value3, value3 + ":" + (value2 < 10 ? "0" + value2 : value2));
   }
}
