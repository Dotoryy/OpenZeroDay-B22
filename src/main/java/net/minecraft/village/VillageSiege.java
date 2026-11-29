package net.minecraft.village;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.SpawnerAnimals;
import net.minecraft.world.World;

public class VillageSiege
{
    private World worldObj;
    private boolean enabledFlag;
    private int intValue = -1;
    private int intValue2;
    private int intValue3;
    private Village theVillage;
    private int intValue4;
    private int intValue5;
    private int intValue6;

    public VillageSiege(World worldIn)
    {
        this.worldObj = worldIn;
    }

    public void tick()
    {
        if (this.worldObj.isDaytime())
        {
            this.intValue = 0;
        }
        else if (this.intValue != 2)
        {
            if (this.intValue == 0)
            {
                float f = this.worldObj.getCelestialAngle(0.0F);

                if ((double)f < 0.5D || (double)f > 0.501D)
                {
                    return;
                }

                this.intValue = this.worldObj.rand.nextInt(10) == 0 ? 1 : 2;
                this.enabledFlag = false;

                if (this.intValue == 2)
                {
                    return;
                }
            }

            if (this.intValue != -1)
            {
                if (!this.enabledFlag)
                {
                    if (!this.checkState())
                    {
                        return;
                    }

                    this.enabledFlag = true;
                }

                if (this.intValue3 > 0)
                {
                    --this.intValue3;
                }
                else
                {
                    this.intValue3 = 2;

                    if (this.intValue2 > 0)
                    {
                        this.spawnZombie();
                        --this.intValue2;
                    }
                    else
                    {
                        this.intValue = 2;
                    }
                }
            }
        }
    }

    private boolean checkState()
    {
        List<EntityPlayer> list = this.worldObj.playerEntities;
        Iterator iterator = list.iterator();

        while (true)
        {
            if (!iterator.hasNext())
            {
                return false;
            }

            EntityPlayer entityplayer = (EntityPlayer)iterator.next();

            if (!entityplayer.isSpectator())
            {
                this.theVillage = this.worldObj.getVillageCollection().getNearestVillage(new BlockPos(entityplayer), 1);

                if (this.theVillage != null && this.theVillage.getNumVillageDoors() >= 10 && this.theVillage.getTicksSinceLastDoorAdding() >= 20 && this.theVillage.getNumVillagers() >= 20)
                {
                    BlockPos blockpos = this.theVillage.getCenter();
                    float f = (float)this.theVillage.getVillageRadius();
                    boolean flag = false;

                    for (int i = 0; i < 10; ++i)
                    {
                        float f1 = this.worldObj.rand.nextFloat() * (float)Math.PI * 2.0F;
                        this.intValue4 = blockpos.getX() + (int)((double)(MathHelper.cos(f1) * f) * 0.9D);
                        this.intValue5 = blockpos.getY();
                        this.intValue6 = blockpos.getZ() + (int)((double)(MathHelper.sin(f1) * f) * 0.9D);
                        flag = false;

                        for (Village village : this.worldObj.getVillageCollection().getVillageList())
                        {
                            if (village != this.theVillage && village.checkBlockPos2(new BlockPos(this.intValue4, this.intValue5, this.intValue6)))
                            {
                                flag = true;
                                break;
                            }
                        }

                        if (!flag)
                        {
                            break;
                        }
                    }

                    if (flag)
                    {
                        return false;
                    }

                    Vec3 vec3 = this.computeVec3FromBlockPos(new BlockPos(this.intValue4, this.intValue5, this.intValue6));

                    if (vec3 != null)
                    {
                        break;
                    }
                }
            }
        }

        this.intValue3 = 0;
        this.intValue2 = 20;
        return true;
    }

    private boolean spawnZombie()
    {
        Vec3 vec3 = this.computeVec3FromBlockPos(new BlockPos(this.intValue4, this.intValue5, this.intValue6));

        if (vec3 == null)
        {
            return false;
        }
        else
        {
            EntityZombie entityzombie;

            try
            {
                entityzombie = new EntityZombie(this.worldObj);
                entityzombie.onInitialSpawn(this.worldObj.getDifficultyForLocation(new BlockPos(entityzombie)), (IEntityLivingData)null);
                entityzombie.setVillager(false);
            }
            catch (Exception exception)
            {
                exception.printStackTrace();
                return false;
            }

            entityzombie.setLocationAndAngles(vec3.xCoord, vec3.yCoord, vec3.zCoord, this.worldObj.rand.nextFloat() * 360.0F, 0.0F);
            this.worldObj.spawnEntityInWorld(entityzombie);
            BlockPos blockpos = this.theVillage.getCenter();
            entityzombie.setHomePosAndDistance(blockpos, this.theVillage.getVillageRadius());
            return true;
        }
    }

    private Vec3 computeVec3FromBlockPos(BlockPos blockPos)
    {
        for (int i = 0; i < 10; ++i)
        {
            BlockPos blockpos = blockPos.add(this.worldObj.rand.nextInt(16) - 8, this.worldObj.rand.nextInt(6) - 3, this.worldObj.rand.nextInt(16) - 8);

            if (this.theVillage.checkBlockPos2(blockpos) && SpawnerAnimals.canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType.ON_GROUND, this.worldObj, blockpos))
            {
                return new Vec3((double)blockpos.getX(), (double)blockpos.getY(), (double)blockpos.getZ());
            }
        }

        return null;
    }
}
