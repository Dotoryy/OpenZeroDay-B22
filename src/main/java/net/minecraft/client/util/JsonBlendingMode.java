package net.minecraft.client.util;

import com.google.gson.JsonObject;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.JsonUtils;
import org.lwjgl.opengl.GL14;

public class JsonBlendingMode
{
    private static JsonBlendingMode jsonBlendingMode = null;
    private final int intValue;
    private final int intValue2;
    private final int intValue3;
    private final int intValue4;
    private final int intValue5;
    private final boolean enabledFlag;
    private final boolean enabledFlag2;

    private JsonBlendingMode(boolean enabledFlag, boolean enabledFlag2, int intValue, int intValue3, int intValue2, int intValue4, int intValue5)
    {
        this.enabledFlag = enabledFlag;
        this.intValue = intValue;
        this.intValue3 = intValue3;
        this.intValue2 = intValue2;
        this.intValue4 = intValue4;
        this.enabledFlag2 = enabledFlag2;
        this.intValue5 = intValue5;
    }

    public JsonBlendingMode()
    {
        this(false, true, 1, 0, 1, 0, 32774);
    }

    public JsonBlendingMode(int posX, int posY, int posZ)
    {
        this(false, false, posX, posY, posX, posY, posZ);
    }

    public JsonBlendingMode(int value, int value2, int value3, int value4, int value5)
    {
        this(true, false, value, value2, value3, value4, value5);
    }

    public void handleAction()
    {
        if (!this.equals(jsonBlendingMode))
        {
            if (jsonBlendingMode == null || this.enabledFlag2 != jsonBlendingMode.isEnabledFlag2())
            {
                jsonBlendingMode = this;

                if (this.enabledFlag2)
                {
                    GlStateManager.disableBlend();
                    return;
                }

                GlStateManager.enableBlend();
            }

            GL14.glBlendEquation(this.intValue5);

            if (this.enabledFlag)
            {
                GlStateManager.tryBlendFuncSeparate(this.intValue, this.intValue3, this.intValue2, this.intValue4);
            }
            else
            {
                GlStateManager.blendFunc(this.intValue, this.intValue3);
            }
        }
    }

    public boolean equals(Object p_equals_1_)
    {
        if (this == p_equals_1_)
        {
            return true;
        }
        else if (!(p_equals_1_ instanceof JsonBlendingMode))
        {
            return false;
        }
        else
        {
            JsonBlendingMode jsonblendingmode = (JsonBlendingMode)p_equals_1_;
            return this.intValue5 != jsonblendingmode.intValue5 ? false : (this.intValue4 != jsonblendingmode.intValue4 ? false : (this.intValue3 != jsonblendingmode.intValue3 ? false : (this.enabledFlag2 != jsonblendingmode.enabledFlag2 ? false : (this.enabledFlag != jsonblendingmode.enabledFlag ? false : (this.intValue2 != jsonblendingmode.intValue2 ? false : this.intValue == jsonblendingmode.intValue)))));
        }
    }

    public int hashCode()
    {
        int i = this.intValue;
        i = 31 * i + this.intValue2;
        i = 31 * i + this.intValue3;
        i = 31 * i + this.intValue4;
        i = 31 * i + this.intValue5;
        i = 31 * i + (this.enabledFlag ? 1 : 0);
        i = 31 * i + (this.enabledFlag2 ? 1 : 0);
        return i;
    }

    public boolean isEnabledFlag2()
    {
        return this.enabledFlag2;
    }

    public static JsonBlendingMode computeJsonBlendingModeFromJsonObject(JsonObject jsonObject)
    {
        if (jsonObject == null)
        {
            return new JsonBlendingMode();
        }
        else
        {
            int i = 32774;
            int j = 1;
            int k = 0;
            int l = 1;
            int i1 = 0;
            boolean flag = true;
            boolean flag1 = false;

            if (JsonUtils.isString(jsonObject, "func"))
            {
                i = computeIntFromString(jsonObject.get("func").getAsString());

                if (i != 32774)
                {
                    flag = false;
                }
            }

            if (JsonUtils.isString(jsonObject, "srcrgb"))
            {
                j = computeIntFromString2(jsonObject.get("srcrgb").getAsString());

                if (j != 1)
                {
                    flag = false;
                }
            }

            if (JsonUtils.isString(jsonObject, "dstrgb"))
            {
                k = computeIntFromString2(jsonObject.get("dstrgb").getAsString());

                if (k != 0)
                {
                    flag = false;
                }
            }

            if (JsonUtils.isString(jsonObject, "srcalpha"))
            {
                l = computeIntFromString2(jsonObject.get("srcalpha").getAsString());

                if (l != 1)
                {
                    flag = false;
                }

                flag1 = true;
            }

            if (JsonUtils.isString(jsonObject, "dstalpha"))
            {
                i1 = computeIntFromString2(jsonObject.get("dstalpha").getAsString());

                if (i1 != 0)
                {
                    flag = false;
                }

                flag1 = true;
            }

            return flag ? new JsonBlendingMode() : (flag1 ? new JsonBlendingMode(j, k, l, i1, i) : new JsonBlendingMode(j, k, i));
        }
    }

    private static int computeIntFromString(String str)
    {
        String s = str.trim().toLowerCase();
        return s.equals("add") ? 32774 : (s.equals("subtract") ? 32778 : (s.equals("reversesubtract") ? 32779 : (s.equals("reverse_subtract") ? 32779 : (s.equals("min") ? 32775 : (s.equals("max") ? 32776 : 32774)))));
    }

    private static int computeIntFromString2(String str)
    {
        String s = str.trim().toLowerCase();
        s = s.replaceAll("_", "");
        s = s.replaceAll("one", "1");
        s = s.replaceAll("zero", "0");
        s = s.replaceAll("minus", "-");
        return s.equals("0") ? 0 : (s.equals("1") ? 1 : (s.equals("srccolor") ? 768 : (s.equals("1-srccolor") ? 769 : (s.equals("dstcolor") ? 774 : (s.equals("1-dstcolor") ? 775 : (s.equals("srcalpha") ? 770 : (s.equals("1-srcalpha") ? 771 : (s.equals("dstalpha") ? 772 : (s.equals("1-dstalpha") ? 773 : -1)))))))));
    }
}
