package baritone.pathing;

import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public interface BaritoneHelperCore {
    public static final BaritoneHelperCore a_ = new BaritoneHelperCore(){};
    public static final IChatComponent b_ = new ChatComponentText(String.format("%s[%sBaritone%s]%s", EnumChatFormatting.DARK_PURPLE, EnumChatFormatting.LIGHT_PURPLE, EnumChatFormatting.DARK_PURPLE, EnumChatFormatting.GRAY));
    public static final Minecraft c_ = Minecraft.getMinecraft();

    default public void updateString(String str) {
        if (!((Boolean)BaritoneBaritoneSettingsUtil.getBaritoneSettings().chatDebug.value).booleanValue()) {
            return;
        }
        this.updateString2(str);
    }

    default public void updateString2(String str) {
        IChatComponent iChatComponent = b_.createCopy();
        iChatComponent.getChatStyle().setColor(EnumChatFormatting.GRAY);
        iChatComponent.appendSibling((IChatComponent)new ChatComponentText(" " + str));
        Minecraft.getMinecraft().addScheduledTask(() -> ((Consumer<IChatComponent>)BaritoneBaritoneSettingsUtil.getBaritoneSettings().logger.value).accept(iChatComponent));
    }
}

