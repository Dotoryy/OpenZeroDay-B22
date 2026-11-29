package net.minecraft.client.gui;

import net.minecraft.client.settings.GameSettings;

public class GuiOptionButton extends GuiButton
{
    private final GameSettings.Options enumOptions;

    public GuiOptionButton(int posX, int posY, int posZ, String str)
    {
        this(posX, posY, posZ, (GameSettings.Options)null, str);
    }

    public GuiOptionButton(int value, int value2, int value3, int value4, int value5, String str)
    {
        super(value, value2, value3, value4, value5, str);
        this.enumOptions = null;
    }

    public GuiOptionButton(int posX, int posY, int posZ, GameSettings.Options enumOptions, String str)
    {
        super(posX, posY, posZ, 150, 20, str);
        this.enumOptions = enumOptions;
    }

    public GameSettings.Options returnEnumOptions()
    {
        return this.enumOptions;
    }
}
