package net.minecraft.client.resources.model;

import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class ModelResourceLocation extends ResourceLocation
{
    private final String variant;

    protected ModelResourceLocation(int value, String... strArray)
    {
        super(0, new String[] {strArray[0], strArray[1]});
        this.variant = StringUtils.isEmpty(strArray[2]) ? "normal" : strArray[2].toLowerCase();
    }

    public ModelResourceLocation(String str)
    {
        this(0, parsePathString(str));
    }

    public ModelResourceLocation(ResourceLocation location, String str)
    {
        this(location.toString(), str);
    }

    public ModelResourceLocation(String str, String str2)
    {
        this(0, parsePathString(str + '#' + (str2 == null ? "normal" : str2)));
    }

    protected static String[] parsePathString(String str)
    {
        String[] astring = new String[] {null, str, null};
        int i = str.indexOf(35);
        String s = str;

        if (i >= 0)
        {
            astring[2] = str.substring(i + 1, str.length());

            if (i > 1)
            {
                s = str.substring(0, i);
            }
        }

        System.arraycopy(ResourceLocation.splitObjectName(s), 0, astring, 0, 2);
        return astring;
    }

    public String getVariant()
    {
        return this.variant;
    }

    public boolean equals(Object p_equals_1_)
    {
        if (this == p_equals_1_)
        {
            return true;
        }
        else if (p_equals_1_ instanceof ModelResourceLocation && super.equals(p_equals_1_))
        {
            ModelResourceLocation modelresourcelocation = (ModelResourceLocation)p_equals_1_;
            return this.variant.equals(modelresourcelocation.variant);
        }
        else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return 31 * super.hashCode() + this.variant.hashCode();
    }

    public String toString()
    {
        return super.toString() + '#' + this.variant;
    }
}
