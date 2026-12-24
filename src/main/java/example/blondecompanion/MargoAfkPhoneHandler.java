/*    */ package example.blondecompanion;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_2394;
/*    */ import net.minecraft.class_2398;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_3417;
/*    */ import net.minecraft.class_3419;
/*    */ 
/*    */ public class MargoAfkPhoneHandler {
/*    */   public static int pickRandomPhoneScene(CompanionEntity margo) {
/* 12 */     return 1 + margo.method_59922().method_43048(4);
/*    */   }
/*    */   
/*    */   public static void tickPhoneCutscene(CompanionEntity margo, class_1657 owner, int scene, int ticksLeft) {
/* 16 */     if (owner == null || scene <= 0)
/* 17 */       return;  margo.method_5942().method_6340();
/*    */     
/* 19 */     if (scene == 2) {
/*    */       
/* 21 */       class_243 look = owner.method_5828(1.0F);
/* 22 */       class_243 flat = (new class_243(look.field_1352, 0.0D, look.field_1350)).method_1029();
/* 23 */       class_243 side = new class_243(-flat.field_1350, 0.0D, flat.field_1352);
/* 24 */       class_243 target = owner.method_19538().method_1019(side.method_1021(0.75D)).method_1019(flat.method_1021(0.15D));
/* 25 */       margo.method_5808(target.field_1352, owner.method_23318(), target.field_1350, owner.method_36454(), -8.0F);
/* 26 */       margo.field_6283 = owner.method_36454();
/* 27 */       margo.field_6241 = owner.method_36454();
/*    */       
/* 29 */       if (ticksLeft == 45) {
/* 30 */         margo.spawnParticles((class_2394)class_2398.field_17909, 1);
/* 31 */         margo.spawnParticles((class_2394)class_2398.field_11201, 5);
/* 32 */         margo.method_37908().method_8396(null, margo.method_24515(), (class_3414)class_3417.field_15015.comp_349(), class_3419.field_15248, 1.0F, 1.8F);
/* 33 */         owner.method_7353((class_2561)class_2561.method_43470("<Марго> *Щёлк!* Сделала наше совместное селфи на зелёный iPhone ♥"), true);
/*    */       } 
/*    */     } else {
/* 36 */       margo.method_5988().method_6226((class_1297)owner, 20.0F, 20.0F);
/* 37 */       if (ticksLeft == 135) {
/* 38 */         switch (scene) { case 1: 
/*    */           case 3: 
/*    */           default:
/* 41 */             break; }  String line = "<Марго> Прилегла отдохнуть с телефончиком, возвращайся скорее ♥";
/*    */         
/* 43 */         owner.method_7353((class_2561)class_2561.method_43470(line), true);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\MargoAfkPhoneHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */