/*    */ package example.blondecompanion;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.class_1268;
/*    */ import net.minecraft.class_1271;
/*    */ import net.minecraft.class_1309;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_1792;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_238;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_3222;
/*    */ 
/*    */ public class MargoRemoteItem extends class_1792 {
/*    */   public MargoRemoteItem(class_1792.class_1793 settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
/* 22 */     class_1799 stack = user.method_5998(hand);
/* 23 */     List<CompanionEntity> list = world.method_8390(CompanionEntity.class, (new class_238(user
/*    */           
/* 25 */           .method_24515())).method_1014(96.0D), class_1309::method_5805);
/*    */ 
/*    */     
/* 28 */     if (list.isEmpty()) {
/* 29 */       if (!world.field_9236) {
/* 30 */         user.method_7353((class_2561)class_2561.method_43470("§d[Пульт] Марго не найдена поблизости."), true);
/*    */       }
/* 32 */       return class_1271.method_22431(stack);
/*    */     } 
/*    */     
/* 35 */     CompanionEntity margo = list.get(0);
/* 36 */     if (world.field_9236)
/* 37 */     { if (!user.method_5715()) {
/* 38 */         BlondeCompanionClientHelper.openCompanionMenu(margo);
/*    */       } }
/* 40 */     else if (user.method_5715() && user instanceof class_3222) { class_3222 sp = (class_3222)user;
/* 41 */       margo.handleMenuAction(sp, 9, 0); }
/*    */     
/* 43 */     return class_1271.method_22427(stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\MargoRemoteItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */