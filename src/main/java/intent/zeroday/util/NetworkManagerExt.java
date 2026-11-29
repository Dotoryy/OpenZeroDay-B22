package intent.zeroday.util;

import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.lang.reflect.InvocationTargetException;

public final class NetworkManagerExt {
   public static String viaDecoderText = "via-decoder";
   public static String viaEncoderText = "via-encoder";

   public static final void handleChannelHandlerContext(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
      
      ByteBuf byteBuf2 = channelHandlerContext.alloc().buffer();

      try {
         PipelineUtil.callEncode((MessageToByteEncoder)channelHandlerContext.pipeline().get("compress"), channelHandlerContext, byteBuf, byteBuf2);
         byteBuf.clear().writeBytes(byteBuf2);
      } finally {
         byteBuf2.release();
      }
   }

   public static final void handleChannelHandlerContext2(ChannelHandlerContext channelHandlerContext2, ByteBuf byteBuf3) throws InvocationTargetException {
      Object target;
      label35: {
         
         
         ChannelHandler channelHandler = channelHandlerContext2.pipeline().get("decompress");
         
         target = channelHandler;
         if (channelHandler instanceof MessageToMessageDecoder) {
               target = (ByteBuf)PipelineUtil.callDecode((MessageToMessageDecoder)channelHandler, channelHandlerContext2, byteBuf3).get(0);
               break label35;
            }

            target = (ByteBuf)PipelineUtil.callDecode((ByteToMessageDecoder)channelHandler, channelHandlerContext2, byteBuf3).get(0);

         
      }

      ByteBuf byteBuf4 = (io.netty.buffer.ByteBuf) (target);

      try {
         byteBuf3.clear().writeBytes(byteBuf4);
      } finally {
         byteBuf4.release();
      }
   }
}
