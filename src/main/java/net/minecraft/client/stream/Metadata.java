package net.minecraft.client.stream;

import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import java.util.Map;

public class Metadata
{
    private static final Gson gson = new Gson();
    private final String name;
    private String description;
    private Map<String, String> payload;

    public Metadata(String name, String description)
    {
        this.name = name;
        this.description = description;
    }

    public Metadata(String str)
    {
        this(str, (String)null);
    }

    public void applyString(String description)
    {
        this.description = description;
    }

    public String fetchString()
    {
        return this.description == null ? this.name : this.description;
    }

    public void processString(String str, String str2)
    {
        if (this.payload == null)
        {
            this.payload = Maps.<String, String>newHashMap();
        }

        if (this.payload.size() > 50)
        {
            throw new IllegalArgumentException("Metadata payload is full, cannot add more to it!");
        }
        else if (str == null)
        {
            throw new IllegalArgumentException("Metadata payload key cannot be null!");
        }
        else if (str.length() > 255)
        {
            throw new IllegalArgumentException("Metadata payload key is too long!");
        }
        else if (str2 == null)
        {
            throw new IllegalArgumentException("Metadata payload value cannot be null!");
        }
        else if (str2.length() > 255)
        {
            throw new IllegalArgumentException("Metadata payload value is too long!");
        }
        else
        {
            this.payload.put(str, str2);
        }
    }

    public String fetchString2()
    {
        return this.payload != null && !this.payload.isEmpty() ? gson.toJson((Object)this.payload) : null;
    }

    public String getName()
    {
        return this.name;
    }

    public String toString()
    {
        return Objects.toStringHelper(this).add("name", this.name).add("description", this.description).add("data", this.fetchString2()).toString();
    }
}
