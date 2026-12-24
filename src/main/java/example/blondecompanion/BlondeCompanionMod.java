/*     */ package example.blondecompanion;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import java.util.List;
/*     */ import net.fabricmc.fabric.api.event.player.UseBlockCallback;
/*     */ import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
/*     */ import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
/*     */ import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1299;
/*     */ import net.minecraft.class_1309;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1792;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2170;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_2591;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3244;
/*     */ import net.minecraft.class_3414;
/*     */ import net.minecraft.class_3917;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4970;
/*     */ import net.minecraft.class_7706;
/*     */ import net.minecraft.class_7923;
/*     */ 
/*     */ public class BlondeCompanionMod implements ModInitializer {
/*  38 */   public static final class_1299<CompanionEntity> COMPANION = (class_1299<CompanionEntity>)class_2378.method_10230((class_2378)class_7923.field_41177, 
/*     */       
/*  40 */       class_2960.method_60655("blondecompanion", "blonde_companion"), 
/*  41 */       class_1299.class_1300.method_5903(CompanionEntity::new, class_1311.field_6294)
/*  42 */       .method_17687(0.6F, 1.8F)
/*  43 */       .build());
/*     */   
/*     */   public static final String MOD_ID = "blondecompanion";
/*  46 */   public static final class_1792 CUTE_COMPANION_EGG = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, 
/*     */       
/*  48 */       class_2960.method_60655("blondecompanion", "cute_companion_egg"), new CuteCompanionEggItem((new class_1792.class_1793())
/*  49 */         .method_7889(1)));
/*     */ 
/*     */   
/*  52 */   public static final class_1792 DIAMOND_DANCE_DISC = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, 
/*     */       
/*  54 */       class_2960.method_60655("blondecompanion", "diamond_dance_disc"), new DiamondDanceDiscItem((new class_1792.class_1793())
/*  55 */         .method_7889(1)));
/*     */ 
/*     */   
/*  58 */   public static final class_1792 MARGO_REMOTE = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, 
/*     */       
/*  60 */       class_2960.method_60655("blondecompanion", "margo_remote"), new MargoRemoteItem((new class_1792.class_1793())
/*  61 */         .method_7889(1)));
/*     */ 
/*     */   
/*  64 */   public static final class_1792 MARGO_GREEN_IPHONE = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, 
/*     */       
/*  66 */       class_2960.method_60655("blondecompanion", "margo_green_iphone"), new class_1792((new class_1792.class_1793())
/*  67 */         .method_7889(1)));
/*     */ 
/*     */   
/*  70 */   public static final class_2248 MARGO_PINK_CHEST = (class_2248)class_2378.method_10230((class_2378)class_7923.field_41175, 
/*     */       
/*  72 */       class_2960.method_60655("blondecompanion", "margo_pink_chest"), new MargoPinkChestBlock(
/*  73 */         class_4970.class_2251.method_9630((class_4970)class_2246.field_10034)));
/*     */ 
/*     */   
/*  76 */   public static final class_1792 MARGO_PINK_CHEST_ITEM = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, 
/*     */       
/*  78 */       class_2960.method_60655("blondecompanion", "margo_pink_chest"), new class_1747(MARGO_PINK_CHEST, new class_1792.class_1793()));
/*     */ 
/*     */ 
/*     */   
/*  82 */   public static final class_2591<MargoPinkChestBlockEntity> MARGO_PINK_CHEST_BE = (class_2591<MargoPinkChestBlockEntity>)class_2378.method_10230(class_7923.field_41181, 
/*     */       
/*  84 */       class_2960.method_60655("blondecompanion", "margo_pink_chest"), 
/*  85 */       class_2591.class_2592.method_20528(MargoPinkChestBlockEntity::new, new class_2248[] { MARGO_PINK_CHEST }).method_11034(null));
/*     */ 
/*     */ 
/*     */   
/*  89 */   public static final class_3917<CompanionEquipmentScreenHandler> EQUIPMENT_HANDLER_TYPE = (class_3917<CompanionEquipmentScreenHandler>)class_2378.method_10230(class_7923.field_41187, 
/*     */       
/*  91 */       class_2960.method_60655("blondecompanion", "margo_equipment"), new class_3917(CompanionEquipmentScreenHandler::new, class_7701.field_40182));
/*     */ 
/*     */ 
/*     */   
/*  95 */   public static final class_3414 DANCE_MUSIC_EVENT = registerSound("dance_music");
/*  96 */   public static final class_3414 VOICE_WAIT_EVENT = registerSound("voice_wait");
/*  97 */   public static final class_3414 VOICE_AFK_EVENT = registerSound("voice_afk");
/*  98 */   public static final class_3414 VOICE_MEAT_EVENT = registerSound("voice_meat");
/*  99 */   public static final class_3414 VOICE_HUG_EVENT = registerSound("voice_hug");
/* 100 */   public static final class_3414 VOICE_PET_EVENT = registerSound("voice_pet");
/*     */   
/*     */   private static class_3414 registerSound(String name) {
/* 103 */     class_2960 id = class_2960.method_60655("blondecompanion", name);
/* 104 */     return (class_3414)class_2378.method_10230(class_7923.field_41172, id, class_3414.method_47908(id));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInitialize() {
/* 109 */     FabricDefaultAttributeRegistry.register(COMPANION, CompanionEntity.createCompanionAttributes());
/*     */     
/* 111 */     ItemGroupEvents.modifyEntriesEvent(class_7706.field_40205).register(entries -> entries.method_45421((class_1935)CUTE_COMPANION_EGG));
/* 112 */     ItemGroupEvents.modifyEntriesEvent(class_7706.field_41060).register(entries -> {
/*     */           entries.method_45421((class_1935)DIAMOND_DANCE_DISC);
/*     */           entries.method_45421((class_1935)MARGO_REMOTE);
/*     */           entries.method_45421((class_1935)MARGO_GREEN_IPHONE);
/*     */         });
/* 117 */     ItemGroupEvents.modifyEntriesEvent(class_7706.field_40197).register(entries -> entries.method_45421((class_1935)MARGO_PINK_CHEST_ITEM));
/*     */     
/* 119 */     PayloadTypeRegistry.playC2S().register(CompanionActionPayload.ID, CompanionActionPayload.CODEC);
/*     */     
/* 121 */     ServerPlayNetworking.registerGlobalReceiver(CompanionActionPayload.ID, (payload, context) -> {
/*     */           class_3222 player = context.player();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           context.server().execute(());
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register((LiteralArgumentBuilder)class_2170.method_9247("margotool").then(class_2170.method_9244("choice", (ArgumentType)StringArgumentType.word()).executes(()))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
/*     */           if (!world.field_9236 && player.method_5715()) {
/*     */             class_2338 pos = hitResult.method_17777();
/*     */             
/*     */             List<CompanionEntity> sleeping = world.method_8390(CompanionEntity.class, (new class_238(pos)).method_1014(2.5D), ());
/*     */             
/*     */             if (!sleeping.isEmpty()) {
/*     */               for (CompanionEntity c : sleeping) {
/*     */                 c.wakeUpWithMorning();
/*     */               }
/*     */               
/*     */               return class_1269.field_5812;
/*     */             } 
/*     */           } 
/*     */           return class_1269.field_5811;
/*     */         });
/* 184 */     ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> StarterEggGrant.onPlayerJoin(handler.field_14140));
/*     */ 
/*     */ 
/*     */     
/* 188 */     EntitySleepEvents.ALLOW_SLEEPING.register((player, sleepingPos) -> {
/*     */           List<CompanionEntity> list = player.method_37908().method_8390(CompanionEntity.class, (new class_238(sleepingPos)).method_1014(32.0D), class_1309::method_5805);
/*     */           for (CompanionEntity c : list)
/*     */             c.callToSleepWithOwner(sleepingPos); 
/*     */           return null;
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\BlondeCompanionMod.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */