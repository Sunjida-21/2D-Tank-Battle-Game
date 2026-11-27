# 2D Tank Battle Game

A Java Swing two-player desktop arcade game based on a CSE 222 Object Oriented Programming group presentation at Daffodil International University. This is a reconstructed implementation, not the recovered original source code.

## Features
- Local two-player mode and UDP multiplayer on a trusted local network
- Top-down battlefield, river, bridge, rocks and tree cover
- Health bars, projectiles, collision detection and win screen
- Start, settings, exit and sound toggle (host/local hit beep)

## Requirements and running
Install JDK 17 or newer. Open this folder in IntelliJ IDEA, set the project SDK to JDK 17+, mark `src` as Sources Root if needed, and run `Main.java`.

Alternatively, from the project folder:

```sh
javac -d out src/*.java
java -cp out Main
```

On Windows, double-click `run.bat` after installing the JDK and ensuring Java is on PATH.

## Controls
| Action | Player 1 / UDP player | Local Player 2 |
|---|---|---|
| Move | W A S D | Arrow keys |
| Fire | Space | Enter |
| Menu | Esc | Esc |
| Local rematch | R | R |

## UDP multiplayer
One player selects HOST; the other selects JOIN and enters the host's local IP address. Use UDP port 5050 on a trusted LAN. For testing on one machine, open two instances and use 127.0.0.1. The host runs the game simulation and sends snapshots; the client sends input. No authentication or encryption is implemented, so do not expose this demo to the internet. Restart a network match by returning both players to the menu and reconnecting.

## Source files
- `Main.java`: window and menu
- `GamePanel.java`: keyboard input, rendering and game loop
- `GameState.java`: simulation, collisions and serialization
- `Tank.java`: player entity
- `Projectile.java`: arcade projectile entity
- `Network.java`: UDP transport

## Tests
```sh
javac -d out src/*.java tests/*.java
java -cp out SmokeTest
```

## Team (as listed in the presentation)
Ibrahim Walid Khan, Khadija Tul Kobra Keya, Sanjida Mahamud Sinty.

## Reconstruction notes
Original art and game source were unavailable. Graphics are drawn using Java2D; controls, damage, map geometry and protocol are reconstruction choices. Accounts, purchases, progression, desert and winter maps were future concepts and are not implemented. The lab report contains Java practice exercises rather than game source. Compilation and automated simulation/UDP loopback tests were performed; graphical play and two-device LAN behavior have not been manually verified.
