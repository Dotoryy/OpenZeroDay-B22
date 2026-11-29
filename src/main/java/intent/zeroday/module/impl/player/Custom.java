package intent.zeroday.module.impl.player;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.component.GuiCustomFinishedHelper;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;
import intent.zeroday.util.MibbitHelper;
import intent.zeroday.ui.component.GuiCustomTextureUtil;
import intent.zeroday.ui.component.GuiCustomGuiHelper;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.util.StringUtils;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.opengl.TextureImpl;

public final class Custom extends Module {
   
   public static boolean activeState;
   public static MibbitHelper mibbitHelper;
   public transient List<Custom$AnimationTimerEntry> talktopeopleontheZeroDayDiscordList;
   
   public transient List<Custom$Entry> entries2;
   
   public transient Map<String, String> lookupMap2;
   public transient int count;
   public transient BooleanSetting displayImagesBooleanSetting;
   public transient AnimationTimer animationTimer;

   @Override
   public void onDisable() {
      
      
      activeState = false;
      mibbitHelper.updateState7();
   }

   static {
      activeState = false;
      mibbitHelper = new MibbitHelper(mc.getSession().getUsername());
   }




   public void onRender2D(EventRender2D eventRender2D) {
      
      
      
      
      
      
      
      
      if (!eventRender2D.isPre()) {
         float amountF = 0.0F;
         boolean enabled = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).defaultSetting.getMode().equals("Custom");
         float amountF2 = 24.0F + ZeroDayClient.hudRenderer.animationTimer2.getOutput() * 5.0F + 11.0F;
         boolean matchesType = mc.currentScreen instanceof GuiChat;

         for (Custom$Entry mapEntry : Lists.reverse(this.entries2)) {
            if (amountF
                  > (
                     matchesType
                        ? GuiNewChat.computeIntFromFloat(mc.gameSettings.chatHeightFocused) / 11
                        : GuiNewChat.computeIntFromFloat(mc.gameSettings.chatHeightUnfocused) / 11
                  )
               || !matchesType && mapEntry.timestampMs < System.currentTimeMillis() - 8000L) {
               return;
            }

            if (this.displayImagesBooleanSetting.isActive()) {
               for (String str : mapEntry.entries) {
                  GuiCustomFinishedHelper guiCustomFinishedHelper = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(str);
                  float[] floatValArr = GuiCustomTextureUtil.resolveAngleArray2(guiCustomFinishedHelper.getTexture());
                  float amountF3 = floatValArr[1];
                  amountF += (amountF3 + 3.0F) / 11.0F;
               }
            }

            float amountF4 = matchesType ? 1.0F : (float)Math.max(0L, Math.min(1000L, mapEntry.timestampMs - (System.currentTimeMillis() - 7000L))) / 1000.0F;
            int rgbColor = new Color(1.0F, 1.0F, 1.0F, amountF4).getRGB();
            int rgbColor2 = new Color(0.0F, 0.0F, 0.0F, amountF4 * mc.gameSettings.chatOpacity / 1.8F).getRGB();
            float amountF5 = eventRender2D.scaledResolution.getScaledHeight() - amountF * 11.0F - amountF2;
            String nameText3 = mapEntry.nameText3;
            String str2 = "\u00a76" + mapEntry.nameText2 + "\u00a77: \u00a7r";
            List list = FontManager.customFontRenderer15.resolveList(str2 + nameText3, GuiNewChat.computeIntFromFloat2(mc.gameSettings.chatWidth));
            Gui.processDouble9(0.0, amountF5 + 9.0F, GuiNewChat.computeIntFromFloat2(mc.gameSettings.chatWidth), amountF5 - list.size() * 11 + 9.0F, rgbColor2);

            for (String str3 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (Lists.reverse(list))) {
               amountF5 = eventRender2D.scaledResolution.getScaledHeight() - amountF * 11.0F - amountF2;
               HudRendererMinecraftHelper.renderString4(str3, 3.0F, amountF5, rgbColor, FontManager.customFontRenderer15, enabled);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               amountF++;
            }

            int value = 0;
            int value2 = 0;

            for (String str4 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
               for (Entry mapEntry2 : mapEntry.lookupMap.entrySet()) {
                  int value3 = (Integer)mapEntry2.getKey() + str2.length();
                  int value4 = value3 - value;
                  if (value4 >= 0 && value4 < str4.length()) {
                     GuiCustomFinishedHelper guiCustomFinishedHelper2 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper((String)mapEntry2.getValue());
                     if (guiCustomFinishedHelper2.byteValArray2 != null) {
                        FontManager.customFontRenderer15.resolveIndex10("", 1.0F, 1.0F, -1);
                        TextureImpl.bindNone();
                        GL11.glEnable(3042);
                        GL11.glDisable(3008);
                        GuiCustomTextureUtil.renderAngle4(
                           3 + HudRendererMinecraftHelper.resolveIndex(str4.substring(0, value4), FontManager.customFontRenderer15, enabled) - 1,
                           amountF5 - 1.0F + value2 * 11,
                           11.0F,
                           11.0F,
                           guiCustomFinishedHelper2.getTexture(),
                           rgbColor
                        );
                        GL11.glEnable(3008);
                     }
                  }
               }

               value2++;
               value += str4.length() - 2;
            }

            if (this.displayImagesBooleanSetting.isActive()) {
               for (String str5 : mapEntry.entries) {
                  GuiCustomFinishedHelper guiCustomFinishedHelper3 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(str5);
                  if (guiCustomFinishedHelper3.byteValArray2 != null) {
                     TextureImpl.bindNone();
                     GL11.glEnable(3042);
                     GL11.glDisable(3008);
                     GuiCustomTextureUtil.renderAngle3(3.0F, amountF5 + 11.0F, 0.0F, 0.0F, guiCustomFinishedHelper3.getTexture(), rgbColor);
                     GL11.glEnable(3008);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      ArrayList list = new ArrayList();
      this.animationTimer.interpolate(!this.talktopeopleontheZeroDayDiscordList.stream().filter((java.util.function.Predicate<intent.zeroday.module.impl.player.Custom$AnimationTimerEntry>) Custom::canAcceptCustomAnimationTimerEntry).collect(Collectors.toList()).isEmpty() ? 1 : 0, 2.0F);

      for (Custom$AnimationTimerEntry animationTimerEntry : this.talktopeopleontheZeroDayDiscordList) {
         animationTimerEntry.animationTimer.interpolate(animationTimerEntry.active ? 0 : 1, 2.0F);
         if (animationTimerEntry.timerUtil.hasTimeElapsed(10000L, false)) {
            animationTimerEntry.active = true;
         }

         if (animationTimerEntry.active && animationTimerEntry.animationTimer.getOutput() < 0.05) {
            list.add(animationTimerEntry);
         }
      }

      this.talktopeopleontheZeroDayDiscordList.removeAll(list);
   }

   private static final boolean canAcceptCustomAnimationTimerEntry(Custom$AnimationTimerEntry animationTimerEntry2) {
      return !animationTimerEntry2.active;
   }

   public void handleString(String str, String str2, String str3, String str4, String stripControlCodes) {
      
      if (!stripControlCodes.startsWith("(")) {
         if (!stripControlCodes.contains(":")) {
            return;
         }

         String stripControlCodes2 = StringUtils.stripControlCodes(stripControlCodes.split(":")[0]);
         stripControlCodes = StringUtils.stripControlCodes(stripControlCodes);

         for (Custom$AnimationTimerEntry animationTimerEntry3 : this.talktopeopleontheZeroDayDiscordList) {
            if (animationTimerEntry3.nameText.equals(stripControlCodes2)) {
               animationTimerEntry3.active = true;
               break;
            }
         }

         Custom$Entry mapEntry = new Custom$Entry();
         
         mapEntry.nameText2 = stripControlCodes2;
         
         String str5 = "(https:\\/\\/cdn.discordapp.com\\/emojis\\/[0-9]{1,}\\.[A-z]{3})";
         Pattern pattern = Pattern.compile(str5);
         Matcher matcher2 = pattern.matcher(stripControlCodes);
         int value = 0;

         while (matcher2.find()) {
            String group = matcher2.group(1);
            mapEntry.lookupMap.put(matcher2.start() - value - stripControlCodes2.length() - 2, group);
            value += group.length() - 3;
            stripControlCodes = stripControlCodes.replace(group, "   ");
         }

         str5 = "(https:\\/\\/media.discordapp.net\\/attachments\\/[0-9]{1,}\\/[0-9]{1,}\\/.{1,}\\.[A-z]{3})";
         pattern = Pattern.compile(str5);
         matcher2 = pattern.matcher(stripControlCodes);

         while (matcher2.find()) {
            String group2 = matcher2.group(1);
            if (group2.endsWith("png") || group2.endsWith("jpg") || group2.endsWith("gif") || group2.endsWith("jpeg")) {
               mapEntry.entries.add(group2);
               stripControlCodes = stripControlCodes.replace(group2, "");
            }
         }

         mapEntry.nameText3 = stripControlCodes.substring(stripControlCodes2.length() + 2);
         this.entries2.add(mapEntry);
         if (this.entries2.size() > 50) {
            this.entries2.remove(0);
         }
      } else {
         stripControlCodes = stripControlCodes.substring(1, stripControlCodes.length() - 1);

         for (Custom$AnimationTimerEntry animationTimerEntry4 : this.talktopeopleontheZeroDayDiscordList) {
            if (animationTimerEntry4.nameText.equals(stripControlCodes)) {
               animationTimerEntry4.active = false;
               animationTimerEntry4.timerUtil.reset();
               return;
            }
         }

         this.talktopeopleontheZeroDayDiscordList.add(new Custom$AnimationTimerEntry(stripControlCodes));
      }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      if (eventNetworkPacket.getPacket() instanceof C01PacketChatMessage) {
         String message = ((C01PacketChatMessage)eventNetworkPacket.getPacket()).getMessage();
         if (message.startsWith("!") || message.startsWith("#") || message.startsWith("@")) {
            mibbitHelper.handleString35(mibbitHelper.a6ue5986uebtyText, mc.session.getUsername() + ": " + message.substring(1));
            Custom$Entry mapEntry = new Custom$Entry();
            mapEntry.nameText2 = mc.session.getUsername();
            mapEntry.nameText3 = message.substring(1);
            this.entries2.add(mapEntry);
            if (this.entries2.size() > 50) {
               this.entries2.remove(0);
            }

            eventNetworkPacket.setCancelled(true);
         }
      }
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      mibbitHelper.updateState8();
   }

   

   public Custom() {
      super("Discord", "Talk to people on the ZeroDay Discord.", 0, -16640, Category.PLAYER);
      
      
      
      this.talktopeopleontheZeroDayDiscordList = new CopyOnWriteArrayList<>();
      this.animationTimer = new AnimationTimer();
      this.lookupMap2 = new HashMap<>();
      this.entries2 = new CopyOnWriteArrayList<>();
      this.displayImagesBooleanSetting = new BooleanSetting("Display Images", true, this);
      this.updateState13();
   }

   
}
