package intent.zeroday.ui.component;
import intent.zeroday.util.ShaderPackParserExt;


import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;

public class GuiZeroMinecraftHelper {
   public transient Minecraft minecraft;
   public transient List<Double> entries;
   
   public transient String tRUE;

   public ShaderPackParserExt transformShaderPackParserExt(ShaderPackParserExt shaderPackParserExt) {
      if (shaderPackParserExt == ShaderPackParserExt.STATE_5) {
         return ShaderPackParserExt.STATE_4;
      } else if (shaderPackParserExt == ShaderPackParserExt.STATE_4) {
         return ShaderPackParserExt.STATE_2;
      } else if (shaderPackParserExt == ShaderPackParserExt.STATE_2) {
         return ShaderPackParserExt.STATE_1;
      } else if (shaderPackParserExt == ShaderPackParserExt.STATE_1) {
         return ShaderPackParserExt.STATE_3;
      } else {
         return shaderPackParserExt == ShaderPackParserExt.STATE_3 ? ShaderPackParserExt.STATE_5 : ShaderPackParserExt.STATE_5;
      }
   }

   public GuiZeroMinecraftHelper() {
      
      this.minecraft = Minecraft.getMinecraft();
      this.tRUE = "TRUE";
      this.entries = Lists.newArrayList();
   }

   

   public boolean canAcceptDistance(double amountD, double amountD2, ShaderPackParserExt shaderPackParserExt2) {
      ShaderPackParserExt shaderPackParserExt3 = ShaderPackParserExt.STATE_5;
         ShaderPackParserExt shaderPackParserExt4 = shaderPackParserExt2;
         if (shaderPackParserExt4 == shaderPackParserExt3 && amountD == amountD2) {
            return true;
         }

         ShaderPackParserExt shaderPackParserExt5 = ShaderPackParserExt.STATE_4;
         ShaderPackParserExt shaderPackParserExt6 = shaderPackParserExt2;
         if (shaderPackParserExt6 == shaderPackParserExt5 && amountD < amountD2) {
            return true;
         }

         ShaderPackParserExt shaderPackParserExt7 = ShaderPackParserExt.STATE_2;
         ShaderPackParserExt shaderPackParserExt8 = shaderPackParserExt2;
         if (shaderPackParserExt8 == shaderPackParserExt7 && amountD > amountD2) {
            return true;
         }

         ShaderPackParserExt shaderPackParserExt9 = ShaderPackParserExt.STATE_1;
         ShaderPackParserExt shaderPackParserExt10 = shaderPackParserExt2;
         if (shaderPackParserExt10 == shaderPackParserExt9 && amountD <= amountD2) {
            return true;
         }

         if (shaderPackParserExt2 == ShaderPackParserExt.STATE_3) {
            double amountD3;
            int value = (amountD3 = amountD - amountD2) == 0.0 ? 0 : (amountD3 < 0.0 ? -1 : 1);
            if (value <= 0) {
               return true;
            }
         }

         return false;
   }

   public boolean isActive2() {
      return true;
   }

   @Override
   public String toString() {
      return this.tRUE + " " + this.entries;
   }

   
}
