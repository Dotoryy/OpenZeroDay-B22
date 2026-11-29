package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.FlatLayerInfo;
import org.lwjgl.input.Keyboard;

public class GuiFlatPresets extends GuiScreen
{
    private static final List<GuiFlatPresets.LayerItem> FLAT_WORLD_PRESETS = Lists.<GuiFlatPresets.LayerItem>newArrayList();
    private final GuiCreateFlatWorld parentScreen;
    private String presetsTitle;
    private String presetsShare;
    private String textValue;
    private GuiFlatPresets.ListSlot listSlot;
    private GuiButton guiButton;
    private GuiTextField guiTextField;

    public GuiFlatPresets(GuiCreateFlatWorld parentScreen)
    {
        this.parentScreen = parentScreen;
    }

    public void initGui()
    {
        this.buttonList.clear();
        Keyboard.enableRepeatEvents(true);
        this.presetsTitle = I18n.format("createWorld.customize.presets.title", new Object[0]);
        this.presetsShare = I18n.format("createWorld.customize.presets.share", new Object[0]);
        this.textValue = I18n.format("createWorld.customize.presets.list", new Object[0]);
        this.guiTextField = new GuiTextField(2, this.fontRendererObj, 50, 40, this.width - 100, 20);
        this.listSlot = new GuiFlatPresets.ListSlot();
        this.guiTextField.setMaxStringLength(1230);
        this.guiTextField.setText(this.parentScreen.fetchString());
        this.buttonList.add(this.guiButton = new GuiButton(0, this.width / 2 - 155, this.height - 28, 150, 20, I18n.format("createWorld.customize.presets.select", new Object[0])));
        this.buttonList.add(new GuiButton(1, this.width / 2 + 5, this.height - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        this.handleAction();
    }

    public void handleMouseInput() throws IOException
    {
        super.handleMouseInput();
        this.listSlot.handleMouseInput();
    }

    public void onGuiClosed()
    {
        Keyboard.enableRepeatEvents(false);
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
        if (!this.guiTextField.textboxKeyTyped(typedChar, keyCode))
        {
            super.keyTyped(typedChar, keyCode);
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.id == 0 && this.checkState())
        {
            this.parentScreen.applyString(this.guiTextField.getText());
            this.mc.displayGuiScreen(this.parentScreen);
        }
        else if (button.id == 1)
        {
            this.mc.displayGuiScreen(this.parentScreen);
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.listSlot.drawScreen(mouseX, mouseY, partialTicks);
        this.drawCenteredString(this.fontRendererObj, this.presetsTitle, this.width / 2, 8, 16777215);
        this.drawString(this.fontRendererObj, this.presetsShare, 50, 30, 10526880);
        this.drawString(this.fontRendererObj, this.textValue, 50, 70, 10526880);
        this.guiTextField.drawTextBox();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    public void updateScreen()
    {
        this.guiTextField.updateCursorCounter();
        super.updateScreen();
    }

    public void handleAction()
    {
        boolean flag = this.checkState();
        this.guiButton.enabled = flag;
    }

    private boolean checkState()
    {
        return this.listSlot.intValue > -1 && this.listSlot.intValue < FLAT_WORLD_PRESETS.size() || this.guiTextField.getText().length() > 1;
    }

    private static void processString(String str, Item item, BiomeGenBase biomeGenBase, FlatLayerInfo... flatLayerInfoArray)
    {
        processString3(str, item, 0, biomeGenBase, (List<String>)null, flatLayerInfoArray);
    }

    private static void processString2(String str, Item item, BiomeGenBase biomeGenBase, List<String> list, FlatLayerInfo... flatLayerInfoArray)
    {
        processString3(str, item, 0, biomeGenBase, list, flatLayerInfoArray);
    }

    private static void processString3(String str, Item item, int value, BiomeGenBase biomeGenBase, List<String> list, FlatLayerInfo... flatLayerInfoArray)
    {
        FlatGeneratorInfo flatgeneratorinfo = new FlatGeneratorInfo();

        for (int i = flatLayerInfoArray.length - 1; i >= 0; --i)
        {
            flatgeneratorinfo.getFlatLayers().add(flatLayerInfoArray[i]);
        }

        flatgeneratorinfo.setBiome(biomeGenBase.biomeID);
        flatgeneratorinfo.handleAction();

        if (list != null)
        {
            for (String s : list)
            {
                flatgeneratorinfo.getWorldFeatures().put(s, Maps.<String, String>newHashMap());
            }
        }

        FLAT_WORLD_PRESETS.add(new GuiFlatPresets.LayerItem(item, value, str, flatgeneratorinfo.toString()));
    }

    static
    {
        processString2("Classic Flat", Item.getItemFromBlock(Blocks.grass), BiomeGenBase.plains, Arrays.<String>asList(new String[] {"village"}), new FlatLayerInfo[] {new FlatLayerInfo(1, Blocks.grass), new FlatLayerInfo(2, Blocks.dirt), new FlatLayerInfo(1, Blocks.bedrock)});
        processString2("Tunnelers\' Dream", Item.getItemFromBlock(Blocks.stone), BiomeGenBase.extremeHills, Arrays.<String>asList(new String[] {"biome_1", "dungeon", "decoration", "stronghold", "mineshaft"}), new FlatLayerInfo[] {new FlatLayerInfo(1, Blocks.grass), new FlatLayerInfo(5, Blocks.dirt), new FlatLayerInfo(230, Blocks.stone), new FlatLayerInfo(1, Blocks.bedrock)});
        processString2("Water World", Items.water_bucket, BiomeGenBase.deepOcean, Arrays.<String>asList(new String[] {"biome_1", "oceanmonument"}), new FlatLayerInfo[] {new FlatLayerInfo(90, Blocks.water), new FlatLayerInfo(5, Blocks.sand), new FlatLayerInfo(5, Blocks.dirt), new FlatLayerInfo(5, Blocks.stone), new FlatLayerInfo(1, Blocks.bedrock)});
        processString3("Overworld", Item.getItemFromBlock(Blocks.tallgrass), BlockTallGrass.EnumType.GRASS.getMeta(), BiomeGenBase.plains, Arrays.<String>asList(new String[] {"village", "biome_1", "decoration", "stronghold", "mineshaft", "dungeon", "lake", "lava_lake"}), new FlatLayerInfo[] {new FlatLayerInfo(1, Blocks.grass), new FlatLayerInfo(3, Blocks.dirt), new FlatLayerInfo(59, Blocks.stone), new FlatLayerInfo(1, Blocks.bedrock)});
        processString2("Snowy Kingdom", Item.getItemFromBlock(Blocks.snow_layer), BiomeGenBase.icePlains, Arrays.<String>asList(new String[] {"village", "biome_1"}), new FlatLayerInfo[] {new FlatLayerInfo(1, Blocks.snow_layer), new FlatLayerInfo(1, Blocks.grass), new FlatLayerInfo(3, Blocks.dirt), new FlatLayerInfo(59, Blocks.stone), new FlatLayerInfo(1, Blocks.bedrock)});
        processString2("Bottomless Pit", Items.feather, BiomeGenBase.plains, Arrays.<String>asList(new String[] {"village", "biome_1"}), new FlatLayerInfo[] {new FlatLayerInfo(1, Blocks.grass), new FlatLayerInfo(3, Blocks.dirt), new FlatLayerInfo(2, Blocks.cobblestone)});
        processString2("Desert", Item.getItemFromBlock(Blocks.sand), BiomeGenBase.desert, Arrays.<String>asList(new String[] {"village", "biome_1", "decoration", "stronghold", "mineshaft", "dungeon"}), new FlatLayerInfo[] {new FlatLayerInfo(8, Blocks.sand), new FlatLayerInfo(52, Blocks.sandstone), new FlatLayerInfo(3, Blocks.stone), new FlatLayerInfo(1, Blocks.bedrock)});
        processString("Redstone Ready", Items.redstone, BiomeGenBase.desert, new FlatLayerInfo[] {new FlatLayerInfo(52, Blocks.sandstone), new FlatLayerInfo(3, Blocks.stone), new FlatLayerInfo(1, Blocks.bedrock)});
    }

    static class LayerItem
    {
        public Item item;
        public int intValue;
        public String textValue;
        public String textValue2;

        public LayerItem(Item item, int intValue, String textValue, String textValue2)
        {
            this.item = item;
            this.intValue = intValue;
            this.textValue = textValue;
            this.textValue2 = textValue2;
        }
    }

    class ListSlot extends GuiSlot
    {
        public int intValue = -1;

        public ListSlot()
        {
            super(GuiFlatPresets.this.mc, GuiFlatPresets.this.width, GuiFlatPresets.this.height, 80, GuiFlatPresets.this.height - 37, 24);
        }

        private void processInt3(int value, int value2, Item item, int value3)
        {
            this.processInt4(value + 1, value2 + 1);
            GlStateManager.enableRescaleNormal();
            RenderHelper.enableGUIStandardItemLighting();
            GuiFlatPresets.this.itemRender.renderItemIntoGUI(new ItemStack(item, 1, value3), value + 2, value2 + 2);
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
        }

        private void processInt4(int value, int value2)
        {
            this.processInt5(value, value2, 0, 0);
        }

        private void processInt5(int value, int value2, int value3, int value4)
        {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(Gui.statIcons);
            float f = 0.0078125F;
            float f1 = 0.0078125F;
            int i = 18;
            int j = 18;
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldrenderer.pos((double)(value + 0), (double)(value2 + 18), (double)GuiFlatPresets.this.zLevel).tex((double)((float)(value3 + 0) * 0.0078125F), (double)((float)(value4 + 18) * 0.0078125F)).endVertex();
            worldrenderer.pos((double)(value + 18), (double)(value2 + 18), (double)GuiFlatPresets.this.zLevel).tex((double)((float)(value3 + 18) * 0.0078125F), (double)((float)(value4 + 18) * 0.0078125F)).endVertex();
            worldrenderer.pos((double)(value + 18), (double)(value2 + 0), (double)GuiFlatPresets.this.zLevel).tex((double)((float)(value3 + 18) * 0.0078125F), (double)((float)(value4 + 0) * 0.0078125F)).endVertex();
            worldrenderer.pos((double)(value + 0), (double)(value2 + 0), (double)GuiFlatPresets.this.zLevel).tex((double)((float)(value3 + 0) * 0.0078125F), (double)((float)(value4 + 0) * 0.0078125F)).endVertex();
            tessellator.draw();
        }

        protected int getSize()
        {
            return GuiFlatPresets.FLAT_WORLD_PRESETS.size();
        }

        protected void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY)
        {
            this.intValue = slotIndex;
            GuiFlatPresets.this.handleAction();
            GuiFlatPresets.this.guiTextField.setText(((GuiFlatPresets.LayerItem)GuiFlatPresets.FLAT_WORLD_PRESETS.get(GuiFlatPresets.this.listSlot.intValue)).textValue2);
        }

        protected boolean isSelected(int slotIndex)
        {
            return slotIndex == this.intValue;
        }

        protected void drawBackground()
        {
        }

        protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
        {
            GuiFlatPresets.LayerItem guiflatpresets$layeritem = (GuiFlatPresets.LayerItem)GuiFlatPresets.FLAT_WORLD_PRESETS.get(entryID);
            this.processInt3(srcY, srcZ, guiflatpresets$layeritem.item, guiflatpresets$layeritem.intValue);
            GuiFlatPresets.this.fontRendererObj.drawString(guiflatpresets$layeritem.textValue, srcY + 18 + 5, srcZ + 6, 16777215);
        }
    }
}
