/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.storage.loot.LootParams$Builder
 *  net.minecraft.world.level.storage.loot.parameters.LootContextParams
 *  net.neoforged.neoforge.energy.EnergyStorage
 *  net.neoforged.neoforge.items.ItemStackHandler
 *  org.jetbrains.annotations.Nullable
 */
package com.simpledrills.block.entity;

import com.simpledrills.block.DrillBlock;
import com.simpledrills.container.DrillMenu;
import com.simpledrills.item.UpgradeItem;
import com.simpledrills.setup.Registration;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class DrillBlockEntity
extends BlockEntity
implements MenuProvider {
    private final ItemStackHandler inventory = new ItemStackHandler(18){

        protected void onContentsChanged(int slot) {
            DrillBlockEntity.this.setChanged();
        }
    };
    private final EnergyStorage energy = new EnergyStorage(10000, 1000, 0);
    private int progress = 0;

    public DrillBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType)Registration.DRILL_BE.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, DrillBlockEntity be) {
        if (level.isClientSide) {
            return;
        }
        int tier = ((DrillBlock)state.getBlock()).getTier();
        int energyPerTick = 10 * tier;
        if (be.energy.getEnergyStored() >= energyPerTick) {
            be.energy.extractEnergy(energyPerTick, false);
            be.progress += be.getDrillSpeed();
            if (be.progress >= 200) {
                be.doDrill((ServerLevel)level, pos.below());
                be.progress = 0;
            }
        }
    }

    private int getDrillSpeed() {
        UpgradeItem ui;
        int speed = 5;
        ItemStack upgrade = this.inventory.getStackInSlot(16);
        Item item = upgrade.getItem();
        if (item instanceof UpgradeItem && (ui = (UpgradeItem)item).getType() == UpgradeItem.Type.SPEED) {
            speed += upgrade.getCount() * 10;
        }
        return speed;
    }

    private int getLuckLevel() {
        UpgradeItem ui;
        ItemStack upgrade = this.inventory.getStackInSlot(17);
        Item item = upgrade.getItem();
        if (item instanceof UpgradeItem && (ui = (UpgradeItem)item).getType() == UpgradeItem.Type.LUCK) {
            return upgrade.getCount();
        }
        return 0;
    }

    private void doDrill(ServerLevel level, BlockPos targetPos) {
        BlockState targetState = level.getBlockState(targetPos);
        if (targetState.isAir()) {
            return;
        }
        LootParams.Builder builder = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, targetPos.getCenter()).withParameter(LootContextParams.TOOL, ItemStack.EMPTY);
        List<ItemStack> drops = targetState.getDrops(builder);
        for (ItemStack drop : drops) {
            if (this.getLuckLevel() > 0 && drop.getCount() > 0) {
                drop.setCount(drop.getCount() + level.random.nextInt(this.getLuckLevel() + 1));
            }
            for (int i = 0; i < 16 && !(drop = this.inventory.insertItem(i, drop, false)).isEmpty(); ++i) {
            }
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.simpledrills.drill_t" + ((DrillBlock) getBlockState().getBlock()).getTier());
    }

    @Nullable
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new DrillMenu(containerId, playerInventory, this);
    }

    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", (Tag)this.inventory.serializeNBT(registries));
        tag.putInt("EnergyStored", this.energy.getEnergyStored());
        tag.putInt("DrillProgress", this.progress);
    }

    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) {
            this.inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        }
        this.energy.receiveEnergy(tag.getInt("EnergyStored"), false);
        this.progress = tag.getInt("DrillProgress");
    }

    public ItemStackHandler getInventory() {
        return this.inventory;
    }

    public EnergyStorage getEnergy() {
        return this.energy;
    }
}
