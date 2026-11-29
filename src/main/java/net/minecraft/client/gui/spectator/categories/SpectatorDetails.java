package net.minecraft.client.gui.spectator.categories;

import com.google.common.base.Objects;
import java.util.List;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;

public class SpectatorDetails
{
    private final ISpectatorMenuView iSpectatorMenuView;
    private final List<ISpectatorMenuObject> itemList;
    private final int intValue;

    public SpectatorDetails(ISpectatorMenuView iSpectatorMenuView, List<ISpectatorMenuObject> itemList, int intValue)
    {
        this.iSpectatorMenuView = iSpectatorMenuView;
        this.itemList = itemList;
        this.intValue = intValue;
    }

    public ISpectatorMenuObject computeISpectatorMenuObjectFromInt(int value)
    {
        return value >= 0 && value < this.itemList.size() ? (ISpectatorMenuObject)Objects.firstNonNull(this.itemList.get(value), SpectatorMenu.iSpectatorMenuObject5) : SpectatorMenu.iSpectatorMenuObject5;
    }

    public int getIntValue()
    {
        return this.intValue;
    }
}
