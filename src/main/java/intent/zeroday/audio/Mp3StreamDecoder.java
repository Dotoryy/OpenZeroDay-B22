package intent.zeroday.audio;


public final class Mp3StreamDecoder implements Mp3DecoderErrorCodes {
   private transient Mp3Layer1Decoder mp3Layer1Decoder;
   private transient boolean active;
   private transient Mp3Equalizer mp3Equalizer = new Mp3Equalizer();
   private transient int count;
   private transient Mp3SynthesisFilter mp3SynthesisFilter;
   private transient Mp3Layer2Decoder mp3Layer2Decoder;
   private transient Mp3OutputBuffer mp3OutputBuffer;
   private transient Mp3Layer3Decoder mp3Layer3Decoder;
   private transient ChannelsHelperUtil channelsHelperUtil;
   private transient int count4;
   private transient Mp3SynthesisFilter mp3SynthesisFilter2;
   private static ChannelsHelperUtil channelsHelperUtil2 = new ChannelsHelperUtil();

   public void setMp3OutputBuffer(Mp3OutputBuffer mp3OutputBuffer) {
      this.mp3OutputBuffer = mp3OutputBuffer;
   }

   public static final ChannelsHelperUtil getChannelsHelperUtil() {
      return (ChannelsHelperUtil)channelsHelperUtil2.clone();
   }

   public Mp3StreamDecoder(ChannelsHelperUtil channelsHelperUtil3) {
      if (channelsHelperUtil3 == null) {
         channelsHelperUtil3 = channelsHelperUtil2;
      }

      this.channelsHelperUtil = channelsHelperUtil3;
      Mp3Equalizer mp3Equalizer = this.channelsHelperUtil.getMp3Equalizer();
      if (mp3Equalizer != null) {
         this.mp3Equalizer.updateMp3Equalizer(mp3Equalizer);
      }
   }

   private void updateMp3AudioDecoder(Mp3AudioDecoder mp3AudioDecoder) throws DecoderHelper {
      
      
      float amountF = 32700.0F;
      int count11 = mp3AudioDecoder.getCount11();
      int count19 = mp3AudioDecoder.getCount19();
      int count = count11 == 3 ? 1 : 2;
      if (this.mp3OutputBuffer == null) {
         this.mp3OutputBuffer = new Mp3SampleBuffer(mp3AudioDecoder.getIndex4(), count);
      }

      float[] floatValArr = this.mp3Equalizer.getAngleArray();
      this.mp3SynthesisFilter2 = new Mp3SynthesisFilter(0, amountF, floatValArr);
      if (count == 2) {
         this.mp3SynthesisFilter = new Mp3SynthesisFilter(1, amountF, floatValArr);
      }

      this.count = count;
      this.count4 = mp3AudioDecoder.getIndex4();
      this.active = true;
   }

   public Mp3OutputBuffer resolveMp3OutputBuffer(Mp3AudioDecoder mp3AudioDecoder2, Mp3BitstreamReader mp3BitstreamReader) throws DecoderHelper {
      
      
      
      
      if (!this.active) {
         this.updateMp3AudioDecoder(mp3AudioDecoder2);
      }

      int count19 = mp3AudioDecoder2.getCount19();
      this.mp3OutputBuffer.resetState3();
      Mp3FrameDecoder mp3FrameDecoder = this.resolveMp3FrameDecoder(mp3AudioDecoder2, mp3BitstreamReader, count19);
      mp3FrameDecoder.updateState();
      this.mp3OutputBuffer.updateIndex(1);
      return this.mp3OutputBuffer;
   }

   public int getCount4() {
      return this.count4;
   }

   public Mp3StreamDecoder() {
      this(null);
   }

   protected Mp3FrameDecoder resolveMp3FrameDecoder(Mp3AudioDecoder mp3AudioDecoder3, Mp3BitstreamReader mp3BitstreamReader, int value) throws DecoderHelper {
      
      
      
      
      Mp3FrameDecoder mp3FrameDecoder = null;
      
      switch (value) {
         case 1:
            Mp3Layer1Decoder mp3Layer1Decoder = this.mp3Layer1Decoder;
            Mp3Layer1Decoder mp3Layer1Decoder2;
            if (mp3Layer1Decoder == null) {
                  this.mp3Layer1Decoder = new Mp3Layer1Decoder();
                  this.mp3Layer1Decoder.handleMp3BitstreamReader(mp3BitstreamReader, mp3AudioDecoder3, this.mp3SynthesisFilter2, this.mp3SynthesisFilter, this.mp3OutputBuffer, 0);
               }

               mp3Layer1Decoder2 = this.mp3Layer1Decoder;

            mp3FrameDecoder = mp3Layer1Decoder2;
            break;
         case 2:
            Mp3Layer2Decoder mp3Layer2Decoder = this.mp3Layer2Decoder;
            Mp3Layer2Decoder mp3Layer2Decoder2;
            if (mp3Layer2Decoder == null) {
                  this.mp3Layer2Decoder = new Mp3Layer2Decoder();
                  this.mp3Layer2Decoder.handleMp3BitstreamReader(mp3BitstreamReader, mp3AudioDecoder3, this.mp3SynthesisFilter2, this.mp3SynthesisFilter, this.mp3OutputBuffer, 0);
               }

               mp3Layer2Decoder2 = this.mp3Layer2Decoder;

            mp3FrameDecoder = mp3Layer2Decoder2;
            break;
         case 3:
            Mp3Layer3Decoder mp3Layer3Decoder = this.mp3Layer3Decoder;
            Mp3Layer3Decoder mp3Layer3Decoder2;
            if (mp3Layer3Decoder == null) {
                  this.mp3Layer3Decoder = new Mp3Layer3Decoder(mp3BitstreamReader, mp3AudioDecoder3, this.mp3SynthesisFilter2, this.mp3SynthesisFilter, this.mp3OutputBuffer, 0);
               }

               mp3Layer3Decoder2 = this.mp3Layer3Decoder;

            mp3FrameDecoder = mp3Layer3Decoder2;
      }

      Mp3FrameDecoder mp3FrameDecoder2 = mp3FrameDecoder;
      Mp3FrameDecoder mp3FrameDecoder3;
      if (mp3FrameDecoder2 == null) {
            throw this.resolveDecoderHelper2(513, null);
         }

         mp3FrameDecoder3 = mp3FrameDecoder;

      return mp3FrameDecoder3;
   }

   public int getIndex() {
      return 2304;
   }

   protected DecoderHelper resolveDecoderHelper(int value) {
      
      
      return new DecoderHelper(value, null);
   }

   protected DecoderHelper resolveDecoderHelper2(int value, Throwable throwable) {
      
      
      return new DecoderHelper(value, throwable);
   }

   public int getCount() {
      return this.count;
   }

   public void updateMp3Equalizer(Mp3Equalizer mp3Equalizer) {
      
      
      if (mp3Equalizer == null) {
         mp3Equalizer = Mp3Equalizer.mp3Equalizer;
      }

      this.mp3Equalizer.updateMp3Equalizer(mp3Equalizer);
      float[] floatValArr2 = this.mp3Equalizer.getAngleArray();
      if (this.mp3SynthesisFilter2 != null) {
         this.mp3SynthesisFilter2.updateAngleArray(floatValArr2);
      }

      if (this.mp3SynthesisFilter != null) {
         this.mp3SynthesisFilter.updateAngleArray(floatValArr2);
      }
   }
}
