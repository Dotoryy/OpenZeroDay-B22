package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;
import java.io.IOException;
import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.MathHelper;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings;

public class GuiCustomizeWorldScreen extends GuiScreen implements GuiSlider.FormatHelper, GuiPageButtonList.GuiResponder
{
    private GuiCreateWorld guiCreateWorld;
    protected String customizeWorldText = "Customize World Settings";
    protected String pageText = "Page 1 of 3";
    protected String basicSettingsText = "Basic Settings";
    protected String[] textValueArray = new String[4];
    private GuiPageButtonList guiPageButtonList;
    private GuiButton guiButton;
    private GuiButton guiButton2;
    private GuiButton guiButton3;
    private GuiButton guiButton4;
    private GuiButton guiButton5;
    private GuiButton guiButton6;
    private GuiButton guiButton7;
    private GuiButton guiButton8;
    private boolean enabledFlag = false;
    private int intValue = 0;
    private boolean enabledFlag2 = false;
    private Predicate<String> predicate = new Predicate<String>()
    {
        public boolean apply(String p_apply_1_)
        {
            Float f = Floats.tryParse(p_apply_1_);
            return p_apply_1_.length() == 0 || f != null && Floats.isFinite(f.floatValue()) && f.floatValue() >= 0.0F;
        }
    };
    private ChunkProviderSettings.Factory factory = new ChunkProviderSettings.Factory();
    private ChunkProviderSettings.Factory factory2;
    private Random random = new Random();

    public GuiCustomizeWorldScreen(GuiScreen guiCreateWorld, String str)
    {
        this.guiCreateWorld = (GuiCreateWorld)guiCreateWorld;
        this.applyString(str);
    }

    public void initGui()
    {
        int i = 0;
        int j = 0;

        if (this.guiPageButtonList != null)
        {
            i = this.guiPageButtonList.getIntValue2();
            j = this.guiPageButtonList.getAmountScrolled();
        }

        this.customizeWorldText = I18n.format("options.customizeTitle", new Object[0]);
        this.buttonList.clear();
        this.buttonList.add(this.guiButton4 = new GuiButton(302, 20, 5, 80, 20, I18n.format("createWorld.customize.custom.prev", new Object[0])));
        this.buttonList.add(this.guiButton5 = new GuiButton(303, this.width - 100, 5, 80, 20, I18n.format("createWorld.customize.custom.next", new Object[0])));
        this.buttonList.add(this.guiButton3 = new GuiButton(304, this.width / 2 - 187, this.height - 27, 90, 20, I18n.format("createWorld.customize.custom.defaults", new Object[0])));
        this.buttonList.add(this.guiButton2 = new GuiButton(301, this.width / 2 - 92, this.height - 27, 90, 20, I18n.format("createWorld.customize.custom.randomize", new Object[0])));
        this.buttonList.add(this.guiButton8 = new GuiButton(305, this.width / 2 + 3, this.height - 27, 90, 20, I18n.format("createWorld.customize.custom.presets", new Object[0])));
        this.buttonList.add(this.guiButton = new GuiButton(300, this.width / 2 + 98, this.height - 27, 90, 20, I18n.format("gui.done", new Object[0])));
        this.guiButton3.enabled = this.enabledFlag;
        this.guiButton6 = new GuiButton(306, this.width / 2 - 55, 160, 50, 20, I18n.format("gui.yes", new Object[0]));
        this.guiButton6.visible = false;
        this.buttonList.add(this.guiButton6);
        this.guiButton7 = new GuiButton(307, this.width / 2 + 5, 160, 50, 20, I18n.format("gui.no", new Object[0]));
        this.guiButton7.visible = false;
        this.buttonList.add(this.guiButton7);

        if (this.intValue != 0)
        {
            this.guiButton6.visible = true;
            this.guiButton7.visible = true;
        }

        this.handleAction();

        if (i != 0)
        {
            this.guiPageButtonList.applyInt(i);
            this.guiPageButtonList.scrollBy(j);
            this.handleAction4();
        }
    }

    public void handleMouseInput() throws IOException
    {
        super.handleMouseInput();
        this.guiPageButtonList.handleMouseInput();
    }

    private void handleAction()
    {
        GuiPageButtonList.GuiListEntry[] aguipagebuttonlist$guilistentry = new GuiPageButtonList.GuiListEntry[] {new GuiPageButtonList.GuiSlideEntry(160, I18n.format("createWorld.customize.custom.seaLevel", new Object[0]), true, this, 1.0F, 255.0F, (float)this.factory2.seaLevel), new GuiPageButtonList.GuiButtonEntry(148, I18n.format("createWorld.customize.custom.useCaves", new Object[0]), true, this.factory2.useCaves), new GuiPageButtonList.GuiButtonEntry(150, I18n.format("createWorld.customize.custom.useStrongholds", new Object[0]), true, this.factory2.useStrongholds), new GuiPageButtonList.GuiButtonEntry(151, I18n.format("createWorld.customize.custom.useVillages", new Object[0]), true, this.factory2.useVillages), new GuiPageButtonList.GuiButtonEntry(152, I18n.format("createWorld.customize.custom.useMineShafts", new Object[0]), true, this.factory2.useMineShafts), new GuiPageButtonList.GuiButtonEntry(153, I18n.format("createWorld.customize.custom.useTemples", new Object[0]), true, this.factory2.useTemples), new GuiPageButtonList.GuiButtonEntry(210, I18n.format("createWorld.customize.custom.useMonuments", new Object[0]), true, this.factory2.useMonuments), new GuiPageButtonList.GuiButtonEntry(154, I18n.format("createWorld.customize.custom.useRavines", new Object[0]), true, this.factory2.useRavines), new GuiPageButtonList.GuiButtonEntry(149, I18n.format("createWorld.customize.custom.useDungeons", new Object[0]), true, this.factory2.useDungeons), new GuiPageButtonList.GuiSlideEntry(157, I18n.format("createWorld.customize.custom.dungeonChance", new Object[0]), true, this, 1.0F, 100.0F, (float)this.factory2.dungeonChance), new GuiPageButtonList.GuiButtonEntry(155, I18n.format("createWorld.customize.custom.useWaterLakes", new Object[0]), true, this.factory2.useWaterLakes), new GuiPageButtonList.GuiSlideEntry(158, I18n.format("createWorld.customize.custom.waterLakeChance", new Object[0]), true, this, 1.0F, 100.0F, (float)this.factory2.waterLakeChance), new GuiPageButtonList.GuiButtonEntry(156, I18n.format("createWorld.customize.custom.useLavaLakes", new Object[0]), true, this.factory2.useLavaLakes), new GuiPageButtonList.GuiSlideEntry(159, I18n.format("createWorld.customize.custom.lavaLakeChance", new Object[0]), true, this, 10.0F, 100.0F, (float)this.factory2.lavaLakeChance), new GuiPageButtonList.GuiButtonEntry(161, I18n.format("createWorld.customize.custom.useLavaOceans", new Object[0]), true, this.factory2.useLavaOceans), new GuiPageButtonList.GuiSlideEntry(162, I18n.format("createWorld.customize.custom.fixedBiome", new Object[0]), true, this, -1.0F, 37.0F, (float)this.factory2.fixedBiome), new GuiPageButtonList.GuiSlideEntry(163, I18n.format("createWorld.customize.custom.biomeSize", new Object[0]), true, this, 1.0F, 8.0F, (float)this.factory2.biomeSize), new GuiPageButtonList.GuiSlideEntry(164, I18n.format("createWorld.customize.custom.riverSize", new Object[0]), true, this, 1.0F, 5.0F, (float)this.factory2.riverSize)};
        GuiPageButtonList.GuiListEntry[] aguipagebuttonlist$guilistentry1 = new GuiPageButtonList.GuiListEntry[] {new GuiPageButtonList.GuiLabelEntry(416, I18n.format("tile.dirt.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(165, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.dirtSize), new GuiPageButtonList.GuiSlideEntry(166, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.dirtCount), new GuiPageButtonList.GuiSlideEntry(167, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.dirtMinHeight), new GuiPageButtonList.GuiSlideEntry(168, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.dirtMaxHeight), new GuiPageButtonList.GuiLabelEntry(417, I18n.format("tile.gravel.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(169, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.gravelSize), new GuiPageButtonList.GuiSlideEntry(170, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.gravelCount), new GuiPageButtonList.GuiSlideEntry(171, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.gravelMinHeight), new GuiPageButtonList.GuiSlideEntry(172, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.gravelMaxHeight), new GuiPageButtonList.GuiLabelEntry(418, I18n.format("tile.stone.granite.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(173, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.graniteSize), new GuiPageButtonList.GuiSlideEntry(174, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.graniteCount), new GuiPageButtonList.GuiSlideEntry(175, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.graniteMinHeight), new GuiPageButtonList.GuiSlideEntry(176, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.graniteMaxHeight), new GuiPageButtonList.GuiLabelEntry(419, I18n.format("tile.stone.diorite.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(177, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.dioriteSize), new GuiPageButtonList.GuiSlideEntry(178, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.dioriteCount), new GuiPageButtonList.GuiSlideEntry(179, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.dioriteMinHeight), new GuiPageButtonList.GuiSlideEntry(180, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.dioriteMaxHeight), new GuiPageButtonList.GuiLabelEntry(420, I18n.format("tile.stone.andesite.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(181, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.andesiteSize), new GuiPageButtonList.GuiSlideEntry(182, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.andesiteCount), new GuiPageButtonList.GuiSlideEntry(183, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.andesiteMinHeight), new GuiPageButtonList.GuiSlideEntry(184, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.andesiteMaxHeight), new GuiPageButtonList.GuiLabelEntry(421, I18n.format("tile.oreCoal.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(185, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.coalSize), new GuiPageButtonList.GuiSlideEntry(186, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.coalCount), new GuiPageButtonList.GuiSlideEntry(187, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.coalMinHeight), new GuiPageButtonList.GuiSlideEntry(189, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.coalMaxHeight), new GuiPageButtonList.GuiLabelEntry(422, I18n.format("tile.oreIron.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(190, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.ironSize), new GuiPageButtonList.GuiSlideEntry(191, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.ironCount), new GuiPageButtonList.GuiSlideEntry(192, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.ironMinHeight), new GuiPageButtonList.GuiSlideEntry(193, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.ironMaxHeight), new GuiPageButtonList.GuiLabelEntry(423, I18n.format("tile.oreGold.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(194, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.goldSize), new GuiPageButtonList.GuiSlideEntry(195, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.goldCount), new GuiPageButtonList.GuiSlideEntry(196, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.goldMinHeight), new GuiPageButtonList.GuiSlideEntry(197, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.goldMaxHeight), new GuiPageButtonList.GuiLabelEntry(424, I18n.format("tile.oreRedstone.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(198, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.redstoneSize), new GuiPageButtonList.GuiSlideEntry(199, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.redstoneCount), new GuiPageButtonList.GuiSlideEntry(200, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.redstoneMinHeight), new GuiPageButtonList.GuiSlideEntry(201, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.redstoneMaxHeight), new GuiPageButtonList.GuiLabelEntry(425, I18n.format("tile.oreDiamond.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(202, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.diamondSize), new GuiPageButtonList.GuiSlideEntry(203, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.diamondCount), new GuiPageButtonList.GuiSlideEntry(204, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.diamondMinHeight), new GuiPageButtonList.GuiSlideEntry(205, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.diamondMaxHeight), new GuiPageButtonList.GuiLabelEntry(426, I18n.format("tile.oreLapis.name", new Object[0]), false), null, new GuiPageButtonList.GuiSlideEntry(206, I18n.format("createWorld.customize.custom.size", new Object[0]), false, this, 1.0F, 50.0F, (float)this.factory2.lapisSize), new GuiPageButtonList.GuiSlideEntry(207, I18n.format("createWorld.customize.custom.count", new Object[0]), false, this, 0.0F, 40.0F, (float)this.factory2.lapisCount), new GuiPageButtonList.GuiSlideEntry(208, I18n.format("createWorld.customize.custom.center", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.lapisCenterHeight), new GuiPageButtonList.GuiSlideEntry(209, I18n.format("createWorld.customize.custom.spread", new Object[0]), false, this, 0.0F, 255.0F, (float)this.factory2.lapisSpread)};
        GuiPageButtonList.GuiListEntry[] aguipagebuttonlist$guilistentry2 = new GuiPageButtonList.GuiListEntry[] {new GuiPageButtonList.GuiSlideEntry(100, I18n.format("createWorld.customize.custom.mainNoiseScaleX", new Object[0]), false, this, 1.0F, 5000.0F, this.factory2.mainNoiseScaleX), new GuiPageButtonList.GuiSlideEntry(101, I18n.format("createWorld.customize.custom.mainNoiseScaleY", new Object[0]), false, this, 1.0F, 5000.0F, this.factory2.mainNoiseScaleY), new GuiPageButtonList.GuiSlideEntry(102, I18n.format("createWorld.customize.custom.mainNoiseScaleZ", new Object[0]), false, this, 1.0F, 5000.0F, this.factory2.mainNoiseScaleZ), new GuiPageButtonList.GuiSlideEntry(103, I18n.format("createWorld.customize.custom.depthNoiseScaleX", new Object[0]), false, this, 1.0F, 2000.0F, this.factory2.depthNoiseScaleX), new GuiPageButtonList.GuiSlideEntry(104, I18n.format("createWorld.customize.custom.depthNoiseScaleZ", new Object[0]), false, this, 1.0F, 2000.0F, this.factory2.depthNoiseScaleZ), new GuiPageButtonList.GuiSlideEntry(105, I18n.format("createWorld.customize.custom.depthNoiseScaleExponent", new Object[0]), false, this, 0.01F, 20.0F, this.factory2.depthNoiseScaleExponent), new GuiPageButtonList.GuiSlideEntry(106, I18n.format("createWorld.customize.custom.baseSize", new Object[0]), false, this, 1.0F, 25.0F, this.factory2.baseSize), new GuiPageButtonList.GuiSlideEntry(107, I18n.format("createWorld.customize.custom.coordinateScale", new Object[0]), false, this, 1.0F, 6000.0F, this.factory2.coordinateScale), new GuiPageButtonList.GuiSlideEntry(108, I18n.format("createWorld.customize.custom.heightScale", new Object[0]), false, this, 1.0F, 6000.0F, this.factory2.heightScale), new GuiPageButtonList.GuiSlideEntry(109, I18n.format("createWorld.customize.custom.stretchY", new Object[0]), false, this, 0.01F, 50.0F, this.factory2.stretchY), new GuiPageButtonList.GuiSlideEntry(110, I18n.format("createWorld.customize.custom.upperLimitScale", new Object[0]), false, this, 1.0F, 5000.0F, this.factory2.upperLimitScale), new GuiPageButtonList.GuiSlideEntry(111, I18n.format("createWorld.customize.custom.lowerLimitScale", new Object[0]), false, this, 1.0F, 5000.0F, this.factory2.lowerLimitScale), new GuiPageButtonList.GuiSlideEntry(112, I18n.format("createWorld.customize.custom.biomeDepthWeight", new Object[0]), false, this, 1.0F, 20.0F, this.factory2.biomeDepthWeight), new GuiPageButtonList.GuiSlideEntry(113, I18n.format("createWorld.customize.custom.biomeDepthOffset", new Object[0]), false, this, 0.0F, 20.0F, this.factory2.biomeDepthOffset), new GuiPageButtonList.GuiSlideEntry(114, I18n.format("createWorld.customize.custom.biomeScaleWeight", new Object[0]), false, this, 1.0F, 20.0F, this.factory2.biomeScaleWeight), new GuiPageButtonList.GuiSlideEntry(115, I18n.format("createWorld.customize.custom.biomeScaleOffset", new Object[0]), false, this, 0.0F, 20.0F, this.factory2.biomeScaleOffset)};
        GuiPageButtonList.GuiListEntry[] aguipagebuttonlist$guilistentry3 = new GuiPageButtonList.GuiListEntry[] {new GuiPageButtonList.GuiLabelEntry(400, I18n.format("createWorld.customize.custom.mainNoiseScaleX", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(132, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.mainNoiseScaleX)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(401, I18n.format("createWorld.customize.custom.mainNoiseScaleY", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(133, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.mainNoiseScaleY)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(402, I18n.format("createWorld.customize.custom.mainNoiseScaleZ", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(134, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.mainNoiseScaleZ)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(403, I18n.format("createWorld.customize.custom.depthNoiseScaleX", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(135, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.depthNoiseScaleX)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(404, I18n.format("createWorld.customize.custom.depthNoiseScaleZ", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(136, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.depthNoiseScaleZ)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(405, I18n.format("createWorld.customize.custom.depthNoiseScaleExponent", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(137, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.depthNoiseScaleExponent)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(406, I18n.format("createWorld.customize.custom.baseSize", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(138, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.baseSize)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(407, I18n.format("createWorld.customize.custom.coordinateScale", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(139, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.coordinateScale)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(408, I18n.format("createWorld.customize.custom.heightScale", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(140, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.heightScale)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(409, I18n.format("createWorld.customize.custom.stretchY", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(141, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.stretchY)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(410, I18n.format("createWorld.customize.custom.upperLimitScale", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(142, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.upperLimitScale)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(411, I18n.format("createWorld.customize.custom.lowerLimitScale", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(143, String.format("%5.3f", new Object[]{Float.valueOf(this.factory2.lowerLimitScale)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(412, I18n.format("createWorld.customize.custom.biomeDepthWeight", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(144, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.biomeDepthWeight)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(413, I18n.format("createWorld.customize.custom.biomeDepthOffset", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(145, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.biomeDepthOffset)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(414, I18n.format("createWorld.customize.custom.biomeScaleWeight", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(146, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.biomeScaleWeight)}), false, this.predicate), new GuiPageButtonList.GuiLabelEntry(415, I18n.format("createWorld.customize.custom.biomeScaleOffset", new Object[0]) + ":", false), new GuiPageButtonList.EditBoxEntry(147, String.format("%2.3f", new Object[]{Float.valueOf(this.factory2.biomeScaleOffset)}), false, this.predicate)};
        this.guiPageButtonList = new GuiPageButtonList(this.mc, this.width, this.height, 32, this.height - 32, 25, this, new GuiPageButtonList.GuiListEntry[][] {aguipagebuttonlist$guilistentry, aguipagebuttonlist$guilistentry1, aguipagebuttonlist$guilistentry2, aguipagebuttonlist$guilistentry3});

        for (int i = 0; i < 4; ++i)
        {
            this.textValueArray[i] = I18n.format("createWorld.customize.custom.page" + i, new Object[0]);
        }

        this.handleAction4();
    }

    public String fetchString()
    {
        return this.factory2.toString().replace("\n", "");
    }

    public void applyString(String str)
    {
        if (str != null && str.length() != 0)
        {
            this.factory2 = ChunkProviderSettings.Factory.jsonToFactory(str);
        }
        else
        {
            this.factory2 = new ChunkProviderSettings.Factory();
        }
    }

    public void processInt(int value, String str)
    {
        float f = 0.0F;

        try
        {
            f = Float.parseFloat(str);
        }
        catch (NumberFormatException numberformatexception)
        {
            ;
        }

        float f1 = 0.0F;

        switch (value)
        {
            case 132:
                f1 = this.factory2.mainNoiseScaleX = MathHelper.clamp_float(f, 1.0F, 5000.0F);
                break;

            case 133:
                f1 = this.factory2.mainNoiseScaleY = MathHelper.clamp_float(f, 1.0F, 5000.0F);
                break;

            case 134:
                f1 = this.factory2.mainNoiseScaleZ = MathHelper.clamp_float(f, 1.0F, 5000.0F);
                break;

            case 135:
                f1 = this.factory2.depthNoiseScaleX = MathHelper.clamp_float(f, 1.0F, 2000.0F);
                break;

            case 136:
                f1 = this.factory2.depthNoiseScaleZ = MathHelper.clamp_float(f, 1.0F, 2000.0F);
                break;

            case 137:
                f1 = this.factory2.depthNoiseScaleExponent = MathHelper.clamp_float(f, 0.01F, 20.0F);
                break;

            case 138:
                f1 = this.factory2.baseSize = MathHelper.clamp_float(f, 1.0F, 25.0F);
                break;

            case 139:
                f1 = this.factory2.coordinateScale = MathHelper.clamp_float(f, 1.0F, 6000.0F);
                break;

            case 140:
                f1 = this.factory2.heightScale = MathHelper.clamp_float(f, 1.0F, 6000.0F);
                break;

            case 141:
                f1 = this.factory2.stretchY = MathHelper.clamp_float(f, 0.01F, 50.0F);
                break;

            case 142:
                f1 = this.factory2.upperLimitScale = MathHelper.clamp_float(f, 1.0F, 5000.0F);
                break;

            case 143:
                f1 = this.factory2.lowerLimitScale = MathHelper.clamp_float(f, 1.0F, 5000.0F);
                break;

            case 144:
                f1 = this.factory2.biomeDepthWeight = MathHelper.clamp_float(f, 1.0F, 20.0F);
                break;

            case 145:
                f1 = this.factory2.biomeDepthOffset = MathHelper.clamp_float(f, 0.0F, 20.0F);
                break;

            case 146:
                f1 = this.factory2.biomeScaleWeight = MathHelper.clamp_float(f, 1.0F, 20.0F);
                break;

            case 147:
                f1 = this.factory2.biomeScaleOffset = MathHelper.clamp_float(f, 0.0F, 20.0F);
        }

        if (f1 != f && f != 0.0F)
        {
            ((GuiTextField)this.guiPageButtonList.computeGuiFromInt(value)).setText(this.computeStringFromInt(value, f1));
        }

        ((GuiSlider)this.guiPageButtonList.computeGuiFromInt(value - 132 + 100)).processFloat(f1, false);

        if (!this.factory2.equals(this.factory))
        {
            this.applyFlag(true);
        }
    }

    private void applyFlag(boolean enabledFlag)
    {
        this.enabledFlag = enabledFlag;
        this.guiButton3.enabled = enabledFlag;
    }

    public String getText(int id, String name, float value)
    {
        return name + ": " + this.computeStringFromInt(id, value);
    }

    private String computeStringFromInt(int value, float amountF)
    {
        switch (value)
        {
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 107:
            case 108:
            case 110:
            case 111:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 139:
            case 140:
            case 142:
            case 143:
                return String.format("%5.3f", new Object[] {Float.valueOf(amountF)});

            case 105:
            case 106:
            case 109:
            case 112:
            case 113:
            case 114:
            case 115:
            case 137:
            case 138:
            case 141:
            case 144:
            case 145:
            case 146:
            case 147:
                return String.format("%2.3f", new Object[] {Float.valueOf(amountF)});

            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case 160:
            case 161:
            default:
                return String.format("%d", new Object[] {Integer.valueOf((int)amountF)});

            case 162:
                if (amountF < 0.0F)
                {
                    return I18n.format("gui.all", new Object[0]);
                }
                else if ((int)amountF >= BiomeGenBase.hell.biomeID)
                {
                    BiomeGenBase biomegenbase1 = BiomeGenBase.getBiomeGenArray()[(int)amountF + 2];
                    return biomegenbase1 != null ? biomegenbase1.biomeName : "?";
                }
                else
                {
                    BiomeGenBase biomegenbase = BiomeGenBase.getBiomeGenArray()[(int)amountF];
                    return biomegenbase != null ? biomegenbase.biomeName : "?";
                }
        }
    }

    public void processInt2(int value, boolean enabled)
    {
        switch (value)
        {
            case 148:
                this.factory2.useCaves = enabled;
                break;

            case 149:
                this.factory2.useDungeons = enabled;
                break;

            case 150:
                this.factory2.useStrongholds = enabled;
                break;

            case 151:
                this.factory2.useVillages = enabled;
                break;

            case 152:
                this.factory2.useMineShafts = enabled;
                break;

            case 153:
                this.factory2.useTemples = enabled;
                break;

            case 154:
                this.factory2.useRavines = enabled;
                break;

            case 155:
                this.factory2.useWaterLakes = enabled;
                break;

            case 156:
                this.factory2.useLavaLakes = enabled;
                break;

            case 161:
                this.factory2.useLavaOceans = enabled;
                break;

            case 210:
                this.factory2.useMonuments = enabled;
        }

        if (!this.factory2.equals(this.factory))
        {
            this.applyFlag(true);
        }
    }

    public void onTick(int id, float value)
    {
        switch (id)
        {
            case 100:
                this.factory2.mainNoiseScaleX = value;
                break;

            case 101:
                this.factory2.mainNoiseScaleY = value;
                break;

            case 102:
                this.factory2.mainNoiseScaleZ = value;
                break;

            case 103:
                this.factory2.depthNoiseScaleX = value;
                break;

            case 104:
                this.factory2.depthNoiseScaleZ = value;
                break;

            case 105:
                this.factory2.depthNoiseScaleExponent = value;
                break;

            case 106:
                this.factory2.baseSize = value;
                break;

            case 107:
                this.factory2.coordinateScale = value;
                break;

            case 108:
                this.factory2.heightScale = value;
                break;

            case 109:
                this.factory2.stretchY = value;
                break;

            case 110:
                this.factory2.upperLimitScale = value;
                break;

            case 111:
                this.factory2.lowerLimitScale = value;
                break;

            case 112:
                this.factory2.biomeDepthWeight = value;
                break;

            case 113:
                this.factory2.biomeDepthOffset = value;
                break;

            case 114:
                this.factory2.biomeScaleWeight = value;
                break;

            case 115:
                this.factory2.biomeScaleOffset = value;

            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
            case 188:
            default:
                break;

            case 157:
                this.factory2.dungeonChance = (int)value;
                break;

            case 158:
                this.factory2.waterLakeChance = (int)value;
                break;

            case 159:
                this.factory2.lavaLakeChance = (int)value;
                break;

            case 160:
                this.factory2.seaLevel = (int)value;
                break;

            case 162:
                this.factory2.fixedBiome = (int)value;
                break;

            case 163:
                this.factory2.biomeSize = (int)value;
                break;

            case 164:
                this.factory2.riverSize = (int)value;
                break;

            case 165:
                this.factory2.dirtSize = (int)value;
                break;

            case 166:
                this.factory2.dirtCount = (int)value;
                break;

            case 167:
                this.factory2.dirtMinHeight = (int)value;
                break;

            case 168:
                this.factory2.dirtMaxHeight = (int)value;
                break;

            case 169:
                this.factory2.gravelSize = (int)value;
                break;

            case 170:
                this.factory2.gravelCount = (int)value;
                break;

            case 171:
                this.factory2.gravelMinHeight = (int)value;
                break;

            case 172:
                this.factory2.gravelMaxHeight = (int)value;
                break;

            case 173:
                this.factory2.graniteSize = (int)value;
                break;

            case 174:
                this.factory2.graniteCount = (int)value;
                break;

            case 175:
                this.factory2.graniteMinHeight = (int)value;
                break;

            case 176:
                this.factory2.graniteMaxHeight = (int)value;
                break;

            case 177:
                this.factory2.dioriteSize = (int)value;
                break;

            case 178:
                this.factory2.dioriteCount = (int)value;
                break;

            case 179:
                this.factory2.dioriteMinHeight = (int)value;
                break;

            case 180:
                this.factory2.dioriteMaxHeight = (int)value;
                break;

            case 181:
                this.factory2.andesiteSize = (int)value;
                break;

            case 182:
                this.factory2.andesiteCount = (int)value;
                break;

            case 183:
                this.factory2.andesiteMinHeight = (int)value;
                break;

            case 184:
                this.factory2.andesiteMaxHeight = (int)value;
                break;

            case 185:
                this.factory2.coalSize = (int)value;
                break;

            case 186:
                this.factory2.coalCount = (int)value;
                break;

            case 187:
                this.factory2.coalMinHeight = (int)value;
                break;

            case 189:
                this.factory2.coalMaxHeight = (int)value;
                break;

            case 190:
                this.factory2.ironSize = (int)value;
                break;

            case 191:
                this.factory2.ironCount = (int)value;
                break;

            case 192:
                this.factory2.ironMinHeight = (int)value;
                break;

            case 193:
                this.factory2.ironMaxHeight = (int)value;
                break;

            case 194:
                this.factory2.goldSize = (int)value;
                break;

            case 195:
                this.factory2.goldCount = (int)value;
                break;

            case 196:
                this.factory2.goldMinHeight = (int)value;
                break;

            case 197:
                this.factory2.goldMaxHeight = (int)value;
                break;

            case 198:
                this.factory2.redstoneSize = (int)value;
                break;

            case 199:
                this.factory2.redstoneCount = (int)value;
                break;

            case 200:
                this.factory2.redstoneMinHeight = (int)value;
                break;

            case 201:
                this.factory2.redstoneMaxHeight = (int)value;
                break;

            case 202:
                this.factory2.diamondSize = (int)value;
                break;

            case 203:
                this.factory2.diamondCount = (int)value;
                break;

            case 204:
                this.factory2.diamondMinHeight = (int)value;
                break;

            case 205:
                this.factory2.diamondMaxHeight = (int)value;
                break;

            case 206:
                this.factory2.lapisSize = (int)value;
                break;

            case 207:
                this.factory2.lapisCount = (int)value;
                break;

            case 208:
                this.factory2.lapisCenterHeight = (int)value;
                break;

            case 209:
                this.factory2.lapisSpread = (int)value;
        }

        if (id >= 100 && id < 116)
        {
            Gui gui = this.guiPageButtonList.computeGuiFromInt(id - 100 + 132);

            if (gui != null)
            {
                ((GuiTextField)gui).setText(this.computeStringFromInt(id, value));
            }
        }

        if (!this.factory2.equals(this.factory))
        {
            this.applyFlag(true);
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.enabled)
        {
            switch (button.id)
            {
                case 300:
                    this.guiCreateWorld.chunkProviderSettingsJson = this.factory2.toString();
                    this.mc.displayGuiScreen(this.guiCreateWorld);
                    break;

                case 301:
                    for (int i = 0; i < this.guiPageButtonList.getSize(); ++i)
                    {
                        GuiPageButtonList.GuiEntry guipagebuttonlist$guientry = this.guiPageButtonList.getListEntry(i);
                        Gui gui = guipagebuttonlist$guientry.getGui();

                        if (gui instanceof GuiButton)
                        {
                            GuiButton guibutton = (GuiButton)gui;

                            if (guibutton instanceof GuiSlider)
                            {
                                float f = ((GuiSlider)guibutton).getSliderPosition() * (0.75F + this.random.nextFloat() * 0.5F) + (this.random.nextFloat() * 0.1F - 0.05F);
                                ((GuiSlider)guibutton).applyFloat(MathHelper.clamp_float(f, 0.0F, 1.0F));
                            }
                            else if (guibutton instanceof GuiListButton)
                            {
                                ((GuiListButton)guibutton).applyFlag(this.random.nextBoolean());
                            }
                        }

                        Gui gui1 = guipagebuttonlist$guientry.getGui2();

                        if (gui1 instanceof GuiButton)
                        {
                            GuiButton guibutton1 = (GuiButton)gui1;

                            if (guibutton1 instanceof GuiSlider)
                            {
                                float f1 = ((GuiSlider)guibutton1).getSliderPosition() * (0.75F + this.random.nextFloat() * 0.5F) + (this.random.nextFloat() * 0.1F - 0.05F);
                                ((GuiSlider)guibutton1).applyFloat(MathHelper.clamp_float(f1, 0.0F, 1.0F));
                            }
                            else if (guibutton1 instanceof GuiListButton)
                            {
                                ((GuiListButton)guibutton1).applyFlag(this.random.nextBoolean());
                            }
                        }
                    }

                    return;

                case 302:
                    this.guiPageButtonList.handleAction3();
                    this.handleAction4();
                    break;

                case 303:
                    this.guiPageButtonList.handleAction4();
                    this.handleAction4();
                    break;

                case 304:
                    if (this.enabledFlag)
                    {
                        this.applyInt(304);
                    }

                    break;

                case 305:
                    this.mc.displayGuiScreen(new GuiScreenCustomizePresets(this));
                    break;

                case 306:
                    this.handleAction3();
                    break;

                case 307:
                    this.intValue = 0;
                    this.handleAction3();
            }
        }
    }

    private void handleAction2()
    {
        this.factory2.handleAction();
        this.handleAction();
        this.applyFlag(false);
    }

    private void applyInt(int intValue)
    {
        this.intValue = intValue;
        this.applyFlag2(true);
    }

    private void handleAction3() throws IOException
    {
        switch (this.intValue)
        {
            case 300:
                this.actionPerformed((GuiListButton)this.guiPageButtonList.computeGuiFromInt(300));
                break;

            case 304:
                this.handleAction2();
        }

        this.intValue = 0;
        this.enabledFlag2 = true;
        this.applyFlag2(false);
    }

    private void applyFlag2(boolean enabled)
    {
        this.guiButton6.visible = enabled;
        this.guiButton7.visible = enabled;
        this.guiButton2.enabled = !enabled;
        this.guiButton.enabled = !enabled;
        this.guiButton4.enabled = !enabled;
        this.guiButton5.enabled = !enabled;
        this.guiButton3.enabled = this.enabledFlag && !enabled;
        this.guiButton8.enabled = !enabled;
        this.guiPageButtonList.applyFlag(!enabled);
    }

    private void handleAction4()
    {
        this.guiButton4.enabled = this.guiPageButtonList.getIntValue2() != 0;
        this.guiButton5.enabled = this.guiPageButtonList.getIntValue2() != this.guiPageButtonList.fetchInt() - 1;
        this.pageText = I18n.format("book.pageIndicator", new Object[] {Integer.valueOf(this.guiPageButtonList.getIntValue2() + 1), Integer.valueOf(this.guiPageButtonList.fetchInt())});
        this.basicSettingsText = this.textValueArray[this.guiPageButtonList.getIntValue2()];
        this.guiButton2.enabled = this.guiPageButtonList.getIntValue2() != this.guiPageButtonList.fetchInt() - 1;
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
        super.keyTyped(typedChar, keyCode);

        if (this.intValue == 0)
        {
            switch (keyCode)
            {
                case 200:
                    this.applyFloat(1.0F);
                    break;

                case 208:
                    this.applyFloat(-1.0F);
                    break;

                default:
                    this.guiPageButtonList.processChar(typedChar, keyCode);
            }
        }
    }

    private void applyFloat(float amountF)
    {
        Gui gui = this.guiPageButtonList.getGui3();

        if (gui instanceof GuiTextField)
        {
            float f = amountF;

            if (GuiScreen.isShiftKeyDown())
            {
                f = amountF * 0.1F;

                if (GuiScreen.isCtrlKeyDown())
                {
                    f *= 0.1F;
                }
            }
            else if (GuiScreen.isCtrlKeyDown())
            {
                f = amountF * 10.0F;

                if (GuiScreen.isAltKeyDown())
                {
                    f *= 10.0F;
                }
            }

            GuiTextField guitextfield = (GuiTextField)gui;
            Float f1 = Floats.tryParse(guitextfield.getText());

            if (f1 != null)
            {
                f1 = Float.valueOf(f1.floatValue() + f);
                int i = guitextfield.getId();
                String s = this.computeStringFromInt(guitextfield.getId(), f1.floatValue());
                guitextfield.setText(s);
                this.processInt(i, s);
            }
        }
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        super.mouseClicked(mouseX, mouseY, mouseButton);

        if (this.intValue == 0 && !this.enabledFlag2)
        {
            this.guiPageButtonList.mouseClicked(mouseX, mouseY, mouseButton);
        }
    }

    public void mouseReleased(int mouseX, int mouseY, int state)
    {
        super.mouseReleased(mouseX, mouseY, state);

        if (this.enabledFlag2)
        {
            this.enabledFlag2 = false;
        }
        else if (this.intValue == 0)
        {
            this.guiPageButtonList.mouseReleased(mouseX, mouseY, state);
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.guiPageButtonList.drawScreen(mouseX, mouseY, partialTicks);
        this.drawCenteredString(this.fontRendererObj, this.customizeWorldText, this.width / 2, 2, 16777215);
        this.drawCenteredString(this.fontRendererObj, this.pageText, this.width / 2, 12, 16777215);
        this.drawCenteredString(this.fontRendererObj, this.basicSettingsText, this.width / 2, 22, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);

        if (this.intValue != 0)
        {
            drawRect(0, 0, this.width, this.height, Integer.MIN_VALUE);
            this.drawHorizontalLine(this.width / 2 - 91, this.width / 2 + 90, 99, -2039584);
            this.drawHorizontalLine(this.width / 2 - 91, this.width / 2 + 90, 185, -6250336);
            this.drawVerticalLine(this.width / 2 - 91, 99, 185, -2039584);
            this.drawVerticalLine(this.width / 2 + 90, 99, 185, -6250336);
            float f = 85.0F;
            float f1 = 180.0F;
            GlStateManager.disableLighting();
            GlStateManager.disableFog();
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            this.mc.getTextureManager().bindTexture(optionsBackground);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            float f2 = 32.0F;
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            worldrenderer.pos((double)(this.width / 2 - 90), 185.0D, 0.0D).tex(0.0D, 2.65625D).color(64, 64, 64, 64).endVertex();
            worldrenderer.pos((double)(this.width / 2 + 90), 185.0D, 0.0D).tex(5.625D, 2.65625D).color(64, 64, 64, 64).endVertex();
            worldrenderer.pos((double)(this.width / 2 + 90), 100.0D, 0.0D).tex(5.625D, 0.0D).color(64, 64, 64, 64).endVertex();
            worldrenderer.pos((double)(this.width / 2 - 90), 100.0D, 0.0D).tex(0.0D, 0.0D).color(64, 64, 64, 64).endVertex();
            tessellator.draw();
            this.drawCenteredString(this.fontRendererObj, I18n.format("createWorld.customize.custom.confirmTitle", new Object[0]), this.width / 2, 105, 16777215);
            this.drawCenteredString(this.fontRendererObj, I18n.format("createWorld.customize.custom.confirm1", new Object[0]), this.width / 2, 125, 16777215);
            this.drawCenteredString(this.fontRendererObj, I18n.format("createWorld.customize.custom.confirm2", new Object[0]), this.width / 2, 135, 16777215);
            this.guiButton6.drawButton(this.mc, mouseX, mouseY);
            this.guiButton7.drawButton(this.mc, mouseX, mouseY);
        }
    }
}
