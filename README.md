# Interactive Deterministic Turing Machine Simulator

## Project Info

- Course: COSC 352 - Organization of Programming Languages
- Assignment: Final Capstone Project
- Student: Anaya M. Efferson
- University: Morgan State University
- Programming Language: Java
- Interface: Command-Line Interface (CLI)
- Regular Expression: a*b*

## 1. Project Overview

The Interactive Deterministic Turing Machine Simulator is a
Java-based application that demonstrates the operation of a
deterministic Turing Machine.

The simulator recognizes the regular expression a*b*, which
represents zero or more occurrences of the character a followed
by zero or more occurrences of the character b.

The application allows users to enter an input string, observe
individual machine transitions, inspect the tape and tape head,
and execute the machine until it reaches an accepting or
rejecting state.

The project demonstrates formal language recognition,
deterministic computation, state transitions, input validation,
and interactive software development.

---

## 2. Project Objectives

- Implement a deterministic Turing Machine using Java.
- Recognize strings belonging to the regular language a*b*.
- Display the current tape configuration.
- Display the current state and tape head position.
- Display the active and previously executed transition rules.
- Support individual step-by-step execution.
- Support automatic execution until the machine halts.
- Validate user input before execution.
- Enforce tape capacity and execution limits.
- Verify machine behavior through automated testing.
- Provide build and execution instructions for macOS.

---

## 3. Regular Language

Regular Expression:

    a*b*

Formal Language:

    L = { a^m b^n | m >= 0 and n >= 0 }

The language contains all strings consisting of zero or more
a characters followed by zero or more b characters.

Once the machine encounters a b, any subsequent a causes
the machine to reject the input.

### Accepted Examples

| Input | Result |
|-------|--------|
| Empty string | Accepted |
| a | Accepted |
| b | Accepted |
| aaa | Accepted |
| bbb | Accepted |
| ab | Accepted |
| aaabb | Accepted |
| aaaaabbbbb | Accepted |

### Rejected Examples

| Input | Result |
|-------|--------|
| ba | Rejected |
| aba | Rejected |
| bba | Rejected |
| abab | Rejected |
| aaabba | Rejected |

Inputs containing characters outside the input alphabet
are blocked by input validation before machine execution.

---

## 4. Formal Definition

The deterministic Turing Machine is defined by the
following seven-tuple:

    M = (Q, Sigma, Gamma, delta, q0, q_accept, q_reject)

### Q: Set of States

    Q = {q0, q1, q_accept, q_reject}

| State | Description |
|-------|-------------|
| q0 | Initial state that processes a characters |
| q1 | State that processes b characters |
| q_accept | Accepting and halting state |
| q_reject | Rejecting and halting state |

### Sigma: Input Alphabet

    Sigma = {a, b}

Only lowercase a and b are valid input characters.

### Gamma: Tape Alphabet

    Gamma = {a, b, _}

The underscore character represents a blank tape cell.

### Delta: Transition Function

    delta: (Q - {q_accept, q_reject}) x Gamma
           -> Q x Gamma x {L, R, S}

The transition function determines the next state,
the symbol written to the tape, and the direction
of tape head movement.

### Initial State

    q0

### Accept State

    q_accept

### Reject State

    q_reject

### Tape Head Movement

| Symbol | Meaning |
|--------|---------|
| L | Move one cell to the left |
| R | Move one cell to the right |
| S | Stay in the current cell |

The machine supports all three movement directions.
However, this particular language requires only
rightward and stationary movements.

---

## 5. Transition Table

| Current State | Read | Next State | Write | Movement |
|---------------|------|------------|-------|----------|
| q0 | a | q0 | a | R |
| q0 | b | q1 | b | R |
| q0 | _ | q_accept | _ | S |
| q1 | b | q1 | b | R |
| q1 | a | q_reject | a | S |
| q1 | _ | q_accept | _ | S |

### Mathematical Transition Rules

    delta(q0, a) = (q0, a, R)
    delta(q0, b) = (q1, b, R)
    delta(q0, _) = (q_accept, _, S)

    delta(q1, b) = (q1, b, R)
    delta(q1, a) = (q_reject, a, S)
    delta(q1, _) = (q_accept, _, S)

The machine is deterministic because each combination
of a nonhalting state and tape symbol has exactly one
defined transition.

Neither q_accept nor q_reject has outgoing transitions.

---

## 6. State Transition Diagram

```mermaid
stateDiagram-v2
    direction LR

    state "q0" as q0
    state "q1" as q1
    state "q_accept" as q_accept
    state "q_reject" as q_reject

    [*] --> q0

    q0 --> q0: a / a, R
    q0 --> q1: b / b, R
    q0 --> q_accept: _ / _, S

    q1 --> q1: b / b, R
    q1 --> q_accept: _ / _, S
    q1 --> q_reject: a / a, S
```

Transition Label Format:

    Read Symbol / Write Symbol, Movement

The diagram illustrates all six deterministic
transition rules.

The initial state is q0. The states q_accept and
q_reject are terminal states.

---

## 7. System Architecture

The project uses an object-oriented Java architecture
consisting of three primary application classes and
one automated testing class.

### Main.java

Responsible for:

- Displaying the welcome screen.
- Managing the main menu.
- Collecting user input.
- Displaying machine information.
- Managing execution modes.
- Displaying execution reports.
- Handling input validation messages.
- Allowing users to reset or exit the simulator.

### TuringMachine.java

Responsible for:

- Initializing the machine states.
- Creating the transition table.
- Validating input strings.
- Managing the tape.
- Tracking the tape head position.
- Executing individual transitions.
- Tracking the current state.
- Enforcing execution limits.
- Detecting acceptance and rejection.
- Displaying machine configurations.

### Transition.java

Responsible for:

- Representing an individual transition rule.
- Storing the destination state.
- Storing the symbol to write.
- Storing the movement direction.
- Validating transition properties.

### TuringMachineTest.java

Responsible for:

- Automated testing of accepted inputs.
- Automated testing of rejected inputs.
- Input validation testing.
- Input length boundary testing.
- Transition rule verification.
- Tape boundary testing.
- Machine behavior testing.
- Generating a final testing report.

---

## 8. Project File Structure

    TuringMachineSimulator/
    |
    |-- Main.java
    |-- TuringMachine.java
    |-- Transition.java
    |-- TuringMachineTest.java
    |-- README.md
    |-- build.sh
    |-- run.sh
    |-- .gitignore

---

## 9. Software Requirements

- Java Development Kit (JDK) 17 or later.
- Terminal or command-line interface.
- macOS for the required submission environment.
- Windows or Linux may also be used for manual
  compilation and execution.

No external Java libraries, databases, frameworks,
or package managers are required.

The project uses standard Java libraries.

---

## 10. Installation and Execution on macOS

### Step 1: Verify Java Installation

Open Terminal and execute:

```bash
java -version
javac -version
```

Java 17 or later is recommended.

### Step 2: Navigate to the Project Directory

Extract the submitted project archive and navigate
to the extracted project folder.

```bash
cd TuringMachineSimulator
```

Adjust the directory path if the project was
extracted to a different location.

### Step 3: Grant Script Permissions

```bash
chmod +x build.sh run.sh
```

### Step 4: Build the Project

```bash
./build.sh
```

### Step 5: Run the Simulator

```bash
./run.sh
```

The interactive Turing Machine simulator will
display its main menu.

### Alternative Manual Compilation

The project can also be compiled directly using:

```bash
javac Main.java TuringMachine.java Transition.java TuringMachineTest.java
```

Run the simulator:

```bash
java Main
```

Run the automated testing suite:

```bash
java TuringMachineTest
```

---

## 11. User Instructions

### Main Menu

    [1] Enter a new input string
    [2] Display transition table
    [3] Display machine information
    [4] Display system limitations
    [5] Exit simulator

Select option 1 to begin a new simulation.

### Input Setup

The simulator displays the following information:

- Supported regular expression: a*b*
- Input alphabet: a and b
- Minimum input length: 0 characters
- Maximum input length: 100 characters
- Initial state: q0
- Initial tape head position: 0

Press Enter without typing any characters to test
the empty string.

Type :back to return to the main menu.

### Execution Menu

    [1] Execute one transition
    [2] Run to completion
    [3] Display current tape
    [4] Reset current input
    [5] Return to main menu

### Automatic Execution Menu

    [1] Detailed execution
    [2] Summary execution
    [3] Animated execution
    [4] Cancel and return

---

## 12. Execution Modes

### Single-Step Execution

Executes exactly one transition at a time.

After each transition, the simulator displays:

- Current tape configuration.
- Current state.
- Tape head position.
- Current tape symbol.
- Number of executed transitions.
- Last executed transition.
- Active transition rule.
- Explanation of the next action.
- Current machine status.

### Detailed Automatic Execution

Executes the machine until it halts and displays
every intermediate tape configuration.

### Summary Automatic Execution

Executes the machine until it halts and displays
the final tape configuration and execution report.

### Animated Automatic Execution

Displays each transition with a 300-millisecond
delay between nonfinal steps.

This mode allows users to observe the progression
of the machine more easily.

---

## 13. Example Execution: Accepted Input

Input:

    aaabb

Initial Configuration:

    State: q0
    Head Position: 0
    Step Count: 0

    Tape: [a][a][a][b][b][_]
           ^

Execution Trace:

| Step | Current State | Head Position | Current Symbol |
|------|---------------|---------------|----------------|
| 0 | q0 | 0 | a |
| 1 | q0 | 1 | a |
| 2 | q0 | 2 | a |
| 3 | q0 | 3 | b |
| 4 | q1 | 4 | b |
| 5 | q1 | 5 | _ |
| 6 | q_accept | 5 | _ |

Final Result:

    Result: ACCEPTED
    Final State: q_accept
    Total Steps: 6
    Final Head Position: 5
    Reason: Input matches a*b*.

---

## 14. Example Execution: Rejected Input

Input:

    aba

Initial Configuration:

    State: q0
    Head Position: 0
    Step Count: 0

    Tape: [a][b][a][_]
           ^

Execution Trace:

| Step | Current State | Head Position | Current Symbol |
|------|---------------|---------------|----------------|
| 0 | q0 | 0 | a |
| 1 | q0 | 1 | b |
| 2 | q1 | 2 | a |
| 3 | q_reject | 2 | a |

Final Result:

    Result: REJECTED
    Final State: q_reject
    Total Steps: 3
    Final Head Position: 2
    Reason: An 'a' appeared after a 'b'.

---

## 15. Input Validation

The simulator validates all input before loading it
onto the tape.

The following inputs are not permitted:

- Uppercase letters.
- Numbers.
- Spaces.
- Tabs.
- Special characters.
- Blank tape symbols entered as input.
- Null input.
- Strings exceeding 100 characters.

Example:

    Enter your input string: abc

    INPUT ERROR: Invalid symbol 'c' at position 3.
    Only lowercase a and b are allowed.

The simulator allows the user to enter a new string
after an input validation error.

Invalid input does not overwrite an existing machine
configuration.

A string containing only valid alphabet symbols may
still be rejected by the Turing Machine if it does
not follow the required regular expression.

---

## 16. System Constraints and Limitations

| Constraint | Implementation |
|------------|----------------|
| Minimum input length | 0 characters |
| Maximum input length | 100 characters |
| Maximum tape capacity | 256 cells |
| Maximum execution steps | 1,000 |
| Maximum transitions for valid input | 101 |
| Number of tapes | 1 |
| Number of tape heads | 1 |
| Number of states | 4 |
| Number of transition rules | 6 |
| Visible tape window | 12 cells |
| Animation delay | 300 milliseconds |
| Input alphabet | a, b |
| Tape alphabet | a, b, _ |
| Initial state | q0 |
| Initial head position | 0 |
| Machine type | Deterministic |

### Tape Limitations

The simulator uses a fixed-size character array
containing 256 tape cells.

The tape head cannot move beyond the left or right
boundary of the allocated tape.

Although a theoretical Turing Machine has an
unbounded tape, this implementation uses a finite
tape to enforce practical memory limitations.

### Execution Limitations

The simulator enforces a maximum of 1,000
executed transitions.

The current transition rules guarantee that every
valid input halts within 101 transitions.

Therefore, the 1,000-step limit serves as a defensive
execution safeguard rather than a limit normally
reached by this particular machine.

### Deterministic Limitations

The simulator does not support:

- Nondeterministic transition rules.
- Multiple tape heads.
- Multiple tapes.
- User-defined transition rules.
- Arbitrary regular expressions.
- Infinite tape capacity.
- Execution beyond a halting state.

Duplicate transition rules are prevented.

The simulator is specifically designed to recognize
the regular expression a*b*.

---

## 17. Automated Testing

The project includes a standalone automated testing
suite written in Java.

To compile and execute the tests:

```bash
javac Main.java TuringMachine.java Transition.java TuringMachineTest.java
java TuringMachineTest
```

### Test Coverage

| Test Category | Number of Tests |
|---------------|-----------------|
| Accepted input tests | 8 |
| Rejected input tests | 6 |
| Input validation tests | 9 |
| Input length boundary tests | 5 |
| Transition rule tests | 6 |
| Machine behavior tests | 13 |
| Total | 47 |

### Testing Results

    Total Tests : 47
    Passed      : 47
    Failed      : 0
    Success Rate: 100.00%

    ALL AUTOMATED TESTS PASSED.

The automated testing suite verifies:

- Correct acceptance of valid language strings.
- Correct rejection of nonmatching strings.
- Rejection of invalid input characters.
- Acceptance of the empty string.
- Acceptance of a 100-character valid input.
- Blocking of a 101-character input.
- Correct transition rule definitions.
- Correct state changes.
- Correct tape head movement.
- Correct machine reset behavior.
- Prevention of execution after halting.
- Left and right tape boundary protection.
- Preservation of machine configuration after
  invalid input.
- Correct configured system limitations.

The 1,000-step safety limit is verified as a
configured constant. Normal valid inputs cannot
reach this limit.

---

## 18. Computational Complexity

### Time Complexity

    O(n)

The Turing Machine processes the input from left
to right.

For an accepted input containing n characters,
the machine executes n + 1 transitions.

The additional transition occurs when the machine
reads the blank symbol following the input.

A rejected input may halt before processing the
entire string.

### Space Complexity

The implementation allocates a fixed-size tape
containing 256 characters.

Therefore, the implemented tape allocation uses
constant space:

    O(1)

If the tape capacity were dynamically expanded
according to input length, tape storage would
require O(n) space.

### Execution Timing

The automatic execution report displays elapsed
execution time in milliseconds.

Reported timing includes display overhead and,
when applicable, animation delays.

It is not intended to represent an isolated
benchmark of the transition engine.

---

## 19. Error Handling and Reliability

The simulator includes defensive programming
techniques to prevent unexpected behavior.

These techniques include:

- Input alphabet validation.
- Input length validation.
- Transition property validation.
- Duplicate transition prevention.
- Tape boundary protection.
- Execution step limits.
- Halting state protection.
- Invalid menu option handling.
- Execution cancellation.
- Handling of interrupted animation.
- Preservation of valid machine configurations
  when invalid input is provided.

The application does not execute user input as
Java source code or operating system commands.

---

## 20. Development Environment

The project was developed using:

- Java.
- Visual Studio Code.
- Windows.
- Standard Java Development Kit tools.

The application was designed to be portable across
operating systems using standard Java libraries.

Shell scripts are provided for compilation and
execution on macOS.

The automated tests were successfully executed
during development on Windows. Native macOS
execution has not yet been independently verified.

---

## 21. Future Improvements

Potential improvements include:

- A graphical user interface.
- Custom transition rule configuration.
- Support for additional regular expressions.
- Dynamic tape expansion.
- Multiple tape visualization.
- Exportable execution histories.
- Interactive state transition diagrams.
- Adjustable animation speed.
- Additional Turing Machine configurations.

These improvements are outside the scope of the
current implementation.

---

## 22. Conclusion

The Interactive Deterministic Turing Machine
Simulator successfully demonstrates the principles
of deterministic computation and formal language
recognition.

The application recognizes the regular expression
a*b* using a four-state Turing Machine with six
deterministic transition rules.

The simulator provides interactive tape
visualization, step-by-step execution, automatic
execution, input validation, and system
limitations.

All 47 automated tests passed during development,
demonstrating correct behavior across accepted
inputs, rejected inputs, invalid inputs, transition
rules, boundary conditions, and machine operations.

This project demonstrates the practical application
of programming language concepts, automata theory,
object-oriented programming, software testing,
and computational problem-solving.

---

## Student
Anaya M. Efferson

Morgan State University

COSC 352 - Organization of Programming Languages

Final Capstone Project

