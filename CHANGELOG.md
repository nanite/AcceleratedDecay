## [21.1.2]

### Fixed
* Leaves that opt out of decay are no longer broken, for example pollinated leaves from Productive Trees (#18)

## [21.1.1]

### Changed
* Architectury API is no longer required
* Leaves now decay however their tree is removed (explosions, tree feller tools, machines), not only when a player breaks a log
* Built for 1.21.1, works on 1.21 and 1.21.1

### Fixed
* Fixed tick times climbing after breaking many logs, for example with a chainsaw or a builder (#17)
* Leaves are no longer scanned from every broken log, and unloaded chunks are no longer loaded to find them
* Other mods are no longer sent a break event for every decaying leaf
* Leaf break sounds and particles play less often, so large trees are less noisy

## [21.0.0]

### Changed

- Ported to 1.21
- Switched to using the `Neoforge` version scheme meaning we've switched from 86.0.0 to 21.0.0... Sorry for the confusion... I don't like it either.

## [86.0.0]

### Changed

- Ported to 1.20.6
