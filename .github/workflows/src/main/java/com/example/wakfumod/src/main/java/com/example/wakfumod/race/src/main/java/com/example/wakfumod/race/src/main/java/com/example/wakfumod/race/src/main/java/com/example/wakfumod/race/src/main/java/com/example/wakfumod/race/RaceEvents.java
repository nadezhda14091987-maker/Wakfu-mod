package com.example.wakfumod.race;

import com.example.wakfumod.WakfuMod;
import com.example.wakfumod.race.client.RaceSelectionScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = WakfuMod.MODID)
public class RaceEvents {

    @SubscribeEvent
    public static void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                SelectRacePacket.TYPE,
                SelectRacePacket.STREAM_CODEC,
                SelectRacePacket::handle
        );
    }

    @EventBusSubscriber(modid = WakfuMod.MODID, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
            Player player = event.getEntity();
            if (player.level().isClientSide()) {
                String savedRace = player.getData(ModAttachments.PLAYER_RACE.get());
                if (PlayerRace.fromId(savedRace) == PlayerRace.NONE) {
                    Minecraft.getInstance().execute(() ->
                            Minecraft.getInstance().setScreen(new RaceSelectionScreen())
                    );
                }
            }
        }
    }
}
