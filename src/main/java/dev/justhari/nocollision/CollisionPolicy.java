package dev.justhari.nocollision;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public final class CollisionPolicy {
    private static final TagKey<EntityType<?>> AFFECTED = TagKey.of(
        RegistryKeys.ENTITY_TYPE, new Identifier("mr_no_collision","affected"));

    public static boolean skip(Entity entity) {
        return !entity.getWorld().isClient && entity.getType().isIn(AFFECTED)
            && !entity.getCommandTags().contains("doCollision");
    }
}
