package example.blondecompanion;

import com.mojang.brigadier.arguments.StringArgumentType;
import java.util.List;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;

public class BlondeCompanionMod implements ModInitializer {
    public static final String MOD_ID = "blondecompanion";

    public static final EntityType<CompanionEntity> COMPANION = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "blonde_companion"),
            EntityType.Builder.of(CompanionEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .build());

    public static final Item CUTE_COMPANION_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "cute_companion_egg"),
            new CuteCompanionEggItem(new Item.Properties().stacksTo(1)));

    public static final Item DIAMOND_DANCE_DISC = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "diamond_dance_disc"),
            new DiamondDanceDiscItem(new Item.Properties().stacksTo(1)));

    public static final Item MARGO_REMOTE = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "margo_remote"),
            new MargoRemoteItem(new Item.Properties().stacksTo(1)));

    public static final Item MARGO_GREEN_IPHONE = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "margo_green_iphone"),
            new Item(new Item.Properties().stacksTo(1)));

    public static final Block MARGO_PINK_CHEST = Registry.register(
            BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "margo_pink_chest"),
            new MargoPinkChestBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHEST)));

    public static final Item MARGO_PINK_CHEST_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "margo_pink_chest"),
            new BlockItem(MARGO_PINK_CHEST, new Item.Properties()));

    public static final BlockEntityType<MargoPinkChestBlockEntity> MARGO_PINK_CHEST_BE = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "margo_pink_chest"),
            BlockEntityType.Builder.of(MargoPinkChestBlockEntity::new, MARGO_PINK_CHEST).build(null));

    public static final MenuType<CompanionEquipmentScreenHandler> EQUIPMENT_HANDLER_TYPE = Registry.register(
            BuiltInRegistries.MENU,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "margo_equipment"),
            new MenuType<>(CompanionEquipmentScreenHandler::new, FeatureFlags.VANILLA_SET));

    public static final SoundEvent DANCE_MUSIC_EVENT = registerSound("dance_music");
    public static final SoundEvent VOICE_WAIT_EVENT = registerSound("voice_wait");
    public static final SoundEvent VOICE_AFK_EVENT = registerSound("voice_afk");
    public static final SoundEvent VOICE_MEAT_EVENT = registerSound("voice_meat");
    public static final SoundEvent VOICE_HUG_EVENT = registerSound("voice_hug");
    public static final SoundEvent VOICE_PET_EVENT = registerSound("voice_pet");

    private static SoundEvent registerSound(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(COMPANION, CompanionEntity.createCompanionAttributes());

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> entries.accept(CUTE_COMPANION_EGG));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(DIAMOND_DANCE_DISC);
            entries.accept(MARGO_REMOTE);
            entries.accept(MARGO_GREEN_IPHONE);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> entries.accept(MARGO_PINK_CHEST_ITEM));

        PayloadTypeRegistry.playC2S().register(CompanionActionPayload.ID, CompanionActionPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(CompanionActionPayload.ID, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                Entity entity = player.serverLevel().getEntity(payload.entityId());
                if (entity instanceof CompanionEntity margo) {
                    margo.handleMenuAction(player, payload.actionType(), payload.value());
                }
            });
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("margotool")
                        .then(Commands.argument("choice", StringArgumentType.word())
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    String choice = StringArgumentType.getString(ctx, "choice");
                                    List<CompanionEntity> list = player.serverLevel().getEntitiesOfClass(
                                            CompanionEntity.class,
                                            new AABB(player.blockPosition()).inflate(32.0D),
                                            LivingEntity::isAlive);
                                    for (CompanionEntity margo : list) {
                                        if ("yes".equalsIgnoreCase(choice)) {
                                            margo.acceptRequestedTool(player);
                                        } else if ("no".equalsIgnoreCase(choice)) {
                                            margo.declineRequestedTool(player);
                                        }
                                    }
                                    return 1;
                                }))));

        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (!world.isClientSide && player.isShiftKeyDown()) {
                BlockPos pos = hitResult.getBlockPos();
                List<CompanionEntity> sleeping = world.getEntitiesOfClass(
                        CompanionEntity.class,
                        new AABB(pos).inflate(2.5D),
                        c -> c.isAlive() && c.getMode() == CompanionMode.SLEEP);
                if (!sleeping.isEmpty()) {
                    for (CompanionEntity c : sleeping) {
                        c.wakeUpWithMorning();
                    }
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> StarterEggGrant.onPlayerJoin(handler.player));

        EntitySleepEvents.ALLOW_SLEEPING.register((player, sleepingPos) -> {
            List<CompanionEntity> list = player.level().getEntitiesOfClass(
                    CompanionEntity.class,
                    new AABB(sleepingPos).inflate(32.0D),
                    LivingEntity::isAlive);
            for (CompanionEntity c : list) {
                c.callToSleepWithOwner(sleepingPos);
            }
            return null;
        });
    }
}
