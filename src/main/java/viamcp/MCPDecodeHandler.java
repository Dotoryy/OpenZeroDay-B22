package viamcp;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import intent.zeroday.util.NetworkManagerExt;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

@Sharable
public final class MCPDecodeHandler extends MessageToMessageDecoder {
   private transient boolean enabledFlag;
   private transient boolean enabledFlag2;
   private transient UserConnection userConnection;

   protected void decode(ChannelHandlerContext channelHandlerContext, Object target, List list) throws Exception {
      
      this.handleChannelHandlerContext(channelHandlerContext, (ByteBuf)target, list);
   }

   private boolean canAcceptChannelHandlerContext(ChannelHandlerContext channelHandlerContext2, ByteBuf byteBuf) throws InvocationTargetException {
      
      
      
      byte byteData = ((byte) ((this.enabledFlag2) ? 1 : 0));
      int value;
      if (byteData != 0) {
            return false;
         }

         value = channelHandlerContext2.pipeline().names().indexOf("decompress");

      int value2 = value;
      byte byteData2 = -1;
      int value3 = value2;
      int value4;
      if (value3 == byteData2) {
            return false;
         }

         this.enabledFlag2 = true;
         value = value2;
         value4 = channelHandlerContext2.pipeline().names().indexOf("via-decoder");

      if (value > value4) {
         NetworkManagerExt.handleChannelHandlerContext2(channelHandlerContext2, byteBuf);
         ChannelHandler channelHandler = channelHandlerContext2.pipeline().get("via-encoder");
         ChannelHandler channelHandler2 = channelHandlerContext2.pipeline().get("via-decoder");
         channelHandlerContext2.pipeline().remove(channelHandler);
         channelHandlerContext2.pipeline().remove(channelHandler2);
         channelHandlerContext2.pipeline().addAfter("compress", "via-encoder", channelHandler);
         channelHandlerContext2.pipeline().addAfter("decompress", "via-decoder", channelHandler2);
         return true;
      } else {
         return false;
      }
   }

   public void exceptionCaught(ChannelHandlerContext channelHandlerContext3, Throwable throwable) throws Exception {
      if (!PipelineUtil.containsCause(throwable, CancelCodecException.class)) {
         super.exceptionCaught(channelHandlerContext3, throwable);
      }
   }

   public UserConnection getUserConnection() {
      return this.userConnection;
   }

   public MCPDecodeHandler(UserConnection userConnection2) {
      this.userConnection = userConnection2;
   }

   protected void handleChannelHandlerContext(ChannelHandlerContext channelHandlerContext4, ByteBuf byteBuf2, List list2) throws Exception {
      
      
      
      if (this.enabledFlag) {
         this.enabledFlag = false;
         list2.add(byteBuf2.retain());
      } else {
         if (!this.userConnection.checkIncomingPacket()) {
            throw CancelDecoderException.generate(null);
         }

         if (!this.userConnection.shouldTransformPacket()) {
            list2.add(byteBuf2.retain());
         } else {
            ByteBuf byteBuf3 = channelHandlerContext4.alloc().buffer().writeBytes(byteBuf2);

            try {
               boolean enabled = this.canAcceptChannelHandlerContext(channelHandlerContext4, byteBuf3);

               try {
                  this.userConnection.transformIncoming(byteBuf3, (java.util.function.Function<java.lang.Throwable, java.lang.Exception>) CancelDecoderException::generate);
                  if (enabled) {
                     NetworkManagerExt.handleChannelHandlerContext(channelHandlerContext4, byteBuf3);
                     this.enabledFlag = true;
                  }
               } catch (Exception ex) {
                  throw ex;
               }

               list2.add(byteBuf3.retain());
            } finally {
               byteBuf3.release();
            }
         }
      }
   }
}
