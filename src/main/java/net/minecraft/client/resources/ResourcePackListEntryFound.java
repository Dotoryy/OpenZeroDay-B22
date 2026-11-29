package net.minecraft.client.resources;

import net.minecraft.client.gui.GuiScreenResourcePacks;

public class ResourcePackListEntryFound extends ResourcePackListEntry
{
    private final ResourcePackRepository.Entry entry;

    public ResourcePackListEntryFound(GuiScreenResourcePacks resourcePacksGUIIn, ResourcePackRepository.Entry mapEntry)
    {
        super(resourcePacksGUIIn);
        this.entry = mapEntry;
    }

    protected void handleAction()
    {
        this.entry.bindTexturePackIcon(this.mc.getTextureManager());
    }

    protected int fetchInt()
    {
        return this.entry.fetchInt();
    }

    protected String fetchString()
    {
        return this.entry.getTexturePackDescription();
    }

    protected String fetchString2()
    {
        return this.entry.getResourcePackName();
    }

    public ResourcePackRepository.Entry getEntry()
    {
        return this.entry;
    }
}
