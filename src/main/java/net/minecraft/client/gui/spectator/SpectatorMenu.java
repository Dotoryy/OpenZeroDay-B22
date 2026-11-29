package net.minecraft.client.gui.spectator;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class SpectatorMenu
{
    private static final ISpectatorMenuObject iSpectatorMenuObject = new SpectatorMenu.EndSpectatorObject();
    private static final ISpectatorMenuObject iSpectatorMenuObject2 = new SpectatorMenu.MoveMenuObject(-1, true);
    private static final ISpectatorMenuObject iSpectatorMenuObject3 = new SpectatorMenu.MoveMenuObject(1, true);
    private static final ISpectatorMenuObject iSpectatorMenuObject4 = new SpectatorMenu.MoveMenuObject(1, false);
    public static final ISpectatorMenuObject iSpectatorMenuObject5 = new ISpectatorMenuObject()
    {
        public void applySpectatorMenu(SpectatorMenu menu)
        {
        }
        public IChatComponent getSpectatorName()
        {
            return new ChatComponentText("");
        }
        public void processFloat(float amountF, int alpha)
        {
        }
        public boolean checkState()
        {
            return false;
        }
    };
    private final ISpectatorMenuRecipient iSpectatorMenuRecipient;
    private final List<SpectatorDetails> itemList = Lists.<SpectatorDetails>newArrayList();
    private ISpectatorMenuView iSpectatorMenuView = new BaseSpectatorGroup();
    private int intValue = -1;
    private int intValue2;

    public SpectatorMenu(ISpectatorMenuRecipient iSpectatorMenuRecipient)
    {
        this.iSpectatorMenuRecipient = iSpectatorMenuRecipient;
    }

    public ISpectatorMenuObject computeISpectatorMenuObjectFromInt(int value)
    {
        int i = value + this.intValue2 * 6;
        return this.intValue2 > 0 && value == 0 ? iSpectatorMenuObject2 : (value == 7 ? (i < this.iSpectatorMenuView.getItemList().size() ? iSpectatorMenuObject3 : iSpectatorMenuObject4) : (value == 8 ? iSpectatorMenuObject : (i >= 0 && i < this.iSpectatorMenuView.getItemList().size() ? (ISpectatorMenuObject)Objects.firstNonNull(this.iSpectatorMenuView.getItemList().get(i), iSpectatorMenuObject5) : iSpectatorMenuObject5)));
    }

    public List<ISpectatorMenuObject> fetchList()
    {
        List<ISpectatorMenuObject> list = Lists.<ISpectatorMenuObject>newArrayList();

        for (int i = 0; i <= 8; ++i)
        {
            list.add(this.computeISpectatorMenuObjectFromInt(i));
        }

        return list;
    }

    public ISpectatorMenuObject fetchISpectatorMenuObject()
    {
        return this.computeISpectatorMenuObjectFromInt(this.intValue);
    }

    public ISpectatorMenuView getISpectatorMenuView()
    {
        return this.iSpectatorMenuView;
    }

    public void applyInt(int intValue)
    {
        ISpectatorMenuObject ispectatormenuobject = this.computeISpectatorMenuObjectFromInt(intValue);

        if (ispectatormenuobject != iSpectatorMenuObject5)
        {
            if (this.intValue == intValue && ispectatormenuobject.checkState())
            {
                ispectatormenuobject.applySpectatorMenu(this);
            }
            else
            {
                this.intValue = intValue;
            }
        }
    }

    public void handleAction()
    {
        this.iSpectatorMenuRecipient.applySpectatorMenu(this);
    }

    public int getIntValue()
    {
        return this.intValue;
    }

    public void applyISpectatorMenuView(ISpectatorMenuView iSpectatorMenuView)
    {
        this.itemList.add(this.fetchSpectatorDetails());
        this.iSpectatorMenuView = iSpectatorMenuView;
        this.intValue = -1;
        this.intValue2 = 0;
    }

    public SpectatorDetails fetchSpectatorDetails()
    {
        return new SpectatorDetails(this.iSpectatorMenuView, this.fetchList(), this.intValue);
    }

    static class EndSpectatorObject implements ISpectatorMenuObject
    {
        private EndSpectatorObject()
        {
        }

        public void applySpectatorMenu(SpectatorMenu menu)
        {
            menu.handleAction();
        }

        public IChatComponent getSpectatorName()
        {
            return new ChatComponentText("Close menu");
        }

        public void processFloat(float amountF, int alpha)
        {
            Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.texturesguispectatorwidgetsResourceLocation);
            Gui.drawModalRectWithCustomSizedTexture(0, 0, 128.0F, 0.0F, 16, 16, 256.0F, 256.0F);
        }

        public boolean checkState()
        {
            return true;
        }
    }

    static class MoveMenuObject implements ISpectatorMenuObject
    {
        private final int intValue;
        private final boolean enabledFlag;

        public MoveMenuObject(int intValue, boolean enabledFlag)
        {
            this.intValue = intValue;
            this.enabledFlag = enabledFlag;
        }

        public void applySpectatorMenu(SpectatorMenu menu)
        {
            menu.intValue2 = this.intValue;
        }

        public IChatComponent getSpectatorName()
        {
            return this.intValue < 0 ? new ChatComponentText("Previous Page") : new ChatComponentText("Next Page");
        }

        public void processFloat(float amountF, int alpha)
        {
            Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.texturesguispectatorwidgetsResourceLocation);

            if (this.intValue < 0)
            {
                Gui.drawModalRectWithCustomSizedTexture(0, 0, 144.0F, 0.0F, 16, 16, 256.0F, 256.0F);
            }
            else
            {
                Gui.drawModalRectWithCustomSizedTexture(0, 0, 160.0F, 0.0F, 16, 16, 256.0F, 256.0F);
            }
        }

        public boolean checkState()
        {
            return this.enabledFlag;
        }
    }
}
