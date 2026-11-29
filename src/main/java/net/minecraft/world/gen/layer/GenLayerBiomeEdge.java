package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;

public class GenLayerBiomeEdge extends GenLayer
{
    public GenLayerBiomeEdge(long timestampMs, GenLayer parent)
    {
        super(timestampMs);
        this.parent = parent;
    }

    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight)
    {
        int[] aint = this.parent.getInts(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        int[] aint1 = IntCache.getIntCache(areaWidth * areaHeight);

        for (int i = 0; i < areaHeight; ++i)
        {
            for (int j = 0; j < areaWidth; ++j)
            {
                this.initChunkSeed((long)(j + areaX), (long)(i + areaY));
                int k = aint[j + 1 + (i + 1) * (areaWidth + 2)];

                if (!this.replaceBiomeEdgeIfNecessary(aint, aint1, j, i, areaWidth, k, BiomeGenBase.extremeHills.biomeID, BiomeGenBase.extremeHillsEdge.biomeID) && !this.replaceBiomeEdge(aint, aint1, j, i, areaWidth, k, BiomeGenBase.mesaPlateau_F.biomeID, BiomeGenBase.mesa.biomeID) && !this.replaceBiomeEdge(aint, aint1, j, i, areaWidth, k, BiomeGenBase.mesaPlateau.biomeID, BiomeGenBase.mesa.biomeID) && !this.replaceBiomeEdge(aint, aint1, j, i, areaWidth, k, BiomeGenBase.megaTaiga.biomeID, BiomeGenBase.taiga.biomeID))
                {
                    if (k == BiomeGenBase.desert.biomeID)
                    {
                        int l1 = aint[j + 1 + (i + 1 - 1) * (areaWidth + 2)];
                        int i2 = aint[j + 1 + 1 + (i + 1) * (areaWidth + 2)];
                        int j2 = aint[j + 1 - 1 + (i + 1) * (areaWidth + 2)];
                        int k2 = aint[j + 1 + (i + 1 + 1) * (areaWidth + 2)];

                        if (l1 != BiomeGenBase.icePlains.biomeID && i2 != BiomeGenBase.icePlains.biomeID && j2 != BiomeGenBase.icePlains.biomeID && k2 != BiomeGenBase.icePlains.biomeID)
                        {
                            aint1[j + i * areaWidth] = k;
                        }
                        else
                        {
                            aint1[j + i * areaWidth] = BiomeGenBase.extremeHillsPlus.biomeID;
                        }
                    }
                    else if (k == BiomeGenBase.swampland.biomeID)
                    {
                        int l = aint[j + 1 + (i + 1 - 1) * (areaWidth + 2)];
                        int i1 = aint[j + 1 + 1 + (i + 1) * (areaWidth + 2)];
                        int j1 = aint[j + 1 - 1 + (i + 1) * (areaWidth + 2)];
                        int k1 = aint[j + 1 + (i + 1 + 1) * (areaWidth + 2)];

                        if (l != BiomeGenBase.desert.biomeID && i1 != BiomeGenBase.desert.biomeID && j1 != BiomeGenBase.desert.biomeID && k1 != BiomeGenBase.desert.biomeID && l != BiomeGenBase.coldTaiga.biomeID && i1 != BiomeGenBase.coldTaiga.biomeID && j1 != BiomeGenBase.coldTaiga.biomeID && k1 != BiomeGenBase.coldTaiga.biomeID && l != BiomeGenBase.icePlains.biomeID && i1 != BiomeGenBase.icePlains.biomeID && j1 != BiomeGenBase.icePlains.biomeID && k1 != BiomeGenBase.icePlains.biomeID)
                        {
                            if (l != BiomeGenBase.jungle.biomeID && k1 != BiomeGenBase.jungle.biomeID && i1 != BiomeGenBase.jungle.biomeID && j1 != BiomeGenBase.jungle.biomeID)
                            {
                                aint1[j + i * areaWidth] = k;
                            }
                            else
                            {
                                aint1[j + i * areaWidth] = BiomeGenBase.jungleEdge.biomeID;
                            }
                        }
                        else
                        {
                            aint1[j + i * areaWidth] = BiomeGenBase.plains.biomeID;
                        }
                    }
                    else
                    {
                        aint1[j + i * areaWidth] = k;
                    }
                }
            }
        }

        return aint1;
    }

    private boolean replaceBiomeEdgeIfNecessary(int[] valueArray, int[] valueArray2, int srcX, int srcY, int srcZ, int destX, int destY, int destZ)
    {
        if (!biomesEqualOrMesaPlateau(destX, destY))
        {
            return false;
        }
        else
        {
            int i = valueArray[srcX + 1 + (srcY + 1 - 1) * (srcZ + 2)];
            int j = valueArray[srcX + 1 + 1 + (srcY + 1) * (srcZ + 2)];
            int k = valueArray[srcX + 1 - 1 + (srcY + 1) * (srcZ + 2)];
            int l = valueArray[srcX + 1 + (srcY + 1 + 1) * (srcZ + 2)];

            if (this.canBiomesBeNeighbors(i, destY) && this.canBiomesBeNeighbors(j, destY) && this.canBiomesBeNeighbors(k, destY) && this.canBiomesBeNeighbors(l, destY))
            {
                valueArray2[srcX + srcY * srcZ] = destX;
            }
            else
            {
                valueArray2[srcX + srcY * srcZ] = destZ;
            }

            return true;
        }
    }

    private boolean replaceBiomeEdge(int[] valueArray, int[] valueArray2, int srcX, int srcY, int srcZ, int destX, int destY, int destZ)
    {
        if (destX != destY)
        {
            return false;
        }
        else
        {
            int i = valueArray[srcX + 1 + (srcY + 1 - 1) * (srcZ + 2)];
            int j = valueArray[srcX + 1 + 1 + (srcY + 1) * (srcZ + 2)];
            int k = valueArray[srcX + 1 - 1 + (srcY + 1) * (srcZ + 2)];
            int l = valueArray[srcX + 1 + (srcY + 1 + 1) * (srcZ + 2)];

            if (biomesEqualOrMesaPlateau(i, destY) && biomesEqualOrMesaPlateau(j, destY) && biomesEqualOrMesaPlateau(k, destY) && biomesEqualOrMesaPlateau(l, destY))
            {
                valueArray2[srcX + srcY * srcZ] = destX;
            }
            else
            {
                valueArray2[srcX + srcY * srcZ] = destZ;
            }

            return true;
        }
    }

    private boolean canBiomesBeNeighbors(int value, int value2)
    {
        if (biomesEqualOrMesaPlateau(value, value2))
        {
            return true;
        }
        else
        {
            BiomeGenBase biomegenbase = BiomeGenBase.getBiome(value);
            BiomeGenBase biomegenbase1 = BiomeGenBase.getBiome(value2);

            if (biomegenbase != null && biomegenbase1 != null)
            {
                BiomeGenBase.TempCategory biomegenbase$tempcategory = biomegenbase.getTempCategory();
                BiomeGenBase.TempCategory biomegenbase$tempcategory1 = biomegenbase1.getTempCategory();
                return biomegenbase$tempcategory == biomegenbase$tempcategory1 || biomegenbase$tempcategory == BiomeGenBase.TempCategory.MEDIUM || biomegenbase$tempcategory1 == BiomeGenBase.TempCategory.MEDIUM;
            }
            else
            {
                return false;
            }
        }
    }
}
