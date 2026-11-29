package intent.zeroday.module.impl.meme;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ActionSetting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.screen.GuiMainMenu;
import intent.zeroday.util.TimerUtil;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Speak extends Module {
   public static boolean activeState = false;
   public transient boolean active;
   public transient int enabled2;
   transient List<String> gottagofastgottagofasterfasterfasterList;
   public transient boolean active2;
   public transient BooleanSetting globalSetting;
   public transient NumberSetting msSetting;
   private transient TimerUtil timerUtil;
   public transient ActionSetting editMessagesSetting;
   public transient ModeSetting customSetting;
   transient List<String> keepSoundingList;
   public static CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();

   private static final void updateState2() {
      
      
      mc.displayGuiScreen(new GuiMainMenu(mc.currentScreen));
   }

   public List getList() {
      
      return this.customSetting.getMode().equals("Meme")
         ? this.gottagofastgottagofasterfasterfasterList
         : (this.customSetting.getMode().equals("Ban") ? this.keepSoundingList : copyOnWriteArrayList);
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         this.setDisplayName("Speak \u00a77" + this.customSetting.getMode() + (this.globalSetting.isEnabled() ? " | Global" : ""));
         if (this.timerUtil.hasTimeElapsed((long)this.msSetting.getValue(), true)) {
            if (this.enabled2 < this.getList().size() && !this.getList().isEmpty()) {
               ZeroDayClient.updateString(".say " + (this.globalSetting.isEnabled() ? "!" : "") + (String)this.getList().get(this.enabled2));
               this.resetState2();
               this.enabled2++;
            } else if (this.enabled2 >= this.getList().size()) {
               this.enabled2 = 0;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.timerUtil.reset();
   }

   public Speak() {
      super("Speak", "Show those noobs how to talk.", 0, -37376, Category.MEME);
      
      
      
      this.gottagofastgottagofasterfasterfasterList = Arrays.asList(
         "I have osteoperosis!",
         "Here comes dat boi, HE BE ROLLING DOWN DA STREET, HE BE ROLLING TO DA BEAT!",
         "I have crippling depression!",
         "WOMBO COMBO oooooOOOHHHH OOOOoooHHH COMBO WOMBO WOMBO COMBO",
         "He need some MILK!!",
         "What is up DramaAlert Nation, I'm your host, Killer KEEMSTAARRRR!!",
         "These excellent memes are brought to you by ZeroDay's MemeSpeak Module!!!!",
         "Trolololololololo looololoooo ta ta ta ta",
         "The 2 to the 1 and the 1 to the 3 I like....",
         "And then I said, \"At least my chin isn't like Leafy's, WAUAHAHAHHAHAHHA!!!!\"",
         "If you are salty or triggered whatsoever, then you just made my day!",
         "You're all little nubelets, I'm mining diamonds when you're punching wood. NOOOB",
         "My memez are too dqnk to handle m80s",
         "VAPE NATIOONNNN",
         "My emoji game is too strong, like Russia",
         "Oh Baby A TRIPLE!!",
         "I'm using Wurst, how about you?",
         "Do you think it's safe to open rat.exe?",
         "Yeeee",
         "Omikron is totally not a virus lool",
         "Gotta do the cooking by the book, you know you can't be laazzyyy!",
         "Have you ever caught a good guy, like a real, super hero",
         "I'm sure Wurst by far is the best client in existence",
         "Did you know my main IGN is thelegend27? I'm not kidding either",
         "Gotta go fast, gotta go faster faster faster..."
      );
      this.keepSoundingList = Arrays.asList(
         "Are you thinking, 'HAX NOOB' right now?",
         "if you are, then lol",
         "the thing is, I have lots of alts, and by lots.. I mean lots",
         "the other thing I have, is my handy dandy VPN, to help me bypass IP bans",
         "regardless, I've never been BANNED before and probably never will be",
         "nomatter what, I'll never truly be 'BANNED'",
         "So keep on sounding like a 5 year old and say, 'HAX NOOB'"
      );
      this.timerUtil = new TimerUtil();
      this.customSetting = new ModeSetting("Mode", this, "Meme", "Ban", "Custom");
      this.editMessagesSetting = new ActionSetting("Edit Messages", Speak::updateState2, this);
      this.msSetting = new NumberSetting("Delay", 3500.0, 500.0, 20000.0, 10.0, "ms", this);
      this.globalSetting = new BooleanSetting("Global", false, this);
      this.updateState13();
      copyOnWriteArrayList.clear();
      Speak$1 speak1 = new Speak$1(this);
      speak1.start();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
