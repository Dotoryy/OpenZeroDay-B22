package baritone.api.utils;
import baritone.api.movement.BaritoneApiHelper;
import baritone.api.pathing.goals.IGoal;


import baritone.api.utils.BetterBlockPos;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public interface BaritoneApi {
   Map f = new HashMap(13);
   String[] e = new String[6];
   String[] d = new String[]{
         "\u00e7Z\u00df\"\u0002\u00b4\u00c0Y\u009aa\u00bf@\u00a0\u00be)v\u0012\"1\u0089\u00c2{NG\u00a4>\u00c5\u00b3\u00fb\u00a2\\\u00d5)\u00f5g\u00808\u00c8\u00ff\u00fc\u0093~s\u00b7Q\u00bbz1%\u00f7\u0083\f\u00aa-9\u0088g\u00eb\u00ea=\t\u00c5\u00cfV",
         "\u00ef\u00da\u001b\u00b4_psj\u0085\u0095\u00ce\r\u000e\u00f0%\u00b2x4\u009d\u0095\u001fU\u00a9\u0095(S\u00f9\u0006\u00dc%\u008a\u00df.\u0085%,S\u0005u>\u00cdP\u00a8\u00a9\u00ba\u009ey\u00ae",
         "1\u00b7\b\u00c4$\r\u00ce\u001a\u00ea\u00b4\u0086\u008e\u0080\u0014\u008c\u0090K\u00cd\u0082\u00e0\u0014\u00f56\u001aIb\u00ea;\u00d7\u00f6\u00c3\u00ae\u00d7\u001a\u0015\u0004\u00fc\u00df\u0012\u00c4\u0002\b\u0018r\u009c78\u00da",
         "!\u00a0@\u00a1%\u00c8~jJg5\u00a3\u009e\u00f59\u00de\u00f0\u001cr\u00f1\u00eaZ_\u00cd\u00a6\u0088\u00daI\u00ca7\u0083W\u0096\u0083\u00f13\u00e12\u00cdM\f\u00bb\u00fd\u0095\u0085\u009c\u00dfy",
         "\b\u0086}\u00c6\u009f.m\u00b2\u0095\u008b\u008b\u00a5\u008b\u0081\u00fc\u00ab{fT\u0017\t\u00a2\u00a6:\u007f\u007f\u00b2\u00eeo,\u00ee(\u00bb\u0083\u00b0\u00ff s\u00e60\u008e\u0019\u0083\u0015Q+\u00f8W",
         "@\u001e\u008e\u0094\u0087l\u0003\u00a6h\u0093V>D\u0007\u00ea\u0003\u0086\u00c3X\u007f\u00a1\u00df*_a\u00c0r'd\u0019F}wV\u00f3\u0097\u00db\u00b7\u00e3w"
      };

   int getCount();

   default int getIndex() {
      return this.getList2().size();
   }

   default BetterBlockPos getBetterBlockPos() {
      return this.getList2().get(0);
   }

   default void updateState() {
      
      
      List list = this.getList2();
      List list2 = this.getList();
         boolean enabled = this.getBetterBlockPos().equals(list.get(0));
         if (!enabled) {
            throw new IllegalStateException("Start node does not equal first path element");
         }

         boolean enabled2 = this.getBetterBlockPos2().equals(list.get(list.size() - 1));
         if (!enabled2) {
            throw new IllegalStateException("End node does not equal last path element");
         }

         if (list.size() != list2.size() + 1) {
            throw new IllegalStateException("Size of path array is unexpected");
         }

         HashSet set = new HashSet();

         for (int idx = 0; idx < list.size() - 1; idx++) {
            BetterBlockPos pos = (BetterBlockPos)list.get(idx);
            BetterBlockPos pos2 = (BetterBlockPos)list.get(idx + 1);
            BaritoneApiHelper baritoneApiHelper = (BaritoneApiHelper)list2.get(idx);
            boolean enabled3 = pos.equals(baritoneApiHelper.getBetterBlockPos());
            if (!enabled3) {
               throw new IllegalStateException("Path source is not equal to the movement source");
            }

            boolean enabled4 = pos2.equals(baritoneApiHelper.getBetterBlockPos3());
            if (!enabled4) {
               throw new IllegalStateException("Path destination is not equal to the movement destination");
            }

            boolean enabled5 = set.contains(pos);
            if (enabled5) {
               throw new IllegalStateException("Path doubles back on itself, making a loop");
            }

            set.add(pos);
         }
   }

   

   IGoal getGuiClientBlockPos();

   

   List<BaritoneApiHelper> getList();

   default BetterBlockPos getBetterBlockPos2() {
      List list3 = this.getList2();
      return (BetterBlockPos)list3.get(list3.size() - 1);
   }

   List<BetterBlockPos> getList2();

   default double resolveDistance(int value) {
      double amountD = 0.0;
      List list4 = this.getList();

      for (int idx = value; idx < list4.size(); idx++) {
         amountD += ((BaritoneApiHelper)list4.get(idx)).getDistance();
      }

      return amountD;
   }

   default BaritoneApi resolveBaritoneApi(Object target) {
      throw new UnsupportedOperationException();
   }

   default BaritoneApi getBaritoneApi() {
      throw new UnsupportedOperationException();
   }

   default BaritoneApi resolveBaritoneApi2(IGoal goal) {
      throw new UnsupportedOperationException();
   }
}
