package intent.zeroday.audio;

public final class Mp3SideInfo {
   public transient int count = 0;
   public transient int count2 = 0;
   public transient Mp3ChannelSideInfo[] mp3ChannelSideInfoArray = new Mp3ChannelSideInfo[2];

   public Mp3SideInfo() {
      this.mp3ChannelSideInfoArray[0] = new Mp3ChannelSideInfo();
      this.mp3ChannelSideInfoArray[1] = new Mp3ChannelSideInfo();
   }
}
