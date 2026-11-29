package intent.zeroday.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;
import net.minecraft.network.PacketBuffer;

public final class MessageDeserializer2Ext extends ByteToMessageDecoder {
   

   

   

   protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
      
      byteBuf.markReaderIndex();
      
      byte[] byteValArr = new byte[3];

      for (int idx = 0; idx < byteValArr.length; idx++) {
         if (!byteBuf.isReadable()) {
            byteBuf.resetReaderIndex();
            return;
         }

         byteValArr[idx] = byteBuf.readByte();
         if (byteValArr[idx] >= 0) {
            PacketBuffer packetBuffer = new PacketBuffer(Unpooled.wrappedBuffer(byteValArr));

            try {
               int value = packetBuffer.readVarIntFromBuffer();

               label83: {
                  try {
                     if (byteBuf.readableBytes() >= value) {
                        break label83;
                     }
                  } catch (Exception ex) {
                     throw ex;
                  }

                  byteBuf.resetReaderIndex();
                  return;
               }

               list.add(byteBuf.readBytes(value));
            } finally {
               packetBuffer.release();
            }

            return;
         }
      }

      throw new CorruptedFrameException("length wider than 21-bit");
   }
}
