package net.minecraft.client.gui;

import intent.zeroday.util.IChatComponentUtil;
import java.util.List;
import net.minecraft.util.IChatComponent;

public class GuiUtilRenderComponents
{
    public static String computeStringFromString(String str, boolean enabled)
    {
        return IChatComponentUtil.transformString(str, enabled);
    }

    @SuppressWarnings("unchecked")
    public static List<IChatComponent> splitText(IChatComponent chatComponent, int value2, FontRenderer fontRenderer, boolean enabled, boolean enabled2)
    {
        return IChatComponentUtil.resolveList(chatComponent, value2, fontRenderer, enabled, enabled2);
    }
}
