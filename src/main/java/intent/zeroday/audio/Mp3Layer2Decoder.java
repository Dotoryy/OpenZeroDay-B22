package intent.zeroday.audio;
import intent.zeroday.util.GuiShadersWidget;
import intent.zeroday.util.GuiShadersWidgetHelper;


import intent.zeroday.audio.Mp3LayerIIDecoder;

public final class Mp3Layer2Decoder extends Mp3Layer1Decoder implements Mp3FrameDecoder {
   @Override
   protected void updateState2() {
      
      if (this.mp3AudioDecoder2 == 3) {
         for (int idx = 0; idx < this.mp3AudioDecoder3; idx++) {
            this.mp3AudioDecoderHelperArray[idx] = new Mp3LayerIIDecoder(idx);
         }
      } else if (this.mp3AudioDecoder2 == 1) {
         int value;
         for (value = 0; value < this.mp3AudioDecoder.getCount7(); value++) {
            this.mp3AudioDecoderHelperArray[value] = new GuiShadersWidgetHelper(value);
         }

         while (value < this.mp3AudioDecoder3) {
            this.mp3AudioDecoderHelperArray[value] = new GuiShadersWidget(value);
            value++;
         }
      } else {
         for (int idx2 = 0; idx2 < this.mp3AudioDecoder3; idx2++) {
            this.mp3AudioDecoderHelperArray[idx2] = new GuiShadersWidgetHelper(idx2);
         }
      }
   }

   @Override
   protected void updateState3() {
      for (int idx = 0; idx < this.mp3AudioDecoder3; idx++) {
         ((Mp3LayerIIDecoder)this.mp3AudioDecoderHelperArray[idx]).handleMp3BitstreamReader3(this.mp3BitstreamReader, this.mp3Crc16);
      }
   }
}
