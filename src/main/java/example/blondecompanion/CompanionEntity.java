package example.blondecompanion;

import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public class CompanionEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> OUTFIT = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EMOTION = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> CARRIED_STATE = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> SLEEP_YAW = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> NEAR_BED = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ORE_FILTER = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> WOOD_FILTER = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> CROP_FILTER = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> AFK_PHONE_SCENE = SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);

    public final SimpleContainer lootInv = new SimpleContainer(15);
    public final SimpleContainer equipInv = new SimpleContainer(13);

    private UUID ownerUuid;
    private int animTimer = 0;
    private int afkTicks = 0;
    private int afkPhoneTimer = 0;
    private int chatCooldown = 0;
    private int regenTicks = 0;
    private Vec3 lastOwnerPos = Vec3.ZERO;
    private String pendingToolRequest = null;
    private boolean forceDepositNow = false;
    private BlockPos targetBedPos = null;

    public CompanionEntity(EntityType<? extends PathfinderMob> type, Level world) {
        super(type, world);
        setCustomName(Component.literal("Марго"));
        setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createCompanionAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(MODE, CompanionMode.FOLLOW.getId());
        builder.define(OUTFIT, 0);
        builder.define(EMOTION, CompanionEmotion.HAPPY.getId());
        builder.define(CARRIED_STATE, false);
        builder.define(ANIM_STATE, 0);
        builder.define(SLEEP_YAW, 0.0F);
        builder.define(NEAR_BED, false);
        builder.define(ORE_FILTER, 255);
        builder.define(WOOD_FILTER, 255);
        builder.define(CROP_FILTER, 15);
        builder.define(AFK_PHONE_SCENE, 0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15D, true));
        this.goalSelector.addGoal(2, new DepositToPinkChestGoal(this));
        this.goalSelector.addGoal(3, new CompanionSleepGoal(this));
        this.goalSelector.addGoal(4, new CompanionMineGoal(this));
        this.goalSelector.addGoal(5, new CompanionChopGoal(this));
        this.goalSelector.addGoal(6, new CompanionFarmGoal(this));
        this.goalSelector.addGoal(7, new CompanionFishGoal(this));
        this.goalSelector.addGoal(8, new CompanionFollowGoal(this));
        this.goalSelector.addGoal(9, new WaterAvoidingRandomStrollGoal(this, 0.85D) {
            @Override
            public boolean canUse() {
                return CompanionEntity.this.getMode() == CompanionMode.WANDER && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return CompanionEntity.this.getMode() == CompanionMode.WANDER && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(11, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Monster.class, true, t ->
                getMode() == CompanionMode.GUARD || getMode() == CompanionMode.MINE));
    }

    public CompanionMode getMode() {
        return CompanionMode.byId(this.entityData.get(MODE));
    }

    public void setMode(CompanionMode mode) {
        this.entityData.set(MODE, mode.getId());
        if (mode != CompanionMode.SLEEP) {
            this.entityData.set(NEAR_BED, false);
            this.targetBedPos = null;
        }
        if (!level().isClientSide) {
            checkToolRequirementForMode(mode);
        }
    }

    public int getOutfit() { return this.entityData.get(OUTFIT); }
    public void setOutfit(int id) { this.entityData.set(OUTFIT, Math.max(0, Math.min(3, id))); }
    public CompanionEmotion getEmotion() { return CompanionEmotion.byId(this.entityData.get(EMOTION)); }
    public void setEmotion(CompanionEmotion em) { this.entityData.set(EMOTION, em.getId()); }
    public boolean isCarriedState() { return this.entityData.get(CARRIED_STATE); }
    public float getSleepYaw() { return this.entityData.get(SLEEP_YAW); }
    public boolean isNearBed() { return this.entityData.get(NEAR_BED); }
    public int getAfkPhoneScene() { return this.entityData.get(AFK_PHONE_SCENE); }

    public int getOreFilter() { return this.entityData.get(ORE_FILTER); }
    public void toggleOreFilterBit(int bit) { this.entityData.set(ORE_FILTER, getOreFilter() ^ (1 << bit)); }
    public int getWoodFilter() { return this.entityData.get(WOOD_FILTER); }
    public void toggleWoodFilterBit(int bit) { this.entityData.set(WOOD_FILTER, getWoodFilter() ^ (1 << bit)); }
    public int getCropFilter() { return this.entityData.get(CROP_FILTER); }
    public void toggleCropFilterBit(int bit) { this.entityData.set(CROP_FILTER, getCropFilter() ^ (1 << bit)); }

    public boolean isSitting() { return getMode() == CompanionMode.SIT; }
    public void setSitting(boolean sit) { setMode(sit ? CompanionMode.SIT : CompanionMode.FOLLOW); }
