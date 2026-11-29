package net.minecraft.client.gui.spectator;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.gui.spectator.categories.TeleportToPlayer;
import net.minecraft.client.gui.spectator.categories.TeleportToTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class BaseSpectatorGroup implements ISpectatorMenuView
{
    private final List<ISpectatorMenuObject> itemList = Lists.<ISpectatorMenuObject>newArrayList();

    public BaseSpectatorGroup()
    {
        this.itemList.add(new TeleportToPlayer());
        this.itemList.add(new TeleportToTeam());
    }

    public List<ISpectatorMenuObject> getItemList()
    {
        return this.itemList;
    }

    public IChatComponent fetchIChatComponent()
    {
        return new ChatComponentText("Press a key to select a command, and again to use it.");
    }
}
