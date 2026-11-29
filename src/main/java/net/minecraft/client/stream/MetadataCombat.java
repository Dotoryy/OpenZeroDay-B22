package net.minecraft.client.stream;

import net.minecraft.entity.EntityLivingBase;

public class MetadataCombat extends Metadata
{
    public MetadataCombat(EntityLivingBase livingEntity, EntityLivingBase livingEntity2)
    {
        super("player_combat");
        this.processString("player", livingEntity.getName());

        if (livingEntity2 != null)
        {
            this.processString("primary_opponent", livingEntity2.getName());
        }

        if (livingEntity2 != null)
        {
            this.applyString("Combat between " + livingEntity.getName() + " and " + livingEntity2.getName());
        }
        else
        {
            this.applyString("Combat between " + livingEntity.getName() + " and others");
        }
    }
}
