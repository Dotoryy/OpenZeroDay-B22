package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S20PacketEntityProperties implements Packet<INetHandlerPlayClient>
{
    public int entityId;
    public List<S20PacketEntityProperties.Snapshot> itemList = Lists.<S20PacketEntityProperties.Snapshot>newArrayList();

    public S20PacketEntityProperties()
    {
    }

    public S20PacketEntityProperties(int entityIdIn, Collection<IAttributeInstance> collection)
    {
        this.entityId = entityIdIn;

        for (IAttributeInstance iattributeinstance : collection)
        {
            this.itemList.add(new S20PacketEntityProperties.Snapshot(iattributeinstance.getAttribute().getAttributeUnlocalizedName(), iattributeinstance.getBaseValue(), iattributeinstance.fetchCollection()));
        }
    }

    public void readPacketData(PacketBuffer buf) throws IOException
    {
        this.entityId = buf.readVarIntFromBuffer();
        int i = buf.readInt();

        for (int j = 0; j < i; ++j)
        {
            String s = buf.readStringFromBuffer(64);
            double d0 = buf.readDouble();
            List<AttributeModifier> list = Lists.<AttributeModifier>newArrayList();
            int k = buf.readVarIntFromBuffer();

            for (int l = 0; l < k; ++l)
            {
                UUID uuid = buf.readUuid();
                list.add(new AttributeModifier(uuid, "Unknown synced attribute modifier", buf.readDouble(), buf.readByte()));
            }

            this.itemList.add(new S20PacketEntityProperties.Snapshot(s, d0, list));
        }
    }

    public void writePacketData(PacketBuffer buf) throws IOException
    {
        buf.writeVarIntToBuffer(this.entityId);
        buf.writeInt(this.itemList.size());

        for (S20PacketEntityProperties.Snapshot s20packetentityproperties$snapshot : this.itemList)
        {
            buf.writeString(s20packetentityproperties$snapshot.getTextValue());
            buf.writeDouble(s20packetentityproperties$snapshot.getDoubleValue());
            buf.writeVarIntToBuffer(s20packetentityproperties$snapshot.getCollection().size());

            for (AttributeModifier attributemodifier : s20packetentityproperties$snapshot.getCollection())
            {
                buf.writeUuid(attributemodifier.getID());
                buf.writeDouble(attributemodifier.getAmount());
                buf.writeByte(attributemodifier.getOperation());
            }
        }
    }

    public void processPacket(INetHandlerPlayClient handler)
    {
        handler.handleEntityProperties(this);
    }

    public int getEntityId()
    {
        return this.entityId;
    }

    public List<S20PacketEntityProperties.Snapshot> getItemList()
    {
        return this.itemList;
    }

    public class Snapshot
    {
        public String textValue;
        public double doubleValue;
        public Collection<AttributeModifier> collection;

        public Snapshot(String textValue, double doubleValue, Collection<AttributeModifier> collection)
        {
            this.textValue = textValue;
            this.doubleValue = doubleValue;
            this.collection = collection;
        }

        public String getTextValue()
        {
            return this.textValue;
        }

        public double getDoubleValue()
        {
            return this.doubleValue;
        }

        public Collection<AttributeModifier> getCollection()
        {
            return this.collection;
        }
    }
}
