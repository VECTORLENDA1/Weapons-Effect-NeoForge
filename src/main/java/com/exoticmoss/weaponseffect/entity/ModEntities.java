package com.exoticmoss.weaponseffect.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.exoticmoss.weaponseffect.entity.custom.LanceProjectileEntity;
import com.exoticmoss.weaponseffect.entity.custom.WitherRainSkull;
import com.exoticmoss.weaponseffect.entity.custom.FlameWaveEntity;
import com.exoticmoss.weaponseffect.entity.custom.ShockwaveEntity;
import com.exoticmoss.weaponseffect.entity.custom.IceLotusEntity;
import com.exoticmoss.weaponseffect.entity.custom.IceShardEntity;
import com.exoticmoss.weaponseffect.entity.custom.PoisonCloudEntity;
import com.exoticmoss.weaponseffect.entity.custom.DarknessSlamEntity;
import com.exoticmoss.weaponseffect.entity.custom.DashEntity;
import com.exoticmoss.weaponseffect.entity.custom.SmokeBombEntity;
import com.exoticmoss.weaponseffect.entity.custom.ThrownAxeEntity;
import com.exoticmoss.weaponseffect.ritual.SoulEntity;
import com.exoticmoss.weaponseffect.ritual.SoulRitualEntity;

import static com.exoticmoss.weaponseffect.WeaponsEffect.MODID;


public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<BlackHoleEntity>> BLACK_HOLE =
            ENTITY_TYPES.register("black_hole", () -> EntityType.Builder.<BlackHoleEntity>of(BlackHoleEntity::new, MobCategory.MISC).sized(2.0F, 2.0F).build("black_hole"));

    public static final DeferredHolder<EntityType<?>, EntityType<LanceProjectileEntity>> LANCE =
            ENTITY_TYPES.register("lance", () -> EntityType.Builder.<LanceProjectileEntity>of(LanceProjectileEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20).build("lance"));

    public static final DeferredHolder<EntityType<?>, EntityType<WitherRainSkull>> WITHER_RAIN_SKULL =
            ENTITY_TYPES.register("wither_rain_skull", () -> EntityType.Builder.<WitherRainSkull>of(WitherRainSkull::new, MobCategory.MISC).sized(0.3125F, 0.3125F).clientTrackingRange(4).updateInterval(1).build("wither_rain_skull"));

    public static final DeferredHolder<EntityType<?>, EntityType<FlameWaveEntity>> FLAME_WAVE =
            ENTITY_TYPES.register("flame_wave", () -> EntityType.Builder.<FlameWaveEntity>of(FlameWaveEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(20).build("flame_wave"));

    public static final DeferredHolder<EntityType<?>, EntityType<IceShardEntity>> ICE_SHARD =
            ENTITY_TYPES.register("ice_shard", () -> EntityType.Builder.<IceShardEntity>of(IceShardEntity::new, MobCategory.MISC).sized(0.3F, 0.3F).clientTrackingRange(8).updateInterval(1).build("ice_shard"));

    public static final DeferredHolder<EntityType<?>, EntityType<PoisonCloudEntity>> POISON_CLOUD =
            ENTITY_TYPES.register("poison_cloud", () -> EntityType.Builder.<PoisonCloudEntity>of(PoisonCloudEntity::new, MobCategory.MISC).sized(1.0F, 1.0F).clientTrackingRange(8).updateInterval(2).build("poison_cloud"));

    public static final DeferredHolder<EntityType<?>, EntityType<ShockwaveEntity>> SHOCKWAVE =
            ENTITY_TYPES.register("shockwave", () -> EntityType.Builder.<ShockwaveEntity>of(ShockwaveEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(20).build("shockwave"));

    public static final DeferredHolder<EntityType<?>, EntityType<IceLotusEntity>> ICE_LOTUS =
            ENTITY_TYPES.register("ice_lotus", () -> EntityType.Builder.<IceLotusEntity>of(IceLotusEntity::new, MobCategory.MISC).sized(0.8F, 0.4F).clientTrackingRange(8).updateInterval(20).build("ice_lotus"));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulRitualEntity>> SOUL_RITUAL =
            ENTITY_TYPES.register("soul_ritual", () -> EntityType.Builder.<SoulRitualEntity>of(SoulRitualEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(2).build("soul_ritual"));

    public static final DeferredHolder<EntityType<?>, EntityType<SoulEntity>> SOUL =
            ENTITY_TYPES.register("soul", () -> EntityType.Builder.<SoulEntity>of(SoulEntity::new, MobCategory.MISC).sized(0.3F, 0.3F).clientTrackingRange(8).updateInterval(1).build("soul"));

    public static final DeferredHolder<EntityType<?>, EntityType<SmokeBombEntity>> SMOKE_BOMB =
            ENTITY_TYPES.register("smoke_bomb", () -> EntityType.Builder.<SmokeBombEntity>of(SmokeBombEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(20).build("smoke_bomb"));

    public static final DeferredHolder<EntityType<?>, EntityType<DashEntity>> DASH =
            ENTITY_TYPES.register("dash", () -> EntityType.Builder.<DashEntity>of(DashEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(1).build("dash"));

    public static final DeferredHolder<EntityType<?>, EntityType<ThrownAxeEntity>> THROWN_AXE =
            ENTITY_TYPES.register("thrown_axe", () -> EntityType.Builder.<ThrownAxeEntity>of(ThrownAxeEntity::new, MobCategory.MISC).sized(0.8F, 0.8F).clientTrackingRange(8).updateInterval(1).build("thrown_axe"));

    public static final DeferredHolder<EntityType<?>, EntityType<DarknessSlamEntity>> DARKNESS_SLAM =
            ENTITY_TYPES.register("darkness_slam", () -> EntityType.Builder.<DarknessSlamEntity>of(DarknessSlamEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(1).build("darkness_slam"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
