package com.bloxarsenal;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class BloxArsenal implements ModInitializer {
    public static final String MOD_ID = "blox_arsenal";
    public static final Item HOMEMADE_SIGHT = new Item(new Item.Properties());

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "homemade_sight"), HOMEMADE_SIGHT);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> entries.accept(HOMEMADE_SIGHT));
    }
}
