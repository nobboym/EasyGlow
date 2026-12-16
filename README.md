# EasyGlow

**Minecraft Paper plugin** · Java 21 · v1.2.1 · [nob_boy](https://github.com/nobboym)

[Download the latest JAR](https://github.com/nobboym/EasyGlow/releases/latest) · [Commands, permissions and API](REFERENCE.md) · [All plugins](https://github.com/nobboym)

**Cosmetic enchantment glint on items.** Give an item the enchantment glint without adding an enchantment. Use this when you want a cosmetic reward, such as a shining diamond, without changing how the item works.

## Using EasyGlow

`/easyglow diamond` gives you one glowing diamond. You can also use a namespaced item ID such as `minecraft:emerald`.

Grant `easyglow.give` to players who should be able to create items. It defaults to operators. Staff with `easyglow.give.others` can use `/easyglow give <player> <item>`. If the inventory is full, the command leaves it unchanged.

## Build and install

No additional plugins are required.

1. Install JDK 21 and Gradle 8.12.
2. Run `gradle build` from the repository root.
3. Copy the JAR from `build/libs/` to the Paper `plugins/` directory and restart the server.
