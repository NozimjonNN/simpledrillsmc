/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.fml.common.Mod
 */
package com.simpledrills;

import com.simpledrills.setup.Registration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value="simpledrills")
public class SimpleDrills {
    public static final String MODID = "simpledrills";

    public SimpleDrills(IEventBus modEventBus) {
        Registration.init(modEventBus);
    }
}
