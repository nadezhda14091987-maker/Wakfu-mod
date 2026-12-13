package com.example.wakfumod;

import com.example.wakfumod.race.ModAttachments;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(WakfuMod.MODID)
public class WakfuMod {
    public static final String MODID = "wakfumod";

    public WakfuMod(IEventBus modEventBus) {
        ModAttachments.register(modEventBus);
    }
}
