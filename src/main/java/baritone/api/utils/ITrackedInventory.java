package baritone.api.utils;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface ITrackedInventory {
   int getCount2();

   List<ItemStack> getList();
}
