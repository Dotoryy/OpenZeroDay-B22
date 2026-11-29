package intent.zeroday.ui.component;
import intent.zeroday.browser.GuiBrowserModeType;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public abstract class GuiCustomScreen16Inner2ApiHelper implements GuiCustomScreen16Inner2Api {
   public transient boolean expanded2;
   public transient String labelText;
   public transient float renderPos8;
   public transient float renderPos9;
   public transient float renderPos10;
   public transient float renderPos11;
   public transient boolean expanded3;
   public transient boolean expanded4;
   public transient boolean expanded5;
   public transient boolean expanded6;
   public transient float renderPos12;
   public transient float renderPos13;
   public transient float renderPos14;
   public transient float renderPos15;
   public transient boolean expanded7;
   public transient float scaledWidth;
   public transient float renderPos16;
   public transient boolean expanded8;
   public transient float renderPos17;
   public transient GuiBrowserModeType guiBrowserModeType = GuiBrowserModeType.CORNER;

   public void updateAngle(float amountF) {
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      this.scaledWidth = Math.max(this.renderPos11, Math.min(Math.min(scaledRes.getScaledWidth(), this.renderPos8), amountF));
   }

   public void updateAngle2(float amountF) {
      this.renderPos15 = Math.max(this.renderPos14, Math.min(this.renderPos9, amountF));
   }

   public GuiCustomScreen16Inner2ApiHelper(
      String labelText,
      float renderPos12,
      float renderPos17,
      float scaledWidth,
      float renderPos15,
      float renderPos11,
      float renderPos14,
      float renderPos8,
      float renderPos9,
      float renderPos16,
      float renderPos10,
      float renderPos13,
      boolean expanded4,
      boolean expanded5,
      boolean expanded3,
      boolean expanded2,
      boolean expanded8,
      boolean expanded6,
      boolean expanded7,
      GuiBrowserModeType guiBrowserModeType2
   ) {
      this.labelText = labelText;
      this.renderPos12 = renderPos12;
      this.renderPos17 = renderPos17;
      this.scaledWidth = scaledWidth;
      this.renderPos15 = renderPos15;
      this.renderPos11 = renderPos11;
      this.renderPos14 = renderPos14;
      this.renderPos8 = renderPos8;
      this.renderPos9 = renderPos9;
      this.renderPos16 = renderPos16;
      this.renderPos10 = renderPos10;
      this.renderPos13 = renderPos13;
      this.expanded4 = expanded4;
      this.expanded5 = expanded5;
      this.expanded3 = expanded3;
      this.expanded2 = expanded2;
      this.expanded8 = expanded8;
      this.expanded6 = expanded6;
      this.expanded7 = expanded7;
      this.guiBrowserModeType = guiBrowserModeType2;
   }
}
