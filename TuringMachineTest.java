public class TuringMachineTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("TURING MACHINE AUTOMATED TEST SUITE");
        System.out.println("COSC 352 - Final Capstone Project");
        System.out.println("Regular Expression: a*b*");
        System.out.println("========================================");

        // SECTION 1: Accepted strings

        printSection("ACCEPTED INPUT TESTS");

        testInput("Empty string", "", true, 1);
        testInput("Single a", "a", true, 2);
        testInput("Single b", "b", true, 2);
        testInput("Only a characters", "aaaa", true, 5);
        testInput("Only b characters", "bbbb", true, 5);
        testInput("Simple valid string", "ab", true, 3);
        testInput("Multiple a and b", "aaabb", true, 6);
        testInput("Longer valid string", "aaaaabbbbb", true, 11);

        // SECTION 2: Rejected strings

        printSection("REJECTED INPUT TESTS");

        testInput("b before a", "ba", false, 2);
        testInput("a after b", "aba", false, 3);
        testInput("Multiple b before a", "bba", false, 3);
        testInput("Alternating characters", "abab", false, 3);
        testInput("Invalid ordering", "aaabba", false, 6);
        testInput("Repeated invalid ordering", "bbaa", false, 3);

        // SECTION 3: Invalid input

        printSection("INPUT VALIDATION TESTS");

        testInvalidInput("Invalid letter", "abc");
        testInvalidInput("Uppercase letters", "ABC");
        testInvalidInput("Numeric characters", "123");
        testInvalidInput("Space character", "a b");
        testInvalidInput("Special character", "ab#");
        testInvalidInput("Reserved blank symbol", "ab_");
        testInvalidInput("At symbol", "a@b");
        testInvalidInput("Tab character", "a\tb");
        testInvalidInput("Null input", null);

        // SECTION 4: Input length boundaries

        printSection("INPUT LENGTH BOUNDARY TESTS");

        testInput(
                "99-character input",
                "a".repeat(99),
                true,
                100);

        testInput(
                "100-character maximum input",
                "a".repeat(100),
                true,
                101);

        testInvalidInput(
                "101-character oversized input",
                "a".repeat(101));

        testInput(
                "100-character mixed input",
                "a".repeat(50) + "b".repeat(50),
                true,
                101);

        testInput(
                "100-character rejected input",
                "b".repeat(99) + "a",
                false,
                100);

        // SECTION 5: Transition rules

        printSection("TRANSITION RULE TESTS");

        testTransition(
                "q0 reads a",
                "q0", 'a', "q0", 'a', 'R');

        testTransition(
                "q0 reads b",
                "q0", 'b', "q1", 'b', 'R');

        testTransition(
                "q0 reads blank",
                "q0", '_', "q_accept", '_', 'S');

        testTransition(
                "q1 reads b",
                "q1", 'b', "q1", 'b', 'R');

        testTransition(
                "q1 reads a",
                "q1", 'a', "q_reject", 'a', 'S');

        testTransition(
                "q1 reads blank",
                "q1", '_', "q_accept", '_', 'S');

        // SECTION 6: Machine behavior

        printSection("MACHINE BEHAVIOR TESTS");

        testInitialConfiguration();
        testSingleStep();
        testStateChange();
        testReset();
        testHaltProtection();
        testRejectHaltProtection();
        testLeftTapeBoundary();
        testRightTapeBoundary();
        testInvalidTapeSymbol();
        testInvalidDirection();
        testInvalidInputPreservesConfiguration();
        testHaltingStatesHaveNoTransitions();
        testSystemLimits();

        // SECTION 7: Final results

        printResults();
    }

    // Test accepted and rejected strings

    private static void testInput(
            String name,
            String input,
            boolean expectedAccepted,
            int expectedSteps) {

        try {

            TuringMachine machine = new TuringMachine();

            machine.loadInput(input);

            int attempts = 0;

            while (!machine.isHalted()
                    && attempts < TuringMachine.MAX_STEPS) {

                machine.step();
                attempts++;
            }

            boolean correctResult = expectedAccepted
                    ? machine.isAccepted()
                    : machine.isRejected();

            boolean success =
                    machine.isHalted()
                    && correctResult
                    && machine.getStepCount() == expectedSteps;

            recordResult(name, success);

        } catch (Exception e) {

            recordFailure(name, e.getMessage());
        }
    }

    // Test invalid input handling

    private static void testInvalidInput(
            String name,
            String input) {

        try {

            TuringMachine machine = new TuringMachine();

            machine.loadInput(input);

            recordResult(name, false);

        } catch (IllegalArgumentException e) {

            recordResult(name, true);

        } catch (Exception e) {

            recordFailure(name, e.getMessage());
        }
    }

    // Verify individual transition rules

    private static void testTransition(
            String name,
            String state,
            char readSymbol,
            String expectedState,
            char expectedWrite,
            char expectedDirection) {

        try {

            TuringMachine machine = new TuringMachine();

            Transition transition =
                    machine.getTransition(state, readSymbol);

            boolean success =
                    transition != null
                    && transition.getNextState()
                            .equals(expectedState)
                    && transition.getWriteSymbol()
                            == expectedWrite
                    && transition.getDirection()
                            == expectedDirection;

            recordResult(name, success);

        } catch (Exception e) {

            recordFailure(name, e.getMessage());
        }
    }

    // Verify the starting configuration

    private static void testInitialConfiguration() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("ab");

        boolean success =
                machine.getCurrentState().equals("q0")
                && machine.getHeadPosition() == 0
                && machine.getStepCount() == 0
                && machine.readSymbol() == 'a'
                && machine.getInputLength() == 2
                && !machine.isHalted();

        recordResult("Initial machine configuration", success);
    }

    // Verify one transition

    private static void testSingleStep() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("aab");

        boolean executed = machine.step();

        boolean success =
                executed
                && machine.getCurrentState().equals("q0")
                && machine.getHeadPosition() == 1
                && machine.getStepCount() == 1
                && machine.readSymbol() == 'a';

        recordResult("Single-step execution", success);
    }

    // Verify transition from q0 to q1

    private static void testStateChange() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("ab");

        machine.step();
        machine.step();

        boolean success =
                machine.getCurrentState().equals("q1")
                && machine.getHeadPosition() == 2
                && machine.getStepCount() == 2
                && machine.readSymbol() == '_';

        recordResult("State change from q0 to q1", success);
    }

    // Verify resetting the machine

    private static void testReset() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("aaabb");

        machine.step();
        machine.step();

        machine.loadInput("aaabb");

        boolean success =
                machine.getCurrentState().equals("q0")
                && machine.getHeadPosition() == 0
                && machine.getStepCount() == 0
                && machine.readSymbol() == 'a'
                && !machine.isHalted();

        recordResult("Machine reset", success);
    }

    // Prevent execution after acceptance

    private static void testHaltProtection() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("a");

        machine.step();
        machine.step();

        int originalSteps = machine.getStepCount();
        int originalHead = machine.getHeadPosition();

        boolean executed = machine.step();

        boolean success =
                machine.isAccepted()
                && machine.isHalted()
                && !executed
                && machine.getStepCount() == originalSteps
                && machine.getHeadPosition() == originalHead;

        recordResult("Accept-state halt protection", success);
    }

    // Prevent execution after rejection

    private static void testRejectHaltProtection() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("ba");

        machine.step();
        machine.step();

        int originalSteps = machine.getStepCount();

        boolean executed = machine.step();

        boolean success =
                machine.isRejected()
                && machine.isHalted()
                && !executed
                && machine.getStepCount() == originalSteps;

        recordResult("Reject-state halt protection", success);
    }

    // Prevent movement beyond the left boundary

    private static void testLeftTapeBoundary() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("a");

        try {

            machine.moveHead('L');

            recordResult("Left tape boundary protection", false);

        } catch (IllegalStateException e) {

            recordResult(
                    "Left tape boundary protection",
                    machine.getHeadPosition() == 0);
        }
    }

    // Prevent movement beyond the right boundary

    private static void testRightTapeBoundary() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("");

        for (int i = 0;
                i < TuringMachine.MAX_TAPE_SIZE - 1;
                i++) {

            machine.moveHead('R');
        }

        try {

            machine.moveHead('R');

            recordResult("Right tape boundary protection", false);

        } catch (IllegalStateException e) {

            recordResult(
                    "Right tape boundary protection",
                    machine.getHeadPosition()
                            == TuringMachine.MAX_TAPE_SIZE - 1);
        }
    }

    // Prevent unsupported tape symbols

    private static void testInvalidTapeSymbol() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("a");

        try {

            machine.writeSymbol('x');

            recordResult("Invalid tape symbol protection", false);

        } catch (IllegalArgumentException e) {

            recordResult(
                    "Invalid tape symbol protection",
                    machine.readSymbol() == 'a');
        }
    }

    // Prevent unsupported movement directions

    private static void testInvalidDirection() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("a");

        try {

            machine.moveHead('X');

            recordResult("Invalid movement direction", false);

        } catch (IllegalArgumentException e) {

            recordResult(
                    "Invalid movement direction",
                    machine.getHeadPosition() == 0);
        }
    }

    // Invalid input should not overwrite existing configuration

    private static void testInvalidInputPreservesConfiguration() {

        TuringMachine machine = new TuringMachine();

        machine.loadInput("ab");
        machine.step();

        try {

            machine.loadInput("abc");

            recordResult(
                    "Invalid input preserves configuration",
                    false);

        } catch (IllegalArgumentException e) {

            boolean success =
                    machine.getCurrentState().equals("q0")
                    && machine.getHeadPosition() == 1
                    && machine.getStepCount() == 1
                    && machine.getInputLength() == 2
                    && machine.readSymbol() == 'b';

            recordResult(
                    "Invalid input preserves configuration",
                    success);
        }
    }

    // Verify that halting states have no outgoing transitions

    private static void testHaltingStatesHaveNoTransitions() {

        TuringMachine machine = new TuringMachine();

        boolean success = true;

        char[] symbols = {'a', 'b', '_'};

        for (char symbol : symbols) {

            if (machine.getTransition("q_accept", symbol) != null
                    || machine.getTransition(
                            "q_reject", symbol) != null) {

                success = false;
            }
        }

        recordResult(
                "Halting states have no outgoing transitions",
                success);
    }

    // Verify configured system limits

    private static void testSystemLimits() {

        boolean success =
                TuringMachine.MAX_INPUT_LENGTH == 100
                && TuringMachine.MAX_TAPE_SIZE == 256
                && TuringMachine.MAX_STEPS == 1000
                && TuringMachine.BLANK == '_'
                && TuringMachine.INITIAL_STATE.equals("q0")
                && TuringMachine.ACCEPT_STATE.equals("q_accept")
                && TuringMachine.REJECT_STATE.equals("q_reject");

        recordResult("Configured system limitations", success);
    }

    // Print section headings

    private static void printSection(String title) {

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println(title);
        System.out.println("----------------------------------------");
    }

    // Record individual test results

    private static void recordResult(
            String name,
            boolean success) {

        if (success) {

            passed++;

            System.out.println("[PASS] " + name);

        } else {

            failed++;

            System.out.println("[FAIL] " + name);
        }
    }

    // Record unexpected errors

    private static void recordFailure(
            String name,
            String message) {

        failed++;

        System.out.println("[FAIL] " + name);
        System.out.println("       Error: " + message);
    }

    // Print the final testing report

    private static void printResults() {

        int total = passed + failed;

        double percentage = total == 0
                ? 0
                : (passed * 100.0) / total;

        System.out.println();
        System.out.println("========================================");
        System.out.println("          FINAL TESTING REPORT");
        System.out.println("========================================");

        System.out.println("Total Tests : " + total);
        System.out.println("Passed      : " + passed);
        System.out.println("Failed      : " + failed);

        System.out.printf(
                "Success Rate: %.2f%%%n",
                percentage);

        System.out.println("----------------------------------------");

        if (failed == 0) {

            System.out.println("ALL AUTOMATED TESTS PASSED.");

        } else {

            System.out.println("SOME TESTS FAILED.");
            System.out.println("Review the failed tests above.");
        }

        System.out.println("========================================");

        if (failed > 0) {
            System.exit(1);
        }
    }
}
