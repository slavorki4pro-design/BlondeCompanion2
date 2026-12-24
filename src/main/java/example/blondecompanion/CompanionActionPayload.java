package example.blondecompanion;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record CompanionActionPayload(int entityId, int actionType, int value) implements CustomPacketPayload {
    public static final Type<CompanionActionPayload> ID = new Type<>(
            ResourceLocation.fromNamespaceAndPath("blondecompanion", "companion_action"));

    public static final StreamCodec<FriendlyByteBuf, CompanionActionPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, CompanionActionPayload::entityId,
            ByteBufCodecs.INT, CompanionActionPayload::actionType,
            ByteBufCodecs.INT, CompanionActionPayload::value,
            CompanionActionPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
