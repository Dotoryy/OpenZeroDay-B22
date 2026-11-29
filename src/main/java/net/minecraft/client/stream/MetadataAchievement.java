package net.minecraft.client.stream;

import net.minecraft.stats.Achievement;

public class MetadataAchievement extends Metadata
{
    public MetadataAchievement(Achievement achievement)
    {
        super("achievement");
        this.processString("achievement_id", achievement.statId);
        this.processString("achievement_name", achievement.getStatName().getUnformattedText());
        this.processString("achievement_description", achievement.getDescription());
        this.applyString("Achievement \'" + achievement.getStatName().getUnformattedText() + "\' obtained!");
    }
}
