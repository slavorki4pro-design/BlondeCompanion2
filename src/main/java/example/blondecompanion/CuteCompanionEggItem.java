/*    */ package example.blondecompanion;
/*    */ import net.minecraft.class_1269;
/*    */ import net.minecraft.class_1792;
/*    */ import net.minecraft.class_1838;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3730;
/*    */ 
/*    */ public class CuteCompanionEggItem extends class_1792 {
/*    */   public CuteCompanionEggItem(class_1792.class_1793 settings) {
/* 12 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_1269 method_7884(class_1838 context) {
/* 17 */     class_1937 class_1937 = context.method_8045(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937;
/* 18 */       class_2338 pos = context.method_8037().method_10093(context.method_8038());
/* 19 */       CompanionEntity margo = (CompanionEntity)BlondeCompanionMod.COMPANION.method_47821(sw, pos, class_3730.field_16465);
/* 20 */       if (margo != null && context.method_8036() != null) {
/* 21 */         margo.setOwnerUuid(context.method_8036().method_5667());
/* 22 */         if (!context.method_8036().method_7337()) context.method_8041().method_7934(1); 
/*    */       }  }
/*    */     
/* 25 */     return class_1269.field_5812;
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\CuteCompanionEggItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */