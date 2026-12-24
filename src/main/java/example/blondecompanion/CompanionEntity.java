package example.blondecompanion;

import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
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

    public boolean isHuggingAnim() { return this.entityData.get(ANIM_STATE) == 1; }
    public void spawnParticles(ParticleOptions p, int count) {
        if (level() instanceof ServerLevel sw) {
            sw.sendParticles(p, getX(), getY() + 1.5D, getZ(), count, 0.3D, 0.3D, 0.3D, 0.02D);
        }
    }

    public void handleMenuAction(ServerPlayer p, int type, int val) {
        switch (type) {
            case 1 -> setMode(CompanionMode.byId(val));
            case 2 -> setOutfit(val);
            case 3 -> startHugCutscene(p);
            case 4 -> startPetCutscene(p);
            case 5 -> toggleBridalCarry(p);
            case 6 -> startCoupleDance(p);
            case 7 -> openEquipmentMenu(p);
            case 9 -> teleportToOwner(p);
            case 10 -> toggleOreFilterBit(val);
            case 11 -> toggleWoodFilterBit(val);
            case 12 -> toggleCropFilterBit(val);
            case 13 -> finishCurrentTaskAndDeposit(p);
        }
    }

    public void setOwnerUuid(UUID uuid) { this.ownerUuid = uuid; }
    public UUID getOwnerUuid() { return this.ownerUuid; }

    public Player getOwnerPlayer() {
        if (this.ownerUuid != null) {
            Player p = level().getPlayerByUUID(this.ownerUuid);
            if (p != null) return p;
        }
        return level().getNearestPlayer(this, 64.0D);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.chatCooldown > 0) this.chatCooldown--;
        if (!level().isClientSide) {
            syncEquipToEntity();
            if (getHealth() < getMaxHealth() && ++this.regenTicks >= 80) {
                this.regenTicks = 0;
                heal(1.0F);
            }
            if (this.animTimer > 0 && --this.animTimer == 0) {
                this.entityData.set(ANIM_STATE, 0);
            }
            if (getMode() == CompanionMode.SLEEP && level().isDay()) {
                wakeUpWithMorning();
            }

            Player owner = getOwnerPlayer();
            if (owner != null) {
                if (this.ownerUuid == null) this.ownerUuid = owner.getUUID();
                MargoVehicleRideHandler.tickVehicleAndCarry(this, owner);
                if (!isCarriedState() && !isPassenger() && distanceTo(owner)  0) {
                            MargoAfkPhoneHandler.tickPhoneCutscene(this, owner, getAfkPhoneScene(), --this.afkPhoneTimer);
                            if (this.afkPhoneTimer == 0) {
                                this.entityData.set(AFK_PHONE_SCENE, 0);
                            }
                        }
                    } else {
                        this.afkTicks = 0;
                        this.afkPhoneTimer = 0;
                        if (getAfkPhoneScene() != 0) {
                            this.entityData.set(AFK_PHONE_SCENE, 0);
                        }
                    }
                    this.lastOwnerPos = owner.position();
                }
            }
        }
    }

    private void syncEquipToEntity() {
        setItemSlot(EquipmentSlot.HEAD, this.equipInv.getItem(0));
        setItemSlot(EquipmentSlot.CHEST, this.equipInv.getItem(1));
        setItemSlot(EquipmentSlot.LEGS, this.equipInv.getItem(2));
        setItemSlot(EquipmentSlot.FEET, this.equipInv.getItem(3));

        CompanionMode mode = getMode();
        ItemStack best = ItemStack.EMPTY;
        for (int i = 4; i < 13; i++) {
            ItemStack st = this.equipInv.getItem(i);
            if (!st.isEmpty()) {
                if ((mode == CompanionMode.GUARD || getTarget() != null) && st.getItem() instanceof SwordItem) { best = st; break; }
                if (mode == CompanionMode.MINE && st.getItem() instanceof PickaxeItem) { best = st; break; }
                if (mode == CompanionMode.CHOP && st.getItem() instanceof AxeItem) { best = st; break; }
                if (mode == CompanionMode.FISH && st.getItem() instanceof FishingRodItem) { best = st; break; }
                if (mode == CompanionMode.FARM && st.getItem() instanceof HoeItem) { best = st; break; }
            }
        }
        if (best.isEmpty()) best = this.equipInv.getItem(4);
        setItemSlot(EquipmentSlot.MAINHAND, best);
    }

    private void checkToolRequirementForMode(CompanionMode mode) {
        String needed = switch (mode) {
            case MINE -> "pickaxe";
            case CHOP -> "axe";
            case FISH -> "rod";
            case GUARD -> "sword";
            default -> null;
        };

        if (needed == null || hasToolTypeInHotbar(needed)) return;
        if (tryTakeToolFromPinkChest(needed)) {
            sendRareMessage("Взяла инструмент из своего розового сундучка!");
            return;
        }
        this.pendingToolRequest = needed;
        Player owner = getOwnerPlayer();
        if (owner != null) {
            String ru = switch (needed) {
                case "pickaxe" -> "кирки";
                case "axe" -> "топора";
                case "rod" -> "удочки";
                default -> "меча";
            };
            MutableComponent msg = Component.literal("<Марго> У меня нет " + ru + " и в сундуке пусто. Дашь мне? ")
                    .append(Component.literal("[Дать]")
                            .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD)
                            .withStyle(s -> s.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/margotool yes"))))
                    .append(Component.literal(" "))
                    .append(Component.literal("[Не сейчас]")
                            .withStyle(ChatFormatting.RED)
                            .withStyle(s -> s.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/margotool no"))));
            owner.displayClientMessage(msg, false);
        }
    }

    private boolean hasToolTypeInHotbar(String type) {
        for (int i = 4; i < 13; i++) {
            if (matchesToolType(this.equipInv.getItem(i), type)) return true;
        }
        return false;
    }

    private boolean matchesToolType(ItemStack st, String type) {
        if (st.isEmpty()) return false;
        return switch (type) {
            case "pickaxe" -> st.getItem() instanceof PickaxeItem;
            case "axe" -> st.getItem() instanceof AxeItem;
            case "rod" -> st.getItem() instanceof FishingRodItem;
            case "sword" -> st.getItem() instanceof SwordItem;
            default -> false;
        };
    }

    private boolean tryTakeToolFromPinkChest(String type) {
        BlockPos chestPos = findNearestPinkChest(24);
        if (chestPos != null) {
            BlockEntity be = level().getBlockEntity(chestPos);
            if (be instanceof Container inv) {
                for (int s = 0; s < inv.getContainerSize(); s++) {
                    ItemStack st = inv.getItem(s);
                    if (matchesToolType(st, type)) {
                        for (int h = 4; h < 13; h++) {
                            if (this.equipInv.getItem(h).isEmpty()) {
                                this.equipInv.setItem(h, st.copy());
                                inv.setItem(s, ItemStack.EMPTY);
                                inv.setChanged();
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void acceptRequestedTool(ServerPlayer player) {
        if (this.pendingToolRequest == null) return;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack st = player.getInventory().getItem(i);
            if (matchesToolType(st, this.pendingToolRequest)) {
                for (int h = 4; h < 13; h++) {
                    if (this.equipInv.getItem(h).isEmpty()) {
                        this.equipInv.setItem(h, st.copy());
                        player.getInventory().setItem(i, ItemStack.EMPTY);
                        this.pendingToolRequest = null;
                        player.displayClientMessage(Component.literal("<Марго> Спасибо! Уже бегу работать ♥").withStyle(ChatFormatting.LIGHT_PURPLE), false);
                        return;
                    }
                }
            }
        }
        player.displayClientMessage(Component.literal("<Марго> У тебя в инвентаре тоже не нашлось этого инструмента..."), false);
        this.pendingToolRequest = null;
    }

    public void declineRequestedTool(ServerPlayer player) {
        this.pendingToolRequest = null;
        setMode(CompanionMode.FOLLOW);
        player.displayClientMessage(Component.literal("<Марго> Хорошо, тогда просто побуду рядом!"), false);
    }

    public void finishCurrentTaskAndDeposit(ServerPlayer player) {
        getNavigation().stop();
        setTarget(null);
        this.forceDepositNow = true;
        setMode(CompanionMode.FOLLOW);
        if (!this.lootInv.isEmpty()) {
            player.displayClientMessage(Component.literal("<Марго> Заканчиваю работу! Отношу добычу в свой розовый сундук...").withStyle(ChatFormatting.LIGHT_PURPLE), false);
        } else {
            this.forceDepositNow = false;
            player.displayClientMessage(Component.literal("<Марго> Задача завершена, рюкзак пуст — я рядом!"), false);
        }
    }

    public BlockPos findNearestPinkChest(int radius) {
        BlockPos origin = blockPosition();
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;
    @Override
    public void tick() {
        super.tick();
        if (this.chatCooldown > 0) this.chatCooldown--;
        if (!level().isClientSide) {
            syncEquipToEntity();
            if (getHealth() < getMaxHealth() && ++this.regenTicks >= 80) {
                this.regenTicks = 0;
                heal(1.0F);
            }
            if (this.animTimer > 0 && --this.animTimer == 0) {
                this.entityData.set(ANIM_STATE, 0);
            }
            if (getMode() == CompanionMode.SLEEP && level().isDay()) {
                wakeUpWithMorning();
            }

            Player owner = getOwnerPlayer();
            if (owner != null) {
                if (this.ownerUuid == null) this.ownerUuid = owner.getUUID();
                MargoVehicleRideHandler.tickVehicleAndCarry(this, owner);
                boolean isClose = distanceTo(owner)  0) {
                            MargoAfkPhoneHandler.tickPhoneCutscene(this, owner, getAfkPhoneScene(), --this.afkPhoneTimer);
                            if (this.afkPhoneTimer == 0) {
                                this.entityData.set(AFK_PHONE_SCENE, 0);
                            }
                        }
                    } else {
                        this.afkTicks = 0;
                        this.afkPhoneTimer = 0;
                        if (getAfkPhoneScene() != 0) {
                            this.entityData.set(AFK_PHONE_SCENE, 0);
                        }
                    }
                    this.lastOwnerPos = owner.position();
                }
            }
        }
    }

    private void syncEquipToEntity() {
        setItemSlot(EquipmentSlot.HEAD, this.equipInv.getItem(0));
        setItemSlot(EquipmentSlot.CHEST, this.equipInv.getItem(1));
        setItemSlot(EquipmentSlot.LEGS, this.equipInv.getItem(2));
        setItemSlot(EquipmentSlot.FEET, this.equipInv.getItem(3));

        CompanionMode mode = getMode();
        ItemStack best = ItemStack.EMPTY;
        for (int i = 4; i < 13; i++) {
            ItemStack st = this.equipInv.getItem(i);
            if (!st.isEmpty()) {
                if ((mode == CompanionMode.GUARD || getTarget() != null) && st.getItem() instanceof SwordItem) { best = st; break; }
                if (mode == CompanionMode.MINE && st.getItem() instanceof PickaxeItem) { best = st; break; }
                if (mode == CompanionMode.CHOP && st.getItem() instanceof AxeItem) { best = st; break; }
                if (mode == CompanionMode.FISH && st.getItem() instanceof FishingRodItem) { best = st; break; }
                if (mode == CompanionMode.FARM && st.getItem() instanceof HoeItem) { best = st; break; }
            }
        }
        if (best.isEmpty()) best = this.equipInv.getItem(4);
        setItemSlot(EquipmentSlot.MAINHAND, best);
    }

    private void checkToolRequirementForMode(CompanionMode mode) {
        String needed = switch (mode) {
            case MINE -> "pickaxe";
            case CHOP -> "axe";
            case FISH -> "rod";
            case GUARD -> "sword";
            default -> null;
        };

        if (needed == null || hasToolTypeInHotbar(needed)) return;
        if (tryTakeToolFromPinkChest(needed)) {
            sendRareMessage("Взяла инструмент из своего розового сундучка!");
            return;
        }
        this.pendingToolRequest = needed;
        Player owner = getOwnerPlayer();
        if (owner != null) {
            String ru = switch (needed) {
                case "pickaxe" -> "кирки";
                case "axe" -> "топора";
                case "rod" -> "удочки";
                default -> "меча";
            };
            MutableComponent msg = Component.literal("<Марго> У меня нет " + ru + " и в сундуке пусто. Дашь мне? ")
                    .append(Component.literal("[Дать]")
                            .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD)
                            .withStyle(s -> s.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/margotool yes"))))
                    .append(Component.literal(" "))
                    .append(Component.literal("[Не сейчас]")
                            .withStyle(ChatFormatting.RED)
                            .withStyle(s -> s.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/margotool no"))));
            owner.displayClientMessage(msg, false);
        }
    }

    private boolean hasToolTypeInHotbar(String type) {
        for (int i = 4; i < 13; i++) {
            if (matchesToolType(this.equipInv.getItem(i), type)) return true;
        }
        return false;
    }

    private boolean matchesToolType(ItemStack st, String type) {
        if (st.isEmpty()) return false;
        return switch (type) {
            case "pickaxe" -> st.getItem() instanceof PickaxeItem;
            case "axe" -> st.getItem() instanceof AxeItem;
            case "rod" -> st.getItem() instanceof FishingRodItem;
            case "sword" -> st.getItem() instanceof SwordItem;
            default -> false;
        };
    }

    private boolean tryTakeToolFromPinkChest(String type) {
        BlockPos chestPos = findNearestPinkChest(24);
        if (chestPos != null) {
            BlockEntity be = level().getBlockEntity(chestPos);
            if (be instanceof Container inv) {
                for (int s = 0; s < inv.getContainerSize(); s++) {
                    ItemStack st = inv.getItem(s);
                    if (matchesToolType(st, type)) {
                        for (int h = 4; h < 13; h++) {
                            if (this.equipInv.getItem(h).isEmpty()) {
                                this.equipInv.setItem(h, st.copy());
                                inv.setItem(s, ItemStack.EMPTY);
                                inv.setChanged();
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void acceptRequestedTool(ServerPlayer player) {
        if (this.pendingToolRequest == null) return;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack st = player.getInventory().getItem(i);
            if (matchesToolType(st, this.pendingToolRequest)) {
                for (int h = 4; h < 13; h++) {
                    if (this.equipInv.getItem(h).isEmpty()) {
                        this.equipInv.setItem(h, st.copy());
                        player.getInventory().setItem(i, ItemStack.EMPTY);
                        this.pendingToolRequest = null;
                        player.displayClientMessage(Component.literal("<Марго> Спасибо! Уже бегу работать ♥").withStyle(ChatFormatting.LIGHT_PURPLE), false);
                        return;
                    }
                }
            }
        }
        player.displayClientMessage(Component.literal("<Марго> У тебя в инвентаре тоже не нашлось этого инструмента..."), false);
        this.pendingToolRequest = null;
    }

    public void declineRequestedTool(ServerPlayer player) {
        this.pendingToolRequest = null;
        setMode(CompanionMode.FOLLOW);
        player.displayClientMessage(Component.literal("<Марго> Хорошо, тогда просто побуду рядом!"), false);
    }

    public void finishCurrentTaskAndDeposit(ServerPlayer player) {
        getNavigation().stop();
        setTarget(null);
        this.forceDepositNow = true;
        setMode(CompanionMode.FOLLOW);
        if (!this.lootInv.isEmpty()) {
            player.displayClientMessage(Component.literal("<Марго> Заканчиваю работу! Отношу добычу в свой розовый сундук...").withStyle(ChatFormatting.LIGHT_PURPLE), false);
        } else {
            this.forceDepositNow = false;
            player.displayClientMessage(Component.literal("<Марго> Задача завершена, рюкзак пуст — я рядом!"), false);
        }
    }

    public BlockPos findNearestPinkChest(int radius) {
        BlockPos origin = blockPosition();
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;
        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-radius, -8, -radius), origin.offset(radius, 8, radius))) {
            if (level().getBlockState(pos).is(BlondeCompanionMod.MARGO_PINK_CHEST)) {
                double d = pos.distSqr(origin);
                if (d < bestDist) {
                    bestDist = d;
                    best = pos.immutable();
                }
            }
        }
        return best;
    }

    public boolean isLoot80PercentFull() {
        int filled = 0;
        for (int i = 0; i < this.lootInv.getContainerSize(); i++) {
            if (!this.lootInv.getItem(i).isEmpty()) filled++;
        }
        return filled >= 12;
    }

    public void depositAllLootToChest(BlockPos chestPos) {
        BlockEntity be = level().getBlockEntity(chestPos);
        if (be instanceof Container inv) {
            for (int i = 0; i < this.lootInv.getContainerSize(); i++) {
                ItemStack stack = this.lootInv.getItem(i);
                if (!stack.isEmpty()) {
                    for (int s = 0; s < inv.getContainerSize(); s++) {
                        ItemStack target = inv.getItem(s);
                        if (target.isEmpty()) {
                            inv.setItem(s, stack.copy());
