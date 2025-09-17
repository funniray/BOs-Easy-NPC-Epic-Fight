/*
 * Copyright 2023 Markus Bordihn
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package de.markusbordihn.easynpcepicfight.item;

import de.markusbordihn.easynpc.entity.easynpc.npc.Humanoid;
import de.markusbordihn.easynpc.entity.easynpc.npc.Illager;
import de.markusbordihn.easynpc.entity.easynpc.npc.Skeleton;
import de.markusbordihn.easynpc.entity.easynpc.npc.Zombie;
import de.markusbordihn.easynpcepicfight.Constants;
import de.markusbordihn.easynpcepicfight.entity.ModEntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
  public static final DeferredRegister<Item> ITEMS =
      DeferredRegister.create(BuiltInRegistries.ITEM, Constants.MOD_ID);

  private static final String SPAWN_EGG_PREFIX = "_spawn_egg";

  public static final DeferredHolder<Item,Item> EVOKER_NPC_SPAWN_EGG =
      ITEMS.register(
          Illager.ID_EVOKER + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.EVOKER, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> HUMANOID_NPC_SPAWN_EGG =
      ITEMS.register(
          Humanoid.ID + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.HUMANOID, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> HUSK_NPC_SPAWN_EGG =
      ITEMS.register(
          Zombie.ID_HUSK + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.HUSK, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> ILLUSIONER_NPC_SPAWN_EGG =
      ITEMS.register(
          Illager.ID_ILLUSIONER + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.ILLUSIONER, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> PILLAGER_NPC_SPAWN_EGG =
      ITEMS.register(
          Illager.ID_PILLAGER + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.PILLAGER, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> SKELETON_NPC_SPAWN_EGG =
      ITEMS.register(
          Skeleton.ID + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.SKELETON, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> STRAY_NPC_SPAWN_EGG =
      ITEMS.register(
          Skeleton.ID_STRAY + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.STRAY, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> VINDICATOR_NPC_SPAWN_EGG =
      ITEMS.register(
          Illager.ID_VINDICATOR + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.VINDICATOR, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> WITHER_SKELETON_NPC_SPAWN_EGG =
      ITEMS.register(
          Skeleton.ID_WITHER_SKELETON + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.WITHER_SKELETON, new Item.Properties().rarity(Rarity.EPIC)));
  public static final DeferredHolder<Item,Item> ZOMBIE_NPC_SPAWN_EGG =
      ITEMS.register(
          Zombie.ID + SPAWN_EGG_PREFIX,
          () ->
              new EasyNPCEpicFightSpawnEggItem(
                  ModEntityType.ZOMBIE, new Item.Properties().rarity(Rarity.EPIC)));

  protected ModItems() {}
}
