package intent.zeroday.module.impl.render;

import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.auth.model.GuiApiHourUtil;
import java.time.Instant;
import net.minecraft.util.Vec3;

// $VF: synthetic class
public final class Waypoints$Vec3Entry {
   public transient Vec3 vec3;
   public transient long epochSecond;
   public transient String nameText;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   public transient int count;

   public Waypoints$Vec3Entry(double posX, double posY, double posZ, int count, String nameText) {
      this.epochSecond = Instant.now().getEpochSecond();
      this.nameText = nameText;
      this.vec3 = new Vec3(posX, posY, posZ);
      this.count = count;
   }

   public String getString() {
      
      
      return GuiApiHourUtil.resolveString3(this.epochSecond);
   }
}
