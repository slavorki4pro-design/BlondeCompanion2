/*    */ package example.blondecompanion;
/*    */ 
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2394;
/*    */ import net.minecraft.class_2398;
/*    */ import net.minecraft.class_2596;
/*    */ import net.minecraft.class_2752;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ 
/*    */ public class MargoVehicleRideHandler {
/* 14 */   private static int carryHeartTicks = 0;
/*    */   public static void tickVehicleAndCarry(CompanionEntity margo, class_1657 owner) {
/*    */     class_3222 serverOwner;
/* 17 */     if (!(margo.method_37908()).field_9236 && owner instanceof class_3222) { serverOwner = (class_3222)owner; }
/*    */     else
/*    */     { return; }
/*    */ 
/*    */     
/* 22 */     if (margo.isCarriedState()) {
/* 23 */       if (owner.method_5715() || !owner.method_5805()) {
/* 24 */         margo.stopBridalCarry(serverOwner);
/* 25 */         carryHeartTicks = 0;
/*    */         return;
/*    */       } 
/* 28 */       if (margo.method_5854() != owner) {
/* 29 */         margo.method_5873((class_1297)owner, true);
/* 30 */         syncPassengers(serverOwner, (class_1297)owner);
/*    */       } 
/* 32 */       carryHeartTicks++;
/* 33 */       if (carryHeartTicks >= 110) {
/* 34 */         carryHeartTicks = 0;
/* 35 */         class_1937 class_1937 = margo.method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937;
/* 36 */           sw.method_14199((class_2394)class_2398.field_11201, margo
/*    */               
/* 38 */               .method_23317(), margo.method_23318() + 1.6D, margo.method_23321(), 3, 0.25D, 0.25D, 0.25D, 0.02D); }
/*    */       
/*    */       } 
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 45 */     carryHeartTicks = 0;
/*    */ 
/*    */ 
/*    */     
/* 49 */     class_1297 ownerVehicle = owner.method_5854();
/* 50 */     if (ownerVehicle instanceof net.minecraft.class_1690 || ownerVehicle instanceof net.minecraft.class_7689 || ownerVehicle instanceof net.minecraft.class_1496) {
/* 51 */       if (margo.method_5854() != ownerVehicle && margo.method_5739(ownerVehicle) < 16.0F) {
/* 52 */         if (margo.isSitting()) {
/* 53 */           margo.setSitting(false);
/*    */         }
/* 55 */         if (margo.method_5873(ownerVehicle, true)) {
/* 56 */           syncPassengers(serverOwner, ownerVehicle);
/*    */         }
/*    */       } 
/*    */     } else {
/*    */       
/* 61 */       class_1297 margoVehicle = margo.method_5854();
/* 62 */       if (margoVehicle instanceof net.minecraft.class_1690 || margoVehicle instanceof net.minecraft.class_7689 || margoVehicle instanceof net.minecraft.class_1496) {
/* 63 */         margo.method_5848();
/* 64 */         syncPassengers(serverOwner, margoVehicle);
/* 65 */         margo.method_5808(owner.method_23317() + 0.8D, owner.method_23318(), owner.method_23321() + 0.8D, owner.method_36454(), 0.0F);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void syncPassengers(class_3222 player, class_1297 vehicle) {
/* 71 */     if (player != null && vehicle != null)
/* 72 */       player.field_13987.method_14364((class_2596)new class_2752(vehicle)); 
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\MargoVehicleRideHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */