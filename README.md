# Virtual World Simulator

A graphical virtual world simulator developed in **Java** as part of an **Object-Oriented Programming** course. The application simulates a two-dimensional world populated by different species of animals and plants, each with its own characteristics, behaviors, and interaction rules.
The game is turn-based, with organisms interacting according to their strength, initiative, and species-specific rules. The player can control a human character, influence its movements, and use a special ability.

![Project screenshot](src/projekt/simulation.png)

## Technologies and Concepts
* **Language:** Java
* **GUI Framework:** Java Swing
* **Programming Paradigm:** Object-Oriented Programming
* **Core Concepts:** Abstract classes, inheritance, polymorphism, encapsulation, and method overriding
* **File Handling:** Saving and loading the world state


## Key Features
* **Turn-Based Simulation:** Advances the world one turn at a time, executing actions in order of organism initiative and age.
* **Graphical User Interface:** Displays the world as a grid using Java Swing components, allowing the player to interact with the application through buttons, menus, and keyboard input.
* **Animal Behavior:** Implements movement, combat, reproduction, and species-specific abilities.
* **Plant Behavior:** Supports plant spreading and interactions with animals, including poisonous and beneficial effects.
* **Player-Controlled Character:** Allows the player to control the human character using the arrow keys.
* **Special Ability with Cooldown:** Allows the player to activate a unique ability that remains active for five consecutive turns. After it expires, the ability enters a five-turn cooldown before it can be activated again.
* **Collision Handling:** Resolves encounters between organisms according to their individual characteristics and interaction rules.
* **World State Management:** Supports saving and loading the simulation state from a file, if implemented.



## Organisms
### Animals
The world contains several animal species with different strengths, initiative values, and special behaviors.
| Animal | Strength | Initiative | Special Behavior |
|---|---:|---:|---|
| Wolf | 9 | 5 | Standard movement and combat |
| Sheep | 4 | 4 | Standard movement and combat |
| Fox | 3 | 7 | Avoids moving onto cells occupied by stronger organisms |
| Turtle | 2 | 1 | Has a 75% chance of remaining in place and can repel weaker attacks |
| Antelope | 4 | 4 | Can move two cells and has a 50% chance of escaping combat |
| Human | 5 | 4 | Player-controlled movement and a special ability |

### Plants
Plants remain stationary and can spread to neighboring cells. Their effects vary by species.
* **Grass:** A basic plant with no special effects.
* **Dandelion:** Makes three attempts to spread during a single turn.
* **Guarana:** Increases the strength of an animal that consumes it by 3.
* **Deadly Nightshade:** Kills an animal that consumes it.
* **Sosnowsky's Hogweed:** Kills nearby animals and poisons animals that consume it


## Simulation Rules
* Each organism occupies exactly one cell, and no cell can contain more than one organism at a time.
* Animals move according to their initiative, with older organisms acting first when initiative values are equal.
* Organisms interact through species-specific collision rules.
* Animals of the same species can reproduce when they meet.
* Plants can spread to neighboring cells according to their individual rules.
* The human character moves in the direction selected by the player.
* The human's special ability remains active for five consecutive turns and cannot be activated again during the following five-turn cooldown.
* Events occurring during the simulation are displayed in the console.







## How to Run

1. Clone or download the repository.
2. Open the project in a Java IDE, such as IntelliJ IDEA or Eclipse.
3. Ensure that the required Java Development Kit (JDK) is installed.
4. Build and run the application by executing the main class.

If the project uses a standard command-line build and has no external dependencies, it can also be compiled using `javac`. The exact commands depend on the project's source file structure.

