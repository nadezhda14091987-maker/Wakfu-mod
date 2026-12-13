package com.example.wakfumod.race;

import com.example.wakfumod.WakfuMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SelectRacePacket(String raceId) implements CustomPacketPayload {
    public static final Type<SelectRacePacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(WakfuMod.MODID, "select_race"));

    public static final StreamCodec<FriendlyByteBuf, SelectRacePacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            SelectRacePacket::raceId,
            SelectRacePacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SelectRacePacket payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer) {
                PlayerRace race = PlayerRace.fromId(payload.raceId());
                if (race != PlayerRace.NONE) {
                    serverPlayer.setData(ModAttachments.PLAYER_RACE.get(), race.getId());
                }
            }
        });
    }
}
