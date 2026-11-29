package net.minecraft.client.gui.spectator;

import net.minecraft.util.IChatComponent;

public interface ISpectatorMenuObject
{
    void applySpectatorMenu(SpectatorMenu menu);

    IChatComponent getSpectatorName();

    void processFloat(float amountF, int alpha);

    boolean checkState();
}
