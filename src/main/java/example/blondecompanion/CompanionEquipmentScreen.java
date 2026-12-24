/*    */ package example.blondecompanion;
/*    */ 
/*    */ import net.minecraft.class_1661;
/*    */ import net.minecraft.class_1735;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_332;
/*    */ import net.minecraft.class_465;
/*    */ 
/*    */ public class CompanionEquipmentScreen extends class_465<CompanionEquipmentScreenHandler> {
/*    */   public CompanionEquipmentScreen(CompanionEquipmentScreenHandler handler, class_1661 inventory, class_2561 title) {
/* 11 */     super(handler, inventory, title);
/* 12 */     this.field_2792 = 220;
/* 13 */     this.field_2779 = 186;
/* 14 */     this.field_25269 = 30;
/* 15 */     this.field_25270 = 92;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void method_2389(class_332 ctx, float delta, int mouseX, int mouseY) {
/* 20 */     int x = this.field_2776;
/* 21 */     int y = this.field_2800;
/*    */ 
/*    */     
/* 24 */     ctx.method_25294(x - 2, y - 2, x + this.field_2792 + 2, y + this.field_2779 + 2, -2528362);
/* 25 */     ctx.method_25294(x, y, x + this.field_2792, y + this.field_2779, -5134);
/* 26 */     ctx.method_25294(x + 2, y + 2, x + this.field_2792 - 2, y + 16, -544052);
/*    */ 
/*    */     
/* 29 */     ctx.method_25294(x + 6, y + 18, x + 102, y + 86, -338718);
/* 30 */     ctx.method_25294(x + 114, y + 18, x + 214, y + 86, -338718);
/*    */ 
/*    */     
/* 33 */     ctx.method_25294(x + 26, y + 90, x + 194, y + 180, -538919);
/*    */ 
/*    */     
/* 36 */     for (class_1735 slot : ((CompanionEquipmentScreenHandler)this.field_2797).field_7761) {
/* 37 */       int sx = x + slot.field_7873 - 1;
/* 38 */       int sy = y + slot.field_7872 - 1;
/* 39 */       ctx.method_25294(sx, sy, sx + 18, sy + 18, -3641968);
/* 40 */       ctx.method_25294(sx + 1, sy + 1, sx + 17, sy + 17, -2568);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void method_2388(class_332 ctx, int mouseX, int mouseY) {
/* 46 */     ctx.method_51433(this.field_22793, "♥ Рюкзак и экипировка Марго ♥", 8, 5, 7216703, false);
/* 47 */     ctx.method_51433(this.field_22793, "Добыча (80% -> Сундук)", 8, 19, 9383254, false);
/* 48 */     ctx.method_51433(this.field_22793, "Броня и Инструменты", 116, 19, 9383254, false);
/* 49 */     ctx.method_51439(this.field_22793, this.field_29347, this.field_25269, this.field_25270, 7216703, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
/* 54 */     super.method_25394(ctx, mouseX, mouseY, delta);
/* 55 */     method_2380(ctx, mouseX, mouseY);
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\CompanionEquipmentScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */