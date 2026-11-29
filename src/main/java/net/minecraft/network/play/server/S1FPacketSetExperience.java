package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1FPacketSetExperience implements Packet<INetHandlerPlayClient>
{
    public float floatValue;
    public int totalExperience;
    public int level;

    public S1FPacketSetExperience()
    {
    }

    public S1FPacketSetExperience(float floatValue, int totalExperienceIn, int levelIn)
    {
        this.floatValue = floatValue;
        this.totalExperience = totalExperienceIn;
        this.level = levelIn;
    }

    public void readPacketData(PacketBuffer buf) throws IOException
    {
        this.floatValue = buf.readFloat();
        this.level = buf.readVarIntFromBuffer();
        this.totalExperience = buf.readVarIntFromBuffer();
    }

    public void writePacketData(PacketBuffer buf) throws IOException
    {
        buf.writeFloat(this.floatValue);
        buf.writeVarIntToBuffer(this.level);
        buf.writeVarIntToBuffer(this.totalExperience);
    }

    public void processPacket(INetHandlerPlayClient handler)
    {
        handler.handleSetExperience(this);
    }

    public float getFloatValue()
    {
        return this.floatValue;
    }

    public int getTotalExperience()
    {
        return this.totalExperience;
    }

    public int getLevel()
    {
        return this.level;
    }
}
