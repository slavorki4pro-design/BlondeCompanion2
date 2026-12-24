/*    */ package example.blondecompanion;
/*    */ import java.util.List;
/*    */ import net.fabricmc.api.ClientModInitializer;
/*    */ import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
/*    */ import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
/*    */ import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_238;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3929;
/*    */ import net.minecraft.class_5498;
/*    */ import net.minecraft.class_5601;
/*    */ import net.minecraft.class_5617;
/*    */ 
/*    */ public class BlondeCompanionClient implements ClientModInitializer {
/* 17 */   public static final class_5601 COMPANION_LAYER = new class_5601(
/* 18 */       class_2960.method_60655("blondecompanion", "blonde_companion"), "main");
/*    */ 
/*    */ 
/*    */   
/* 22 */   public static int activePlayerCutscene = 0;
/* 23 */   private static int cutsceneCameraTicks = 0;
/* 24 */   private static class_5498 savedPerspective = null;
/*    */   private static boolean wasInAfkPov = false;
/*    */   
/*    */   public static void triggerThirdPersonCutscene(int ticks) {
/* 28 */     class_310 client = class_310.method_1551();
/* 29 */     if (client.field_1690 != null) {
/* 30 */       if (cutsceneCameraTicks <= 0) {
/* 31 */         savedPerspective = client.field_1690.method_31044();
/*    */       }
/* 33 */       client.field_1690.method_31043(class_5498.field_26665);
/* 34 */       cutsceneCameraTicks = ticks;
/* 35 */       activePlayerCutscene = 1;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void onInitializeClient() {
/* 41 */     EntityModelLayerRegistry.registerModelLayer(COMPANION_LAYER, CompanionModel::getTexturedModelData);
/* 42 */     EntityRendererRegistry.register(BlondeCompanionMod.COMPANION, CompanionRenderer::new);
/* 43 */     class_3929.method_17542(BlondeCompanionMod.EQUIPMENT_HANDLER_TYPE, CompanionEquipmentScreen::new);
/*    */     
/* 45 */     ClientTickEvents.END_CLIENT_TICK.register(client -> {
/*    */           if (cutsceneCameraTicks > 0) {
/*    */             cutsceneCameraTicks--;
/*    */             if (cutsceneCameraTicks == 0) {
/*    */               activePlayerCutscene = 0;
/*    */               if (savedPerspective != null && client.field_1690 != null) {
/*    */                 client.field_1690.method_31043(savedPerspective);
/*    */                 savedPerspective = null;
/*    */               } 
/*    */             } 
/*    */           } 
/*    */           if (client.field_1724 != null && client.field_1687 != null) {
/*    */             List<CompanionEntity> nearby = client.field_1687.method_8390(CompanionEntity.class, (new class_238(client.field_1724.method_24515())).method_1014(12.0D), ());
/*    */             if (!nearby.isEmpty()) {
/*    */               CompanionEntity margo = nearby.get(0);
/*    */               if (client.method_1560() != margo) {
/*    */                 client.method_1504((class_1297)margo);
/*    */                 wasInAfkPov = true;
/*    */               } 
/*    */             } else if (wasInAfkPov) {
/*    */               client.method_1504((class_1297)client.field_1724);
/*    */               wasInAfkPov = false;
/*    */             } 
/*    */           } 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\BlondeCompanionClient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */