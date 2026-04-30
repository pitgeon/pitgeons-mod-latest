package com.miningsim.pitgeon;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.util.LazyLoadedValue; // This replaces LazyChildValue
import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {
    ANIME_GOLD("anime_gold", 25, new int[]{3, 6, 8, 3}, 15,
            SoundEvents.ARMOR_EQUIP_GOLD, 1.0F, 0.0F, () -> Ingredient.of(Items.GOLD_INGOT));

    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantmentValue;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;
    private final LazyLoadedValue<Ingredient> repairIngredient; // Standard MC version

    ModArmorMaterials(String name, int durability, int[] protection, int enchant, SoundEvent sound, float toughness, float kb, Supplier<Ingredient> repair) {
        this.name = name;
        this.durabilityMultiplier = durability;
        this.slotProtections = protection;
        this.enchantmentValue = enchant;
        this.sound = sound;
        this.toughness = toughness;
        this.knockbackResistance = kb;
        this.repairIngredient = new LazyLoadedValue<>(repair);
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        // Standard durability calculation
        return durabilityMultiplier * 15;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        // Fixed: Maps the Armor Type to your protection array
        return this.slotProtections[type.ordinal()];
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.sound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return "pitgeonsmod:" + this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }
}