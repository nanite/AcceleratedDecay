## [18.2.1]

### Changed
* Architectury API is no longer required
* Leaves now decay however their tree is removed (explosions, tree feller tools, machines), not only when a player breaks a log

### Fixed
* Fixed tick times climbing after breaking many logs, for example with a chainsaw or a builder (#17)
* Leaves are no longer scanned from every broken log, and unloaded chunks are no longer loaded to find them
* Other mods are no longer sent a break event for every decaying leaf
* Leaf break sounds and particles play less often, so large trees are less noisy

# Accelerated Decay Changelog

## [0.1.3]

### Fixed

- Added protection around clients being able to call server events
