# EasyGlow

**Paper** · Java 21 · v1.2.1 · [nob_boy](https://github.com/nobboym)

Give an item the enchantment glint without adding an enchantment. Use this when you want a cosmetic reward, such as a shining diamond, without changing how the item works.

## Using EasyGlow

`/easyglow diamond` gives you one glowing diamond. You can also use a namespaced item ID such as `minecraft:emerald`.

Grant `easyglow.give` to players who should be able to create items. It defaults to operators. If the inventory is full, the command leaves it unchanged.

## Configuration

No configuration file is required.

See the [command and permission definitions](src/main/resources/plugin.yml) for the full list of registered commands and defaults.

## Build and install

No additional plugins are required.

1. Install JDK 21 and Gradle 8.12.
2. Run `gradle build` from the repository root.
3. Copy the JAR from `build/libs/` to the Paper `plugins/` directory and restart the server.
