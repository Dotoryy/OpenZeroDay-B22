package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.module.impl.render.ArrayList;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.screen.GuiApi;
import intent.zeroday.ui.screen.GuiBack;
import intent.zeroday.ui.screen.GuiConfigManager;
import intent.zeroday.ui.screen.GuiDiscordIntegrated;
import intent.zeroday.ui.screen.GuiFeatures;
import intent.zeroday.util.Vec3dPoint;
import intent.zeroday.ui.component.MainMenuParticleSystem;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.GuiFeaturesUtilHelper;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.MainmenuHelper;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.TimerUtilHelper;
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class GuiMainMenu extends GuiScreen implements GuiYesNoCallback
{
    private static final AtomicInteger THREAD_COUNTER = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    private static final Random RANDOM = new Random();
    private static final ResourceLocation splashTexts = new ResourceLocation("texts/splashes.txt");
    private static final ResourceLocation minecraftTitleTextures = new ResourceLocation("textures/gui/title/minecraft.png");
    private static final ResourceLocation[] titlePanoramaPaths = new ResourceLocation[]
    {
        new ResourceLocation("textures/gui/title/background/panorama_0.png"),
        new ResourceLocation("textures/gui/title/background/panorama_1.png"),
        new ResourceLocation("textures/gui/title/background/panorama_2.png"),
        new ResourceLocation("textures/gui/title/background/panorama_3.png"),
        new ResourceLocation("textures/gui/title/background/panorama_4.png"),
        new ResourceLocation("textures/gui/title/background/panorama_5.png")
    };
    public static final String forMoreText = "Please click " + EnumChatFormatting.UNDERLINE + "here" + EnumChatFormatting.RESET + " for more information.";

    public static int intValue;
    public boolean enabledFlag;
    public static String textValue5;
    public static float updateCounter;
    public static boolean staticFlag;
    public float floatValue;
    public float floatValue2;
    public static int panoramaTimer;
    public static boolean initializingBrowserField;
    public float floatValue3;
    private TimerUtil menuTimer;
    public float floatValue4;
    public static boolean staticFlag2;
    private int skyboxTimer;
    public float floatValue5;
    public static String textValue;
    public static float floatValue6;
    private String openGLWarning2;
    public float floatValue7;
    public static float floatValue8;
    public static float floatValue27;
    public float floatValue28;
    private String splashText;
    public static double doubleValue;
    public static int intValue8;
    public float floatValue9;
    public static boolean staticFlag3;
    public MainMenuParticleSystem clientHelperUtilHelper;
    public static int intValue9;
    public static double doubleValue2;
    public float floatValue10;
    public static String textValue6;
    public static boolean staticFlag4;
    public float floatValue11;
    private DynamicTexture viewportTexture;
    private float splashRoll;
    MainmenuHelper mainmenuHelper;
    public static List<String> itemList;
    public static double doubleValue3;
    public static boolean staticFlag5;
    public static double doubleValue4;
    public static String textValue2;
    public static String textValue3;
    public static boolean staticFlag6;
    private final Object threadLock;
    public static double doubleValue5;
    public static boolean staticFlag10;
    public static double doubleValue6;
    public static boolean staticFlag7;
    private ResourceLocation backgroundTexture;
    public float floatValue12;
    public static boolean staticFlag11;
    public float floatValue13;
    public float floatValue14;
    public float floatValue15;
    public static int intValue10;
    public static int intValue2;
    public TimerUtilHelper timerUtilHelper;
    public static double doubleValue7;
    public static int intValue3;
    public float floatValue16;
    private GuiButton buttonResetDemo;
    public static float floatValue17;
    public static AnimationTimer animationTimer;
    public float floatValue18;
    public float floatValue19;
    public static float floatValue20;
    public float floatValue21;
    private String openGLWarningLink;
    public static int intValue4;
    public float floatValue22;
    public static boolean staticFlag12;
    public float floatValue23;
    public static float floatValue29;
    public float floatValue24;
    public static int intValue5;
    private boolean realmsCheckInitialized;
    public static boolean staticFlag8;
    public static String textValue4;
    public static int intValue6;
    private GuiButton realmsButton;
    public static AnimationTimer animationTimer2;
    public static int intValue7;
    public static float floatValue30;
    public static boolean staticFlag9;
    public static float floatValue25;
    private String openGLWarning1;
    public static double doubleValue8;
    public float floatValue26;

    private int warning2Width;
    private int warning1Width;
    private int warningLeft;
    private int warningTop;
    private int warningRight;
    private int warningBottom;

    static
    {
        itemList = Arrays.asList(
            "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m",
            "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z",
            " ", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0",
            "!", "@", "#", "$", "%", "^", "&", "*", "(", ")", "<", ">", "?",
            "-", "=", "_", "+", "[", "]", "{", "}", ";", "'", ",", ".", ":",
            "`", "~", "|"
        );
        staticFlag3 = true;
        textValue4 = "";
        textValue = "";
        intValue3 = 0;
        animationTimer = new AnimationTimer();
        animationTimer2 = new AnimationTimer();
        textValue2 = "Off";
        textValue6 = forMoreText;
        String previousTitle = Display.getTitle();
        Display.setTitle(Display.getTitle() + " - Initializing Browser (This may take a while)");
        GuiClientCefBrowser.guiClientCefBrowser.updateState3();
        Display.setTitle(previousTitle);
        initializingBrowserField = false;
    }

    public GuiMainMenu()
    {
        this.menuTimer = new TimerUtil();
        this.timerUtilHelper = new TimerUtilHelper();
        this.realmsCheckInitialized = true;
        this.threadLock = new Object();
        this.enabledFlag = false;
        this.mainmenuHelper = new MainmenuHelper();
        this.openGLWarning2 = textValue6;
        this.splashText = "missingno";
        BufferedReader splashReader = null;

        try
        {
            List<String> splashes = Lists.<String>newArrayList();
            splashReader = new BufferedReader(new InputStreamReader(Minecraft.getMinecraft().getResourceManager().getResource(splashTexts).getInputStream(), Charsets.UTF_8));
            String line;

            while ((line = splashReader.readLine()) != null)
            {
                line = line.trim();

                if (!line.isEmpty())
                {
                    splashes.add(line);
                }
            }

            if (!splashes.isEmpty())
            {
                while (true)
                {
                    this.splashText = splashes.get(RANDOM.nextInt(splashes.size()));

                    if (this.splashText.hashCode() != 125780783)
                    {
                        break;
                    }
                }
            }
        }
        catch (IOException ignored)
        {
        }
        finally
        {
            if (splashReader != null)
            {
                try
                {
                    splashReader.close();
                }
                catch (IOException ignored)
                {
                }
            }
        }

        this.splashRoll = RANDOM.nextFloat();
        this.openGLWarning1 = "";

        if (!GLContext.getCapabilities().OpenGL20 && !OpenGlHelper.areShadersSupported())
        {
            this.openGLWarning1 = I18n.format("title.oldgl1", new Object[0]);
            this.openGLWarning2 = I18n.format("title.oldgl2", new Object[0]);
            this.openGLWarningLink = "https://help.mojang.com/customer/portal/articles/325948?ref=game";
        }
    }

    public void updateScreen()
    {
        ++this.skyboxTimer;
    }

    public boolean doesGuiPauseGame()
    {
        return false;
    }

    public void processServerData(ServerData serverDataIn)
    {
        this.mc.displayGuiScreen(new GuiConnecting(this, this.mc, serverDataIn));
    }

    public static final boolean checkInt(int boxX, int boxY, int boxWidth, int boxHeight, int mouseX, int mouseY)
    {
        return mouseX >= boxX && mouseY >= boxY && mouseX <= boxX + boxWidth && mouseY <= boxY + boxHeight;
    }

    public static final void applyString(String url)
    {
        try
        {
            if (!Desktop.isDesktopSupported())
            {
                return;
            }

            try
            {
                Desktop.getDesktop().browse(new URI(url));
            }
            catch (IOException ioError)
            {
                ioError.printStackTrace();
            }
        }
        catch (URISyntaxException uriError)
        {
            uriError.printStackTrace();
        }
    }

    public float computeFloatFromInt(int index)
    {
        if (index == 0)
        {
            return this.floatValue18;
        }
        else if (index == 1)
        {
            return this.floatValue7;
        }
        else if (index == 2)
        {
            return this.floatValue19;
        }
        else if (index == 3)
        {
            return this.floatValue11;
        }
        else
        {
            return index == 4 ? this.floatValue23 : 0.0F;
        }
    }

    public float computeFloatFromInt2(int index)
    {
        if (index == 0)
        {
            return this.floatValue21;
        }
        else if (index == 1)
        {
            return this.floatValue10;
        }
        else if (index == 2)
        {
            return this.floatValue26;
        }
        else if (index == 3)
        {
            return this.floatValue3;
        }
        else
        {
            return index == 4 ? this.floatValue28 : 0.0F;
        }
    }

    public float computeFloatFromInt3(int index)
    {
        if (index == 0)
        {
            return this.floatValue2;
        }
        else if (index == 1)
        {
            return this.floatValue16;
        }
        else if (index == 2)
        {
            return this.floatValue;
        }
        else if (index == 3)
        {
            return this.floatValue12;
        }
        else
        {
            return index == 4 ? this.floatValue5 : 0.0F;
        }
    }

    public float computeFloatFromInt4(int index)
    {
        if (index == 0)
        {
            return this.floatValue14;
        }
        else if (index == 1)
        {
            return this.floatValue4;
        }
        else if (index == 2)
        {
            return this.floatValue13;
        }
        else if (index == 3)
        {
            return this.floatValue15;
        }
        else
        {
            return index == 4 ? this.floatValue9 : 0.0F;
        }
    }

    public void processFloat3(float boxX, float boxY, float boxWidth, float boxHeight, int mouseX, int mouseY, int index)
    {
        if (checkInt((int)boxX, (int)boxY, (int)boxWidth, (int)boxHeight, mouseX, mouseY))
        {
            float rotAngle = this.computeFloatFromInt4(index) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(index) * (1.0F - this.mc.timer.renderPartialTicks);
            GlStateManager.translate(boxX + boxWidth / 2.0F, boxY + boxHeight / 2.0F - rotAngle / 5.0F, 0.0F);
            GlStateManager.rotate(-rotAngle, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(-(boxX + boxWidth / 2.0F), -(boxY + boxHeight / 2.0F - rotAngle / 5.0F), 0.0F);
        }
    }

    public void processInt(int boxX, float boxY, float boxWidth, float boxHeight, float mouseX, float mouseY, int index)
    {
        float rotAngle = this.computeFloatFromInt4(index) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(index) * (1.0F - this.mc.timer.renderPartialTicks);
        float tiltAngle = this.computeFloatFromInt2(index) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt3(index) * (1.0F - this.mc.timer.renderPartialTicks);
        GlStateManager.translate((float)boxX + boxWidth / 2.0F, boxY + boxHeight / 2.0F - rotAngle / 5.0F, 0.0F);
        GlStateManager.rotate(rotAngle, 0.0F, 0.0F, 1.0F);
        GlStateManager.translate(-((float)boxX + boxWidth / 2.0F), -(boxY + boxHeight / 2.0F - rotAngle / 5.0F), 0.0F);
    }

    public void processInt2(int boxX, int boxY, int boxWidth, int boxHeight, int mouseX, int mouseY, int index)
    {
        if (checkInt(boxX, boxY, boxWidth, boxHeight, mouseX, mouseY))
        {
            if (index == 0)
            {
                this.floatValue14 += ((float)((mouseY - (boxY + boxHeight / 2)) * 2) - this.floatValue14) / 7.0F;
                this.floatValue21 += ((float)(-(mouseX - (boxX + boxWidth / 2)) * 2) - this.floatValue21) / 7.0F;
                doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 7.0D;
            }

            if (index == 1)
            {
                this.floatValue4 += ((float)((mouseY - (boxY + boxHeight / 2)) * 2) - this.floatValue4) / 7.0F;
                this.floatValue10 += ((float)(-(mouseX - (boxX + boxWidth / 2)) * 2) - this.floatValue10) / 7.0F;
                doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 7.0D;
            }

            if (index == 2)
            {
                this.floatValue13 += ((float)((mouseY - (boxY + boxHeight / 2)) * 2) - this.floatValue13) / 7.0F;
                this.floatValue26 += ((float)(-(mouseX - (boxX + boxWidth / 2)) * 2) - this.floatValue26) / 7.0F;
                doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 7.0D;
            }

            if (index == 3)
            {
                this.floatValue15 += ((float)((mouseY - (boxY + boxHeight / 2)) * 2) - this.floatValue15) / 7.0F;
                this.floatValue3 += ((float)(-(mouseX - (boxX + boxWidth / 2)) * 2) - this.floatValue3) / 7.0F;
                doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 7.0D;
            }

            if (index == 4)
            {
                this.floatValue9 += ((float)((mouseY - (boxY + boxHeight / 2)) * 2) - this.floatValue9) / 7.0F;
                this.floatValue28 += ((float)(-(mouseX - (boxX + boxWidth / 2)) * 2) - this.floatValue28) / 7.0F;
                doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 7.0D;
            }
        }
        else
        {
            if (index == 0)
            {
                this.floatValue14 += (0.0F - this.floatValue14) / 7.0F;
                this.floatValue21 += (0.0F - this.floatValue21) / 7.0F;
                doubleValue4 += (0.0D - doubleValue4) / 7.0D;
            }

            if (index == 1)
            {
                this.floatValue4 += (0.0F - this.floatValue4) / 7.0F;
                this.floatValue10 += (0.0F - this.floatValue10) / 7.0F;
                doubleValue4 += (0.0D - doubleValue4) / 7.0D;
            }

            if (index == 2)
            {
                this.floatValue13 += (0.0F - this.floatValue13) / 7.0F;
                this.floatValue26 += (0.0F - this.floatValue26) / 7.0F;
                doubleValue4 += (0.0D - doubleValue4) / 7.0D;
            }

            if (index == 3)
            {
                this.floatValue15 += (0.0F - this.floatValue15) / 7.0F;
                this.floatValue3 += (0.0F - this.floatValue3) / 7.0F;
                doubleValue4 += (0.0D - doubleValue4) / 7.0D;
            }

            if (index == 4)
            {
                this.floatValue9 += (0.0F - this.floatValue9) / 7.0F;
                this.floatValue28 += (0.0F - this.floatValue28) / 7.0F;
                doubleValue4 += (0.0D - doubleValue4) / 7.0D;
            }
        }

        GlStateManager.translate((float)(boxX + boxWidth / 2), (float)(boxY + boxHeight / 2), 0.0F);
        GlStateManager.rotate(this.computeFloatFromInt4(index), 1.0F, 0.0F, 0.0F);
        GlStateManager.translate((float)(-(boxX + boxWidth / 2)), (float)(-(boxY + boxHeight / 2)), 0.0F);
        GlStateManager.translate((float)(boxX + boxWidth / 2), (float)(boxY + boxHeight / 2), 0.0F);
        GlStateManager.rotate(this.computeFloatFromInt2(index), 0.0F, 1.0F, 0.0F);
        GlStateManager.translate((float)(-(boxX + boxWidth / 2)), (float)(-(boxY + boxHeight / 2)), 0.0F);
    }

    public void processInt3(int boxX, float boxY, float boxWidth, float boxHeight, float mouseX, float mouseY, int index)
    {
        ScaledResolution scaledRes = new ScaledResolution(this.mc);

        if (checkInt(boxX, (int)boxY, (int)boxWidth, (int)boxHeight, (int)mouseX, (int)mouseY) && !staticFlag12)
        {
            if (scaledRes.getScaledWidth() >= 600)
            {
                if (index == 0)
                {
                    this.floatValue14 += (360.0F - this.floatValue14) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }

                if (index == 1)
                {
                    this.floatValue4 += (360.0F - this.floatValue4) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }

                if (index == 2)
                {
                    this.floatValue13 += (360.0F - this.floatValue13) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }

                if (index == 3)
                {
                    this.floatValue15 += (360.0F - this.floatValue15) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }

                if (index == 4)
                {
                    this.floatValue9 += (360.0F - this.floatValue9) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }
            }
            else
            {
                if (index == 0)
                {
                    this.floatValue14 += (360.0F - this.floatValue14) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }

                if (index == 2)
                {
                    this.floatValue13 += (360.0F - this.floatValue13) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }

                if (index == 3)
                {
                    this.floatValue15 += (360.0F - this.floatValue15) / 4.0F;
                    doubleValue8 += ((double)(index * 85 - 85 - 85) - doubleValue8) / 4.0D;
                    doubleValue4 += (161.5D - doubleValue4) / 3.0D;
                }
            }
        }
        else
        {
            if (index == 0)
            {
                this.floatValue14 += (0.0F - this.floatValue14) / 4.0F;
            }

            if (index == 1)
            {
                this.floatValue4 += (0.0F - this.floatValue4) / 4.0F;
            }

            if (index == 2)
            {
                this.floatValue13 += (0.0F - this.floatValue13) / 4.0F;
            }

            if (index == 3)
            {
                this.floatValue15 += (0.0F - this.floatValue15) / 4.0F;
            }

            if (index == 4)
            {
                this.floatValue9 += (0.0F - this.floatValue9) / 4.0F;
            }
        }
    }

    public void processInt4(int boxX, int boxY, int boxWidth, int boxHeight, int mouseX, int mouseY, int index)
    {
        if (checkInt(boxX, boxY, boxWidth, boxHeight, mouseX, mouseY) && !staticFlag12)
        {
            GlStateManager.translate((float)(boxX + boxWidth / 2), (float)(boxY + boxHeight / 2), 0.0F);
            GlStateManager.rotate(-this.computeFloatFromInt4(index), 1.0F, 0.0F, 0.0F);
            GlStateManager.translate((float)(-(boxX + boxWidth / 2)), (float)(-(boxY + boxHeight / 2)), 0.0F);
            GlStateManager.translate((float)(boxX + boxWidth / 2), (float)(boxY + boxHeight / 2), 0.0F);
            GlStateManager.rotate(-this.computeFloatFromInt2(index), 0.0F, 1.0F, 0.0F);
            GlStateManager.translate((float)(-(boxX + boxWidth / 2)), (float)(-(boxY + boxHeight / 2)), 0.0F);
        }
    }

    public void processFloat(float partialTicks)
    {
        ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());

        if (ZeroDayClient.activeState && !staticFlag11)
        {
            doubleValue3 = doubleValue5;

            if (doubleValue5 > 0.0D)
            {
                doubleValue5 -= doubleValue5 / 3.0D - 0.1D;
            }
        }

        if (!ZeroDayClient.activeState && !staticFlag11)
        {
            GlStateManager.enableBlend();
            float maxOffset = 50.0F;
            boolean hoverLeft = intValue9 <= scaledRes.getScaledWidth() / 2 && intValue6 <= scaledRes.getScaledHeight() - 80 && intValue9 >= 0 && intValue6 >= 0 && !staticFlag12;
            boolean hoverRight = intValue9 >= scaledRes.getScaledWidth() / 2 && intValue6 <= scaledRes.getScaledHeight() - 80 && intValue9 <= scaledRes.getScaledWidth() && intValue6 >= 0 && !staticFlag12;
            animationTimer.interpolate(!hoverLeft ? maxOffset : 0.0F, 5.0F);
            animationTimer2.interpolate(!hoverRight ? maxOffset : 0.0F, 5.0F);

            if (scaledRes.getScaledWidth() >= 600)
            {
                this.floatValue18 = this.floatValue14;
                this.floatValue2 = this.floatValue21;
                this.floatValue7 = this.floatValue4;
                this.floatValue16 = this.floatValue10;
                this.floatValue19 = this.floatValue13;
                this.floatValue = this.floatValue26;
                this.floatValue11 = this.floatValue15;
                this.floatValue12 = this.floatValue3;
                this.floatValue23 = this.floatValue9;
                this.floatValue5 = this.floatValue28;
                doubleValue2 = doubleValue4;
                doubleValue7 = doubleValue8;

                if (!staticFlag8)
                {
                    doubleValue4 += (0.0D - doubleValue4) / 3.0D - 0.01D;
                }

                this.processInt3(scaledRes.getScaledWidth() / 2 - 29 - 85 - 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 58.0F, 60.0F, (float)intValue9, (float)intValue6, 0);
                this.processInt3(scaledRes.getScaledWidth() / 2 - 30 - 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)intValue9, (float)intValue6, 1);
                this.processInt3(scaledRes.getScaledWidth() / 2 - 30, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)intValue9, (float)intValue6, 2);
                this.processInt3(scaledRes.getScaledWidth() / 2 - 30 + 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)intValue9, (float)intValue6, 3);
                this.processInt3(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 56.0F, 60.0F, (float)intValue9, (float)intValue6, 4);
            }
            else
            {
                this.floatValue18 = this.floatValue14;
                this.floatValue2 = this.floatValue21;
                this.floatValue19 = this.floatValue13;
                this.floatValue = this.floatValue26;
                this.floatValue11 = this.floatValue15;
                this.floatValue12 = this.floatValue3;
                doubleValue2 = doubleValue4;
                doubleValue7 = doubleValue8;

                if (!staticFlag8)
                {
                    doubleValue4 += (0.0D - doubleValue4) / 3.0D - 0.01D;
                }

                this.processInt3(scaledRes.getScaledWidth() / 2 - 29 - 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)intValue9, (float)intValue6, 0);
                this.processInt3(scaledRes.getScaledWidth() / 2 - 30, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)intValue9, (float)intValue6, 2);
                this.processInt3(scaledRes.getScaledWidth() / 2 - 30 + 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)intValue9, (float)intValue6, 3);
            }

            this.floatValue24 = this.floatValue22;

            if (staticFlag12)
            {
                if (this.floatValue22 < (float)(scaledRes.getScaledHeight() / 2 - 30))
                {
                    this.floatValue22 = (float)((double)this.floatValue22 + ((double)(((float)(scaledRes.getScaledHeight() / 2 - 30) - this.floatValue22) / 3.0F) - 0.001D));
                }
                else if (this.floatValue22 > (float)(scaledRes.getScaledHeight() / 2 - 30))
                {
                    this.floatValue22 = (float)((double)this.floatValue22 + ((double)(((float)(scaledRes.getScaledHeight() / 2 - 30) - this.floatValue22) / 3.0F) - 0.001D));
                }
            }
            else if (this.floatValue22 > 0.0F)
            {
                this.floatValue22 = (float)((double)this.floatValue22 + ((double)((0.0F - this.floatValue22) / 3.0F) - 0.01D));
            }
        }
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
        if (staticFlag6 && !staticFlag9)
        {
            if (itemList.contains(String.valueOf(typedChar).toLowerCase()))
            {
                textValue4 = textValue4 + typedChar;
            }

            if (keyCode == 14 && !textValue4.isEmpty())
            {
                textValue4 = textValue4.substring(0, textValue4.length() - 1);
            }
        }

        if (staticFlag12 && keyCode == 1)
        {
            staticFlag12 = false;
        }

        if (staticFlag9 && !staticFlag6)
        {
            if (itemList.contains(String.valueOf(typedChar).toLowerCase()))
            {
                textValue = textValue + typedChar;
            }

            if (keyCode == 14 && !textValue.isEmpty())
            {
                textValue = textValue.substring(0, textValue.length() - 1);
            }
        }

        if (keyCode == 15 && (staticFlag6 || staticFlag9))
        {
            staticFlag9 = !staticFlag9;
            staticFlag6 = !staticFlag6;
        }

        if (keyCode == 1)
        {
            staticFlag9 = false;
            staticFlag6 = false;
        }
    }

    public void initGui()
    {
        if (!SelfdestructCommand.hasShowGUISetting)
        {
            ScaledResolution scaledRes = new ScaledResolution(this.mc);
            GuiFeaturesUtilHelper.updateString(ZeroDayClient.activeState ? "Setup Wizard" : "Main Menu");
            intValue2 = 255;
            this.clientHelperUtilHelper = new MainMenuParticleSystem((scaledRes.getScaledWidth() + scaledRes.getScaledHeight()) / 10);
        }

        this.viewportTexture = new DynamicTexture(256, 256);
        this.backgroundTexture = this.mc.getTextureManager().getDynamicTextureLocation("background", this.viewportTexture);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        if (calendar.get(2) + 1 == 12 && calendar.get(5) == 24)
        {
            this.splashText = "Merry Christmas!";
        }
        else if (calendar.get(2) + 1 == 1 && calendar.get(5) == 1)
        {
            this.splashText = "Happy new year!";
        }
        else if (calendar.get(2) + 1 == 10 && calendar.get(5) == 31)
        {
            this.splashText = "OOoooOOOoooo! Spooky!";
        }

        int buttonBaseY = this.height / 4 + 48;

        if (this.mc.isDemo())
        {
            this.addDemoButtons(buttonBaseY, 24);
        }

        if (SelfdestructCommand.hasShowGUISetting)
        {
            this.addSingleplayerMultiplayerButtons(buttonBaseY, 24);
            this.buttonList.add(new GuiButton(0, this.width / 2 - 100, buttonBaseY + 72 + 12, 98, 20, I18n.format("menu.options", new Object[0])));
            this.buttonList.add(new GuiButton(4, this.width / 2 + 2, buttonBaseY + 72 + 12, 98, 20, I18n.format("menu.quit", new Object[0])));
            this.buttonList.add(new GuiButtonLanguage(5, this.width / 2 - 124, buttonBaseY + 72 + 12));
        }

        synchronized (this.threadLock)
        {
            this.warning1Width = this.fontRendererObj.getStringWidth(this.openGLWarning1);
            this.warning2Width = this.fontRendererObj.getStringWidth(this.openGLWarning2);
            int maxWarningWidth = Math.max(this.warning1Width, this.warning2Width);
            this.warningLeft = (this.width - maxWarningWidth) / 2;

            if (!this.buttonList.isEmpty())
            {
                this.warningTop = this.buttonList.get(0).yPosition - 24;
            }

            this.warningRight = this.warningLeft + maxWarningWidth;
            this.warningBottom = this.warningTop + 24;
        }

        this.mc.setConnectedToRealms(false);
    }

    private void addSingleplayerMultiplayerButtons(int baseY, int rowSpacing)
    {
        if (SelfdestructCommand.hasShowGUISetting)
        {
            if (!ZeroDayClient.enabledState)
            {
                this.buttonList.add(new GuiButton(1, this.width / 2 - 100, baseY, I18n.format("menu.singleplayer", new Object[0])));
                this.buttonList.add(new GuiButton(2, this.width / 2 - 100, baseY + rowSpacing, I18n.format("menu.multiplayer", new Object[0])));
                this.buttonList.add(this.realmsButton = new GuiButton(14, this.width / 2 - 100, baseY + rowSpacing * 2, I18n.format("menu.online", new Object[0])));
            }
        }
        else if (!ZeroDayClient.enabledState)
        {
            ScaledResolution scaledRes = new ScaledResolution(this.mc);
            this.buttonList.add(new GuiButton(1, 1, scaledRes.getScaledHeight() + 100, I18n.format("", new Object[0])));
        }
    }

    private void addDemoButtons(int baseY, int rowSpacing)
    {
        this.buttonList.add(new GuiButton(11, this.width / 2 - 100, baseY, I18n.format("menu.playdemo", new Object[0])));
        this.buttonList.add(this.buttonResetDemo = new GuiButton(12, this.width / 2 - 100, baseY + rowSpacing, I18n.format("menu.resetdemo", new Object[0])));
        ISaveFormat saveLoader = this.mc.getSaveLoader();
        WorldInfo demoInfo = saveLoader.getWorldInfo("Demo_World");

        if (demoInfo == null)
        {
            this.buttonResetDemo.enabled = false;
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        new ScaledResolution(this.mc);
        ArrayList arrayListMod = ZeroDayClient.computeObjectFromClass(ArrayList.class);

        if (button.id == 0)
        {
            this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
        }

        if (button.id == 5)
        {
            this.mc.displayGuiScreen(new GuiLanguage(this, this.mc.gameSettings, this.mc.getLanguageManager()));
        }

        if (button.id == 1)
        {
            this.mc.displayGuiScreen(new GuiSelectWorld(this));
        }

        if (button.id == 1738)
        {
            this.mc.displayGuiScreen(new GuiFeatures(this));
        }

        if (button.id == 995)
        {
            arrayListMod.candySetting.canAcceptString("Rainbow");
        }

        if (button.id == 994)
        {
            arrayListMod.candySetting.canAcceptString("German");
        }

        if (button.id == 993)
        {
            arrayListMod.candySetting.canAcceptString("Category");
        }

        if (button.id == 992)
        {
            arrayListMod.candySetting.canAcceptString("Solid");
        }

        if (button.id == 9921)
        {
            arrayListMod.candySetting.canAcceptString("Chill");
        }

        if (button.id == 991)
        {
            arrayListMod.offSetting.cycle();
        }

        if (button.id == 987)
        {
            arrayListMod.arraylistBoxesSetting.toggle();
        }

        if (button.id == 665)
        {
            this.mc.displayGuiScreen(new GuiMultiplayer(this));
        }

        if (button.id == 664)
        {
            ZeroDayClient.activeState = false;
            ZeroDayClient.updateState6();
            this.mc.displayGuiScreen(new GuiApi(this));
        }

        if (button.id == 663)
        {
            ZeroDayClient.activeState = false;
            ZeroDayClient.updateState6();
            staticFlag8 = false;
            doubleValue = 0.0D;
            this.mc.displayGuiScreen(new GuiMainMenu());
        }

        if (button.id == 2)
        {
            this.mc.displayGuiScreen(new GuiMultiplayer(this));
        }

        if (button.id == 14 && this.realmsButton != null && this.realmsButton.visible)
        {
            this.switchToRealms();
        }

        if (button.id == 4)
        {
            ZeroDayClient.updateState6();
            this.mc.shutdown();
        }

        if (button.id == 123)
        {
            if (textValue2.contains("Off"))
            {
                textValue2 = "Old";
                this.mc.displayGuiScreen(this);
            }
            else if (textValue2.contains("Old"))
            {
                textValue2 = "New";
                this.mc.displayGuiScreen(this);
            }
            else if (textValue2.contains("New"))
            {
                textValue2 = "Off";
                this.mc.displayGuiScreen(this);
            }
        }

        if (button.id == 11)
        {
            this.mc.launchIntegratedServer("Demo_World", "Demo_World", DemoWorldServer.demoWorldSettings);
        }

        if (button.id == 5473)
        {
            this.mc.displayGuiScreen(new GuiBack(this));
        }

        if (button.id == 420)
        {
            this.mc.displayGuiScreen(new GuiFeatures(this));
        }

        if (button.id == 666)
        {
            this.mc.displayGuiScreen(new GuiConfigManager(this));
        }

        if (button.id == 12)
        {
            ISaveFormat saveLoader = this.mc.getSaveLoader();
            WorldInfo demoInfo = saveLoader.getWorldInfo("Demo_World");

            if (demoInfo != null)
            {
                GuiYesNo deleteDialog = GuiSelectWorld.makeDeleteWorldYesNo(this, demoInfo.getWorldName(), 12);
                this.mc.displayGuiScreen(deleteDialog);
            }
        }

        if (button.id == 69)
        {
            applyString("https://intent.store/zeroday-discord-invite");
        }
    }

    private void switchToRealms()
    {
        RealmsBridge realmsBridge = new RealmsBridge();
        realmsBridge.switchToRealms(this);
    }

    public void confirmClicked(boolean result, int id)
    {
        if (result && id == 12)
        {
            ISaveFormat saveLoader = this.mc.getSaveLoader();
            saveLoader.flushCache();
            saveLoader.deleteWorldDirectory("Demo_World");
            this.mc.displayGuiScreen(this);
        }
        else if (id == 13)
        {
            if (result)
            {
                try
                {
                    Class<?> desktopClass = Class.forName("java.awt.Desktop");
                    Object desktopInstance = desktopClass.getMethod("getDesktop", new Class[0]).invoke((Object)null, new Object[0]);
                    desktopClass.getMethod("browse", new Class[] {URI.class}).invoke(desktopInstance, new Object[] {new URI(this.openGLWarningLink)});
                }
                catch (Throwable linkError)
                {
                    logger.error("Couldn't open link", linkError);
                }
            }

            this.mc.displayGuiScreen(this);
        }
    }

    private void drawPanorama(int mouseX, int mouseY, float partialTicks)
    {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        GlStateManager.matrixMode(5889);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        Project.gluPerspective(120.0F, 1.0F, 0.05F, 10.0F);
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.disableCull();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);

        for (int sampleIdx = 0; sampleIdx < 64; ++sampleIdx)
        {
            GlStateManager.pushMatrix();
            float offsetX = ((float)(sampleIdx % 8) / 8.0F - 0.5F) / 64.0F;
            float offsetY = ((float)(sampleIdx / 8) / 8.0F - 0.5F) / 64.0F;
            GlStateManager.translate(offsetX, offsetY, 0.0F);
            GlStateManager.rotate(MathHelper.sin(((float)this.skyboxTimer + partialTicks) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(-((float)this.skyboxTimer + partialTicks) * 0.1F, 0.0F, 1.0F, 0.0F);

            for (int faceIdx = 0; faceIdx < 6; ++faceIdx)
            {
                GlStateManager.pushMatrix();

                if (faceIdx == 1)
                {
                    GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
                }

                if (faceIdx == 2)
                {
                    GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
                }

                if (faceIdx == 3)
                {
                    GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
                }

                if (faceIdx == 4)
                {
                    GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                }

                if (faceIdx == 5)
                {
                    GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
                }

                this.mc.getTextureManager().bindTexture(titlePanoramaPaths[faceIdx]);
                worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                int alpha = 255 / (sampleIdx + 1);
                worldRenderer.pos(-1.0D, -1.0D, 1.0D).tex(0.0D, 0.0D).color(255, 255, 255, alpha).endVertex();
                worldRenderer.pos(1.0D, -1.0D, 1.0D).tex(1.0D, 0.0D).color(255, 255, 255, alpha).endVertex();
                worldRenderer.pos(1.0D, 1.0D, 1.0D).tex(1.0D, 1.0D).color(255, 255, 255, alpha).endVertex();
                worldRenderer.pos(-1.0D, 1.0D, 1.0D).tex(0.0D, 1.0D).color(255, 255, 255, alpha).endVertex();
                tessellator.draw();
                GlStateManager.popMatrix();
            }

            GlStateManager.popMatrix();
            GlStateManager.colorMask(true, true, true, false);
        }

        worldRenderer.setTranslation(0.0D, 0.0D, 0.0D);
        GlStateManager.colorMask(true, true, true, true);
        GlStateManager.matrixMode(5889);
        GlStateManager.popMatrix();
        GlStateManager.matrixMode(5888);
        GlStateManager.popMatrix();
        GlStateManager.depthMask(true);
        GlStateManager.enableCull();
        GlStateManager.enableDepth();
    }

    private void rotateAndBlurSkybox(float partialTicks)
    {
        this.mc.getTextureManager().bindTexture(this.backgroundTexture);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glCopyTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0, 0, 0, 256, 256);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.colorMask(true, true, true, false);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        GlStateManager.disableAlpha();

        for (int passIdx = 0; passIdx < 3; ++passIdx)
        {
            float passAlpha = 1.0F / (float)(passIdx + 1);
            int screenWidth = this.width;
            int screenHeight = this.height;
            float uvShift = (float)(passIdx - 1) / 256.0F;
            worldRenderer.pos((double)screenWidth, (double)screenHeight, (double)this.zLevel).tex((double)(0.0F + uvShift), 1.0D).color(1.0F, 1.0F, 1.0F, passAlpha).endVertex();
            worldRenderer.pos((double)screenWidth, 0.0D, (double)this.zLevel).tex((double)(1.0F + uvShift), 1.0D).color(1.0F, 1.0F, 1.0F, passAlpha).endVertex();
            worldRenderer.pos(0.0D, 0.0D, (double)this.zLevel).tex((double)(1.0F + uvShift), 0.0D).color(1.0F, 1.0F, 1.0F, passAlpha).endVertex();
            worldRenderer.pos(0.0D, (double)screenHeight, (double)this.zLevel).tex((double)(0.0F + uvShift), 0.0D).color(1.0F, 1.0F, 1.0F, passAlpha).endVertex();
        }

        tessellator.draw();
        GlStateManager.enableAlpha();
        GlStateManager.colorMask(true, true, true, true);
    }

    private void renderSkybox(int mouseX, int mouseY, float partialTicks)
    {
        this.mc.getFramebuffer().unbindFramebuffer();
        GlStateManager.viewport(0, 0, 256, 256);
        this.drawPanorama(mouseX, mouseY, partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.mc.getFramebuffer().bindFramebuffer(true);
        GlStateManager.viewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
        float aspectScale = this.width > this.height ? 120.0F / (float)this.width : 120.0F / (float)this.height;
        float uvV = (float)this.height * aspectScale / 256.0F;
        float uvU = (float)this.width * aspectScale / 256.0F;
        int screenWidth = this.width;
        int screenHeight = this.height;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldRenderer.pos(0.0D, (double)screenHeight, (double)this.zLevel).tex((double)(0.5F - uvV), (double)(0.5F + uvU)).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        worldRenderer.pos((double)screenWidth, (double)screenHeight, (double)this.zLevel).tex((double)(0.5F - uvV), (double)(0.5F - uvU)).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        worldRenderer.pos((double)screenWidth, 0.0D, (double)this.zLevel).tex((double)(0.5F + uvV), (double)(0.5F - uvU)).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        worldRenderer.pos(0.0D, 0.0D, (double)this.zLevel).tex((double)(0.5F + uvV), (double)(0.5F + uvU)).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        tessellator.draw();
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        if (intValue2 > 0)
        {
            intValue2 -= intValue2 / 10;
        }

        if (!SelfdestructCommand.hasShowGUISetting)
        {
            this.drawDefaultBackground();

            if (ZeroDayClient.activeState || staticFlag11)
            {
                this.applyLong6();
            }

            ScaledResolution scaledRes = new ScaledResolution(this.mc);

            if (!ZeroDayClient.activeState && !staticFlag11)
            {
                GlStateManager.enableBlend();
                float maxSlide = 50.0F;
                intValue9 = mouseX;
                intValue6 = mouseY;
                float leftAnim = animationTimer.getOutput();
                float rightAnim = animationTimer2.getOutput();
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/singleplayerclear.png"));
                processDouble10(
                    (double)(-scaledRes.getScaledWidth() / 2) / 1.1552346570397112D
                        - 2.0D
                        - (double)(25.0F + maxSlide - rightAnim)
                        + ((double)(50.0F + maxSlide) - (double)leftAnim * 1.5D)
                        - (double)(Math.max(960, scaledRes.getScaledWidth()) / 2)
                        + (double)(scaledRes.getScaledWidth() / 2),
                    (double)(scaledRes.getScaledHeight() / 2 - Math.max(540, scaledRes.getScaledHeight()) / 2),
                    0.0D,
                    0.0D,
                    (double)Math.max(960, scaledRes.getScaledWidth()),
                    (double)Math.max(540, scaledRes.getScaledHeight()),
                    (double)Math.max(960, scaledRes.getScaledWidth()),
                    (double)Math.max(540, scaledRes.getScaledHeight())
                );
                GlStateManager.color(1.0F, 1.0F, 1.0F, leftAnim / maxSlide);
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/singleplayerblur.png"));
                processDouble10(
                    (double)(-scaledRes.getScaledWidth() / 2) / 1.1552346570397112D
                        - 2.0D
                        - (double)(25.0F + maxSlide - rightAnim)
                        + ((double)(50.0F + maxSlide) - (double)leftAnim * 1.5D)
                        - (double)(Math.max(960, scaledRes.getScaledWidth()) / 2)
                        + (double)(scaledRes.getScaledWidth() / 2),
                    (double)(scaledRes.getScaledHeight() / 2 - Math.max(540, scaledRes.getScaledHeight()) / 2),
                    0.0D,
                    0.0D,
                    (double)Math.max(960, scaledRes.getScaledWidth()),
                    (double)Math.max(540, scaledRes.getScaledHeight()),
                    (double)Math.max(960, scaledRes.getScaledWidth()),
                    (double)Math.max(540, scaledRes.getScaledHeight())
                );
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                float splitShift = 26.0F - (float)(-scaledRes.getScaledHeight() + 540) / 11.5F + 4.0F;

                for (int sliceY = 0; sliceY < scaledRes.getScaledHeight(); sliceY += 23)
                {
                    GuiMusicEntityLiving.renderAngle5(
                        (float)(scaledRes.getScaledWidth() / 2 - 55 - 4) - (maxSlide - rightAnim) + (maxSlide - leftAnim) + 75.0F - (float)((double)sliceY / 5.6D) + splitShift,
                        (float)(sliceY - 23),
                        (float)(scaledRes.getScaledWidth() + 1),
                        (float)sliceY
                    );
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/multiplayerclear.png"));
                    processDouble10(
                        (double)(scaledRes.getScaledWidth() / 2) / 1.1552346570397112D
                            - 2.0D
                            - ((double)(50.0F + maxSlide) - (double)rightAnim * 1.5D)
                            + (double)(25.0F + maxSlide - leftAnim)
                            - (double)(Math.max(960, scaledRes.getScaledWidth()) / 2)
                            + (double)(scaledRes.getScaledWidth() / 2),
                        (double)(scaledRes.getScaledHeight() / 2 - Math.max(540, scaledRes.getScaledHeight()) / 2),
                        0.0D,
                        0.0D,
                        (double)Math.max(960, scaledRes.getScaledWidth()),
                        (double)Math.max(540, scaledRes.getScaledHeight()),
                        (double)Math.max(960, scaledRes.getScaledWidth()),
                        (double)Math.max(540, scaledRes.getScaledHeight())
                    );
                    GlStateManager.color(1.0F, 1.0F, 1.0F, rightAnim / maxSlide);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/multiplayerblur.png"));
                    processDouble10(
                        (double)(scaledRes.getScaledWidth() / 2) / 1.1552346570397112D
                            - 2.0D
                            - ((double)(50.0F + maxSlide) - (double)rightAnim * 1.5D)
                            + (double)(25.0F + maxSlide - leftAnim)
                            - (double)(Math.max(960, scaledRes.getScaledWidth()) / 2)
                            + (double)(scaledRes.getScaledWidth() / 2),
                        (double)(scaledRes.getScaledHeight() / 2 - Math.max(540, scaledRes.getScaledHeight()) / 2),
                        0.0D,
                        0.0D,
                        (double)Math.max(960, scaledRes.getScaledWidth()),
                        (double)Math.max(540, scaledRes.getScaledHeight()),
                        (double)Math.max(960, scaledRes.getScaledWidth()),
                        (double)Math.max(540, scaledRes.getScaledHeight())
                    );
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    GuiMusicEntityLiving.renderOverlay();
                }

                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/singleplayer.png"));
                processDouble10(
                    10.5D,
                    (double)(scaledRes.getScaledHeight() - 91) - 56.5D - (double)(maxSlide - leftAnim),
                    0.0D,
                    0.0D,
                    135.0D,
                    56.5D,
                    135.0D,
                    56.5D
                );
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/multiplayer.png"));
                processDouble10(
                    (double)(scaledRes.getScaledWidth() - 134) - 10.5D,
                    (double)(scaledRes.getScaledHeight() - 91) - 56.5D - (double)(maxSlide - rightAnim),
                    0.0D,
                    0.0D,
                    134.0D,
                    56.0D,
                    134.0D,
                    56.0D
                );
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/splitter.png"));
                processDouble10(
                    (double)((float)(scaledRes.getScaledWidth() / 2 - 55 - 4) - (maxSlide - rightAnim) + (maxSlide - leftAnim) - (float)(scaledRes.getScaledWidth() > 960 ? 105 : 0)),
                    (double)(-(-scaledRes.getScaledHeight() + 540) / 2),
                    0.0D,
                    0.0D,
                    (double)(scaledRes.getScaledWidth() > 960 ? scaledRes.getScaledWidth() / 960 * 110 : 110),
                    (double)Math.max(540, scaledRes.getScaledHeight()),
                    (double)(scaledRes.getScaledWidth() > 960 ? scaledRes.getScaledWidth() / 960 * 110 : 110),
                    (double)Math.max(540, scaledRes.getScaledHeight())
                );
                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/splitter.png"));
                processDouble10(
                    (double)((float)(scaledRes.getScaledWidth() / 2 - 55 - 4) - (maxSlide - rightAnim) + (maxSlide - leftAnim) + 86.0F),
                    (double)(-(-scaledRes.getScaledHeight() + 540) / 2 - Math.max(540, scaledRes.getScaledHeight())),
                    0.0D,
                    0.0D,
                    (double)(scaledRes.getScaledWidth() > 960 ? scaledRes.getScaledWidth() / 960 * 110 : 110),
                    (double)Math.max(540, scaledRes.getScaledHeight()),
                    (double)(scaledRes.getScaledWidth() > 960 ? scaledRes.getScaledWidth() / 960 * 110 : 110),
                    (double)Math.max(540, scaledRes.getScaledHeight())
                );
                processDouble9(0.0D, (double)(scaledRes.getScaledHeight() - 75), (double)scaledRes.getScaledWidth(), (double)scaledRes.getScaledHeight(), -16777216);
                processDouble9(0.0D, (double)(scaledRes.getScaledHeight() - 80), (double)scaledRes.getScaledWidth(), (double)(scaledRes.getScaledHeight() - 75), -1);
                GlStateManager.enableBlend();

                if (ZeroDayClient.hasInputStream)
                {
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/build.png"));
                    processDouble10(18.5D, (double)((float)(scaledRes.getScaledHeight() - 16) - 43.5F), 0.0D, 0.0D, 72.5D, 43.5D, 72.5D, 43.5D);
                }
                else
                {
                    if (checkInt(18, (int)((float)scaledRes.getScaledHeight() - 10.5F - 54.0F), 76, 54, mouseX, mouseY) && !staticFlag12)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                    }

                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/buildneedsupdate.png"));
                    processDouble10(18.5D, (double)((float)scaledRes.getScaledHeight() - 10.5F - 54.0F), 0.0D, 0.0D, 76.5D, 54.0D, 76.5D, 54.0D);

                    if (checkInt(18, (int)((float)scaledRes.getScaledHeight() - 10.5F - 54.0F), 76, 54, mouseX, mouseY) && !staticFlag12)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    }
                }

                if (checkInt((int)((float)scaledRes.getScaledWidth() - 22.5F - 30.0F - 32.0F), (int)((float)scaledRes.getScaledHeight() - 22.5F - 30.0F), 30, 30, mouseX, mouseY) && !staticFlag12)
                {
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                }

                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/intent-icon-white.png"));
                processDouble10(
                    (double)((float)scaledRes.getScaledWidth() - 22.5F - 30.0F - 32.0F),
                    (double)((float)scaledRes.getScaledHeight() - 22.5F - 30.0F),
                    0.0D,
                    0.0D,
                    30.0D,
                    30.0D,
                    30.0D,
                    30.0D
                );
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                float popupOffset = this.floatValue22 * this.mc.timer.renderPartialTicks + this.floatValue24 * (1.0F - this.mc.timer.renderPartialTicks);
                GlStateManager.pushMatrix();

                if (checkInt((int)((float)scaledRes.getScaledWidth() - 22.5F - 20.0F), (int)((float)scaledRes.getScaledHeight() - 22.5F - 30.0F), 20, 30, mouseX, mouseY))
                {
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                }

                if (popupOffset > 0.0F)
                {
                    GlStateManager.translate((float)scaledRes.getScaledWidth() - 22.5F - 20.0F - popupOffset, (float)scaledRes.getScaledHeight() - 22.5F - 30.0F - popupOffset + 10.0F, 0.0F);
                    GlStateManager.rotate(popupOffset, 0.0F, 0.0F, 1.0F);
                    GlStateManager.scale(popupOffset / 50.0F + 1.0F, popupOffset / 50.0F + 1.0F, 0.0F);
                    GlStateManager.translate(-((float)scaledRes.getScaledWidth() - 22.5F - 20.0F - popupOffset), -((float)scaledRes.getScaledHeight() - 22.5F - 30.0F - popupOffset + 10.0F), 0.0F);
                    GlStateManager.color(1.0F, 1.0F, 1.0F, Math.max(0.0F, 1.0F - popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)));
                }

                this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/question.png"));
                processDouble10(
                    (double)((float)scaledRes.getScaledWidth() - 22.5F - 20.0F - popupOffset),
                    (double)((float)scaledRes.getScaledHeight() - 22.5F - 30.0F - popupOffset),
                    0.0D,
                    0.0D,
                    20.0D,
                    30.0D,
                    20.0D,
                    30.0D
                );

                if (popupOffset > 0.0F)
                {
                    GlStateManager.translate((float)scaledRes.getScaledWidth() - 22.5F - 20.0F - popupOffset, (float)scaledRes.getScaledHeight() - 22.5F - 30.0F - popupOffset + 10.0F, 0.0F);
                    GlStateManager.rotate(-popupOffset, 0.0F, 0.0F, 1.0F);
                    GlStateManager.scale(popupOffset / 50.0F, popupOffset / 50.0F, 0.0F);
                    GlStateManager.translate(-((float)scaledRes.getScaledWidth() - 22.5F - 20.0F - popupOffset), -((float)scaledRes.getScaledHeight() - 22.5F - 30.0F - popupOffset + 10.0F), 0.0F);
                }

                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.popMatrix();
                float selectorY = (float)(doubleValue4 * (double)this.mc.timer.renderPartialTicks + doubleValue2 * (double)(1.0F - this.mc.timer.renderPartialTicks));
                float selectorX = (float)(doubleValue8 * (double)this.mc.timer.renderPartialTicks + doubleValue7 * (double)(1.0F - this.mc.timer.renderPartialTicks));

                if (scaledRes.getScaledWidth() >= 600)
                {
                    short hoveredIcon = 1337;

                    if (!checkInt(scaledRes.getScaledWidth() / 2 - 29 - 85 - 85, scaledRes.getScaledHeight() - 7 - 60, 58, 60, mouseX, mouseY))
                    {
                        if (!checkInt(scaledRes.getScaledWidth() / 2 - 30 - 85, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                        {
                            if (!checkInt(scaledRes.getScaledWidth() / 2 - 30, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                            {
                                if (!checkInt(scaledRes.getScaledWidth() / 2 - 30 + 85, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                                {
                                    if (!checkInt(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85, scaledRes.getScaledHeight() - 7 - 60, 56, 60, mouseX, mouseY))
                                    {
                                        staticFlag8 = false;
                                    }
                                    else
                                    {
                                        staticFlag8 = true;
                                        hoveredIcon = 4;
                                    }
                                }
                                else
                                {
                                    staticFlag8 = true;
                                    hoveredIcon = 3;
                                }
                            }
                            else
                            {
                                staticFlag8 = true;
                                hoveredIcon = 2;
                            }
                        }
                        else
                        {
                            staticFlag8 = true;
                            hoveredIcon = 1;
                        }
                    }
                    else
                    {
                        staticFlag8 = true;
                        hoveredIcon = 0;
                    }

                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/selector.png"));
                    processDouble10(
                        (double)((float)(scaledRes.getScaledWidth() / 2) + selectorX - 61.0F),
                        (double)((float)scaledRes.getScaledHeight() - selectorY),
                        0.0D,
                        0.0D,
                        123.0D,
                        161.5D,
                        123.0D,
                        161.5D
                    );

                    if (hoveredIcon != 1337)
                    {
                        String iconLabel = hoveredIcon == 0 ? "setting" : (hoveredIcon == 1 ? "discord" : (hoveredIcon == 2 ? "accounts" : (hoveredIcon == 3 ? "profiles" : "power")));
                        TextureManager textureManager = this.mc.getTextureManager();
                        textureManager.bindTexture(new ResourceLocation("ZeroDay/mainmenu/" + iconLabel + "text.png"));
                        processDouble10(
                            (double)((float)(scaledRes.getScaledWidth() / 2) + selectorX - 61.0F),
                            (double)((float)scaledRes.getScaledHeight() - selectorY),
                            0.0D,
                            0.0D,
                            123.0D,
                            161.5D,
                            123.0D,
                            161.5D
                        );
                    }

                    GlStateManager.pushMatrix();
                    float iconBounce0 = this.computeFloatFromInt4(0) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(0) * (1.0F - this.mc.timer.renderPartialTicks);
                    float iconBounce1 = this.computeFloatFromInt4(1) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(1) * (1.0F - this.mc.timer.renderPartialTicks);
                    float iconBounce2 = this.computeFloatFromInt4(2) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(2) * (1.0F - this.mc.timer.renderPartialTicks);
                    float iconBounce3 = this.computeFloatFromInt4(3) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(3) * (1.0F - this.mc.timer.renderPartialTicks);
                    float iconBounce4 = this.computeFloatFromInt4(4) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(4) * (1.0F - this.mc.timer.renderPartialTicks);
                    this.processInt(scaledRes.getScaledWidth() / 2 - 29 - 85 - 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 58.0F, 60.0F, (float)mouseX, (float)mouseY, 0);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/settings.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 29 - 85 - 85), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - iconBounce0 / 5.0F), 0.0D, 0.0D, 58.0D, 60.0D, 58.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 29 - 85 - 85), (float)(scaledRes.getScaledHeight() - 7 - 60), 58.0F, 60.0F, mouseX, mouseY, 0);
                    GlStateManager.popMatrix();

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 30 - 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)mouseX, (float)mouseY, 1);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/discord.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 30 - 85), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - iconBounce1 / 5.0F), 0.0D, 0.0D, 60.0D, 60.0D, 60.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 30 - 85), (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, mouseX, mouseY, 1);
                    GlStateManager.popMatrix();

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 30, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)mouseX, (float)mouseY, 2);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/altmanager.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 30), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - iconBounce2 / 5.0F), 0.0D, 0.0D, 60.0D, 60.0D, 60.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 30), (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, mouseX, mouseY, 2);
                    GlStateManager.popMatrix();

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 30 + 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)mouseX, (float)mouseY, 3);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/profiles.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 30 + 85), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - iconBounce3 / 5.0F), 0.0D, 0.0D, 60.0D, 60.0D, 60.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 30 + 85), (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, mouseX, mouseY, 4);
                    GlStateManager.popMatrix();

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 56.0F, 60.0F, (float)mouseX, (float)mouseY, 4);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/power.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - iconBounce4 / 5.0F), 0.0D, 0.0D, 56.0D, 60.0D, 56.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85), (float)(scaledRes.getScaledHeight() - 7 - 60), 56.0F, 60.0F, mouseX, mouseY, 4);
                    GlStateManager.popMatrix();
                }
                else
                {
                    short compactHoveredIcon = 1337;

                    if (!checkInt(scaledRes.getScaledWidth() / 2 - 29 - 85, scaledRes.getScaledHeight() - 7 - 60, 58, 60, mouseX, mouseY))
                    {
                        if (!checkInt(scaledRes.getScaledWidth() / 2 - 30, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                        {
                            if (!checkInt(scaledRes.getScaledWidth() / 2 - 30 + 85, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                            {
                                staticFlag8 = false;
                            }
                            else
                            {
                                staticFlag8 = true;
                                compactHoveredIcon = 3;
                            }
                        }
                        else
                        {
                            staticFlag8 = true;
                            compactHoveredIcon = 2;
                        }
                    }
                    else
                    {
                        staticFlag8 = true;
                        compactHoveredIcon = 0;
                    }

                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/selector.png"));
                    processDouble10(
                        (double)((float)(scaledRes.getScaledWidth() / 2) + selectorX - 61.0F),
                        (double)((float)scaledRes.getScaledHeight() - selectorY),
                        0.0D,
                        0.0D,
                        123.0D,
                        161.5D,
                        123.0D,
                        161.5D
                    );

                    if (compactHoveredIcon != 1337)
                    {
                        String compactLabel = compactHoveredIcon == 0 ? "setting" : (compactHoveredIcon == 1 ? "discord" : (compactHoveredIcon == 2 ? "accounts" : (compactHoveredIcon == 3 ? "profiles" : "power")));
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/" + compactLabel + "text.png"));
                        processDouble10(
                            (double)((float)(scaledRes.getScaledWidth() / 2) + selectorX - 61.0F),
                            (double)((float)scaledRes.getScaledHeight() - selectorY),
                            0.0D,
                            0.0D,
                            123.0D,
                            161.5D,
                            123.0D,
                            161.5D
                        );
                    }

                    float compactBounce0 = this.computeFloatFromInt4(0) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(0) * (1.0F - this.mc.timer.renderPartialTicks);
                    float compactBounce2 = this.computeFloatFromInt4(2) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(2) * (1.0F - this.mc.timer.renderPartialTicks);
                    float compactBounce3 = this.computeFloatFromInt4(3) * this.mc.timer.renderPartialTicks + this.computeFloatFromInt(3) * (1.0F - this.mc.timer.renderPartialTicks);

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 29 - 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)mouseX, (float)mouseY, 0);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/settings.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 29 - 85), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - compactBounce0 / 5.0F), 0.0D, 0.0D, 58.0D, 60.0D, 58.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85), (float)(scaledRes.getScaledHeight() - 7 - 60), 56.0F, 60.0F, mouseX, mouseY, 4);
                    GlStateManager.popMatrix();

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 30, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)mouseX, (float)mouseY, 2);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/altmanager.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 30), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - compactBounce2 / 5.0F), 0.0D, 0.0D, 60.0D, 60.0D, 60.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 30), (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, mouseX, mouseY, 4);
                    GlStateManager.popMatrix();

                    GlStateManager.pushMatrix();
                    this.processInt(scaledRes.getScaledWidth() / 2 - 30 + 85, (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, (float)mouseX, (float)mouseY, 3);
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/profiles.png"));
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
                    GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
                    processDouble10((double)(scaledRes.getScaledWidth() / 2 - 30 + 85), (double)((float)(scaledRes.getScaledHeight() - 7 - 60) - compactBounce3 / 5.0F), 0.0D, 0.0D, 60.0D, 60.0D, 60.0D, 60.0D);
                    this.processFloat3((float)(scaledRes.getScaledWidth() / 2 - 30 + 85), (float)(scaledRes.getScaledHeight() - 7 - 60), 60.0F, 60.0F, mouseX, mouseY, 4);
                    GlStateManager.popMatrix();
                }

                if (scaledRes.getScaledWidth() >= 740)
                {
                    Vec3dPoint glitchSlice = this.timerUtilHelper.getVec3dPoint();

                    if (glitchSlice != null)
                    {
                        HudRendererMinecraftUtil.renderFlag2(false);
                        processDouble9(
                            0.0D,
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal,
                            (double)scaledRes.getScaledWidth(),
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal2,
                            -1
                        );
                        HudRendererMinecraftUtil.renderFlag4(false);
                        GlStateManager.enableBlend();
                        GlStateManager.color(1.0F, 1.0F, 0.0F, 1.0F);
                        GlStateManager.colorMask(true, true, false, false);
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/LOGO.png"));
                        processDouble10((double)(scaledRes.getScaledWidth() / 2) - 172.5D, (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F), 0.0D, 0.0D, 345.0D, 254.0D, 345.0D, 254.0D);
                        HudRendererMinecraftUtil.renderOverlay2();

                        HudRendererMinecraftUtil.renderFlag2(false);
                        processDouble9(
                            0.0D,
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal,
                            (double)scaledRes.getScaledWidth(),
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal2,
                            -1
                        );
                        HudRendererMinecraftUtil.renderFlag4(true);
                        GlStateManager.enableBlend();
                        GlStateManager.color(1.0F, 1.0F, 0.0F, 1.0F);
                        GlStateManager.colorMask(true, true, false, false);
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/LOGO.png"));
                        processDouble10((double)(scaledRes.getScaledWidth() / 2) - 172.5D + this.timerUtilHelper.minecraft, (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F), 0.0D, 0.0D, 345.0D, 254.0D, 345.0D, 254.0D);
                        HudRendererMinecraftUtil.renderOverlay2();

                        HudRendererMinecraftUtil.renderFlag2(false);
                        processDouble9(
                            0.0D,
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal,
                            (double)scaledRes.getScaledWidth(),
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal2,
                            -1
                        );
                        HudRendererMinecraftUtil.renderFlag4(false);
                        GlStateManager.enableBlend();
                        GlStateManager.color(0.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.colorMask(false, true, true, false);
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/LOGO.png"));
                        processDouble10((double)(scaledRes.getScaledWidth() / 2) - 172.5D - (double)this.timerUtilHelper.random3, (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F), 0.0D, 0.0D, 345.0D, 254.0D, 345.0D, 254.0D);
                        HudRendererMinecraftUtil.renderOverlay2();

                        HudRendererMinecraftUtil.renderFlag2(false);
                        processDouble9(
                            0.0D,
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal,
                            (double)scaledRes.getScaledWidth(),
                            (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F) + glitchSlice.coordVal2,
                            -1
                        );
                        HudRendererMinecraftUtil.renderFlag4(true);
                        GlStateManager.enableBlend();
                        GlStateManager.color(0.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.colorMask(false, true, true, false);
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/LOGO.png"));
                        processDouble10((double)(scaledRes.getScaledWidth() / 2) - 172.5D + this.timerUtilHelper.minecraft + (double)this.timerUtilHelper.random3, (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F), 0.0D, 0.0D, 345.0D, 254.0D, 345.0D, 254.0D);
                        HudRendererMinecraftUtil.renderOverlay2();
                    }
                    else
                    {
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/LOGO.png"));
                        processDouble10((double)(scaledRes.getScaledWidth() / 2) - 172.5D, (double)((float)(scaledRes.getScaledHeight() / 2 - 127) - 37.5F), 0.0D, 0.0D, 345.0D, 254.0D, 345.0D, 254.0D);
                    }
                }

                if (popupOffset >= 1.0F)
                {
                    EntityRendererExt.renderIndex4(0, 0, scaledRes.getScaledWidth(), scaledRes.getScaledHeight(), Math.max(1, Math.min(30, (int)(popupOffset / (float)scaledRes.getScaledHeight() * 30.0F))));
                    GlStateManager.pushMatrix();
                    GlStateManager.enableBlend();
                    float popupShift = (float)(scaledRes.getScaledHeight() / 2 - 30) - popupOffset;

                    if (popupOffset > 0.0F)
                    {
                        GlStateManager.translate(
                            (double)((float)((double)(scaledRes.getScaledWidth() / 2 - 106) - 0.5D + (double)popupShift + 95.0D)),
                            (double)(scaledRes.getScaledHeight() / 2 - 56) - 0.5D + (double)popupShift + 15.0D,
                            0.0D
                        );
                        GlStateManager.rotate(popupShift, 0.0F, 0.0F, 1.0F);
                        GlStateManager.translate(
                            (double)(-((float)((double)(scaledRes.getScaledWidth() / 2 - 106) - 0.5D + (double)popupShift + 95.0D))),
                            -((double)(scaledRes.getScaledHeight() / 2 - 56) - 0.5D + (double)popupShift + 15.0D),
                            0.0D
                        );
                        GlStateManager.color(1.0F, 1.0F, 1.0F, Math.max(0.0F, 1.0F - popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)));
                    }

                    GlStateManager.color(1.0F, 1.0F, 1.0F, Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)));
                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/shadow.png"));
                    processDouble10(
                        (double)(scaledRes.getScaledWidth() / 2 - 106) - 0.5D + (double)popupShift,
                        (double)(scaledRes.getScaledHeight() / 2 - 56) - 0.5D + (double)popupShift,
                        0.0D,
                        0.0D,
                        213.0D,
                        113.0D,
                        213.0D,
                        113.0D
                    );

                    if (checkInt((int)((float)(scaledRes.getScaledWidth() / 2 - 95) + popupShift), (int)((float)(scaledRes.getScaledHeight() / 2 - 15 - 30) + popupShift), 190, 29, mouseX, mouseY)
                        && staticFlag12
                        && (double)Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                    }

                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/whatsnew.png"));
                    processDouble10((double)((float)(scaledRes.getScaledWidth() / 2 - 95) + popupShift), (double)((float)(scaledRes.getScaledHeight() / 2 - 15 - 30) + popupShift), 0.0D, 0.0D, 190.0D, 30.0D, 190.0D, 30.0D);

                    if (staticFlag12 && (double)Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    }

                    if (checkInt((int)((float)(scaledRes.getScaledWidth() / 2 - 95) + popupShift), (int)((float)(scaledRes.getScaledHeight() / 2 - 15) + popupShift), 190, 29, mouseX, mouseY)
                        && staticFlag12
                        && (double)Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                    }

                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/setupwizard.png"));
                    processDouble10((double)((float)(scaledRes.getScaledWidth() / 2 - 95) + popupShift), (double)((float)(scaledRes.getScaledHeight() / 2 - 15) + popupShift), 0.0D, 0.0D, 190.0D, 30.0D, 190.0D, 30.0D);

                    if (staticFlag12 && (double)Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    }

                    if (checkInt((int)((float)(scaledRes.getScaledWidth() / 2 - 95) + popupShift), (int)((float)(scaledRes.getScaledHeight() / 2 - 15 + 30) + popupShift), 190, 30, mouseX, mouseY)
                        && staticFlag12
                        && (double)Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
                    }

                    this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/mainmenu/helpinfo.png"));
                    processDouble10((double)((float)(scaledRes.getScaledWidth() / 2 - 95) + popupShift), (double)((float)(scaledRes.getScaledHeight() / 2 - 15 + 30) + popupShift), 0.0D, 0.0D, 190.0D, 30.0D, 190.0D, 30.0D);

                    if (staticFlag12 && (double)Math.max(0.0F, popupOffset / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    }

                    GlStateManager.popMatrix();
                }
            }

            super.drawScreen(mouseX, mouseY, partialTicks);
        }
        else
        {
            GlStateManager.disableAlpha();
            this.renderSkybox(mouseX, mouseY, partialTicks);
            GlStateManager.enableAlpha();
            short logoWidth = 274;
            int logoX = this.width / 2 - logoWidth / 2;
            byte logoY = 30;
            this.drawGradientRect(0, 0, this.width, this.height, -2130706433, 16777215);
            this.drawGradientRect(0, 0, this.width, this.height, 0, Integer.MIN_VALUE);
            this.mc.getTextureManager().bindTexture(minecraftTitleTextures);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

            if ((double)this.splashRoll < 1.0E-4D)
            {
                this.drawTexturedModalRect(logoX, logoY, 0, 0, 99, 44);
                this.drawTexturedModalRect(logoX + 99, logoY, 129, 0, 27, 44);
                this.drawTexturedModalRect(logoX + 99 + 26, logoY, 126, 0, 3, 44);
                this.drawTexturedModalRect(logoX + 99 + 26 + 3, logoY, 99, 0, 26, 44);
                this.drawTexturedModalRect(logoX + 155, logoY, 0, 45, 155, 44);
            }
            else
            {
                this.drawTexturedModalRect(logoX, logoY, 0, 0, 155, 44);
                this.drawTexturedModalRect(logoX + 155, logoY, 0, 45, 155, 44);
            }

            GlStateManager.pushMatrix();
            GlStateManager.translate((float)(this.width / 2 + 90), 70.0F, 0.0F);
            GlStateManager.rotate(-20.0F, 0.0F, 0.0F, 1.0F);
            float splashScale = 1.8F - MathHelper.abs(MathHelper.sin((float)(Minecraft.getSystemTime() % 1000L) / 1000.0F * (float)Math.PI * 2.0F) * 0.1F);
            splashScale = splashScale * 100.0F / (float)(this.fontRendererObj.getStringWidth(this.splashText) + 32);
            GlStateManager.scale(splashScale, splashScale, splashScale);
            Gui.gui.processFontRenderer2(this.fontRendererObj, this.splashText, 0.0F, -8.0F, -256);
            GlStateManager.popMatrix();
            String versionLabel = "Minecraft 1.8.9";

            if (this.mc.isDemo())
            {
                versionLabel = versionLabel + " Demo";
            }

            Gui.gui.processFontRenderer(this.fontRendererObj, versionLabel, 2.0F, (float)(this.height - 10), -1);
            String copyrightLabel = "Copyright Mojang AB. Do not distribute!";
            Gui.gui.processFontRenderer(this.fontRendererObj, copyrightLabel, (float)(this.width - this.fontRendererObj.getStringWidth(copyrightLabel) - 2), (float)(this.height - 10), -1);

            if (this.openGLWarning1 != null && this.openGLWarning1.length() > 0)
            {
                processInt14(this.warningLeft - 2, this.warningTop - 2, this.warningRight + 2, this.warningBottom - 1, 1428160512);
                Gui.gui.processFontRenderer(this.fontRendererObj, this.openGLWarning1, (float)this.warningLeft, (float)this.warningTop, -1);
                Gui.gui.processFontRenderer(this.fontRendererObj, this.openGLWarning2, (float)((this.width - this.warning2Width) / 2), (float)(this.buttonList.get(0).yPosition - 12), -1);
            }

            super.drawScreen(mouseX, mouseY, partialTicks);
        }
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        ScaledResolution scaledRes = new ScaledResolution(this.mc);

        synchronized (this.threadLock)
        {
            if (this.openGLWarning1.length() > 0 && mouseX >= this.warningLeft && mouseX <= this.warningRight && mouseY >= this.warningTop && mouseY <= this.warningBottom)
            {
                GuiConfirmOpenLink confirmLink = new GuiConfirmOpenLink(this, this.openGLWarningLink, 13, true);
                confirmLink.disableSecurityWarning();
                this.mc.displayGuiScreen(confirmLink);
            }
        }

        if (staticFlag2)
        {
            if (mouseX >= scaledRes.getScaledWidth() / 2 - 100 + 70 && (float)mouseY >= (float)scaledRes.getScaledHeight() - floatValue25 + 90.0F && mouseX <= scaledRes.getScaledWidth() / 2 + 100 - 70)
            {
                scaledRes.getScaledHeight();
            }

            staticFlag6 = mouseX >= scaledRes.getScaledWidth() / 2 - 100 && (float)mouseY >= (float)scaledRes.getScaledHeight() - floatValue25 + 30.0F && mouseX <= scaledRes.getScaledWidth() / 2 + 100 && (float)mouseY <= (float)scaledRes.getScaledHeight() - floatValue25 + 50.0F;
            staticFlag9 = mouseX >= scaledRes.getScaledWidth() / 2 - 100 && (float)mouseY >= (float)scaledRes.getScaledHeight() - floatValue25 + 60.0F && mouseX <= scaledRes.getScaledWidth() / 2 + 100 - 20 && (float)mouseY <= (float)scaledRes.getScaledHeight() - floatValue25 + 80.0F;
            staticFlag7 = mouseX >= scaledRes.getScaledWidth() / 2 + 100 - 20 && (float)mouseY >= (float)scaledRes.getScaledHeight() - floatValue25 + 60.0F && mouseX <= scaledRes.getScaledWidth() / 2 + 100 && (float)mouseY <= (float)scaledRes.getScaledHeight() - floatValue25 + 80.0F;
        }

        if (!ZeroDayClient.activeState && !SelfdestructCommand.hasShowGUISetting && !ZeroDayClient.enabledState)
        {
            if (!staticFlag12)
            {
                if (!ZeroDayClient.hasInputStream && checkInt(18, (int)((float)scaledRes.getScaledHeight() - 10.5F - 54.0F), 76, 54, mouseX, mouseY) && !staticFlag12)
                {
                    applyString("https://intent.store/panel?p=3");
                }

                if (mouseX <= scaledRes.getScaledWidth() / 2 && mouseY <= scaledRes.getScaledHeight() - 80 && mouseX >= 0 && mouseY >= 0)
                {
                    this.mc.displayGuiScreen(new GuiSelectWorld(this));
                }

                if (mouseX >= scaledRes.getScaledWidth() / 2 && mouseY <= scaledRes.getScaledHeight() - 80 && mouseX <= scaledRes.getScaledWidth() && mouseY >= 0)
                {
                    this.mc.displayGuiScreen(new GuiMultiplayer(this));
                }

                if (scaledRes.getScaledWidth() >= 600)
                {
                    if (checkInt(scaledRes.getScaledWidth() / 2 - 29 - 85 - 85, scaledRes.getScaledHeight() - 7 - 60, 58, 60, mouseX, mouseY))
                    {
                        this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                    }

                    if (checkInt(scaledRes.getScaledWidth() / 2 - 30 - 85, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                    {
                        applyString("https://intent.store/zeroday-discord-invite");
                    }

                    if (checkInt(scaledRes.getScaledWidth() / 2 - 30, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                    {
                        this.mc.displayGuiScreen(new GuiApi(this));
                    }

                    if (checkInt(scaledRes.getScaledWidth() / 2 - 30 + 85, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                    {
                        this.mc.displayGuiScreen(new GuiConfigManager(this));
                    }

                    if (checkInt(scaledRes.getScaledWidth() / 2 - 28 + 85 + 85, scaledRes.getScaledHeight() - 7 - 60, 56, 60, mouseX, mouseY))
                    {
                        ZeroDayClient.updateState6();
                        this.mc.shutdown();
                    }
                }
                else
                {
                    if (checkInt(scaledRes.getScaledWidth() / 2 - 29 - 85, scaledRes.getScaledHeight() - 7 - 60, 58, 60, mouseX, mouseY))
                    {
                        this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                    }

                    if (checkInt(scaledRes.getScaledWidth() / 2 - 30, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                    {
                        this.mc.displayGuiScreen(new GuiApi(this));
                    }

                    if (checkInt(scaledRes.getScaledWidth() / 2 - 30 + 85, scaledRes.getScaledHeight() - 7 - 60, 60, 60, mouseX, mouseY))
                    {
                        this.mc.displayGuiScreen(new GuiConfigManager(this));
                    }
                }
            }
            else
            {
                float popupAnim = this.floatValue22 * this.mc.timer.renderPartialTicks + this.floatValue24 * (1.0F - this.mc.timer.renderPartialTicks);

                if (checkInt(scaledRes.getScaledWidth() / 2 - 95, scaledRes.getScaledHeight() / 2 - 15 - 30, 190, 29, mouseX, mouseY)
                    && staticFlag12
                    && (double)Math.max(0.0F, popupAnim / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                {
                    this.mc.displayGuiScreen(new GuiFeatures(this));
                }

                if (checkInt(scaledRes.getScaledWidth() / 2 - 95, scaledRes.getScaledHeight() / 2 - 15 + 30, 190, 30, mouseX, mouseY)
                    && staticFlag12
                    && (double)Math.max(0.0F, popupAnim / (float)(scaledRes.getScaledHeight() / 2 - 30)) > 0.99D)
                {
                    this.mc.displayGuiScreen(new GuiBack(this));
                }
            }

            if (!staticFlag12)
            {
                if (checkInt((int)((float)scaledRes.getScaledWidth() - 22.5F - 30.0F - 32.0F), (int)((float)scaledRes.getScaledHeight() - 22.5F - 30.0F), 30, 30, mouseX, mouseY))
                {
                    this.mc.displayGuiScreen(new GuiDiscordIntegrated(this));
                }

                if (checkInt((int)((float)scaledRes.getScaledWidth() - 22.5F - 20.0F), (int)((float)scaledRes.getScaledHeight() - 22.5F - 30.0F), 20, 30, mouseX, mouseY))
                {
                    staticFlag12 = true;
                    return;
                }
            }

            if (!checkInt(scaledRes.getScaledWidth() / 2 - 95, scaledRes.getScaledHeight() / 2 - 15 - 30, 190, 90, mouseX, mouseY))
            {
                staticFlag12 = false;
            }
        }

        int halfPanelWidth = 100;

        if (staticFlag2 && !staticFlag4 && mouseX >= scaledRes.getScaledWidth() / 2 - halfPanelWidth && mouseY >= scaledRes.getScaledHeight() - 20 && mouseX <= scaledRes.getScaledWidth() / 2 + halfPanelWidth && mouseY <= scaledRes.getScaledHeight())
        {
            staticFlag4 = true;
        }

        if (staticFlag2 && staticFlag4 && mouseX >= scaledRes.getScaledWidth() / 2 - halfPanelWidth && mouseY <= scaledRes.getScaledHeight() - 100 && mouseX <= scaledRes.getScaledWidth() / 2 + halfPanelWidth && mouseY >= scaledRes.getScaledHeight() - 120)
        {
            staticFlag4 = false;
        }
    }

    public void mouseReleased(int mouseX, int mouseY, int state)
    {
        staticFlag7 = false;
    }
}
