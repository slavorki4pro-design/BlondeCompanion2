/*    */ package example.blondecompanion;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_1935;
/*    */ import net.minecraft.class_3222;
/*    */ 
/*    */ public class StarterEggGrant {
/*    */   public static void onPlayerJoin(class_3222 player) {
/*  8 */     if (!player.method_5752().contains("margo_starter_given")) {
/*  9 */       player.method_5780("margo_starter_given");
/* 10 */       player.method_31548().method_7394(new class_1799((class_1935)BlondeCompanionMod.CUTE_COMPANION_EGG));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\StarterEggGrant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */