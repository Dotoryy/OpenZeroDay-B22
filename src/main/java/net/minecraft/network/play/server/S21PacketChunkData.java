package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public class S21PacketChunkData implements Packet<INetHandlerPlayClient>
{
    public int chunkX;
    public int chunkZ;
    public S21PacketChunkData.Extracted extractedData;
    public boolean enabledFlag;

    public S21PacketChunkData()
    {
    }

    public S21PacketChunkData(Chunk chunkIn, boolean enabledFlag, int value)
    {
        this.chunkX = chunkIn.xPosition;
        this.chunkZ = chunkIn.zPosition;
        this.enabledFlag = enabledFlag;
        this.extractedData = getExtractedData(chunkIn, enabledFlag, !chunkIn.getWorld().provider.getHasNoSky(), value);
    }

    public void readPacketData(PacketBuffer buf) throws IOException
    {
        this.chunkX = buf.readInt();
        this.chunkZ = buf.readInt();
        this.enabledFlag = buf.readBoolean();
        this.extractedData = new S21PacketChunkData.Extracted();
        this.extractedData.dataSize = buf.readShort();
        this.extractedData.data = buf.readByteArray();
    }

    public void writePacketData(PacketBuffer buf) throws IOException
    {
        buf.writeInt(this.chunkX);
        buf.writeInt(this.chunkZ);
        buf.writeBoolean(this.enabledFlag);
        buf.writeShort((short)(this.extractedData.dataSize & 65535));
        buf.writeByteArray(this.extractedData.data);
    }

    public void processPacket(INetHandlerPlayClient handler)
    {
        handler.handleChunkData(this);
    }

    public byte[] getExtractedDataBytes()
    {
        return this.extractedData.data;
    }

    protected static int computeIntFromInt(int value, boolean enabled, boolean enabled2)
    {
        int i = value * 2 * 16 * 16 * 16;
        int j = value * 16 * 16 * 16 / 2;
        int k = enabled ? value * 16 * 16 * 16 / 2 : 0;
        int l = enabled2 ? 256 : 0;
        return i + j + k + l;
    }

    public static S21PacketChunkData.Extracted getExtractedData(Chunk chunk, boolean enabled, boolean enabled2, int value)
    {
        ExtendedBlockStorage[] aextendedblockstorage = chunk.getBlockStorageArray();
        S21PacketChunkData.Extracted s21packetchunkdata$extracted = new S21PacketChunkData.Extracted();
        List<ExtendedBlockStorage> list = Lists.<ExtendedBlockStorage>newArrayList();

        for (int i = 0; i < aextendedblockstorage.length; ++i)
        {
            ExtendedBlockStorage extendedblockstorage = aextendedblockstorage[i];

            if (extendedblockstorage != null && (!enabled || !extendedblockstorage.isEmpty()) && (value & 1 << i) != 0)
            {
                s21packetchunkdata$extracted.dataSize |= 1 << i;
                list.add(extendedblockstorage);
            }
        }

        s21packetchunkdata$extracted.data = new byte[computeIntFromInt(Integer.bitCount(s21packetchunkdata$extracted.dataSize), enabled2, enabled)];
        int j = 0;

        for (ExtendedBlockStorage extendedblockstorage1 : list)
        {
            char[] achar = extendedblockstorage1.getData();

            for (char c0 : achar)
            {
                s21packetchunkdata$extracted.data[j++] = (byte)(c0 & 255);
                s21packetchunkdata$extracted.data[j++] = (byte)(c0 >> 8 & 255);
            }
        }

        for (ExtendedBlockStorage extendedblockstorage2 : list)
        {
            j = computeIntFromByteArray(extendedblockstorage2.getBlocklightArray().getData(), s21packetchunkdata$extracted.data, j);
        }

        if (enabled2)
        {
            for (ExtendedBlockStorage extendedblockstorage3 : list)
            {
                j = computeIntFromByteArray(extendedblockstorage3.getSkylightArray().getData(), s21packetchunkdata$extracted.data, j);
            }
        }

        if (enabled)
        {
            computeIntFromByteArray(chunk.getBiomeArray(), s21packetchunkdata$extracted.data, j);
        }

        return s21packetchunkdata$extracted;
    }

    private static int computeIntFromByteArray(byte[] byteDataArray, byte[] byteDataArray2, int value)
    {
        System.arraycopy(byteDataArray, 0, byteDataArray2, value, byteDataArray.length);
        return value + byteDataArray.length;
    }

    public int getChunkX()
    {
        return this.chunkX;
    }

    public int getChunkZ()
    {
        return this.chunkZ;
    }

    public int getExtractedSize()
    {
        return this.extractedData.dataSize;
    }

    public boolean isEnabledFlag()
    {
        return this.enabledFlag;
    }

    public static class Extracted
    {
        public byte[] data;
        public int dataSize;
    }
}
