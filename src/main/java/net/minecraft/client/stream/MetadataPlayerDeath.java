package net.minecraft.client.stream;

import net.minecraft.entity.EntityLivingBase;

public class MetadataPlayerDeath extends Metadata
{
    public MetadataPlayerDeath(EntityLivingBase livingEntity, EntityLivingBase livingEntity2)
    {
        super("player_death");

        if (livingEntity != null)
        {
            this.processString("player", livingEntity.getName());
        }

        if (livingEntity2 != null)
        {
            this.processString("killer", livingEntity2.getName());
        }
    }
}
