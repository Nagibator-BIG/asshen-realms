package com.ashenrealms;

import com.ashenrealms.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AshenRealms.MODID)
public class AshenRealms {
    public static final String MODID = "ashen_realms";

    public AshenRealms() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
    }
}
