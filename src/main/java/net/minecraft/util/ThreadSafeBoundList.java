package net.minecraft.util;

import java.lang.reflect.Array;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ThreadSafeBoundList<T>
{
    private final T[] objectRefArray;
    private final Class <? extends T > memberField;
    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private int intValue;
    private int intValue2;

    public ThreadSafeBoundList(Class <? extends T > memberField, int value)
    {
        this.memberField = memberField;
        this.objectRefArray = (T[])Array.newInstance(memberField, value);
    }

    public T computeObjectFromObject(T t)
    {
        this.readWriteLock.writeLock().lock();
        this.objectRefArray[this.intValue2] = t;
        this.intValue2 = (this.intValue2 + 1) % this.fetchInt();

        if (this.intValue < this.fetchInt())
        {
            ++this.intValue;
        }

        this.readWriteLock.writeLock().unlock();
        return (T)t;
    }

    public int fetchInt()
    {
        this.readWriteLock.readLock().lock();
        int i = this.objectRefArray.length;
        this.readWriteLock.readLock().unlock();
        return i;
    }

    public T[] fetchObjectArray()
    {
        T[] at = (T[])((Object[])Array.newInstance(this.memberField, this.intValue));
        this.readWriteLock.readLock().lock();

        for (int i = 0; i < this.intValue; ++i)
        {
            int j = (this.intValue2 - this.intValue + i) % this.fetchInt();

            if (j < 0)
            {
                j += this.fetchInt();
            }

            at[i] = this.objectRefArray[j];
        }

        this.readWriteLock.readLock().unlock();
        return at;
    }
}
