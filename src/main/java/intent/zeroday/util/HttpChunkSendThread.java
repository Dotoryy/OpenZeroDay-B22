package intent.zeroday.util;

public final class HttpChunkSendThread extends Thread {
   private transient String nameText;
   private transient int count;
   private transient byte[][] byteValArray;
   public transient HttpPipelineReceiverExt httpPipelineReceiverExt;

   public HttpChunkSendThread(HttpPipelineReceiverExt httpPipelineReceiverExt2, String str, String nameText, byte[][] byteValArr, int count) {
      super(str);
      this.httpPipelineReceiverExt = httpPipelineReceiverExt2;
      this.nameText = nameText;
      this.byteValArray = byteValArr;
      this.count = count;
      
   }

   @Override
   public void run() {
      
      HttpPipelineReceiverExt.resolveScanner4(this.httpPipelineReceiverExt, this.nameText, this.byteValArray, this.count);
   }
}
