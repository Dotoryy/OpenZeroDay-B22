package viamcp;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import intent.zeroday.util.NetworkManagerExt;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

@Sharable
public final class MCPEncodeHandler extends MessageToMessageEncoder {
   private transient UserConnection userConnection;
   private transient boolean enabledFlag;

   protected void encode(ChannelHandlerContext channelHandlerContext, Object target, List list) throws Exception {
      
      this.handleChannelHandlerContext(channelHandlerContext, (ByteBuf)target, list);
   }

   public MCPEncodeHandler(UserConnection userConnection2) {
      this.userConnection = userConnection2;
   }

   public void exceptionCaught(ChannelHandlerContext channelHandlerContext2, Throwable throwable) throws Exception {
      if (!PipelineUtil.containsCause(throwable, CancelCodecException.class)) {
         super.exceptionCaught(channelHandlerContext2, throwable);
      }
   }

   protected void handleChannelHandlerContext(ChannelHandlerContext channelHandlerContext3, ByteBuf byteBuf, List list2) throws Exception {
      
      
      
      if (!this.userConnection.checkOutgoingPacket()) {
         throw CancelEncoderException.generate(null);
      }

      if (!this.userConnection.shouldTransformPacket()) {
         list2.add(byteBuf.retain());
      } else {
         ByteBuf byteBuf2 = channelHandlerContext3.alloc().buffer().writeBytes(byteBuf);

         try {
            boolean enabled = this.canAcceptChannelHandlerContext(channelHandlerContext3, byteBuf2);

            try {
               this.userConnection.transformOutgoing(byteBuf2, (java.util.function.Function<java.lang.Throwable, java.lang.Exception>) CancelEncoderException::generate);
               if (enabled) {
                  NetworkManagerExt.handleChannelHandlerContext(channelHandlerContext3, byteBuf2);
               }
            } catch (Exception ex) {
               throw ex;
            }

            list2.add(byteBuf2.retain());
         } finally {
            byteBuf2.release();
         }
      }
   }

   private boolean canAcceptChannelHandlerContext(ChannelHandlerContext channelHandlerContext4, ByteBuf byteBuf3) throws InvocationTargetException {
      
      
      
      byte byteData = ((byte) ((this.enabledFlag) ? 1 : 0));
      int value;
      if (byteData != 0) {
            return false;
         }

         value = channelHandlerContext4.pipeline().names().indexOf("compress");

      int value2 = value;
      byte byteData2 = -1;
      int value3 = value2;
      int value4;
      if (value3 == byteData2) {
            return false;
         }

         this.enabledFlag = true;
         value = value2;
         value4 = channelHandlerContext4.pipeline().names().indexOf("via-encoder");

      if (value > value4) {
         NetworkManagerExt.handleChannelHandlerContext2(channelHandlerContext4, byteBuf3);
         ChannelHandler channelHandler = channelHandlerContext4.pipeline().get("via-encoder");
         ChannelHandler channelHandler2 = channelHandlerContext4.pipeline().get("via-decoder");
         channelHandlerContext4.pipeline().remove(channelHandler);
         channelHandlerContext4.pipeline().remove(channelHandler2);
         channelHandlerContext4.pipeline().addAfter("compress", "via-encoder", channelHandler);
         channelHandlerContext4.pipeline().addAfter("decompress", "via-decoder", channelHandler2);
         return true;
      } else {
         return false;
      }
   }
}
