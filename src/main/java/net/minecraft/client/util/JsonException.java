package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class JsonException extends IOException
{
    private final List<JsonException.Entry> itemList = Lists.<JsonException.Entry>newArrayList();
    private final String exceptionMessage;

    public JsonException(String message)
    {
        this.itemList.add(new JsonException.Entry());
        this.exceptionMessage = message;
    }

    public JsonException(String message, Throwable cause)
    {
        super(cause);
        this.itemList.add(new JsonException.Entry());
        this.exceptionMessage = message;
    }

    public void applyString2(String str)
    {
        ((JsonException.Entry)this.itemList.get(0)).applyString(str);
    }

    public void applyString3(String str)
    {
        ((JsonException.Entry)this.itemList.get(0)).textValue = str;
        this.itemList.add(0, new JsonException.Entry());
    }

    public String getMessage()
    {
        return "Invalid " + ((JsonException.Entry)this.itemList.get(this.itemList.size() - 1)).toString() + ": " + this.exceptionMessage;
    }

    public static JsonException computeJsonExceptionFromException(Exception exception)
    {
        if (exception instanceof JsonException)
        {
            return (JsonException)exception;
        }
        else
        {
            String s = exception.getMessage();

            if (exception instanceof FileNotFoundException)
            {
                s = "File not found";
            }

            return new JsonException(s, exception);
        }
    }

    public static class Entry
    {
        private String textValue;
        private final List<String> itemList;

        private Entry()
        {
            this.textValue = null;
            this.itemList = Lists.<String>newArrayList();
        }

        private void applyString(String str)
        {
            this.itemList.add(0, str);
        }

        public String fetchString()
        {
            return StringUtils.join((Iterable)this.itemList, "->");
        }

        public String toString()
        {
            return this.textValue != null ? (!this.itemList.isEmpty() ? this.textValue + " " + this.fetchString() : this.textValue) : (!this.itemList.isEmpty() ? "(Unknown file) " + this.fetchString() : "(Unknown file)");
        }
    }
}
