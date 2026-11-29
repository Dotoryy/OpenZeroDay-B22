package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class StructureOceanMonument extends MapGenStructure
{
    private int spacingField;
    private int separationField;
    public static final List<BiomeGenBase> itemList = Arrays.<BiomeGenBase>asList(new BiomeGenBase[] {BiomeGenBase.ocean, BiomeGenBase.deepOcean, BiomeGenBase.river, BiomeGenBase.frozenOcean, BiomeGenBase.frozenRiver});
    private static final List<BiomeGenBase.SpawnListEntry> itemList2 = Lists.<BiomeGenBase.SpawnListEntry>newArrayList();

    public StructureOceanMonument()
    {
        this.spacingField = 32;
        this.separationField = 5;
    }

    public StructureOceanMonument(Map<String, String> map)
    {
        this();

        for (Entry<String, String> entry : map.entrySet())
        {
            if (((String)entry.getKey()).equals("spacing"))
            {
                this.spacingField = MathHelper.parseIntWithDefaultAndMax((String)entry.getValue(), this.spacingField, 1);
            }
            else if (((String)entry.getKey()).equals("separation"))
            {
                this.separationField = MathHelper.parseIntWithDefaultAndMax((String)entry.getValue(), this.separationField, 1);
            }
        }
    }

    public String getStructureName()
    {
        return "Monument";
    }

    protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ)
    {
        int i = chunkX;
        int j = chunkZ;

        if (chunkX < 0)
        {
            chunkX -= this.spacingField - 1;
        }

        if (chunkZ < 0)
        {
            chunkZ -= this.spacingField - 1;
        }

        int k = chunkX / this.spacingField;
        int l = chunkZ / this.spacingField;
        Random random = this.worldObj.setRandomSeed(k, l, 10387313);
        k = k * this.spacingField;
        l = l * this.spacingField;
        k = k + (random.nextInt(this.spacingField - this.separationField) + random.nextInt(this.spacingField - this.separationField)) / 2;
        l = l + (random.nextInt(this.spacingField - this.separationField) + random.nextInt(this.spacingField - this.separationField)) / 2;

        if (i == k && j == l)
        {
            if (this.worldObj.getWorldChunkManager().getBiomeGenerator(new BlockPos(i * 16 + 8, 64, j * 16 + 8), (BiomeGenBase)null) != BiomeGenBase.deepOcean)
            {
                return false;
            }

            boolean flag = this.worldObj.getWorldChunkManager().areBiomesViable(i * 16 + 8, j * 16 + 8, 29, itemList);

            if (flag)
            {
                return true;
            }
        }

        return false;
    }

    protected StructureStart getStructureStart(int chunkX, int chunkZ)
    {
        return new StructureOceanMonument.StartMonument(this.worldObj, this.rand, chunkX, chunkZ);
    }

    public List<BiomeGenBase.SpawnListEntry> getScatteredFeatureSpawnList()
    {
        return itemList2;
    }

    static
    {
        itemList2.add(new BiomeGenBase.SpawnListEntry(EntityGuardian.class, 1, 2, 4));
    }

    public static class StartMonument extends StructureStart
    {
        private Set<ChunkCoordIntPair> entrySet = Sets.<ChunkCoordIntPair>newHashSet();
        private boolean enabledFlag;

        public StartMonument()
        {
        }

        public StartMonument(World worldIn, Random random, int value, int value2)
        {
            super(value, value2);
            this.processWorld(worldIn, random, value, value2);
        }

        private void processWorld(World worldIn, Random random, int value, int value2)
        {
            random.setSeed(worldIn.getSeed());
            long i = random.nextLong();
            long j = random.nextLong();
            long k = (long)value * i;
            long l = (long)value2 * j;
            random.setSeed(k ^ l ^ worldIn.getSeed());
            int i1 = value * 16 + 8 - 29;
            int j1 = value2 * 16 + 8 - 29;
            EnumFacing enumfacing = EnumFacing.Plane.HORIZONTAL.random(random);
            this.components.add(new StructureOceanMonumentPieces.MonumentBuilding(random, i1, j1, enumfacing));
            this.updateBoundingBox();
            this.enabledFlag = true;
        }

        public void generateStructure(World worldIn, Random rand, StructureBoundingBox structurebb)
        {
            if (!this.enabledFlag)
            {
                this.components.clear();
                this.processWorld(worldIn, rand, this.getChunkPosX(), this.getChunkPosZ());
            }

            super.generateStructure(worldIn, rand, structurebb);
        }

        public boolean checkChunkCoordIntPair(ChunkCoordIntPair pair)
        {
            return this.entrySet.contains(pair) ? false : super.checkChunkCoordIntPair(pair);
        }

        public void applyChunkCoordIntPair(ChunkCoordIntPair pair)
        {
            super.applyChunkCoordIntPair(pair);
            this.entrySet.add(pair);
        }

        public void writeToNBT(NBTTagCompound tagCompound)
        {
            super.writeToNBT(tagCompound);
            NBTTagList nbttaglist = new NBTTagList();

            for (ChunkCoordIntPair chunkcoordintpair : this.entrySet)
            {
                NBTTagCompound nbttagcompound = new NBTTagCompound();
                nbttagcompound.setInteger("X", chunkcoordintpair.chunkXPos);
                nbttagcompound.setInteger("Z", chunkcoordintpair.chunkZPos);
                nbttaglist.appendTag(nbttagcompound);
            }

            tagCompound.setTag("Processed", nbttaglist);
        }

        public void readFromNBT(NBTTagCompound tagCompound)
        {
            super.readFromNBT(tagCompound);

            if (tagCompound.hasKey("Processed", 9))
            {
                NBTTagList nbttaglist = tagCompound.getTagList("Processed", 10);

                for (int i = 0; i < nbttaglist.tagCount(); ++i)
                {
                    NBTTagCompound nbttagcompound = nbttaglist.getCompoundTagAt(i);
                    this.entrySet.add(new ChunkCoordIntPair(nbttagcompound.getInteger("X"), nbttagcompound.getInteger("Z")));
                }
            }
        }
    }
}
