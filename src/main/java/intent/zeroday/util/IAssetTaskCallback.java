package intent.zeroday.util;

public interface IAssetTaskCallback {
   void updateString(String str);

   void resetState();

   void updateDistance(double amountD);
}
