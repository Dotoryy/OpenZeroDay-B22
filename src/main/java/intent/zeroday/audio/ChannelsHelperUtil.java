package intent.zeroday.audio;

import java.util.HashMap;
import java.util.Map;

public final class ChannelsHelperUtil implements Cloneable {
   
   
   private transient ChannelsHelper channelsHelper = ChannelsHelper.channelsHelper;
   private transient Mp3Equalizer mp3Equalizer = new Mp3Equalizer();
   

   

   

   public ChannelsHelper getChannelsHelper() {
      return this.channelsHelper;
   }

   public void updateChannelsHelper(ChannelsHelper channelsHelper2) {
      
      if (channelsHelper2 == null) {
         throw new NullPointerException("out");
      }

      this.channelsHelper = channelsHelper2;
   }

   public Mp3Equalizer getMp3Equalizer() {
      return this.mp3Equalizer;
   }

   

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException cloneNotSupportedException) {
         throw new InternalError(this + ": " + cloneNotSupportedException);
      }
   }
}
