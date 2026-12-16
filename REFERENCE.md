# EasyGlow command, permission and API reference

Paper · v1.2.1 · [nob_boy](https://github.com/nobboym) · [Setup](README.md) · [Latest release](https://github.com/nobboym/EasyGlow/releases/latest)

[Commands](#commands) · [Permissions](#permissions) · [Integrations and API](#integrations-and-api)

## Commands

Only grant these permissions to players who should be able to create items. The give-to-others node includes the base command permission.

### Registered commands

| Command | Aliases | Base access |
| --- | --- | --- |
| `/easyglow` | — | `easyglow.give` |

### Actions

Use the base permission above together with the action permission where both apply.

| Usage | Action permission | Purpose |
| --- | --- | --- |
| `/easyglow <item>` | `easyglow.give` | Create one glowing item for yourself. |
| `/easyglow give <player> <item>` | `easyglow.give.others` | Give an item to an online player. Includes easyglow.give. |

## Permissions

In [plugin.yml](src/main/resources/plugin.yml), `true` grants a node by default, `op` grants it to operators and `false` requires an explicit or inherited grant.

| Node or pattern | Default or source | Purpose |
| --- | --- | --- |
| `easyglow.give` | `op` | Create items with an enchantment glint |
| `easyglow.give.others` | `op` | Give glowing items to other online players Includes easyglow.give. |

## Integrations and API

EasyGlow runs on Paper without additional plugin dependencies.

This plugin publishes no dedicated Java API or custom events.

[Back to setup](README.md) · [All plugins by nob_boy](https://github.com/nobboym)
