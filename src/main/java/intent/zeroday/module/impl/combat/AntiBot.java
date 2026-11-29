package intent.zeroday.module.impl.combat;

import intent.zeroday.event.impl.EventWorldChange;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldSettings.GameType;

public final class AntiBot extends Module {
   public transient BooleanSetting removeBotsSetting;
   public static List<Entity> entries = new ArrayList<>();
   public transient BooleanSetting adventureCheckSetting;
   public transient ModeSetting oldSetting;
   public static boolean activeState = false;

   @Override
   public void onDisable() {
      activeState = false;
      entries.clear();
   }

   public void updateState2() {
      
      
      
      

      for (Entity entity2 : mc.theWorld.loadedEntityList) {
         if (!GuiPlayerTabOverlay.fetchList().contains(entity2) && entity2 != mc.thePlayer && entity2 instanceof EntityPlayer) {
            EntityPlayer player2 = (EntityPlayer)entity2;
            if ((player2.getHealth() != 20.0F || player2.getName().length() != 10 || player2.getTotalArmorValue() != 0 || player2.isInvisible())
               && player2.getEntityId() != -1337
               && player2.getEntityId() != -69
               && player2.getDistanceToEntity(mc.thePlayer) < 10.0F
               && (
                  !this.adventureCheckSetting.isEnabled()
                     || GuiPlayerTabOverlay.computeNetworkPlayerInfoFromString(player2.getName()) != null
                        && GuiPlayerTabOverlay.computeNetworkPlayerInfoFromString(player2.getName()).getGameType() == GameType.ADVENTURE
               )) {
               this.updateEntity(entity2);
            }
         }
      }
   }

   private Boolean getBoolean() {
      return this.oldSetting.is("Hypixel");
   }

   public void updateEntity(Entity entity3) {
      
      
      if (this.removeBotsSetting.isActive()) {
         mc.theWorld.removeEntity(entity3);
         this.resetState2();
      } else if (!entries.contains(entity3)) {
         entries.add(entity3);
         this.resetState2();
      }
   }

   public AntiBot() {
      super("AntiBot", "Remove cheat detecting entites.", 0, -1113857, Category.COMBAT);
      
      
      
      this.oldSetting = new ModeSetting("Mode", this, "Hypixel", "Gwen", "Old");
      this.adventureCheckSetting = new BooleanSetting("Adventure Check", false, this, this::getBoolean);
      this.removeBotsSetting = new BooleanSetting("Remove Bots", false, this);
      this.updateModuleStateTypeArray(Module$StateType.AAC, Module$StateType.WATCHDOG, Module$StateType.GWEN);
      this.updateState13();
   }

   public void updateState3() {
      
      
      

      for (Object target : mc.theWorld.loadedEntityList) {
         Entity entity4 = (Entity)target;
         if (entity4 instanceof EntityPlayer && mc.thePlayer != entity4) {
            double deltaX = entity4.lastTickPosX - entity4.posX;
            double deltaY = entity4.lastTickPosY - entity4.posY;
            double deltaZ = entity4.lastTickPosZ - entity4.posZ;
            if ((
                  String.valueOf(deltaX).startsWith("1.3333333333333")
                     || String.valueOf(deltaX).startsWith("0.041666666666666")
                     || String.valueOf(deltaX).startsWith("0.083333333333333")
               )
               && deltaY == 0.0) {
               this.updateEntity(entity4);
            }

            if ((
                  String.valueOf(deltaY).startsWith("1.3333333333333")
                     || String.valueOf(deltaY).startsWith("0.041666666666666")
                     || String.valueOf(deltaY).startsWith("0.083333333333333")
               )
               && deltaX == 0.0) {
               this.updateEntity(entity4);
            }

            if ((
                  String.valueOf(deltaZ).startsWith("1.3333333333333")
                     || String.valueOf(deltaZ).startsWith("0.041666666666666")
                     || String.valueOf(deltaZ).startsWith("0.083333333333333")
               )
               && deltaY == 0.0) {
               this.updateEntity(entity4);
            }
         }
      }
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         if (this.oldSetting.getMode().equals("Old")) {
            this.setDisplayName("AntiBot\u00a77 Old");
            this.updateState4();
         } else if (this.oldSetting.getMode().equals("Gwen")) {
            this.setDisplayName("AntiBot\u00a77 Gwen");
            this.updateState3();
         } else if (this.oldSetting.getMode().equals("Hypixel")) {
            this.setDisplayName("AntiBot\u00a77 Hypixel");
            this.updateState2();
         }
      }
   }

   public EntityPlayer resolveEntityPlayer(UUID uuiD) {
      
      

      for (Object target : mc.theWorld.loadedEntityList) {
         EntityPlayer player3;
         if (target instanceof EntityPlayer && (player3 = (EntityPlayer)target).getUniqueID().equals(uuiD)) {
            this.updateEntity(player3);
            player3.setInvisible(true);
         }
      }

      return null;
   }

   public void updateState4() {
      
      
      

      for (Entity entity5 : mc.theWorld.loadedEntityList) {
         if (entity5.isInvisible() && entity5 != mc.thePlayer) {
            this.updateEntity(entity5);
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public void onWorldChange(EventWorldChange eventWorldChange) {
      
      entries.clear();
      if (entries.size() > 0) {
         GuiZeroCustomUtil.handleString2(
            "AntiBot Statistics", String.format("Thwarted %s bot%s last game", entries.size(), entries.size() != 1 ? "s" : ""), GuiZeroModeType.CHECK
         );
      }
   }
}
