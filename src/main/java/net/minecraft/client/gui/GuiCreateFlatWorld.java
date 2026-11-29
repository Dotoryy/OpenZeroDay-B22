package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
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
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.FlatLayerInfo;

public class GuiCreateFlatWorld extends GuiScreen
{
    private final GuiCreateWorld createWorldGui;
    private FlatGeneratorInfo theFlatGeneratorInfo = FlatGeneratorInfo.getDefaultFlatGenerator();
    private String flatWorldTitle;
    private String textValue;
    private String textValue2;
    private GuiCreateFlatWorld.Details createFlatWorldListSlotGui;
    private GuiButton guiButton;
    private GuiButton guiButton2;
    private GuiButton guiButton3;

    public GuiCreateFlatWorld(GuiCreateWorld createWorldGuiIn, String str)
    {
        this.createWorldGui = createWorldGuiIn;
        this.applyString(str);
    }

    public String fetchString()
    {
        return this.theFlatGeneratorInfo.toString();
    }

    public void applyString(String str)
    {
        this.theFlatGeneratorInfo = FlatGeneratorInfo.createFlatGeneratorFromString(str);
    }

    public void initGui()
    {
        this.buttonList.clear();
        this.flatWorldTitle = I18n.format("createWorld.customize.flat.title", new Object[0]);
        this.textValue = I18n.format("createWorld.customize.flat.tile", new Object[0]);
        this.textValue2 = I18n.format("createWorld.customize.flat.height", new Object[0]);
        this.createFlatWorldListSlotGui = new GuiCreateFlatWorld.Details();
        this.buttonList.add(this.guiButton = new GuiButton(2, this.width / 2 - 154, this.height - 52, 100, 20, I18n.format("createWorld.customize.flat.addLayer", new Object[0]) + " (NYI)"));
        this.buttonList.add(this.guiButton2 = new GuiButton(3, this.width / 2 - 50, this.height - 52, 100, 20, I18n.format("createWorld.customize.flat.editLayer", new Object[0]) + " (NYI)"));
        this.buttonList.add(this.guiButton3 = new GuiButton(4, this.width / 2 - 155, this.height - 52, 150, 20, I18n.format("createWorld.customize.flat.removeLayer", new Object[0])));
        this.buttonList.add(new GuiButton(0, this.width / 2 - 155, this.height - 28, 150, 20, I18n.format("gui.done", new Object[0])));
        this.buttonList.add(new GuiButton(5, this.width / 2 + 5, this.height - 52, 150, 20, I18n.format("createWorld.customize.presets", new Object[0])));
        this.buttonList.add(new GuiButton(1, this.width / 2 + 5, this.height - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        this.guiButton.visible = this.guiButton2.visible = false;
        this.theFlatGeneratorInfo.handleAction();
        this.handleAction();
    }

    public void handleMouseInput() throws IOException
    {
        super.handleMouseInput();
        this.createFlatWorldListSlotGui.handleMouseInput();
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        int i = this.theFlatGeneratorInfo.getFlatLayers().size() - this.createFlatWorldListSlotGui.intValue - 1;

        if (button.id == 1)
        {
            this.mc.displayGuiScreen(this.createWorldGui);
        }
        else if (button.id == 0)
        {
            this.createWorldGui.chunkProviderSettingsJson = this.fetchString();
            this.mc.displayGuiScreen(this.createWorldGui);
        }
        else if (button.id == 5)
        {
            this.mc.displayGuiScreen(new GuiFlatPresets(this));
        }
        else if (button.id == 4 && this.checkState())
        {
            this.theFlatGeneratorInfo.getFlatLayers().remove(i);
            this.createFlatWorldListSlotGui.intValue = Math.min(this.createFlatWorldListSlotGui.intValue, this.theFlatGeneratorInfo.getFlatLayers().size() - 1);
        }

        this.theFlatGeneratorInfo.handleAction();
        this.handleAction();
    }

    public void handleAction()
    {
        boolean flag = this.checkState();
        this.guiButton3.enabled = flag;
        this.guiButton2.enabled = flag;
        this.guiButton2.enabled = false;
        this.guiButton.enabled = false;
    }

    private boolean checkState()
    {
        return this.createFlatWorldListSlotGui.intValue > -1 && this.createFlatWorldListSlotGui.intValue < this.theFlatGeneratorInfo.getFlatLayers().size();
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.createFlatWorldListSlotGui.drawScreen(mouseX, mouseY, partialTicks);
        this.drawCenteredString(this.fontRendererObj, this.flatWorldTitle, this.width / 2, 8, 16777215);
        int i = this.width / 2 - 92 - 16;
        this.drawString(this.fontRendererObj, this.textValue, i, 32, 16777215);
        this.drawString(this.fontRendererObj, this.textValue2, i + 2 + 213 - this.fontRendererObj.getStringWidth(this.textValue2), 32, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    class Details extends GuiSlot
    {
        public int intValue = -1;

        public Details()
        {
            super(GuiCreateFlatWorld.this.mc, GuiCreateFlatWorld.this.width, GuiCreateFlatWorld.this.height, 43, GuiCreateFlatWorld.this.height - 60, 24);
        }

        private void processInt3(int value, int value2, ItemStack itemStack)
        {
            this.processInt4(value + 1, value2 + 1);
            GlStateManager.enableRescaleNormal();

            if (itemStack != null && itemStack.getItem() != null)
            {
                RenderHelper.enableGUIStandardItemLighting();
                GuiCreateFlatWorld.this.itemRender.renderItemIntoGUI(itemStack, value + 2, value2 + 2);
                RenderHelper.disableStandardItemLighting();
            }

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
            worldrenderer.pos((double)(value + 0), (double)(value2 + 18), (double)GuiCreateFlatWorld.this.zLevel).tex((double)((float)(value3 + 0) * 0.0078125F), (double)((float)(value4 + 18) * 0.0078125F)).endVertex();
            worldrenderer.pos((double)(value + 18), (double)(value2 + 18), (double)GuiCreateFlatWorld.this.zLevel).tex((double)((float)(value3 + 18) * 0.0078125F), (double)((float)(value4 + 18) * 0.0078125F)).endVertex();
            worldrenderer.pos((double)(value + 18), (double)(value2 + 0), (double)GuiCreateFlatWorld.this.zLevel).tex((double)((float)(value3 + 18) * 0.0078125F), (double)((float)(value4 + 0) * 0.0078125F)).endVertex();
            worldrenderer.pos((double)(value + 0), (double)(value2 + 0), (double)GuiCreateFlatWorld.this.zLevel).tex((double)((float)(value3 + 0) * 0.0078125F), (double)((float)(value4 + 0) * 0.0078125F)).endVertex();
            tessellator.draw();
        }

        protected int getSize()
        {
            return GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().size();
        }

        protected void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY)
        {
            this.intValue = slotIndex;
            GuiCreateFlatWorld.this.handleAction();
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
            FlatLayerInfo flatlayerinfo = (FlatLayerInfo)GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().get(GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().size() - entryID - 1);
            IBlockState iblockstate = flatlayerinfo.getLayerMaterial();
            Block block = iblockstate.getBlock();
            Item item = Item.getItemFromBlock(block);
            ItemStack itemstack = block != Blocks.air && item != null ? new ItemStack(item, 1, block.getMetaFromState(iblockstate)) : null;
            String s = itemstack == null ? "Air" : item.getItemStackDisplayName(itemstack);

            if (item == null)
            {
                if (block != Blocks.water && block != Blocks.flowing_water)
                {
                    if (block == Blocks.lava || block == Blocks.flowing_lava)
                    {
                        item = Items.lava_bucket;
                    }
                }
                else
                {
                    item = Items.water_bucket;
                }

                if (item != null)
                {
                    itemstack = new ItemStack(item, 1, block.getMetaFromState(iblockstate));
                    s = block.getLocalizedName();
                }
            }

            this.processInt3(srcY, srcZ, itemstack);
            GuiCreateFlatWorld.this.fontRendererObj.drawString(s, srcY + 18 + 5, srcZ + 3, 16777215);
            String s1;

            if (entryID == 0)
            {
                s1 = I18n.format("createWorld.customize.flat.layer.top", new Object[] {Integer.valueOf(flatlayerinfo.getLayerCount())});
            }
            else if (entryID == GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().size() - 1)
            {
                s1 = I18n.format("createWorld.customize.flat.layer.bottom", new Object[] {Integer.valueOf(flatlayerinfo.getLayerCount())});
            }
            else
            {
                s1 = I18n.format("createWorld.customize.flat.layer", new Object[] {Integer.valueOf(flatlayerinfo.getLayerCount())});
            }

            GuiCreateFlatWorld.this.fontRendererObj.drawString(s1, srcY + 2 + 213 - GuiCreateFlatWorld.this.fontRendererObj.getStringWidth(s1), srcZ + 3, 16777215);
        }

        protected int getScrollBarX()
        {
            return this.width - 70;
        }
    }
}
