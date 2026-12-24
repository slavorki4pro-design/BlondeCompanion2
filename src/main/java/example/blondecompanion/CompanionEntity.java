/*     */ package example.blondecompanion;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.EnumSet;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1263;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1277;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1304;
/*     */ import net.minecraft.class_1308;
/*     */ import net.minecraft.class_1314;
/*     */ import net.minecraft.class_1352;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1661;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2244;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2302;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_2394;
/*     */ import net.minecraft.class_2398;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2558;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2583;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2940;
/*     */ import net.minecraft.class_2943;
/*     */ import net.minecraft.class_2945;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3419;
/*     */ import net.minecraft.class_3481;
/*     */ import net.minecraft.class_3486;
/*     */ import net.minecraft.class_5134;
/*     */ import net.minecraft.class_52;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_8567;
/*     */ 
/*     */ public class CompanionEntity extends class_1314 {
/*  51 */   private static final class_2940<Integer> MODE = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  52 */   private static final class_2940<Integer> OUTFIT = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  53 */   private static final class_2940<Integer> EMOTION = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  54 */   private static final class_2940<Boolean> CARRIED_STATE = class_2945.method_12791(CompanionEntity.class, class_2943.field_13323);
/*  55 */   private static final class_2940<Integer> ANIM_STATE = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  56 */   private static final class_2940<Float> SLEEP_YAW = class_2945.method_12791(CompanionEntity.class, class_2943.field_13320);
/*  57 */   private static final class_2940<Boolean> NEAR_BED = class_2945.method_12791(CompanionEntity.class, class_2943.field_13323);
/*  58 */   private static final class_2940<Integer> ORE_FILTER = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  59 */   private static final class_2940<Integer> WOOD_FILTER = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  60 */   private static final class_2940<Integer> CROP_FILTER = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*  61 */   private static final class_2940<Integer> AFK_PHONE_SCENE = class_2945.method_12791(CompanionEntity.class, class_2943.field_13327);
/*     */   
/*  63 */   public final class_1277 lootInv = new class_1277(15);
/*  64 */   public final class_1277 equipInv = new class_1277(13);
/*     */   
/*     */   private UUID ownerUuid;
/*  67 */   private int animTimer = 0;
/*  68 */   private int afkTicks = 0;
/*  69 */   private int afkPhoneTimer = 0;
/*  70 */   private int chatCooldown = 0;
/*  71 */   private int regenTicks = 0;
/*  72 */   private class_243 lastOwnerPos = class_243.field_1353;
/*  73 */   private String pendingToolRequest = null;
/*     */   private boolean forceDepositNow = false;
/*  75 */   private class_2338 targetBedPos = null;
/*     */   
/*     */   public CompanionEntity(class_1299<? extends class_1314> type, class_1937 world) {
/*  78 */     super(type, world);
/*  79 */     method_5665((class_2561)class_2561.method_43470("Марго"));
/*  80 */     method_5880(true);
/*     */   }
/*     */   
/*     */   public static class_5132.class_5133 createCompanionAttributes() {
/*  84 */     return class_1314.method_26828()
/*  85 */       .method_26868(class_5134.field_23716, 20.0D)
/*  86 */       .method_26868(class_5134.field_23719, 0.32D)
/*  87 */       .method_26868(class_5134.field_23721, 4.0D)
/*  88 */       .method_26868(class_5134.field_23717, 48.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_5693(class_2945.class_9222 builder) {
/*  93 */     super.method_5693(builder);
/*  94 */     builder.method_56912(MODE, Integer.valueOf(CompanionMode.FOLLOW.getId()));
/*  95 */     builder.method_56912(OUTFIT, Integer.valueOf(0));
/*  96 */     builder.method_56912(EMOTION, Integer.valueOf(CompanionEmotion.HAPPY.getId()));
/*  97 */     builder.method_56912(CARRIED_STATE, Boolean.valueOf(false));
/*  98 */     builder.method_56912(ANIM_STATE, Integer.valueOf(0));
/*  99 */     builder.method_56912(SLEEP_YAW, Float.valueOf(0.0F));
/* 100 */     builder.method_56912(NEAR_BED, Boolean.valueOf(false));
/* 101 */     builder.method_56912(ORE_FILTER, Integer.valueOf(255));
/* 102 */     builder.method_56912(WOOD_FILTER, Integer.valueOf(255));
/* 103 */     builder.method_56912(CROP_FILTER, Integer.valueOf(15));
/* 104 */     builder.method_56912(AFK_PHONE_SCENE, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_5959() {
/* 109 */     this.field_6201.method_6277(0, (class_1352)new class_1347((class_1308)this));
/* 110 */     this.field_6201.method_6277(1, (class_1352)new class_1366(this, 1.15D, true));
/* 111 */     this.field_6201.method_6277(2, new DepositToPinkChestGoal(this));
/* 112 */     this.field_6201.method_6277(3, new CompanionSleepGoal(this));
/* 113 */     this.field_6201.method_6277(4, new CompanionMineGoal(this));
/* 114 */     this.field_6201.method_6277(5, new CompanionChopGoal(this));
/* 115 */     this.field_6201.method_6277(6, new CompanionFarmGoal(this));
/* 116 */     this.field_6201.method_6277(7, new CompanionFishGoal(this));
/* 117 */     this.field_6201.method_6277(8, new CompanionFollowGoal(this));
/* 118 */     this.field_6201.method_6277(9, (class_1352)new class_1394(this, 0.85D) {
/* 119 */           public boolean method_6264() { return (CompanionEntity.this.getMode() == CompanionMode.WANDER && super.method_6264()); }
/* 120 */           public boolean method_6266() { return (CompanionEntity.this.getMode() == CompanionMode.WANDER && super.method_6266()); }
/*     */         });
/* 122 */     this.field_6201.method_6277(10, (class_1352)new class_1361((class_1308)this, class_1657.class, 10.0F));
/* 123 */     this.field_6201.method_6277(11, (class_1352)new class_1376((class_1308)this));
/* 124 */     this.field_6185.method_6277(1, (class_1352)new class_1400((class_1308)this, class_1588.class, true, t -> 
/* 125 */           (getMode() == CompanionMode.GUARD || getMode() == CompanionMode.MINE)));
/*     */   }
/*     */   public CompanionMode getMode() {
/* 128 */     return CompanionMode.byId(((Integer)this.field_6011.method_12789(MODE)).intValue());
/*     */   } public void setMode(CompanionMode mode) {
/* 130 */     this.field_6011.method_12778(MODE, Integer.valueOf(mode.getId()));
/* 131 */     if (mode != CompanionMode.SLEEP) { this.field_6011.method_12778(NEAR_BED, Boolean.valueOf(false)); this.targetBedPos = null; }
/* 132 */      if (!(method_37908()).field_9236) checkToolRequirementForMode(mode); 
/*     */   }
/*     */   
/* 135 */   public int getOutfit() { return ((Integer)this.field_6011.method_12789(OUTFIT)).intValue(); }
/* 136 */   public void setOutfit(int id) { this.field_6011.method_12778(OUTFIT, Integer.valueOf(Math.max(0, Math.min(3, id)))); }
/* 137 */   public CompanionEmotion getEmotion() { return CompanionEmotion.byId(((Integer)this.field_6011.method_12789(EMOTION)).intValue()); }
/* 138 */   public void setEmotion(CompanionEmotion em) { this.field_6011.method_12778(EMOTION, Integer.valueOf(em.getId())); }
/* 139 */   public boolean isCarriedState() { return ((Boolean)this.field_6011.method_12789(CARRIED_STATE)).booleanValue(); }
/* 140 */   public float getSleepYaw() { return ((Float)this.field_6011.method_12789(SLEEP_YAW)).floatValue(); }
/* 141 */   public boolean isNearBed() { return ((Boolean)this.field_6011.method_12789(NEAR_BED)).booleanValue(); } public int getAfkPhoneScene() {
/* 142 */     return ((Integer)this.field_6011.method_12789(AFK_PHONE_SCENE)).intValue();
/*     */   }
/* 144 */   public int getOreFilter() { return ((Integer)this.field_6011.method_12789(ORE_FILTER)).intValue(); }
/* 145 */   public void toggleOreFilterBit(int bit) { this.field_6011.method_12778(ORE_FILTER, Integer.valueOf(getOreFilter() ^ 1 << bit)); }
/* 146 */   public int getWoodFilter() { return ((Integer)this.field_6011.method_12789(WOOD_FILTER)).intValue(); }
/* 147 */   public void toggleWoodFilterBit(int bit) { this.field_6011.method_12778(WOOD_FILTER, Integer.valueOf(getWoodFilter() ^ 1 << bit)); }
/* 148 */   public int getCropFilter() { return ((Integer)this.field_6011.method_12789(CROP_FILTER)).intValue(); } public void toggleCropFilterBit(int bit) {
/* 149 */     this.field_6011.method_12778(CROP_FILTER, Integer.valueOf(getCropFilter() ^ 1 << bit));
/*     */   }
/* 151 */   public boolean isSitting() { return (getMode() == CompanionMode.SIT); }
/* 152 */   public void setSitting(boolean sit) { setMode(sit ? CompanionMode.SIT : CompanionMode.FOLLOW); }
/* 153 */   public boolean isHuggingAnim() { return (((Integer)this.field_6011.method_12789(ANIM_STATE)).intValue() == 1); }
/* 154 */   public boolean isPettingAnim() { return (((Integer)this.field_6011.method_12789(ANIM_STATE)).intValue() == 2); }
/* 155 */   public boolean isKneelingPetAnim() { return (((Integer)this.field_6011.method_12789(ANIM_STATE)).intValue() == 3); }
/* 156 */   public boolean isDancingAnim() { return (((Integer)this.field_6011.method_12789(ANIM_STATE)).intValue() == 4); }
/* 157 */   public boolean isDancing() { return isDancingAnim(); }
/* 158 */   public void spawnParticles(class_2394 p, int count) { class_1937 class_1937 = method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937; sw.method_14199(p, method_23317(), method_23318() + 1.5D, method_23321(), count, 0.3D, 0.3D, 0.3D, 0.02D); }
/* 159 */      } public void handleMenuAction(class_3222 p, int type, int val) { if (type == 9) teleportToOwner((class_1657)p);  }
/*     */   
/* 161 */   public void setOwnerUuid(UUID uuid) { this.ownerUuid = uuid; } public UUID getOwnerUuid() {
/* 162 */     return this.ownerUuid;
/*     */   } public class_1657 getOwnerPlayer() {
/* 164 */     if (this.ownerUuid != null) { class_1657 p = method_37908().method_18470(this.ownerUuid); if (p != null) return p;  }
/* 165 */      return method_37908().method_18460((class_1297)this, 64.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_5773() {
/* 170 */     super.method_5773();
/* 171 */     if (this.chatCooldown > 0) this.chatCooldown--; 
/* 172 */     if (!(method_37908()).field_9236) {
/* 173 */       syncEquipToEntity();
/* 174 */       if (method_6032() < method_6063() && ++this.regenTicks >= 80) { this.regenTicks = 0; method_6025(1.0F); }
/* 175 */        if (this.animTimer > 0 && --this.animTimer == 0) this.field_6011.method_12778(ANIM_STATE, Integer.valueOf(0)); 
/* 176 */       if (getMode() == CompanionMode.SLEEP && method_37908().method_8530()) wakeUpWithMorning();
/*     */       
/* 178 */       class_1657 owner = getOwnerPlayer();
/* 179 */       if (owner != null) {
/* 180 */         if (this.ownerUuid == null) this.ownerUuid = owner.method_5667(); 
/* 181 */         MargoVehicleRideHandler.tickVehicleAndCarry(this, owner);
/* 182 */         if (!isCarriedState() && !method_5765() && method_5739((class_1297)owner) < 8.0F) {
/* 183 */           if (owner.method_19538().method_1025(this.lastOwnerPos) < 0.002D) {
/* 184 */             if (++this.afkTicks == 6000) {
/* 185 */               this.field_6011.method_12778(AFK_PHONE_SCENE, Integer.valueOf(MargoAfkPhoneHandler.pickRandomPhoneScene(this)));
/* 186 */               this.afkPhoneTimer = 140;
/* 187 */               method_37908().method_8396(null, method_24515(), BlondeCompanionMod.VOICE_AFK_EVENT, class_3419.field_15248, 1.0F, 1.0F);
/*     */             } 
/* 189 */             if (this.afkPhoneTimer > 0) {
/* 190 */               MargoAfkPhoneHandler.tickPhoneCutscene(this, owner, getAfkPhoneScene(), --this.afkPhoneTimer);
/* 191 */               if (this.afkPhoneTimer == 0) this.field_6011.method_12778(AFK_PHONE_SCENE, Integer.valueOf(0)); 
/*     */             } 
/*     */           } else {
/* 194 */             this.afkTicks = 0; this.afkPhoneTimer = 0;
/* 195 */             if (getAfkPhoneScene() != 0) this.field_6011.method_12778(AFK_PHONE_SCENE, Integer.valueOf(0)); 
/*     */           } 
/* 197 */           this.lastOwnerPos = owner.method_19538();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void syncEquipToEntity() {
/* 205 */     method_5673(class_1304.field_6169, this.equipInv.method_5438(0));
/* 206 */     method_5673(class_1304.field_6174, this.equipInv.method_5438(1));
/* 207 */     method_5673(class_1304.field_6172, this.equipInv.method_5438(2));
/* 208 */     method_5673(class_1304.field_6166, this.equipInv.method_5438(3));
/* 209 */     CompanionMode mode = getMode();
/* 210 */     class_1799 best = class_1799.field_8037;
/* 211 */     for (int i = 4; i < 13; i++) {
/* 212 */       class_1799 st = this.equipInv.method_5438(i);
/* 213 */       if (!st.method_7960()) {
/* 214 */         if ((mode == CompanionMode.GUARD || method_5968() != null) && st.method_7909() instanceof net.minecraft.class_1829) { best = st; break; }
/* 215 */          if (mode == CompanionMode.MINE && st.method_7909() instanceof net.minecraft.class_1810) { best = st; break; }
/* 216 */          if (mode == CompanionMode.CHOP && st.method_7909() instanceof net.minecraft.class_1743) { best = st; break; }
/* 217 */          if (mode == CompanionMode.FISH && st.method_7909() instanceof net.minecraft.class_1787) { best = st; break; }
/* 218 */          if (mode == CompanionMode.FARM && st.method_7909() instanceof net.minecraft.class_1794) { best = st; break; } 
/*     */       } 
/* 220 */     }  if (best.method_7960()) best = this.equipInv.method_5438(4); 
/* 221 */     method_5673(class_1304.field_6173, best);
/*     */   }
/*     */   
/*     */   private void checkToolRequirementForMode(CompanionMode mode) {
/* 225 */     switch (mode) { case MINE: case CHOP: case FISH: case GUARD: case HUNT: 
/* 226 */       default: break; }  String needed = null;
/*     */     
/* 228 */     if (needed == null || hasToolTypeInHotbar(needed))
/* 229 */       return;  if (tryTakeToolFromPinkChest(needed)) { sendRareMessage("Взяла инструмент из своего розового сундучка!"); return; }
/* 230 */      this.pendingToolRequest = needed;
/* 231 */     class_1657 owner = getOwnerPlayer();
/* 232 */     if (owner != null) {
/* 233 */       switch (needed) { case "pickaxe": case "axe": case "rod": default: break; }  String ru = "меча";
/*     */ 
/*     */ 
/*     */       
/* 237 */       class_5250 class_5250 = class_2561.method_43470("<Марго> У меня нет " + ru + " и в сундуке пусто. Дашь мне? ").method_10852((class_2561)class_2561.method_43470("[Дать]").method_27695(new class_124[] { class_124.field_1060, class_124.field_1067 }).method_27694(s -> s.method_10958(new class_2558(class_2558.class_2559.field_11750, "/margotool yes")))).method_10852((class_2561)class_2561.method_43470(" ")).method_10852((class_2561)class_2561.method_43470("[Не сейчас]").method_27692(class_124.field_1061).method_27694(s -> s.method_10958(new class_2558(class_2558.class_2559.field_11750, "/margotool no"))));
/* 238 */       owner.method_7353((class_2561)class_5250, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean hasToolTypeInHotbar(String type) {
/* 243 */     for (int i = 4; i < 13; ) { if (matchesToolType(this.equipInv.method_5438(i), type)) return true;  i++; }
/* 244 */      return false;
/*     */   }
/*     */   
/*     */   private boolean matchesToolType(class_1799 st, String type) {
/* 248 */     if (st.method_7960()) return false; 
/* 249 */     switch (type) { case "pickaxe": case "axe": case "rod": case "sword":  }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean tryTakeToolFromPinkChest(String type) {
/* 259 */     class_2338 chestPos = findNearestPinkChest(24);
/* 260 */     if (chestPos != null) { class_2586 class_2586 = method_37908().method_8321(chestPos); if (class_2586 instanceof class_1263) { class_1263 inv = (class_1263)class_2586;
/* 261 */         for (int s = 0; s < inv.method_5439(); s++) {
/* 262 */           class_1799 st = inv.method_5438(s);
/* 263 */           if (matchesToolType(st, type))
/* 264 */             for (int h = 4; h < 13; h++) {
/* 265 */               if (this.equipInv.method_5438(h).method_7960()) {
/* 266 */                 this.equipInv.method_5447(h, st.method_7972()); inv.method_5447(s, class_1799.field_8037); inv.method_5431();
/* 267 */                 return true;
/*     */               } 
/*     */             }  
/*     */         }  }
/*     */        }
/*     */     
/* 273 */     return false;
/*     */   }
/*     */   
/*     */   public void acceptRequestedTool(class_3222 player) {
/* 277 */     if (this.pendingToolRequest == null)
/* 278 */       return;  for (int i = 0; i < player.method_31548().method_5439(); i++) {
/* 279 */       class_1799 st = player.method_31548().method_5438(i);
/* 280 */       if (matchesToolType(st, this.pendingToolRequest)) {
/* 281 */         for (int h = 4; h < 13; h++) {
/* 282 */           if (this.equipInv.method_5438(h).method_7960()) {
/* 283 */             this.equipInv.method_5447(h, st.method_7972()); player.method_31548().method_5447(i, class_1799.field_8037);
/* 284 */             this.pendingToolRequest = null;
/* 285 */             player.method_7353((class_2561)class_2561.method_43470("<Марго> Спасибо! Уже бегу работать ♥").method_27692(class_124.field_1076), false);
/*     */             return;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 291 */     player.method_7353((class_2561)class_2561.method_43470("<Марго> У тебя в инвентаре тоже не нашлось этого инструмента..."), false);
/* 292 */     this.pendingToolRequest = null;
/*     */   }
/*     */   
/*     */   public void declineRequestedTool(class_3222 player) {
/* 296 */     this.pendingToolRequest = null; setMode(CompanionMode.FOLLOW);
/* 297 */     player.method_7353((class_2561)class_2561.method_43470("<Марго> Хорошо, тогда просто побуду рядом!"), false);
/*     */   }
/*     */   
/*     */   public void finishCurrentTaskAndDeposit(class_3222 player) {
/* 301 */     method_5942().method_6340(); method_5980(null); this.forceDepositNow = true; setMode(CompanionMode.FOLLOW);
/* 302 */     if (!this.lootInv.method_5442()) { player.method_7353((class_2561)class_2561.method_43470("<Марго> Заканчиваю работу! Отношу добычу в свой розовый сундук...").method_27692(class_124.field_1076), false); }
/* 303 */     else { this.forceDepositNow = false; player.method_7353((class_2561)class_2561.method_43470("<Марго> Задача завершена, рюкзак пуст — я рядом!"), false); }
/*     */   
/*     */   }
/*     */   public class_2338 findNearestPinkChest(int radius) {
/* 307 */     class_2338 origin = method_24515(), best = null;
/* 308 */     double bestDist = Double.MAX_VALUE;
/* 309 */     for (class_2338 pos : class_2338.method_25996(origin, radius, 8, radius)) {
/* 310 */       if (method_37908().method_8320(pos).method_27852(BlondeCompanionMod.MARGO_PINK_CHEST)) {
/* 311 */         double d = pos.method_10262((class_2382)origin);
/* 312 */         if (d < bestDist) { bestDist = d; best = pos.method_10062(); }
/*     */       
/*     */       } 
/* 315 */     }  return best;
/*     */   }
/*     */   
/*     */   public boolean isLoot80PercentFull() {
/* 319 */     int filled = 0;
/* 320 */     for (int i = 0; i < this.lootInv.method_5439(); ) { if (!this.lootInv.method_5438(i).method_7960()) filled++;  i++; }
/* 321 */      return (filled >= 12);
/*     */   }
/*     */   
/*     */   public void depositAllLootToChest(class_2338 chestPos) {
/* 325 */     class_2586 class_2586 = method_37908().method_8321(chestPos); if (class_2586 instanceof class_1263) { class_1263 inv = (class_1263)class_2586;
/* 326 */       for (int i = 0; i < this.lootInv.method_5439(); i++) {
/* 327 */         class_1799 stack = this.lootInv.method_5438(i);
/* 328 */         if (!stack.method_7960())
/* 329 */           for (int s = 0; s < inv.method_5439(); s++) {
/* 330 */             class_1799 target = inv.method_5438(s);
/* 331 */             if (target.method_7960()) { inv.method_5447(s, stack.method_7972()); this.lootInv.method_5447(i, class_1799.field_8037); break; }
/* 332 */              if (class_1799.method_31577(target, stack) && target.method_7947() < target.method_7914()) {
/* 333 */               int add = Math.min(stack.method_7947(), target.method_7914() - target.method_7947());
/* 334 */               target.method_7933(add); stack.method_7934(add);
/* 335 */               if (stack.method_7960()) { this.lootInv.method_5447(i, class_1799.field_8037); break; }
/*     */             
/*     */             } 
/*     */           }  
/* 339 */       }  inv.method_5431(); this.forceDepositNow = false;
/* 340 */       sendRareMessage("Сложила всю добычу в свой розовый сундук!"); }
/*     */   
/*     */   }
/*     */   
/*     */   public void startHugCutscene(class_3222 player) {
/* 345 */     setEmotion(CompanionEmotion.LOVE); this.field_6011.method_12778(ANIM_STATE, Integer.valueOf(1)); this.animTimer = 65;
/* 346 */     method_5988().method_35111((class_1297)player);
/* 347 */     method_37908().method_8396(null, method_24515(), BlondeCompanionMod.VOICE_HUG_EVENT, class_3419.field_15248, 1.0F, 1.0F);
/* 348 */     class_1937 class_1937 = method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937; sw.method_14199((class_2394)class_2398.field_11201, method_23317(), method_23318() + 1.5D, method_23321(), 6, 0.3D, 0.3D, 0.3D, 0.02D); }
/*     */   
/*     */   }
/*     */   public void startPetCutscene(class_3222 player) {
/* 352 */     setEmotion(CompanionEmotion.BLUSH); this.field_6011.method_12778(ANIM_STATE, Integer.valueOf(isSitting() ? 3 : 2)); this.animTimer = 65;
/* 353 */     method_5988().method_35111((class_1297)player);
/* 354 */     method_37908().method_8396(null, method_24515(), BlondeCompanionMod.VOICE_PET_EVENT, class_3419.field_15248, 1.0F, 1.0F);
/* 355 */     class_1937 class_1937 = method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937; sw.method_14199((class_2394)class_2398.field_11201, method_23317(), method_23318() + 1.4D, method_23321(), 5, 0.25D, 0.25D, 0.25D, 0.02D); }
/*     */   
/*     */   }
/*     */   public void toggleBridalCarry(class_3222 player) {
/* 359 */     if (isCarriedState()) { stopBridalCarry(player); }
/* 360 */     else { this.field_6011.method_12778(CARRIED_STATE, Boolean.valueOf(true)); method_5873((class_1297)player, true); MargoVehicleRideHandler.syncPassengers(player, (class_1297)player); setEmotion(CompanionEmotion.LOVE); }
/*     */   
/*     */   }
/*     */   public void stopBridalCarry(class_3222 player) {
/* 364 */     this.field_6011.method_12778(CARRIED_STATE, Boolean.valueOf(false)); method_5848(); MargoVehicleRideHandler.syncPassengers(player, (class_1297)player);
/* 365 */     method_5808(player.method_23317() + 0.6D, player.method_23318(), player.method_23321() + 0.6D, player.method_36454(), 0.0F);
/*     */   }
/*     */   
/*     */   public void startCoupleDance(class_3222 player) {
/* 369 */     this.field_6011.method_12778(ANIM_STATE, Integer.valueOf(4)); this.animTimer = 200; setEmotion(CompanionEmotion.HAPPY);
/* 370 */     method_37908().method_8396(null, method_24515(), BlondeCompanionMod.DANCE_MUSIC_EVENT, class_3419.field_15247, 1.0F, 1.0F);
/*     */   }
/*     */   public void stopCoupleDance() {
/* 373 */     this.field_6011.method_12778(ANIM_STATE, Integer.valueOf(0)); this.animTimer = 0;
/*     */   }
/* 375 */   public void teleportToOwner(class_1657 player) { if (player != null) { method_5808(player.method_23317() + 1.0D, player.method_23318(), player.method_23321() + 1.0D, player.method_36454(), 0.0F); setMode(CompanionMode.FOLLOW); }
/*     */      }
/* 377 */   public void callToSleepWithOwner(class_2338 bedPos) { setMode(CompanionMode.SLEEP); this.targetBedPos = findFreeBedNear(bedPos, 6); } public void wakeUpWithMorning() {
/* 378 */     this.field_6011.method_12778(NEAR_BED, Boolean.valueOf(false)); this.targetBedPos = null; if (getMode() == CompanionMode.SLEEP) setMode(CompanionMode.FOLLOW); 
/*     */   }
/*     */   private class_2338 findFreeBedNear(class_2338 center, int radius) {
/* 381 */     for (class_2338 pos : class_2338.method_25996(center, radius, 3, radius)) {
/* 382 */       class_2680 st = method_37908().method_8320(pos);
/* 383 */       if (st.method_26164(class_3481.field_16443) && st.method_11654((class_2769)class_2244.field_9967) == class_2742.field_12560 && !((Boolean)st.method_11654((class_2769)class_2244.field_9968)).booleanValue()) return pos.method_10062(); 
/*     */     } 
/* 385 */     return null;
/*     */   }
/*     */   
/*     */   public void sendRareMessage(String text) {
/* 389 */     if (this.chatCooldown > 0)
/* 390 */       return;  this.chatCooldown = 360;
/* 391 */     class_1657 owner = getOwnerPlayer();
/* 392 */     if (owner != null) owner.method_7353((class_2561)class_2561.method_43470("<Марго> " + text).method_27692(class_124.field_1076), false);
/*     */   
/*     */   }
/*     */   
/*     */   public class_1269 method_5992(class_1657 player, class_1268 hand) {
/* 397 */     if (hand != class_1268.field_5808) return class_1269.field_5811; 
/* 398 */     if (this.ownerUuid == null) this.ownerUuid = player.method_5667(); 
/* 399 */     if (player.method_5715() && getMode() == CompanionMode.SLEEP) { if (!(method_37908()).field_9236) wakeUpWithMorning();  return class_1269.field_5812; }
/* 400 */      class_1799 stack = player.method_5998(hand);
/* 401 */     if (stack.method_31573(class_3489.field_49932) && method_6063() > method_6032()) {
/* 402 */       if (!(method_37908()).field_9236) {
/* 403 */         method_6025(4.0F);
/* 404 */         if (!player.method_7337()) stack.method_7934(1); 
/* 405 */         class_1937 class_1937 = method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937; sw.method_14199((class_2394)class_2398.field_11201, method_23317(), method_23318() + 1.5D, method_23321(), 5, 0.3D, 0.3D, 0.3D, 0.02D); }
/*     */       
/* 407 */       }  return class_1269.field_5812;
/*     */     } 
/* 409 */     if ((method_37908()).field_9236) BlondeCompanionClientHelper.openCompanionMenu(this); 
/* 410 */     return class_1269.field_5812;
/*     */   }
/*     */   
/*     */   public void openEquipmentMenu(class_3222 player) {
/* 414 */     player.method_17355(new class_3908() { public class_2561 method_5476() {
/* 415 */             return (class_2561)class_2561.method_43470("Рюкзак и экипировка Марго");
/*     */           } public class_1703 createMenu(int syncId, class_1661 inv, class_1657 p) {
/* 417 */             return new CompanionEquipmentScreenHandler(syncId, inv, new class_1263() {
/* 418 */                   public int method_5439() { return 28; }
/* 419 */                   public boolean method_5442() { return (CompanionEntity.this.lootInv.method_5442() && CompanionEntity.this.equipInv.method_5442()); }
/* 420 */                   public class_1799 method_5438(int s) { return (15 > s) ? CompanionEntity.this.lootInv.method_5438(s) : CompanionEntity.this.equipInv.method_5438(s - 15); }
/* 421 */                   public class_1799 method_5434(int s, int a) { return (15 > s) ? CompanionEntity.this.lootInv.method_5434(s, a) : CompanionEntity.this.equipInv.method_5434(s - 15, a); }
/* 422 */                   public class_1799 method_5441(int s) { return (15 > s) ? CompanionEntity.this.lootInv.method_5441(s) : CompanionEntity.this.equipInv.method_5441(s - 15); }
/* 423 */                   public void method_5447(int s, class_1799 st) { if (15 > s) { CompanionEntity.this.lootInv.method_5447(s, st); } else { CompanionEntity.this.equipInv.method_5447(s - 15, st); }
/* 424 */                      } public void method_5431() { CompanionEntity.this.lootInv.method_5431(); CompanionEntity.this.equipInv.method_5431(); }
/* 425 */                   public boolean method_5443(class_1657 pl) { return true; } public void method_5448() {
/* 426 */                     CompanionEntity.this.lootInv.method_5448(); CompanionEntity.this.equipInv.method_5448();
/*     */                   }
/*     */                 });
/*     */           } }
/*     */       );
/*     */   } public void method_6078(class_1282 source) {
/* 432 */     if (!(method_37908()).field_9236) method_5706((class_1935)BlondeCompanionMod.CUTE_COMPANION_EGG);  super.method_6078(source);
/*     */   }
/*     */   
/*     */   public void method_5652(class_2487 nbt) {
/* 436 */     super.method_5652(nbt);
/* 437 */     nbt.method_10569("Mode", getMode().getId()); nbt.method_10569("Outfit", getOutfit());
/* 438 */     nbt.method_10569("OreFilter", getOreFilter()); nbt.method_10569("WoodFilter", getWoodFilter()); nbt.method_10569("CropFilter", getCropFilter());
/* 439 */     if (this.ownerUuid != null) nbt.method_25927("Owner", this.ownerUuid); 
/* 440 */     class_2499 l1 = new class_2499(), l2 = new class_2499(); int i;
/* 441 */     for (i = 0; this.lootInv.method_5439() > i; ) { if (!this.lootInv.method_5438(i).method_7960()) { class_2487 c = new class_2487(); c.method_10567("Slot", (byte)i); l1.add(this.lootInv.method_5438(i).method_57376((class_7225.class_7874)method_56673(), (class_2520)c)); }  i++; }
/* 442 */      for (i = 0; this.equipInv.method_5439() > i; ) { if (!this.equipInv.method_5438(i).method_7960()) { class_2487 c = new class_2487(); c.method_10567("Slot", (byte)i); l2.add(this.equipInv.method_5438(i).method_57376((class_7225.class_7874)method_56673(), (class_2520)c)); }  i++; }
/* 443 */      nbt.method_10566("LootInv", (class_2520)l1); nbt.method_10566("EquipInv", (class_2520)l2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_5749(class_2487 nbt) {
/* 448 */     super.method_5749(nbt);
/* 449 */     if (nbt.method_10545("Mode")) setMode(CompanionMode.byId(nbt.method_10550("Mode"))); 
/* 450 */     if (nbt.method_10545("Outfit")) setOutfit(nbt.method_10550("Outfit")); 
/* 451 */     if (nbt.method_10545("OreFilter")) this.field_6011.method_12778(ORE_FILTER, Integer.valueOf(nbt.method_10550("OreFilter"))); 
/* 452 */     if (nbt.method_10545("WoodFilter")) this.field_6011.method_12778(WOOD_FILTER, Integer.valueOf(nbt.method_10550("WoodFilter"))); 
/* 453 */     if (nbt.method_10545("CropFilter")) this.field_6011.method_12778(CROP_FILTER, Integer.valueOf(nbt.method_10550("CropFilter"))); 
/* 454 */     if (nbt.method_25928("Owner")) this.ownerUuid = nbt.method_25926("Owner"); 
/* 455 */     class_2499 l1 = nbt.method_10554("LootInv", 10), l2 = nbt.method_10554("EquipInv", 10); int i;
/* 456 */     for (i = 0; l1.size() > i; ) { class_2487 c = l1.method_10602(i); int s = c.method_10571("Slot") & 0xFF; if (this.lootInv.method_5439() > s) this.lootInv.method_5447(s, class_1799.method_57359((class_7225.class_7874)method_56673(), c));  i++; }
/* 457 */      for (i = 0; l2.size() > i; ) { class_2487 c = l2.method_10602(i); int s = c.method_10571("Slot") & 0xFF; if (this.equipInv.method_5439() > s) this.equipInv.method_5447(s, class_1799.method_57359((class_7225.class_7874)method_56673(), c));  i++; }
/*     */   
/*     */   }
/*     */   static class DepositToPinkChestGoal extends class_1352 {
/*     */     private final CompanionEntity margo; private class_2338 chestPos;
/* 462 */     DepositToPinkChestGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405)); } public boolean method_6264() {
/* 463 */       if (!this.margo.forceDepositNow && !this.margo.isLoot80PercentFull()) return false;  this.chestPos = this.margo.findNearestPinkChest(24); return (this.chestPos != null);
/*     */     } public void method_6268() {
/* 465 */       if (this.chestPos == null)
/* 466 */         return;  if (this.margo.method_5649(this.chestPos.method_10263() + 0.5D, this.chestPos.method_10264(), this.chestPos.method_10260() + 0.5D) > 4.5D) { this.margo.method_5942().method_6337(this.chestPos.method_10263() + 0.5D, this.chestPos.method_10264(), this.chestPos.method_10260() + 0.5D, 1.15D); }
/* 467 */       else { this.margo.method_5942().method_6340(); this.margo.depositAllLootToChest(this.chestPos); this.chestPos = null; }
/*     */     
/*     */     } }
/*     */   static class CompanionFollowGoal extends class_1352 {
/*     */     private final CompanionEntity margo;
/*     */     
/* 473 */     CompanionFollowGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405, class_1352.class_4134.field_18406)); } public boolean method_6264() {
/* 474 */       return (this.margo.getMode() == CompanionMode.FOLLOW && !this.margo.isCarriedState() && !this.margo.method_5765() && this.margo.getOwnerPlayer() != null);
/*     */     } public void method_6268() {
/* 476 */       class_1657 o = this.margo.getOwnerPlayer(); if (o == null)
/* 477 */         return;  double d = this.margo.method_5739((class_1297)o);
/* 478 */       if (d > 14.0D) { this.margo.method_5808(o.method_23317() + 1.0D, o.method_23318(), o.method_23321() + 1.0D, o.method_36454(), 0.0F); }
/* 479 */       else if (d > 3.0D) { this.margo.method_5942().method_6335((class_1297)o, 1.1D); }
/* 480 */       else { this.margo.method_5942().method_6340(); }
/* 481 */        this.margo.method_5988().method_35111((class_1297)o);
/*     */     }
/*     */   }
/*     */   
/*     */   static class CompanionSleepGoal extends class_1352 { private final CompanionEntity margo;
/*     */     
/* 487 */     CompanionSleepGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405)); } public boolean method_6264() {
/* 488 */       return (this.margo.getMode() == CompanionMode.SLEEP);
/*     */     } public void method_6268() {
/* 490 */       if (this.margo.targetBedPos == null) this.margo.targetBedPos = this.margo.findFreeBedNear(this.margo.method_24515(), 16); 
/* 491 */       if (this.margo.targetBedPos == null)
/* 492 */         return;  class_2338 b = this.margo.targetBedPos;
/* 493 */       if (this.margo.method_5649(b.method_10263() + 0.5D, b.method_10264(), b.method_10260() + 0.5D) > 3.2D) { this.margo.field_6011.method_12778(CompanionEntity.NEAR_BED, Boolean.valueOf(false)); this.margo.method_5942().method_6337(b.method_10263() + 0.5D, b.method_10264(), b.method_10260() + 0.5D, 1.1D); }
/*     */       else
/* 495 */       { this.margo.method_5942().method_6340(); class_2680 st = this.margo.method_37908().method_8320(b);
/* 496 */         if (st.method_26164(class_3481.field_16443)) { this.margo.field_6011.method_12778(CompanionEntity.SLEEP_YAW, Float.valueOf(((class_2350)st.method_11654((class_2769)class_2244.field_11177)).method_10144())); this.margo.field_6011.method_12778(CompanionEntity.NEAR_BED, Boolean.valueOf(true)); this.margo.method_5814(b.method_10263() + 0.5D, b.method_10264() + 0.56D, b.method_10260() + 0.5D); }
/*     */          }
/*     */     
/*     */     } }
/*     */   static class CompanionMineGoal extends class_1352 { private final CompanionEntity margo;
/*     */     private class_2338 targetOre;
/* 502 */     private int breakTicks = 0;
/* 503 */     CompanionMineGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405)); } public boolean method_6264() {
/* 504 */       return (this.margo.getMode() == CompanionMode.MINE && !this.margo.isLoot80PercentFull());
/*     */     } public void method_6268() {
/* 506 */       if (this.targetOre == null || 0 > getOrePrio(this.margo.method_37908().method_8320(this.targetOre))) { this.targetOre = findBestOre(10); this.breakTicks = 0; }
/* 507 */        if (this.targetOre == null)
/* 508 */         return;  if (this.margo.method_5649(this.targetOre.method_10263() + 0.5D, this.targetOre.method_10264(), this.targetOre.method_10260() + 0.5D) > 9.0D) { this.margo.method_5942().method_6337(this.targetOre.method_10263() + 0.5D, this.targetOre.method_10264(), this.targetOre.method_10260() + 0.5D, 1.05D); }
/*     */       else
/* 510 */       { this.margo.method_5942().method_6340(); this.margo.method_5988().method_20248(this.targetOre.method_10263() + 0.5D, this.targetOre.method_10264() + 0.5D, this.targetOre.method_10260() + 0.5D);
/* 511 */         if (++this.breakTicks % 6 == 0) this.margo.method_6104(class_1268.field_5808); 
/* 512 */         if (this.breakTicks >= 24) { class_1937 class_1937 = this.margo.method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937;
/* 513 */             class_2680 st = sw.method_8320(this.targetOre); class_1799 tool = this.margo.method_6047();
/* 514 */             if (tool.method_7951(st)) {
/* 515 */               for (class_1799 d : class_2248.method_9609(st, sw, this.targetOre, null, (class_1297)this.margo, tool)) this.margo.lootInv.method_5491(d); 
/* 516 */               sw.method_22352(this.targetOre, false); tool.method_7956(1, sw, null, item -> { 
/*     */                   });
/* 518 */             }  this.targetOre = null; this.breakTicks = 0; }
/*     */            }
/*     */          }
/*     */     
/*     */     } private class_2338 findBestOre(int r) {
/* 523 */       class_2338 best = null; int bestP = -1; double bestD = Double.MAX_VALUE;
/* 524 */       for (class_2338 p : class_2338.method_25996(this.margo.method_24515(), r, r, r)) {
/* 525 */         int pr = getOrePrio(this.margo.method_37908().method_8320(p));
/* 526 */         if (pr >= 0) { double d = p.method_10262((class_2382)this.margo.method_24515()); if (pr > bestP || (pr == bestP && bestD > d)) { bestP = pr; bestD = d; best = p.method_10062(); }  }
/*     */       
/* 528 */       }  return best;
/*     */     }
/*     */     private int getOrePrio(class_2680 st) {
/* 531 */       int f = this.margo.getOreFilter();
/* 532 */       if ((st.method_27852(class_2246.field_10442) || st.method_27852(class_2246.field_29029)) && (f & 0x1) != 0) return 5; 
/* 533 */       if ((st.method_27852(class_2246.field_10013) || st.method_27852(class_2246.field_29220)) && (f & 0x2) != 0) return 5; 
/* 534 */       if ((st.method_27852(class_2246.field_10571) || st.method_27852(class_2246.field_29026)) && (f & 0x4) != 0) return 4; 
/* 535 */       if ((st.method_27852(class_2246.field_10212) || st.method_27852(class_2246.field_29027)) && (f & 0x8) != 0) return 3; 
/* 536 */       if ((st.method_27852(class_2246.field_10080) || st.method_27852(class_2246.field_29030)) && (f & 0x10) != 0) return 3; 
/* 537 */       if ((st.method_27852(class_2246.field_10090) || st.method_27852(class_2246.field_29028)) && (f & 0x20) != 0) return 2; 
/* 538 */       if ((st.method_27852(class_2246.field_27120) || st.method_27852(class_2246.field_29221)) && (f & 0x40) != 0) return 1; 
/* 539 */       if ((st.method_27852(class_2246.field_10418) || st.method_27852(class_2246.field_29219)) && (f & 0x80) != 0) return 1; 
/* 540 */       return -1;
/*     */     } }
/*     */ 
/*     */   
/*     */   static class CompanionChopGoal extends class_1352 {
/*     */     private final CompanionEntity margo;
/*     */     private class_2338 targetLog;
/* 547 */     private int chopTicks = 0;
/*     */     
/* 549 */     CompanionChopGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405)); } public boolean method_6264() {
/* 550 */       return (this.margo.getMode() == CompanionMode.CHOP && !this.margo.isLoot80PercentFull());
/*     */     } public void method_6268() {
/* 552 */       if (this.targetLog == null || !isLog(this.margo.method_37908().method_8320(this.targetLog))) { this.targetLog = findLog(96); this.chopTicks = 0; }
/* 553 */        if (this.targetLog == null)
/* 554 */         return;  if (this.margo.method_5649(this.targetLog.method_10263() + 0.5D, this.targetLog.method_10264(), this.targetLog.method_10260() + 0.5D) > 9.0D) {
/* 555 */         this.margo.method_5942().method_6337(this.targetLog.method_10263() + 0.5D, this.targetLog.method_10264(), this.targetLog.method_10260() + 0.5D, 1.1D);
/*     */       } else {
/* 557 */         this.margo.method_5942().method_6340();
/* 558 */         this.margo.method_5988().method_20248(this.targetLog.method_10263() + 0.5D, this.targetLog.method_10264() + 0.5D, this.targetLog.method_10260() + 0.5D);
/* 559 */         if (++this.chopTicks % 6 == 0) this.margo.method_6104(class_1268.field_5808); 
/* 560 */         if (this.chopTicks >= 18) { class_1937 class_1937 = this.margo.method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937;
/* 561 */             for (class_1799 d : class_2248.method_9609(sw.method_8320(this.targetLog), sw, this.targetLog, null, (class_1297)this.margo, this.margo.method_6047())) this.margo.lootInv.method_5491(d); 
/* 562 */             sw.method_22352(this.targetLog, false);
/* 563 */             this.targetLog = null;
/* 564 */             this.chopTicks = 0; }
/*     */            }
/*     */       
/*     */       } 
/*     */     } private class_2338 findLog(int r) {
/* 569 */       for (class_2338 p : class_2338.method_25996(this.margo.method_24515(), r, 24, r)) { if (isLog(this.margo.method_37908().method_8320(p))) return p.method_10062();  }
/* 570 */        return null;
/*     */     }
/*     */     private boolean isLog(class_2680 st) {
/* 573 */       int f = this.margo.getWoodFilter();
/* 574 */       return ((st.method_27852(class_2246.field_10431) && (f & 0x1) != 0) || (st.method_27852(class_2246.field_10511) && (f & 0x2) != 0) || (st.method_27852(class_2246.field_10037) && (f & 0x4) != 0) || (st
/* 575 */         .method_27852(class_2246.field_10306) && (f & 0x8) != 0) || (st.method_27852(class_2246.field_10533) && (f & 0x10) != 0) || (st.method_27852(class_2246.field_10010) && (f & 0x20) != 0) || (st
/* 576 */         .method_27852(class_2246.field_42729) && (f & 0x40) != 0) || (st.method_27852(class_2246.field_37545) && (f & 0x80) != 0));
/*     */     }
/*     */   }
/*     */   
/*     */   static class CompanionFarmGoal extends class_1352 {
/*     */     private final CompanionEntity margo;
/*     */     private class_2338 targetCrop;
/*     */     
/* 584 */     CompanionFarmGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405)); } public boolean method_6264() {
/* 585 */       return (this.margo.getMode() == CompanionMode.FARM && !this.margo.isLoot80PercentFull());
/*     */     } public void method_6268() {
/* 587 */       if (this.targetCrop == null || !isCrop(this.margo.method_37908().method_8320(this.targetCrop))) this.targetCrop = findCrop(24); 
/* 588 */       if (this.targetCrop == null)
/* 589 */         return;  if (this.margo.method_5649(this.targetCrop.method_10263() + 0.5D, this.targetCrop.method_10264(), this.targetCrop.method_10260() + 0.5D) > 4.0D) {
/* 590 */         this.margo.method_5942().method_6337(this.targetCrop.method_10263() + 0.5D, this.targetCrop.method_10264(), this.targetCrop.method_10260() + 0.5D, 1.05D);
/*     */       } else {
/* 592 */         this.margo.method_5942().method_6340();
/* 593 */         this.margo.method_6104(class_1268.field_5808);
/* 594 */         class_1937 class_1937 = this.margo.method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937;
/* 595 */           class_2680 st = sw.method_8320(this.targetCrop);
/* 596 */           for (class_1799 d : class_2248.method_9609(st, sw, this.targetCrop, null, (class_1297)this.margo, class_1799.field_8037)) this.margo.lootInv.method_5491(d); 
/* 597 */           sw.method_8501(this.targetCrop, st.method_26204().method_9564()); }
/*     */         
/* 599 */         this.targetCrop = null;
/*     */       } 
/*     */     }
/*     */     private class_2338 findCrop(int r) {
/* 603 */       for (class_2338 p : class_2338.method_25996(this.margo.method_24515(), r, 4, r)) { if (isCrop(this.margo.method_37908().method_8320(p))) return p.method_10062();  }
/* 604 */        return null;
/*     */     }
/*     */     private boolean isCrop(class_2680 st) {
/* 607 */       class_2248 class_2248 = st.method_26204(); if (class_2248 instanceof class_2302) { class_2302 crop = (class_2302)class_2248; if (crop.method_9825(st)) {
/* 608 */           int f = this.margo.getCropFilter();
/* 609 */           return ((st.method_27852(class_2246.field_10293) && (f & 0x1) != 0) || (st.method_27852(class_2246.field_10609) && (f & 0x2) != 0) || (st.method_27852(class_2246.field_10247) && (f & 0x4) != 0) || (st.method_27852(class_2246.field_10341) && (f & 0x8) != 0));
/*     */         }  }
/*     */       
/*     */       return false;
/*     */     } }
/*     */   static class CompanionFishGoal extends class_1352 { private final CompanionEntity margo;
/*     */     private class_2338 waterSpot;
/* 616 */     private int fishTimer = 0;
/*     */     
/* 618 */     CompanionFishGoal(CompanionEntity m) { this.margo = m; method_6265(EnumSet.of(class_1352.class_4134.field_18405)); } public boolean method_6264() {
/* 619 */       return (this.margo.getMode() == CompanionMode.FISH && this.margo.hasToolTypeInHotbar("rod") && !this.margo.isLoot80PercentFull());
/*     */     } public void method_6268() {
/* 621 */       if (this.waterSpot == null || !this.margo.method_37908().method_8316(this.waterSpot).method_15767(class_3486.field_15517)) { this.waterSpot = findWater(64); this.fishTimer = 0; }
/* 622 */        if (this.waterSpot == null)
/* 623 */         return;  if (this.margo.method_5649(this.waterSpot.method_10263() + 0.5D, this.waterSpot.method_10264(), this.waterSpot.method_10260() + 0.5D) > 12.0D) {
/* 624 */         this.margo.method_5942().method_6337(this.waterSpot.method_10263() + 0.5D, this.waterSpot.method_10264(), this.waterSpot.method_10260() + 0.5D, 1.1D);
/*     */       } else {
/* 626 */         this.margo.method_5942().method_6340();
/* 627 */         this.margo.method_5988().method_20248(this.waterSpot.method_10263() + 0.5D, this.waterSpot.method_10264(), this.waterSpot.method_10260() + 0.5D);
/* 628 */         if (++this.fishTimer >= 160) {
/* 629 */           this.fishTimer = 0;
/* 630 */           this.margo.method_6104(class_1268.field_5808);
/* 631 */           class_1937 class_1937 = this.margo.method_37908(); if (class_1937 instanceof class_3218) { class_3218 sw = (class_3218)class_1937;
/* 632 */             class_52 table = sw.method_8503().method_58576().method_58295(class_39.field_353);
/*     */ 
/*     */ 
/*     */             
/* 636 */             class_8567 params = (new class_8567.class_8568(sw)).method_51874(class_181.field_24424, class_243.method_24953((class_2382)this.waterSpot)).method_51874(class_181.field_1229, this.margo.method_6047()).method_51875(class_173.field_1176);
/* 637 */             for (ObjectListIterator<class_1799> objectListIterator = table.method_51878(params).iterator(); objectListIterator.hasNext(); ) { class_1799 caught = objectListIterator.next(); this.margo.lootInv.method_5491(caught); }
/* 638 */              sw.method_8396(null, this.margo.method_24515(), class_3417.field_14660, class_3419.field_15254, 0.8F, 1.0F); }
/*     */         
/*     */         } 
/*     */       } 
/*     */     }
/*     */     private class_2338 findWater(int r) {
/* 644 */       for (class_2338 p : class_2338.method_25996(this.margo.method_24515(), r, 8, r)) { if (this.margo.method_37908().method_8316(p).method_15767(class_3486.field_15517)) return p.method_10062();  }
/* 645 */        return null;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\CompanionEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */