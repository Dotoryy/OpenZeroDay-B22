package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiSnooper extends GuiScreen
{
    private final GuiScreen guiScreen;
    private final GameSettings game_settings_2;
    private final java.util.List<String> itemList = Lists.<String>newArrayList();
    private final java.util.List<String> itemList2 = Lists.<String>newArrayList();
    private String textValue;
    private String[] textValueArray;
    private GuiSnooper.List itemList3;
    private GuiButton guiButton;

    public GuiSnooper(GuiScreen guiScreen, GameSettings gameSettings2)
    {
        this.guiScreen = guiScreen;
        this.game_settings_2 = gameSettings2;
    }

    public void initGui()
    {
        this.textValue = I18n.format("options.snooper.title", new Object[0]);
        String s = I18n.format("options.snooper.desc", new Object[0]);
        java.util.List<String> list = Lists.<String>newArrayList();

        for (String s1 : this.fontRendererObj.listFormattedStringToWidth(s, this.width - 30))
        {
            list.add(s1);
        }

        this.textValueArray = (String[])list.toArray(new String[list.size()]);
        this.itemList.clear();
        this.itemList2.clear();
        this.buttonList.add(this.guiButton = new GuiButton(1, this.width / 2 - 152, this.height - 30, 150, 20, this.game_settings_2.getKeyBinding(GameSettings.Options.SNOOPER_ENABLED)));
        this.buttonList.add(new GuiButton(2, this.width / 2 + 2, this.height - 30, 150, 20, I18n.format("gui.done", new Object[0])));
        boolean flag = this.mc.getIntegratedServer() != null && this.mc.getIntegratedServer().getPlayerUsageSnooper() != null;

        for (Entry<String, String> entry : (new TreeMap<String, String>(this.mc.getPlayerUsageSnooper().getCurrentStats())).entrySet())
        {
            this.itemList.add((flag ? "C " : "") + (String)entry.getKey());
            this.itemList2.add(this.fontRendererObj.trimStringToWidth((String)entry.getValue(), this.width - 220));
        }

        if (flag)
        {
            for (Entry<String, String> entry1 : (new TreeMap<String, String>(this.mc.getIntegratedServer().getPlayerUsageSnooper().getCurrentStats())).entrySet())
            {
                this.itemList.add("S " + (String)entry1.getKey());
                this.itemList2.add(this.fontRendererObj.trimStringToWidth((String)entry1.getValue(), this.width - 220));
            }
        }

        this.itemList3 = new GuiSnooper.List();
    }

    public void handleMouseInput() throws IOException
    {
        super.handleMouseInput();
        this.itemList3.handleMouseInput();
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.enabled)
        {
            if (button.id == 2)
            {
                this.game_settings_2.saveOptions();
                this.game_settings_2.saveOptions();
                this.mc.displayGuiScreen(this.guiScreen);
            }

            if (button.id == 1)
            {
                this.game_settings_2.setOptionValue(GameSettings.Options.SNOOPER_ENABLED, 1);
                this.guiButton.displayString = this.game_settings_2.getKeyBinding(GameSettings.Options.SNOOPER_ENABLED);
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.itemList3.drawScreen(mouseX, mouseY, partialTicks);
        this.drawCenteredString(this.fontRendererObj, this.textValue, this.width / 2, 8, 16777215);
        int i = 22;

        for (String s : this.textValueArray)
        {
            this.drawCenteredString(this.fontRendererObj, s, this.width / 2, i, 8421504);
            i += this.fontRendererObj.FONT_HEIGHT;
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    class List extends GuiSlot
    {
        public List()
        {
            super(GuiSnooper.this.mc, GuiSnooper.this.width, GuiSnooper.this.height, 80, GuiSnooper.this.height - 40, GuiSnooper.this.fontRendererObj.FONT_HEIGHT + 1);
        }

        protected int getSize()
        {
            return GuiSnooper.this.itemList.size();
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
        }

        protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
        {
            GuiSnooper.this.fontRendererObj.drawString((String)GuiSnooper.this.itemList.get(entryID), 10, srcZ, 16777215);
            GuiSnooper.this.fontRendererObj.drawString((String)GuiSnooper.this.itemList2.get(entryID), 230, srcZ, 16777215);
        }

        protected int getScrollBarX()
        {
            return this.width - 10;
        }
    }
}
