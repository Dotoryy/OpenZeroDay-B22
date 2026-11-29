package intent.zeroday.util;

import intent.zeroday.module.impl.player.Zero;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.TargetDataLine;

public final class ThreadAudioFormat extends Thread {
   private transient AudioFormat audioFormat;
   public transient HttpPipelineReceiverExt httpPipelineReceiverExt;
   private transient String nameText;
   private transient TargetDataLine targetDataLine;

   @Override
   public void run() {
      
      if (Zero.hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt) {
         HttpPipelineReceiverExt.handleHttpPipelineReceiverExt(this.httpPipelineReceiverExt, this.nameText, this.targetDataLine, (int)this.audioFormat.getSampleRate());
      }
   }

   public ThreadAudioFormat(HttpPipelineReceiverExt httpPipelineReceiverExt2, String str, String nameText, TargetDataLine targetDataLine2, AudioFormat audioFormat2) {
      super(str);
      this.httpPipelineReceiverExt = httpPipelineReceiverExt2;
      this.nameText = nameText;
      this.targetDataLine = targetDataLine2;
      this.audioFormat = audioFormat2;
      
   }
}
