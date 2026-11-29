package intent.zeroday.module.impl.ghost;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventKillAuraEntity;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.component.GuiZeroUtil;
import intent.zeroday.util.RotationJitterUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public final class HitBoxes extends Module {
   public transient BooleanSetting packetAimSetting;
   public transient boolean enabled2;
   public transient Entity entity;
   public static boolean activeState = false;
   public transient NumberSetting expansionSetting;

   @Override
   public void onEnable() {
      activeState = true;
   }

   public HitBoxes() {
      super("HitBoxes", "Hit players without directly looking at them.", 0, -16711775, Category.GHOST);
      
      
      
      this.expansionSetting = new NumberSetting("Expansion", 0.3, 0.10000000149011612, 6.0, 0.10000000149011612, this);
      this.packetAimSetting = new BooleanSetting("Packet Aim", true, this);
      this.updateState13();
   }

   public void onKillAuraEntity(EventKillAuraEntity eventKillAuraEntity) {
      
      HitBoxes hitBoxes = this;
      if (!this.packetAimSetting.isEnabled()) {
            return;
         }

         eventKillAuraEntity.setCancelled(true);
         this.enabled2 = true;
         hitBoxes = this;

      hitBoxes.entity = eventKillAuraEntity.getEntity2();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void onMotion(EventMotion eventMotion) {
      
      
      if (eventMotion.getState() == EventState.PRE) {
         HitBoxes hitBoxes2 = this;
         if (!this.enabled2) {
               return;
            }

            eventMotion.setYaw(RotationJitterUtil.resolveAngleArray5((EntityLivingBase)this.entity)[0] + KillAura.resolveAngle((-2.0), 2.0));
            eventMotion.setPitch(RotationJitterUtil.resolveAngleArray5((EntityLivingBase)this.entity)[1] + KillAura.resolveAngle((-2.0), 2.0));
            mc.playerController.attackEntity(mc.thePlayer, this.entity);
            this.resetState2();
            hitBoxes2 = this;

         hitBoxes2.enabled2 = false;
      }
   }

   @Override
   public void updateState() {
      this.setDisplayName("HitBoxes \u00a77" + GuiZeroUtil.transformDistance(this.expansionSetting.getValue(), 1));
   }
}
