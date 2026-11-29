package intent.zeroday.wdl.handler;

import net.minecraft.entity.Entity;

public interface GuiWdlApiUtil extends GuiWdlApi {
   boolean canAcceptEntity(Entity entity2);

   void writeEntity(Entity entity3);
}
