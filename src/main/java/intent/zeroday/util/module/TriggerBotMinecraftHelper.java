package intent.zeroday.util.module;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.ghost.TriggerBot;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public final class TriggerBotMinecraftHelper {
   public transient Minecraft minecraft = Minecraft.getMinecraft();

   public boolean isActive() {
      

      EntityPlayerSP player2 = this.minecraft.thePlayer;
      if (player2 == null) {
         return false;
      }

      ItemStack stack = this.minecraft.thePlayer.inventory.getCurrentItem();
      if (stack != null) {
         boolean matchesType = this.minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemSword;
         if (matchesType
            || this.minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemFood
            || this.minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemPotion
            || this.minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemAppleGold
            || this.minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemBow
            || this.minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemBucketMilk) {
            boolean pressed = this.minecraft.gameSettings.keyBindUseItem.pressed;
            if (pressed) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean canAcceptEntity(Entity entity2) {
      
      
      
      
      return this.minecraft.thePlayer != null
         && entity2 != null
         && (!((TriggerBot)ZeroDayClient.resolveModule("TriggerBot")).weaponsOnlySetting.isEnabled() || entity2 instanceof EntityPlayer)
         && this.minecraft.thePlayer != entity2
         && entity2.ticksExisted > 40
         && !entity2.isInvisible()
         && this.minecraft.thePlayer.isEntityAlive()
         && !this.minecraft.thePlayer.isDead
         && entity2.isEntityAlive()
         && !entity2.isDead
         && this.minecraft.thePlayer.getDistanceToEntity(entity2) < ((TriggerBot)ZeroDayClient.resolveModule("TriggerBot")).rangeSetting.getValue()
         && (
            !((TriggerBot)ZeroDayClient.resolveModule("TriggerBot")).ignoreNakedsSetting.isEnabled()
               || entity2 instanceof EntityPlayer && this.canAcceptEntityPlayer((EntityPlayer)entity2)
         );
   }

   public boolean canAcceptEntityPlayer(EntityPlayer player3) {
      return player3.getTotalArmorValue() != 0;
   }

   public void updateEntity(Entity entity3) {
      
      
      boolean onGround = this.minecraft.thePlayer.onGround;
      this.minecraft.thePlayer.swingItem();
      this.minecraft.playerController.processEntityPlayer(this.minecraft.thePlayer, entity3);
      if (this.minecraft.thePlayer.ticksExisted % 40 == 0 && onGround) {
         this.minecraft.thePlayer.onGround = true;
      }
   }
}
