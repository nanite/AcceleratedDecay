## [16.5.1]

### Changed
* Architectury API is no longer required
* Leaves now decay however their tree is removed (explosions, tree feller tools, machines), not only when a player breaks a log

### Fixed
* Fixed tick times climbing after breaking many logs, for example with a chainsaw or a builder (#17)
* Leaves are no longer scanned from every broken log, and unloaded chunks are no longer loaded to find them
* Other mods are no longer sent a break event for every decaying leaf
* Leaf break sounds and particles play less often, so large trees are less noisy

# Accelerated Decay Changelog

# Accelerated Decay Changelog

## [69.0.0]

### Changed

- Backported to 1.16.5 thanks to [@Kasualix](https://github.com/Kasualix)
