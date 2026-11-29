package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class NettyEncryptionTranslator
{
    private final Cipher cipher;
    private byte[] byteValArray = new byte[0];
    private byte[] byteValArray2 = new byte[0];

    protected NettyEncryptionTranslator(Cipher cipherIn)
    {
        this.cipher = cipherIn;
    }

    private byte[] computeByteArrayFromByteBuf(ByteBuf buf)
    {
        int i = buf.readableBytes();

        if (this.byteValArray.length < i)
        {
            this.byteValArray = new byte[i];
        }

        buf.readBytes((byte[])this.byteValArray, 0, i);
        return this.byteValArray;
    }

    protected ByteBuf decipher(ChannelHandlerContext ctx, ByteBuf buffer) throws ShortBufferException
    {
        int i = buffer.readableBytes();
        byte[] abyte = this.computeByteArrayFromByteBuf(buffer);
        ByteBuf bytebuf = ctx.alloc().heapBuffer(this.cipher.getOutputSize(i));
        bytebuf.writerIndex(this.cipher.update(abyte, 0, i, bytebuf.array(), bytebuf.arrayOffset()));
        return bytebuf;
    }

    protected void cipher(ByteBuf in, ByteBuf out) throws ShortBufferException
    {
        int i = in.readableBytes();
        byte[] abyte = this.computeByteArrayFromByteBuf(in);
        int j = this.cipher.getOutputSize(i);

        if (this.byteValArray2.length < j)
        {
            this.byteValArray2 = new byte[j];
        }

        out.writeBytes((byte[])this.byteValArray2, 0, this.cipher.update(abyte, 0, i, this.byteValArray2));
    }
}
