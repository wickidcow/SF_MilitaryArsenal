package com.Chagui68.weaponsaddon.items.machines;

import com.Chagui68.weaponsaddon.items.CustomRecipeItem;
import com.Chagui68.weaponsaddon.items.MilitaryRecipeTypes;
import com.Chagui68.weaponsaddon.items.components.MilitaryComponents;
import com.github.drakescraft_labs.slimefun4.api.items.ItemGroup;
import com.github.drakescraft_labs.slimefun4.api.items.SlimefunItemStack;
import com.github.drakescraft_labs.slimefun4.api.recipes.RecipeType;
import com.github.drakescraft_labs.slimefun4.api.SlimefunAddon;
import com.github.drakescraft_labs.slimefun4.core.handlers.BlockUseHandler;
import com.github.drakescraft_labs.slimefun4.implementation.SlimefunItems;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class MilitaryMachineFabricator extends CustomRecipeItem {

    public static final SlimefunItemStack MILITARY_MACHINE_FABRICATOR = new SlimefunItemStack(
            "MA_MILITARY_MACHINE_FABRICATOR",
            Material.RESPAWN_ANCHOR,
            "&4⚙ &cMilitary Machine Fabricator",
            "",
            "&7Ultimate crafting station",
            "&7for advanced military machines",
            "",
            "&6Grid: &e6×6 (36 slots)",
            "&6Usage: &eRight-click to open",
            "",
            "&8⇨ Tier 3 Machine");

    public MilitaryMachineFabricator(ItemGroup itemGroup, SlimefunItemStack item, RecipeType recipeType,
            ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe, RecipeGridSize.GRID_4x4);
    }

    @Override
    public void preRegister() {
        addItemHandler((BlockUseHandler) e -> {
            e.cancel();
            Player p = e.getPlayer();
            Block block = e.getClickedBlock().get();
            MachineFabricatorHandler.openFabricatorGuiStatic(p, block.getLocation());
        });
    }

    public static void register(SlimefunAddon addon, ItemGroup category) {
        ItemStack[] recipe = new ItemStack[] {
                MilitaryComponents.REINFORCED_PLATING, MilitaryComponents.MILITARY_CIRCUIT,
                MilitaryComponents.MILITARY_CIRCUIT, MilitaryComponents.REINFORCED_PLATING,
                MilitaryComponents.MILITARY_CIRCUIT, MilitaryComponents.STABILIZER_UNIT,
                MilitaryComponents.REINFORCED_PLATING,
                MilitaryComponents.MILITARY_CIRCUIT,
                MilitaryComponents.MILITARY_CIRCUIT, SlimefunItems.CARGO_MANAGER, SlimefunItems.CARGO_MANAGER,
                MilitaryComponents.MILITARY_CIRCUIT,
                MilitaryComponents.REINFORCED_PLATING, MilitaryComponents.MILITARY_CIRCUIT,
                MilitaryComponents.MILITARY_CIRCUIT, MilitaryComponents.REINFORCED_PLATING
        };

        if (addon != null) {
            // The 4x4 table and the guide must use the same sixteen ingredients.
            MilitaryMachineFabricator fabricator = new MilitaryMachineFabricator(category,
                    MILITARY_MACHINE_FABRICATOR, MilitaryRecipeTypes.getMilitaryCraftingTable(), recipe);
            fabricator.register(addon);
            MilitaryCraftingHandler.registerRecipe(fabricator);
        }
    }
}
