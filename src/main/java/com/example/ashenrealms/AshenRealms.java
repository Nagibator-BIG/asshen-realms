package com.example.ashenrealms;

import com.example.ashenrealms.registry.ModBlocks;
import com.example.ashenrealms.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AshenRealms.MOD_ID)
public class AshenRealms {
    public static final String MOD_ID = "ashen_realms";

    public AshenRealms() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(bus);
        ModBlocks.register(bus);
    }
}
