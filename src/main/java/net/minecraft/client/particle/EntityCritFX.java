package net.minecraft.client.particle;

import net.minecraft.world.World;

public class EntityCritFX extends EntitySmokeFX
{
    public EntityCritFX(World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double destX, double destY, double destZ)
    {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, destX, destY, destZ, 2.5F);
    }

    public static class Factory implements IParticleFactory
    {
        public EntityFX getEntityFX(int particleID, World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeedIn, double ySpeedIn, double zSpeedIn, int... valueArray)
        {
            return new EntityCritFX(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
        }
    }
}
