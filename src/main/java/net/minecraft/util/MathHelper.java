package net.minecraft.util;

import java.util.Random;
import java.util.UUID;
import net.optifine.util.MathUtils;

public class MathHelper
{
    public static final float SQRT_2 = sqrt_float(2.0F);
    private static final int SIN_BITS = 12;
    private static final int SIN_MASK = 4095;
    private static final int SIN_COUNT = 4096;
    private static final int SIN_COUNT_D4 = 1024;
    public static final float PI = MathUtils.roundToFloat(Math.PI);
    public static final float PI2 = MathUtils.roundToFloat((Math.PI * 2D));
    public static final float PId2 = MathUtils.roundToFloat((Math.PI / 2D));
    private static final float radToIndex = MathUtils.roundToFloat(651.8986469044033D);
    public static final float deg2Rad = MathUtils.roundToFloat(0.017453292519943295D);
    private static final float[] SIN_TABLE_FAST = new float[4096];
    public static boolean fastMath = false;
    private static final float[] SIN_TABLE = new float[65536];
    private static final int[] multiplyDeBruijnBitPosition;
    private static final double doubleValue;
    private static final double[] doubleValueArray;
    private static final double[] doubleValueArray2;

    public static float sin(float amountF)
    {
        return fastMath ? SIN_TABLE_FAST[(int)(amountF * radToIndex) & 4095] : SIN_TABLE[(int)(amountF * 10430.378F) & 65535];
    }

    public static float cos(float value)
    {
        return fastMath ? SIN_TABLE_FAST[(int)(value * radToIndex + 1024.0F) & 4095] : SIN_TABLE[(int)(value * 10430.378F + 16384.0F) & 65535];
    }

    public static double wrapAngleTo180Double2(double value)
    {
        return fastMath ? (double)SIN_TABLE_FAST[(int)((value + 1.5707963705062866D) * 651.8986206054688D) & 4095] : (double)SIN_TABLE[(int)(value * 10430.3779296875D + 16384.0D) & 65535];
    }

    public static double wrapAngleTo180Double4(double value)
    {
        return fastMath ? (double)SIN_TABLE_FAST[(int)(value * 651.8986206054688D) & 4095] : (double)SIN_TABLE[(int)(value * 10430.3779296875D) & 65535];
    }

    public static float sqrt_float(float value)
    {
        return (float)Math.sqrt((double)value);
    }

    public static float sqrt_double(double value)
    {
        return (float)Math.sqrt(value);
    }

    public static int floor_float(float value)
    {
        int i = (int)value;
        return value < (float)i ? i - 1 : i;
    }

    public static int truncateDoubleToInt(double value)
    {
        return (int)(value + 1024.0D) - 1024;
    }

    public static int floor_double(double value)
    {
        int i = (int)value;
        return value < (double)i ? i - 1 : i;
    }

    public static long floor_double_long(double value)
    {
        long i = (long)value;
        return value < (double)i ? i - 1L : i;
    }

    public static int computeIntFromDouble(double value)
    {
        return (int)(value >= 0.0D ? value : -value + 1.0D);
    }

    public static float abs(float value)
    {
        return value >= 0.0F ? value : -value;
    }

    public static int abs_int(int value)
    {
        return value >= 0 ? value : -value;
    }

    public static int ceiling_float_int(float value)
    {
        int i = (int)value;
        return value > (float)i ? i + 1 : i;
    }

    public static int ceiling_double_int(double value)
    {
        int i = (int)value;
        return value > (double)i ? i + 1 : i;
    }

    public static int clamp_int(int num, int min, int max)
    {
        return num < min ? min : (num > max ? max : num);
    }

    public static float clamp_float(float num, float min, float max)
    {
        return num < min ? min : (num > max ? max : num);
    }

    public static double clamp_double(double num, double min, double max)
    {
        return num < min ? min : (num > max ? max : num);
    }

    public static double denormalizeClamp(double lowerBnd, double upperBnd, double slide)
    {
        return slide < 0.0D ? lowerBnd : (slide > 1.0D ? upperBnd : lowerBnd + (upperBnd - lowerBnd) * slide);
    }

    public static double abs_max(double amountD, double amountD2)
    {
        if (amountD < 0.0D)
        {
            amountD = -amountD;
        }

        if (amountD2 < 0.0D)
        {
            amountD2 = -amountD2;
        }

        return amountD > amountD2 ? amountD : amountD2;
    }

    public static int bucketInt(int value, int value2)
    {
        return value < 0 ? -((-value - 1) / value2) - 1 : value / value2;
    }

    public static int getRandomIntegerInRange(Random random, int value, int value2)
    {
        return value >= value2 ? value : random.nextInt(value2 - value + 1) + value;
    }

    public static float randomFloatClamp(Random random, float amountF, float amountF2)
    {
        return amountF >= amountF2 ? amountF : random.nextFloat() * (amountF2 - amountF) + amountF;
    }

    public static double getRandomDoubleInRange(Random random, double amountD, double amountD2)
    {
        return amountD >= amountD2 ? amountD : random.nextDouble() * (amountD2 - amountD) + amountD;
    }

    public static double average(long[] values)
    {
        long i = 0L;

        for (long j : values)
        {
            i += j;
        }

        return (double)i / (double)values.length;
    }

    public static boolean epsilonEquals(float amountF, float amountF2)
    {
        return abs(amountF2 - amountF) < 1.0E-5F;
    }

    public static int normalizeAngle(int value, int value2)
    {
        return (value % value2 + value2) % value2;
    }

    public static float wrapAngleTo180_float(float value)
    {
        value = value % 360.0F;

        if (value >= 180.0F)
        {
            value -= 360.0F;
        }

        if (value < -180.0F)
        {
            value += 360.0F;
        }

        return value;
    }

    public static double wrapAngleTo180_double(double value)
    {
        value = value % 360.0D;

        if (value >= 180.0D)
        {
            value -= 360.0D;
        }

        if (value < -180.0D)
        {
            value += 360.0D;
        }

        return value;
    }

    public static int parseIntWithDefault(String str, int value)
    {
        try
        {
            return Integer.parseInt(str);
        }
        catch (Throwable throwable)
        {
            return value;
        }
    }

    public static int parseIntWithDefaultAndMax(String str, int value, int value2)
    {
        return Math.max(value2, parseIntWithDefault(str, value));
    }

    public static double parseDoubleWithDefault(String str, double amountD)
    {
        try
        {
            return Double.parseDouble(str);
        }
        catch (Throwable throwable1)
        {
            return amountD;
        }
    }

    public static double parseDoubleWithDefaultAndMax(String str, double amountD, double amountD2)
    {
        return Math.max(amountD2, parseDoubleWithDefault(str, amountD));
    }

    public static int roundUpToPowerOfTwo(int value)
    {
        int i = value - 1;
        i = i | i >> 1;
        i = i | i >> 2;
        i = i | i >> 4;
        i = i | i >> 8;
        i = i | i >> 16;
        return i + 1;
    }

    private static boolean isPowerOfTwo(int value)
    {
        return value != 0 && (value & value - 1) == 0;
    }

    private static int calculateLogBaseTwoDeBruijn(int value)
    {
        value = isPowerOfTwo(value) ? value : roundUpToPowerOfTwo(value);
        return multiplyDeBruijnBitPosition[(int)((long)value * 125613361L >> 27) & 31];
    }

    public static int calculateLogBaseTwo(int value)
    {
        return calculateLogBaseTwoDeBruijn(value) - (isPowerOfTwo(value) ? 0 : 1);
    }

    public static int roundUp(int value, int value2)
    {
        if (value2 == 0)
        {
            return 0;
        }
        else if (value == 0)
        {
            return value2;
        }
        else
        {
            if (value < 0)
            {
                value2 *= -1;
            }

            int i = value % value2;
            return i == 0 ? value : value + value2 - i;
        }
    }

    public static int computeIntFromFloat(float amountF, float amountF2, float amountF3)
    {
        return computeIntFromInt(floor_float(amountF * 255.0F), floor_float(amountF2 * 255.0F), floor_float(amountF3 * 255.0F));
    }

    public static int computeIntFromInt(int posX, int posY, int posZ)
    {
        int i = (posX << 8) + posY;
        i = (i << 8) + posZ;
        return i;
    }

    public static int computeIntFromInt2(int value, int value2)
    {
        int i = (value & 16711680) >> 16;
        int j = (value2 & 16711680) >> 16;
        int k = (value & 65280) >> 8;
        int l = (value2 & 65280) >> 8;
        int i1 = (value & 255) >> 0;
        int j1 = (value2 & 255) >> 0;
        int k1 = (int)((float)i * (float)j / 255.0F);
        int l1 = (int)((float)k * (float)l / 255.0F);
        int i2 = (int)((float)i1 * (float)j1 / 255.0F);
        return value & -16777216 | k1 << 16 | l1 << 8 | i2;
    }

    public static double computeDoubleFromDouble(double amountD)
    {
        return amountD - Math.floor(amountD);
    }

    public static long getPositionRandom(Vec3i pos)
    {
        return getCoordinateRandom(pos.getX(), pos.getY(), pos.getZ());
    }

    public static long getCoordinateRandom(int x, int y, int z)
    {
        long i = (long)(x * 3129871) ^ (long)z * 116129781L ^ (long)y;
        i = i * i * 42317861L + i * 11L;
        return i;
    }

    public static UUID getRandomUuid(Random rand)
    {
        long i = rand.nextLong() & -61441L | 16384L;
        long j = rand.nextLong() & 4611686018427387903L | Long.MIN_VALUE;
        return new UUID(i, j);
    }

    public static double computeDoubleFromDouble2(double posX, double posY, double posZ)
    {
        return (posX - posY) / (posZ - posY);
    }

    public static double atan2(double amountD, double amountD2)
    {
        double d0 = amountD2 * amountD2 + amountD * amountD;

        if (Double.isNaN(d0))
        {
            return Double.NaN;
        }
        else
        {
            boolean flag = amountD < 0.0D;

            if (flag)
            {
                amountD = -amountD;
            }

            boolean flag1 = amountD2 < 0.0D;

            if (flag1)
            {
                amountD2 = -amountD2;
            }

            boolean flag2 = amountD > amountD2;

            if (flag2)
            {
                double d1 = amountD2;
                amountD2 = amountD;
                amountD = d1;
            }

            double d9 = computeDoubleFromDouble3(d0);
            amountD2 = amountD2 * d9;
            amountD = amountD * d9;
            double d2 = doubleValue + amountD;
            int i = (int)Double.doubleToRawLongBits(d2);
            double d3 = doubleValueArray[i];
            double d4 = doubleValueArray2[i];
            double d5 = d2 - doubleValue;
            double d6 = amountD * d4 - amountD2 * d5;
            double d7 = (6.0D + d6 * d6) * d6 * 0.16666666666666666D;
            double d8 = d3 + d7;

            if (flag2)
            {
                d8 = (Math.PI / 2D) - d8;
            }

            if (flag1)
            {
                d8 = Math.PI - d8;
            }

            if (flag)
            {
                d8 = -d8;
            }

            return d8;
        }
    }

    public static double computeDoubleFromDouble3(double amountD)
    {
        double d0 = 0.5D * amountD;
        long i = Double.doubleToRawLongBits(amountD);
        i = 6910469410427058090L - (i >> 1);
        amountD = Double.longBitsToDouble(i);
        amountD = amountD * (1.5D - d0 * amountD * amountD);
        return amountD;
    }

    public static int hsvToRGB(float amountF, float amountF2, float amountF3)
    {
        int i = (int)(amountF * 6.0F) % 6;
        float f = amountF * 6.0F - (float)i;
        float f1 = amountF3 * (1.0F - amountF2);
        float f2 = amountF3 * (1.0F - f * amountF2);
        float f3 = amountF3 * (1.0F - (1.0F - f) * amountF2);
        float f4;
        float f5;
        float f6;

        switch (i)
        {
            case 0:
                f4 = amountF3;
                f5 = f3;
                f6 = f1;
                break;

            case 1:
                f4 = f2;
                f5 = amountF3;
                f6 = f1;
                break;

            case 2:
                f4 = f1;
                f5 = amountF3;
                f6 = f3;
                break;

            case 3:
                f4 = f1;
                f5 = f2;
                f6 = amountF3;
                break;

            case 4:
                f4 = f3;
                f5 = f1;
                f6 = amountF3;
                break;

            case 5:
                f4 = amountF3;
                f5 = f1;
                f6 = f2;
                break;

            default:
                throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + amountF + ", " + amountF2 + ", " + amountF3);
        }

        int j = clamp_int((int)(f4 * 255.0F), 0, 255);
        int k = clamp_int((int)(f5 * 255.0F), 0, 255);
        int l = clamp_int((int)(f6 * 255.0F), 0, 255);
        return j << 16 | k << 8 | l;
    }

    static
    {
        for (int i = 0; i < 65536; ++i)
        {
            SIN_TABLE[i] = (float)Math.sin((double)i * Math.PI * 2.0D / 65536.0D);
        }

        for (int j = 0; j < SIN_TABLE_FAST.length; ++j)
        {
            SIN_TABLE_FAST[j] = MathUtils.roundToFloat(Math.sin((double)j * Math.PI * 2.0D / 4096.0D));
        }

        multiplyDeBruijnBitPosition = new int[] {0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
        doubleValue = Double.longBitsToDouble(4805340802404319232L);
        doubleValueArray = new double[257];
        doubleValueArray2 = new double[257];

        for (int k = 0; k < 257; ++k)
        {
            double d0 = (double)k / 256.0D;
            double d1 = Math.asin(d0);
            doubleValueArray2[k] = Math.cos(d1);
            doubleValueArray[k] = d1;
        }
    }
}
