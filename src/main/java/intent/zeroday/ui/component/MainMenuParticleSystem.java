package intent.zeroday.ui.component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;

public final class MainMenuParticleSystem {
   public static int count;
   private transient int count2;
   private transient ArrayList<MainMenuParticle> entries;

   private void updateMainMenuParticle(MainMenuParticle mainMenuParticle) {
      this.entries.remove(mainMenuParticle);
   }

   private void handleIndex(int value, int value2, MainMenuParticle mainMenuParticle) {
      if (Math.abs(value - mainMenuParticle.getFactor2()) < 50.0F && Math.abs(value2 - mainMenuParticle.getFactor3()) < 50.0F) {
         mainMenuParticle.renderArrayList(this.entries, value, value2);
      } else {
         mainMenuParticle.renderArrayList(null, value, value2);
      }
   }

   public MainMenuParticleSystem(int count2) {
      this.count2 = count2;
      this.entries = new ArrayList<>();
   }

   public void handleIndex2(int value, int value2) {
      
      if (this.entries.size() < this.count2 && !Mouse.isButtonDown(1)) {
         this.updateState();
      } else if (this.entries.size() > this.count2) {
         this.entries.remove(0);
      }

      ArrayList list = new ArrayList();
      this.entries.stream().map(((MainMenuParticle mainMenuParticle) -> MainMenuParticleSystem.resolveMainMenuParticle(list, mainMenuParticle))).forEachOrdered((java.util.function.Consumer<intent.zeroday.ui.component.MainMenuParticle>) ((intent.zeroday.ui.component.MainMenuParticle $zdIn0) -> this.handleIndex(value, value2, $zdIn0)));
      list.forEach((java.util.function.Consumer<intent.zeroday.ui.component.MainMenuParticle>) this::updateMainMenuParticle);
   }

   private void updateState() {
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      
      Random random = new Random();
      int value = random.nextInt(1000);

         for (MainMenuParticle mainMenuParticle : this.entries) {
            if (value == mainMenuParticle.getCount()) {
               return;
            }
         }

         this.entries.add(new MainMenuParticle(random.nextInt(scaledRes.getScaledWidth()), random.nextInt(scaledRes.getScaledHeight()), value));
   }

   private static final MainMenuParticle resolveMainMenuParticle(ArrayList list, MainMenuParticle mainMenuParticle) {
      if (mainMenuParticle.isHasScaledHeightDouble()) {
         list.add(mainMenuParticle);
      }

      return (MainMenuParticle)mainMenuParticle;
   }
}
