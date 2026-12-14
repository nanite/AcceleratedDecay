## [20.1.1]

### Changed
* Architectury API is no longer required
* Leaves now decay however their tree is removed (explosions, tree feller tools, machines), not only when a player breaks a log

### Fixed
* Fixed tick times climbing after breaking many logs, for example with a chainsaw or a builder (#17)
* Leaves are no longer scanned from every broken log, and unloaded chunks are no longer loaded to find them
* Other mods are no longer sent a break event for every decaying leaf
* Leaf break sounds and particles play less often, so large trees are less noisy

## [3.0.1]

### Changed

- Improved multi-threading safety and performance thanks to [(#7)](https://github.com/ErrorMikey/AcceleratedDecay/pull/7) [BumbleTree](https://github.com/BumbleTree)
