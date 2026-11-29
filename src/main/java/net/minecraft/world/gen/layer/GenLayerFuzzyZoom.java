package net.minecraft.world.gen.layer;

public class GenLayerFuzzyZoom extends GenLayerZoom
{
    public GenLayerFuzzyZoom(long timestampMs, GenLayer genLayer)
    {
        super(timestampMs, genLayer);
    }

    protected int selectModeOrRandom(int value, int value2, int value3, int value4)
    {
        return this.selectRandom(new int[] {value, value2, value3, value4});
    }
}
