package net.minecraft.client.gui;

import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.IntHashMap;

public class GuiPageButtonList extends GuiListExtended
{
    private final List<GuiPageButtonList.GuiEntry> itemList = Lists.<GuiPageButtonList.GuiEntry>newArrayList();
    private final IntHashMap<Gui> intHashMap = new IntHashMap();
    private final List<GuiTextField> itemList2 = Lists.<GuiTextField>newArrayList();
    private final GuiPageButtonList.GuiListEntry[][] guiListEntryArray;
    private int intValue;
    private GuiPageButtonList.GuiResponder guiResponder;
    private Gui gui;

    public GuiPageButtonList(Minecraft mcIn, int widthIn, int heightIn, int topIn, int bottomIn, int slotHeightIn, GuiPageButtonList.GuiResponder guiResponder, GuiPageButtonList.GuiListEntry[]... guiListEntryArray)
    {
        super(mcIn, widthIn, heightIn, topIn, bottomIn, slotHeightIn);
        this.guiResponder = guiResponder;
        this.guiListEntryArray = guiListEntryArray;
        this.enabledFlag = false;
        this.handleAction();
        this.handleAction2();
    }

    private void handleAction()
    {
        for (GuiPageButtonList.GuiListEntry[] aguipagebuttonlist$guilistentry : this.guiListEntryArray)
        {
            for (int i = 0; i < aguipagebuttonlist$guilistentry.length; i += 2)
            {
                GuiPageButtonList.GuiListEntry guipagebuttonlist$guilistentry = aguipagebuttonlist$guilistentry[i];
                GuiPageButtonList.GuiListEntry guipagebuttonlist$guilistentry1 = i < aguipagebuttonlist$guilistentry.length - 1 ? aguipagebuttonlist$guilistentry[i + 1] : null;
                Gui gui = this.computeGuiFromGuiPageButtonListGuiListEntry(guipagebuttonlist$guilistentry, 0, guipagebuttonlist$guilistentry1 == null);
                Gui gui1 = this.computeGuiFromGuiPageButtonListGuiListEntry(guipagebuttonlist$guilistentry1, 160, guipagebuttonlist$guilistentry == null);
                GuiPageButtonList.GuiEntry guipagebuttonlist$guientry = new GuiPageButtonList.GuiEntry(gui, gui1);
                this.itemList.add(guipagebuttonlist$guientry);

                if (guipagebuttonlist$guilistentry != null && gui != null)
                {
                    this.intHashMap.addKey(guipagebuttonlist$guilistentry.getIntValue(), gui);

                    if (gui instanceof GuiTextField)
                    {
                        this.itemList2.add((GuiTextField)gui);
                    }
                }

                if (guipagebuttonlist$guilistentry1 != null && gui1 != null)
                {
                    this.intHashMap.addKey(guipagebuttonlist$guilistentry1.getIntValue(), gui1);

                    if (gui1 instanceof GuiTextField)
                    {
                        this.itemList2.add((GuiTextField)gui1);
                    }
                }
            }
        }
    }

    private void handleAction2()
    {
        this.itemList.clear();

        for (int i = 0; i < this.guiListEntryArray[this.intValue].length; i += 2)
        {
            GuiPageButtonList.GuiListEntry guipagebuttonlist$guilistentry = this.guiListEntryArray[this.intValue][i];
            GuiPageButtonList.GuiListEntry guipagebuttonlist$guilistentry1 = i < this.guiListEntryArray[this.intValue].length - 1 ? this.guiListEntryArray[this.intValue][i + 1] : null;
            Gui gui = (Gui)this.intHashMap.lookup(guipagebuttonlist$guilistentry.getIntValue());
            Gui gui1 = guipagebuttonlist$guilistentry1 != null ? (Gui)this.intHashMap.lookup(guipagebuttonlist$guilistentry1.getIntValue()) : null;
            GuiPageButtonList.GuiEntry guipagebuttonlist$guientry = new GuiPageButtonList.GuiEntry(gui, gui1);
            this.itemList.add(guipagebuttonlist$guientry);
        }
    }

    public void applyInt(int intValue)
    {
        if (intValue != this.intValue)
        {
            int i = this.intValue;
            this.intValue = intValue;
            this.handleAction2();
            this.processInt3(i, intValue);
            this.amountScrolled = 0.0F;
        }
    }

    public int getIntValue2()
    {
        return this.intValue;
    }

    public int fetchInt()
    {
        return this.guiListEntryArray.length;
    }

    public Gui getGui3()
    {
        return this.gui;
    }

    public void handleAction3()
    {
        if (this.intValue > 0)
        {
            this.applyInt(this.intValue - 1);
        }
    }

    public void handleAction4()
    {
        if (this.intValue < this.guiListEntryArray.length - 1)
        {
            this.applyInt(this.intValue + 1);
        }
    }

    public Gui computeGuiFromInt(int value)
    {
        return (Gui)this.intHashMap.lookup(value);
    }

    private void processInt3(int value, int value2)
    {
        for (GuiPageButtonList.GuiListEntry guipagebuttonlist$guilistentry : this.guiListEntryArray[value])
        {
            if (guipagebuttonlist$guilistentry != null)
            {
                this.processGui3((Gui)this.intHashMap.lookup(guipagebuttonlist$guilistentry.getIntValue()), false);
            }
        }

        for (GuiPageButtonList.GuiListEntry guipagebuttonlist$guilistentry1 : this.guiListEntryArray[value2])
        {
            if (guipagebuttonlist$guilistentry1 != null)
            {
                this.processGui3((Gui)this.intHashMap.lookup(guipagebuttonlist$guilistentry1.getIntValue()), true);
            }
        }
    }

    private void processGui3(Gui gui, boolean enabled)
    {
        if (gui instanceof GuiButton)
        {
            ((GuiButton)gui).visible = enabled;
        }
        else if (gui instanceof GuiTextField)
        {
            ((GuiTextField)gui).setVisible(enabled);
        }
        else if (gui instanceof GuiLabel)
        {
            ((GuiLabel)gui).visible = enabled;
        }
    }

    private Gui computeGuiFromGuiPageButtonListGuiListEntry(GuiPageButtonList.GuiListEntry guiListEntry, int value, boolean enabled)
    {
        return (Gui)(guiListEntry instanceof GuiPageButtonList.GuiSlideEntry ? this.computeGuiSliderFromInt(this.width / 2 - 155 + value, 0, (GuiPageButtonList.GuiSlideEntry)guiListEntry) : (guiListEntry instanceof GuiPageButtonList.GuiButtonEntry ? this.computeGuiListButtonFromInt(this.width / 2 - 155 + value, 0, (GuiPageButtonList.GuiButtonEntry)guiListEntry) : (guiListEntry instanceof GuiPageButtonList.EditBoxEntry ? this.computeGuiTextFieldFromInt(this.width / 2 - 155 + value, 0, (GuiPageButtonList.EditBoxEntry)guiListEntry) : (guiListEntry instanceof GuiPageButtonList.GuiLabelEntry ? this.computeGuiLabelFromInt(this.width / 2 - 155 + value, 0, (GuiPageButtonList.GuiLabelEntry)guiListEntry, enabled) : null))));
    }

    public void applyFlag(boolean enabled)
    {
        for (GuiPageButtonList.GuiEntry guipagebuttonlist$guientry : this.itemList)
        {
            if (guipagebuttonlist$guientry.gui instanceof GuiButton)
            {
                ((GuiButton)guipagebuttonlist$guientry.gui).enabled = enabled;
            }

            if (guipagebuttonlist$guientry.gui2 instanceof GuiButton)
            {
                ((GuiButton)guipagebuttonlist$guientry.gui2).enabled = enabled;
            }
        }
    }

    public boolean mouseClicked(int mouseX, int mouseY, int mouseEvent)
    {
        boolean flag = super.mouseClicked(mouseX, mouseY, mouseEvent);
        int i = this.getSlotIndexFromScreenCoords(mouseX, mouseY);

        if (i >= 0)
        {
            GuiPageButtonList.GuiEntry guipagebuttonlist$guientry = this.getListEntry(i);

            if (this.gui != guipagebuttonlist$guientry.gui3 && this.gui != null && this.gui instanceof GuiTextField)
            {
                ((GuiTextField)this.gui).setFocused(false);
            }

            this.gui = guipagebuttonlist$guientry.gui3;
        }

        return flag;
    }

    private GuiSlider computeGuiSliderFromInt(int value, int value2, GuiPageButtonList.GuiSlideEntry guiSlideEntry)
    {
        GuiSlider guislider = new GuiSlider(this.guiResponder, guiSlideEntry.getIntValue(), value, value2, guiSlideEntry.getTextValue(), guiSlideEntry.getFloatValue(), guiSlideEntry.getFloatValue2(), guiSlideEntry.getFloatValue3(), guiSlideEntry.getFormatHelper());
        guislider.visible = guiSlideEntry.isEnabledFlag2();
        return guislider;
    }

    private GuiListButton computeGuiListButtonFromInt(int value, int value2, GuiPageButtonList.GuiButtonEntry guiButtonEntry)
    {
        GuiListButton guilistbutton = new GuiListButton(this.guiResponder, guiButtonEntry.getIntValue(), value, value2, guiButtonEntry.getTextValue(), guiButtonEntry.isEnabledFlag());
        guilistbutton.visible = guiButtonEntry.isEnabledFlag2();
        return guilistbutton;
    }

    private GuiTextField computeGuiTextFieldFromInt(int value, int value2, GuiPageButtonList.EditBoxEntry editBoxEntry)
    {
        GuiTextField guitextfield = new GuiTextField(editBoxEntry.getIntValue(), this.mc.fontRendererObj, value, value2, 150, 20);
        guitextfield.setText(editBoxEntry.getTextValue());
        guitextfield.applyGuiPageButtonListGuiResponder(this.guiResponder);
        guitextfield.setVisible(editBoxEntry.isEnabledFlag2());
        guitextfield.setValidator(editBoxEntry.getPredicate());
        return guitextfield;
    }

    private GuiLabel computeGuiLabelFromInt(int value, int value2, GuiPageButtonList.GuiLabelEntry guiLabelEntry, boolean enabled)
    {
        GuiLabel guilabel;

        if (enabled)
        {
            guilabel = new GuiLabel(this.mc.fontRendererObj, guiLabelEntry.getIntValue(), value, value2, this.width - value * 2, 20, -1);
        }
        else
        {
            guilabel = new GuiLabel(this.mc.fontRendererObj, guiLabelEntry.getIntValue(), value, value2, 150, 20, -1);
        }

        guilabel.visible = guiLabelEntry.isEnabledFlag2();
        guilabel.applyString(guiLabelEntry.getTextValue());
        guilabel.setCentered();
        return guilabel;
    }

    public void processChar(char charCode, int value)
    {
        if (this.gui instanceof GuiTextField)
        {
            GuiTextField guitextfield = (GuiTextField)this.gui;

            if (!GuiScreen.isKeyComboCtrlV(value))
            {
                if (value == 15)
                {
                    guitextfield.setFocused(false);
                    int k = this.itemList2.indexOf(this.gui);

                    if (GuiScreen.isShiftKeyDown())
                    {
                        if (k == 0)
                        {
                            k = this.itemList2.size() - 1;
                        }
                        else
                        {
                            --k;
                        }
                    }
                    else if (k == this.itemList2.size() - 1)
                    {
                        k = 0;
                    }
                    else
                    {
                        ++k;
                    }

                    this.gui = (Gui)this.itemList2.get(k);
                    guitextfield = (GuiTextField)this.gui;
                    guitextfield.setFocused(true);
                    int l = guitextfield.yPosition + this.slotHeight;
                    int i1 = guitextfield.yPosition;

                    if (l > this.bottom)
                    {
                        this.amountScrolled += (float)(l - this.bottom);
                    }
                    else if (i1 < this.top)
                    {
                        this.amountScrolled = (float)i1;
                    }
                }
                else
                {
                    guitextfield.textboxKeyTyped(charCode, value);
                }
            }
            else
            {
                String s = GuiScreen.getClipboardString();
                String[] astring = s.split(";");
                int i = this.itemList2.indexOf(this.gui);
                int j = i;

                for (String s1 : astring)
                {
                    ((GuiTextField)this.itemList2.get(j)).setText(s1);

                    if (j == this.itemList2.size() - 1)
                    {
                        j = 0;
                    }
                    else
                    {
                        ++j;
                    }

                    if (j == i)
                    {
                        break;
                    }
                }
            }
        }
    }

    public GuiPageButtonList.GuiEntry getListEntry(int index)
    {
        return (GuiPageButtonList.GuiEntry)this.itemList.get(index);
    }

    public int getSize()
    {
        return this.itemList.size();
    }

    public int getListWidth()
    {
        return 400;
    }

    protected int getScrollBarX()
    {
        return super.getScrollBarX() + 32;
    }

    public static class EditBoxEntry extends GuiPageButtonList.GuiListEntry
    {
        private final Predicate<String> predicate;

        public EditBoxEntry(int value, String str, boolean enabled, Predicate<String> predicate)
        {
            super(value, str, enabled);
            this.predicate = (Predicate)Objects.firstNonNull(predicate, Predicates.alwaysTrue());
        }

        public Predicate<String> getPredicate()
        {
            return this.predicate;
        }
    }

    public static class GuiButtonEntry extends GuiPageButtonList.GuiListEntry
    {
        private final boolean enabledFlag;

        public GuiButtonEntry(int value, String str, boolean enabled, boolean enabledFlag)
        {
            super(value, str, enabled);
            this.enabledFlag = enabledFlag;
        }

        public boolean isEnabledFlag()
        {
            return this.enabledFlag;
        }
    }

    public static class GuiEntry implements GuiListExtended.IGuiListEntry
    {
        private final Minecraft minecraft = Minecraft.getMinecraft();
        private final Gui gui;
        private final Gui gui2;
        private Gui gui3;

        public GuiEntry(Gui gui, Gui gui2)
        {
            this.gui = gui;
            this.gui2 = gui2;
        }

        public Gui getGui()
        {
            return this.gui;
        }

        public Gui getGui2()
        {
            return this.gui2;
        }

        public void drawEntry(int slotIndex, int x, int y, int listWidth, int slotHeight, int mouseX, int mouseY, boolean isSelected)
        {
            this.processGui(this.gui, y, mouseX, mouseY, false);
            this.processGui(this.gui2, y, mouseX, mouseY, false);
        }

        private void processGui(Gui gui, int posX, int posY, int posZ, boolean enabled)
        {
            if (gui != null)
            {
                if (gui instanceof GuiButton)
                {
                    this.processGuiButton((GuiButton)gui, posX, posY, posZ, enabled);
                }
                else if (gui instanceof GuiTextField)
                {
                    this.processGuiTextField((GuiTextField)gui, posX, enabled);
                }
                else if (gui instanceof GuiLabel)
                {
                    this.processGuiLabel((GuiLabel)gui, posX, posY, posZ, enabled);
                }
            }
        }

        private void processGuiButton(GuiButton guiButton, int posX, int posY, int posZ, boolean enabled)
        {
            guiButton.yPosition = posX;

            if (!enabled)
            {
                guiButton.drawButton(this.minecraft, posY, posZ);
            }
        }

        private void processGuiTextField(GuiTextField guiTextField, int value, boolean enabled)
        {
            guiTextField.yPosition = value;

            if (!enabled)
            {
                guiTextField.drawTextBox();
            }
        }

        private void processGuiLabel(GuiLabel guiLabel, int posX, int posY, int posZ, boolean enabled)
        {
            guiLabel.intValue4 = posX;

            if (!enabled)
            {
                guiLabel.drawLabel(this.minecraft, posY, posZ);
            }
        }

        public void setSelected(int posX, int posY, int posZ)
        {
            this.processGui(this.gui, posZ, 0, 0, true);
            this.processGui(this.gui2, posZ, 0, 0, true);
        }

        public boolean mousePressed(int slotIndex, int srcY, int srcZ, int destX, int destY, int destZ)
        {
            boolean flag = this.checkGui(this.gui, srcY, srcZ, destX);
            boolean flag1 = this.checkGui(this.gui2, srcY, srcZ, destX);
            return flag || flag1;
        }

        private boolean checkGui(Gui gui, int posX, int posY, int posZ)
        {
            if (gui == null)
            {
                return false;
            }
            else if (gui instanceof GuiButton)
            {
                return this.checkGuiButton((GuiButton)gui, posX, posY, posZ);
            }
            else
            {
                if (gui instanceof GuiTextField)
                {
                    this.processGuiTextField2((GuiTextField)gui, posX, posY, posZ);
                }

                return false;
            }
        }

        private boolean checkGuiButton(GuiButton gui3, int posX, int posY, int posZ)
        {
            boolean flag = gui3.mousePressed(this.minecraft, posX, posY);

            if (flag)
            {
                this.gui3 = gui3;
            }

            return flag;
        }

        private void processGuiTextField2(GuiTextField gui3, int posX, int posY, int posZ)
        {
            gui3.mouseClicked(posX, posY, posZ);

            if (gui3.isFocused())
            {
                this.gui3 = gui3;
            }
        }

        public void mouseReleased(int slotIndex, int x, int y, int mouseEvent, int relativeX, int relativeY)
        {
            this.processGui2(this.gui, x, y, mouseEvent);
            this.processGui2(this.gui2, x, y, mouseEvent);
        }

        private void processGui2(Gui gui, int posX, int posY, int posZ)
        {
            if (gui != null)
            {
                if (gui instanceof GuiButton)
                {
                    this.processGuiButton2((GuiButton)gui, posX, posY, posZ);
                }
            }
        }

        private void processGuiButton2(GuiButton guiButton, int posX, int posY, int posZ)
        {
            guiButton.mouseReleased(posX, posY);
        }
    }

    public static class GuiLabelEntry extends GuiPageButtonList.GuiListEntry
    {
        public GuiLabelEntry(int value, String str, boolean enabled)
        {
            super(value, str, enabled);
        }
    }

    public static class GuiListEntry
    {
        private final int intValue;
        private final String textValue;
        private final boolean enabledFlag2;

        public GuiListEntry(int intValue, String textValue, boolean enabledFlag2)
        {
            this.intValue = intValue;
            this.textValue = textValue;
            this.enabledFlag2 = enabledFlag2;
        }

        public int getIntValue()
        {
            return this.intValue;
        }

        public String getTextValue()
        {
            return this.textValue;
        }

        public boolean isEnabledFlag2()
        {
            return this.enabledFlag2;
        }
    }

    public interface GuiResponder
    {
        void processInt2(int value, boolean enabled);

        void onTick(int id, float value);

        void processInt(int value, String str);
    }

    public static class GuiSlideEntry extends GuiPageButtonList.GuiListEntry
    {
        private final GuiSlider.FormatHelper formatHelper;
        private final float floatValue;
        private final float floatValue2;
        private final float floatValue3;

        public GuiSlideEntry(int value, String str, boolean enabled, GuiSlider.FormatHelper formatHelper, float floatValue, float floatValue2, float floatValue3)
        {
            super(value, str, enabled);
            this.formatHelper = formatHelper;
            this.floatValue = floatValue;
            this.floatValue2 = floatValue2;
            this.floatValue3 = floatValue3;
        }

        public GuiSlider.FormatHelper getFormatHelper()
        {
            return this.formatHelper;
        }

        public float getFloatValue()
        {
            return this.floatValue;
        }

        public float getFloatValue2()
        {
            return this.floatValue2;
        }

        public float getFloatValue3()
        {
            return this.floatValue3;
        }
    }
}
