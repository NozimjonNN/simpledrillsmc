/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 */
package com.simpledrills.item;

import net.minecraft.world.item.Item;

public class UpgradeItem
extends Item {
    private final Type type;

    public UpgradeItem(Item.Properties properties, Type type) {
        super(properties);
        this.type = type;
    }

    public Type getType() {
        return this.type;
    }

    public static enum Type {
        SPEED,
        LUCK;

    }
}
