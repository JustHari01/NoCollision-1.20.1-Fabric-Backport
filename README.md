# NoCollision (UNOFFICIAL)

Keep cows, sheep, villagers and other selected mobs from pushing each other around in tight spaces. This backport skips their server-side crowd checks without changing scoreboard teams.

**Farm behavior changes.** Affected mobs no longer take entity cramming damage. Farms that rely on cramming or pushing may stop working. Large herds can still cause lag.

## Control which mobs are affected

- The default [list of 29 types](https://github.com/JustHari01/NoCollision-1.20.1-Fabric-Backport/blob/main/src/main/resources/data/mr_no_collision/tags/entity_types/affected.json) excludes horses, polar bears and slimes.
- To restore normal collision rules for nearby cows, run `/tag @e[type=minecraft:cow,distance=..8] add doCollision` with command permissions. Use `remove doCollision` to undo it. Both mobs must allow pushing for a pair to interact.
- To change the list, override the entity type tag `mr_no_collision:affected` in a data pack and run `/reload`.

## Installation

Use Java 17 and Fabric Loader 0.16.14 or newer on a Minecraft 1.20.1 server or in a single-player instance. Install [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) to load the entity type tag. Remote players do not need this mod. Avoid combining this with the original data pack. To uninstall this backport, stop the game or server and remove its JAR. It creates no teams.

## Build

Use Gradle 8.14.3 and JDK 21 to run `gradle build`. The output targets Java 17.

## Credits

Independent Java adaptation of [NoCollision by sniffercraft34](https://modrinth.com/datapack/no-collision/version/puMBbA5e). [Source, MIT license and issues](https://github.com/JustHari01/NoCollision-1.20.1-Fabric-Backport).

The original listing specifies MIT. Its generated loader metadata uses LicenseRef-Unknown. This project implements the behavior in Java and includes no original functions or artwork.

AI tools assisted with porting, testing, icon preparation and documentation.