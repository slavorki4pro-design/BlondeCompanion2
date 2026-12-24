/*    */ package example.blondecompanion;
/*    */ 
/*    */ 
/*    */ public final class CompanionActionPayload extends Record implements class_8710 {
/*    */   private final int entityId;
/*    */   private final int actionType;
/*    */   private final int value;
/*    */   
/*  9 */   public CompanionActionPayload(int entityId, int actionType, int value) { this.entityId = entityId; this.actionType = actionType; this.value = value; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lexample/blondecompanion/CompanionActionPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  9 */     //   0	7	0	this	Lexample/blondecompanion/CompanionActionPayload; } public int entityId() { return this.entityId; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lexample/blondecompanion/CompanionActionPayload;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lexample/blondecompanion/CompanionActionPayload; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lexample/blondecompanion/CompanionActionPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lexample/blondecompanion/CompanionActionPayload;
/*  9 */     //   0	8	1	o	Ljava/lang/Object; } public int actionType() { return this.actionType; } public int value() { return this.value; }
/* 10 */    public static final class_8710.class_9154<CompanionActionPayload> ID = new class_8710.class_9154(
/* 11 */       class_2960.method_60655("blondecompanion", "companion_action"));
/*    */   
/* 13 */   public static final class_9139<class_9129, CompanionActionPayload> CODEC = class_9139.method_56436(class_9135.field_48550, CompanionActionPayload::entityId, class_9135.field_48550, CompanionActionPayload::actionType, class_9135.field_48550, CompanionActionPayload::value, CompanionActionPayload::new);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public class_8710.class_9154<? extends class_8710> method_56479() {
/* 22 */     return (class_8710.class_9154)ID;
/*    */   }
/*    */ }


/* Location:              C:\Users\Slvorki4\AppData\Roaming\.minecraft\versions\Narska\mods\blonde-companion-1_0_3-carry-lowered.jar!\example\blondecompanion\CompanionActionPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */