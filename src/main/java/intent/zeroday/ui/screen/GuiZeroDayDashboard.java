package intent.zeroday.ui.screen;
import net.minecraft.client.gui.GuiMainMenu;
import java.util.Iterator;

import java.io.Reader;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.player.Baritone;
import intent.zeroday.module.impl.render.Gui;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.EnumChatFormattingExt;
import intent.zeroday.ui.component.GuiZeroHelperEntry;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.util.module.PickBlockChatComponent;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import intent.zeroday.util.module.PickBlockFriendsUtil;
import intent.zeroday.util.HttpPipelineExtClient;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent.Action;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.player.CheatDetection;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.ui.component.GuiZeroUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.potion.Potion;
import net.minecraft.util.FoodStats;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public final class GuiZeroDayDashboard extends GuiScreen {
   public static EntityPlayer entityPlayer;
   public static double debugFPS = 0.0;
   private transient TimerUtil timerUtil = new TimerUtil();
   public static String name = "";
   public static String inputStream;
   public static int offsetPx;
   public transient GuiZeroHelperEntry guiZeroHelperEntry;
   public static boolean hasScaledHeight;
   public static boolean hasTimerUtil;

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   private static final void syncStorage() {
      try {
         URL urL = new URL("https://intent.store/zeroday/panel/api/client/cnews.php");
         new ArrayList();
         HttpsURLConnection httpsURLConnection = (HttpsURLConnection)urL.openConnection();
         httpsURLConnection.addRequestProperty(HttpPipelineExtClient.userAgent, HttpPipelineExtClient.nameText);
         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8"));

         String readLine;
         while ((readLine = bufferedReader.readLine()) != null) {
            inputStream = readLine;
         }
      } catch (Exception ex) {
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(this.mc);
      int scaledWidth = scaledRes.getScaledWidth();
      int scaledHeight = scaledRes.getScaledHeight();
      if (mouseButton == 0) {
         int value = 0;

         for (GuiZeroHelperEntry guiZeroHelperEntry2 : GuiZeroGuiZero.itemList) {
            if (mouseX >= scaledRes.getScaledWidth() / 2 - 245.5F + 381.0F
               && mouseX <= scaledRes.getScaledWidth() / 2 - 245.5F + 381.0F + 110.0F
               && mouseY >= scaledRes.getScaledHeight() / 2 - 104 + value * 12 + 3
               && mouseY <= scaledRes.getScaledHeight() / 2 - 104 + value * 12 + 3 + 11) {
               this.guiZeroHelperEntry = guiZeroHelperEntry2;
            }

            if (this.guiZeroHelperEntry != null
               && mouseX >= scaledRes.getScaledWidth() / 2 - 240 + 381
               && mouseY >= scaledRes.getScaledHeight() / 2 + 183
               && mouseX <= scaledRes.getScaledWidth() / 2 - 240 + 381 + FontManager.customFontRenderer15.resolveIndex4("Remove")
               && mouseY <= scaledRes.getScaledHeight() / 2 + 183 + FontManager.customFontRenderer15.getHeight()) {
               GuiZeroGuiZero.updateString(this.guiZeroHelperEntry.labelText);
               this.guiZeroHelperEntry = null;
            }

            value++;
         }

         int value2 = 0;

         for (Entity entity2 : this.mc.theWorld.loadedEntityList) {
            if (!(entity2 instanceof EntityPlayerSP)
               && !entity2.getName().equals(this.mc.thePlayer.getName())
               && !entity2.getDisplayName().getFormattedText().contains("[NPC]")
               && entity2 instanceof EntityPlayer) {
               if (this.canAcceptIndex(mouseX, mouseY, value2 * 12 + 9)) {
                  entityPlayer = (EntityPlayer)entity2;
               }

               value2++;
            }
         }

         if (entityPlayer != null) {
            byte byteData = 50;
            if (mouseX >= scaledRes.getScaledWidth() / 2 - 130 + 2
               && mouseY >= scaledRes.getScaledHeight() / 2 - 130 + byteData
               && mouseX <= scaledRes.getScaledWidth() / 2 - 130 + 80 + 2
               && mouseY <= scaledRes.getScaledHeight() / 2 - 110 + byteData) {
               ZeroDayClient.updateString(
                  KillAuraCubecraftUtil.isActive() ? "/f add " + entityPlayer.getName() : "/f " + entityPlayer.getName()
               );
            }

            if (mouseX >= scaledRes.getScaledWidth() / 2 - 130 + 2
               && mouseY >= scaledRes.getScaledHeight() / 2 - 130 + 30 + byteData
               && mouseX <= scaledRes.getScaledWidth() / 2 - 130 + 98 + 2
               && mouseY <= scaledRes.getScaledHeight() / 2 - 110 + 30 + byteData) {
               if (!GuiZeroGuiZero.canAcceptString(entityPlayer.getName())) {
                  GuiZeroGuiZero.handleString(entityPlayer.getName(), entityPlayer.getName());
                  ZeroDayClient.updateString2("\u00a7aAdded \u00a7f" + entityPlayer.getName() + " to friends list. ");
                  String str = "https://minecraft-statistic.net/en/player/" + entityPlayer.getName() + ".html";
                  new PickBlockChatComponent()
                     .resolvePickBlockChatComponent2("\u00a7r\u00a72[\u00a7aZeroDay\u00a72] \u00a7rHere is their statistics", EnumChatFormattingExt.STYLE_8)
                     .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_12)
                     .resolvePickBlockChatComponent2("\u00a7a", EnumChatFormattingExt.STYLE_3)
                     .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_2)
                     .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_3)
                     .resolvePickBlockChatComponent3("\u00a7r\u00a7a" + str, new ClickEvent(Action.OPEN_URL, str), EnumChatFormattingExt.STYLE_3)
                     .updateState();
                  PickBlockFriendsUtil.updateState();
                  return;
               }

               GuiZeroGuiZero.updateString(entityPlayer.getName());
               ZeroDayClient.updateString2("\u00a7cRemoved \u00a7f" + entityPlayer.getName() + " from friends list.");
               PickBlockFriendsUtil.updateState();
            }

            if (mouseX >= scaledRes.getScaledWidth() / 2 - 130 + 108 + 2
               && mouseY >= scaledRes.getScaledHeight() / 2 - 130 + 30 + byteData
               && mouseX <= scaledRes.getScaledWidth() / 2 - 130 + 80 + 86 + 2
               && mouseY <= scaledRes.getScaledHeight() / 2 - 110 + 30 + byteData) {
               if (!Baritone.hasThePlayer) {
                  ZeroDayClient.resolveModule("Baritone").toggle();
               }

               boolean enabled = false;
               if (BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore() != null
                  && BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess() != null
                  && BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess().getPredicate2() != null
                  && BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess().getPredicate2().contains(entityPlayer)) {
                  enabled = true;
               }

               if (enabled) {
                  ZeroDayClient.updateString("stop");
               } else {
                  ZeroDayClient.updateString("follow " + entityPlayer.getName());
               }
            }

            if (mouseX >= scaledRes.getScaledWidth() / 2 - 130 + 2
               && mouseY >= scaledRes.getScaledHeight() / 2 - 110 + 40 + byteData
               && mouseX <= scaledRes.getScaledWidth() / 2 - 130 + 80 + 86 + 2
               && mouseY <= scaledRes.getScaledHeight() / 2 - 110 + 60 + byteData) {
               hasScaledHeight = true;
            } else {
               hasScaledHeight = false;
            }

            if (mouseX >= scaledRes.getScaledWidth() / 2 - 130 + 90 + 2
               && mouseY >= scaledRes.getScaledHeight() / 2 - 130 + byteData
               && mouseX <= scaledRes.getScaledWidth() / 2 - 130 + 80 + 86 + 2
               && mouseY <= scaledRes.getScaledHeight() / 2 - 110 + byteData) {
               ZeroDayClient.updateString("/msg " + entityPlayer.getName() + " " + name);
               name = "";
               hasScaledHeight = false;
            }
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        ScaledResolution sr = new ScaledResolution(this.mc);
        if (GuiZeroDayDashboard.debugFPS < 252.0) {
            Minecraft.getMinecraft();
            GuiZeroDayDashboard.debugFPS += (252.0 - GuiZeroDayDashboard.debugFPS) / ((double)(8 * Minecraft.getDebugFPS()) * 0.04);
        }
        GuiMusicEntityLiving.renderAngle4(
            (float)((double)(sr.getScaledWidth() / 2) - GuiZeroDayDashboard.debugFPS) * (float)sr.getScaleFactor(),
            (float)((double)(sr.getScaledHeight() / 2) - GuiZeroDayDashboard.debugFPS) * (float)sr.getScaleFactor(),
            (float)((double)(sr.getScaledWidth() / 2) + GuiZeroDayDashboard.debugFPS) * (float)sr.getScaleFactor(),
            (float)((double)(sr.getScaledHeight() / 2) + GuiZeroDayDashboard.debugFPS) * (float)sr.getScaleFactor()
        );
        int scaleH = Display.getHeight() / sr.getScaledHeight();
        int scaleW = Display.getWidth() / sr.getScaledWidth();
        String title = "Dashboard";
        FontManager.customFontRenderer28.resolveIndex9(title, (float)(sr.getScaledWidth() / 2 - FontManager.customFontRenderer28.resolveIndex4(title) / 2), (float)(sr.getScaledHeight() / 2 - 220), -1);
        float bgAlpha = 170.0f / 255.0f;
        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/DBBackground.png"));
        net.minecraft.client.gui.Gui.processDouble10((double)(sr.getScaledWidth() / 2 - 250), (double)(sr.getScaledHeight() / 2 - 200), 0.0, 0.0, 500.0, 400.0, 500.0, 400.0);
        GlStateManager.color(1.0f, 1.0f, 1.0f);
        if (GuiZeroDayDashboard.inputStream != null && GuiZeroDayDashboard.inputStream.contains("~")) {
            FontManager.customFontRenderer15.resolveIndex9(
                GuiZeroDayDashboard.inputStream.split("~")[1],
                (float)(sr.getScaledWidth() / 2 - FontManager.customFontRenderer15.resolveIndex4((GuiZeroDayDashboard.inputStream.split("~")[1].contains("\u00a7l") ? "111" : "") + GuiZeroDayDashboard.inputStream.split("~")[1]) / 2),
                (float)(sr.getScaledHeight() / 2 - 190),
                -1
            );
            int lineIdx = 0;
            for (Object newsLineObj : FontManager.customFontRenderer15.resolveList(GuiZeroDayDashboard.inputStream.split("~")[2], 400.0)) {
                String newsLine = (String) newsLineObj;
                FontManager.customFontRenderer15.resolveIndex9(newsLine, (float)(sr.getScaledWidth() / 2 - FontManager.customFontRenderer15.resolveIndex4(newsLine) / 2), (float)(sr.getScaledHeight() / 2 - 178 + lineIdx * 10), -1);
                ++lineIdx;
            }
        }
        float barR = 68.0f / 255.0f;
        float barG = 68.0f / 255.0f;
        float barB = 68.0f / 255.0f;
        String friendsHeader = "Friends";
        int friendIdx = 0;
        FontManager.customFontRenderer28.resolveIndex9(friendsHeader, (float)(sr.getScaledWidth() / 2 - FontManager.customFontRenderer28.resolveIndex4(friendsHeader) / 2 + 190), (float)(sr.getScaledHeight() / 2) - 124.5f, -1);
        for (Object friendObj : GuiZeroGuiZero.itemList) {
            GuiZeroHelperEntry friendEntry = (GuiZeroHelperEntry) friendObj;
            if ((float)mouseX >= (float)(sr.getScaledWidth() / 2) - 245.5f + 381.0f
                && (float)mouseX <= (float)(sr.getScaledWidth() / 2) - 245.5f + 381.0f + 110.0f
                && mouseY >= sr.getScaledHeight() / 2 - 104 + friendIdx * 12 + 3
                && mouseY <= sr.getScaledHeight() / 2 - 104 + friendIdx * 12 + 3 + 11) {
                GlStateManager.color(barR, barG, barB, bgAlpha);
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/dbselectbars.png"));
                net.minecraft.client.gui.Gui.processDouble10((double)((float)(sr.getScaledWidth() / 2) - 245.5f + 381.0f), (double)(sr.getScaledHeight() / 2 - 104 + friendIdx * 12 + 3), 0.0, 0.0, 110.0, 11.0, 110.0, 11.0);
            }
            if (friendEntry == this.guiZeroHelperEntry) {
                GlStateManager.color(barR, barG, barB, 0.9f);
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/dbselectbars.png"));
                net.minecraft.client.gui.Gui.processDouble10((double)((float)(sr.getScaledWidth() / 2) - 245.5f + 381.0f), (double)(sr.getScaledHeight() / 2 - 104 + friendIdx * 12 + 3), 0.0, 0.0, 110.0, 11.0, 110.0, 11.0);
                int removeColor = (mouseX >= sr.getScaledWidth() / 2 - 240 + 381
                    && mouseY >= sr.getScaledHeight() / 2 + 183
                    && mouseX <= sr.getScaledWidth() / 2 - 240 + 381 + FontManager.customFontRenderer15.resolveIndex4("Remove")
                    && mouseY <= sr.getScaledHeight() / 2 + 183 + FontManager.customFontRenderer15.getHeight())
                    ? -1426063361 : -1;
                FontManager.customFontRenderer15.resolveIndex9("Remove", (float)(sr.getScaledWidth() / 2 - 240 + 381), (float)(sr.getScaledHeight() / 2 + 183), removeColor);
            }
            FontManager.customFontRenderer15.resolveIndex9("\u00a7a" + friendEntry.labelText, (float)(sr.getScaledWidth() / 2 - 240 + 381), (float)(sr.getScaledHeight() / 2 - 100 + friendIdx * 12), -1);
            ++friendIdx;
        }
        int playerIdx = 0;
        for (Entity ent : this.mc.theWorld.loadedEntityList) {
            if (ent instanceof EntityPlayerSP || ent.getName().equals(this.mc.thePlayer.getName()) || ent.getDisplayName().getFormattedText().contains("[NPC]") || !(ent instanceof EntityPlayer)) {
                continue;
            }
            if (this.canAcceptIndex(mouseX, mouseY, playerIdx * 12 + 9)) {
                GlStateManager.color(barR, barG, barB, bgAlpha);
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/dbselectbars.png"));
                net.minecraft.client.gui.Gui.processDouble10((double)((float)(sr.getScaledWidth() / 2) - 245.5f), (double)(sr.getScaledHeight() / 2 - 147 + playerIdx * 12 + 3), 0.0, 0.0, 110.0, 11.0, 110.0, 11.0);
            }
            CheatDetection cheatDet = (CheatDetection) ZeroDayClient.resolveModule("CheatDetection");
            boolean flagged = cheatDet.cheatDetectionEntityPlayer.canAcceptEntityPlayer((EntityPlayer) ent)
                && cheatDet.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper((EntityPlayer) ent).active;
            String fmtName = ent.getDisplayName().getFormattedText().substring(0, 2).contains("\u00a7")
                ? ent.getDisplayName().getFormattedText().substring(0, 2) + ent.getName()
                : ent.getName();
            FontManager.customFontRenderer15.resolveIndex9((flagged ? "\u00a7c[H]\u00a7r " : "") + fmtName, (float)(sr.getScaledWidth() / 2 - 240), (float)(sr.getScaledHeight() / 2 - 143 + playerIdx * 12), -1);
            ++playerIdx;
        }
        int nameOffsetX = 62;
        int btnPadX = 2;
        if (GuiZeroDayDashboard.entityPlayer != null) {
            int panelOffsetY = 50;
            CheatDetection cheatDet = (CheatDetection) ZeroDayClient.resolveModule("CheatDetection");
            boolean isHacker = cheatDet.cheatDetectionEntityPlayer.canAcceptEntityPlayer(GuiZeroDayDashboard.entityPlayer)
                && cheatDet.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(GuiZeroDayDashboard.entityPlayer).active;
            int baseX = sr.getScaledWidth() / 2 - 130;
            FontManager.customFontRenderer15.resolveIndex9((isHacker ? "\u00a7cHacker\u00a7r " : "") + GuiZeroDayDashboard.entityPlayer.getDisplayName().getFormattedText(), (float)(baseX + nameOffsetX), (float)(sr.getScaledHeight() / 2 - 190 + panelOffsetY + 2), -1);
            FontManager.customFontRenderer15.resolveIndex9(String.valueOf(GuiZeroUtil.transformAngle(GuiZeroDayDashboard.entityPlayer.getDistanceToEntity(this.mc.thePlayer), 1)) + " Blocks Away", (float)(baseX + nameOffsetX), (float)(sr.getScaledHeight() / 2 - 190 + 14 + panelOffsetY), -1);
            GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 130 + panelOffsetY, baseX + 80 + btnPadX, sr.getScaledHeight() / 2 - 110 + panelOffsetY, -1879048192);
            FontManager.customFontRenderer15.resolveIndex9("Friend Request", (float)(sr.getScaledWidth() / 2 - 126 + btnPadX), (float)(sr.getScaledHeight() / 2 - 124 + panelOffsetY), -1);
            GuiZeroDayDashboard.processInt14(baseX + 90 + btnPadX, sr.getScaledHeight() / 2 - 130 + panelOffsetY, baseX + 80 + 86 + btnPadX, sr.getScaledHeight() / 2 - 110 + panelOffsetY, -1879048192);
            FontManager.customFontRenderer15.resolveIndex9("Send Message", (float)(sr.getScaledWidth() / 2 - 126 + 90 + btnPadX), (float)(sr.getScaledHeight() / 2 - 124 + panelOffsetY), -1);
            GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 130 + 30 + panelOffsetY, baseX + 98 + btnPadX, sr.getScaledHeight() / 2 - 110 + 30 + panelOffsetY, -1879048192);
            FontManager.customFontRenderer15.resolveIndex9(GuiZeroGuiZero.canAcceptString(GuiZeroDayDashboard.entityPlayer.getName()) ? "UnFriend from List" : "Add to Friends List", (float)(sr.getScaledWidth() / 2 - 126 + btnPadX), (float)(sr.getScaledHeight() / 2 - 124 + 30 + panelOffsetY), -1);
            GuiZeroDayDashboard.processInt14(baseX + 108 + btnPadX, sr.getScaledHeight() / 2 - 130 + 30 + panelOffsetY, baseX + 166 + btnPadX, sr.getScaledHeight() / 2 - 110 + 30 + panelOffsetY, -1879048192);
            boolean following = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore() != null
                && BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess() != null
                && BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess().getPredicate2() != null
                && BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess().getPredicate2().contains(GuiZeroDayDashboard.entityPlayer);
            FontManager.customFontRenderer15.resolveAngle6(following ? "Stop Follow" : "Follow", (float)(baseX + 108 + btnPadX + 29), (float)(sr.getScaledHeight() / 2 - 124 + 30 + panelOffsetY), -1);
            if (isHacker) {
                GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 110 + 80 + panelOffsetY, baseX + 80 + 86 + btnPadX, sr.getScaledHeight() / 2 - 110 + 140 + panelOffsetY + 24, 0x60000000);
                GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 110 + 80 + panelOffsetY, baseX + 80 + 86 + btnPadX, sr.getScaledHeight() / 2 - 110 + 97 + panelOffsetY, 0x60000000);
                GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 110 + 140 + panelOffsetY - 2 + 10, baseX + 80 + 86 + btnPadX, sr.getScaledHeight() / 2 - 110 + 140 + panelOffsetY + 24, 0x60000000);
                Integer pingMs = Integer.valueOf(((KillAura) ZeroDayClient.resolveModule("KillAura")).resolveString2(GuiZeroDayDashboard.entityPlayer));
                FontManager.customFontRenderer15.resolveIndex9("Hacker Analysis", (float)(baseX + btnPadX + 4), (float)(sr.getScaledHeight() / 2 - 110 + 84 + panelOffsetY), -1);
                FontManager.customFontRenderer15.resolveIndex9(pingMs + "ms", (float)(baseX + 80 + 86 + btnPadX - FontManager.customFontRenderer15.resolveIndex4(pingMs + "ms") - 4), (float)(sr.getScaledHeight() / 2 - 110 + 84 + panelOffsetY), -1);
                FontManager.customFontRenderer17.resolveIndex9("Detected", (float)(baseX + 5), (float)(sr.getScaledHeight() / 2 - 110 + 84 + panelOffsetY + 13 + 3), -1);
                int boxWidth = 166;
                int wrapIdx = 0;
                for (String detLine : this.mc.fontRendererObj.listFormattedStringToWidth(cheatDet.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(GuiZeroDayDashboard.entityPlayer).getString2(), (int)((float)boxWidth * 1.2f))) {
                    FontManager.customFontRenderer17.resolveIndex9(detLine, (float)(baseX + 5), (float)(sr.getScaledHeight() / 2 - 110 + 84 + panelOffsetY + 13 + 14 + wrapIdx * 8), -1);
                    ++wrapIdx;
                }
                FontManager.customFontRenderer15.resolveIndex9(
                    "Cheats: " + cheatDet.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(GuiZeroDayDashboard.entityPlayer).getIndex2()
                        + " | Violations: " + cheatDet.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(GuiZeroDayDashboard.entityPlayer).getIndex(),
                    (float)(baseX + 5),
                    (float)(sr.getScaledHeight() / 2 - 110 + 84 + panelOffsetY + 13 + 14 + 28 + 3 + 10),
                    -1
                );
            }
            GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 110 + 40 + panelOffsetY, baseX + 80 + 86 + btnPadX, sr.getScaledHeight() / 2 - 110 + 60 + panelOffsetY, 0x60000000);
            GuiZeroDayDashboard.processInt14(baseX + btnPadX, sr.getScaledHeight() / 2 - 110 + 58 + panelOffsetY, baseX + 80 + 86 + btnPadX, sr.getScaledHeight() / 2 - 110 + 60 + panelOffsetY, -1879048192);
            if (!GuiZeroDayDashboard.name.isEmpty() || GuiZeroDayDashboard.hasScaledHeight) {
                FontManager.customFontRenderer15.resolveIndex9(GuiZeroDayDashboard.name, (float)(sr.getScaledWidth() / 2 - 126 + btnPadX), (float)(sr.getScaledHeight() / 2 - 110 + 45 + panelOffsetY), -3355444);
            } else {
                FontManager.customFontRenderer15.resolveIndex9("Message", (float)(sr.getScaledWidth() / 2 - 126 + btnPadX), (float)(sr.getScaledHeight() / 2 - 110 + 45 + panelOffsetY), -7303024);
            }
            if (GuiZeroDayDashboard.hasScaledHeight) {
                if (this.timerUtil.hasTimeElapsed(500L, true)) {
                    GuiZeroDayDashboard.hasTimerUtil = !GuiZeroDayDashboard.hasTimerUtil;
                }
                if (GuiZeroDayDashboard.hasTimerUtil) {
                    GuiZeroDayDashboard.processInt14(
                        sr.getScaledWidth() / 2 - 125 + FontManager.customFontRenderer15.resolveIndex4(GuiZeroDayDashboard.name) + btnPadX,
                        sr.getScaledHeight() / 2 - 110 + 41 + panelOffsetY,
                        sr.getScaledWidth() / 2 - 123 + FontManager.customFontRenderer15.resolveIndex4(GuiZeroDayDashboard.name) + btnPadX,
                        sr.getScaledHeight() / 2 - 110 + 57 + panelOffsetY,
                        0x60AAAAAA
                    );
                }
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.mc.getTextureManager().bindTexture(GuiZeroDayDashboard.icons);
            GlStateManager.enableBlend();
            EntityPlayer target = GuiZeroDayDashboard.entityPlayer;
            int curHealth = MathHelper.ceiling_float_int(target.getHealth());
            boolean blink = this.mc.ingameGUI.healthUpdateCounter > (long)this.mc.ingameGUI.updateCounter && (this.mc.ingameGUI.healthUpdateCounter - (long)this.mc.ingameGUI.updateCounter) / 3L % 2L == 1L;
            if (curHealth < this.mc.ingameGUI.playerHealth && target.hurtResistantTime > 0) {
                this.mc.ingameGUI.lastSystemTime = Minecraft.getSystemTime();
                this.mc.ingameGUI.healthUpdateCounter = this.mc.ingameGUI.updateCounter + 20;
            } else if (curHealth > this.mc.ingameGUI.playerHealth && target.hurtResistantTime > 0) {
                this.mc.ingameGUI.lastSystemTime = Minecraft.getSystemTime();
                this.mc.ingameGUI.healthUpdateCounter = this.mc.ingameGUI.updateCounter + 10;
            }
            if (Minecraft.getSystemTime() - this.mc.ingameGUI.lastSystemTime > 1000L) {
                this.mc.ingameGUI.playerHealth = curHealth;
                this.mc.ingameGUI.lastPlayerHealth = curHealth;
                this.mc.ingameGUI.lastSystemTime = Minecraft.getSystemTime();
            }
            this.mc.ingameGUI.playerHealth = curHealth;
            int prevHealth = this.mc.ingameGUI.lastPlayerHealth;
            this.mc.ingameGUI.rand.setSeed(this.mc.ingameGUI.updateCounter * 312871);
            boolean foodBlink = false;
            FoodStats foodStats = target.getFoodStats();
            int foodLevel = foodStats.getFoodLevel();
            int prevFoodLevel = foodStats.getPrevFoodLevel();
            IAttributeInstance maxHealthAttr = target.getEntityAttribute(SharedMonsterAttributes.maxHealth);
            int barLeft = sr.getScaledWidth() / 2 - 131 + nameOffsetX;
            int barRight = sr.getScaledWidth() / 2 - 50 + nameOffsetX;
            int barTop = sr.getScaledHeight() - 239;
            float maxHealth = (float) maxHealthAttr.getAttributeValue();
            float absorption = target.getAbsorptionAmount();
            int healthRows = MathHelper.ceiling_float_int((maxHealth + absorption) / 2.0f / 10.0f);
            int rowHeight = Math.max(10 - (healthRows - 2), 3);
            float remAbsorption = absorption;
            int armorValue = target.getTotalArmorValue();
            int regenIdx = -1;
            if (target.isPotionActive(Potion.regeneration)) {
                regenIdx = this.mc.ingameGUI.updateCounter % MathHelper.ceiling_float_int(maxHealth + 5.0f);
            }
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            double skinH = 32.0;
            double skinW = 32.0;
            double scaleDiv = 20.0;
            double texU = 32.0;
            double texV = 32.0;
            try {
                if (target.getUniqueID() != null && this.mc.getNetHandler().getPlayerInfo(target.getUniqueID()).getLocationSkin() != null) {
                    this.mc.getTextureManager().bindTexture(this.mc.getNetHandler().getPlayerInfo(target.getUniqueID()).getLocationSkin());
                }
            } catch (Exception ignored) {
            }
            GlStateManager.translate(10.0f, 10.0f, 0.0f);
            GlStateManager.scale(32.0 / scaleDiv, 32.0 / scaleDiv, 0.0);
            if (GuiZeroDayDashboard.entityPlayer.isInvisible()) {
                GlStateManager.color(1.0f, 1.0f, 1.0f, 0.5f);
            }
            this.processDouble7((double)(sr.getScaledWidth() / 2 - 138) / (32.0 / scaleDiv), (double)(sr.getScaledHeight() / 2 - 200 + panelOffsetY) / (32.0 / scaleDiv), texU, texV, skinW, skinH);
            if (GuiZeroDayDashboard.entityPlayer.isInvisible()) {
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            this.mc.getTextureManager().bindTexture(GuiZeroDayDashboard.icons);
            boolean hasFullArmor = false;
            for (int armorIdx = 0; armorIdx < 10; ++armorIdx) {
                if (armorValue > 0) {
                    int iconX = barLeft + armorIdx * 8;
                    if (armorIdx * 2 + 1 < armorValue) {
                        this.drawTexturedModalRect(iconX, sr.getScaledHeight() / 2 - 170 + 6 + panelOffsetY, 34, 9, 9, 9);
                        hasFullArmor = true;
                    }
                    if (armorIdx * 2 + 1 == armorValue) {
                        this.drawTexturedModalRect(iconX, sr.getScaledHeight() / 2 - 170 + 6 + panelOffsetY, 25, 9, 9, 9);
                    }
                    if (armorIdx * 2 + 1 > armorValue) {
                        this.drawTexturedModalRect(iconX, sr.getScaledHeight() / 2 - 170 + 6 + panelOffsetY, 16, 9, 9, 9);
                    }
                }
            }
            for (int heartIdx = MathHelper.ceiling_float_int((maxHealth + absorption) / 2.0f) - 1; heartIdx >= 0; --heartIdx) {
                int heartTexX = 16;
                if (target.isPotionActive(Potion.poison)) {
                    heartTexX += 36;
                } else if (target.isPotionActive(Potion.wither)) {
                    heartTexX += 72;
                }
                int blinkOffset = blink ? 1 : 0;
                int row = MathHelper.ceiling_float_int((float)(heartIdx + 1) / 10.0f) - 1;
                int iconX = barLeft + heartIdx % 10 * 8;
                int iconY = barTop - row * rowHeight;
                if (curHealth <= 4) {
                    iconY += this.mc.ingameGUI.rand.nextInt(2);
                }
                if (heartIdx == regenIdx) {
                    iconY -= 2;
                }
                int hardcoreV = target.worldObj.getWorldInfo().isHardcoreModeEnabled() ? 5 : 0;
                int heartDrawY = sr.getScaledHeight() / 2 - 170 + (hasFullArmor ? 16 : 6) + panelOffsetY;
                this.drawTexturedModalRect(iconX, heartDrawY, 16 + blinkOffset * 9, 9 * hardcoreV, 9, 9);
                if (blink) {
                    if (heartIdx * 2 + 1 < prevHealth) {
                        this.drawTexturedModalRect(iconX, heartDrawY, heartTexX + 54, 9 * hardcoreV, 9, 9);
                    }
                    if (heartIdx * 2 + 1 == prevHealth) {
                        this.drawTexturedModalRect(iconX, heartDrawY, heartTexX + 63, 9 * hardcoreV, 9, 9);
                    }
                }
                if (remAbsorption > 0.0f) {
                    if (remAbsorption == absorption && absorption % 2.0f == 1.0f) {
                        this.drawTexturedModalRect(iconX, heartDrawY, heartTexX + 153, 9 * hardcoreV, 9, 9);
                    } else {
                        this.drawTexturedModalRect(iconX, heartDrawY, heartTexX + 144, 9 * hardcoreV, 9, 9);
                    }
                    remAbsorption -= 2.0f;
                } else {
                    if (heartIdx * 2 + 1 < curHealth) {
                        this.drawTexturedModalRect(iconX, heartDrawY, heartTexX + 36, 9 * hardcoreV, 9, 9);
                    }
                    if (heartIdx * 2 + 1 == curHealth) {
                        this.drawTexturedModalRect(iconX, heartDrawY, heartTexX + 45, 9 * hardcoreV, 9, 9);
                    }
                }
            }
            if (target.ridingEntity == null) {
                for (int foodIdx = 0; foodIdx < 10; ++foodIdx) {
                    int foodTexX = 16;
                    int bgIdx = 0;
                    if (target.isPotionActive(Potion.hunger)) {
                        foodTexX += 36;
                        bgIdx = 13;
                    }
                    if (target.getFoodStats().getSaturationLevel() <= 0.0f && this.mc.ingameGUI.updateCounter % (foodLevel * 3 + 1) == 0) {
                        this.mc.ingameGUI.rand.nextInt(3);
                    }
                    if (foodBlink) {
                        bgIdx = 1;
                    }
                    int iconX = barRight - foodIdx * 8 - 9;
                    int foodDrawY = sr.getScaledHeight() / 2 - 170 + (hasFullArmor ? 25 : 16) + panelOffsetY;
                    this.drawTexturedModalRect(iconX, foodDrawY, 16 + bgIdx * 9, 27, 9, 9);
                    if (foodBlink) {
                        if (foodIdx * 2 + 1 < prevFoodLevel) {
                            this.drawTexturedModalRect(iconX, foodDrawY, foodTexX + 54, 27, 9, 9);
                        }
                        if (foodIdx * 2 + 1 == prevFoodLevel) {
                            this.drawTexturedModalRect(iconX, foodDrawY, foodTexX + 63, 27, 9, 9);
                        }
                    }
                    if (foodIdx * 2 + 1 < foodLevel) {
                        this.drawTexturedModalRect(iconX, foodDrawY, foodTexX + 36, 27, 9, 9);
                    }
                    if (foodIdx * 2 + 1 == foodLevel) {
                        this.drawTexturedModalRect(iconX, foodDrawY, foodTexX + 45, 27, 9, 9);
                    }
                }
            }
        }
        GuiMusicEntityLiving.renderOverlay();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      
      if (keyCode == 1) {
         this.mc.displayGuiScreen(null);
         hasScaledHeight = false;
      }

      if (keyCode == ZeroDayClient.resolveModule("Dashboard").getKeyBind() && !hasScaledHeight) {
         this.mc.displayGuiScreen(null);
      }

      if (hasScaledHeight) {
         if (net.minecraft.client.gui.GuiMainMenu.itemList.contains(String.valueOf(typedChar).toLowerCase())) {
            name = name + typedChar;
         }

         if (keyCode == 14 && !name.isEmpty()) {
            name = name.substring(0, name.length() - 1);
         }
      }

      if (keyCode == 28) {
         ZeroDayClient.updateString("/msg " + entityPlayer.getName() + " " + name);
         name = "";
      }
   }

   @Override
   public void initGui() {
      
      this.guiZeroHelperEntry = null;
      new ScaledResolution(this.mc);
      debugFPS = 0.0;
      if (((Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }

      if (inputStream == null) {
         new Thread(GuiZeroDayDashboard::syncStorage).start();
      }
   }

   private boolean canAcceptIndex(int posX, int posY, int posZ) {
      ScaledResolution scaledRes2 = new ScaledResolution(this.mc);
      return posX >= scaledRes2.getScaledWidth() / 2 - 240 - 6
         && posY >= scaledRes2.getScaledHeight() / 2 - 142 + posZ - 12
         && posX <= scaledRes2.getScaledWidth() / 2 - 140 + 4
         && posY <= scaledRes2.getScaledHeight() / 2 - 143 + posZ + 0;
   }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
   }

   private boolean canAcceptIndex2(int value, int value2) {
      ScaledResolution scaledRes3 = new ScaledResolution(this.mc);
      return value >= scaledRes3.getScaledWidth() / 2 - 100
         && value2 >= scaledRes3.getScaledHeight() / 2 - 100
         && value <= scaledRes3.getScaledWidth() / 2 + 200
         && value2 <= scaledRes3.getScaledHeight() / 2 + 30
         && value >= 0
         && value <= this.width
         && value2 <= this.height - 50;
   }

   public static final List<String> resolveList(String str, int value) {
      ArrayList list = new ArrayList();
      int count = str.length();
      int value2 = 0;
      int value3 = value;
      if (count > value) {
         int value4 = count / value + 1;
         int[] intValArr = new int[value4];

         for (int idx = 0; idx < value4 - 1; idx++) {
            int value5 = value;
            intValArr[idx] = value3;
            if (str.charAt(value3 - 1) != ' ') {
               if (str.charAt(value3 - 2) == ' ') {
                  list.add(str.substring(value2, value3 - 1));
                  value2 = value3 - 1;
                  value3 = value3 - 1 + value5;
               } else if (str.charAt(value3 - 2) != ' ' && str.charAt(value3) == ' ') {
                  list.add(str.substring(value2, value3));
                  value2 = value3;
                  value3 += value5;
               } else if (str.charAt(value3 - 2) != ' ') {
                  list.add(str.substring(value2, value3) + "-");
                  value2 = value3;
                  value3 += value5;
               } else if (str.charAt(value3 + 2) == ' ') {
                  int value6 = str.substring(value2, value3).lastIndexOf("");
                  list.add(str.substring(value2, value6));
                  value2 = value6;
                  value3 = value6 + value5;
               }
            } else {
               list.add(str.substring(value2, value3));
               value2 = value3;
               value3 += value5;
            }
         }

         list.add(str.substring(intValArr[value4 - 2], count));
      }

      return list;
   }

   public void updateState() {
      
      
      this.mc.displayGuiScreen(null);
   }
}
