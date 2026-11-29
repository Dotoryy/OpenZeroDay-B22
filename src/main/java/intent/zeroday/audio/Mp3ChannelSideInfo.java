package intent.zeroday.audio;

public final class Mp3ChannelSideInfo {
   public transient int[] intValueArray = new int[4];
   public transient Mp3GranuleInfo[] mp3GranuleInfoArray = new Mp3GranuleInfo[2];

   public Mp3ChannelSideInfo() {
      this.mp3GranuleInfoArray[0] = new Mp3GranuleInfo();
      this.mp3GranuleInfoArray[1] = new Mp3GranuleInfo();
   }
}
