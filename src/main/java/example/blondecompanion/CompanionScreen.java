/*     */ package example.blondecompanion;
/*     */ import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
/*     */ import net.minecraft.class_1309;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_4185;
/*     */ import net.minecraft.class_437;
/*     */ 
/*     */ public class CompanionScreen extends class_437 {
/*     */   private final CompanionEntity companion;
/*  12 */   private int currentTab = 0;
/*     */   
/*  14 */   private static final String[] ORE_NAMES = new String[] { "Алмазы", "Изумруды", "Золото", "Железо", "Редстоун", "Лазурит", "Медь", "Уголь" };
/*  15 */   private static final String[] WOOD_NAMES = new String[] { "Дуб", "Берёза", "Ель", "Тропики", "Акация", "Тёмный дуб", "Вишня", "Мангровое" };
/*  16 */   private static final String[] CROP_NAMES = new String[] { "Пшеница", "Морковь", "Картофель", "Свекла" };
/*     */   
/*     */   public CompanionScreen(CompanionEntity companion) {
/*  19 */     super((class_2561)class_2561.method_43470("Управление Марго"));
/*  20 */     this.companion = companion;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  25 */     method_37067();
/*  26 */     int boxW = Math.min(this.field_22789 - 20, 440);
/*  27 */     int boxH = Math.min(this.field_22790 - 20, 250);
/*  28 */     int left = (this.field_22789 - boxW) / 2;
/*  29 */     int top = (this.field_22790 - boxH) / 2;
/*     */     
/*  31 */     String[] tabs = { "Главная", "Наряды", "Шахта", "Лес", "Ферма" };
/*  32 */     int tabW = 54;
/*  33 */     for (int i = 0; i < tabs.length; i++) {
/*  34 */       int tabIdx = i;
/*  35 */       String label = (this.currentTab == i) ? ("§d[" + tabs[i] + "]") : tabs[i];
/*  36 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470(label), b -> {
/*     */               this.currentTab = tabIdx;
/*     */               method_25426();
/*  39 */             }).method_46434(left + 8 + i * (tabW + 3), top + 8, tabW, 18).method_46431());
/*     */     } 
/*     */     
/*  42 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("ТП"), b -> sendAction(9, 0))
/*  43 */         .method_46434(left + boxW - 56, top + 8, 24, 18).method_46431());
/*  44 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("§6[■]"), b -> {
/*     */             sendAction(7, 0);
/*     */             method_25419();
/*  47 */           }).method_46434(left + boxW - 29, top + 8, 22, 18).method_46431());
/*     */     
/*  49 */     if (this.currentTab == 0) {
/*  50 */       int col1X = left + 10;
/*  51 */       int y = top + 34;
/*  52 */       CompanionMode[] modes = CompanionMode.values();
/*  53 */       for (int j = 0; j < modes.length; j++) {
/*  54 */         CompanionMode m = modes[j];
/*  55 */         boolean active = (this.companion.getMode() == m);
/*  56 */         String title = (active ? "§a► " : "") + (active ? "§a► " : "");
/*  57 */         method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470(title), b -> {
/*     */                 sendAction(1, m.getId());
/*     */                 method_25426();
/*  60 */               }).method_46434(col1X, y + j * 19, 108, 17).method_46431());
/*     */       } 
/*     */       
/*  63 */       int col2X = left + boxW - 148;
/*  64 */       int actY = top + 72;
/*  65 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Обнять ♥"), b -> {
/*     */               sendAction(3, 0);
/*     */               BlondeCompanionClient.triggerThirdPersonCutscene(65);
/*     */               method_25419();
/*  69 */             }).method_46434(col2X, actY, 66, 20).method_46431());
/*     */       
/*  71 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Погладить"), b -> {
/*     */               sendAction(4, 0);
/*     */               BlondeCompanionClient.triggerThirdPersonCutscene(65);
/*     */               method_25419();
/*  75 */             }).method_46434(col2X + 70, actY, 68, 20).method_46431());
/*     */       
/*  77 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("На руках"), b -> {
/*     */               sendAction(5, 0);
/*     */               method_25419();
/*  80 */             }).method_46434(col2X, actY + 24, 66, 20).method_46431());
/*     */       
/*  82 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Танец ♪"), b -> {
/*     */               sendAction(6, 0);
/*     */               method_25419();
/*  85 */             }).method_46434(col2X + 70, actY + 24, 68, 20).method_46431());
/*     */       
/*  87 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("§e✔ Завершить задачу"), b -> {
/*     */               sendAction(13, 0);
/*     */               method_25419();
/*  90 */             }).method_46434(col2X, actY + 52, 138, 22).method_46431());
/*     */     }
/*  92 */     else if (this.currentTab == 1) {
/*  93 */       String[] outfits = { "1. Повседневный образ (свитер и юбка)", "2. Летний образ (топ и шорты)", "3. Пляжный образ (купальник)", "4. Новогодний образ (платье + 3D шапка Санты)" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  99 */       int oy = top + 45;
/* 100 */       for (int j = 0; j < outfits.length; j++) {
/* 101 */         int idx = j;
/* 102 */         boolean sel = (this.companion.getOutfit() == idx);
/* 103 */         String label = (sel ? "§d★ " : "") + (sel ? "§d★ " : "");
/* 104 */         method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470(label), b -> {
/*     */                 sendAction(2, idx);
/*     */                 method_25426();
/* 107 */               }).method_46434(left + 145, oy + j * 28, boxW - 160, 22).method_46431());
/*     */       }
/*     */     
/* 110 */     } else if (this.currentTab == 2) {
/* 111 */       int mask = this.companion.getOreFilter();
/* 112 */       for (int j = 0; j < ORE_NAMES.length; j++) {
/* 113 */         int bit = j;
/* 114 */         boolean on = ((mask & 1 << bit) != 0);
/* 115 */         int bx = left + 145 + j % 2 * 138;
/* 116 */         int by = top + 48 + j / 2 * 26;
/* 117 */         String label = (on ? "§a[✔] " : "§7[ ] ") + (on ? "§a[✔] " : "§7[ ] ");
/* 118 */         method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470(label), b -> {
/*     */                 sendAction(10, bit);
/*     */                 method_25426();
/* 121 */               }).method_46434(bx, by, 132, 20).method_46431());
/*     */       }
/*     */     
/* 124 */     } else if (this.currentTab == 3) {
/* 125 */       int mask = this.companion.getWoodFilter();
/* 126 */       for (int j = 0; j < WOOD_NAMES.length; j++) {
/* 127 */         int bit = j;
/* 128 */         boolean on = ((mask & 1 << bit) != 0);
/* 129 */         int bx = left + 145 + j % 2 * 138;
/* 130 */         int by = top + 48 + j / 2 * 26;
/* 131 */         String label = (on ? "§a[✔] " : "§7[ ] ") + (on ? "§a[✔] " : "§7[ ] ");
/* 132 */         method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470(label), b -> {
/*     */                 sendAction(11, bit);
/*     */                 method_25426();
/* 135 */               }).method_46434(bx, by, 132, 20).method_46431());
/*     */       }
/*     */     
/* 138 */     } else if (this.currentTab == 4) {
/* 139 */       int mask = this.companion.getCropFilter();
/* 140 */       for (int j = 0; j < CROP_NAMES.length; j++) {
/* 141 */         int bit = j;
/* 142 */         boolean on = ((mask & 1 << bit) != 0);
/* 143 */         int bx = left + 145;
/* 144 */         int by = top + 48 + j * 28;
/* 145 */         String label = (on ? "§a[✔] " : "§7[ ] ") + (on ? "§a[✔] " : "§7[ ] ");
/* 146 */         method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470(label), b -> {
/*     */                 sendAction(12, bit);
/*     */                 method_25426();
/* 149 */               }).method_46434(bx, by, 180, 22).method_46431());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendAction(int type, int val) {
/* 155 */     ClientPlayNetworking.send(new CompanionActionPayload(this.companion.method_5628(), type, val));
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
/* 160 */     method_25420(context, mouseX, mouseY, delta);
/* 161 */     int boxW = Math.min(this.field_22789 - 20, 440);
/* 162 */     int boxH = Math.min(this.field_22790 - 20, 250);
/* 163 */     int left = (this.field_22789 - boxW) / 2;
/* 164 */     int top = (this.field_22790 - boxH) / 2;
/*     */     
/* 166 */     context.method_25294(left, top, left + boxW, top + boxH, -870444004);
/* 167 */     context.method_49601(left, top, boxW, boxH, -31309);
/*     */     
/* 169 */     int previewX = (this.currentTab == 0) ? (left + 128) : (left + 14);
/* 170 */     int previewW = 115;
/* 171 */     int previewY = top + 34;
/* 172 */     int previewH = boxH - 44;
/* 173 */     context.method_25294(previewX, previewY, previewX + previewW, previewY + previewH, -2013265920);
/* 174 */     class_490.method_2486(context, previewX, previewY, previewX + previewW, previewY + previewH, 52, 0.0625F, mouseX, mouseY, (class_1309)this.companion);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 182 */     if (this.currentTab == 0) {
/* 183 */       int barX = left + boxW - 148;
/* 184 */       int barY = top + 36;
/* 185 */       float hpRatio = Math.max(0.0F, Math.min(1.0F, this.companion.method_6032() / this.companion.method_6063()));
/* 186 */       context.method_25303(this.field_22793, "HP: " + (int)this.companion.method_6032() + "/" + (int)this.companion.method_6063(), barX, barY, -39288);
/* 187 */       context.method_25294(barX, barY + 10, barX + 138, barY + 15, -13430511);
/* 188 */       context.method_25294(barX, barY + 10, barX + (int)(138.0F * hpRatio), barY + 15, -52395);
/*     */       
/* 190 */       int armor = this.companion.method_6096();
/* 191 */       float armRatio = Math.min(1.0F, armor / 20.0F);
/* 192 */       context.method_25303(this.field_22793, "Броня: " + armor, barX, barY + 18, -10040065);
/* 193 */       context.method_25294(barX, barY + 28, barX + 138, barY + 33, -15654349);
/* 194 */       context.method_25294(barX, barY + 28, barX + (int)(138.0F * armRatio), barY + 33, -13391105);
/*     */     } else {
/* 196 */       switch (this.currentTab) { case 1: 
/*     */         case 2: 
/*     */         case 3: 
/*     */         default:
/* 200 */           break; }  String hint = "Ферма (сбор только спелых грядок):";
/*     */       
/* 202 */       context.method_25303(this.field_22793, hint, left + 145, top + 34, -19495);
/*     */     } 
/*     */     
/* 205 */     super.method_25394(context, mouseX, mouseY, delta);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/* 210 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\CompanionScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */