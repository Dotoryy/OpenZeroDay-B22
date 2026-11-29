package net.minecraft.util;

import net.minecraft.entity.EntityLivingBase;

public class CombatEntry
{
    private final DamageSource damageSrc;
    private final int intValue;
    private final float damage;
    private final float health;
    private final String textValue;
    private final float fallDistance;

    public CombatEntry(DamageSource damageSrcIn, int intValue, float healthAmount, float damageAmount, String textValue, float fallDistanceIn)
    {
        this.damageSrc = damageSrcIn;
        this.intValue = intValue;
        this.damage = damageAmount;
        this.health = healthAmount;
        this.textValue = textValue;
        this.fallDistance = fallDistanceIn;
    }

    public DamageSource getDamageSrc()
    {
        return this.damageSrc;
    }

    public float getDamage()
    {
        return this.damage;
    }

    public boolean isLivingDamageSrc()
    {
        return this.damageSrc.getEntity() instanceof EntityLivingBase;
    }

    public String getTextValue()
    {
        return this.textValue;
    }

    public IChatComponent getDamageSrcDisplayName()
    {
        return this.getDamageSrc().getEntity() == null ? null : this.getDamageSrc().getEntity().getDisplayName();
    }

    public float getDamageAmount()
    {
        return this.damageSrc == DamageSource.outOfWorld ? Float.MAX_VALUE : this.fallDistance;
    }
}
