package net.minecraft.client;

import intent.zeroday.module.impl.zerodays.FakeForge;

public class ClientBrandRetriever
{
    public static String getClientModName()
    {
        return FakeForge.activeState ? "fml,forge" : "vanilla";
    }
}
