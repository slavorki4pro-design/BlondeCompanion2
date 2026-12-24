/*    */ package example.blondecompanion;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.class_1269;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2237;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2464;
/*    */ import net.minecraft.class_2586;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2689;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_4970;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class MargoPinkChestBlock extends class_2237 {
/* 20 */   public static final MapCodec<MargoPinkChestBlock> CODEC = method_54094(MargoPinkChestBlock::new);
/* 21 */   public static final class_2753 FACING = class_2741.field_12481;
/*    */   
/*    */   public MargoPinkChestBlock(class_4970.class_2251 settings) {
/* 24 */     super(settings);
/* 25 */     method_9590((class_2680)((class_2680)this.field_10647.method_11664()).method_11657((class_2769)FACING, (Comparable)class_2350.field_11043));
/*    */   }
/*    */   
/*    */   protected MapCodec<? extends class_2237> method_53969() {
/* 29 */     return (MapCodec)CODEC;
/*    */   }
/*    */   public class_2464 method_9604(class_2680 state) {
/* 32 */     return class_2464.field_11458;
/*    */   }
/*    */   protected void method_9515(class_2689.class_2690<class_2248, class_2680> builder) {
/* 35 */     builder.method_11667(new class_2769[] { (class_2769)FACING });
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public class_2680 method_9605(class_1750 ctx) {
/* 40 */     return (class_2680)method_9564().method_11657((class_2769)FACING, (Comparable)ctx.method_8042().method_10153());
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public class_2586 method_10123(class_2338 pos, class_2680 state) {
/* 46 */     return (class_2586)new MargoPinkChestBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected class_1269 method_55766(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_3965 hit) {
/* 51 */     if (!world.field_9236) { class_2586 class_2586 = world.method_8321(pos); if (class_2586 instanceof MargoPinkChestBlockEntity) { MargoPinkChestBlockEntity chest = (MargoPinkChestBlockEntity)class_2586;
/* 52 */         player.method_17355((class_3908)chest); }
/*    */        }
/* 54 */      return class_1269.field_5812;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void method_9536(class_2680 state, class_1937 world, class_2338 pos, class_2680 newState, boolean moved) {
/* 59 */     if (!state.method_27852(newState.method_26204())) {
/* 60 */       class_2586 class_2586 = world.method_8321(pos); if (class_2586 instanceof MargoPinkChestBlockEntity) { MargoPinkChestBlockEntity chest = (MargoPinkChestBlockEntity)class_2586;
/* 61 */         class_1264.method_5451(world, pos, (class_1263)chest); }
/*    */       
/* 63 */       super.method_9536(state, world, pos, newState, moved);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\MargoPinkChestBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */