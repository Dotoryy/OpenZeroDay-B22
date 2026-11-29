package intent.zeroday.ui.component;
import intent.zeroday.util.module.KillAuraChestESP;


import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class HudRendererClientHelper5Helper {
   public transient List<HudMotionSample> entries = new ArrayList<>();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void renderOverlay() {
      
      ArrayList list = new ArrayList();
      
      Iterator iter = this.entries.iterator();
      

      do {
         while (iter.hasNext()) {
            HudMotionSample hudMotionSample = (HudMotionSample)iter.next();
            if (!hudMotionSample.active) {
                  this.updateHudMotionSample2(hudMotionSample);
               } else {
                  list.add(hudMotionSample);
               }
         }

         synchronized (this.entries) {
            this.entries.removeAll(list);
         }
      } while (false);
   }

   public void updateHudMotionSample(HudMotionSample hudMotionSample) {
      
      float amountF = (float)(
         hudMotionSample.coordVal5 * Minecraft.getMinecraft().timer.renderPartialTicks
            + hudMotionSample.coordVal4 * (1.0F - Minecraft.getMinecraft().timer.renderPartialTicks)
      );
      
      int value = ((hudMotionSample.active) ? 1 : 0);
      if (hudMotionSample.active) {
            return;
         }

         value = (int)hudMotionSample.coordVal2;

      KillAuraChestESP.renderDistance5(
         value,
         (int)hudMotionSample.coordVal3,
         amountF,
         new Color(1.0F, 1.0F, 1.0F, (1.0F - Math.min(1.0F, Math.max(0.0F, (float)(amountF / hudMotionSample.coordVal)))) / 2.0F).getRGB(),
         new Color(1.0F, 1.0F, 1.0F, (1.0F - Math.min(1.0F, Math.max(0.0F, (float)(amountF / hudMotionSample.coordVal)))) / 2.0F).getRGB()
      );
   }

   public void handleDistance(double amountD, double amountD2, double amountD3, double amountD4) {
      this.entries.add(new HudMotionSample(amountD, amountD2, amountD3, amountD4));
   }

   public void renderOverlay2() {
      for (HudMotionSample hudMotionSample : this.entries) {
         if (!hudMotionSample.active) {
            this.updateHudMotionSample(hudMotionSample);
         }
      }
   }

   public void updateHudMotionSample2(HudMotionSample hudMotionSample) {
      hudMotionSample.coordVal4 = hudMotionSample.coordVal5;
      hudMotionSample.coordVal5 = hudMotionSample.coordVal5 + ((hudMotionSample.coordVal - hudMotionSample.coordVal5) / hudMotionSample.coordVal6 + (0.01));
      if (hudMotionSample.coordVal5 >= hudMotionSample.coordVal) {
         hudMotionSample.active = true;
      }
   }
}
