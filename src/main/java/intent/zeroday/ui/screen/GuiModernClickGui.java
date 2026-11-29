package intent.zeroday.ui.screen;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.render.ClickGUI;
import intent.zeroday.module.impl.render.Gui;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.ActionSetting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.setting.impl.ColorSetting;
import intent.zeroday.setting.impl.KeybindSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.setting.impl.StringSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.screen.GuiRender2DUtilScreen;
import javax.swing.filechooser.FileFilter;
import intent.zeroday.ui.widget.CustomGuiTextField;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.ui.component.ModernConfigCard;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.util.module.KillAuraChestESP;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiModernHelper;
import intent.zeroday.ui.component.GuiSlideAnimationTimer;
import intent.zeroday.auth.model.GuiModernDataModel;
import intent.zeroday.ui.component.GuiModernDataHelper;
import intent.zeroday.ui.component.GuiModernConfigsHelper;
import intent.zeroday.util.GuiFeaturesHelper;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import javax.swing.JFileChooser;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.input.Keyboard;

public final class GuiModernClickGui
extends GuiRender2DUtilScreen {
    public transient AnimationTimer animationTimer;
    public transient CustomGuiTextField[] customGuiTextFieldArray;
    public transient boolean hasKeyBind;
    public transient AnimationTimer animationTimer2;
    public transient boolean hasConfigPanel;
    public static String label;
    public transient CustomGuiTextField customGuiTextField;
    public transient ModernConfigCard modernConfigCard;
    public transient AnimationTimer animationTimer3;
    public transient CustomGuiTextField customGuiTextField2;
    public transient Module module;
    public transient float renderPos;
    public transient AnimationTimer animationTimer4;
    public transient float renderPos2;
    @SerializedName(value="configPanel")
    @Expose
    public GuiModernConfigsHelper configPanel;
    public transient AnimationTimer animationTimer5;
    public static boolean hasMode;
    transient Framebuffer framebuffer;
    public transient double value;
    public transient CustomGuiTextField customGuiTextField3;
    @Expose
    @SerializedName(value="modulePanels")
    public List<Category> modulePanels;
    public transient boolean expanded;
    public transient ModernConfigCard modernConfigCard2;
    public transient TimerUtil timerUtil;
    public transient boolean hasCustomGuiTextField;
    public transient Setting setting;
    public transient GuiModernHelper guiModernHelper;
    public static ExecutorService executorService;
    public transient int offsetPx;
    public transient ModernConfigCard modernConfigCard3;

    public String getString() {
        
        ArrayList list = new ArrayList();
        ArrayList<GuiModernDataModel> list2 = new ArrayList<GuiModernDataModel>();
        this.modulePanels.forEach(category2 -> GuiModernClickGui.handleList(list, category2));
        GuiModernDataModel zDClass741 = new GuiModernDataModel("configs", this.configPanel.renderPos4, this.configPanel.renderPos, this.configPanel.expanded2);
        list2.add(zDClass741);
        GuiModernDataHelper zDClass742 = new GuiModernDataHelper(list, list2);
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
        return gson.toJson((Object)zDClass742);
    }

    private static final void updateState() {
        
        ZeroDayClient.guiModernGuiModern.syncStorage2();
    }

    private static final boolean canAcceptString(String str, Setting setting) {
        return !setting.nameText3.equals("Keybind") && !setting.nameText3.equals("Hidden") && setting.nameText3.toLowerCase().contains(str.toLowerCase());
    }

    public void initGui() {
        
        
        
        super.initGui();
        GuiModernClickGui.minecraft.gameSettings.ofFastRender = false;
        this.framebuffer.createBindFramebuffer(GuiModernClickGui.minecraft.displayWidth, GuiModernClickGui.minecraft.displayHeight);
    }

    public void handleAngle(float amountF, float amountF2, int value) {
        
        GuiModernClickGui.processDouble9((double)((float)this.width / 2.0f - 75.0f - 2.0f), (double)((float)this.height / 2.0f - 50.0f), (double)((float)this.width / 2.0f - 75.0f), (double)((float)this.height / 2.0f + 50.0f), (int)((int)(this.animationTimer2.getOutput() * 255.0f) << 24 | 0xB143));
        GuiModernClickGui.processDouble9((double)((float)this.width / 2.0f - 75.0f), (double)((float)this.height / 2.0f - 50.0f), (double)((float)this.width / 2.0f + 75.0f), (double)((float)this.height / 2.0f + 50.0f), (int)((int)(this.animationTimer2.getOutput() * 255.0f) << 24 | 0x393939));
    }

    public void handleIndex(int offsetPx, int value, GuiRender2DUtilScreen$StateType inner2, int value2, char c, int value3) {
        float amountF;
        ModernConfigCard zDClass031;
        Module module;
        boolean enabled;
        int rgbColor;
        CustomFontRenderer customFontRenderer;
        float output;
        int value4;
        int value5;
        int value6;
        float amountF2;
        ClickGUI clickGUI;
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        block356: {
            boolean condition;
            float amountF3;
            int value7;
            float elapsedMs;
            float amountF4;
            Collection collection;
            float amountF5;
            int value8;
            int value9;
            float amountF6;
            int value10;
            int value11;
            float amountF7;
            float amountF8;
            float amountF9;
            boolean enabled2;
            int value12;
            int value13;
            float amountF10;
            float amountF11;
            float amountF12;
            float value14;
            float minVal;
            float amountF13;
            float amountF14;
            float amountF15;
            int value15;
            int value16;
            int value17;
            int value18;
            int value19;
            int value20;
            int value21;
            int value22;
            int value23;
            CustomFontRenderer customFontRenderer2;
            Gui gui;
            
            
            
            
            
            
            
            
            
            
            
            
            
            block351: {
                float maxVal;
                float textWidth;
                float textWidth2;
                int value24;
                int value25;
                int value26;
                int value27;
                boolean expanded;
                boolean enabled3;
                int value28;
                float amountF16;
                float amountF17;
                float amountF18;
                float amountF19;
                int value29;
                float amountF20;
                float amountF21;
                float amountF22;
                float amountF23;
                int value30;
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                clickGUI = ZeroDayClient.clickGUI;
                
                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                    this.animationTimer2.interpolate((float)(!this.hasCustomGuiTextField ? 1 : 0), 2.0f);
                    this.animationTimer3.interpolate((float)(this.hasKeyBind ? 1 : 0), 2.0f);
                    this.guiModernHelper.handleAngle((float)(!this.hasCustomGuiTextField ? 1 : 0), this.hasCustomGuiTextField ? 0.1f : 0.08f);
                    GuiZeroCustomUtil.updateGuiScreen((GuiScreen)this);
                    if (this.hasCustomGuiTextField && (double)this.animationTimer2.getOutput() < 0.01) {
                        this.updateState8();
                    }
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.TYPE) {
                    boolean condition2;
                    boolean enabled4 = condition2 = value3 == 1 || value3 == ((ClickGUI)ZeroDayClient.computeObjectFromClass(ClickGUI.class)).keyBind;
                    if (condition2 && this.hasKeyBind) {
                        this.hasKeyBind = false;
                        this.customGuiTextField.setText("");
                    }
                    if (condition2 && this.isActive()) {
                        this.updateState4();
                        return;
                    }
                    if (condition2 && this.isActive2()) {
                        this.updateState3();
                        return;
                    }
                    if (!this.hasKeyBind && condition2) {
                        this.hasCustomGuiTextField = true;
                        this.setting = null;
                        hasMode = false;
                    }
                }
                float amountF24 = amountF2 = this.hasCustomGuiTextField ? this.guiModernHelper.getAngle() : this.guiModernHelper.getAngle() / 4.0f + 0.75f;
                if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE) {
                    this.setting = null;
                }
                gui = (Gui)ZeroDayClient.computeObjectFromClass(Gui.class);
                value6 = gui.chillSetting.is("Rainbow") ? GuiModernRainbowUtil.resolveColor5((long)0L, (float)1.0f).getRGB() : (gui.chillSetting.is("Chill") ? GuiModernRainbowUtil.resolveColor2((long)0L, (float)1.0f).getRGB() : gui.customColorSetting.getColor());
                value5 = gui.chillSetting.is("Rainbow") ? GuiModernRainbowUtil.resolveColor5((long)1500000000L, (float)1.0f).getRGB() : (gui.chillSetting.is("Chill") ? GuiModernRainbowUtil.resolveColor2((long)1500000000L, (float)1.0f).getRGB() : gui.customColorSetting.getColor());
                value4 = gui.chillSetting.is("Rainbow") ? GuiModernRainbowUtil.resolveColor5((long)3000000000L, (float)1.0f).getRGB() : (gui.chillSetting.is("Chill") ? GuiModernRainbowUtil.resolveColor2((long)3000000000L, (float)1.0f).getRGB() : gui.customColorSetting.getColor());
                output = this.animationTimer2.getOutput();
                boolean enabled5 = GuiModernClickGui.checkFloat2((float)12.0f, (float)12.0f, (float)16.5f, (float)16.0f, (int)offsetPx, (int)value);
                boolean enabled6 = GuiModernClickGui.checkFloat2((float)40.5f, (float)12.0f, (float)16.0f, (float)16.0f, (int)offsetPx, (int)value);
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled5) {
                    int value31 = 0;
                    Module.count10 = 0;
                    Category[] categoryArray = Category.values();
                    int length = categoryArray.length;
                    int value32 = 0;
                    while (value32 < length) {
                        Category category = categoryArray[value32];
                        category.updateIndex(value31);
                        category.active = false;
                        ++value31;
                        ++value32;
                    }
                    this.configPanel.resetState();
                    this.configPanel.expanded2 = false;
                    return;
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled6) {
                    this.hasKeyBind = !this.hasKeyBind;
                    this.customGuiTextField.setFocused(this.hasKeyBind);
                    this.customGuiTextField.setText("");
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                    if (clickGUI.backgroundBlurSetting.isActive()) {
                        EntityRendererExt.renderAngle3((float)((int)((double)this.animationTimer2.getOutput() * clickGUI.blurStrengthSetting.getValue()) + 1));
                    }
                    if (clickGUI.darkenBackgroundSetting.isActive()) {
                        GuiModernClickGui.processInt14((int)0, (int)0, (int)this.width, (int)this.height, (int)((int)(this.animationTimer2.getOutput() * 160.0f) << 24));
                    }
                    if (clickGUI.backgroundHueSetting.isEnabled()) {
                        if (gui.chillSetting.is("Chill") || gui.chillSetting.is("Rainbow")) {
                            this.processDouble8(0.0, 0.0, (float)this.width / 2.0f, this.height, Render2DUtil.transformIndex3((int)value6, (float)0.0f), Render2DUtil.transformIndex3((int)value5, (float)0.0f), Render2DUtil.transformIndex3((int)value6, (float)(this.animationTimer2.getOutput() / 2.0f)), Render2DUtil.transformIndex3((int)value5, (float)(this.animationTimer2.getOutput() / 2.0f)));
                            this.processDouble8((float)this.width / 2.0f, 0.0, this.width, this.height, Render2DUtil.transformIndex3((int)value5, (float)0.0f), Render2DUtil.transformIndex3((int)value4, (float)0.0f), Render2DUtil.transformIndex3((int)value5, (float)(this.animationTimer2.getOutput() / 2.0f)), Render2DUtil.transformIndex3((int)value4, (float)(this.animationTimer2.getOutput() / 2.0f)));
                        } else {
                            this.drawGradientRect(0, 0, this.width, this.height, 0, Render2DUtil.transformIndex3((int)ZeroDayClient.getIndex3(), (float)(this.animationTimer2.getOutput() / 2.0f)));
                        }
                    }
                    Render2DUtil.renderString2((String)"clickgui/component/reset.png", (float)12.0f, (float)12.0f, (float)16.5f, (float)16.0f, (float)(output * (enabled5 ? 0.9f : 1.0f)), (boolean[])new boolean[]{false});
                    
                    Render2DUtil.renderString2((String)"clickgui/component/search.png", (float)40.5f, (float)12.0f, (float)16.0f, (float)16.0f, (float)(output * (enabled6 ? 0.9f : 1.0f)), (boolean[])new boolean[]{false});
                    GuiModernClickGui.processFloat4((float)((float)this.width / 2.0f), (float)((float)this.height / 2.0f), (float)amountF2);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && this.setting != null) {
                    double amountD;
                    value30 = offsetPx - this.offsetPx;
                    if (this.setting instanceof NumberSetting) {
                        NumberSetting numberSetting = (NumberSetting)this.setting;
                        amountD = (double)((float)value30 / (this.renderPos - 4.0f)) * (numberSetting.getMax() - numberSetting.getMin()) + this.value;
                        numberSetting.setValue(amountD);
                    }
                    if (this.setting instanceof ClampedNumberSetting) {
                        ClampedNumberSetting clampedNumberSetting = (ClampedNumberSetting)this.setting;
                        amountD = (double)((float)value30 / (this.renderPos - 4.0f)) * (clampedNumberSetting.getCoordVal4() - clampedNumberSetting.getCoordVal2()) + this.value;
                        if (this.expanded) {
                            clampedNumberSetting.updateDistance(amountD);
                        } else {
                            clampedNumberSetting.updateDistance2(amountD);
                        }
                    }
                }
                value30 = 1;
                
                customFontRenderer2 = FontManager.resolveCustomFontRenderer((int)20, (String)"zerobot/sfmedium.ttf");
                CustomFontRenderer customFontRenderer3 = FontManager.resolveCustomFontRenderer((int)30, (String)"zerobot/sfbold.ttf");
                customFontRenderer = FontManager.customFontRenderer32;
                CustomFontRenderer customFontRenderer4 = FontManager.customFontRenderer36;
                CustomFontRenderer customFontRenderer5 = FontManager.resolveCustomFontRenderer((int)18, (String)"zerobot/sfmedium.ttf");
                rgbColor = new Color(1.0f, 1.0f, 1.0f, output).getRGB();
                int value33 = (int)(this.animationTimer2.getOutput() * 255.0f) << 24 | 0xB143;
                value23 = gui.chillSetting.is("Rainbow") ? GuiModernRainbowUtil.resolveColor5((long)50000000L, (float)1.0f).getRGB() : (gui.chillSetting.is("Chill") ? GuiModernRainbowUtil.resolveColor2((long)40000000L, (float)1.0f).getRGB() : ZeroDayClient.getIndex());
                value22 = Render2DUtil.transformIndex3((int)value23, (float)output);
                value21 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.8f));
                value20 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.4f));
                value19 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.9f));
                int value34 = Render2DUtil.transformIndex3((int)0x40000000, (float)output);
                value18 = Render2DUtil.transformIndex3((int)-13027015, (float)output);
                value17 = Render2DUtil.transformIndex3((int)-13750738, (float)output);
                value16 = Render2DUtil.transformIndex3((int)value18, (float)0.0f);
                int value35 = Render2DUtil.transformIndex3((int)value17, (float)0.0f);
                enabled = false;
                module = null;
                zDClass031 = null;
                value15 = 0;
                GuiSlideAnimationTimer zDClass691 = null;
                for (Category category : this.modulePanels) {
                    boolean enabled7;
                    float amountF25;
                    block335: {
                        List<Module> list;
                        if (category.assetsMinecraftField == 0.0f) continue;
                        value23 = gui.chillSetting.is("Rainbow") ? GuiModernRainbowUtil.resolveColor5((long)(50000000L + (long)value15 * 200000000L), (float)1.0f).getRGB() : (gui.chillSetting.is("Chill") ? GuiModernRainbowUtil.resolveColor2((long)(40000000L + (long)value15 * 200000000L), (float)1.0f).getRGB() : ZeroDayClient.getIndex());
                        value22 = Render2DUtil.transformIndex3((int)value23, (float)output);
                        value21 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.8f));
                        value20 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.4f));
                        value19 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.9f));
                        amountF15 = clickGUI.swingyDragSetting.isActive() ? (float)Math.round(category.animationTimer3.getOutput() * 2.0f) / 2.0f : category.factor;
                        amountF25 = clickGUI.swingyDragSetting.isActive() ? (float)Math.round(category.animationTimer2.getOutput() * 2.0f) / 2.0f : category.factor3;
                        List<Module> list2 = list = !this.customGuiTextField.getText().isEmpty() ? category.getList().stream().filter(this::canAcceptModule2).collect(Collectors.toList()) : category.getList();
                        amountF23 = !this.customGuiTextField.getText().isEmpty() ? (float)(!list.isEmpty() ? 1 : 0) : category.animationTimer4.getOutput();
                        amountF = !this.customGuiTextField.getText().isEmpty() ? (float)(!list.isEmpty() ? 1 : 0) : category.animationTimer.getOutput();
                        amountF14 = 25;
                        amountF13 = 20;
                        minVal = Math.min((float)((int)clickGUI.panelHeightSetting.getValue()), (float)list.size() * amountF13 + (category.factor2 - (float)list.size() * amountF13));
                        value14 = (int)clickGUI.panelWidthSetting.getValue();
                        amountF22 = (value14 - amountF14) * amountF + amountF14;
                        amountF12 = (category.factor - amountF15) / 3.0f;
                        if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                            GlStateManager.pushMatrix();
                            if (clickGUI.swingyDragSetting.isActive()) {
                                Render2DUtil.a_((float)amountF12, (float)(amountF15 + amountF22 / 2.0f), (float)(amountF25 + amountF14 / 2.0f));
                            }
                        }
                        amountF21 = 10.5f;
                        amountF11 = 22.5f;
                        amountF10 = (float)Math.round(amountF22 * 2.0f) / 2.0f;
                        float amountF26 = (float)Math.round((minVal * amountF23 + amountF14) * 2.0f) / 2.0f;
                        GlStateManager.disableAlpha();
                        GlStateManager.enableBlend();
                        if (clickGUI.noneSetting.is("Normal")) {
                            Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF15 + amountF11 / 2.0f), (float)(amountF25 - amountF21), (float)0.0f, (float)0.0f, (float)(amountF10 - amountF11 - 0.5f), (float)amountF21, (float)510.5f, (float)amountF21, (float)output, (boolean[])new boolean[]{true});
                            
                            Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF15 + amountF10 - 11.5f - 0.5f), (float)(amountF25 - 10.5f), (float)0.0f, (float)0.0f, (float)23.0f, (float)22.5f, (float)23.0f, (float)22.5f, (float)output, (boolean[])new boolean[]{true});
                            Render2DUtil.a_((float)270.0f, (float)amountF15, (float)amountF25);
                            
                            Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF15 - amountF26 + amountF11 / 2.0f + 1.0f), (float)(amountF25 - amountF21), (float)0.0f, (float)0.0f, (float)(amountF26 - amountF11 - 1.0f), (float)amountF21, (float)510.5f, (float)amountF21, (float)output, (boolean[])new boolean[]{true});
                            
                            Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF15 - 11.25f - 0.25f), (float)(amountF25 - 10.75f + 0.5f), (float)0.0f, (float)0.5f, (float)21.5f, (float)21.5f, (float)22.0f, (float)23.0f, (float)output, (boolean[])new boolean[]{true});
                            Render2DUtil.b_((float)270.0f, (float)amountF15, (float)amountF25);
                            
                            Render2DUtil.a_((float)180.0f, (float)amountF15, (float)amountF25);
                            Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF15 - amountF10 + amountF11 / 2.0f), (float)(amountF25 - amountF21 - amountF26), (float)0.0f, (float)0.0f, (float)(amountF10 - amountF11 - 1.0f), (float)amountF21, (float)510.5f, (float)amountF21, (float)output, (boolean[])new boolean[]{true});
                            
                            Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF15 - 11.25f - 0.75f), (float)(amountF25 - amountF26 - 10.75f + 0.75f), (float)0.0f, (float)0.5f, (float)22.5f, (float)22.0f, (float)23.0f, (float)22.5f, (float)output, (boolean[])new boolean[]{true});
                            Render2DUtil.b_((float)180.0f, (float)amountF15, (float)amountF25);
                            
                            Render2DUtil.a_((float)90.0f, (float)amountF15, (float)amountF25);
                            Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF15 + amountF11 / 2.0f + 0.5f), (float)(amountF25 - amountF21 - amountF10), (float)0.0f, (float)0.0f, (float)(amountF26 - amountF11 - 0.5f), (float)amountF21, (float)510.5f, (float)amountF21, (float)output, (boolean[])new boolean[]{true});
                            
                            Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF15 + amountF26 - 11.25f), (float)(amountF25 - amountF10 - 10.5f), (float)0.5f, (float)0.0f, (float)21.5f, (float)22.0f, (float)22.5f, (float)23.0f, (float)output, (boolean[])new boolean[]{true});
                            Render2DUtil.b_((float)90.0f, (float)amountF15, (float)amountF25);
                        } else if (clickGUI.noneSetting.is("Soft")) {
                            Render2DUtil.renderAngle5((float)amountF15, (float)amountF25, (float)amountF22, (float)amountF26, (float)output);
                        }
                        value13 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, amountF15 / (float)this.width)));
                        value12 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, (amountF15 + amountF22) / (float)this.width)));
                        
                        this.processDouble8(amountF15, amountF25, amountF15 + amountF22, amountF25 + amountF14, Render2DUtil.transformIndex3((int)value13, (float)this.animationTimer2.getOutput()), Render2DUtil.transformIndex3((int)value12, (float)this.animationTimer2.getOutput()), Render2DUtil.transformIndex3((int)value13, (float)this.animationTimer2.getOutput()), Render2DUtil.transformIndex3((int)value12, (float)this.animationTimer2.getOutput()));
                        GlStateManager.disableAlpha();
                        Render2DUtil.renderString2((String)"clickgui/shadow.png", (float)(amountF15 + amountF14), (float)amountF25, (float)20.0f, (float)amountF14, (float)(output * amountF), (boolean[])new boolean[]{false});
                        if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                            category.animationTimer3.interpolate(category.factor, 3.0f);
                            category.animationTimer2.interpolate(category.factor3, 3.0f);
                            category.animationTimer.interpolate((float)(category.active ? 1 : 0), 2.0f);
                            category.animationTimer4.interpolate((float)(amountF > 0.85f && category.active ? 1 : 0), 2.0f);
                            category.animationTimer5.interpolate((float)(category.active2 ? 1 : 0), 2.0f);
                        }
                        if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && category.active2) {
                            category.factor = (float)offsetPx - category.factor5;
                            category.factor3 = (float)value - category.factor4;
                        }
                        enabled2 = GuiModernClickGui.checkFloat2((float)amountF15, (float)amountF25, (float)amountF22, (float)amountF14, (int)offsetPx, (int)value);
                        boolean enabled8 = enabled7 = category.active ? GuiModernClickGui.checkFloat2((float)amountF15, (float)(amountF25 + amountF14), (float)amountF22, (float)amountF26, (int)offsetPx, (int)value) : false;
                        if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled2) {
                            category.factor5 = (float)offsetPx - category.factor;
                            category.factor4 = (float)value - category.factor3;
                            category.active2 = true;
                            this.modulePanels.remove(category);
                            this.modulePanels.add(category);
                            return;
                        }
                        if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE && value2 == 0) {
                            category.active2 = false;
                        }
                        if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 1 && enabled2) {
                            category.active = !category.active;
                            this.modulePanels.remove(category);
                            this.modulePanels.add(category);
                            return;
                        }
                        GuiModernClickGui.processFloat6((float)amountF15, (float)amountF25, (float)amountF14, (float)amountF14, (int)value34);
                        GlStateManager.disableAlpha();
                        GuiModernClickGui.processFloat4((float)(amountF15 + amountF14 / 2.0f), (float)(amountF25 + amountF14 / 2.0f), (float)0.84f);
                        Render2DUtil.renderString3((String)category.clickguicategorysText, (float)(amountF15 + amountF14 / 2.0f - category.assetsMinecraftField / 2.0f), (float)(amountF25 + amountF14 / 2.0f - (float)((int)category.height) / 2.0f), (float)0.0f, (float)0.0f, (float)category.assetsMinecraftField, (float)category.height, (float)category.assetsMinecraftField, (float)category.height, (float)output, (boolean[])new boolean[]{false});
                        GuiModernClickGui.processFloat5((float)(amountF15 + amountF14 / 2.0f), (float)(amountF25 + amountF14 / 2.0f), (float)0.84f);
                        if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && (double)amountF > 0.1) {
                            HudRendererMinecraftUtil.renderFlag2((boolean)false);
                            GuiModernClickGui.processFloat6((float)(amountF15 + amountF14), (float)amountF25, (float)(amountF22 - amountF14), (float)amountF14, (int)value22);
                            HudRendererMinecraftUtil.renderFlag4((boolean)true);
                            customFontRenderer3.resolveIndex8(category.getNameText(), (float)Math.round((amountF15 + amountF14 + 7.0f + (amountF22 - value14)) * 2.0f) / 2.0f, amountF25 - (float)customFontRenderer3.getHeight() / 2.0f + amountF14 / 2.0f, rgbColor);
                            HudRendererMinecraftUtil.renderOverlay2();
                        }
                        if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && category.animationTimer5.getOutput() > 0.01f) {
                            amountF20 = (float)(System.currentTimeMillis() % 1000L) / 1000.0f;
                            float maxVal2 = Math.max(0.0f, Math.min(1.0f, (amountF20 > 0.5f ? 1.0f - amountF20 : amountF20) + 0.5f));
                            int value36 = Render2DUtil.transformIndex3((int)value22, (float)(0.4f * category.animationTimer5.getOutput() * maxVal2));
                            GuiModernClickGui.processFloat6((float)(amountF15 - 4.0f), (float)(amountF25 - 4.0f + 2.0f), (float)2.0f, (float)(minVal * amountF23 + 4.0f + amountF14), (int)value36);
                            GuiModernClickGui.processFloat6((float)(amountF15 - 4.0f + amountF22 + 6.0f), (float)(amountF25 - 4.0f + 2.0f), (float)2.0f, (float)(minVal * amountF23 + 4.0f + amountF14), (int)value36);
                            GuiModernClickGui.processFloat6((float)(amountF15 - 4.0f), (float)(amountF25 - 4.0f), (float)(amountF22 + 8.0f), (float)2.0f, (int)value36);
                            GuiModernClickGui.processFloat6((float)(amountF15 - 4.0f), (float)(amountF25 - 6.0f + (minVal * amountF23 + 8.0f) + amountF14), (float)(amountF22 + 8.0f), (float)2.0f, (int)value36);
                        }
                        if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                            HudRendererMinecraftUtil.renderFlag2((boolean)true);
                            GuiModernClickGui.processFloat6((float)amountF15, (float)(amountF25 + amountF14), (float)amountF22, (float)(minVal * amountF23), (int)value18);
                            HudRendererMinecraftUtil.renderFlag4((boolean)true);
                        }
                        amountF20 = (float)Math.round(amountF14 * amountF23 * 2.0f) / 2.0f - category.guiSlideAnimationTimer.getAngle();
                        value29 = 0;
                        amountF9 = 0.0f;
                        boolean enabled9 = GuiModernClickGui.checkFloat2((float)amountF15, (float)(amountF25 + amountF14), (float)amountF22, (float)(minVal * amountF23), (int)offsetPx, (int)value);
                        if (!((double)amountF > 1.0E-4)) break block335;
                        for (Module module2 : list) {
                            float output2;
                            float amountF27;
                            block340: {
                                block336: {
                                    float amountF28;
                                    AnimationTimer animationTimer;
                                    block339: {
                                        AnimationTimer animationTimer2;
                                        block338: {
                                            AnimationTimer animationTimer3;
                                            block337: {
                                                value23 = gui.chillSetting.is("Rainbow") || gui.chillSetting.is("Chill") ? value12 : ZeroDayClient.getIndex();
                                                value22 = Render2DUtil.transformIndex3((int)value23, (float)output);
                                                value21 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.8f));
                                                value20 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.4f));
                                                value19 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.9f));
                                                amountF8 = amountF15;
                                                amountF7 = amountF20 + amountF25 + amountF9;
                                                int value37 = value11 = !category.active2 && !enabled2 && enabled9 && GuiModernClickGui.checkFloat2((float)amountF8, (float)amountF7, (float)value14, (float)amountF13, (int)offsetPx, (int)value) ? 1 : 0;
                                                if (!(this.customGuiTextField.getText().isEmpty() ? !category.active : list.isEmpty()) && enabled7) {
                                                    if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && value11 != 0 && !this.hasCustomGuiTextField) {
                                                        module2.toggle();
                                                        return;
                                                    }
                                                    if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 1 && value11 != 0 && !this.hasCustomGuiTextField && !module2.getSettings().isEmpty()) {
                                                        module2.active11 = !module2.active11;
                                                        return;
                                                    }
                                                }
                                                if (inner2 != GuiRender2DUtilScreen$StateType.TICK) break block336;
                                                animationTimer2 = animationTimer3 = module2.animationTimer4;
                                                if (value11 == 0) break block337;
                                                animationTimer = animationTimer3;
                                                if (!module2.isActive6()) break block338;
                                                amountF28 = 0.9f;
                                                break block339;
                                            }
                                            animationTimer = animationTimer2 = animationTimer3;
                                        }
                                        if (value11 != 0) {
                                            animationTimer = animationTimer2;
                                            amountF28 = 0.4f;
                                        } else {
                                            animationTimer = animationTimer2;
                                            amountF28 = module2.isActive6() ? 0.8f : 0.0f;
                                        }
                                    }
                                    animationTimer.interpolate(amountF28, 2.0f);
                                    module2.animationTimer3.interpolate((float)(module2.active11 ? 1 : 0), 2.0f);
                                }
                                value10 = 0;
                                amountF27 = 0.0f;
                                amountF6 = 4.0f;
                                value9 = Render2DUtil.transformIndex3((int)value18, (float)(amountF23 * output));
                                value8 = Render2DUtil.transformIndex3((int)value17, (float)(amountF23 * output));
                                output2 = module2.animationTimer3.getOutput();
                                if (!module2.active11 && !(output2 >= 1.0E-6f)) break block340;
                                for (Setting setting : module2.getSettings()) {
                                    float amountF29;
                                    block341: {
                                        boolean condition3;
                                        float amountF30;
                                        float amountF31;
                                        float amountF32;
                                        boolean enabled10;
                                        float amountF33;
                                        float amountF34;
                                        boolean enabled11;
                                        float amountF35;
                                        float amountF36;
                                        String str2;
                                        StringBuilder stringBuilder;
                                        boolean expanded2;
                                        float amountF37;
                                        float amountF38;
                                        String toString;
                                        String toString2;
                                        float renderPos;
                                        boolean enabled12;
                                        ClampedNumberSetting clampedNumberSetting;
                                        block350: {
                                            block349: {
                                                StringBuilder stringBuilder2;
                                                block348: {
                                                    String nameText2;
                                                    StringBuilder stringBuilder3;
                                                    boolean condition4;
                                                    float amountF39;
                                                    float amountF40;
                                                    block347: {
                                                        block346: {
                                                            StringBuilder stringBuilder4;
                                                            block345: {
                                                                String nameText3;
                                                                StringBuilder stringBuilder5;
                                                                block344: {
                                                                    block343: {
                                                                        StringBuilder stringBuilder6;
                                                                        block342: {
                                                                            float factor4;
                                                                            int value38;
                                                                            int value39;
                                                                            int value40;
                                                                            float amountF41;
                                                                            float output3;
                                                                            float amountF42;
                                                                            float amountF43;
                                                                            boolean enabled13;
                                                                            if (inner2 == GuiRender2DUtilScreen$StateType.TICK && setting.supplier != null) {
                                                                                setting.animationTimer8.interpolate((float)(setting.isActive3() ? 1 : 0), 2.0f);
                                                                            }
                                                                            amountF19 = amountF8 + amountF6;
                                                                            amountF18 = (float)Math.round((amountF7 + amountF6 + amountF13 + amountF27 + output2 * amountF13 - amountF13) * 2.0f) / 2.0f;
                                                                            amountF17 = value14 - amountF6 * 2.0f;
                                                                            amountF16 = amountF23 * (setting.animationTimer8 != null ? setting.animationTimer8.getOutput() : 1.0f);
                                                                            amountF29 = 0.0f;
                                                                            if (setting instanceof StringSetting) {
                                                                                StringSetting stringSetting = (StringSetting)setting;
                                                                                amountF29 = 21;
                                                                                amountF27 += amountF6;
                                                                                enabled13 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK) {
                                                                                    stringSetting.customGuiTextField.mouseClicked(offsetPx, value, value2);
                                                                                }
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE) {
                                                                                    stringSetting.customGuiTextField.handleIndex(offsetPx, value, value2);
                                                                                }
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TYPE) {
                                                                                    if (value3 == 1) {
                                                                                        stringSetting.customGuiTextField.setFocused(false);
                                                                                    }
                                                                                    stringSetting.customGuiTextField.textboxKeyTyped(c, value3);
                                                                                    stringSetting.customGuiTextField.setText(stringSetting.transformString(stringSetting.customGuiTextField.getText()));
                                                                                }
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled14;
                                                                                    AnimationTimer animationTimer;
                                                                                    stringSetting.customGuiTextField.renderOverlay();
                                                                                    AnimationTimer animationTimer4 = stringSetting.animationTimer;
                                                                                    if (enabled13) {
                                                                                        animationTimer = animationTimer4;
                                                                                        enabled14 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer4;
                                                                                        enabled14 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled14 ? 1.0f : 0.0f), 2.0f);
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    amountF43 = 13;
                                                                                    amountF42 = 9.5f;
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - stringSetting.animationTimer.getOutput() / 2.5f))));
                                                                                    stringSetting.customGuiTextField.handleAngle(amountF19 + amountF6, amountF18 + 2.0f, amountF17 - amountF6 * 2.0f, amountF29 - 2.0f);
                                                                                    stringSetting.customGuiTextField.renderIndex2(offsetPx, value, output * amountF16 * output2, false, false);
                                                                                    stringSetting.customGuiTextField.setLabelText(setting.getMode());
                                                                                    stringSetting.updateString(stringSetting.customGuiTextField.getText());
                                                                                }
                                                                            }
                                                                            if (setting instanceof BooleanSetting) {
                                                                                BooleanSetting booleanSetting = (BooleanSetting)setting;
                                                                                amountF29 = 21;
                                                                                amountF27 += amountF6;
                                                                                enabled13 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled13 && setting.isActive3()) {
                                                                                    booleanSetting.toggle();
                                                                                    return;
                                                                                }
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled15;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer5 = booleanSetting.animationTimer2;
                                                                                    if (enabled13) {
                                                                                        animationTimer = animationTimer5;
                                                                                        enabled15 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer5;
                                                                                        enabled15 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled15 ? 1.0f : 0.0f), 2.0f);
                                                                                    booleanSetting.animationTimer.interpolate((float)(booleanSetting.isActive() ? 1 : 0), 2.0f);
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    amountF43 = 13;
                                                                                    amountF42 = 9.5f;
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - booleanSetting.animationTimer2.getOutput() / 2.5f))));
                                                                                    customFontRenderer4.resolveIndex8(setting.getMode(), amountF19 + 6.0f, amountF18 + 7.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    GlStateManager.pushMatrix();
                                                                                    GuiModernClickGui.processFloat4((float)(amountF19 + amountF17 - 4.0f - amountF43 + amountF43 / 2.0f), (float)(amountF18 + 4.0f + amountF43 / 2.0f), (float)(booleanSetting.animationTimer.getOutput() / 5.0f + 0.8f));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + amountF17 - 4.0f - amountF43), (float)(amountF18 + 4.0f), (float)amountF43, (float)amountF43, (int)Render2DUtil.transformIndex3((int)Render2DUtil.transformIndex4((int)value18, (int)rgbColor, (float)booleanSetting.animationTimer.getOutput()), (float)(amountF16 * output2 * output)));
                                                                                    KillAuraChestESP.renderIndex2((int)Render2DUtil.transformIndex3((int)value22, (float)(amountF16 * output2 * booleanSetting.animationTimer.getOutput())));
                                                                                    output3 = booleanSetting.animationTimer.getOutput();
                                                                                    amountF41 = amountF42 - Math.min(amountF42, amountF42 * output3 * (amountF42 / 8.5f));
                                                                                    Render2DUtil.renderString((String)"clickgui/component/check.png", (float)(amountF19 + amountF17 - 4.0f - amountF43 - Math.min(0.0f, 8.5f - amountF42 * output3)), (float)(amountF18 + amountF43 / 2.0f), (float)amountF41, (float)0.0f, (float)(11.0f - amountF41), (float)8.3f, (float)11.0f, (float)8.5f, (boolean[])new boolean[]{true});
                                                                                    GlStateManager.popMatrix();
                                                                                }
                                                                            }
                                                                            if (setting instanceof KeybindSetting) {
                                                                                KeybindSetting customSetting3 = (KeybindSetting)setting;
                                                                                amountF29 = 21;
                                                                                amountF27 += amountF6;
                                                                                enabled13 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled13 && setting.isActive3()) {
                                                                                    customSetting3.resetState2();
                                                                                    return;
                                                                                }
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.TYPE && customSetting3.isActive()) {
                                                                                    module2.keyBind = value3 == 57 || value3 == 1 ? 0 : value3;
                                                                                    customSetting3.active = false;
                                                                                    return;
                                                                                }
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled16;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer6 = customSetting3.keybindAnimationTimer;
                                                                                    if (enabled13) {
                                                                                        animationTimer = animationTimer6;
                                                                                        enabled16 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer6;
                                                                                        enabled16 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled16 ? 1.0f : 0.0f), 2.0f);
                                                                                    customSetting3.animationTimer.interpolate((float)(customSetting3.isActive() ? 1 : 0), 2.0f);
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - customSetting3.keybindAnimationTimer.getOutput() / 2.5f))));
                                                                                    customFontRenderer4.resolveIndex8(customSetting3.isActive() ? "Press a Key" : "Keybind", amountF19 + 6.0f, amountF18 + amountF29 / 2.0f - (float)customFontRenderer4.getHeight() / 2.0f + 0.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    String keyName = Keyboard.getKeyName((int)module2.keyBind);
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + amountF17 - 6.0f - FontManager.customFontRenderer36.getStringWidth(keyName) - 2.0f - 1.0f), (float)(amountF18 + amountF29 / 2.0f - (float)FontManager.customFontRenderer36.getHeight() / 2.0f - 2.0f - 1.0f), (float)(FontManager.customFontRenderer36.getStringWidth(keyName) + 4.0f + 2.0f), (float)(FontManager.customFontRenderer36.getHeight() + 4 + 2), (int)Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2 * output * customSetting3.animationTimer.getOutput())));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + amountF17 - 6.0f - FontManager.customFontRenderer36.getStringWidth(keyName) - 2.0f), (float)(amountF18 + amountF29 / 2.0f - (float)FontManager.customFontRenderer36.getHeight() / 2.0f - 2.0f), (float)(FontManager.customFontRenderer36.getStringWidth(keyName) + 4.0f), (float)(FontManager.customFontRenderer36.getHeight() + 4), (int)Render2DUtil.transformIndex3((int)Render2DUtil.transformIndex4((int)value18, (int)rgbColor, (float)(customSetting3.animationTimer.getOutput() / 3.0f)), (float)(amountF16 * output2 * output)));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    FontManager.customFontRenderer36.resolveIndex8(keyName, amountF19 + amountF17 - 6.0f - FontManager.customFontRenderer36.getStringWidth(keyName), amountF18 + amountF29 / 2.0f - (float)FontManager.customFontRenderer36.getHeight() / 2.0f + 0.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                }
                                                                            }
                                                                            if (setting instanceof ActionSetting) {
                                                                                ActionSetting actionSetting = (ActionSetting)setting;
                                                                                amountF29 = 21;
                                                                                amountF27 += amountF6;
                                                                                enabled13 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled13 && setting.isActive3()) {
                                                                                    actionSetting.updateState();
                                                                                    return;
                                                                                }
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled17;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer7 = actionSetting.animationTimer;
                                                                                    if (enabled13) {
                                                                                        animationTimer = animationTimer7;
                                                                                        enabled17 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer7;
                                                                                        enabled17 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled17 ? 1.0f : 0.0f), 2.0f);
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - actionSetting.animationTimer.getOutput() / 2.5f))));
                                                                                    customFontRenderer4.resolveIndex8(setting.getMode(), amountF19 + amountF17 / 2.0f - customFontRenderer4.getStringWidth(setting.getMode()) / 2.0f - 0.5f, amountF18 + 7.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                }
                                                                            }
                                                                            if (setting instanceof ColorSetting) {
                                                                                ColorSetting colorSetting = (ColorSetting)setting;
                                                                                amountF29 = (float)21 + (amountF17 - 42.0f + 9.0f + 8.0f) * colorSetting.animationTimer2.getOutput();
                                                                                amountF27 += amountF6;
                                                                                enabled13 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                boolean enabled18 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)24.0f, (int)offsetPx, (int)value);
                                                                                boolean enabled19 = GuiModernClickGui.checkFloat2((float)(amountF19 + amountF17 - 4.0f - 16.0f), (float)(amountF18 + 4.0f), (float)16.0f, (float)16.0f, (int)offsetPx, (int)value);
                                                                                output3 = amountF17 - 42.0f;
                                                                                amountF41 = output3 - 12.0f;
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled20;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer8 = colorSetting.animationTimer;
                                                                                    if (enabled13) {
                                                                                        animationTimer = animationTimer8;
                                                                                        enabled20 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer8;
                                                                                        enabled20 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled20 ? 1.0f : 0.0f), 2.0f);
                                                                                    colorSetting.animationTimer2.interpolate((float)(colorSetting.active3 ? 1 : 0), 2.0f);
                                                                                }
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && enabled18 && setting.isActive3()) {
                                                                                    colorSetting.active3 = !colorSetting.active3;
                                                                                    return;
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    float minVal2;
                                                                                    value40 = Render2DUtil.transformIndex3((int)0, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()));
                                                                                    value39 = Render2DUtil.transformIndex3((int)-16777216, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()));
                                                                                    value38 = Render2DUtil.transformIndex3((int)0xFFFFFF, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()));
                                                                                    value28 = Render2DUtil.transformIndex3((int)-1, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - colorSetting.animationTimer.getOutput() / 2.5f))));
                                                                                    customFontRenderer4.resolveIndex8(setting.getMode(), amountF19 + 6.0f, amountF18 + 7.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GlStateManager.disableAlpha();
                                                                                    float amountF44 = 13;
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + amountF17 - 4.0f - amountF44), (float)(amountF18 + 4.0f), (float)amountF44, (float)amountF44, (int)Render2DUtil.transformIndex3((int)colorSetting.getColor(), (float)(amountF16 * output2 * output)));
                                                                                    
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + 21.0f), (float)(amountF18 + 4.0f + 25.0f), (float)output3, (float)output3, (int)Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), 1.0f, 1.0f), (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput())));
                                                                                    this.processDouble8(amountF19 + 21.0f, amountF18 + 4.0f + 25.0f, amountF19 + 21.0f + output3, amountF18 + 4.0f + 25.0f + output3, value28, value38, value28, value38);
                                                                                    this.processDouble8(amountF19 + 21.0f, amountF18 + 4.0f + 25.0f, amountF19 + 21.0f + output3, amountF18 + 4.0f + 25.0f + output3, value40, value40, value39, value39);
                                                                                    float factor = colorSetting.getFactor();
                                                                                    this.processDouble8(amountF19 + 21.0f + output3, amountF18 + 4.0f + 25.0f + 6.0f, amountF19 + 21.0f + output3 + 6.0f, amountF18 + 4.0f + 25.0f + output3 - 6.0f, value28, value28, value39, value39);
                                                                                    GlStateManager.disableAlpha();
                                                                                    Render2DUtil.renderString2((String)"clickgui/component/right_shadow.png", (float)(amountF19 + 21.0f + output3), (float)(amountF18 + 4.0f + 25.0f + 6.0f), (float)3.5f, (float)amountF41, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                                                                    
                                                                                    Render2DUtil.renderString3((String)"clickgui/component/color_arrow.png", (float)(amountF19 + 21.0f + output3 + 6.0f), (float)(amountF18 + 4.0f + 25.0f + 6.0f - 1.5f + (1.0f - factor) * (amountF41 - 0.5f)), (float)0.0f, (float)0.0f, (float)3.0f, (float)3.5f, (float)6.0f, (float)3.5f, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                                                                    factor4 = colorSetting.getFactor4();
                                                                                    
                                                                                    Render2DUtil.renderString2((String)"clickgui/component/hue_bar.png", (float)(amountF19 + 21.0f - 6.0f), (float)(amountF18 + 4.0f + 25.0f + 6.0f), (float)6.0f, (float)amountF41, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                                                                    GlStateManager.disableAlpha();
                                                                                    
                                                                                    Render2DUtil.renderString2((String)"clickgui/component/left_shadow.png", (float)(amountF19 + 21.0f - 3.5f), (float)(amountF18 + 4.0f + 25.0f + 6.0f), (float)3.5f, (float)amountF41, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                                                                    
                                                                                    Render2DUtil.renderString3((String)"clickgui/component/color_arrow.png", (float)(amountF19 + 21.0f - 6.0f - 3.0f), (float)(amountF18 + 4.0f + 25.0f + 6.0f - 1.5f + (1.0f - factor4) * (amountF41 - 0.5f)), (float)3.0f, (float)0.0f, (float)3.0f, (float)3.5f, (float)6.0f, (float)3.5f, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                                                                    boolean enabled21 = GuiModernClickGui.checkFloat2((float)(amountF19 + 21.0f), (float)(amountF18 + 4.0f + 25.0f), (float)output3, (float)output3, (int)offsetPx, (int)value);
                                                                                    enabled3 = GuiModernClickGui.checkFloat2((float)(amountF19 + 21.0f - 6.0f), (float)(amountF18 + 4.0f + 25.0f + 6.0f), (float)6.0f, (float)amountF41, (int)offsetPx, (int)value);
                                                                                    expanded = GuiModernClickGui.checkFloat2((float)(amountF19 + 21.0f + output3), (float)(amountF18 + 4.0f + 25.0f + 6.0f), (float)6.0f, (float)amountF41, (int)offsetPx, (int)value);
                                                                                    if (enabled21 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && setting.isActive3()) {
                                                                                        colorSetting.active2 = true;
                                                                                        return;
                                                                                    }
                                                                                    if (enabled3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && setting.isActive3()) {
                                                                                        colorSetting.active = true;
                                                                                        return;
                                                                                    }
                                                                                    if (expanded && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && setting.isActive3()) {
                                                                                        colorSetting.active4 = true;
                                                                                        return;
                                                                                    }
                                                                                    if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE && value2 == 0) {
                                                                                        colorSetting.active2 = false;
                                                                                        colorSetting.active = false;
                                                                                        colorSetting.active4 = false;
                                                                                    }
                                                                                    if (colorSetting.active2) {
                                                                                        minVal2 = Math.min(Math.max(1.0f - ((float)value - (amountF18 + 4.0f + 25.0f)) / output3, 0.0f), 1.0f);
                                                                                        float minVal3 = Math.min(Math.max(((float)offsetPx - (amountF19 + 21.0f)) / output3, 0.0f), 1.0f);
                                                                                        colorSetting.setCount(Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), minVal3, minVal2), (float)colorSetting.getFactor()));
                                                                                        colorSetting.setFactor2(minVal2);
                                                                                        colorSetting.setFactor3(minVal3);
                                                                                    }
                                                                                    if (colorSetting.active) {
                                                                                        minVal2 = Math.min(Math.max(1.0f - ((float)value - (amountF18 + 4.0f + 25.0f + 6.0f)) / amountF41, 0.0f), 1.0f);
                                                                                        colorSetting.setFactor4(minVal2);
                                                                                        colorSetting.setCount(Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), colorSetting.getFactor3(), colorSetting.getFactor2()), (float)colorSetting.getFactor()));
                                                                                    }
                                                                                    if (colorSetting.active4) {
                                                                                        minVal2 = Math.min(Math.max(1.0f - ((float)value - (amountF18 + 4.0f + 25.0f + 6.0f)) / amountF41, 0.0f), 1.0f);
                                                                                        colorSetting.setFactor(minVal2);
                                                                                        colorSetting.setCount(Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), colorSetting.getFactor3(), colorSetting.getFactor2()), (float)colorSetting.getFactor()));
                                                                                    }
                                                                                    Render2DUtil.renderString2((String)"clickgui/component/color_selector.png", (float)(amountF19 + 21.0f + colorSetting.getFactor3() * output3 - 3.0f), (float)(amountF18 + 4.0f + 25.0f + (1.0f - colorSetting.getFactor2()) * output3 - 3.0f), (float)6.0f, (float)6.0f, (float)(amountF16 * output2 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                                                                }
                                                                            }
                                                                            if (setting instanceof ModeSetting) {
                                                                                ModeSetting modeSetting = (ModeSetting)setting;
                                                                                amountF29 = (float)21 + (float)(8 + modeSetting.getModes().length * 16) * modeSetting.animationTimer.getOutput();
                                                                                amountF27 += amountF6;
                                                                                float amountF45 = 25;
                                                                                boolean enabled22 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                boolean enabled23 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)24.0f, (int)offsetPx, (int)value);
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled24;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer9 = modeSetting.animationTimer2;
                                                                                    if (enabled22) {
                                                                                        animationTimer = animationTimer9;
                                                                                        enabled24 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer9;
                                                                                        enabled24 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled24 ? 1.0f : 0.0f), 2.0f);
                                                                                    modeSetting.animationTimer.interpolate((float)(modeSetting.active ? 1 : 0), 2.0f);
                                                                                }
                                                                                boolean enabled25 = this.checkCustomFontRenderer(customFontRenderer5, modeSetting.getMode(), amountF19 + amountF17 - 19.5f - customFontRenderer5.getStringWidth(modeSetting.getMode()), amountF18 + 8.5f, offsetPx, value);
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && enabled23 && setting.isActive3()) {
                                                                                    if (value2 == 0) {
                                                                                        modeSetting.cycle();
                                                                                        return;
                                                                                    }
                                                                                    if (value2 == 1) {
                                                                                        modeSetting.active = !modeSetting.active;
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - modeSetting.animationTimer2.getOutput() / 2.5f))));
                                                                                    customFontRenderer4.resolveIndex8(modeSetting.getNameText(), amountF19 + 6.0f, amountF18 + 8.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    float amountF46 = amountF18 + 8.5f;
                                                                                    float amountF47 = amountF19 + amountF17 - 19.5f - customFontRenderer5.getStringWidth(modeSetting.getMode());
                                                                                    String mode = modeSetting.getMode();
                                                                                    CustomFontRenderer customFontRenderer6 = customFontRenderer5;
                                                                                    customFontRenderer6.resolveIndex8(mode, amountF47, amountF46 - 1.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    if (!module2.getSettings().isEmpty()) {
                                                                                        GlStateManager.pushMatrix();
                                                                                        float amountF48 = amountF18 + 10.0f + 2.25f;
                                                                                        float amountF49 = amountF19 + amountF17 - 6.0f - 7.0f + 3.5f;
                                                                                        float amountF50 = modeSetting.animationTimer.getOutput() * 180.0f;
                                                                                        Render2DUtil.a_((float)amountF50, (float)amountF49, (float)(amountF48 - 1.0f));
                                                                                        
                                                                                        float amountF51 = amountF18 + 10.0f;
                                                                                        float amountF52 = amountF19 + amountF17 - 6.0f - 7.0f;
                                                                                        String str3 = "clickgui/component/expand_mode.png";
                                                                                        Render2DUtil.renderString3((String)str3, (float)amountF52, (float)(amountF51 - 1.0f), (float)0.0f, (float)0.0f, (float)7.0f, (float)4.3f, (float)7.0f, (float)4.5f, (float)(output * output2 + 1.0E-4f), (boolean[])new boolean[]{true});
                                                                                        GlStateManager.popMatrix();
                                                                                        int value41 = 0;
                                                                                        if (modeSetting.active || modeSetting.animationTimer.getOutput() >= 1.0E-6f) {
                                                                                            String[] stringArray = modeSetting.getModes();
                                                                                            value38 = stringArray.length;
                                                                                            value39 = 0;
                                                                                            while (value39 < value38) {
                                                                                                String str4 = stringArray[value39];
                                                                                                GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                                customFontRenderer5.resolveIndex8(str4, amountF19 + 6.0f + 18.0f, amountF18 + amountF45 + 2.0f + (float)(16 * value41), Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2 * modeSetting.animationTimer.getOutput())));
                                                                                                boolean enabled26 = GuiModernClickGui.checkFloat2((float)(amountF19 + 6.0f), (float)(amountF18 + amountF45 + (float)(16 * value41)), (float)amountF17, (float)12.0f, (int)offsetPx, (int)value);
                                                                                                boolean enabled27 = modeSetting.getMode().equals(str4);
                                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                                    boolean enabled28;
                                                                                                    AnimationTimer animationTimer;
                                                                                                    AnimationTimer animationTimer10 = (AnimationTimer)modeSetting.lookupMap.get(str4);
                                                                                                    if (enabled27) {
                                                                                                        animationTimer = animationTimer10;
                                                                                                        enabled28 = true;
                                                                                                    } else {
                                                                                                        animationTimer = animationTimer10;
                                                                                                        enabled28 = false;
                                                                                                    }
                                                                                                    animationTimer.interpolate((enabled28 ? 1.0f : 0.0f), 1.5f);
                                                                                                }
                                                                                                if (module2.active11 && modeSetting.active && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled26 && setting.isActive3()) {
                                                                                                    modeSetting.canAcceptString(str4);
                                                                                                    return;
                                                                                                }
                                                                                                KillAuraChestESP.renderIndex((int)Render2DUtil.transformIndex3((int)value22, (float)(amountF16 * output2 * modeSetting.animationTimer.getOutput())));
                                                                                                
                                                                                                Render2DUtil.renderString((String)"clickgui/component/mode_selector.png", (float)(amountF19 + 6.0f), (float)(amountF18 + amountF45 + (float)(16 * value41)), (float)8.0f, (float)0.0f, (float)12.0f, (float)12.0f, (float)20.0f, (float)12.0f, (boolean[])new boolean[]{true});
                                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && ((AnimationTimer)modeSetting.lookupMap.get(str4)).getOutput() > 0.001f) {
                                                                                                    GlStateManager.pushMatrix();
                                                                                                    GuiModernClickGui.processFloat4((float)(amountF19 + 6.0f + 2.0f + 4.0f), (float)(amountF18 + amountF45 + 2.0f + (float)(16 * value41) + 4.0f), (float)((AnimationTimer)modeSetting.lookupMap.get(str4)).getOutput());
                                                                                                    
                                                                                                    Render2DUtil.renderString((String)"clickgui/component/mode_selector.png", (float)(amountF19 + 6.0f + 2.0f), (float)(amountF18 + amountF45 + 2.0f + (float)(16 * value41)), (float)0.0f, (float)2.0f, (float)8.0f, (float)8.0f, (float)20.0f, (float)12.0f, (boolean[])new boolean[]{true});
                                                                                                    GlStateManager.popMatrix();
                                                                                                }
                                                                                                ++value41;
                                                                                                ++value39;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (setting instanceof MultiBooleanSetting) {
                                                                                MultiBooleanSetting multiBooleanSetting = (MultiBooleanSetting)setting;
                                                                                amountF29 = (float)21 + (float)(8 + multiBooleanSetting.getLookupMap2().size() * 16) * multiBooleanSetting.animationTimer2.getOutput();
                                                                                amountF27 += amountF6;
                                                                                float amountF53 = 25;
                                                                                boolean enabled29 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                boolean enabled30 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)24.0f, (int)offsetPx, (int)value);
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled31;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer11 = multiBooleanSetting.animationTimer;
                                                                                    if (enabled29) {
                                                                                        animationTimer = animationTimer11;
                                                                                        enabled31 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer11;
                                                                                        enabled31 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled31 ? 1.0f : 0.0f), 2.0f);
                                                                                    multiBooleanSetting.animationTimer2.interpolate((float)(multiBooleanSetting.active ? 1 : 0), 2.0f);
                                                                                }
                                                                                boolean enabled32 = this.checkCustomFontRenderer(customFontRenderer5, multiBooleanSetting.getMode(), amountF19 + amountF17 - 19.5f - customFontRenderer5.getStringWidth(multiBooleanSetting.getMode()), amountF18 + 8.5f, offsetPx, value);
                                                                                if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && enabled30 && setting.isActive3() && (value2 == 1 || value2 == 0)) {
                                                                                    multiBooleanSetting.active = !multiBooleanSetting.active;
                                                                                    return;
                                                                                }
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - multiBooleanSetting.animationTimer.getOutput() / 2.5f))));
                                                                                    customFontRenderer4.resolveIndex8(multiBooleanSetting.getNameText(), amountF19 + 6.0f, amountF18 + 8.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    String str5 = String.valueOf(multiBooleanSetting.getKey().size()) + " enabled";
                                                                                    float amountF54 = amountF18 + 8.5f;
                                                                                    float amountF55 = amountF19 + amountF17 - 19.5f - customFontRenderer5.getStringWidth(str5);
                                                                                    String str6 = str5;
                                                                                    CustomFontRenderer customFontRenderer7 = customFontRenderer5;
                                                                                    customFontRenderer7.resolveIndex8(str6, amountF55, amountF54 - 1.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    if (!module2.getSettings().isEmpty()) {
                                                                                        GlStateManager.pushMatrix();
                                                                                        float amountF56 = amountF18 + 10.0f + 2.25f;
                                                                                        float amountF57 = amountF19 + amountF17 - 6.0f - 7.0f + 3.5f;
                                                                                        float amountF58 = multiBooleanSetting.animationTimer2.getOutput() * 180.0f;
                                                                                        Render2DUtil.a_((float)amountF58, (float)amountF57, (float)(amountF56 - 1.0f));
                                                                                        
                                                                                        float amountF59 = amountF18 + 10.0f;
                                                                                        float amountF60 = amountF19 + amountF17 - 6.0f - 7.0f;
                                                                                        String str7 = "clickgui/component/expand_mode.png";
                                                                                        Render2DUtil.renderString3((String)str7, (float)amountF60, (float)(amountF59 - 1.0f), (float)0.0f, (float)0.0f, (float)7.0f, (float)4.3f, (float)7.0f, (float)4.5f, (float)(output * output2 + 1.0E-4f), (boolean[])new boolean[]{true});
                                                                                        GlStateManager.popMatrix();
                                                                                        value40 = 0;
                                                                                        if (multiBooleanSetting.active || multiBooleanSetting.animationTimer2.getOutput() >= 1.0E-6f) {
                                                                                            for (String str8 : multiBooleanSetting.entries) {
                                                                                                value28 = ((Boolean)multiBooleanSetting.getLookupMap2().get(str8)).booleanValue() ? 1 : 0;
                                                                                                AnimationTimer animationTimer = (AnimationTimer)multiBooleanSetting.lookupMap.get(str8);
                                                                                                GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                                customFontRenderer5.resolveIndex8(str8, amountF19 + 6.0f + 18.0f, amountF18 + amountF53 + 2.0f + (float)(16 * value40), Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2 * multiBooleanSetting.animationTimer2.getOutput())));
                                                                                                boolean enabled33 = GuiModernClickGui.checkFloat2((float)(amountF19 + 6.0f), (float)(amountF18 + amountF53 + (float)(16 * value40)), (float)amountF17, (float)12.0f, (int)offsetPx, (int)value);
                                                                                                int value42 = value28;
                                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                                    animationTimer.interpolate((float)(value42 != 0 ? 1 : 0), 1.5f);
                                                                                                }
                                                                                                if (module2.active11 && multiBooleanSetting.active && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled33 && setting.isActive3()) {
                                                                                                    multiBooleanSetting.canAcceptString2(str8);
                                                                                                    return;
                                                                                                }
                                                                                                KillAuraChestESP.renderIndex((int)Render2DUtil.transformIndex3((int)value22, (float)(amountF16 * output2 * multiBooleanSetting.animationTimer2.getOutput())));
                                                                                                
                                                                                                Render2DUtil.renderString((String)"clickgui/component/mode_selector.png", (float)(amountF19 + 6.0f), (float)(amountF18 + amountF53 + (float)(16 * value40)), (float)8.0f, (float)0.0f, (float)12.0f, (float)12.0f, (float)20.0f, (float)12.0f, (boolean[])new boolean[]{true});
                                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && animationTimer.getOutput() > 0.001f) {
                                                                                                    GlStateManager.pushMatrix();
                                                                                                    GuiModernClickGui.processFloat4((float)(amountF19 + 6.0f + 2.0f + 4.0f), (float)(amountF18 + amountF53 + 2.0f + (float)(16 * value40) + 4.0f), (float)animationTimer.getOutput());
                                                                                                    
                                                                                                    Render2DUtil.renderString((String)"clickgui/component/mode_selector.png", (float)(amountF19 + 6.0f + 2.0f), (float)(amountF18 + amountF53 + 2.0f + (float)(16 * value40)), (float)0.0f, (float)2.0f, (float)8.0f, (float)8.0f, (float)20.0f, (float)12.0f, (boolean[])new boolean[]{true});
                                                                                                    GlStateManager.popMatrix();
                                                                                                }
                                                                                                ++value40;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (setting instanceof NumberSetting) {
                                                                                NumberSetting numberSetting = (NumberSetting)setting;
                                                                                amountF29 = 36.0f;
                                                                                amountF27 += amountF6;
                                                                                boolean enabled34 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                    boolean enabled35;
                                                                                    AnimationTimer animationTimer;
                                                                                    AnimationTimer animationTimer12 = numberSetting.animationTimer;
                                                                                    if (enabled34) {
                                                                                        animationTimer = animationTimer12;
                                                                                        enabled35 = true;
                                                                                    } else {
                                                                                        animationTimer = animationTimer12;
                                                                                        enabled35 = false;
                                                                                    }
                                                                                    animationTimer.interpolate((enabled35 ? 1.0f : 0.0f), 2.0f);
                                                                                    numberSetting.animationTimer3.interpolate((float)numberSetting.getValue(), 1.5f);
                                                                                }
                                                                                float renderPos2 = amountF17 - 24.0f;
                                                                                float amountF61 = (float)(((double)numberSetting.animationTimer3.getOutput() - numberSetting.getMin()) / (numberSetting.getMax() - numberSetting.getMin()));
                                                                                double amountD2 = 1.0 / numberSetting.getIncrement();
                                                                                String str9 = String.valueOf(numberSetting.getIncrement() >= 1.0 ? String.valueOf((int)numberSetting.getValue()) : String.valueOf(numberSetting.getValue())) + (numberSetting.nameText2 != null ? numberSetting.nameText2 : "");
                                                                                float amountF62 = amountF19 + 12.0f + (renderPos2 - 4.0f) * amountF61;
                                                                                boolean enabled36 = GuiModernClickGui.checkFloat2((float)amountF62, (float)(amountF18 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)offsetPx, (int)value);
                                                                                if (amountF18 + amountF29 + amountF6 >= amountF25 + amountF14 && amountF18 <= amountF25 + amountF14 + minVal) {
                                                                                    boolean condition5;
                                                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6 * 2.0f), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - numberSetting.animationTimer.getOutput() / 2.5f))));
                                                                                    customFontRenderer5.resolveIndex8(setting.getMode(), amountF19 + 6.0f, amountF18 + 6.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    if (module2.active11 && (enabled36 || enabled34)) {
                                                                                        enabled = true;
                                                                                        hasMode = true;
                                                                                    }
                                                                                    if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && (enabled36 || enabled34) && setting.isActive3()) {
                                                                                        this.offsetPx = offsetPx;
                                                                                        this.value = numberSetting.getValue();
                                                                                        this.renderPos2 = amountF19 + 12.0f;
                                                                                        this.renderPos = renderPos2;
                                                                                        this.setting = setting;
                                                                                        return;
                                                                                    }
                                                                                    if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.TYPE && (enabled36 || enabled34) && (value3 == 208 || value3 == 200 || value3 == 203 || value3 == 205)) {
                                                                                        int value43 = value28 = value3 != 200 && value3 != 205 ? 0 : 1;
                                                                                        if (value28 != 0) {
                                                                                            numberSetting.updateState2();
                                                                                        } else {
                                                                                            numberSetting.updateState();
                                                                                        }
                                                                                    }
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + 12.0f), (float)(amountF18 + 21.0f), (float)renderPos2, (float)4.0f, (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)(amountF19 + 12.0f), (float)(amountF18 + 21.0f), (float)(amountF62 - amountF19 - 12.0f), (float)4.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(0.5f * amountF16 * output2)));
                                                                                    value28 = Render2DUtil.transformIndex3((int)value8, (float)(amountF16 * output2 * (1.0f - numberSetting.animationTimer2.getOutput())));
                                                                                    int value44 = Render2DUtil.transformIndex3((int)value8, (float)(amountF16 * output2 * numberSetting.animationTimer2.getOutput()));
                                                                                    boolean enabled37 = condition5 = amountF19 + 12.0f + renderPos2 - amountF62 - renderPos2 / 2.0f < 0.0f;
                                                                                    if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                        boolean enabled38;
                                                                                        AnimationTimer animationTimer;
                                                                                        AnimationTimer animationTimer13 = numberSetting.animationTimer2;
                                                                                        if (condition5) {
                                                                                            animationTimer = animationTimer13;
                                                                                            enabled38 = true;
                                                                                        } else {
                                                                                            animationTimer = animationTimer13;
                                                                                            enabled38 = false;
                                                                                        }
                                                                                        animationTimer.interpolate((enabled38 ? 1.0f : 0.0f), 1.3f);
                                                                                    }
                                                                                    GuiModernClickGui.processDouble9((double)Math.min(amountF62 + 4.0f, amountF19 + 12.0f + renderPos2), (double)(amountF18 + 21.0f), (double)Math.min(amountF62 + 4.0f + 3.5f + FontManager.customFontRenderer36.getStringWidth(str9), amountF19 + 12.0f + renderPos2), (double)(amountF18 + 21.0f + 4.0f), (int)value28);
                                                                                    this.processDouble8(Math.min(amountF62 + 7.5f + FontManager.customFontRenderer36.getStringWidth(str9), amountF19 + 12.0f + renderPos2), amountF18 + 21.0f, Math.min(amountF62 + 4.0f + 14.0f + FontManager.customFontRenderer36.getStringWidth(str9), amountF19 + 12.0f + renderPos2), amountF18 + 21.0f - 6.0f + 10.0f, value28, value35, value28, value35);
                                                                                    GuiModernClickGui.processDouble9((double)Math.max(amountF62, amountF19 + 12.0f), (double)(amountF18 + 21.0f), (double)Math.max(amountF62 - 3.5f - FontManager.customFontRenderer36.getStringWidth(str9), amountF19 + 12.0f), (double)(amountF18 + 21.0f + 4.0f), (int)value44);
                                                                                    this.processDouble8(Math.max(amountF62 - 14.0f - FontManager.customFontRenderer36.getStringWidth(str9), amountF19 + 12.0f), amountF18 + 21.0f, Math.max(amountF62 - 7.5f + 4.0f - FontManager.customFontRenderer36.getStringWidth(str9), amountF19 + 12.0f), amountF18 + 21.0f - 6.0f + 10.0f, value35, value44, value35, value44);
                                                                                    factor4 = amountF62 + 7.5f + (-11.0f - FontManager.customFontRenderer36.getStringWidth(str9)) * numberSetting.animationTimer2.getOutput();
                                                                                    FontManager.customFontRenderer36.resolveIndex8(str9, factor4, amountF18 + 21.0f - 3.0f + 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                                                                    GuiModernClickGui.processFloat6((float)amountF62, (float)(amountF18 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(amountF16 * output2)));
                                                                                }
                                                                            }
                                                                            if (!(setting instanceof ClampedNumberSetting)) break block341;
                                                                            clampedNumberSetting = (ClampedNumberSetting)setting;
                                                                            amountF29 = 36.0f;
                                                                            amountF27 += amountF6;
                                                                            enabled12 = GuiModernClickGui.checkFloat2((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)offsetPx, (int)value);
                                                                            float amountF63 = Math.max(FontManager.customFontRenderer36.getStringWidth(String.valueOf(clampedNumberSetting.getCoordVal4())), FontManager.customFontRenderer36.getStringWidth(String.valueOf(clampedNumberSetting.getCoordVal2()))) / 2.0f;
                                                                            boolean condition6 = clampedNumberSetting.active2 || clampedNumberSetting.active;
                                                                            boolean active = clampedNumberSetting.active;
                                                                            if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                                                boolean enabled39;
                                                                                AnimationTimer animationTimer;
                                                                                float amountF64;
                                                                                AnimationTimer animationTimer14;
                                                                                float amountF65;
                                                                                AnimationTimer animationTimer15;
                                                                                AnimationTimer animationTimer16 = clampedNumberSetting.animationTimer5;
                                                                                if (condition6) {
                                                                                    animationTimer15 = animationTimer16;
                                                                                    amountF65 = amountF63;
                                                                                } else {
                                                                                    animationTimer15 = animationTimer16;
                                                                                    amountF65 = 0.0f;
                                                                                }
                                                                                animationTimer15.interpolate(amountF65, 1.5f);
                                                                                AnimationTimer animationTimer17 = clampedNumberSetting.animationTimer7;
                                                                                if (active) {
                                                                                    animationTimer14 = animationTimer17;
                                                                                    amountF64 = 0.0f;
                                                                                } else {
                                                                                    animationTimer14 = animationTimer17;
                                                                                    amountF64 = clampedNumberSetting.animationTimer5.targetValue;
                                                                                }
                                                                                animationTimer14.interpolate(amountF64, 1.5f);
                                                                                AnimationTimer animationTimer18 = clampedNumberSetting.animationTimer2;
                                                                                if (enabled12) {
                                                                                    animationTimer = animationTimer18;
                                                                                    enabled39 = true;
                                                                                } else {
                                                                                    animationTimer = animationTimer18;
                                                                                    enabled39 = false;
                                                                                }
                                                                                animationTimer.interpolate((enabled39 ? 1.0f : 0.0f), 2.0f);
                                                                                clampedNumberSetting.animationTimer3.interpolate((float)clampedNumberSetting.getMinValue(), 1.5f);
                                                                                clampedNumberSetting.animationTimer.interpolate((float)clampedNumberSetting.getMaxValue(), 1.5f);
                                                                            }
                                                                            renderPos = amountF17 - 24.0f - clampedNumberSetting.animationTimer5.getOutput();
                                                                            amountF40 = (float)(((double)clampedNumberSetting.animationTimer3.getOutput() - clampedNumberSetting.getCoordVal2()) / (clampedNumberSetting.getCoordVal4() - clampedNumberSetting.getCoordVal2()));
                                                                            amountF39 = (float)(((double)clampedNumberSetting.animationTimer.getOutput() - clampedNumberSetting.getCoordVal2()) / (clampedNumberSetting.getCoordVal4() - clampedNumberSetting.getCoordVal2()));
                                                                            double amountD3 = 1.0 / clampedNumberSetting.getCoordVal5();
                                                                            condition4 = renderPos - (FontManager.customFontRenderer36.getStringWidth(String.valueOf(clampedNumberSetting.getCoordVal5() >= 1.0 ? String.valueOf((int)clampedNumberSetting.getMinValue()) : String.valueOf(clampedNumberSetting.getMinValue())) + (clampedNumberSetting.nameText2 != null ? clampedNumberSetting.nameText2 : "")) + FontManager.customFontRenderer36.getStringWidth(String.valueOf(clampedNumberSetting.getCoordVal5() >= 1.0 ? String.valueOf((int)clampedNumberSetting.getMaxValue()) : String.valueOf(clampedNumberSetting.getMaxValue())) + (clampedNumberSetting.nameText2 != null ? clampedNumberSetting.nameText2 : ""))) - 50.0f < 0.0f;
                                                                            stringBuilder6 = new StringBuilder(String.valueOf(clampedNumberSetting.getCoordVal5() >= 1.0 ? String.valueOf((int)clampedNumberSetting.getMinValue()) : String.valueOf(clampedNumberSetting.getMinValue())));
                                                                            if (condition4) break block342;
                                                                            stringBuilder5 = stringBuilder6;
                                                                            if (clampedNumberSetting.nameText2 == null) break block343;
                                                                            nameText3 = clampedNumberSetting.nameText2;
                                                                            break block344;
                                                                        }
                                                                        stringBuilder5 = stringBuilder6;
                                                                    }
                                                                    nameText3 = "";
                                                                }
                                                                toString2 = stringBuilder5.append(nameText3).toString();
                                                                stringBuilder4 = new StringBuilder(String.valueOf(clampedNumberSetting.getCoordVal5() >= 1.0 ? String.valueOf((int)clampedNumberSetting.getMaxValue()) : String.valueOf(clampedNumberSetting.getMaxValue())));
                                                                if (condition4) break block345;
                                                                stringBuilder3 = stringBuilder4;
                                                                if (clampedNumberSetting.nameText2 == null) break block346;
                                                                nameText2 = clampedNumberSetting.nameText2;
                                                                break block347;
                                                            }
                                                            stringBuilder3 = stringBuilder4;
                                                        }
                                                        nameText2 = "";
                                                    }
                                                    toString = stringBuilder3.append(nameText2).toString();
                                                    amountF38 = amountF19 + 12.0f + (renderPos - 8.0f) * amountF40 + clampedNumberSetting.animationTimer7.getOutput();
                                                    amountF37 = amountF19 + 12.0f + 4.0f + (renderPos - 8.0f) * amountF39 + clampedNumberSetting.animationTimer7.getOutput();
                                                    expanded = GuiModernClickGui.checkFloat2((float)amountF38, (float)(amountF18 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)offsetPx, (int)value);
                                                    expanded2 = GuiModernClickGui.checkFloat2((float)amountF37, (float)(amountF18 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)offsetPx, (int)value);
                                                    if (!(amountF18 + amountF29 + amountF6 >= amountF25 + amountF14) || !(amountF18 <= amountF25 + amountF14 + minVal)) break block341;
                                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                    GuiModernClickGui.processFloat6((float)amountF8, (float)(amountF18 - amountF6), (float)value14, (float)(amountF29 + amountF6 * 2.0f), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                                    GuiModernClickGui.processFloat6((float)amountF19, (float)amountF18, (float)amountF17, (float)amountF29, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF16 * output2 * (1.0f - clampedNumberSetting.animationTimer2.getOutput() / 2.5f))));
                                                    stringBuilder2 = new StringBuilder(String.valueOf(setting.getMode()));
                                                    if (!condition4) break block348;
                                                    stringBuilder = stringBuilder2;
                                                    if (clampedNumberSetting.nameText2 == null) break block349;
                                                    str2 = " (" + clampedNumberSetting.nameText2 + ")";
                                                    break block350;
                                                }
                                                stringBuilder = stringBuilder2;
                                            }
                                            str2 = "";
                                        }
                                        String toString3 = stringBuilder.append(str2).toString();
                                        customFontRenderer5.resolveIndex8(toString3, amountF19 + 6.0f, amountF18 + 6.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                        if (module2.active11 && (expanded || expanded2 || enabled12)) {
                                            enabled = true;
                                            hasMode = true;
                                        }
                                        if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && (expanded || expanded2) && setting.isActive3()) {
                                            this.offsetPx = offsetPx;
                                            this.expanded = expanded2;
                                            this.value = this.expanded ? clampedNumberSetting.getMaxValue() : clampedNumberSetting.getMinValue();
                                            this.renderPos2 = amountF19 + 12.0f;
                                            this.renderPos = renderPos;
                                            this.setting = setting;
                                            return;
                                        }
                                        if (module2.active11 && inner2 == GuiRender2DUtilScreen$StateType.TYPE && (expanded || expanded2) && (value3 == 208 || value3 == 200 || value3 == 203 || value3 == 205)) {
                                            int value45 = value27 = value3 != 200 && value3 != 205 ? 0 : 1;
                                            if (expanded) {
                                                if (value27 != 0) {
                                                    clampedNumberSetting.updateState3();
                                                } else {
                                                    clampedNumberSetting.updateState4();
                                                }
                                            } else if (value27 != 0) {
                                                clampedNumberSetting.updateState();
                                            } else {
                                                clampedNumberSetting.updateState2();
                                            }
                                        }
                                        GuiModernClickGui.processFloat6((float)(amountF19 + 12.0f + clampedNumberSetting.animationTimer7.getOutput()), (float)(amountF18 + 21.0f), (float)renderPos, (float)4.0f, (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF16 * output2)));
                                        GuiModernClickGui.processDouble9((double)amountF38, (double)(amountF18 + 21.0f), (double)amountF37, (double)(amountF18 + 21.0f + 4.0f), (int)Render2DUtil.transformIndex3((int)value22, (float)(0.5f * amountF16 * output2)));
                                        value27 = Render2DUtil.transformIndex3((int)value8, (float)(amountF16 * output2 * (1.0f - clampedNumberSetting.animationTimer4.getOutput())));
                                        value26 = Render2DUtil.transformIndex3((int)value8, (float)(amountF16 * output2 * clampedNumberSetting.animationTimer4.getOutput()));
                                        value25 = Render2DUtil.transformIndex3((int)value8, (float)(amountF16 * output2 * (1.0f - clampedNumberSetting.animationTimer6.getOutput())));
                                        value24 = Render2DUtil.transformIndex3((int)value8, (float)(amountF16 * output2 * clampedNumberSetting.animationTimer6.getOutput()));
                                        boolean condition7 = amountF19 + 12.0f + renderPos - amountF38 - renderPos / 2.0f < 0.0f;
                                        boolean condition8 = amountF19 + 12.0f + renderPos - amountF37 - renderPos / 2.0f < 0.0f;
                                        textWidth2 = FontManager.customFontRenderer36.getStringWidth(toString2);
                                        textWidth = FontManager.customFontRenderer36.getStringWidth(toString);
                                        float amountF66 = -11.0f - textWidth2;
                                        float amountF67 = amountF38 + 7.5f;
                                        if (condition7) {
                                            amountF36 = amountF67;
                                            amountF35 = amountF66;
                                            enabled11 = true;
                                        } else {
                                            amountF36 = amountF67;
                                            amountF35 = amountF66;
                                            enabled11 = false;
                                        }
                                        float amountF68 = amountF36 + amountF35 * (enabled11 ? 1.0f : 0.0f);
                                        float amountF69 = -11.0f - textWidth;
                                        float amountF70 = amountF37 + 7.5f;
                                        if (condition8) {
                                            amountF34 = amountF70;
                                            amountF33 = amountF69;
                                            enabled10 = true;
                                        } else {
                                            amountF34 = amountF70;
                                            amountF33 = amountF69;
                                            enabled10 = false;
                                        }
                                        float amountF71 = amountF34 + amountF33 * (enabled10 ? 1.0f : 0.0f);
                                        float amountF72 = amountF32 = condition8 ? amountF71 : amountF37;
                                        if (!condition7) {
                                            amountF31 = amountF32;
                                            amountF30 = amountF68 + textWidth2;
                                        } else {
                                            amountF31 = amountF32;
                                            amountF30 = amountF38 + 4.0f;
                                        }
                                        boolean enabled40 = condition3 = amountF31 - amountF30 < 0.0f;
                                        if (condition3) {
                                            condition7 = true;
                                            condition8 = false;
                                        }
                                        if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                            boolean enabled41;
                                            AnimationTimer animationTimer;
                                            boolean enabled42;
                                            AnimationTimer animationTimer19;
                                            AnimationTimer animationTimer20 = clampedNumberSetting.animationTimer4;
                                            if (condition7) {
                                                animationTimer19 = animationTimer20;
                                                enabled42 = true;
                                            } else {
                                                animationTimer19 = animationTimer20;
                                                enabled42 = false;
                                            }
                                            animationTimer19.interpolate((enabled42 ? 1.0f : 0.0f), 1.3f);
                                            AnimationTimer animationTimer21 = clampedNumberSetting.animationTimer6;
                                            if (condition8) {
                                                animationTimer = animationTimer21;
                                                enabled41 = true;
                                            } else {
                                                animationTimer = animationTimer21;
                                                enabled41 = false;
                                            }
                                            animationTimer.interpolate((enabled41 ? 1.0f : 0.0f), 1.3f);
                                        }
                                        GuiModernClickGui.processDouble9((double)Math.min(amountF38 + 4.0f, amountF19 + 12.0f + renderPos), (double)(amountF18 + 21.0f), (double)Math.min(amountF38 + 4.0f + 3.5f + textWidth2, amountF19 + 12.0f + renderPos), (double)(amountF18 + 21.0f + 4.0f), (int)value27);
                                        this.processDouble8(Math.min(amountF38 + 7.5f + textWidth2, amountF19 + 12.0f + renderPos), amountF18 + 21.0f, Math.min(amountF38 + 4.0f + 14.0f + textWidth2, amountF19 + 12.0f + renderPos), amountF18 + 21.0f - 6.0f + 10.0f, value27, value35, value27, value35);
                                        GuiModernClickGui.processDouble9((double)Math.max(amountF38, amountF19 + 12.0f), (double)(amountF18 + 21.0f), (double)Math.max(amountF38 - 3.5f - textWidth2, amountF19 + 12.0f), (double)(amountF18 + 21.0f + 4.0f), (int)value26);
                                        this.processDouble8(Math.max(amountF38 - 14.0f - textWidth2, amountF19 + 12.0f), amountF18 + 21.0f, Math.max(amountF38 - 7.5f + 4.0f - textWidth2, amountF19 + 12.0f), amountF18 + 21.0f - 6.0f + 10.0f, value35, value26, value35, value26);
                                        GuiModernClickGui.processDouble9((double)Math.min(amountF37 + 4.0f, amountF19 + 12.0f + renderPos), (double)(amountF18 + 21.0f), (double)Math.min(amountF37 + 4.0f + 3.5f + textWidth, amountF19 + 12.0f + renderPos), (double)(amountF18 + 21.0f + 4.0f), (int)value25);
                                        this.processDouble8(Math.min(amountF37 + 7.5f + textWidth, amountF19 + 12.0f + renderPos), amountF18 + 21.0f, Math.min(amountF37 + 4.0f + 14.0f + textWidth, amountF19 + 12.0f + renderPos), amountF18 + 21.0f - 6.0f + 10.0f, value25, value35, value25, value35);
                                        GuiModernClickGui.processDouble9((double)Math.max(amountF37, amountF19 + 12.0f), (double)(amountF18 + 21.0f), (double)Math.max(amountF37 - 3.5f - textWidth, amountF19 + 12.0f), (double)(amountF18 + 21.0f + 4.0f), (int)value24);
                                        this.processDouble8(Math.max(amountF37 - 14.0f - textWidth, amountF19 + 12.0f), amountF18 + 21.0f, Math.max(amountF37 - 7.5f + 4.0f - textWidth, amountF19 + 12.0f), amountF18 + 21.0f - 6.0f + 10.0f, value35, value24, value35, value24);
                                        amountF68 = amountF38 + 7.5f + (-11.0f - textWidth2) * clampedNumberSetting.animationTimer4.getOutput();
                                        amountF71 = amountF37 + 7.5f + (-11.0f - textWidth) * clampedNumberSetting.animationTimer6.getOutput();
                                        FontManager.customFontRenderer36.resolveIndex8(toString2, amountF68, amountF18 + 21.0f - 3.0f + 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                        GuiModernClickGui.processFloat6((float)amountF38, (float)(amountF18 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(amountF16 * output2)));
                                        clampedNumberSetting.active = amountF71 - (amountF19 + renderPos) > 0.0f;
                                        clampedNumberSetting.active2 = amountF19 + 12.0f + clampedNumberSetting.animationTimer7.getOutput() - amountF68 > 0.0f;
                                        FontManager.customFontRenderer36.resolveIndex8(toString, amountF71, amountF18 + 21.0f - 3.0f + 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF16 * output2)));
                                        GuiModernClickGui.processFloat6((float)amountF37, (float)(amountF18 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(amountF16 * output2)));
                                    }
                                    ++value10;
                                    amountF27 += amountF29 * (setting.animationTimer8 != null ? setting.animationTimer8.getOutput() : 1.0f) - amountF6 * (setting.animationTimer8 != null ? 1.0f - setting.animationTimer8.getOutput() : 0.0f);
                                }
                            }
                            ++value29;
                            amountF9 += amountF13 + output2 * (amountF27 + amountF6);
                            if (!(amountF7 + amountF13 >= amountF25 + amountF14) || !(amountF7 <= amountF25 + amountF14 + minVal - 1.0f)) continue;
                            if (category.active && !category.active2 && value11 != 0) {
                                this.module = module = module2;
                                this.modernConfigCard2 = null;
                            }
                            if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                                GuiModernClickGui.processFloat6((float)amountF8, (float)amountF7, (float)value14, (float)amountF13, (int)value18);
                                if ((double)(output * module2.animationTimer4.getOutput() * amountF23) > 0.005) {
                                    this.processDouble8(amountF8, amountF7, amountF8 + value14, amountF7 + amountF13, Render2DUtil.transformIndex3((int)value13, (float)(output * module2.animationTimer4.getOutput() * amountF23)), Render2DUtil.transformIndex3((int)value12, (float)(output * module2.animationTimer4.getOutput() * amountF23)), Render2DUtil.transformIndex3((int)value13, (float)(output * module2.animationTimer4.getOutput() * amountF23)), Render2DUtil.transformIndex3((int)value12, (float)(output * module2.animationTimer4.getOutput() * amountF23)));
                                }
                            }
                            GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)0.0f);
                            int value46 = 8;
                            float amountF73 = -2.5f;
                            float amountF74 = amountF7;
                            float amountF75 = amountF8 + (float)value46;
                            String name = module2.getName();
                            CustomFontRenderer customFontRenderer8 = customFontRenderer2;
                            customFontRenderer8.resolveIndex8(name, amountF75, amountF74 + (float)11 - (float)customFontRenderer2.getHeight() / 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)amountF23));
                            if (module2.getKeyBind() != 0) {
                                GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                String str10 = this.resolveString(module2.getKeyBind());
                                amountF18 = FontManager.customFontRenderer29.getStringWidth(str10);
                                amountF17 = amountF8 + value14 - (float)value46 - amountF18 - 12.0f;
                                float amountF76 = amountF7;
                                amountF16 = amountF76 + 7.5f;
                                FontManager.customFontRenderer29.resolveIndex8(str10, amountF17, amountF16, Render2DUtil.transformIndex3((int)rgbColor, (float)amountF23));
                            }
                            if (inner2 != GuiRender2DUtilScreen$StateType.DRAW || module2.getSettings().size() <= 1) continue;
                            GlStateManager.pushMatrix();
                            GuiModernClickGui.processFloat4((float)(amountF8 + value14 - (float)(value46 - 1) - 4.5f), (float)(amountF7 + 9.5f + 3.0f + amountF73), (float)0.74f);
                            Render2DUtil.a_((float)(output2 * 180.0f), (float)(amountF8 + value14 - (float)(value46 - 1) - 9.0f + 4.5f), (float)(amountF7 + 9.5f + 3.0f + amountF73));
                            
                            Render2DUtil.renderString3((String)"clickgui/component/expand.png", (float)(amountF8 + value14 - (float)(value46 - 1) - 9.0f), (float)(amountF7 + 9.5f + amountF73), (float)0.0f, (float)0.0f, (float)9.0f, (float)5.8f, (float)9.0f, (float)6.0f, (float)(output * amountF23 + 1.0E-4f), (boolean[])new boolean[]{true});
                            GuiModernClickGui.processFloat5((float)(amountF8 + value14 - (float)(value46 - 1) - 4.5f), (float)(amountF7 + 9.5f + 3.0f + amountF73), (float)0.74f);
                            GlStateManager.popMatrix();
                        }
                    }
                    category.factor2 = amountF9;
                    category.guiSlideAnimationTimer.renderPos = category.factor2 - minVal;
                    category.guiSlideAnimationTimer.renderPos2 = amountF13;
                    if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                        category.guiSlideAnimationTimer.updateState2();
                    }
                    if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && enabled7) {
                        zDClass691 = category.guiSlideAnimationTimer;
                    }
                    maxVal = Math.max(0.0f, Math.min(1.0f, 1.0f - (category.guiSlideAnimationTimer.getAngle3() - (category.guiSlideAnimationTimer.renderPos + 1.0E-5f)) / category.guiSlideAnimationTimer.renderPos2 - 1.0f));
                    int value47 = Render2DUtil.transformIndex3((int)value18, (float)(amountF23 * output * maxVal));
                    
                    GlStateManager.disableAlpha();
                    Render2DUtil.a_((float)180.0f, (float)amountF15, (float)amountF25);
                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                    Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF15 - amountF22), (float)(amountF25 - amountF21 - amountF14), (float)0.0f, (float)0.0f, (float)amountF22, (float)amountF21, (float)510.5f, (float)amountF21, (float)output, (boolean[])new boolean[]{true});
                    Render2DUtil.b_((float)180.0f, (float)amountF15, (float)amountF25);
                    this.processDouble8(amountF15, amountF25 + 10.0f + minVal * amountF23, amountF15 + amountF22, amountF25 + 10.0f + minVal * amountF23 + 18.0f, value16, value16, value47, value47);
                    GuiModernClickGui.processFloat6((float)amountF15, (float)(amountF25 + 28.0f + minVal * amountF23), (float)amountF22, (float)2.0f, (int)value47);
                    if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                        HudRendererMinecraftUtil.renderOverlay2();
                        GlStateManager.popMatrix();
                    }
                    ++value15;
                }
                if (zDClass691 != null) {
                    zDClass691.updateState();
                }
                
                value23 = gui.chillSetting.is("Rainbow") ? GuiModernRainbowUtil.resolveColor5((long)(50000000L + (long)value15 * 200000000L), (float)1.0f).getRGB() : (gui.chillSetting.is("Chill") ? GuiModernRainbowUtil.resolveColor2((long)(40000000L + (long)value15 * 200000000L), (float)1.0f).getRGB() : ZeroDayClient.getIndex());
                value22 = Render2DUtil.transformIndex3((int)value23, (float)output);
                value21 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.8f));
                value20 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.4f));
                value19 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.9f));
                amountF5 = clickGUI.swingyDragSetting.isActive() ? (float)Math.round(this.configPanel.animationTimer2.getOutput() * 2.0f) / 2.0f : this.configPanel.renderPos4;
                amountF15 = clickGUI.swingyDragSetting.isActive() ? (float)Math.round(this.configPanel.animationTimer.getOutput() * 2.0f) / 2.0f : this.configPanel.renderPos;
                Collection collection2 = collection = !this.customGuiTextField.getText().isEmpty() ? (Collection)this.configPanel.getMap().values().stream().filter(this::canAcceptModernConfigCard).collect(Collectors.toList()) : this.configPanel.getMap().values();
                amountF4 = !this.customGuiTextField.getText().isEmpty() ? (float)(!collection.isEmpty() ? 1 : 0) : this.configPanel.animationTimer5.getOutput();
                amountF23 = !this.customGuiTextField.getText().isEmpty() ? (float)(!collection.isEmpty() ? 1 : 0) : this.configPanel.animationTimer3.getOutput();
                amountF = 25;
                amountF14 = 22;
                amountF13 = Math.min((float)((int)clickGUI.panelHeightSetting.getValue()), (float)collection.size() * amountF14 + (this.configPanel.renderPos2 - (float)collection.size() * amountF14)) + amountF;
                minVal = (int)clickGUI.panelWidthSetting.getValue();
                value14 = (minVal - amountF) * amountF23 + amountF;
                amountF22 = (this.configPanel.renderPos4 - amountF5) / 3.0f;
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                    GlStateManager.pushMatrix();
                    if (clickGUI.swingyDragSetting.isActive()) {
                        Render2DUtil.a_((float)amountF22, (float)(amountF5 + value14 / 2.0f), (float)(amountF15 + amountF / 2.0f));
                    }
                }
                amountF12 = 10.5f;
                amountF21 = 22.5f;
                amountF11 = (float)Math.round(value14 * 2.0f) / 2.0f;
                amountF10 = (float)Math.round((amountF13 * amountF4 + amountF) * 2.0f) / 2.0f;
                GlStateManager.disableAlpha();
                GlStateManager.enableBlend();
                if (clickGUI.noneSetting.is("Normal")) {
                    Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF5 + amountF21 / 2.0f), (float)(amountF15 - amountF12), (float)0.0f, (float)0.0f, (float)(amountF11 - amountF21 - 0.5f), (float)amountF12, (float)510.5f, (float)amountF12, (float)output, (boolean[])new boolean[]{true});
                    
                    Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF5 + amountF11 - 11.5f - 0.5f), (float)(amountF15 - 10.5f), (float)0.0f, (float)0.0f, (float)23.0f, (float)22.5f, (float)23.0f, (float)22.5f, (float)output, (boolean[])new boolean[]{true});
                    Render2DUtil.a_((float)270.0f, (float)amountF5, (float)amountF15);
                    
                    Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF5 - amountF10 + amountF21 / 2.0f + 1.0f), (float)(amountF15 - amountF12), (float)0.0f, (float)0.0f, (float)(amountF10 - amountF21 - 1.0f), (float)amountF12, (float)510.5f, (float)amountF12, (float)output, (boolean[])new boolean[]{true});
                    
                    Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF5 - 11.25f - 0.25f), (float)(amountF15 - 10.75f + 0.5f), (float)0.0f, (float)0.5f, (float)21.5f, (float)21.5f, (float)22.0f, (float)23.0f, (float)output, (boolean[])new boolean[]{true});
                    Render2DUtil.b_((float)270.0f, (float)amountF5, (float)amountF15);
                    
                    Render2DUtil.a_((float)180.0f, (float)amountF5, (float)amountF15);
                    Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF5 - amountF11 + amountF21 / 2.0f), (float)(amountF15 - amountF12 - amountF10), (float)0.0f, (float)0.0f, (float)(amountF11 - amountF21 - 1.0f), (float)amountF12, (float)510.5f, (float)amountF12, (float)output, (boolean[])new boolean[]{true});
                    
                    Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF5 - 11.25f - 0.75f), (float)(amountF15 - amountF10 - 10.75f + 0.75f), (float)0.0f, (float)0.5f, (float)22.5f, (float)22.0f, (float)23.0f, (float)22.5f, (float)output, (boolean[])new boolean[]{true});
                    Render2DUtil.b_((float)180.0f, (float)amountF5, (float)amountF15);
                    
                    Render2DUtil.a_((float)90.0f, (float)amountF5, (float)amountF15);
                    Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF5 + amountF21 / 2.0f + 0.5f), (float)(amountF15 - amountF12 - amountF11), (float)0.0f, (float)0.0f, (float)(amountF10 - amountF21 - 0.5f), (float)amountF12, (float)510.5f, (float)amountF12, (float)output, (boolean[])new boolean[]{true});
                    
                    Render2DUtil.renderString3((String)"ui/shadow_corner.png", (float)(amountF5 + amountF10 - 11.25f), (float)(amountF15 - amountF11 - 10.5f), (float)0.5f, (float)0.0f, (float)21.5f, (float)22.0f, (float)22.5f, (float)23.0f, (float)output, (boolean[])new boolean[]{true});
                    Render2DUtil.b_((float)90.0f, (float)amountF5, (float)amountF15);
                } else if (clickGUI.noneSetting.is("Soft")) {
                    Render2DUtil.renderAngle5((float)amountF5, (float)amountF15, (float)value14, (float)amountF10, (float)output);
                }
                int value48 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, amountF5 / (float)this.width)));
                value13 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, (amountF5 + value14) / (float)this.width)));
                
                this.processDouble8(amountF5, amountF15, amountF5 + value14, amountF15 + amountF, Render2DUtil.transformIndex3((int)value48, (float)this.animationTimer2.getOutput()), Render2DUtil.transformIndex3((int)value13, (float)this.animationTimer2.getOutput()), Render2DUtil.transformIndex3((int)value48, (float)this.animationTimer2.getOutput()), Render2DUtil.transformIndex3((int)value13, (float)this.animationTimer2.getOutput()));
                GlStateManager.disableAlpha();
                Render2DUtil.renderString2((String)"clickgui/shadow.png", (float)(amountF5 + amountF), (float)amountF15, (float)20.0f, (float)amountF, (float)(output * amountF23), (boolean[])new boolean[]{false});
                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                    this.configPanel.animationTimer2.interpolate(this.configPanel.renderPos4, 3.0f);
                    this.configPanel.animationTimer.interpolate(this.configPanel.renderPos, 3.0f);
                    this.configPanel.animationTimer3.interpolate((float)(this.configPanel.expanded2 ? 1 : 0), 2.0f);
                    this.configPanel.animationTimer5.interpolate((float)(amountF23 > 0.85f && this.configPanel.expanded2 ? 1 : 0), 2.0f);
                    this.configPanel.animationTimer4.interpolate((float)(this.configPanel.expanded ? 1 : 0), 2.0f);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && this.configPanel.expanded) {
                    this.configPanel.renderPos4 = (float)offsetPx - this.configPanel.renderPos3;
                    this.configPanel.renderPos = (float)value - this.configPanel.renderPos5;
                }
                value12 = GuiModernClickGui.checkFloat2((float)amountF5, (float)amountF15, (float)value14, (float)amountF, (int)offsetPx, (int)value) ? 1 : 0;
                enabled2 = GuiModernClickGui.checkFloat2((float)amountF5, (float)(amountF15 + amountF), (float)value14, (float)amountF13, (int)offsetPx, (int)value);
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && value12 != 0) {
                    this.configPanel.renderPos3 = (float)offsetPx - this.configPanel.renderPos4;
                    this.configPanel.renderPos5 = (float)value - this.configPanel.renderPos;
                    this.configPanel.expanded = true;
                    return;
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE && value2 == 0) {
                    this.configPanel.expanded = false;
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 1 && value12 != 0) {
                    this.configPanel.expanded2 = !this.configPanel.expanded2;
                    return;
                }
                GuiModernClickGui.processFloat6((float)amountF5, (float)amountF15, (float)amountF, (float)amountF, (int)value34);
                GlStateManager.disableAlpha();
                GuiModernClickGui.processFloat4((float)(amountF5 + amountF / 2.0f), (float)(amountF15 + amountF / 2.0f), (float)0.8f);
                Render2DUtil.renderString3((String)this.configPanel.clickguicategorysText, (float)(amountF5 + amountF / 2.0f - this.configPanel.assetsMinecraftField / 2.0f), (float)(amountF15 + amountF / 2.0f - (float)((int)this.configPanel.height) / 2.0f), (float)0.0f, (float)0.0f, (float)this.configPanel.assetsMinecraftField, (float)this.configPanel.height, (float)this.configPanel.assetsMinecraftField, (float)this.configPanel.height, (float)output, (boolean[])new boolean[]{false});
                GuiModernClickGui.processFloat5((float)(amountF5 + amountF / 2.0f), (float)(amountF15 + amountF / 2.0f), (float)0.8f);
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                    HudRendererMinecraftUtil.renderFlag2((boolean)false);
                    GuiModernClickGui.processFloat6((float)(amountF5 + amountF), (float)amountF15, (float)(value14 - amountF), (float)amountF, (int)value22);
                    HudRendererMinecraftUtil.renderFlag4((boolean)true);
                }
                customFontRenderer3.resolveIndex8(this.configPanel.getConfigsText(), (float)Math.round((amountF5 + amountF + 7.0f + (value14 - minVal)) * 2.0f) / 2.0f, amountF15 - (float)customFontRenderer3.getHeight() / 2.0f + amountF / 2.0f, rgbColor);
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                    HudRendererMinecraftUtil.renderOverlay2();
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                    float amountF77 = (float)(System.currentTimeMillis() % 1000L) / 1000.0f;
                    amountF20 = Math.max(0.0f, Math.min(1.0f, (amountF77 > 0.5f ? 1.0f - amountF77 : amountF77) + 0.5f));
                    value29 = Render2DUtil.transformIndex3((int)value22, (float)(0.4f * this.configPanel.animationTimer4.getOutput() * amountF20));
                    if (this.configPanel.animationTimer4.getOutput() > 0.001f) {
                        GuiModernClickGui.processFloat6((float)(amountF5 - 4.0f), (float)(amountF15 - 4.0f + 2.0f), (float)2.0f, (float)(amountF13 * amountF4 + 4.0f + amountF), (int)value29);
                        GuiModernClickGui.processFloat6((float)(amountF5 - 4.0f + value14 + 6.0f), (float)(amountF15 - 4.0f + 2.0f), (float)2.0f, (float)(amountF13 * amountF4 + 4.0f + amountF), (int)value29);
                        GuiModernClickGui.processFloat6((float)(amountF5 - 4.0f), (float)(amountF15 - 4.0f), (float)(value14 + 8.0f), (float)2.0f, (int)value29);
                        GuiModernClickGui.processFloat6((float)(amountF5 - 4.0f), (float)(amountF15 - 6.0f + (amountF13 * amountF4 + 8.0f) + amountF), (float)(value14 + 8.0f), (float)2.0f, (int)value29);
                    }
                    HudRendererMinecraftUtil.renderFlag2((boolean)true);
                    GuiModernClickGui.processFloat6((float)amountF5, (float)(amountF15 + amountF), (float)value14, (float)(amountF13 * amountF4), (int)value18);
                    HudRendererMinecraftUtil.renderFlag4((boolean)true);
                }
                elapsedMs = (float)Math.round(amountF * amountF4 * 2.0f) / 2.0f - this.configPanel.guiSlideAnimationTimer.getAngle();
                value7 = 0;
                amountF3 = 0.0f;
                if (!(amountF23 > 0.001f)) break block351;
                for (ModernConfigCard zDClass0312 : (Collection<ModernConfigCard>)collection) {
                    boolean enabled43;
                    int value49;
                    float amountF78;
                    int value50;
                    float amountF79;
                    block352: {
                        float amountF80;
                        AnimationTimer animationTimer;
                        block355: {
                            AnimationTimer animationTimer22;
                            block354: {
                                AnimationTimer animationTimer23;
                                block353: {
                                    value23 = gui.chillSetting.is("Rainbow") || gui.chillSetting.is("Chill") ? value13 : ZeroDayClient.getIndex();
                                    value22 = Render2DUtil.transformIndex3((int)value23, (float)output);
                                    value21 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.8f));
                                    value20 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.4f));
                                    value19 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.9f));
                                    maxVal = amountF5;
                                    amountF79 = elapsedMs + amountF15 + amountF3;
                                    value50 = 0;
                                    amountF7 = 0.0f;
                                    amountF78 = 4.0f;
                                    value10 = Render2DUtil.transformIndex3((int)value18, (float)(amountF4 * output));
                                    value49 = Render2DUtil.transformIndex3((int)value17, (float)(amountF4 * output));
                                    enabled43 = GuiModernClickGui.checkFloat2((float)maxVal, (float)(amountF15 + amountF10 - 30.0f), (float)minVal, (float)(amountF14 + amountF78 * 2.0f), (int)offsetPx, (int)value);
                                    int value51 = value9 = !this.configPanel.expanded && value12 == 0 && GuiModernClickGui.checkFloat2((float)maxVal, (float)amountF79, (float)minVal, (float)amountF14, (int)offsetPx, (int)value) && !enabled43 ? 1 : 0;
                                    if (!(this.customGuiTextField.getText().isEmpty() ? !this.configPanel.expanded2 : collection.isEmpty()) && enabled2) {
                                        if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && value9 != 0 && !this.hasCustomGuiTextField) {
                                            if (zDClass0312 == this.modernConfigCard) {
                                                zDClass0312.updateState3();
                                            }
                                            this.modernConfigCard = zDClass0312;
                                            return;
                                        }
                                        if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 1 && value9 != 0 && !this.hasCustomGuiTextField && !zDClass0312.getEntries().isEmpty()) {
                                            zDClass0312.expanded3 = !zDClass0312.expanded3;
                                            return;
                                        }
                                    }
                                    if (inner2 != GuiRender2DUtilScreen$StateType.TICK) break block352;
                                    animationTimer22 = animationTimer23 = zDClass0312.animationTimer;
                                    if (value9 == 0) break block353;
                                    animationTimer = animationTimer23;
                                    if (!zDClass0312.isActive()) break block354;
                                    amountF80 = 0.9f;
                                    break block355;
                                }
                                animationTimer = animationTimer22 = animationTimer23;
                            }
                            if (value9 != 0) {
                                animationTimer = animationTimer22;
                                amountF80 = 0.4f;
                            } else {
                                animationTimer = animationTimer22;
                                amountF80 = zDClass0312.isActive() ? 0.8f : 0.0f;
                            }
                        }
                        animationTimer.interpolate(amountF80, 2.0f);
                        zDClass0312.animationTimer2.interpolate((float)(zDClass0312.expanded3 ? 1 : 0), 2.0f);
                    }
                    float output4 = zDClass0312.animationTimer2.getOutput();
                    if (zDClass0312.expanded3 || output4 >= 1.0E-6f) {
                        for (Setting setting : zDClass0312.getEntries()) {
                            float minVal4;
                            float minVal5;
                            boolean condition9;
                            if (inner2 == GuiRender2DUtilScreen$StateType.TICK && setting.supplier != null) {
                                setting.animationTimer8.interpolate((float)(setting.isActive3() ? 1 : 0), 2.0f);
                            }
                            float amountF81 = maxVal + amountF78;
                            amountF19 = (float)Math.round((amountF79 + amountF78 + amountF14 + amountF7 + output4 * amountF14 - amountF14) * 2.0f) / 2.0f;
                            amountF18 = minVal - amountF78 * 2.0f;
                            amountF17 = amountF4 * (setting.animationTimer8 != null ? setting.animationTimer8.getOutput() : 1.0f);
                            amountF16 = 0.0f;
                            if (setting instanceof BooleanSetting) {
                                BooleanSetting booleanSetting = (BooleanSetting)setting;
                                amountF16 = 21;
                                amountF7 += amountF78;
                                boolean enabled44 = condition9 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)offsetPx, (int)value) && !enabled43;
                                if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && condition9) {
                                    booleanSetting.toggle();
                                    return;
                                }
                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                    boolean enabled45;
                                    AnimationTimer animationTimer;
                                    AnimationTimer animationTimer24 = booleanSetting.animationTimer2;
                                    if (condition9) {
                                        animationTimer = animationTimer24;
                                        enabled45 = true;
                                    } else {
                                        animationTimer = animationTimer24;
                                        enabled45 = false;
                                    }
                                    animationTimer.interpolate((enabled45 ? 1.0f : 0.0f), 2.0f);
                                    booleanSetting.animationTimer.interpolate((float)(booleanSetting.isActive() ? 1 : 0), 2.0f);
                                }
                                if (amountF19 + amountF16 + amountF78 >= amountF15 + amountF && amountF19 <= amountF15 + amountF + amountF13) {
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    float amountF82 = 13;
                                    float amountF83 = 9.5f;
                                    GuiModernClickGui.processFloat6((float)maxVal, (float)(amountF19 - amountF78), (float)minVal, (float)(amountF16 + amountF78), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    
                                    GuiModernClickGui.processFloat6((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF17 * output4 * (1.0f - booleanSetting.animationTimer2.getOutput() / 2.5f))));
                                    customFontRenderer4.resolveIndex8(setting.getMode(), amountF81 + 6.0f, amountF19 + 7.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    GlStateManager.pushMatrix();
                                    GuiModernClickGui.processFloat4((float)(amountF81 + amountF18 - 4.0f - amountF82 + amountF82 / 2.0f), (float)(amountF19 + 4.0f + amountF82 / 2.0f), (float)(booleanSetting.animationTimer.getOutput() / 5.0f + 0.8f));
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GuiModernClickGui.processFloat6((float)(amountF81 + amountF18 - 4.0f - amountF82), (float)(amountF19 + 4.0f), (float)amountF82, (float)amountF82, (int)Render2DUtil.transformIndex3((int)Render2DUtil.transformIndex4((int)value18, (int)rgbColor, (float)booleanSetting.animationTimer.getOutput()), (float)(amountF17 * output4 * output)));
                                    KillAuraChestESP.renderIndex2((int)Render2DUtil.transformIndex3((int)value22, (float)(amountF17 * output4 * booleanSetting.animationTimer.getOutput())));
                                    float output5 = booleanSetting.animationTimer.getOutput();
                                    float amountF84 = amountF83 - Math.min(amountF83, amountF83 * output5 * (amountF83 / 8.5f));
                                    Render2DUtil.renderString((String)"clickgui/component/check.png", (float)(amountF81 + amountF18 - 4.0f - amountF82 - Math.min(0.0f, 8.5f - amountF83 * output5)), (float)(amountF19 + amountF82 / 2.0f), (float)amountF84, (float)0.0f, (float)(11.0f - amountF84), (float)8.3f, (float)11.0f, (float)8.5f, (boolean[])new boolean[]{true});
                                    GlStateManager.popMatrix();
                                }
                            }
                            if (setting instanceof ActionSetting) {
                                ActionSetting actionSetting = (ActionSetting)setting;
                                amountF16 = 21;
                                amountF7 += amountF78;
                                boolean enabled46 = condition9 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)offsetPx, (int)value) && !enabled43;
                                if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && condition9) {
                                    actionSetting.updateState();
                                    return;
                                }
                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                    boolean enabled47;
                                    AnimationTimer animationTimer;
                                    AnimationTimer animationTimer25 = actionSetting.animationTimer;
                                    if (condition9) {
                                        animationTimer = animationTimer25;
                                        enabled47 = true;
                                    } else {
                                        animationTimer = animationTimer25;
                                        enabled47 = false;
                                    }
                                    animationTimer.interpolate((enabled47 ? 1.0f : 0.0f), 2.0f);
                                }
                                if (amountF19 + amountF16 + amountF78 >= amountF15 + amountF && amountF19 <= amountF15 + amountF + amountF13) {
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GuiModernClickGui.processFloat6((float)maxVal, (float)(amountF19 - amountF78), (float)minVal, (float)(amountF16 + amountF78), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF17 * output4 * (1.0f - actionSetting.animationTimer.getOutput() / 2.5f))));
                                    customFontRenderer4.resolveIndex8(setting.getMode(), amountF81 + amountF18 / 2.0f - customFontRenderer4.getStringWidth(setting.getMode()) / 2.0f - 0.5f, amountF19 + 7.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                }
                            }
                            if (setting instanceof ColorSetting) {
                                boolean condition10;
                                ColorSetting colorSetting = (ColorSetting)setting;
                                amountF16 = 24.0f + 117.0f * colorSetting.animationTimer2.getOutput();
                                amountF7 += amountF78;
                                condition9 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)offsetPx, (int)value) && !enabled43;
                                boolean condition11 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)24.0f, (int)offsetPx, (int)value) && !enabled43;
                                boolean enabled48 = condition10 = GuiModernClickGui.checkFloat2((float)(amountF81 + amountF18 - 4.0f - 16.0f), (float)(amountF19 + 4.0f), (float)16.0f, (float)16.0f, (int)offsetPx, (int)value) && !enabled43;
                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                    boolean enabled49;
                                    AnimationTimer animationTimer;
                                    AnimationTimer animationTimer26 = colorSetting.animationTimer;
                                    if (condition9) {
                                        animationTimer = animationTimer26;
                                        enabled49 = true;
                                    } else {
                                        animationTimer = animationTimer26;
                                        enabled49 = false;
                                    }
                                    animationTimer.interpolate((enabled49 ? 1.0f : 0.0f), 2.0f);
                                    colorSetting.animationTimer2.interpolate((float)(colorSetting.active3 ? 1 : 0), 2.0f);
                                }
                                if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && condition11) {
                                    colorSetting.active3 = !colorSetting.active3;
                                    return;
                                }
                                if (amountF19 + amountF16 + amountF78 >= amountF15 + amountF && amountF19 <= amountF15 + amountF + amountF13) {
                                    boolean condition12;
                                    int value52 = Render2DUtil.transformIndex3((int)0, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()));
                                    int value53 = Render2DUtil.transformIndex3((int)-16777216, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()));
                                    
                                    int value54 = Render2DUtil.transformIndex3((int)0xFFFFFF, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()));
                                    int value55 = Render2DUtil.transformIndex3((int)-1, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()));
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GuiModernClickGui.processFloat6((float)maxVal, (float)(amountF19 - amountF78), (float)minVal, (float)(amountF16 + amountF78), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF17 * output4 * (1.0f - colorSetting.animationTimer.getOutput() / 2.5f))));
                                    customFontRenderer4.resolveIndex8(setting.getMode(), amountF81 + 6.0f, amountF19 + 7.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GlStateManager.disableAlpha();
                                    GuiModernClickGui.processFloat6((float)(amountF81 + amountF18 - 4.0f - 16.0f), (float)(amountF19 + 4.0f), (float)16.0f, (float)16.0f, (int)Render2DUtil.transformIndex3((int)colorSetting.getColor(), (float)(amountF17 * output4 * output)));
                                    GuiModernClickGui.processFloat6((float)(amountF81 + 21.0f), (float)(amountF19 + 4.0f + 25.0f), (float)100.0f, (float)100.0f, (int)Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), 1.0f, 1.0f), (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput())));
                                    this.processDouble8(amountF81 + 21.0f, amountF19 + 4.0f + 25.0f, amountF81 + 21.0f + 100.0f, amountF19 + 4.0f + 25.0f + 100.0f, value55, value54, value55, value54);
                                    this.processDouble8(amountF81 + 21.0f, amountF19 + 4.0f + 25.0f, amountF81 + 21.0f + 100.0f, amountF19 + 4.0f + 25.0f + 100.0f, value52, value52, value53, value53);
                                    float factor2 = colorSetting.getFactor();
                                    this.processDouble8(amountF81 + 21.0f + 100.0f, amountF19 + 4.0f + 25.0f + 6.0f, amountF81 + 21.0f + 100.0f + 6.0f, amountF19 + 4.0f + 25.0f + 100.0f - 6.0f, value55, value55, value53, value53);
                                    GlStateManager.disableAlpha();
                                    Render2DUtil.renderString2((String)"clickgui/component/right_shadow.png", (float)(amountF81 + 21.0f + 100.0f), (float)(amountF19 + 4.0f + 25.0f + 6.0f), (float)3.5f, (float)88.0f, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                    
                                    Render2DUtil.renderString3((String)"clickgui/component/color_arrow.png", (float)(amountF81 + 21.0f + 100.0f + 6.0f), (float)(amountF19 + 4.0f + 25.0f + 6.0f - 1.5f + (1.0f - factor2) * 87.5f), (float)0.0f, (float)0.0f, (float)3.0f, (float)3.5f, (float)6.0f, (float)3.5f, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                    float factor3 = colorSetting.getFactor4();
                                    
                                    Render2DUtil.renderString2((String)"clickgui/component/hue_bar.png", (float)(amountF81 + 21.0f - 6.0f), (float)(amountF19 + 4.0f + 25.0f + 6.0f), (float)6.0f, (float)88.0f, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                    GlStateManager.disableAlpha();
                                    
                                    Render2DUtil.renderString2((String)"clickgui/component/left_shadow.png", (float)(amountF81 + 21.0f - 3.5f), (float)(amountF19 + 4.0f + 25.0f + 6.0f), (float)3.5f, (float)88.0f, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                    
                                    Render2DUtil.renderString3((String)"clickgui/component/color_arrow.png", (float)(amountF81 + 21.0f - 6.0f - 3.0f), (float)(amountF19 + 4.0f + 25.0f + 6.0f - 1.5f + (1.0f - factor3) * 87.5f), (float)3.0f, (float)0.0f, (float)3.0f, (float)3.5f, (float)6.0f, (float)3.5f, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                    value28 = GuiModernClickGui.checkFloat2((float)(amountF81 + 21.0f), (float)(amountF19 + 4.0f + 25.0f), (float)100.0f, (float)100.0f, (int)offsetPx, (int)value) && !enabled43 ? 1 : 0;
                                    boolean condition13 = GuiModernClickGui.checkFloat2((float)(amountF81 + 21.0f - 6.0f), (float)(amountF19 + 4.0f + 25.0f + 6.0f), (float)6.0f, (float)88.0f, (int)offsetPx, (int)value) && !enabled43;
                                    boolean enabled50 = condition12 = GuiModernClickGui.checkFloat2((float)(amountF81 + 21.0f + 100.0f), (float)(amountF19 + 4.0f + 25.0f + 6.0f), (float)6.0f, (float)88.0f, (int)offsetPx, (int)value) && !enabled43;
                                    if (value28 != 0 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0) {
                                        colorSetting.active2 = true;
                                        return;
                                    }
                                    if (condition13 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0) {
                                        colorSetting.active = true;
                                        return;
                                    }
                                    if (condition12 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0) {
                                        colorSetting.active4 = true;
                                        return;
                                    }
                                    if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE && value2 == 0) {
                                        colorSetting.active2 = false;
                                        colorSetting.active = false;
                                        colorSetting.active4 = false;
                                    }
                                    if (colorSetting.active2) {
                                        minVal5 = Math.min(Math.max(1.0f - ((float)value - (amountF19 + 4.0f + 25.0f)) / 100.0f, 0.0f), 1.0f);
                                        minVal4 = Math.min(Math.max(((float)offsetPx - (amountF81 + 21.0f)) / 100.0f, 0.0f), 1.0f);
                                        colorSetting.setCount(Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), minVal4, minVal5), (float)colorSetting.getFactor()));
                                        colorSetting.setFactor2(minVal5);
                                        colorSetting.setFactor3(minVal4);
                                    }
                                    if (colorSetting.active) {
                                        minVal5 = Math.min(Math.max(1.0f - ((float)value - (amountF19 + 4.0f + 25.0f + 6.0f)) / 88.0f, 0.0f), 1.0f);
                                        colorSetting.setFactor4(minVal5);
                                        colorSetting.setCount(Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), colorSetting.getFactor3(), colorSetting.getFactor2()), (float)colorSetting.getFactor()));
                                    }
                                    if (colorSetting.active4) {
                                        minVal5 = Math.min(Math.max(1.0f - ((float)value - (amountF19 + 4.0f + 25.0f + 6.0f)) / 88.0f, 0.0f), 1.0f);
                                        colorSetting.setFactor(minVal5);
                                        colorSetting.setCount(Render2DUtil.transformIndex3((int)Color.HSBtoRGB(colorSetting.getFactor4(), colorSetting.getFactor3(), colorSetting.getFactor2()), (float)colorSetting.getFactor()));
                                    }
                                    Render2DUtil.renderString2((String)"clickgui/component/color_selector.png", (float)(amountF81 + 21.0f + colorSetting.getFactor3() * 100.0f - 3.0f), (float)(amountF19 + 4.0f + 25.0f + (1.0f - colorSetting.getFactor2()) * 100.0f - 3.0f), (float)6.0f, (float)6.0f, (float)(amountF17 * output4 * output * colorSetting.animationTimer2.getOutput()), (boolean[])new boolean[0]);
                                }
                            }
                            if (setting instanceof ModeSetting) {
                                boolean condition14;
                                boolean condition15;
                                ModeSetting modeSetting = (ModeSetting)setting;
                                amountF16 = 24.0f + (float)(8 + modeSetting.getModes().length * 16) * modeSetting.animationTimer.getOutput();
                                amountF7 += amountF78;
                                condition9 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)offsetPx, (int)value) && !enabled43;
                                boolean enabled51 = condition15 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)24.0f, (int)offsetPx, (int)value) && !enabled43;
                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                    boolean enabled52;
                                    AnimationTimer animationTimer;
                                    AnimationTimer animationTimer27 = modeSetting.animationTimer2;
                                    if (condition9) {
                                        animationTimer = animationTimer27;
                                        enabled52 = true;
                                    } else {
                                        animationTimer = animationTimer27;
                                        enabled52 = false;
                                    }
                                    animationTimer.interpolate((enabled52 ? 1.0f : 0.0f), 2.0f);
                                    modeSetting.animationTimer.interpolate((float)(modeSetting.active ? 1 : 0), 2.0f);
                                }
                                boolean enabled53 = condition14 = this.checkCustomFontRenderer(customFontRenderer5, modeSetting.getMode(), amountF81 + amountF18 - 19.5f - customFontRenderer5.getStringWidth(modeSetting.getMode()), amountF19 + 8.5f, offsetPx, value) && !enabled43;
                                if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && condition15) {
                                    if (value2 == 0) {
                                        modeSetting.cycle();
                                        return;
                                    }
                                    if (value2 == 1) {
                                        modeSetting.active = !modeSetting.active;
                                        return;
                                    }
                                }
                                if (amountF19 + amountF16 + amountF78 >= amountF15 + amountF && amountF19 <= amountF15 + amountF + amountF13) {
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GuiModernClickGui.processFloat6((float)maxVal, (float)(amountF19 - amountF78), (float)minVal, (float)(amountF16 + amountF78), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF17 * output4 * (1.0f - modeSetting.animationTimer2.getOutput() / 2.5f))));
                                    customFontRenderer4.resolveIndex8(modeSetting.getNameText(), amountF81 + 6.0f, amountF19 + 8.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    customFontRenderer5.resolveIndex8(modeSetting.getMode(), amountF81 + amountF18 - 19.5f - customFontRenderer5.getStringWidth(modeSetting.getMode()), amountF19 + 8.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    if (!zDClass0312.getEntries().isEmpty()) {
                                        GlStateManager.pushMatrix();
                                        Render2DUtil.a_((float)(modeSetting.animationTimer.getOutput() * 180.0f), (float)(amountF81 + amountF18 - 6.0f - 7.0f + 3.5f), (float)(amountF19 + 10.0f + 2.25f));
                                        
                                        Render2DUtil.renderString3((String)"clickgui/component/expand_mode.png", (float)(amountF81 + amountF18 - 6.0f - 7.0f), (float)(amountF19 + 10.0f), (float)0.0f, (float)0.0f, (float)7.0f, (float)4.3f, (float)7.0f, (float)4.5f, (float)(output * output4 + 1.0E-4f), (boolean[])new boolean[]{true});
                                        GlStateManager.popMatrix();
                                        int value56 = 0;
                                        if (modeSetting.active || modeSetting.animationTimer.getOutput() >= 1.0E-6f) {
                                            String[] stringArray = modeSetting.getModes();
                                            int length2 = stringArray.length;
                                            int value57 = 0;
                                            while (value57 < length2) {
                                                String str11 = stringArray[value57];
                                                GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                                customFontRenderer5.resolveIndex8(str11, amountF81 + 6.0f + 18.0f, amountF19 + 30.0f + 2.0f + (float)(16 * value56), Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4 * modeSetting.animationTimer.getOutput())));
                                                boolean enabled54 = GuiModernClickGui.checkFloat2((float)(amountF81 + 6.0f), (float)(amountF19 + 30.0f + (float)(16 * value56)), (float)amountF18, (float)12.0f, (int)offsetPx, (int)value);
                                                value28 = modeSetting.getMode().equals(str11) ? 1 : 0;
                                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                                    ((AnimationTimer)modeSetting.lookupMap.get(str11)).interpolate((float)(value28 != 0 ? 1 : 0), 1.5f);
                                                }
                                                if (zDClass0312.expanded3 && modeSetting.active && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled54) {
                                                    modeSetting.canAcceptString(str11);
                                                    return;
                                                }
                                                KillAuraChestESP.renderIndex((int)Render2DUtil.transformIndex3((int)value22, (float)(amountF17 * output4 * modeSetting.animationTimer.getOutput())));
                                                
                                                Render2DUtil.renderString((String)"clickgui/component/mode_selector.png", (float)(amountF81 + 6.0f), (float)(amountF19 + 30.0f + (float)(16 * value56)), (float)8.0f, (float)0.0f, (float)12.0f, (float)12.0f, (float)20.0f, (float)12.0f, (boolean[])new boolean[]{true});
                                                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && ((AnimationTimer)modeSetting.lookupMap.get(str11)).getOutput() > 0.001f) {
                                                    GlStateManager.pushMatrix();
                                                    GuiModernClickGui.processFloat4((float)(amountF81 + 6.0f + 2.0f + 4.0f), (float)(amountF19 + 30.0f + 2.0f + (float)(16 * value56) + 4.0f), (float)((AnimationTimer)modeSetting.lookupMap.get(str11)).getOutput());
                                                    
                                                    Render2DUtil.renderString((String)"clickgui/component/mode_selector.png", (float)(amountF81 + 6.0f + 2.0f), (float)(amountF19 + 30.0f + 2.0f + (float)(16 * value56)), (float)0.0f, (float)2.0f, (float)8.0f, (float)8.0f, (float)20.0f, (float)12.0f, (boolean[])new boolean[]{true});
                                                    GlStateManager.popMatrix();
                                                }
                                                ++value56;
                                                ++value57;
                                            }
                                        }
                                    }
                                }
                            }
                            if (setting instanceof NumberSetting) {
                                boolean condition16;
                                NumberSetting numberSetting = (NumberSetting)setting;
                                amountF16 = 36.0f;
                                amountF7 += amountF78;
                                boolean enabled55 = condition9 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)offsetPx, (int)value) && !enabled43;
                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                    boolean enabled56;
                                    AnimationTimer animationTimer;
                                    AnimationTimer animationTimer28 = numberSetting.animationTimer;
                                    if (condition9) {
                                        animationTimer = animationTimer28;
                                        enabled56 = true;
                                    } else {
                                        animationTimer = animationTimer28;
                                        enabled56 = false;
                                    }
                                    animationTimer.interpolate((enabled56 ? 1.0f : 0.0f), 2.0f);
                                    numberSetting.animationTimer3.interpolate((float)numberSetting.getValue(), 1.5f);
                                }
                                float renderPos3 = amountF18 - 24.0f;
                                float amountF85 = (float)(((double)numberSetting.animationTimer3.getOutput() - numberSetting.getMin()) / (numberSetting.getMax() - numberSetting.getMin()));
                                double amountD4 = 1.0 / numberSetting.getIncrement();
                                String str12 = String.valueOf(numberSetting.getIncrement() >= 1.0 ? String.valueOf((int)numberSetting.getValue()) : String.valueOf(numberSetting.getValue())) + (numberSetting.nameText2 != null ? numberSetting.nameText2 : "");
                                float amountF86 = amountF81 + 12.0f + (renderPos3 - 4.0f) * amountF85;
                                boolean enabled57 = condition16 = GuiModernClickGui.checkFloat2((float)amountF86, (float)(amountF19 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)offsetPx, (int)value) && !enabled43;
                                if (amountF19 + amountF16 + amountF78 >= amountF15 + amountF && amountF19 <= amountF15 + amountF + amountF13) {
                                    boolean condition17;
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GuiModernClickGui.processFloat6((float)maxVal, (float)(amountF19 - amountF78), (float)minVal, (float)(amountF16 + amountF78 * 2.0f), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF17 * output4 * (1.0f - numberSetting.animationTimer.getOutput() / 2.5f))));
                                    customFontRenderer5.resolveIndex8(setting.getMode(), amountF81 + 6.0f, amountF19 + 6.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    if (zDClass0312.expanded3 && (condition16 || condition9)) {
                                        enabled = true;
                                        hasMode = true;
                                    }
                                    if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && (condition16 || condition9)) {
                                        this.offsetPx = offsetPx;
                                        this.value = numberSetting.getValue();
                                        this.renderPos2 = amountF81 + 12.0f;
                                        this.renderPos = renderPos3;
                                        this.setting = setting;
                                        return;
                                    }
                                    if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.TYPE && (condition16 || condition9) && (value3 == 208 || value3 == 200 || value3 == 203 || value3 == 205)) {
                                        boolean condition18;
                                        boolean enabled58 = condition18 = value3 == 200 || value3 == 205;
                                        if (condition18) {
                                            numberSetting.updateState2();
                                        } else {
                                            numberSetting.updateState();
                                        }
                                    }
                                    GuiModernClickGui.processFloat6((float)(amountF81 + 12.0f), (float)(amountF19 + 21.0f), (float)renderPos3, (float)4.0f, (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)(amountF81 + 12.0f), (float)(amountF19 + 21.0f), (float)(amountF86 - amountF81 - 12.0f), (float)4.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(0.5f * amountF17 * output4)));
                                    int value58 = Render2DUtil.transformIndex3((int)value49, (float)(amountF17 * output4 * (1.0f - numberSetting.animationTimer2.getOutput())));
                                    value28 = Render2DUtil.transformIndex3((int)value49, (float)(amountF17 * output4 * numberSetting.animationTimer2.getOutput()));
                                    boolean enabled59 = condition17 = amountF81 + 12.0f + renderPos3 - amountF86 - renderPos3 / 2.0f < 0.0f;
                                    if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                        boolean enabled60;
                                        AnimationTimer animationTimer;
                                        AnimationTimer animationTimer29 = numberSetting.animationTimer2;
                                        if (condition17) {
                                            animationTimer = animationTimer29;
                                            enabled60 = true;
                                        } else {
                                            animationTimer = animationTimer29;
                                            enabled60 = false;
                                        }
                                        animationTimer.interpolate((enabled60 ? 1.0f : 0.0f), 1.3f);
                                    }
                                    GuiModernClickGui.processDouble9((double)Math.min(amountF86 + 4.0f, amountF81 + 12.0f + renderPos3), (double)(amountF19 + 21.0f), (double)Math.min(amountF86 + 4.0f + 3.5f + FontManager.customFontRenderer36.getStringWidth(str12), amountF81 + 12.0f + renderPos3), (double)(amountF19 + 21.0f + 4.0f), (int)value58);
                                    this.processDouble8(Math.min(amountF86 + 7.5f + FontManager.customFontRenderer36.getStringWidth(str12), amountF81 + 12.0f + renderPos3), amountF19 + 21.0f, Math.min(amountF86 + 4.0f + 14.0f + FontManager.customFontRenderer36.getStringWidth(str12), amountF81 + 12.0f + renderPos3), amountF19 + 21.0f - 6.0f + 10.0f, value58, value35, value58, value35);
                                    GuiModernClickGui.processDouble9((double)Math.max(amountF86, amountF81 + 12.0f), (double)(amountF19 + 21.0f), (double)Math.max(amountF86 - 3.5f - FontManager.customFontRenderer36.getStringWidth(str12), amountF81 + 12.0f), (double)(amountF19 + 21.0f + 4.0f), (int)value28);
                                    this.processDouble8(Math.max(amountF86 - 14.0f - FontManager.customFontRenderer36.getStringWidth(str12), amountF81 + 12.0f), amountF19 + 21.0f, Math.max(amountF86 - 7.5f + 4.0f - FontManager.customFontRenderer36.getStringWidth(str12), amountF81 + 12.0f), amountF19 + 21.0f - 6.0f + 10.0f, value35, value28, value35, value28);
                                    float amountF87 = amountF86 + 7.5f + (-11.0f - FontManager.customFontRenderer36.getStringWidth(str12)) * numberSetting.animationTimer2.getOutput();
                                    FontManager.customFontRenderer36.resolveIndex8(str12, amountF87, amountF19 + 21.0f - 3.0f + 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)amountF86, (float)(amountF19 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(amountF17 * output4)));
                                }
                            }
                            if (setting instanceof ClampedNumberSetting) {
                                ClampedNumberSetting clampedNumberSetting = (ClampedNumberSetting)setting;
                                amountF16 = 36.0f;
                                amountF7 += amountF78;
                                condition9 = GuiModernClickGui.checkFloat2((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)offsetPx, (int)value) && !enabled43;
                                
                                float amountF88 = Math.max(FontManager.customFontRenderer36.getStringWidth(String.valueOf(clampedNumberSetting.getCoordVal4())), FontManager.customFontRenderer36.getStringWidth(String.valueOf(clampedNumberSetting.getCoordVal2()))) / 2.0f;
                                boolean condition19 = clampedNumberSetting.active2 || clampedNumberSetting.active;
                                boolean active2 = clampedNumberSetting.active;
                                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                    boolean enabled61;
                                    AnimationTimer animationTimer;
                                    float amountF89;
                                    AnimationTimer animationTimer30;
                                    float amountF90;
                                    AnimationTimer animationTimer31;
                                    AnimationTimer animationTimer32 = clampedNumberSetting.animationTimer5;
                                    if (condition19) {
                                        animationTimer31 = animationTimer32;
                                        amountF90 = amountF88;
                                    } else {
                                        animationTimer31 = animationTimer32;
                                        amountF90 = 0.0f;
                                    }
                                    animationTimer31.interpolate(amountF90, 1.5f);
                                    AnimationTimer animationTimer33 = clampedNumberSetting.animationTimer7;
                                    if (active2) {
                                        animationTimer30 = animationTimer33;
                                        amountF89 = 0.0f;
                                    } else {
                                        animationTimer30 = animationTimer33;
                                        amountF89 = clampedNumberSetting.animationTimer5.targetValue;
                                    }
                                    animationTimer30.interpolate(amountF89, 1.5f);
                                    AnimationTimer animationTimer34 = clampedNumberSetting.animationTimer2;
                                    if (condition9) {
                                        animationTimer = animationTimer34;
                                        enabled61 = true;
                                    } else {
                                        animationTimer = animationTimer34;
                                        enabled61 = false;
                                    }
                                    animationTimer.interpolate((enabled61 ? 1.0f : 0.0f), 2.0f);
                                    clampedNumberSetting.animationTimer3.interpolate((float)clampedNumberSetting.getMinValue(), 1.5f);
                                    clampedNumberSetting.animationTimer.interpolate((float)clampedNumberSetting.getMaxValue(), 1.5f);
                                }
                                float renderPos4 = amountF18 - 24.0f - clampedNumberSetting.animationTimer5.getOutput();
                                float amountF91 = (float)(((double)clampedNumberSetting.animationTimer3.getOutput() - clampedNumberSetting.getCoordVal2()) / (clampedNumberSetting.getCoordVal4() - clampedNumberSetting.getCoordVal2()));
                                float amountF92 = (float)(((double)clampedNumberSetting.animationTimer.getOutput() - clampedNumberSetting.getCoordVal2()) / (clampedNumberSetting.getCoordVal4() - clampedNumberSetting.getCoordVal2()));
                                double amountD5 = 1.0 / clampedNumberSetting.getCoordVal5();
                                String str13 = String.valueOf(clampedNumberSetting.getCoordVal5() >= 1.0 ? String.valueOf((int)clampedNumberSetting.getMinValue()) : String.valueOf(clampedNumberSetting.getMinValue())) + (clampedNumberSetting.nameText2 != null ? clampedNumberSetting.nameText2 : "");
                                String str14 = String.valueOf(clampedNumberSetting.getCoordVal5() >= 1.0 ? String.valueOf((int)clampedNumberSetting.getMaxValue()) : String.valueOf(clampedNumberSetting.getMaxValue())) + (clampedNumberSetting.nameText2 != null ? clampedNumberSetting.nameText2 : "");
                                minVal5 = amountF81 + 12.0f + (renderPos4 - 8.0f) * amountF91 + clampedNumberSetting.animationTimer7.getOutput();
                                minVal4 = amountF81 + 12.0f + 4.0f + (renderPos4 - 8.0f) * amountF92 + clampedNumberSetting.animationTimer7.getOutput();
                                enabled3 = GuiModernClickGui.checkFloat2((float)minVal5, (float)(amountF19 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)offsetPx, (int)value) && !enabled43;
                                boolean enabled62 = expanded = GuiModernClickGui.checkFloat2((float)minVal4, (float)(amountF19 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)offsetPx, (int)value) && !enabled43;
                                if (amountF19 + amountF16 + amountF78 >= amountF15 + amountF && amountF19 <= amountF15 + amountF + amountF13) {
                                    boolean condition20;
                                    float amountF93;
                                    float amountF94;
                                    float amountF95;
                                    boolean enabled63;
                                    float amountF96;
                                    float amountF97;
                                    boolean enabled64;
                                    float amountF98;
                                    float amountF99;
                                    int value59;
                                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                                    GuiModernClickGui.processFloat6((float)maxVal, (float)(amountF19 - amountF78), (float)minVal, (float)(amountF16 + amountF78 * 2.0f), (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)amountF81, (float)amountF19, (float)amountF18, (float)amountF16, (int)Render2DUtil.transformIndex3((int)value17, (float)(amountF17 * output4 * (1.0f - clampedNumberSetting.animationTimer2.getOutput() / 2.5f))));
                                    customFontRenderer5.resolveIndex8(setting.getMode(), amountF81 + 6.0f, amountF19 + 6.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    if (zDClass0312.expanded3 && (enabled3 || expanded || condition9)) {
                                        enabled = true;
                                        hasMode = true;
                                    }
                                    if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && (enabled3 || expanded)) {
                                        this.offsetPx = offsetPx;
                                        this.expanded = expanded;
                                        this.value = this.expanded ? clampedNumberSetting.getMaxValue() : clampedNumberSetting.getMinValue();
                                        this.renderPos2 = amountF81 + 12.0f;
                                        this.renderPos = renderPos4;
                                        this.setting = setting;
                                        return;
                                    }
                                    if (zDClass0312.expanded3 && inner2 == GuiRender2DUtilScreen$StateType.TYPE && (enabled3 || expanded) && (value3 == 208 || value3 == 200 || value3 == 203 || value3 == 205)) {
                                        int value60 = value59 = value3 != 200 && value3 != 205 ? 0 : 1;
                                        if (enabled3) {
                                            if (value59 != 0) {
                                                clampedNumberSetting.updateState3();
                                            } else {
                                                clampedNumberSetting.updateState4();
                                            }
                                        } else if (value59 != 0) {
                                            clampedNumberSetting.updateState();
                                        } else {
                                            clampedNumberSetting.updateState2();
                                        }
                                    }
                                    GuiModernClickGui.processFloat6((float)(amountF81 + 12.0f + clampedNumberSetting.animationTimer7.getOutput()), (float)(amountF19 + 21.0f), (float)renderPos4, (float)4.0f, (int)Render2DUtil.transformIndex3((int)value18, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processDouble9((double)minVal5, (double)(amountF19 + 21.0f), (double)minVal4, (double)(amountF19 + 21.0f + 4.0f), (int)Render2DUtil.transformIndex3((int)value22, (float)(0.5f * amountF17 * output4)));
                                    value59 = Render2DUtil.transformIndex3((int)value49, (float)(amountF17 * output4 * (1.0f - clampedNumberSetting.animationTimer4.getOutput())));
                                    int value61 = Render2DUtil.transformIndex3((int)value49, (float)(amountF17 * output4 * clampedNumberSetting.animationTimer4.getOutput()));
                                    value27 = Render2DUtil.transformIndex3((int)value49, (float)(amountF17 * output4 * (1.0f - clampedNumberSetting.animationTimer6.getOutput())));
                                    value26 = Render2DUtil.transformIndex3((int)value49, (float)(amountF17 * output4 * clampedNumberSetting.animationTimer6.getOutput()));
                                    value25 = amountF81 + 12.0f + renderPos4 - minVal5 - renderPos4 / 2.0f < 0.0f ? 1 : 0;
                                    value24 = amountF81 + 12.0f + renderPos4 - minVal4 - renderPos4 / 2.0f < 0.0f ? 1 : 0;
                                    float textWidth3 = FontManager.customFontRenderer36.getStringWidth(str13);
                                    float textWidth4 = FontManager.customFontRenderer36.getStringWidth(str14);
                                    float amountF100 = -11.0f - textWidth3;
                                    float amountF101 = minVal5 + 7.5f;
                                    if (value25 != 0) {
                                        amountF99 = amountF101;
                                        amountF98 = amountF100;
                                        enabled64 = true;
                                    } else {
                                        amountF99 = amountF101;
                                        amountF98 = amountF100;
                                        enabled64 = false;
                                    }
                                    textWidth2 = amountF99 + amountF98 * (enabled64 ? 1.0f : 0.0f);
                                    float amountF102 = -11.0f - textWidth4;
                                    float amountF103 = minVal4 + 7.5f;
                                    if (value24 != 0) {
                                        amountF97 = amountF103;
                                        amountF96 = amountF102;
                                        enabled63 = true;
                                    } else {
                                        amountF97 = amountF103;
                                        amountF96 = amountF102;
                                        enabled63 = false;
                                    }
                                    textWidth = amountF97 + amountF96 * (enabled63 ? 1.0f : 0.0f);
                                    float amountF104 = amountF95 = value24 != 0 ? textWidth : minVal4;
                                    if (value25 == 0) {
                                        amountF94 = amountF95;
                                        amountF93 = textWidth2 + textWidth3;
                                    } else {
                                        amountF94 = amountF95;
                                        amountF93 = minVal5 + 4.0f;
                                    }
                                    boolean enabled65 = condition20 = amountF94 - amountF93 < 0.0f;
                                    if (condition20) {
                                        value25 = 1;
                                        value24 = 0;
                                    }
                                    if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                                        boolean enabled66;
                                        AnimationTimer animationTimer;
                                        boolean enabled67;
                                        AnimationTimer animationTimer35;
                                        AnimationTimer animationTimer36 = clampedNumberSetting.animationTimer4;
                                        if (value25 != 0) {
                                            animationTimer35 = animationTimer36;
                                            enabled67 = true;
                                        } else {
                                            animationTimer35 = animationTimer36;
                                            enabled67 = false;
                                        }
                                        animationTimer35.interpolate((enabled67 ? 1.0f : 0.0f), 1.3f);
                                        AnimationTimer animationTimer37 = clampedNumberSetting.animationTimer6;
                                        if (value24 != 0) {
                                            animationTimer = animationTimer37;
                                            enabled66 = true;
                                        } else {
                                            animationTimer = animationTimer37;
                                            enabled66 = false;
                                        }
                                        animationTimer.interpolate((enabled66 ? 1.0f : 0.0f), 1.3f);
                                    }
                                    GuiModernClickGui.processDouble9((double)Math.min(minVal5 + 4.0f, amountF81 + 12.0f + renderPos4), (double)(amountF19 + 21.0f), (double)Math.min(minVal5 + 4.0f + 3.5f + textWidth3, amountF81 + 12.0f + renderPos4), (double)(amountF19 + 21.0f + 4.0f), (int)value59);
                                    this.processDouble8(Math.min(minVal5 + 7.5f + textWidth3, amountF81 + 12.0f + renderPos4), amountF19 + 21.0f, Math.min(minVal5 + 4.0f + 14.0f + textWidth3, amountF81 + 12.0f + renderPos4), amountF19 + 21.0f - 6.0f + 10.0f, value59, value35, value59, value35);
                                    GuiModernClickGui.processDouble9((double)Math.max(minVal5, amountF81 + 12.0f), (double)(amountF19 + 21.0f), (double)Math.max(minVal5 - 3.5f - textWidth3, amountF81 + 12.0f), (double)(amountF19 + 21.0f + 4.0f), (int)value61);
                                    this.processDouble8(Math.max(minVal5 - 14.0f - textWidth3, amountF81 + 12.0f), amountF19 + 21.0f, Math.max(minVal5 - 7.5f + 4.0f - textWidth3, amountF81 + 12.0f), amountF19 + 21.0f - 6.0f + 10.0f, value35, value61, value35, value61);
                                    GuiModernClickGui.processDouble9((double)Math.min(minVal4 + 4.0f, amountF81 + 12.0f + renderPos4), (double)(amountF19 + 21.0f), (double)Math.min(minVal4 + 4.0f + 3.5f + textWidth4, amountF81 + 12.0f + renderPos4), (double)(amountF19 + 21.0f + 4.0f), (int)value27);
                                    this.processDouble8(Math.min(minVal4 + 7.5f + textWidth4, amountF81 + 12.0f + renderPos4), amountF19 + 21.0f, Math.min(minVal4 + 4.0f + 14.0f + textWidth4, amountF81 + 12.0f + renderPos4), amountF19 + 21.0f - 6.0f + 10.0f, value27, value35, value27, value35);
                                    GuiModernClickGui.processDouble9((double)Math.max(minVal4, amountF81 + 12.0f), (double)(amountF19 + 21.0f), (double)Math.max(minVal4 - 3.5f - textWidth4, amountF81 + 12.0f), (double)(amountF19 + 21.0f + 4.0f), (int)value26);
                                    this.processDouble8(Math.max(minVal4 - 14.0f - textWidth4, amountF81 + 12.0f), amountF19 + 21.0f, Math.max(minVal4 - 7.5f + 4.0f - textWidth4, amountF81 + 12.0f), amountF19 + 21.0f - 6.0f + 10.0f, value35, value26, value35, value26);
                                    textWidth2 = minVal5 + 7.5f + (-11.0f - textWidth3) * clampedNumberSetting.animationTimer4.getOutput();
                                    textWidth = minVal4 + 7.5f + (-11.0f - textWidth4) * clampedNumberSetting.animationTimer6.getOutput();
                                    FontManager.customFontRenderer36.resolveIndex8(str13, textWidth2, amountF19 + 21.0f - 3.0f + 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)minVal5, (float)(amountF19 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(amountF17 * output4)));
                                    clampedNumberSetting.active = textWidth - (amountF81 + renderPos4) > 0.0f;
                                    clampedNumberSetting.active2 = amountF81 + 12.0f + clampedNumberSetting.animationTimer7.getOutput() - textWidth2 > 0.0f;
                                    FontManager.customFontRenderer36.resolveIndex8(str14, textWidth, amountF19 + 21.0f - 3.0f + 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF17 * output4)));
                                    GuiModernClickGui.processFloat6((float)minVal4, (float)(amountF19 + 21.0f - 3.0f), (float)4.0f, (float)10.0f, (int)Render2DUtil.transformIndex3((int)value22, (float)(amountF17 * output4)));
                                }
                            }
                            ++value50;
                            amountF7 += amountF16 * (setting.animationTimer8 != null ? setting.animationTimer8.getOutput() : 1.0f) - amountF78 * (setting.animationTimer8 != null ? 1.0f - setting.animationTimer8.getOutput() : 0.0f);
                        }
                    }
                    ++value7;
                    amountF3 += amountF14 + output4 * (amountF7 + amountF78);
                    if (!(amountF79 + amountF14 >= amountF15 + amountF) || !(amountF79 <= amountF15 + amountF + amountF13 - 1.0f)) continue;
                    if (this.configPanel.expanded2 && !this.configPanel.expanded && value9 != 0) {
                        this.modernConfigCard2 = zDClass031 = zDClass0312;
                        this.module = null;
                    }
                    if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                        GuiModernClickGui.processFloat6((float)maxVal, (float)amountF79, (float)minVal, (float)amountF14, (int)value18);
                        if ((double)(output * zDClass0312.animationTimer.getOutput() * amountF4) > 0.005) {
                            this.processDouble8(maxVal, amountF79, maxVal + minVal, amountF79 + amountF14, Render2DUtil.transformIndex3((int)value48, (float)(output * zDClass0312.animationTimer.getOutput() * amountF4)), Render2DUtil.transformIndex3((int)value13, (float)(output * zDClass0312.animationTimer.getOutput() * amountF4)), Render2DUtil.transformIndex3((int)value48, (float)(output * zDClass0312.animationTimer.getOutput() * amountF4)), Render2DUtil.transformIndex3((int)value13, (float)(output * zDClass0312.animationTimer.getOutput() * amountF4)));
                        }
                        if (zDClass0312 == this.modernConfigCard) {
                            this.processDouble8(maxVal, amountF79, maxVal + 1.0f, amountF79 + amountF14, Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)));
                            this.processDouble8(maxVal + minVal - 1.0f, amountF79, maxVal + minVal, amountF79 + amountF14, Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)));
                            this.processDouble8(maxVal + 1.0f, amountF79, maxVal + minVal - 1.0f, amountF79 + 1.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)));
                            this.processDouble8(maxVal + 1.0f, amountF79 + amountF14 - 1.0f, maxVal + minVal - 1.0f, amountF79 + amountF14, Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)), Render2DUtil.transformIndex3((int)rgbColor, (float)(output * amountF4)));
                        }
                    }
                    GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)0.0f);
                    int value62 = 8;
                    float amountF105 = -1.5f;
                    customFontRenderer2.resolveIndex8(zDClass0312.getName(), maxVal + (float)value62, amountF79 + 12.0f - (float)customFontRenderer2.getHeight() / 2.0f, Render2DUtil.transformIndex3((int)rgbColor, (float)amountF4));
                    if (inner2 != GuiRender2DUtilScreen$StateType.DRAW || zDClass0312.getEntries().size() <= 1) continue;
                    GlStateManager.pushMatrix();
                    GuiModernClickGui.processFloat4((float)(maxVal + minVal - (float)(value62 - 1) - 4.5f), (float)(amountF79 + 9.5f + 3.0f + amountF105), (float)0.84f);
                    Render2DUtil.a_((float)(output4 * 180.0f), (float)(maxVal + minVal - (float)(value62 - 1) - 9.0f + 4.5f), (float)(amountF79 + 9.5f + 3.0f + amountF105));
                    
                    Render2DUtil.renderString3((String)"clickgui/component/expand.png", (float)(maxVal + minVal - (float)(value62 - 1) - 9.0f), (float)(amountF79 + 9.5f + amountF105), (float)0.0f, (float)0.0f, (float)9.0f, (float)5.8f, (float)9.0f, (float)6.0f, (float)(output * amountF4 + 1.0E-4f), (boolean[])new boolean[]{true});
                    GuiModernClickGui.processFloat5((float)(maxVal + minVal - (float)(value62 - 1) - 4.5f), (float)(amountF79 + 9.5f + 3.0f + amountF105), (float)0.84f);
                    GlStateManager.popMatrix();
                }
            }
            value23 = gui.chillSetting.is("Rainbow") || gui.chillSetting.is("Chill") ? value13 : ZeroDayClient.getIndex();
            value22 = Render2DUtil.transformIndex3((int)value23, (float)output);
            value21 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.8f));
            value20 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.4f));
            value19 = Render2DUtil.transformIndex3((int)value23, (float)(output * 0.9f));
            amountF9 = amountF5;
            float amountF106 = elapsedMs + amountF15 + amountF3;
            boolean enabled68 = condition = !this.configPanel.expanded && value12 == 0 && GuiModernClickGui.checkFloat2((float)amountF9, (float)amountF106, (float)minVal, (float)amountF14, (int)offsetPx, (int)value);
            if (!this.customGuiTextField.getText().isEmpty() ? collection.isEmpty() : this.configPanel.expanded2) {
                // empty if block
            }
            
            amountF8 = 0.0f;
            amountF7 = 4.0f;
            value11 = Render2DUtil.transformIndex3((int)value18, (float)(amountF4 * output));
            value10 = Render2DUtil.transformIndex3((int)value17, (float)(amountF4 * output));
            ++value7;
            amountF3 += 30.0f;
            if (!this.configPanel.expanded2 || !this.configPanel.expanded) {
                // empty if block
            }
            if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                GuiModernClickGui.processFloat6((float)amountF9, (float)amountF106, (float)minVal, (float)amountF14, (int)value11);
            }
            float amountF107 = (minVal - 30.0f) / 2.0f;
            amountF6 = amountF15 + amountF10 - 30.0f;
            GuiModernClickGui.processFloat6((float)amountF9, (float)amountF6, (float)minVal, (float)(amountF14 + amountF7 * 2.0f), (int)value11);
            if (!this.hasConfigPanel) {
                float amountF108;
                float amountF109;
                float amountF110;
                float amountF111;
                float amountF112;
                float amountF113;
                float amountF114;
                float amountF115;
                float amountF116;
                float amountF117;
                String str15;
                float amountF118;
                int value63;
                float amountF119;
                float amountF120;
                float amountF121;
                float amountF122;
                GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)0.0f);
                value9 = GuiModernClickGui.checkFloat2((float)(amountF9 + 22.0f), (float)(amountF6 + 4.0f), (float)amountF107, (float)21.0f, (int)offsetPx, (int)value) ? 1 : 0;
                value8 = GuiModernClickGui.checkFloat2((float)(amountF9 + 6.0f), (float)(amountF6 + 4.0f + 3.0f), (float)10.0f, (float)14.5f, (int)offsetPx, (int)value) ? 1 : 0;
                boolean enabled69 = GuiModernClickGui.checkFloat2((float)(amountF9 + 22.0f + 4.0f + amountF107), (float)(amountF6 + 4.0f), (float)amountF107, (float)21.0f, (int)offsetPx, (int)value);
                int value64 = value10;
                float amountF123 = 21.0f;
                float amountF124 = amountF107;
                float amountF125 = amountF6 + 4.0f;
                float amountF126 = amountF9 + 22.0f;
                if (value9 != 0) {
                    amountF122 = amountF126;
                    amountF121 = amountF125;
                    amountF120 = amountF124;
                    amountF119 = amountF123;
                    value63 = value64;
                    amountF118 = 0.7f;
                } else {
                    amountF122 = amountF126;
                    amountF121 = amountF125;
                    amountF120 = amountF124;
                    amountF119 = amountF123;
                    value63 = value64;
                    amountF118 = 1.0f;
                }
                GuiModernClickGui.processFloat6((float)amountF122, (float)amountF121, (float)amountF120, (float)amountF119, (int)Render2DUtil.transformIndex3((int)value63, (float)amountF118));
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && value9 != 0) {
                    this.hasConfigPanel = true;
                    return;
                }
                FontManager.customFontRenderer14.resolveIndex8("Create", amountF9 + 22.0f + amountF107 / 2.0f - FontManager.customFontRenderer14.getStringWidth("Create") / 2.0f, amountF6 + 4.5f - (float)FontManager.customFontRenderer14.getHeight() / 2.0f + 10.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)amountF4));
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && this.modernConfigCard3 != null && this.timerUtil.hasTimeElapsed(2000L, false)) {
                    this.timerUtil.reset();
                    this.modernConfigCard3 = null;
                }
                if (this.modernConfigCard3 == null) {
                    GuiModernClickGui.processFloat6((float)(amountF9 + 22.0f + 4.0f + amountF107), (float)(amountF6 + 4.0f), (float)amountF107, (float)21.0f, (int)(this.modernConfigCard != null ? Render2DUtil.transformIndex3((int)value10, (float)(enabled69 ? 0.7f : 1.0f)) : Render2DUtil.transformIndex3((int)value10, (float)(0.5f * amountF4))));
                } else {
                    if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && enabled69) {
                        ZeroDayClient.guiModernGuiModern.updateModernConfigCard(this.modernConfigCard);
                        this.timerUtil.reset();
                        this.modernConfigCard3 = null;
                        this.modernConfigCard = null;
                        return;
                    }
                    GuiModernClickGui.processFloat6((float)(amountF9 + 22.0f + 4.0f + amountF107), (float)(amountF6 + 4.0f), (float)amountF107, (float)21.0f, (int)rgbColor);
                    GuiModernClickGui.processFloat6((float)(amountF9 + 22.0f + 4.0f + amountF107 + 1.0f), (float)(amountF6 + 4.0f + 1.0f), (float)(amountF107 - 2.0f), (float)19.0f, (int)value10);
                    GuiModernClickGui.processFloat6((float)(amountF9 + 22.0f + 4.0f + amountF107), (float)(amountF6 + 4.0f), (float)(amountF107 * (1.0f - (float)(this.timerUtil.getRelativeElapsedMs() % 2000L) / 2000.0f)), (float)21.0f, (int)Render2DUtil.transformIndex3((int)rgbColor, (float)(0.4f * amountF4)));
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && GuiModernClickGui.checkFloat2((float)(amountF9 + 22.0f + 4.0f + amountF107), (float)(amountF6 + 4.0f), (float)amountF107, (float)21.0f, (int)offsetPx, (int)value)) {
                    if (this.modernConfigCard != null) {
                        this.modernConfigCard3 = this.modernConfigCard;
                        this.timerUtil.reset();
                    }
                    return;
                }
                FontManager.customFontRenderer14.resolveIndex8("Delete", amountF9 + 22.0f + 4.0f + amountF107 + amountF107 / 2.0f - FontManager.customFontRenderer14.getStringWidth("Delete") / 2.0f, amountF6 + 4.5f - (float)FontManager.customFontRenderer14.getHeight() / 2.0f + 10.5f, Render2DUtil.transformIndex3((int)rgbColor, (float)(amountF4 * (this.modernConfigCard == null ? 0.5f : 1.0f))));
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK && value2 == 0 && value8 != 0) {
                    new Thread(this::syncStorage2).start();
                    return;
                }
                float amountF127 = output;
                float amountF128 = 14.5f;
                float amountF129 = 10.0f;
                float amountF130 = 14.5f;
                float amountF131 = 10.0f;
                float amountF132 = 0.0f;
                float amountF133 = 0.0f;
                float amountF134 = (float)Math.round(amountF6 * 2.0f) / 2.0f + 4.0f + 3.0f;
                float amountF135 = amountF9 + 6.0f;
                String str16 = "zerodeveloper-import.png";
                if (value8 != 0) {
                    str15 = str16;
                    amountF117 = amountF135;
                    amountF116 = amountF134;
                    amountF115 = amountF133;
                    amountF114 = amountF132;
                    amountF113 = amountF131;
                    amountF112 = amountF130;
                    amountF111 = amountF129;
                    amountF110 = amountF128;
                    amountF109 = amountF127;
                    amountF108 = 0.7f;
                } else {
                    str15 = str16;
                    amountF117 = amountF135;
                    amountF116 = amountF134;
                    amountF115 = amountF133;
                    amountF114 = amountF132;
                    amountF113 = amountF131;
                    amountF112 = amountF130;
                    amountF111 = amountF129;
                    amountF110 = amountF128;
                    amountF109 = amountF127;
                    amountF108 = 1.0f;
                }
                Render2DUtil.renderString3((String)str15, (float)amountF117, (float)amountF116, (float)amountF115, (float)amountF114, (float)amountF113, (float)amountF112, (float)amountF111, (float)amountF110, (float)(amountF109 * amountF108 * amountF4 + 1.0E-5f), (boolean[])new boolean[]{true});
            } else {
                float amountF136 = 12.0f;
                value8 = GuiModernClickGui.checkFloat2((float)(amountF9 + minVal - amountF136 - amountF7), (float)(amountF6 + 4.0f + 4.0f), (float)7.0f, (float)7.0f, (int)offsetPx, (int)value) ? 1 : 0;
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK) {
                    if (value8 != 0) {
                        this.customGuiTextField3.setText("");
                        this.hasConfigPanel = false;
                        return;
                    }
                    this.customGuiTextField3.mouseClicked(offsetPx, value, value2);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE) {
                    this.customGuiTextField3.handleIndex(offsetPx, value, value2);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.TYPE) {
                    if (value3 == 28) {
                        ModernConfigCard zDClass0313 = (ModernConfigCard)ZeroDayClient.guiModernGuiModern.lookupMap.get(this.customGuiTextField3.getText());
                        if (zDClass0313 != null) {
                            zDClass0313.updateState2();
                        } else {
                            ModernConfigCard zDClass0314 = ZeroDayClient.guiModernGuiModern.resolveModernConfigCard2(GuiFalseZeroDevelop.resolveFile((String)this.customGuiTextField3.getText()));
                            zDClass0314.updateState2();
                        }
                        this.customGuiTextField3.setText("");
                        this.hasConfigPanel = false;
                        return;
                    }
                    this.customGuiTextField3.textboxKeyTyped(c, value3);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                    this.customGuiTextField3.renderOverlay();
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                    float amountF137;
                    float amountF138;
                    float amountF139;
                    float amountF140;
                    float amountF141;
                    float amountF142;
                    float amountF143;
                    float amountF144;
                    float amountF145;
                    float amountF146;
                    String str17;
                    this.customGuiTextField3.handleAngle(amountF9 + amountF7 * 2.0f + 1.0f, amountF6 + amountF7 - 2.0f, minVal - amountF7 * 2.0f - amountF7 * 2.0f - 2.0f, 22.0f);
                    this.customGuiTextField3.renderIndex2(offsetPx, value, output, false, false);
                    this.customGuiTextField3.setLabelText("Name");
                    
                    float amountF147 = output;
                    float amountF148 = 8.0f;
                    float amountF149 = 41.0f;
                    float amountF150 = 7.0f;
                    float amountF151 = 7.0f;
                    float amountF152 = 0.5f;
                    float amountF153 = 7.5f;
                    float amountF154 = amountF6 + 4.0f + 4.0f;
                    float amountF155 = amountF9 + minVal - amountF136 - amountF7;
                    String str18 = "ui/browser_actions.png";
                    if (value8 != 0) {
                        str17 = str18;
                        amountF146 = amountF155;
                        amountF145 = amountF154;
                        amountF144 = amountF153;
                        amountF143 = amountF152;
                        amountF142 = amountF151;
                        amountF141 = amountF150;
                        amountF140 = amountF149;
                        amountF139 = amountF148;
                        amountF138 = amountF147;
                        amountF137 = 0.7f;
                    } else {
                        str17 = str18;
                        amountF146 = amountF155;
                        amountF145 = amountF154;
                        amountF144 = amountF153;
                        amountF143 = amountF152;
                        amountF142 = amountF151;
                        amountF141 = amountF150;
                        amountF140 = amountF149;
                        amountF139 = amountF148;
                        amountF138 = amountF147;
                        amountF137 = 1.0f;
                    }
                    Render2DUtil.renderString3((String)str17, (float)amountF146, (float)amountF145, (float)amountF144, (float)amountF143, (float)amountF142, (float)amountF141, (float)amountF140, (float)amountF139, (float)(amountF138 * amountF137), (boolean[])new boolean[]{true});
                }
            }
            this.configPanel.renderPos2 = amountF3;
            this.configPanel.guiSlideAnimationTimer.renderPos = this.configPanel.renderPos2 - amountF13;
            this.configPanel.guiSlideAnimationTimer.renderPos2 = amountF14;
            if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                this.configPanel.guiSlideAnimationTimer.updateState2();
            }
            if (inner2 == GuiRender2DUtilScreen$StateType.DRAW && enabled2) {
                this.configPanel.guiSlideAnimationTimer.updateState();
            }
            amountF9 = Math.max(0.0f, Math.min(1.0f, 1.0f - (this.configPanel.guiSlideAnimationTimer.getAngle3() - (this.configPanel.guiSlideAnimationTimer.renderPos + 1.0E-5f)) / this.configPanel.guiSlideAnimationTimer.renderPos2 - 1.0f));
            int value65 = Render2DUtil.transformIndex3((int)value18, (float)(amountF4 * output * amountF9));
            GlStateManager.disableAlpha();
            
            Render2DUtil.a_((float)180.0f, (float)amountF5, (float)amountF15);
            GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            Render2DUtil.renderString3((String)"ui/shadow_bar.png", (float)(amountF5 - value14), (float)(amountF15 - amountF12 - amountF), (float)0.0f, (float)0.0f, (float)value14, (float)amountF12, (float)510.5f, (float)amountF12, (float)output, (boolean[])new boolean[]{true});
            Render2DUtil.b_((float)180.0f, (float)amountF5, (float)amountF15);
            this.processDouble8(amountF5, amountF15 + 10.0f + amountF13 * amountF4, amountF5 + value14, amountF15 + 10.0f + amountF13 * amountF4 + 18.0f, value16, value16, value65, value65);
            GuiModernClickGui.processFloat6((float)amountF5, (float)(amountF15 + 28.0f + amountF13 * amountF4), (float)value14, (float)2.0f, (int)value65);
            if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
                HudRendererMinecraftUtil.renderOverlay2();
                GlStateManager.popMatrix();
            }
            ++value15;
            amountF5 = (float)this.width / 2.0f - 100.0f;
            amountF15 = this.height - 24;
            float amountF156 = 200.0f;
            amountF4 = 20.0f;
            this.customGuiTextField2.handleAngle(amountF5, amountF15, amountF156, amountF4);
            this.customGuiTextField2.setLabelText("Search ZeroDay");
            this.customGuiTextField2.handleIndex2(offsetPx, value, output);
            if (this.customGuiTextField2.isFocused()) {
                hasMode = true;
            }
            if (this.customGuiTextField2.getText().isEmpty()) break block356;
            String str19 = this.customGuiTextField2.getText();
            List<Module> list = ZeroDayClient.modules.stream().filter(module5 -> GuiModernClickGui.canAcceptString2(str19, module5)).sorted(Comparator.comparingInt(module6 -> GuiModernClickGui.resolveIndex(str19, module6))).limit(4L).collect(Collectors.toList());
            int value66 = 0;
            int value67 = 0;
            int value68 = 32;
            for (Module module3 : list) {
                float amountF157;
                float amountF158;
                float amountF159;
                int count;
                int value69;
                block359: {
                    block358: {
                        float amountF160;
                        float amountF161;
                        block357: {
                            value69 = list.size() > value67 + 1 ? customFontRenderer.resolveList(((Module)list.get(value67 + 1)).getDescription(), (double)amountF156).size() : 0;
                            count = customFontRenderer.resolveList(module3.getDescription(), (double)amountF156).size();
                            amountF11 = value66 == 0 && count > 1 ? count * (customFontRenderer.getHeight() + 2) + 23 - value68 : 0;
                            amountF161 = value66;
                            amountF160 = amountF15;
                            if (value66 != 0) break block357;
                            amountF159 = amountF160;
                            amountF158 = amountF161;
                            if (count <= 1) break block358;
                            amountF157 = amountF11 + (float)value68;
                            break block359;
                        }
                        amountF159 = amountF160;
                        amountF158 = amountF161;
                    }
                    amountF157 = value68;
                }
                amountF10 = amountF159 - (amountF158 + amountF157);
                float amountF162 = 3.0f;
                GlStateManager.disableAlpha();
                Render2DUtil.renderAngle5((float)(amountF5 - amountF162), (float)(amountF10 - 1.0f - amountF162), (float)(amountF156 + amountF162 * 2.0f), (float)((float)(customFontRenderer2.getHeight() + count * (customFontRenderer.getHeight() + 2) + 4) + amountF162 * 2.0f), (float)output);
                value66 = (int)((float)value66 + ((float)(customFontRenderer2.getHeight() + value69 * (customFontRenderer.getHeight() + 2) + 12) + amountF11));
                ++value67;
            }
            value66 = 0;
            value67 = 0;
            value68 = 32;
            int value70 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, amountF5 / (float)this.width)));
            int value71 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, (amountF5 + amountF156) / (float)this.width)));
            for (Module module4 : list) {
                boolean enabled70;
                float amountF163;
                float amountF164;
                int value72;
                block363: {
                    float amountF165;
                    AnimationTimer animationTimer;
                    block366: {
                        AnimationTimer animationTimer38;
                        block365: {
                            AnimationTimer animationTimer39;
                            block364: {
                                float amountF166;
                                float amountF167;
                                float amountF168;
                                block362: {
                                    block361: {
                                        float amountF169;
                                        float amountF170;
                                        block360: {
                                            amountF10 = amountF11 = 1.0f;
                                            value72 = Render2DUtil.transformIndex3((int)rgbColor, (float)amountF10);
                                            value13 = list.size() > value67 + 1 ? customFontRenderer.resolveList(((Module)list.get(value67 + 1)).getDescription(), (double)amountF156).size() : 0;
                                            value12 = customFontRenderer.resolveList(module4.getDescription(), (double)amountF156).size();
                                            amountF164 = value66 == 0 && value12 > 1 ? value12 * (customFontRenderer.getHeight() + 2) + 23 - value68 : 0;
                                            amountF170 = value66;
                                            amountF169 = amountF15;
                                            if (value66 != 0) break block360;
                                            amountF168 = amountF169;
                                            amountF167 = amountF170;
                                            if (value12 <= 1) break block361;
                                            amountF166 = amountF164 + (float)value68;
                                            break block362;
                                        }
                                        amountF168 = amountF169;
                                        amountF167 = amountF170;
                                    }
                                    amountF166 = value68;
                                }
                                elapsedMs = amountF168 - (amountF167 + amountF166);
                                amountF163 = 3.0f;
                                enabled70 = GuiModernClickGui.checkFloat2((float)(amountF5 - amountF163), (float)(elapsedMs - 1.0f - amountF163), (float)(amountF156 + amountF163 * 2.0f), (float)((float)(customFontRenderer2.getHeight() + value12 * (customFontRenderer.getHeight() + 2) + 4) + amountF163 * 2.0f), (int)offsetPx, (int)value);
                                if (inner2 != GuiRender2DUtilScreen$StateType.TICK) break block363;
                                animationTimer38 = animationTimer39 = module4.animationTimer5;
                                if (!enabled70) break block364;
                                animationTimer = animationTimer39;
                                if (!module4.isActive6()) break block365;
                                amountF165 = 0.9f;
                                break block366;
                            }
                            animationTimer = animationTimer38 = animationTimer39;
                        }
                        if (enabled70) {
                            animationTimer = animationTimer38;
                            amountF165 = 0.4f;
                        } else {
                            animationTimer = animationTimer38;
                            amountF165 = module4.isActive6() ? 0.8f : 0.0f;
                        }
                    }
                    animationTimer.interpolate(amountF165, 2.0f);
                }
                if (enabled70 && inner2 == GuiRender2DUtilScreen$StateType.CLICK) {
                    if (value2 == 0) {
                        module4.toggle();
                        return;
                    }
                    if (value2 == 1) {
                        List list3 = !this.customGuiTextField.getText().isEmpty() ? module4.getCategory().getList().stream().filter(this::canAcceptModule).collect(Collectors.toList()) : module4.getCategory().getList();
                        boolean enabled71 = module4.active11 = !module4.active11;
                        if (module4.active11) {
                            module4.getCategory().active = true;
                            module4.getCategory().guiSlideAnimationTimer.animationTimer2 = module4.getCategory().guiSlideAnimationTimer.renderPos2 * (float)list3.indexOf(module4);
                        } else {
                            module4.getCategory().guiSlideAnimationTimer.animationTimer2 = 0.0f;
                        }
                        return;
                    }
                }
                amountF9 = amountF5 - amountF163;
                float amountF171 = elapsedMs - 1.0f - amountF163;
                Render2DUtil.handleAngle2((float)amountF9, (float)amountF171, (float)(amountF156 + amountF163 * 2.0f), (float)((float)(customFontRenderer2.getHeight() + value12 * (customFontRenderer.getHeight() + 2) + 4) + amountF163 * 2.0f), (int)Render2DUtil.transformIndex3((int)value18, (float)amountF10));
                if ((double)(output * module4.animationTimer5.getOutput()) > 0.005) {
                    this.processDouble8(amountF9, amountF171, amountF9 + amountF156 + amountF163 * 2.0f, amountF171 + (float)customFontRenderer2.getHeight() + (float)(value12 * (customFontRenderer.getHeight() + 2)) + 4.0f + amountF163 * 2.0f, Render2DUtil.transformIndex3((int)value70, (float)(output * module4.animationTimer5.getOutput())), Render2DUtil.transformIndex3((int)value71, (float)(output * module4.animationTimer5.getOutput())), Render2DUtil.transformIndex3((int)value70, (float)(output * module4.animationTimer5.getOutput())), Render2DUtil.transformIndex3((int)value71, (float)(output * module4.animationTimer5.getOutput())));
                }
                Render2DUtil.renderString3((String)module4.getCategory().clickguicategorysText, (float)amountF5, (float)(elapsedMs + (float)customFontRenderer2.getHeight() / 2.0f - module4.getCategory().height / 5.0f - 1.0f), (float)0.0f, (float)0.0f, (float)(module4.getCategory().assetsMinecraftField / 2.5f), (float)(module4.getCategory().height / 2.5f), (float)(module4.getCategory().assetsMinecraftField / 2.5f), (float)(module4.getCategory().height / 2.5f), (float)(output * amountF10), (boolean[])new boolean[]{false});
                customFontRenderer2.resolveIndex8(module4.getName(), amountF5 + 12.0f, elapsedMs, value72);
                GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                if (module4.getKeyBind() != 0) {
                    String str20 = this.resolveString(module4.getKeyBind());
                    FontManager.customFontRenderer29.resolveIndex8(str20, amountF5 + amountF156 - FontManager.customFontRenderer29.getStringWidth(str20), elapsedMs, value72);
                    if (module4.settings.size() - 2 > 0) {
                        String str21 = String.valueOf(module4.settings.size() - 2);
                        amountF8 = amountF5 + amountF156 - FontManager.customFontRenderer29.getStringWidth(str21) - FontManager.customFontRenderer29.getStringWidth(str20) - 15.5f;
                        
                        Render2DUtil.handleAngle2((float)(amountF5 + amountF156 - FontManager.customFontRenderer29.getStringWidth(str20) - 4.0f), (float)(elapsedMs - 1.0f), (float)0.5f, (float)((float)FontManager.customFontRenderer29.getHeight() + 0.5f), (int)Render2DUtil.transformIndex3((int)value72, (float)0.5f));
                        Render2DUtil.renderString3((String)"clickgui/component/gear.png", (float)amountF8, (float)(elapsedMs - 1.0f), (float)0.0f, (float)0.0f, (float)6.5f, (float)6.5f, (float)6.5f, (float)6.5f, (float)(output * amountF10), (boolean[])new boolean[]{false});
                        FontManager.customFontRenderer29.resolveIndex8(str21, amountF8 + 8.0f, elapsedMs, value72);
                    }
                } else if (module4.settings.size() - 2 > 0) {
                    String str22 = String.valueOf(module4.settings.size() - 2);
                    float amountF172 = amountF5 + amountF156 - FontManager.customFontRenderer29.getStringWidth(str22) - 7.5f;
                    
                    Render2DUtil.renderString3((String)"clickgui/component/gear.png", (float)amountF172, (float)(elapsedMs - 1.0f), (float)0.0f, (float)0.0f, (float)6.5f, (float)6.5f, (float)6.5f, (float)6.5f, (float)(output * amountF10), (boolean[])new boolean[]{false});
                    FontManager.customFontRenderer29.resolveIndex8(str22, amountF172 + 8.0f, elapsedMs, value72);
                }
                customFontRenderer.resolveAngle3(module4.getDescription(), amountF5, elapsedMs + 12.0f, (double)amountF156, Render2DUtil.transformIndex3((int)value72, (float)0.75f), (float)(customFontRenderer.getHeight() + 2), 3, new GuiFeaturesHelper() { @Override public void renderString(String str, float xPos, float yPos, int col) { GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f); customFontRenderer.resolveIndex8(str, xPos, yPos, col); } });
                value66 = (int)((float)value66 + ((float)(customFontRenderer2.getHeight() + value13 * (customFontRenderer.getHeight() + 2) + 12) + amountF164));
                ++value67;
            }
        }
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        if (inner2 == GuiRender2DUtilScreen$StateType.CLICK) {
            this.customGuiTextField2.mouseClicked(offsetPx, value, value2);
        }
        if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE) {
            this.customGuiTextField2.handleIndex(offsetPx, value, value2);
        }
        if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
            this.customGuiTextField2.renderOverlay();
        }
        if (inner2 == GuiRender2DUtilScreen$StateType.TYPE) {
            this.customGuiTextField2.textboxKeyTyped(c, value3);
        }
        if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
            this.animationTimer4.interpolate((float)(module != null || zDClass031 != null ? 1 : 0), 2.0f);
        }
        if ((this.module != null || this.modernConfigCard2 != null) && clickGUI.tooltipsSetting.isActive() && this.animationTimer4.getOutput() > 0.001f) {
            List<String> list = customFontRenderer.resolveList(this.modernConfigCard2 != null ? this.modernConfigCard2.timestampMs : this.module.getDescription(), clickGUI.panelWidthSetting.getValue());
            amountF = (float)list.stream().mapToDouble(str23 -> GuiModernClickGui.resolveDistance(customFontRenderer, str23)).sorted().max().getAsDouble();
            float amountF173 = list.size() * (customFontRenderer.getHeight() + 2);
            float amountF174 = 4.0f;
            float amountF175 = offsetPx - 16;
            float amountF176 = value + 18;
            if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                this.animationTimer5.interpolate(amountF, 2.0f);
                this.animationTimer.interpolate(amountF173, 2.0f);
            }
            GlStateManager.disableAlpha();
            GlStateManager.enableBlend();
            
            Render2DUtil.renderString2((String)"theme-assets/Jello/CompassShadow.png", (float)(amountF175 - (amountF + amountF174 * 2.0f) / 4.0f), (float)(amountF176 - (amountF173 + amountF174 * 2.0f - 3.0f) / 2.0f), (float)((amountF + amountF174 * 2.0f) * 1.5f), (float)((amountF173 + amountF174 * 2.0f - 3.0f) * 2.0f), (float)(output * this.animationTimer4.getOutput()), (boolean[])new boolean[0]);
            HudRendererMinecraftUtil.renderFlag2((boolean)false);
            int value73 = Render2DUtil.transformIndex((int)value6, (int)value5, (int)value4, (float)Math.min(1.0f, Math.max(0.0f, amountF175 / (float)this.width)));
            int value74 = Render2DUtil.transformIndex3((int)value73, (float)(this.animationTimer4.getOutput() / 2.0f * output));
            
            GlStateManager.pushMatrix();
            Render2DUtil.a_((float)180.0f, (float)(amountF175 + 4.5f + 3.0f), (float)(amountF176 - 3.0f));
            GlStateManager.enableAlpha();
            KillAuraChestESP.renderIndex((int)value73);
            Render2DUtil.renderString((String)"clickgui/component/expand.png", (float)(amountF175 - 8.0f), (float)(amountF176 - 6.5f), (float)0.0f, (float)0.0f, (float)9.0f, (float)5.8f, (float)9.0f, (float)6.0f, (boolean[])new boolean[]{true});
            GlStateManager.popMatrix();
            
            GuiModernClickGui.processFloat6((float)amountF175, (float)amountF176, (float)(this.animationTimer5.getOutput() + amountF174 * 2.0f), (float)(this.animationTimer.getOutput() + amountF174 * 2.0f - 3.0f), (int)value73);
            HudRendererMinecraftUtil.renderFlag4((boolean)true);
            EntityRendererExt.renderAngle2((float)0.0f, (float)0.0f, (float)this.width, (float)this.height, (float)(1 + (int)(14.0f * this.animationTimer4.getOutput() * output)), (float)1.0f, (float)0.0f);
            HudRendererMinecraftUtil.renderOverlay2();
            GlStateManager.pushMatrix();
            Render2DUtil.a_((float)180.0f, (float)(amountF175 + 4.5f + 3.0f), (float)(amountF176 - 3.0f));
            KillAuraChestESP.renderIndex((int)value74);
            Render2DUtil.renderString((String)"clickgui/component/expand.png", (float)(amountF175 - 8.0f), (float)(amountF176 - 6.0f), (float)0.0f, (float)0.0f, (float)9.0f, (float)5.8f, (float)9.0f, (float)6.0f, (boolean[])new boolean[]{true});
            GlStateManager.popMatrix();
            HudRendererMinecraftUtil.renderFlag2((boolean)true);
            this.processDouble8(amountF175, amountF176, amountF175 + this.animationTimer5.getOutput() + amountF174 * 2.0f, amountF176 + this.animationTimer.getOutput() + amountF174 * 2.0f - 3.0f, value74, value74, value74, value74);
            HudRendererMinecraftUtil.renderFlag4((boolean)true);
            customFontRenderer.resolveAngle7(this.modernConfigCard2 != null ? this.modernConfigCard2.timestampMs : this.module.getDescription(), amountF175 + amountF174, amountF176 + amountF174 + 0.5f, clickGUI.panelWidthSetting.getValue(), Render2DUtil.transformIndex3((int)rgbColor, (float)this.animationTimer4.getOutput()), (float)(customFontRenderer.getHeight() + 2), new GuiFeaturesHelper() { @Override public void renderString(String str, float xPos, float yPos, int col) { GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f); customFontRenderer.resolveIndex8(str, xPos, yPos, col); } });
            HudRendererMinecraftUtil.renderOverlay2();
        }
        if (inner2 == GuiRender2DUtilScreen$StateType.TYPE && (value3 == 57 || value3 == 33) && GuiModernClickGui.isCtrlKeyDown()) {
            this.updateState4();
            this.hasKeyBind = !this.hasKeyBind;
            this.customGuiTextField.setFocused(this.hasKeyBind);
            this.customGuiTextField.setText("");
            return;
        }
        if (this.animationTimer3.getOutput() > 0.001f) {
            float amountF177 = 150.0f * this.animationTimer3.getOutput();
            amountF = 2.0f;
            float amountF178 = (float)this.width / 2.0f - amountF177 / 2.0f;
            float amountF179 = (float)this.height / 2.0f - amountF / 2.0f;
            this.customGuiTextField.renderPos = amountF178;
            this.customGuiTextField.renderPos3 = amountF179;
            this.customGuiTextField.handleAngle(amountF178, amountF179, amountF177, amountF + 18.0f);
            FontManager.customFontRenderer24.resolveIndex("Search", amountF178, amountF179 - (float)FontManager.customFontRenderer24.getHeight(), Render2DUtil.transformIndex3((int)rgbColor, (float)this.animationTimer3.getOutput()));
            if (inner2 == GuiRender2DUtilScreen$StateType.TICK) {
                this.customGuiTextField.renderOverlay();
            }
            if (this.hasKeyBind) {
                if (inner2 == GuiRender2DUtilScreen$StateType.CLICK) {
                    this.customGuiTextField.mouseClicked(offsetPx, value, value2);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.RELEASE) {
                    this.customGuiTextField.handleIndex(offsetPx, value, value2);
                }
                if (inner2 == GuiRender2DUtilScreen$StateType.TYPE) {
                    this.customGuiTextField.textboxKeyTyped(c, value3);
                    for (Category category : this.modulePanels) {
                        category.guiSlideAnimationTimer.resetState();
                    }
                }
            }
            this.customGuiTextField.handleIndex2(offsetPx, value, output * this.animationTimer3.getOutput());
        }
        if (inner2 == GuiRender2DUtilScreen$StateType.CLICK) {
            this.modernConfigCard = null;
            this.timerUtil.reset();
            this.modernConfigCard3 = null;
        }
        hasMode = enabled;
        if (inner2 == GuiRender2DUtilScreen$StateType.DRAW) {
            GuiZeroCustomUtil.renderGuiScreen((GuiScreen)this, (float)output);
            GuiModernClickGui.processFloat5((float)((float)this.width / 2.0f), (float)((float)this.height / 2.0f), (float)amountF2);
        }
    }

    public boolean isActive() {
        CustomGuiTextField[] customGuiTextFieldArray = this.customGuiTextFieldArray;
        int length = this.customGuiTextFieldArray.length;
        int value = 0;
        while (value < length) {
            CustomGuiTextField customGuiTextField = customGuiTextFieldArray[value];
            if (customGuiTextField.isFocused()) {
                return true;
            }
            ++value;
        }
        return false;
    }

    private void updateState2() {
        
        if (label != null && !label.trim().isEmpty()) {
            this.updateString(label);
            label = null;
        }
    }

    private static final int resolveIndex(String str, Module module) {
        int value = module.getName().toLowerCase().indexOf(str.toLowerCase());
        return value == -1 ? 999 : value;
    }

    public void updateState3() {
        for (Module module : ZeroDayClient.modules) {
            module.keybindSetting.active = false;
        }
    }

    private boolean canAcceptModernConfigCard(ModernConfigCard zDClass031) {
        
        return zDClass031.name.toLowerCase().contains(this.customGuiTextField.getText().toLowerCase());
    }

    private static final void handleList(List list, Category category) {
        boolean enabled = list.add(new GuiModernDataModel(category.nameText, category.factor, category.factor3, category.active));
    }

    public void keyTyped(char c, int keyCode) {
        
        super.keyTyped(c, keyCode);
    }

    public boolean isActive2() {
        for (Module module : ZeroDayClient.modules) {
            if (!module.keybindSetting.isActive()) continue;
            return true;
        }
        return false;
    }

    private static final double resolveDistance(CustomFontRenderer customFontRenderer, String str) {
        
        return customFontRenderer.getStringWidth(str);
    }

    public void syncStorage() {
        
        try {
            Files.write(ZeroDayClient.configFile4.toPath(), this.getString().getBytes(), new OpenOption[0]);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    static {
        executorService = Executors.newFixedThreadPool(3);
    }

    public String resolveString(int value) {
        switch (value) {
            case 0: {
                return "";
            }
            case 41: {
                return "`";
            }
            case 2: {
                return "!";
            }
            case 3: {
                return "@";
            }
            case 4: {
                return "#";
            }
            case 5: {
                return "$";
            }
            case 6: {
                return "%";
            }
            case 7: {
                return "^";
            }
            case 8: {
                return "&";
            }
            case 9: {
                return "*";
            }
            case 10: {
                return "(";
            }
            case 11: {
                return ")";
            }
            case 12: {
                return "-";
            }
            case 13: {
                return "=";
            }
            case 26: {
                return "[";
            }
            case 27: {
                return "]";
            }
            case 43: {
                return "\\";
            }
            case 39: {
                return ";";
            }
            case 40: {
                return "'";
            }
            case 51: {
                return ",";
            }
            case 52: {
                return ".";
            }
            case 53: {
                return "/";
            }
        }
        return Keyboard.getKeyName((int)value);
    }

    private void syncStorage2() {
        
        
        
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(System.getProperty("user.home"), "Downloads"));
        jFileChooser.requestFocus();
        jFileChooser.setFileFilter(new FileFilter() {
            @Override
            public String getDescription() {
                return "ZeroDay Config File (*.json)";
            }
            @Override
            public boolean accept(File file) {
                if (file.isDirectory()) return true;
                String lower = file.getName().toLowerCase();
                return lower.endsWith(".json") || lower.endsWith(".txt");
            }
        });
        int value = jFileChooser.showOpenDialog(jFileChooser);
        if (value == 0) {
            ModernConfigCard zDClass031 = ZeroDayClient.guiModernGuiModern.resolveModernConfigCard(jFileChooser.getSelectedFile());
            if (zDClass031.expanded) {
                GuiZeroCustomUtil.handleString((String)"Configuration Error", (String)"Not a valid config file", (long)5000L, (GuiZeroModeType)GuiZeroModeType.IMPORTANT, (Class[])new Class[0]);
            } else {
                ZeroDayClient.guiModernGuiModern.transformModernConfigCard(zDClass031);
            }
        }
    }

    private boolean canAcceptModule(Module module) {
        
        return module.name.toLowerCase().contains(this.customGuiTextField.getText().toLowerCase());
    }

    private static final boolean canAcceptString2(String str, Module module) {
        if (module.name.toLowerCase().contains(str.toLowerCase())) {
            return true;
        }
        List list = module.settings.stream().filter(setting2 -> GuiModernClickGui.canAcceptString(str, setting2)).collect(Collectors.toList());
        return !list.isEmpty();
    }

    public void updateState4() {
        CustomGuiTextField[] customGuiTextFieldArray = this.customGuiTextFieldArray;
        int length = this.customGuiTextFieldArray.length;
        int value = 0;
        while (value < length) {
            CustomGuiTextField customGuiTextField = customGuiTextFieldArray[value];
            customGuiTextField.setFocused(false);
            ++value;
        }
    }

    public void updateString(String str) {
        
        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
        GuiModernDataHelper zDClass742 = (GuiModernDataHelper)gson.fromJson(str, GuiModernDataHelper.class);
        if (zDClass742.otherPanels == null) {
            return;
        }
        if (zDClass742.modulePanels == null) {
            return;
        }
        for (GuiModernDataModel zDClass741 : zDClass742.otherPanels) {
            if (!zDClass741.name.equals("configs")) continue;
            this.configPanel.renderPos4 = zDClass741.x;
            this.configPanel.renderPos = zDClass741.y;
            this.configPanel.expanded2 = zDClass741.open;
        }
        for (Category category : this.modulePanels) {
            for (GuiModernDataModel zDClass741 : zDClass742.modulePanels) {
                if (!category.nameText.equals(zDClass741.name)) continue;
                category.factor = zDClass741.x;
                category.factor3 = zDClass741.y;
                category.active = zDClass741.open;
            }
        }
    }

    public void updateState5() {
        this.entries4.clear();
    }

    public void syncStorage3() {
        
        try {
            this.updateString(new String(Files.readAllBytes(ZeroDayClient.configFile4.toPath())));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public GuiModernClickGui(GuiScreen guiScreen) {
        
        this.animationTimer2 = new AnimationTimer();
        this.animationTimer4 = new AnimationTimer();
        this.animationTimer = new AnimationTimer();
        this.animationTimer5 = new AnimationTimer();
        this.guiModernHelper = new GuiModernHelper();
        this.animationTimer3 = new AnimationTimer();
        this.customGuiTextField = new CustomGuiTextField(1, this.fontRendererObj, 0.0f, 0.0f, 200.0f, 2.0f);
        this.customGuiTextField3 = new CustomGuiTextField(1, this.fontRendererObj, 0.0f, 0.0f, 200.0f, 2.0f);
        this.customGuiTextField2 = new CustomGuiTextField(1, this.fontRendererObj, 0.0f, 0.0f, 200.0f, 2.0f);
        this.customGuiTextFieldArray = new CustomGuiTextField[]{this.customGuiTextField, this.customGuiTextField3, this.customGuiTextField2};
        this.modulePanels = new CopyOnWriteArrayList<Category>(Arrays.asList(Category.values()));
        this.configPanel = ZeroDayClient.guiModernGuiModern.guiModernConfigsHelper;
        this.timerUtil = new TimerUtil();
        this.expanded2 = true;
        this.guiScreen = guiScreen;
        this.framebuffer = new Framebuffer(GuiModernClickGui.minecraft.displayWidth, GuiModernClickGui.minecraft.displayHeight, true);
        this.framebuffer.setFramebufferColor(0.0f, 0.0f, 0.0f, 0.0f);
        executorService.execute(this::updateState2);
        executorService.execute(GuiModernClickGui::updateState);
    }

    private boolean canAcceptModule2(Module module) {
        
        return module.name.toLowerCase().contains(this.customGuiTextField.getText().toLowerCase());
    }
}

