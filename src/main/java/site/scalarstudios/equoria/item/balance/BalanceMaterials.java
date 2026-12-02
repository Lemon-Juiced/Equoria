package site.scalarstudios.equoria.item.balance;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.ChatFormatting;
import site.scalarstudios.equoria.Equoria;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * The Balance tier, the step above Netherite: its tool and armor materials, and the smithing template that upgrades
 * Netherite gear into it
 */
public final class BalanceMaterials {
    // What repairs Balance tools and armor in an anvil (the Balance Ingot)
    public static final TagKey<Item> BALANCE_TOOL_MATERIALS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Equoria.MODID, "balance_tool_materials"));
    public static final TagKey<Item> REPAIRS_BALANCE_ARMOR = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Equoria.MODID, "repairs_balance_armor"));

    // Netherite is 2031 durability, 9 speed, +4 damage and 15 enchantability
    public static final ToolMaterial TOOL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2531, 10.0F, 5.0F, 18, BALANCE_TOOL_MATERIALS);

    // What the armor looks like when worn (assets/equoria/equipment/balance.json)
    public static final ResourceKey<EquipmentAsset> ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(Equoria.MODID, "balance"));

    // Netherite is 37 durability, 3/6/8/3 defense (20 for a full set, 19 for horse and nautilus armor), 15 enchantability, 3 toughness and 0.1 knockback
    // resistance. Balance is a point higher on every piece (24 for a full set) and 2 higher on horse and nautilus armor.
    public static final ArmorMaterial ARMOR = new ArmorMaterial(
            42, defense(4, 7, 9, 4, 21), 18, SoundEvents.ARMOR_EQUIP_NETHERITE, 4.0F, 0.15F, REPAIRS_BALANCE_ARMOR, ASSET);

    private BalanceMaterials() {}

    /**
     * Makes the defense each armor piece gives
     *
     * @param boots      the boots' defense
     * @param leggings   the leggings' defense
     * @param chestplate the chestplate's defense
     * @param helmet     the helmet's defense
     * @param body       the defense of body armor (for animals), unused
     * @return the defense for each armor type
     */
    private static Map<ArmorType, Integer> defense(int boots, int leggings, int chestplate, int helmet, int body) {
        Map<ArmorType, Integer> defense = new EnumMap<>(ArmorType.class);
        defense.put(ArmorType.BOOTS, boots);
        defense.put(ArmorType.LEGGINGS, leggings);
        defense.put(ArmorType.CHESTPLATE, chestplate);
        defense.put(ArmorType.HELMET, helmet);
        defense.put(ArmorType.BODY, body);
        return defense;
    }

    /**
     * Makes the Balance Upgrade smithing template, which works like the Netherite Upgrade but on Netherite gear with a
     * Balance Ingot
     *
     * @param properties the item properties
     * @return the template
     */
    public static SmithingTemplateItem createUpgradeTemplate(Item.Properties properties) {
        return new SmithingTemplateItem(
                Component.translatable("item.equoria.smithing_template.balance_upgrade.applies_to").withStyle(ChatFormatting.BLUE),
                Component.translatable("item.equoria.smithing_template.balance_upgrade.ingredients").withStyle(ChatFormatting.BLUE),
                Component.translatable("item.equoria.smithing_template.balance_upgrade.base_slot_description"),
                Component.translatable("item.equoria.smithing_template.balance_upgrade.additions_slot_description"),
                List.of(slot("helmet"), slot("sword"), slot("chestplate"), slot("pickaxe"), slot("leggings"), slot("axe"),
                        slot("boots"), slot("hoe"), slot("shovel"), slot("nautilus_armor"), slot("spear")),
                List.of(slot("ingot")),
                properties);
    }

    /**
     * Gets one of vanilla's empty slot icons for the smithing table
     *
     * @param name the slot's name, like "sword"
     * @return the icon's sprite
     */
    private static Identifier slot(String name) {
        return Identifier.withDefaultNamespace("container/slot/" + name);
    }
}
