package net.touruya.infiniteblock.implementation;

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems;
import lombok.experimental.UtilityClass;
import net.touruya.infiniteblock.implementation.items.CombinedBlock;
import net.touruya.infiniteblock.implementation.items.Combiner;
import net.touruya.infiniteblock.implementation.items.ENItemFountainBalancer;
import net.touruya.infiniteblock.implementation.items.InfiniteStar;
import net.touruya.infiniteblock.implementation.items.ItemFountainBalancer;
import net.touruya.infiniteblock.implementation.items.StarOperator;
import net.touruya.infiniteblock.utils.Icons;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

@UtilityClass
public class SIBItems {
    public static Combiner COMBINER;
    public static CombinedBlock COMBINED_BLOCK;
    public static InfiniteStar INFINITE_STAR;
    public static StarOperator STAR_OPERATOR;
    public static ItemFountainBalancer ITEM_FOUNTAIN_BALANCER;
    public static ENItemFountainBalancer ENITEM_FOUNTAIN_BALANCER;

    // 配方引用的物品可能来自未安装的附属（如 Networks 的 NTW_* 物品），缺失时用屏障占位，避免启用阶段 NPE
    private static ItemStack recipeItem(@NotNull String id) {
        SlimefunItem item = SlimefunItem.getById(id);
        return item == null ? new ItemStack(Material.BARRIER) : item.getItem();
    }

    public static void setup(@NotNull InfiniteBlocks plugin) {
        //方块融合
        COMBINER = new Combiner(
                SIBGroups.MACHINES_GROUP,
                Icons.COMBINER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[]{
                        SlimefunItems.WITHER_PROOF_GLASS, recipeItem("ANDROID_MEMORY_CORE"), SlimefunItems.WITHER_PROOF_GLASS,
                        recipeItem("COOLING_UNIT"), SlimefunItems.ELECTRIC_PRESS, recipeItem("COOLING_UNIT"),
                        SlimefunItems.WITHER_PROOF_GLASS, recipeItem("ANDROID_MEMORY_CORE"), SlimefunItems.WITHER_PROOF_GLASS
                }
        );

        COMBINED_BLOCK = new CombinedBlock(
                SIBGroups.MATERIALS_GROUP,
                Icons.COMBINED_BLOCK,
                SIBRecipeTypes.RECIPE_TYPE_COMBINER,
                new ItemStack[0]
        );

        INFINITE_STAR = new InfiniteStar(
                SIBGroups.MATERIALS_GROUP,
                Icons.INFINITE_STAR,
                SIBRecipeTypes.RECIPE_TYPE_BREAK_BLOCK,
                new ItemStack[]{
                        Icons.INFINITE_STAR_LORE,Icons.INFINITE_STAR_LORE1
                }
        );
//方块操作
        STAR_OPERATOR = new StarOperator(
                SIBGroups.MACHINES_GROUP,
                Icons.STAR_OPERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[]{
                        SlimefunItems.WITHER_PROOF_GLASS, recipeItem("NTW_RADIOACTIVE_OPTIC_STAR"), SlimefunItems.WITHER_PROOF_GLASS,
                        recipeItem("NTW_ADVANCED_NANOBOTS"), Icons.COMBINER, recipeItem("NTW_ADVANCED_NANOBOTS"),
                        SlimefunItems.WITHER_PROOF_GLASS, recipeItem("NTW_ADVANCED_NANOBOTS"), SlimefunItems.WITHER_PROOF_GLASS
                }
        );
//物品爆发
        ITEM_FOUNTAIN_BALANCER = new ItemFountainBalancer(
                SIBGroups.MACHINES_GROUP,
                Icons.ITEM_FOUNTAIN_BALANCER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[]{
                        SlimefunItems.ELECTRIC_MOTOR, SlimefunItems.CARBONADO, SlimefunItems.ELECTRIC_MOTOR,
                        SlimefunItems.CARBONADO, Icons.COMBINER, SlimefunItems.CARBONADO,
                        SlimefunItems.ELECTRIC_MOTOR, SlimefunItems.CARBONADO, SlimefunItems.ELECTRIC_MOTOR
                }
        );
        ENITEM_FOUNTAIN_BALANCER = new ENItemFountainBalancer(
                SIBGroups.MACHINES_GROUP,
                Icons.ENITEM_FOUNTAIN_BALANCER,
                RecipeType.NULL,
                new ItemStack[]{
                        new ItemStack(Material.BARRIER),
                }
        );

        COMBINER.register(plugin);
        COMBINED_BLOCK.register(plugin);
        INFINITE_STAR.register(plugin);
        STAR_OPERATOR.register(plugin);
        ITEM_FOUNTAIN_BALANCER.register(plugin);
        ENITEM_FOUNTAIN_BALANCER.register(plugin);
    }
}
