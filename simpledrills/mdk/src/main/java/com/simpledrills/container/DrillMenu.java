/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.RegistryFriendlyByteBuf
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.neoforged.neoforge.items.IItemHandler
 *  net.neoforged.neoforge.items.SlotItemHandler
 */
package com.simpledrills.container;

import com.simpledrills.block.entity.DrillBlockEntity;
import com.simpledrills.setup.Registration;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class DrillMenu
extends AbstractContainerMenu {
    private final DrillBlockEntity blockEntity;

    public DrillMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInventory, (DrillBlockEntity)playerInventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public DrillMenu(int containerId, Inventory playerInventory, DrillBlockEntity entity) {
        super((MenuType)Registration.DRILL_MENU.get(), containerId);
        int j;
        int i;
        this.blockEntity = entity;
        if (entity != null) {
            for (i = 0; i < 4; ++i) {
                for (j = 0; j < 4; ++j) {
                    this.addSlot((Slot)new SlotItemHandler((IItemHandler)entity.getInventory(), j + i * 4, 8 + j * 18, 18 + i * 18));
                }
            }
            this.addSlot((Slot)new SlotItemHandler((IItemHandler)entity.getInventory(), 16, 152, 18));
            this.addSlot((Slot)new SlotItemHandler((IItemHandler)entity.getInventory(), 17, 152, 36));
        }
        for (i = 0; i < 3; ++i) {
            for (j = 0; j < 9; ++j) {
                this.addSlot(new Slot((Container)playerInventory, j + i * 9 + 9, 8 + j * 18, 102 + i * 18));
            }
        }
        for (i = 0; i < 9; ++i) {
            this.addSlot(new Slot((Container)playerInventory, i, 8 + i * 18, 160));
        }
    }

    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = (Slot)this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < 18 ? !this.moveItemStackTo(itemstack1, 18, 54, true) : !this.moveItemStackTo(itemstack1, 0, 18, false)) {
                return ItemStack.EMPTY;
            }
            if (itemstack1.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return itemstack;
    }

    public boolean stillValid(Player player) {
        return true;
    }
}
