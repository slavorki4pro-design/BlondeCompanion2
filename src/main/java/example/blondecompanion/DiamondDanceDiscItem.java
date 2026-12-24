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
/*    */ public class DiamondDanceDiscItem extends class_1792 {
/*    */   public DiamondDanceDiscItem(class_1792.class_1793 settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
/* 22 */     class_1799 stack = user.method_5998(hand);
/* 23 */     if (!world.field_9236 && user instanceof class_3222) { class_3222 sp = (class_3222)user;
/* 24 */       List<CompanionEntity> list = world.method_8390(CompanionEntity.class, (new class_238(user
/*    */             
/* 26 */             .method_24515())).method_1014(24.0D), class_1309::method_5805);
/*    */ 
/*    */       
/* 29 */       if (!list.isEmpty()) {
/* 30 */         CompanionEntity companion = list.get(0);
/* 31 */         companion.startCoupleDance(sp);
/* 32 */         user.method_7353((class_2561)class_2561.method_43470(companion.isDancing() ? "§d♫ Марго начала танец!" : "§dТанец остановлен."), true);
/*    */       }  }
/*    */     
/* 35 */     return class_1271.method_22427(stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\DiamondDanceDiscItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */