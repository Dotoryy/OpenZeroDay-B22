package net.minecraft.util;

public class LongHashMap<V>
{
    private transient LongHashMap.Entry<V>[] hashArray = new LongHashMap.Entry[4096];
    private transient int numHashElements;
    private int mask;
    private int capacity = 3072;
    private final float percentUseable = 0.75F;
    private transient volatile int modCount;

    public LongHashMap()
    {
        this.mask = this.hashArray.length - 1;
    }

    private static int getHashedKey(long originalKey)
    {
        return (int)(originalKey ^ originalKey >>> 27);
    }

    private static int hash(int integer)
    {
        integer = integer ^ integer >>> 20 ^ integer >>> 12;
        return integer ^ integer >>> 7 ^ integer >>> 4;
    }

    private static int getHashIndex(int value, int value2)
    {
        return value & value2;
    }

    public int getNumHashElements()
    {
        return this.numHashElements;
    }

    public V getValueByKey(long timestampMs)
    {
        int i = getHashedKey(timestampMs);

        for (LongHashMap.Entry<V> entry = this.hashArray[getHashIndex(i, this.mask)]; entry != null; entry = entry.nextEntry)
        {
            if (entry.key == timestampMs)
            {
                return entry.value;
            }
        }

        return (V)((Object)null);
    }

    public boolean containsItem(long timestampMs)
    {
        return this.getEntry(timestampMs) != null;
    }

    final LongHashMap.Entry<V> getEntry(long timestampMs)
    {
        int i = getHashedKey(timestampMs);

        for (LongHashMap.Entry<V> entry = this.hashArray[getHashIndex(i, this.mask)]; entry != null; entry = entry.nextEntry)
        {
            if (entry.key == timestampMs)
            {
                return entry;
            }
        }

        return null;
    }

    public void add(long timestampMs, V v)
    {
        int i = getHashedKey(timestampMs);
        int j = getHashIndex(i, this.mask);

        for (LongHashMap.Entry<V> entry = this.hashArray[j]; entry != null; entry = entry.nextEntry)
        {
            if (entry.key == timestampMs)
            {
                entry.value = v;
                return;
            }
        }

        ++this.modCount;
        this.createKey(i, timestampMs, v, j);
    }

    private void resizeTable(int value)
    {
        LongHashMap.Entry<V>[] entry = this.hashArray;
        int i = entry.length;

        if (i == 1073741824)
        {
            this.capacity = Integer.MAX_VALUE;
        }
        else
        {
            LongHashMap.Entry<V>[] entry1 = new LongHashMap.Entry[value];
            this.copyHashTableTo(entry1);
            this.hashArray = entry1;
            this.mask = this.hashArray.length - 1;
            float f = (float)value;
            this.getClass();
            this.capacity = (int)(f * 0.75F);
        }
    }

    private void copyHashTableTo(LongHashMap.Entry<V>[] entryArray)
    {
        LongHashMap.Entry<V>[] entry = this.hashArray;
        int i = entryArray.length;

        for (int j = 0; j < entry.length; ++j)
        {
            LongHashMap.Entry<V> entry1 = entry[j];

            if (entry1 != null)
            {
                entry[j] = null;

                while (true)
                {
                    LongHashMap.Entry<V> entry2 = entry1.nextEntry;
                    int k = getHashIndex(entry1.hash, i - 1);
                    entry1.nextEntry = entryArray[k];
                    entryArray[k] = entry1;
                    entry1 = entry2;

                    if (entry2 == null)
                    {
                        break;
                    }
                }
            }
        }
    }

    public V remove(long timestampMs)
    {
        LongHashMap.Entry<V> entry = this.removeKey(timestampMs);
        return (V)(entry == null ? null : entry.value);
    }

    final LongHashMap.Entry<V> removeKey(long timestampMs)
    {
        int i = getHashedKey(timestampMs);
        int j = getHashIndex(i, this.mask);
        LongHashMap.Entry<V> entry = this.hashArray[j];
        LongHashMap.Entry<V> entry1;
        LongHashMap.Entry<V> entry2;

        for (entry1 = entry; entry1 != null; entry1 = entry2)
        {
            entry2 = entry1.nextEntry;

            if (entry1.key == timestampMs)
            {
                ++this.modCount;
                --this.numHashElements;

                if (entry == entry1)
                {
                    this.hashArray[j] = entry2;
                }
                else
                {
                    entry.nextEntry = entry2;
                }

                return entry1;
            }

            entry = entry1;
        }

        return entry1;
    }

    private void createKey(int value, long timestampMs, V v, int value2)
    {
        LongHashMap.Entry<V> entry = this.hashArray[value2];
        this.hashArray[value2] = new LongHashMap.Entry(value, timestampMs, v, entry);

        if (this.numHashElements++ >= this.capacity)
        {
            this.resizeTable(2 * this.hashArray.length);
        }
    }

    public double getKeyDistribution()
    {
        int i = 0;

        for (int j = 0; j < this.hashArray.length; ++j)
        {
            if (this.hashArray[j] != null)
            {
                ++i;
            }
        }

        return 1.0D * (double)i / (double)this.numHashElements;
    }

    static class Entry<V>
    {
        final long key;
        V value;
        LongHashMap.Entry<V> nextEntry;
        final int hash;

        Entry(int hash, long key, V value, LongHashMap.Entry<V> nextEntry)
        {
            this.value = value;
            this.nextEntry = nextEntry;
            this.key = key;
            this.hash = hash;
        }

        public final long getKey()
        {
            return this.key;
        }

        public final V getValue()
        {
            return this.value;
        }

        public final boolean equals(Object p_equals_1_)
        {
            if (!(p_equals_1_ instanceof LongHashMap.Entry))
            {
                return false;
            }
            else
            {
                LongHashMap.Entry<V> entry = (LongHashMap.Entry)p_equals_1_;
                Object object = Long.valueOf(this.getKey());
                Object object1 = Long.valueOf(entry.getKey());

                if (object == object1 || object != null && object.equals(object1))
                {
                    Object object2 = this.getValue();
                    Object object3 = entry.getValue();

                    if (object2 == object3 || object2 != null && object2.equals(object3))
                    {
                        return true;
                    }
                }

                return false;
            }
        }

        public final int hashCode()
        {
            return LongHashMap.getHashedKey(this.key);
        }

        public final String toString()
        {
            return this.getKey() + "=" + this.getValue();
        }
    }
}
