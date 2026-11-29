package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TeleportToTeam implements ISpectatorMenuView, ISpectatorMenuObject
{
    private final List<ISpectatorMenuObject> itemList = Lists.<ISpectatorMenuObject>newArrayList();

    public TeleportToTeam()
    {
        Minecraft minecraft = Minecraft.getMinecraft();

        for (ScorePlayerTeam scoreplayerteam : minecraft.theWorld.getScoreboard().getTeams())
        {
            this.itemList.add(new TeleportToTeam.TeamSelectionObject(scoreplayerteam));
        }
    }

    public List<ISpectatorMenuObject> getItemList()
    {
        return this.itemList;
    }

    public IChatComponent fetchIChatComponent()
    {
        return new ChatComponentText("Select a team to teleport to");
    }

    public void applySpectatorMenu(SpectatorMenu menu)
    {
        menu.applyISpectatorMenuView(this);
    }

    public IChatComponent getSpectatorName()
    {
        return new ChatComponentText("Teleport to team member");
    }

    public void processFloat(float amountF, int alpha)
    {
        Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.texturesguispectatorwidgetsResourceLocation);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 16.0F, 0.0F, 16, 16, 256.0F, 256.0F);
    }

    public boolean checkState()
    {
        for (ISpectatorMenuObject ispectatormenuobject : this.itemList)
        {
            if (ispectatormenuobject.checkState())
            {
                return true;
            }
        }

        return false;
    }

    class TeamSelectionObject implements ISpectatorMenuObject
    {
        private final ScorePlayerTeam scorePlayerTeam;
        private final ResourceLocation resourceLocation;
        private final List<NetworkPlayerInfo> itemList;

        public TeamSelectionObject(ScorePlayerTeam scorePlayerTeam)
        {
            this.scorePlayerTeam = scorePlayerTeam;
            this.itemList = Lists.<NetworkPlayerInfo>newArrayList();

            for (String s : scorePlayerTeam.getMembershipCollection())
            {
                NetworkPlayerInfo networkplayerinfo = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(s);

                if (networkplayerinfo != null)
                {
                    this.itemList.add(networkplayerinfo);
                }
            }

            if (!this.itemList.isEmpty())
            {
                String s1 = ((NetworkPlayerInfo)this.itemList.get((new Random()).nextInt(this.itemList.size()))).getGameProfile().getName();
                this.resourceLocation = AbstractClientPlayer.getLocationSkin(s1);
                AbstractClientPlayer.getDownloadImageSkin(this.resourceLocation, s1);
            }
            else
            {
                this.resourceLocation = DefaultPlayerSkin.getDefaultSkinLegacy();
            }
        }

        public void applySpectatorMenu(SpectatorMenu menu)
        {
            menu.applyISpectatorMenuView(new TeleportToPlayer(this.itemList));
        }

        public IChatComponent getSpectatorName()
        {
            return new ChatComponentText(this.scorePlayerTeam.getTeamName());
        }

        public void processFloat(float amountF, int alpha)
        {
            int i = -1;
            String s = FontRenderer.getFormatFromString(this.scorePlayerTeam.getColorPrefix());

            if (s.length() >= 2)
            {
                i = Minecraft.getMinecraft().fontRendererObj.getColorCode(s.charAt(1));
            }

            if (i >= 0)
            {
                float f = (float)(i >> 16 & 255) / 255.0F;
                float f1 = (float)(i >> 8 & 255) / 255.0F;
                float f2 = (float)(i & 255) / 255.0F;
                Gui.drawRect(1, 1, 15, 15, MathHelper.computeIntFromFloat(f * amountF, f1 * amountF, f2 * amountF) | alpha << 24);
            }

            Minecraft.getMinecraft().getTextureManager().bindTexture(this.resourceLocation);
            GlStateManager.color(amountF, amountF, amountF, (float)alpha / 255.0F);
            Gui.drawScaledCustomSizeModalRect(2, 2, 8.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
            Gui.drawScaledCustomSizeModalRect(2, 2, 40.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
        }

        public boolean checkState()
        {
            return !this.itemList.isEmpty();
        }
    }
}
