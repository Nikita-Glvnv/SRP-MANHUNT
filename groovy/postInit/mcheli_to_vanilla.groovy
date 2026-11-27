/*
 * MCHeli CE 1.5.1 (embedded-recipes) -> vanilla 3x3 crafting.
 * GroovyScript / Minecraft Forge 1.12.2, postInit.
 *
 * IMPORTANT: we copy the REAL effective IRecipe of every vehicle from the
 * MCHeli recipe registry.  This includes the tier-based pricing injected by
 * MCH_EmbeddedRecipes (and its stock fallback), all OreDictionary variants,
 * metadata, output item and output count.
 *
 * Vanilla's 3x3 grid can only have one output for a given ingredient layout.
 * MCHeli's Drafting Table can have many outputs with identical layouts.
 * Hence we find a DIFFERENT grid layout for every MCHeli vehicle, WITHOUT
 * changing which or how many ingredients its original recipe uses.
 *
 * Normal MCHeli JSON recipes and the two embedded fuel recipes are already
 * registered for vanilla crafting by MCHeli; don't add duplicates for them.
 */

import com.norwood.mcheli.helper.info.ContentRegistries
import net.minecraft.item.crafting.Ingredient
import net.minecraft.item.crafting.ShapedRecipes
import net.minecraft.util.NonNullList
import net.minecraft.util.ResourceLocation
import java.util.ArrayList
import java.util.Collections
import java.util.HashSet
import java.util.Locale
import java.util.Random

final String LOG_PREFIX = '[SRP MCHeli Vanilla Crafting]'
final Ingredient BLANK = Ingredient.EMPTY
final Set<String> USED_LAYOUTS = new HashSet<String>()

// Stable signature based on possible ingredient stacks, not JVM identity.
// This lets us detect all identical and horizontally mirrored layouts.
def ingredientSignature = { Ingredient ing ->
    if (ing == null || ing == BLANK) return '-'
    def options = ing.getMatchingStacks()
    if (options == null || options.length == 0) return 'EMPTY-INGREDIENT'
    return options.collect { stack ->
        if (stack == null || stack.isEmpty()) return 'empty'
        def id = stack.getItem().getRegistryName()
        def tag = stack.hasTagCompound() ? stack.getTagCompound().toString() : ''
        return "${id}@${stack.getItemDamage()}@${tag}"
    }.sort().join(';')
}

// ShapedRecipes in MC 1.12.2 matches recipes in both orientations.
def canonicalLayout = { List<Ingredient> grid ->
    def keys = grid.collect { Ingredient ing -> ingredientSignature(ing) }
    String normal = keys.join('|')
    String mirrored = [keys[2], keys[1], keys[0],
                       keys[5], keys[4], keys[3],
                       keys[8], keys[7], keys[6]].join('|')
    return (normal.compareTo(mirrored) <= 0) ? normal : mirrored
}

int added = 0
int skipped = 0
int missing = 0
int collisionFailures = 0
int existingStandard = 0

// All five vehicle categories registered by the exact supplied JAR.
def registries = [
    [kind: 'heli',    registry: ContentRegistries.heli()],
    [kind: 'plane',   registry: ContentRegistries.plane()],
    [kind: 'ship',    registry: ContentRegistries.ship()],
    [kind: 'tank',    registry: ContentRegistries.tank()],
    [kind: 'vehicle', registry: ContentRegistries.vehicle()]
]

registries.each { category ->
    String kind = category.kind
    def infos = new ArrayList(category.registry.values())
    infos.sort { a, b -> String.valueOf(a.name).compareTo(String.valueOf(b.name)) }

    infos.each { info ->
        // NON_CRAFTABLE items in MCH_ItemRecipe have an empty recipe list:
        // we must not accidentally make these obtainable in survival mode.
        def originalRecipes = info.recipe
        if (originalRecipes == null || originalRecipes.isEmpty()) {
            skipped++
            println "${LOG_PREFIX} SKIP ${kind}/${info.name}: no original crafting recipe"
        } else {
            originalRecipes.eachWithIndex { sourceRecipe, int recipeNumber ->
                if (sourceRecipe == null) {
                    skipped++
                    return
                }
                def output = sourceRecipe.getRecipeOutput()
                if (output == null || output.isEmpty()) {
                    missing++
                    println "${LOG_PREFIX} ERROR ${kind}/${info.name}: empty output"
                    return
                }

                // Actual ingredient object retains OreDictionary choices and NBT.
                List<Ingredient> actual = new ArrayList<Ingredient>()
                sourceRecipe.getIngredients().each { Ingredient ing ->
                    if (ing != null && ing != BLANK) actual.add(ing)
                }
                if (actual.isEmpty() || actual.size() > 9) {
                    missing++
                    println "${LOG_PREFIX} ERROR ${kind}/${info.name}: invalid ingredient count ${actual.size()}"
                    return
                }

                String vehicle = String.valueOf(info.name)
                String vehiclePath = vehicle.toLowerCase(Locale.ROOT).replaceAll('[^a-z0-9_.-]', '_')
                String fullName = "srp_mcheli:${kind}_${vehiclePath}_${recipeNumber}"
                def recipeId = new ResourceLocation(fullName)
                boolean placed = false
                List<Ingredient> selected = null

                // Deterministic permutation across clients and server.
                // Usually succeeds in the first 1-2 attempts even for
                // several vehicles with exactly the same ingredients.
                for (int attempt = 0; attempt < 10000; attempt++) {
                    List<Ingredient> candidate = new ArrayList<Ingredient>(actual)
                    while (candidate.size() < 9) candidate.add(BLANK)
                    long seed = (long) fullName.hashCode() * 1000003L + (long) attempt * 32452843L
                    Collections.shuffle(candidate, new Random(seed))
                    String signature = canonicalLayout(candidate)
                    if (USED_LAYOUTS.add(signature)) {
                        selected = candidate
                        placed = true
                        break
                    }
                }
                if (!placed) {
                    collisionFailures++
                    println "${LOG_PREFIX} ERROR ${kind}/${info.name}: can't choose unique 3x3 layout"
                    return
                }

                def slots = NonNullList.withSize(9, BLANK)
                for (int slot = 0; slot < 9; slot++) {
                    slots.set(slot, selected.get(slot))
                }

                def converted = new ShapedRecipes('', 3, 3, slots, output.copy())
                converted.setRegistryName(recipeId)
                crafting.add(converted)
                added++
            }
        }
    }
}

// The following are already vanilla 3x3 recipes in assets/mcheli/recipes/*.json.
// Also, MCH_EmbeddedRecipes.registerFuels() registers two vanilla recipes.
// We deliberately do NOT duplicate either group.
def coreRecipeNames = [
    'chain', 'container', 'drafting_table', 'fgm148', 'fgm148_bullet',
    'fim92', 'fim92_bullet', 'fuel', 'gltd', 'parachute', 'range_finder',
    'spawn_gunner_vs_monster', 'spawn_gunner_vs_player', 'wrench'
]
coreRecipeNames.each { name ->
    if (net.minecraftforge.fml.common.registry.ForgeRegistries.RECIPES.containsKey(
            new ResourceLocation('mcheli', name))) {
        existingStandard++
    } else {
        println "${LOG_PREFIX} NOTICE: vanilla recipe mcheli:${name} not in recipe registry"
    }
}

println "${LOG_PREFIX} DONE: added ${added} vehicle recipe(s) to vanilla 3x3 crafting; " +
        "${existingStandard}/14 core JSON recipes already vanilla; " +
        "${skipped} intentionally unavailable or missing native vehicle recipe(s); " +
        "${missing} invalid source recipe(s); ${collisionFailures} layout collision failure(s)."
