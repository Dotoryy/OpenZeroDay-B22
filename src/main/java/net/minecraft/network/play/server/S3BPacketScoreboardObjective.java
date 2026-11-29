package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;

public class S3BPacketScoreboardObjective implements Packet<INetHandlerPlayClient>
{
    public String objectiveName;
    public String objectiveValue;
    public IScoreObjectiveCriteria.EnumRenderType type;
    public int intValue;

    public S3BPacketScoreboardObjective()
    {
    }

    public S3BPacketScoreboardObjective(ScoreObjective scoreObjective, int intValue)
    {
        this.objectiveName = scoreObjective.getName();
        this.objectiveValue = scoreObjective.getDisplayName();
        this.type = scoreObjective.getCriteria().getRenderType();
        this.intValue = intValue;
    }

    public void readPacketData(PacketBuffer buf) throws IOException
    {
        this.objectiveName = buf.readStringFromBuffer(16);
        this.intValue = buf.readByte();

        if (this.intValue == 0 || this.intValue == 2)
        {
            this.objectiveValue = buf.readStringFromBuffer(32);
            this.type = IScoreObjectiveCriteria.EnumRenderType.computeIScoreObjectiveCriteriaEnumRenderTypeFromString(buf.readStringFromBuffer(16));
        }
    }

    public void writePacketData(PacketBuffer buf) throws IOException
    {
        buf.writeString(this.objectiveName);
        buf.writeByte(this.intValue);

        if (this.intValue == 0 || this.intValue == 2)
        {
            buf.writeString(this.objectiveValue);
            buf.writeString(this.type.getTextValue());
        }
    }

    public void processPacket(INetHandlerPlayClient handler)
    {
        handler.handleScoreboardObjective(this);
    }

    public String getObjectiveName()
    {
        return this.objectiveName;
    }

    public String getObjectiveValue()
    {
        return this.objectiveValue;
    }

    public int getIntValue()
    {
        return this.intValue;
    }

    public IScoreObjectiveCriteria.EnumRenderType getType()
    {
        return this.type;
    }
}
