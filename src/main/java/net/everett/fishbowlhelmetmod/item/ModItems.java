package net.everett.fishbowlhelmetmod.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.everett.fishbowlhelmetmod.FishbowlHelmetMod;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item FISHBOWL_HELMET = registerItem("fishbowl_helmet",
            new ArmorItem(ModArmorMaterials.FISHBOWL, ArmorItem.Type.HELMET, new FabricItemSettings()));

    private static void addItemsToCombatItemGroup(FabricItemGroupEntries entries) {
        entries.add(FISHBOWL_HELMET);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(FishbowlHelmetMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        FishbowlHelmetMod.LOGGER.info("Registering Mod Items for " + FishbowlHelmetMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemsToCombatItemGroup);
    }
}
