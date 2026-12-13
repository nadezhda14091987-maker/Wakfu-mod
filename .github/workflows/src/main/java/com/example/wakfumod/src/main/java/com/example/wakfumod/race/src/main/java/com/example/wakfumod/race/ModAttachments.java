package com.example.wakfumod.race;

import com.mojang.serialization.Codec;
import com.example.wakfumod.WakfuMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, WakfuMod.MODID);

    public static final Supplier<AttachmentType<String>> PLAYER_RACE = ATTACHMENTS.register(
            "player_race",
            () -> AttachmentType.builder(() -> PlayerRace.NONE.getId())
                    .serialize(Codec.STRING)
                    .build()
    );

    public static void register(IEventBus modEventBus) {
        ATTACHMENTS.register(modEventBus);
    }
}
