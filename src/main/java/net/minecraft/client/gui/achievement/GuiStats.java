package net.minecraft.client.gui.achievement;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatCrafting;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.stats.StatList;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

public class GuiStats extends GuiScreen implements IProgressMeter
{
    protected GuiScreen parentScreen;
    protected String screenTitle = "Select world";
    private GuiStats.StatsGeneral generalStats;
    private GuiStats.StatsItem itemStats;
    private GuiStats.StatsBlock blockStats;
    private GuiStats.StatsMobsList mobStats;
    private StatFileWriter statFileWriter;
    private GuiSlot displaySlot;
    private boolean doesGuiPauseGame = true;

    public GuiStats(GuiScreen parentScreen, StatFileWriter statFileWriter)
    {
        this.parentScreen = parentScreen;
        this.statFileWriter = statFileWriter;
    }

    public void initGui()
    {
        this.screenTitle = I18n.format("gui.stats", new Object[0]);
        this.doesGuiPauseGame = true;
        this.mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.REQUEST_STATS));
    }

    public void handleMouseInput() throws IOException
    {
        super.handleMouseInput();

        if (this.displaySlot != null)
        {
            this.displaySlot.handleMouseInput();
        }
    }

    public void handleAction()
    {
        this.generalStats = new GuiStats.StatsGeneral(this.mc);
        this.generalStats.registerScrollButtons(1, 1);
        this.itemStats = new GuiStats.StatsItem(this.mc);
        this.itemStats.registerScrollButtons(1, 1);
        this.blockStats = new GuiStats.StatsBlock(this.mc);
        this.blockStats.registerScrollButtons(1, 1);
        this.mobStats = new GuiStats.StatsMobsList(this.mc);
        this.mobStats.registerScrollButtons(1, 1);
    }

    public void createButtons()
    {
        this.buttonList.add(new GuiButton(0, this.width / 2 + 4, this.height - 28, 150, 20, I18n.format("gui.done", new Object[0])));
        this.buttonList.add(new GuiButton(1, this.width / 2 - 160, this.height - 52, 80, 20, I18n.format("stat.generalButton", new Object[0])));
        GuiButton guibutton;
        this.buttonList.add(guibutton = new GuiButton(2, this.width / 2 - 80, this.height - 52, 80, 20, I18n.format("stat.blocksButton", new Object[0])));
        GuiButton guibutton1;
        this.buttonList.add(guibutton1 = new GuiButton(3, this.width / 2, this.height - 52, 80, 20, I18n.format("stat.itemsButton", new Object[0])));
        GuiButton guibutton2;
        this.buttonList.add(guibutton2 = new GuiButton(4, this.width / 2 + 80, this.height - 52, 80, 20, I18n.format("stat.mobsButton", new Object[0])));

        if (this.blockStats.getSize() == 0)
        {
            guibutton.enabled = false;
        }

        if (this.itemStats.getSize() == 0)
        {
            guibutton1.enabled = false;
        }

        if (this.mobStats.getSize() == 0)
        {
            guibutton2.enabled = false;
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.enabled)
        {
            if (button.id == 0)
            {
                this.mc.displayGuiScreen(this.parentScreen);
            }
            else if (button.id == 1)
            {
                this.displaySlot = this.generalStats;
            }
            else if (button.id == 3)
            {
                this.displaySlot = this.itemStats;
            }
            else if (button.id == 2)
            {
                this.displaySlot = this.blockStats;
            }
            else if (button.id == 4)
            {
                this.displaySlot = this.mobStats;
            }
            else
            {
                this.displaySlot.actionPerformed(button);
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        if (this.doesGuiPauseGame)
        {
            this.drawDefaultBackground();
            this.drawCenteredString(this.fontRendererObj, I18n.format("multiplayer.downloadingStats", new Object[0]), this.width / 2, this.height / 2, 16777215);
            this.drawCenteredString(this.fontRendererObj, lanSearchStates[(int)(Minecraft.getSystemTime() / 150L % (long)lanSearchStates.length)], this.width / 2, this.height / 2 + this.fontRendererObj.FONT_HEIGHT * 2, 16777215);
        }
        else
        {
            this.displaySlot.drawScreen(mouseX, mouseY, partialTicks);
            this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 20, 16777215);
            super.drawScreen(mouseX, mouseY, partialTicks);
        }
    }

    public void doneLoading()
    {
        if (this.doesGuiPauseGame)
        {
            this.handleAction();
            this.createButtons();
            this.displaySlot = this.generalStats;
            this.doesGuiPauseGame = false;
        }
    }

    public boolean doesGuiPauseGame()
    {
        return !this.doesGuiPauseGame;
    }

    private void drawStatsScreen(int value, int value2, Item item)
    {
        this.drawButtonBackground(value + 1, value2 + 1);
        GlStateManager.enableRescaleNormal();
        RenderHelper.enableGUIStandardItemLighting();
        this.itemRender.renderItemIntoGUI(new ItemStack(item, 1, 0), value + 2, value2 + 2);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
    }

    private void drawButtonBackground(int value, int value2)
    {
        this.drawSprite(value, value2, 0, 0);
    }

    private void drawSprite(int left, int top, int right, int bottom)
    {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(statIcons);
        float f = 0.0078125F;
        float f1 = 0.0078125F;
        int i = 18;
        int j = 18;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)(left + 0), (double)(top + 18), (double)this.zLevel).tex((double)((float)(right + 0) * 0.0078125F), (double)((float)(bottom + 18) * 0.0078125F)).endVertex();
        worldrenderer.pos((double)(left + 18), (double)(top + 18), (double)this.zLevel).tex((double)((float)(right + 18) * 0.0078125F), (double)((float)(bottom + 18) * 0.0078125F)).endVertex();
        worldrenderer.pos((double)(left + 18), (double)(top + 0), (double)this.zLevel).tex((double)((float)(right + 18) * 0.0078125F), (double)((float)(bottom + 0) * 0.0078125F)).endVertex();
        worldrenderer.pos((double)(left + 0), (double)(top + 0), (double)this.zLevel).tex((double)((float)(right + 0) * 0.0078125F), (double)((float)(bottom + 0) * 0.0078125F)).endVertex();
        tessellator.draw();
    }

    abstract class Stats extends GuiSlot
    {
        protected int intValue = -1;
        protected List<StatCrafting> statsHolder;
        protected Comparator<StatCrafting> statSorter;
        protected int intValue2 = -1;
        protected int intValue3;

        protected Stats(Minecraft mcIn)
        {
            super(mcIn, GuiStats.this.width, GuiStats.this.height, 32, GuiStats.this.height - 64, 20);
            this.setShowSelectionBox(false);
            this.setHasListHeader(true, 20);
        }

        protected void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY)
        {
        }

        protected boolean isSelected(int slotIndex)
        {
            return false;
        }

        protected void drawBackground()
        {
            GuiStats.this.drawDefaultBackground();
        }

        protected void drawListHeader(int value, int value2, Tessellator tessellator)
        {
            if (!Mouse.isButtonDown(0))
            {
                this.intValue = -1;
            }

            if (this.intValue == 0)
            {
                GuiStats.this.drawSprite(value + 115 - 18, value2 + 1, 0, 0);
            }
            else
            {
                GuiStats.this.drawSprite(value + 115 - 18, value2 + 1, 0, 18);
            }

            if (this.intValue == 1)
            {
                GuiStats.this.drawSprite(value + 165 - 18, value2 + 1, 0, 0);
            }
            else
            {
                GuiStats.this.drawSprite(value + 165 - 18, value2 + 1, 0, 18);
            }

            if (this.intValue == 2)
            {
                GuiStats.this.drawSprite(value + 215 - 18, value2 + 1, 0, 0);
            }
            else
            {
                GuiStats.this.drawSprite(value + 215 - 18, value2 + 1, 0, 18);
            }

            if (this.intValue2 != -1)
            {
                int i = 79;
                int j = 18;

                if (this.intValue2 == 1)
                {
                    i = 129;
                }
                else if (this.intValue2 == 2)
                {
                    i = 179;
                }

                if (this.intValue3 == 1)
                {
                    j = 36;
                }

                GuiStats.this.drawSprite(value + i, value2 + 1, j, 0);
            }
        }

        protected void processInt(int value, int value2)
        {
            this.intValue = -1;

            if (value >= 79 && value < 115)
            {
                this.intValue = 0;
            }
            else if (value >= 129 && value < 165)
            {
                this.intValue = 1;
            }
            else if (value >= 179 && value < 215)
            {
                this.intValue = 2;
            }

            if (this.intValue >= 0)
            {
                this.applyInt(this.intValue);
                this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
            }
        }

        protected final int getSize()
        {
            return this.statsHolder.size();
        }

        protected final StatCrafting computeStatCraftingFromInt(int value)
        {
            return (StatCrafting)this.statsHolder.get(value);
        }

        protected abstract String computeStringFromInt(int value);

        protected void processStatBase(StatBase statBase, int value, int value2, boolean enabled)
        {
            if (statBase != null)
            {
                String s = statBase.format(GuiStats.this.statFileWriter.readStat(statBase));
                GuiStats.this.drawString(GuiStats.this.fontRendererObj, s, value - GuiStats.this.fontRendererObj.getStringWidth(s), value2 + 5, enabled ? 16777215 : 9474192);
            }
            else
            {
                String s1 = "-";
                GuiStats.this.drawString(GuiStats.this.fontRendererObj, s1, value - GuiStats.this.fontRendererObj.getStringWidth(s1), value2 + 5, enabled ? 16777215 : 9474192);
            }
        }

        protected void processInt2(int value, int value2)
        {
            if (value2 >= this.top && value2 <= this.bottom)
            {
                int i = this.getSlotIndexFromScreenCoords(value, value2);
                int j = this.width / 2 - 92 - 16;

                if (i >= 0)
                {
                    if (value < j + 40 || value > j + 40 + 20)
                    {
                        return;
                    }

                    StatCrafting statcrafting = this.computeStatCraftingFromInt(i);
                    this.processStatCrafting(statcrafting, value, value2);
                }
                else
                {
                    String s = "";

                    if (value >= j + 115 - 18 && value <= j + 115)
                    {
                        s = this.computeStringFromInt(0);
                    }
                    else if (value >= j + 165 - 18 && value <= j + 165)
                    {
                        s = this.computeStringFromInt(1);
                    }
                    else
                    {
                        if (value < j + 215 - 18 || value > j + 215)
                        {
                            return;
                        }

                        s = this.computeStringFromInt(2);
                    }

                    s = ("" + I18n.format(s, new Object[0])).trim();

                    if (s.length() > 0)
                    {
                        int k = value + 12;
                        int l = value2 - 12;
                        int i1 = GuiStats.this.fontRendererObj.getStringWidth(s);
                        GuiStats.this.drawGradientRect(k - 3, l - 3, k + i1 + 3, l + 8 + 3, -1073741824, -1073741824);
                        GuiStats.this.fontRendererObj.drawStringWithShadow(s, (float)k, (float)l, -1);
                    }
                }
            }
        }

        protected void processStatCrafting(StatCrafting statCrafting, int value, int value2)
        {
            if (statCrafting != null)
            {
                Item item = statCrafting.getItem();
                ItemStack itemstack = new ItemStack(item);
                String s = itemstack.getUnlocalizedName();
                String s1 = ("" + I18n.format(s + ".name", new Object[0])).trim();

                if (s1.length() > 0)
                {
                    int i = value + 12;
                    int j = value2 - 12;
                    int k = GuiStats.this.fontRendererObj.getStringWidth(s1);
                    GuiStats.this.drawGradientRect(i - 3, j - 3, i + k + 3, j + 8 + 3, -1073741824, -1073741824);
                    GuiStats.this.fontRendererObj.drawStringWithShadow(s1, (float)i, (float)j, -1);
                }
            }
        }

        protected void applyInt(int intValue2)
        {
            if (intValue2 != this.intValue2)
            {
                this.intValue2 = intValue2;
                this.intValue3 = -1;
            }
            else if (this.intValue3 == -1)
            {
                this.intValue3 = 1;
            }
            else
            {
                this.intValue2 = -1;
                this.intValue3 = 0;
            }

            Collections.sort(this.statsHolder, this.statSorter);
        }
    }

    class StatsBlock extends GuiStats.Stats
    {
        public StatsBlock(Minecraft mcIn)
        {
            super(mcIn);
            this.statsHolder = Lists.<StatCrafting>newArrayList();

            for (StatCrafting statcrafting : StatList.objectMineStats)
            {
                boolean flag = false;
                int i = Item.getIdFromItem(statcrafting.getItem());

                if (GuiStats.this.statFileWriter.readStat(statcrafting) > 0)
                {
                    flag = true;
                }
                else if (StatList.objectUseStats[i] != null && GuiStats.this.statFileWriter.readStat(StatList.objectUseStats[i]) > 0)
                {
                    flag = true;
                }
                else if (StatList.objectCraftStats[i] != null && GuiStats.this.statFileWriter.readStat(StatList.objectCraftStats[i]) > 0)
                {
                    flag = true;
                }

                if (flag)
                {
                    this.statsHolder.add(statcrafting);
                }
            }

            this.statSorter = new Comparator<StatCrafting>()
            {
                public int compare(StatCrafting p_compare_1_, StatCrafting p_compare_2_)
                {
                    int j = Item.getIdFromItem(p_compare_1_.getItem());
                    int k = Item.getIdFromItem(p_compare_2_.getItem());
                    StatBase statbase = null;
                    StatBase statbase1 = null;

                    if (StatsBlock.this.intValue2 == 2)
                    {
                        statbase = StatList.mineBlockStatArray[j];
                        statbase1 = StatList.mineBlockStatArray[k];
                    }
                    else if (StatsBlock.this.intValue2 == 0)
                    {
                        statbase = StatList.objectCraftStats[j];
                        statbase1 = StatList.objectCraftStats[k];
                    }
                    else if (StatsBlock.this.intValue2 == 1)
                    {
                        statbase = StatList.objectUseStats[j];
                        statbase1 = StatList.objectUseStats[k];
                    }

                    if (statbase != null || statbase1 != null)
                    {
                        if (statbase == null)
                        {
                            return 1;
                        }

                        if (statbase1 == null)
                        {
                            return -1;
                        }

                        int l = GuiStats.this.statFileWriter.readStat(statbase);
                        int i1 = GuiStats.this.statFileWriter.readStat(statbase1);

                        if (l != i1)
                        {
                            return (l - i1) * StatsBlock.this.intValue3;
                        }
                    }

                    return j - k;
                }
            };
        }

        protected void drawListHeader(int value, int value2, Tessellator tessellator)
        {
            super.drawListHeader(value, value2, tessellator);

            if (this.intValue == 0)
            {
                GuiStats.this.drawSprite(value + 115 - 18 + 1, value2 + 1 + 1, 18, 18);
            }
            else
            {
                GuiStats.this.drawSprite(value + 115 - 18, value2 + 1, 18, 18);
            }

            if (this.intValue == 1)
            {
                GuiStats.this.drawSprite(value + 165 - 18 + 1, value2 + 1 + 1, 36, 18);
            }
            else
            {
                GuiStats.this.drawSprite(value + 165 - 18, value2 + 1, 36, 18);
            }

            if (this.intValue == 2)
            {
                GuiStats.this.drawSprite(value + 215 - 18 + 1, value2 + 1 + 1, 54, 18);
            }
            else
            {
                GuiStats.this.drawSprite(value + 215 - 18, value2 + 1, 54, 18);
            }
        }

        protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
        {
            StatCrafting statcrafting = this.computeStatCraftingFromInt(entryID);
            Item item = statcrafting.getItem();
            GuiStats.this.drawStatsScreen(srcY + 40, srcZ, item);
            int i = Item.getIdFromItem(item);
            this.processStatBase(StatList.objectCraftStats[i], srcY + 115, srcZ, entryID % 2 == 0);
            this.processStatBase(StatList.objectUseStats[i], srcY + 165, srcZ, entryID % 2 == 0);
            this.processStatBase(statcrafting, srcY + 215, srcZ, entryID % 2 == 0);
        }

        protected String computeStringFromInt(int value)
        {
            return value == 0 ? "stat.crafted" : (value == 1 ? "stat.used" : "stat.mined");
        }
    }

    class StatsGeneral extends GuiSlot
    {
        public StatsGeneral(Minecraft mcIn)
        {
            super(mcIn, GuiStats.this.width, GuiStats.this.height, 32, GuiStats.this.height - 64, 10);
            this.setShowSelectionBox(false);
        }

        protected int getSize()
        {
            return StatList.generalStats.size();
        }

        protected void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY)
        {
        }

        protected boolean isSelected(int slotIndex)
        {
            return false;
        }

        protected int getContentHeight()
        {
            return this.getSize() * 10;
        }

        protected void drawBackground()
        {
            GuiStats.this.drawDefaultBackground();
        }

        protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
        {
            StatBase statbase = (StatBase)StatList.generalStats.get(entryID);
            GuiStats.this.drawString(GuiStats.this.fontRendererObj, statbase.getStatName().getUnformattedText(), srcY + 2, srcZ + 1, entryID % 2 == 0 ? 16777215 : 9474192);
            String s = statbase.format(GuiStats.this.statFileWriter.readStat(statbase));
            GuiStats.this.drawString(GuiStats.this.fontRendererObj, s, srcY + 2 + 213 - GuiStats.this.fontRendererObj.getStringWidth(s), srcZ + 1, entryID % 2 == 0 ? 16777215 : 9474192);
        }
    }

    class StatsItem extends GuiStats.Stats
    {
        public StatsItem(Minecraft mcIn)
        {
            super(mcIn);
            this.statsHolder = Lists.<StatCrafting>newArrayList();

            for (StatCrafting statcrafting : StatList.itemStats)
            {
                boolean flag = false;
                int i = Item.getIdFromItem(statcrafting.getItem());

                if (GuiStats.this.statFileWriter.readStat(statcrafting) > 0)
                {
                    flag = true;
                }
                else if (StatList.objectBreakStats[i] != null && GuiStats.this.statFileWriter.readStat(StatList.objectBreakStats[i]) > 0)
                {
                    flag = true;
                }
                else if (StatList.objectCraftStats[i] != null && GuiStats.this.statFileWriter.readStat(StatList.objectCraftStats[i]) > 0)
                {
                    flag = true;
                }

                if (flag)
                {
                    this.statsHolder.add(statcrafting);
                }
            }

            this.statSorter = new Comparator<StatCrafting>()
            {
                public int compare(StatCrafting p_compare_1_, StatCrafting p_compare_2_)
                {
                    int j = Item.getIdFromItem(p_compare_1_.getItem());
                    int k = Item.getIdFromItem(p_compare_2_.getItem());
                    StatBase statbase = null;
                    StatBase statbase1 = null;

                    if (StatsItem.this.intValue2 == 0)
                    {
                        statbase = StatList.objectBreakStats[j];
                        statbase1 = StatList.objectBreakStats[k];
                    }
                    else if (StatsItem.this.intValue2 == 1)
                    {
                        statbase = StatList.objectCraftStats[j];
                        statbase1 = StatList.objectCraftStats[k];
                    }
                    else if (StatsItem.this.intValue2 == 2)
                    {
                        statbase = StatList.objectUseStats[j];
                        statbase1 = StatList.objectUseStats[k];
                    }

                    if (statbase != null || statbase1 != null)
                    {
                        if (statbase == null)
                        {
                            return 1;
                        }

                        if (statbase1 == null)
                        {
                            return -1;
                        }

                        int l = GuiStats.this.statFileWriter.readStat(statbase);
                        int i1 = GuiStats.this.statFileWriter.readStat(statbase1);

                        if (l != i1)
                        {
                            return (l - i1) * StatsItem.this.intValue3;
                        }
                    }

                    return j - k;
                }
            };
        }

        protected void drawListHeader(int value, int value2, Tessellator tessellator)
        {
            super.drawListHeader(value, value2, tessellator);

            if (this.intValue == 0)
            {
                GuiStats.this.drawSprite(value + 115 - 18 + 1, value2 + 1 + 1, 72, 18);
            }
            else
            {
                GuiStats.this.drawSprite(value + 115 - 18, value2 + 1, 72, 18);
            }

            if (this.intValue == 1)
            {
                GuiStats.this.drawSprite(value + 165 - 18 + 1, value2 + 1 + 1, 18, 18);
            }
            else
            {
                GuiStats.this.drawSprite(value + 165 - 18, value2 + 1, 18, 18);
            }

            if (this.intValue == 2)
            {
                GuiStats.this.drawSprite(value + 215 - 18 + 1, value2 + 1 + 1, 36, 18);
            }
            else
            {
                GuiStats.this.drawSprite(value + 215 - 18, value2 + 1, 36, 18);
            }
        }

        protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
        {
            StatCrafting statcrafting = this.computeStatCraftingFromInt(entryID);
            Item item = statcrafting.getItem();
            GuiStats.this.drawStatsScreen(srcY + 40, srcZ, item);
            int i = Item.getIdFromItem(item);
            this.processStatBase(StatList.objectBreakStats[i], srcY + 115, srcZ, entryID % 2 == 0);
            this.processStatBase(StatList.objectCraftStats[i], srcY + 165, srcZ, entryID % 2 == 0);
            this.processStatBase(statcrafting, srcY + 215, srcZ, entryID % 2 == 0);
        }

        protected String computeStringFromInt(int value)
        {
            return value == 1 ? "stat.crafted" : (value == 2 ? "stat.used" : "stat.depleted");
        }
    }

    class StatsMobsList extends GuiSlot
    {
        private final List<EntityList.EntityEggInfo> itemList = Lists.<EntityList.EntityEggInfo>newArrayList();

        public StatsMobsList(Minecraft mcIn)
        {
            super(mcIn, GuiStats.this.width, GuiStats.this.height, 32, GuiStats.this.height - 64, GuiStats.this.fontRendererObj.FONT_HEIGHT * 4);
            this.setShowSelectionBox(false);

            for (EntityList.EntityEggInfo entitylist$entityegginfo : EntityList.entityEggs.values())
            {
                if (GuiStats.this.statFileWriter.readStat(entitylist$entityegginfo.statBase) > 0 || GuiStats.this.statFileWriter.readStat(entitylist$entityegginfo.statBase2) > 0)
                {
                    this.itemList.add(entitylist$entityegginfo);
                }
            }
        }

        protected int getSize()
        {
            return this.itemList.size();
        }

        protected void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY)
        {
        }

        protected boolean isSelected(int slotIndex)
        {
            return false;
        }

        protected int getContentHeight()
        {
            return this.getSize() * GuiStats.this.fontRendererObj.FONT_HEIGHT * 4;
        }

        protected void drawBackground()
        {
            GuiStats.this.drawDefaultBackground();
        }

        protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
        {
            EntityList.EntityEggInfo entitylist$entityegginfo = (EntityList.EntityEggInfo)this.itemList.get(entryID);
            String s = I18n.format("entity." + EntityList.getStringFromID(entitylist$entityegginfo.spawnedID) + ".name", new Object[0]);
            int i = GuiStats.this.statFileWriter.readStat(entitylist$entityegginfo.statBase);
            int j = GuiStats.this.statFileWriter.readStat(entitylist$entityegginfo.statBase2);
            String s1 = I18n.format("stat.entityKills", new Object[] {Integer.valueOf(i), s});
            String s2 = I18n.format("stat.entityKilledBy", new Object[] {s, Integer.valueOf(j)});

            if (i == 0)
            {
                s1 = I18n.format("stat.entityKills.none", new Object[] {s});
            }

            if (j == 0)
            {
                s2 = I18n.format("stat.entityKilledBy.none", new Object[] {s});
            }

            GuiStats.this.drawString(GuiStats.this.fontRendererObj, s, srcY + 2 - 10, srcZ + 1, 16777215);
            GuiStats.this.drawString(GuiStats.this.fontRendererObj, s1, srcY + 2, srcZ + 1 + GuiStats.this.fontRendererObj.FONT_HEIGHT, i == 0 ? 6316128 : 9474192);
            GuiStats.this.drawString(GuiStats.this.fontRendererObj, s2, srcY + 2, srcZ + 1 + GuiStats.this.fontRendererObj.FONT_HEIGHT * 2, j == 0 ? 6316128 : 9474192);
        }
    }
}
