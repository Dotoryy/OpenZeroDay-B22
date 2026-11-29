package intent.zeroday.wdl.handler;

import com.google.common.collect.Multimap;
import net.minecraft.entity.Entity;

public interface GuiWdlApiHandler extends GuiWdlApi {
   String resolveString(Entity entity2);

   int resolveIndex(String str);

   String transformString2(String str);

   Multimap getMultimap();
}
