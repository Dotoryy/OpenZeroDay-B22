package intent.zeroday.ui.component;
import intent.zeroday.util.ShaderPackParserExt;


import java.util.Arrays;

public final class GuiZeroMotionUtil extends GuiZeroMinecraftHelper {
   
   public transient ShaderPackParserExt shaderPackParserExt;

   

   

   public GuiZeroMotionUtil(double amountD, ShaderPackParserExt shaderPackParserExt2) {
      super();
      
      
      this.entries = Arrays.asList(0.0);
      this.updateDistance(amountD);
      this.shaderPackParserExt = shaderPackParserExt2;
      this.tRUE = "Motion Y";
   }

   public double getDistance() {
      return this.entries.get(0);
   }

   @Override
   public boolean isActive2() {
      return this.canAcceptDistance(this.minecraft.thePlayer.motionY, this.getDistance(), this.shaderPackParserExt);
   }

   public void updateDistance(double amountD) {
      this.entries.set(0, amountD);
   }
}
