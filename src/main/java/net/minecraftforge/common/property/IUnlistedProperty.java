package net.minecraftforge.common.property;

public interface IUnlistedProperty<V>
{
    String getName();

    boolean isValid(V v);

    Class<V> getType();

    String valueToString(V v1);
}
