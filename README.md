<div align="center">
  <h1>Juca FSM — Autonomous Agent Simulation</h1>
   <p>
    <img src="https://img.shields.io/badge/Java-74070D?style=for-the-badge&logo=openjdk&logoColor=FCF7E9" alt="Java" />
    <img src="https://img.shields.io/badge/Game_AI-46462A?style=for-the-badge" alt="Game AI" />
    <img src="https://img.shields.io/badge/Finite_State_Machine-240B0C?style=for-the-badge&logoColor=F3E3B2" alt="FSM" />
    <img src="https://img.shields.io/badge/Autonomous_Agent-74070D?style=for-the-badge" alt="Autonomous Agent" />
  </p>
</div>

---

### Overview

An academic **Game AI** project developed for the *Artificial Intelligence and Illusion of Intelligence in Games* course at PUCPR, demonstrating how an autonomous character (**Juca**) regulates its daily routine using a **Finite State Machine (FSM)**.

Over a **30-tick simulation loop** (1 second per cycle), Juca monitors internal physiological thresholds—**Hunger** (`hunger`) and **Fatigue** (`fatigue`)—and dynamically switches behaviors to survive and stay productive.

---

### State Machine Architecture

The agent operates across three core states defined in `enum State`, updating attributes per tick before evaluating transition conditions[cite: 34]:

| State | Behavior (Per Tick) | Transition Rules |
| :--- | :--- | :--- |
| **`working`** | `hunger += 2`, `fatigue += 5` | • If `fatigue > 50` → switches to **`sleeping`**<br>• Else if `hunger > 10` → switches to **`eating`**[cite: 34] |
| **`eating`** | `hunger -= 5` | • When `hunger <= 0` → returns to **`working`**[cite: 34] |
| **`sleeping`** | `hunger += 1`, `fatigue -= 10` | • When `fatigue <= 0` → returns to **`working`** (or **`eating`** if not hungry)[cite: 34] |

---

### How to Build & Run

**Using Visual Studio Code (Recommended):**
1. Open the project root folder in VS Code.
2. Open `src/JucaFMS.java`[cite: 34, 35].
3. Click the **Run** button in the top-right corner of the editor.

**Using the Terminal:**
~~~bash
# Compile the source file
javac -d bin src/JucaFMS.java

# Run the simulation
java -cp bin JucaFMS
~~~

---

### Console Output Example

During execution, each tick logs the active action, current attribute levels, and state transition triggers:

~~~text
Hora de ir para o trabalho!
------------------------------
Trabalhando...
Fome: 2
Cansaço: 5
------------------------------
...
Bateu uma fome...
Comendo...
Fome: 7
Cansaço: 30
~~~

---

<div align="center">
  <sub>Part of <a href="https://github.com/gaiakaa"><strong>gaiakaa</strong></a>'s Game AI & Systems portfolio</sub>
</div>
