package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.Vector3f;

public class ItemModelGenerator
{
    public static final List<String> LAYERS = Lists.newArrayList(new String[] {"layer0", "layer1", "layer2", "layer3", "layer4"});

    public ModelBlock makeItemModel(TextureMap textureMapIn, ModelBlock blockModel)
    {
        Map<String, String> map = Maps.<String, String>newHashMap();
        List<BlockPart> list = Lists.<BlockPart>newArrayList();

        for (int i = 0; i < LAYERS.size(); ++i)
        {
            String s = (String)LAYERS.get(i);

            if (!blockModel.isTexturePresent(s))
            {
                break;
            }

            String s1 = blockModel.resolveTextureName(s);
            map.put(s, s1);
            TextureAtlasSprite textureatlassprite = textureMapIn.getAtlasSprite((new ResourceLocation(s1)).toString());
            list.addAll(this.computeListFromInt(i, s, textureatlassprite));
        }

        if (list.isEmpty())
        {
            return null;
        }
        else
        {
            map.put("particle", blockModel.isTexturePresent("particle") ? blockModel.resolveTextureName("particle") : (String)map.get("layer0"));
            return new ModelBlock(list, map, false, false, blockModel.getAllTransforms());
        }
    }

    private List<BlockPart> computeListFromInt(int value, String str, TextureAtlasSprite textureAtlasSprite)
    {
        Map<EnumFacing, BlockPartFace> map = Maps.<EnumFacing, BlockPartFace>newHashMap();
        map.put(EnumFacing.SOUTH, new BlockPartFace((EnumFacing)null, value, str, new BlockFaceUV(new float[] {0.0F, 0.0F, 16.0F, 16.0F}, 0)));
        map.put(EnumFacing.NORTH, new BlockPartFace((EnumFacing)null, value, str, new BlockFaceUV(new float[] {16.0F, 0.0F, 0.0F, 16.0F}, 0)));
        List<BlockPart> list = Lists.<BlockPart>newArrayList();
        list.add(new BlockPart(new Vector3f(0.0F, 0.0F, 7.5F), new Vector3f(16.0F, 16.0F, 8.5F), map, (BlockPartRotation)null, true));
        list.addAll(this.computeListFromTextureAtlasSprite(textureAtlasSprite, str, value));
        return list;
    }

    private List<BlockPart> computeListFromTextureAtlasSprite(TextureAtlasSprite textureAtlasSprite, String str, int value)
    {
        float f = (float)textureAtlasSprite.getIconWidth();
        float f1 = (float)textureAtlasSprite.getIconHeight();
        List<BlockPart> list = Lists.<BlockPart>newArrayList();

        for (ItemModelGenerator.Span itemmodelgenerator$span : this.computeListFromTextureAtlasSprite2(textureAtlasSprite))
        {
            float f2 = 0.0F;
            float f3 = 0.0F;
            float f4 = 0.0F;
            float f5 = 0.0F;
            float f6 = 0.0F;
            float f7 = 0.0F;
            float f8 = 0.0F;
            float f9 = 0.0F;
            float f10 = 0.0F;
            float f11 = 0.0F;
            float f12 = (float)itemmodelgenerator$span.getIntValue();
            float f13 = (float)itemmodelgenerator$span.getIntValue2();
            float f14 = (float)itemmodelgenerator$span.getIntValue3();
            ItemModelGenerator.SpanFacing itemmodelgenerator$spanfacing = itemmodelgenerator$span.getSpanFacing();

            switch (itemmodelgenerator$spanfacing)
            {
                case UP:
                    f6 = f12;
                    f2 = f12;
                    f4 = f7 = f13 + 1.0F;
                    f8 = f14;
                    f3 = f14;
                    f9 = f14;
                    f5 = f14;
                    f10 = 16.0F / f;
                    f11 = 16.0F / (f1 - 1.0F);
                    break;

                case DOWN:
                    f9 = f14;
                    f8 = f14;
                    f6 = f12;
                    f2 = f12;
                    f4 = f7 = f13 + 1.0F;
                    f3 = f14 + 1.0F;
                    f5 = f14 + 1.0F;
                    f10 = 16.0F / f;
                    f11 = 16.0F / (f1 - 1.0F);
                    break;

                case LEFT:
                    f6 = f14;
                    f2 = f14;
                    f7 = f14;
                    f4 = f14;
                    f9 = f12;
                    f3 = f12;
                    f5 = f8 = f13 + 1.0F;
                    f10 = 16.0F / (f - 1.0F);
                    f11 = 16.0F / f1;
                    break;

                case RIGHT:
                    f7 = f14;
                    f6 = f14;
                    f2 = f14 + 1.0F;
                    f4 = f14 + 1.0F;
                    f9 = f12;
                    f3 = f12;
                    f5 = f8 = f13 + 1.0F;
                    f10 = 16.0F / (f - 1.0F);
                    f11 = 16.0F / f1;
            }

            float f15 = 16.0F / f;
            float f16 = 16.0F / f1;
            f2 = f2 * f15;
            f4 = f4 * f15;
            f3 = f3 * f16;
            f5 = f5 * f16;
            f3 = 16.0F - f3;
            f5 = 16.0F - f5;
            f6 = f6 * f10;
            f7 = f7 * f10;
            f8 = f8 * f11;
            f9 = f9 * f11;
            Map<EnumFacing, BlockPartFace> map = Maps.<EnumFacing, BlockPartFace>newHashMap();
            map.put(itemmodelgenerator$spanfacing.getFacing(), new BlockPartFace((EnumFacing)null, value, str, new BlockFaceUV(new float[] {f6, f8, f7, f9}, 0)));

            switch (itemmodelgenerator$spanfacing)
            {
                case UP:
                    list.add(new BlockPart(new Vector3f(f2, f3, 7.5F), new Vector3f(f4, f3, 8.5F), map, (BlockPartRotation)null, true));
                    break;

                case DOWN:
                    list.add(new BlockPart(new Vector3f(f2, f5, 7.5F), new Vector3f(f4, f5, 8.5F), map, (BlockPartRotation)null, true));
                    break;

                case LEFT:
                    list.add(new BlockPart(new Vector3f(f2, f3, 7.5F), new Vector3f(f2, f5, 8.5F), map, (BlockPartRotation)null, true));
                    break;

                case RIGHT:
                    list.add(new BlockPart(new Vector3f(f4, f3, 7.5F), new Vector3f(f4, f5, 8.5F), map, (BlockPartRotation)null, true));
            }
        }

        return list;
    }

    private List<ItemModelGenerator.Span> computeListFromTextureAtlasSprite2(TextureAtlasSprite textureAtlasSprite)
    {
        int i = textureAtlasSprite.getIconWidth();
        int j = textureAtlasSprite.getIconHeight();
        List<ItemModelGenerator.Span> list = Lists.<ItemModelGenerator.Span>newArrayList();

        for (int k = 0; k < textureAtlasSprite.getFrameCount(); ++k)
        {
            int[] aint = textureAtlasSprite.getFrameTextureData(k)[0];

            for (int l = 0; l < j; ++l)
            {
                for (int i1 = 0; i1 < i; ++i1)
                {
                    boolean flag = !this.checkIntArray(aint, i1, l, i, j);
                    this.processItemModelGeneratorSpanFacing(ItemModelGenerator.SpanFacing.UP, list, aint, i1, l, i, j, flag);
                    this.processItemModelGeneratorSpanFacing(ItemModelGenerator.SpanFacing.DOWN, list, aint, i1, l, i, j, flag);
                    this.processItemModelGeneratorSpanFacing(ItemModelGenerator.SpanFacing.LEFT, list, aint, i1, l, i, j, flag);
                    this.processItemModelGeneratorSpanFacing(ItemModelGenerator.SpanFacing.RIGHT, list, aint, i1, l, i, j, flag);
                }
            }
        }

        return list;
    }

    private void processItemModelGeneratorSpanFacing(ItemModelGenerator.SpanFacing spanFacing, List<ItemModelGenerator.Span> list, int[] valueArray, int value, int value2, int value3, int value4, boolean enabled)
    {
        boolean flag = this.checkIntArray(valueArray, value + spanFacing.getIntValue4(), value2 + spanFacing.getIntValue22(), value3, value4) && enabled;

        if (flag)
        {
            this.processList(list, spanFacing, value, value2);
        }
    }

    private void processList(List<ItemModelGenerator.Span> list, ItemModelGenerator.SpanFacing spanFacing, int value, int value2)
    {
        ItemModelGenerator.Span itemmodelgenerator$span = null;

        for (ItemModelGenerator.Span itemmodelgenerator$span1 : list)
        {
            if (itemmodelgenerator$span1.getSpanFacing() == spanFacing)
            {
                int i = spanFacing.checkState() ? value2 : value;

                if (itemmodelgenerator$span1.getIntValue3() == i)
                {
                    itemmodelgenerator$span = itemmodelgenerator$span1;
                    break;
                }
            }
        }

        int j = spanFacing.checkState() ? value2 : value;
        int k = spanFacing.checkState() ? value : value2;

        if (itemmodelgenerator$span == null)
        {
            list.add(new ItemModelGenerator.Span(spanFacing, k, j));
        }
        else
        {
            itemmodelgenerator$span.applyInt(k);
        }
    }

    private boolean checkIntArray(int[] valueArray, int value, int value2, int value3, int value4)
    {
        return value >= 0 && value2 >= 0 && value < value3 && value2 < value4 ? (valueArray[value2 * value3 + value] >> 24 & 255) == 0 : true;
    }

    static class Span
    {
        private final ItemModelGenerator.SpanFacing spanFacing;
        private int intValue;
        private int intValue2;
        private final int intValue3;

        public Span(ItemModelGenerator.SpanFacing spanFacingIn, int intValue, int intValue3)
        {
            this.spanFacing = spanFacingIn;
            this.intValue = intValue;
            this.intValue2 = intValue;
            this.intValue3 = intValue3;
        }

        public void applyInt(int intValue)
        {
            if (intValue < this.intValue)
            {
                this.intValue = intValue;
            }
            else if (intValue > this.intValue2)
            {
                this.intValue2 = intValue;
            }
        }

        public ItemModelGenerator.SpanFacing getSpanFacing()
        {
            return this.spanFacing;
        }

        public int getIntValue()
        {
            return this.intValue;
        }

        public int getIntValue2()
        {
            return this.intValue2;
        }

        public int getIntValue3()
        {
            return this.intValue3;
        }
    }

    static enum SpanFacing
    {
        UP(EnumFacing.UP, 0, -1),
        DOWN(EnumFacing.DOWN, 0, 1),
        LEFT(EnumFacing.EAST, -1, 0),
        RIGHT(EnumFacing.WEST, 1, 0);

        private final EnumFacing facing;
        private final int intValue;
        private final int intValue2;

        private SpanFacing(EnumFacing facing, int intValue, int intValue2)
        {
            this.facing = facing;
            this.intValue = intValue;
            this.intValue2 = intValue2;
        }

        public EnumFacing getFacing()
        {
            return this.facing;
        }

        public int getIntValue4()
        {
            return this.intValue;
        }

        public int getIntValue22()
        {
            return this.intValue2;
        }

        private boolean checkState()
        {
            return this == DOWN || this == UP;
        }
    }
}
