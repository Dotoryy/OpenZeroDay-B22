package intent.zeroday.util;

import intent.zeroday.module.impl.render.Xray;
import net.minecraft.block.Block;

public final class ZeroDayCoalUtil {
   
   
   

   

   

   public static final boolean canAcceptBlock(Block block2) {
      
      boolean enabled = Xray.entries.contains(block2);
      if (enabled) {
            return true;
         }

         enabled = false;

      return enabled;
   }

   


   

   public static final void initialize() {
      
      
      Xray.entries.add(Block.getBlockFromName("coal_ore"));
      Xray.entries.add(Block.getBlockFromName("iron_ore"));
      Xray.entries.add(Block.getBlockFromName("gold_ore"));
      Xray.entries.add(Block.getBlockFromName("redstone_ore"));
      Xray.entries.add(Block.getBlockById(74));
      Xray.entries.add(Block.getBlockFromName("lapis_ore"));
      Xray.entries.add(Block.getBlockFromName("diamond_ore"));
      Xray.entries.add(Block.getBlockFromName("emerald_ore"));
      Xray.entries.add(Block.getBlockFromName("quartz_ore"));
      Xray.entries.add(Block.getBlockFromName("clay"));
      Xray.entries.add(Block.getBlockFromName("glowstone"));
      Xray.entries.add(Block.getBlockById(8));
      Xray.entries.add(Block.getBlockById(9));
      Xray.entries.add(Block.getBlockById(10));
      Xray.entries.add(Block.getBlockById(11));
      Xray.entries.add(Block.getBlockFromName("crafting_table"));
      Xray.entries.add(Block.getBlockById(61));
      Xray.entries.add(Block.getBlockById(62));
      Xray.entries.add(Block.getBlockFromName("torch"));
      Xray.entries.add(Block.getBlockFromName("ladder"));
      Xray.entries.add(Block.getBlockFromName("tnt"));
      Xray.entries.add(Block.getBlockFromName("coal_block"));
      Xray.entries.add(Block.getBlockFromName("iron_block"));
      Xray.entries.add(Block.getBlockFromName("gold_block"));
      Xray.entries.add(Block.getBlockFromName("diamond_block"));
      Xray.entries.add(Block.getBlockFromName("emerald_block"));
      Xray.entries.add(Block.getBlockFromName("redstone_block"));
      Xray.entries.add(Block.getBlockFromName("lapis_block"));
      Xray.entries.add(Block.getBlockFromName("fire"));
      Xray.entries.add(Block.getBlockFromName("mossy_cobblestone"));
      Xray.entries.add(Block.getBlockFromName("mob_spawner"));
      Xray.entries.add(Block.getBlockFromName("end_portal_frame"));
      Xray.entries.add(Block.getBlockFromName("enchanting_table"));
      Xray.entries.add(Block.getBlockFromName("bookshelf"));
      Xray.entries.add(Block.getBlockFromName("command_block"));
   }
}
