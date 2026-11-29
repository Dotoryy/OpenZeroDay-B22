package intent.zeroday.browser;

public interface ICefByteOutStream {
   void updateIndex(int value);

   byte[] getByteValArray();

   int getCount();
}
