package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.SpeedUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;

public final class MurdererFinder extends Module {
   public static boolean activeState = true;
   public static double aiMoveSpeed;
   public static List<String> entries = new ArrayList<>();
   public static List<String> entries2 = new ArrayList<>();
   public static int distanceToEntity;
   public static double coordVal;
   public static String empty = "no";
   public transient BooleanSetting miscItemsSetting;
   public static boolean activeState2 = false;
   public transient BooleanSetting toolsSetting;
   private transient TimerUtil murdererfinderTimerUtil;
   public static double aiMoveSpeed2;

   public MurdererFinder() {
      super("MurdererFinder", "Automatically determine murderer and detective in MurderMystery.", 0, -16640, Category.PLAYER);
      
      
      
      this.murdererfinderTimerUtil = new TimerUtil();
      this.toolsSetting = new BooleanSetting("Tools", true, this);
      this.miscItemsSetting = new BooleanSetting("Misc Items", true, this);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         for (Object target : mc.theWorld.loadedEntityList) {
            EntityPlayer player2;
            if (target instanceof EntityPlayer && (player2 = (EntityPlayer)target).getName() != mc.thePlayer.getName()) {
               if (player2.getHeldItem() != null
                  && (
                     (
                           this.toolsSetting.isEnabled()
                              ? player2.getHeldItem().getItem() instanceof ItemTool || player2.getHeldItem().getItem() instanceof ItemSword
                              : player2.getHeldItem().getItem() instanceof ItemSword
                        )
                        || (
                           this.miscItemsSetting.isEnabled()
                              ? player2.getHeldItem().getItem() instanceof ItemSword
                                 || player2.getHeldItem().getItem() == Items.stick
                                 || player2.getHeldItem().getItem() == Items.blaze_rod
                                 || player2.getHeldItem().getItem() == Items.feather
                                 || player2.getHeldItem().getItem() == Items.carrot_on_a_stick
                                 || player2.getHeldItem().getItem() == Items.bone
                                 || player2.getHeldItem().getItem() == Items.carrot
                                 || player2.getHeldItem().getItem() == Items.golden_carrot
                              : player2.getHeldItem().getItem() instanceof ItemSword
                        )
                  )) {
                  this.setDisplayName("MurdererFinder \u00a77" + player2.getName());
                  entries.add(player2.getName());
                  if (this.murdererfinderTimerUtil.hasTimeElapsed(11000L, true)) {
                     mc.thePlayer.playSound("minecraft:random.orb", 2.0F, 1.0F);
                     ZeroDayClient.updateString2("\u00a7e" + player2.getName() + " \u00a76may be the murderer!");
                  }
               }

               if (player2.getHeldItem() != null && player2.getHeldItem().getItem() instanceof ItemBow) {
                  entries2.add(player2.getName());
                  if (this.murdererfinderTimerUtil.hasTimeElapsed(11000L, true)) {
                     mc.thePlayer.playSound("minecraft:random.bow", 2.0F, 1.0F);
                     ZeroDayClient.updateString2("\u00a7e" + player2.getName() + " \u00a76may be the detective!");
                  }
               }

               if (entries.contains(player2.getName())) {
                  distanceToEntity = (int)mc.thePlayer.getDistanceToEntity(player2);
                  aiMoveSpeed = player2.isSneaking()
                     ? player2.getAIMoveSpeed() * 11.0F
                     : (!player2.onGround ? player2.getAIMoveSpeed() * 48.0F : player2.getAIMoveSpeed() * 43.0F);
                  aiMoveSpeed2 = SpeedUtil.transformDistance3(
                     player2.isSneaking() ? player2.getAIMoveSpeed() * 11.0F : (!player2.onGround ? player2.getAIMoveSpeed() * 48.0F : player2.getAIMoveSpeed() * 43.0F),
                     1
                  );
                  coordVal = SpeedUtil.transformDistance3(distanceToEntity / aiMoveSpeed, 1);
                  if (coordVal > 5.0) {
                     empty = "no";
                  } else if (coordVal > 3.0) {
                     empty = "half";
                  } else if (coordVal > 2.0) {
                     empty = "yes";
                  }
               }
            }
         }

         if (entries.isEmpty()) {
            empty = "no";
            distanceToEntity = 0;
            aiMoveSpeed = 0.0;
            aiMoveSpeed2 = 0.0;
            coordVal = 0.0;
         }

         if (mc.thePlayer.ticksExisted < 5) {
            entries.clear();
            entries2.clear();
            this.setDisplayName("MurdererFinder");
         }
      }
   }

   @Override
   public void onEnable() {
      activeState2 = true;
   }

   @Override
   public void onDisable() {
      
      activeState2 = false;
      super.onDisable();
      entries.clear();
      entries2.clear();
   }

   public double transformDistance(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }
}
