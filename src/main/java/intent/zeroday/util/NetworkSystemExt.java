package intent.zeroday.util;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;

public final class NetworkSystemExt {
   public static final ChannelPipeline transformChannelPipeline(ChannelPipeline channelPipeline, String str, String str2, ChannelHandler channelHandler) {
      
      
      String str3 = str;
      switch (str.hashCode()) {
         case -1607367396:
            if (str3.equals("encoder") && channelPipeline.get("via-encoder") != null) {
               str = "via-encoder";
            }
            break;
         case 1542433860:
            if (str3.equals("decoder") && channelPipeline.get("via-decoder") != null) {
               str = "via-decoder";
            }
      }

      return channelPipeline.addBefore(str, str2, channelHandler);
   }
}
