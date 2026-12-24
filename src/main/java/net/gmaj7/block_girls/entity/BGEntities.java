package net.gmaj7.block_girls.entity;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.customGirls.*;
import net.gmaj7.block_girls.entity.custom.normalEtities.GirlArrow;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BGEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, BlockGirls.MODID);

    //girl
    public static final Supplier<EntityType<Dirt>> DIRT =
            ENTITY_TYPES.register("dirt_girl", () -> EntityType.Builder.<Dirt>of(Dirt::new, MobCategory.MISC)
                    .sized(0.9F, 1.98F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(BlockGirls.MODID, "dirt_girl"))));

    public static final Supplier<EntityType<GrassBlock>> GRASS_BLOCK =
            ENTITY_TYPES.register("grass_block_girl", () -> EntityType.Builder.<GrassBlock>of(GrassBlock::new, MobCategory.MISC)
                    .sized(0.9F, 1.98F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(BlockGirls.MODID, "grass_block_girl"))));

    public static final Supplier<EntityType<Farmland>> FARMLAND =
            ENTITY_TYPES.register("farmland_girl", () -> EntityType.Builder.<Farmland>of(Farmland::new, MobCategory.MISC)
                    .sized(0.9F, 1.98F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(BlockGirls.MODID, "farmland_girl"))));

    public static final Supplier<EntityType<DirtPath>> DIRT_PATH =
            ENTITY_TYPES.register("dirt_path_girl", () -> EntityType.Builder.<DirtPath>of(DirtPath::new, MobCategory.MISC)
                    .sized(0.9F, 1.98F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(BlockGirls.MODID, "dirt_path_girl"))));

    public static final Supplier<EntityType<FletchingTable>> FLETCHING_TABLE =
            ENTITY_TYPES.register("fletching_tale_girl", () -> EntityType.Builder.<FletchingTable>of(FletchingTable::new, MobCategory.MISC)
                    .sized(0.9F, 1.98F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(BlockGirls.MODID, "fletching_tale_girl"))));

    //other
    public static final Supplier<EntityType<GirlArrow>> GIRL_ARROW =
            ENTITY_TYPES.register("girl_arrow", () -> EntityType.Builder.<GirlArrow>of(GirlArrow::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(BlockGirls.MODID, "girl_arrow"))));

    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }
}
