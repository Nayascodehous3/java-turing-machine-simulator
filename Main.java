import java.util.Scanner;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);

    private static final TuringMachine machine =
            new TuringMachine();

    private static final int ANIMATION_DELAY = 300;

    // 1. Main program
    public static void main(String[] args) {

        displayWelcome();

        boolean running = true;

        while (running) {

            displayMainMenu();

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    enterInput();
                    break;

                case "2":
                    machine.displayTransitionTable();
                    break;

                case "3":
                    displayMachineInformation();
                    break;

                case "4":
                    displayLimitations();
                    break;

                case "5":
                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid option. Please select 1-5.");
            }
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("Thank you for using the simulator!");
        System.out.println("Program terminated successfully.");
        System.out.println("========================================");

        scanner.close();
    }

    // 2. Welcome screen
    private static void displayWelcome() {

        System.out.println("========================================");
        System.out.println("INTERACTIVE TURING MACHINE SIMULATOR");
        System.out.println("COSC 352 - Final Capstone Project");
        System.out.println("========================================");

        System.out.println("Regular Expression: a*b*");
        System.out.println("Machine Type: Deterministic");
        System.out.println("Input Alphabet: a, b");
        System.out.println("Blank Symbol: _");
        System.out.println("Input Length: 0-100 characters");
        System.out.println("Initial State: q0");

        System.out.println("========================================");
    }

    // 3. Main menu
    private static void displayMainMenu() {

        System.out.println();
        System.out.println("============== MAIN MENU ==============");

        System.out.println("[1] Enter a new input string");
        System.out.println("[2] Display transition table");
        System.out.println("[3] Display machine information");
        System.out.println("[4] Display system limitations");
        System.out.println("[5] Exit simulator");

        System.out.println("========================================");
        System.out.print("Select an option: ");
    }

    // 4. Enter and validate input
        // 4. Enter and validate input
    private static void enterInput() {

        while (true) {

            System.out.println();
            System.out.println("============= INPUT SETUP =============");

            System.out.println("Supported pattern: a*b*");
            System.out.println("Allowed characters: a and b");

            System.out.println("Minimum length: 0 characters");

            System.out.println("Maximum length: "
                    + TuringMachine.MAX_INPUT_LENGTH
                    + " characters");

            System.out.println("Input is case-sensitive.");
            System.out.println("Spaces, numbers, and special symbols are not allowed.");

            System.out.println("Initial state: q0");
            System.out.println("Initial head position: 0");
            System.out.println("Press ENTER for the empty string.");
            System.out.println("Type :back to return to the main menu.");

            System.out.print("Enter your input string: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String input = scanner.nextLine();

            if (input.equals(":back")) {
                return;
            }

            try {

                machine.loadInput(input);

                System.out.println();
                System.out.println("Input loaded successfully.");

                System.out.println("Current Input: "
                        + formatInput(input));

                machine.displayTape();

                executionMenu(input);

                return;

            } catch (IllegalArgumentException e) {

                System.out.println();
                System.out.println("INPUT ERROR: "
                        + e.getMessage());

                System.out.println("Please try again.");
            }
        }
    }

    // 5. Execution menu
    private static void executionMenu(String input) {

        boolean executing = true;

        while (executing) {

            System.out.println();
            System.out.println("=========== EXECUTION MENU ============");

            System.out.println("Current Input: "
                    + formatInput(input));

            System.out.println("Current State: "
                    + machine.getCurrentState());

            System.out.println("Step Count: "
                    + machine.getStepCount());

            System.out.println("Status: "
                    + machine.getStatus());

            System.out.println("----------------------------------------");

            System.out.println("[1] Execute one transition");
            System.out.println("[2] Run to completion");
            System.out.println("[3] Display current tape");
            System.out.println("[4] Reset current input");
            System.out.println("[5] Return to main menu");

            System.out.println("========================================");

            System.out.print("Select an option: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    executeSingleStep();
                    break;

                case "2":
                    runToCompletion();
                    break;

                case "3":
                    machine.displayTape();
                    break;

                case "4":

                    machine.loadInput(input);

                    System.out.println();
                    System.out.println(
                            "Machine reset successfully.");

                    machine.displayTape();

                    break;

                case "5":
                    executing = false;
                    break;

                default:
                    System.out.println(
                            "Invalid option. Please select 1-5.");
            }
        }
    }

    // 6. Execute one transition
    private static void executeSingleStep() {

        if (machine.isHalted()) {

            displayAlreadyHaltedMessage();

            return;
        }

        machine.step();

        machine.displayTape();

        if (machine.isHalted()) {
            displayFinalResult();
        }
    }

    // 7. Run-to-completion menu
    private static void runToCompletion() {

        if (machine.isHalted()) {

            displayAlreadyHaltedMessage();

            return;
        }

        while (true) {

            System.out.println();
            System.out.println("========== RUN TO COMPLETION ==========");

            System.out.println("[1] Detailed execution");
            System.out.println("    Display every tape configuration.");

            System.out.println("[2] Summary execution");
            System.out.println("    Display only the final configuration.");

            System.out.println("[3] Animated execution");
            System.out.println("    Display transitions with a short delay.");

            System.out.println("[4] Cancel and return");

            System.out.println("========================================");
            System.out.print("Select execution mode: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    confirmAndRun("Detailed", true, false);
                    return;

                case "2":
                    confirmAndRun("Summary", false, false);
                    return;

                case "3":
                    confirmAndRun("Animated", true, true);
                    return;

                case "4":
                    System.out.println("Execution cancelled.");
                    return;

                default:
                    System.out.println(
                            "Invalid option. Please select 1-4.");
            }
        }
    }

    // 8. Confirm automatic execution
    private static void confirmAndRun(
            String mode,
            boolean showEveryStep,
            boolean animated) {

        System.out.println();
        System.out.println("Selected Mode: " + mode);

        System.out.println("Starting State: "
                + machine.getCurrentState());

        System.out.println("Starting Step: "
                + machine.getStepCount());

        System.out.println("Maximum Total Steps: "
                + TuringMachine.MAX_STEPS);

        System.out.print("Start automatic execution? (y/n): ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String confirmation = scanner.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("y")
                && !confirmation.equalsIgnoreCase("yes")) {

            System.out.println("Execution cancelled.");

            return;
        }

        executeAutomatically(mode, showEveryStep, animated);
    }

    // 9. Automatic execution engine
    private static void executeAutomatically(
            String mode,
            boolean showEveryStep,
            boolean animated) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("AUTOMATIC EXECUTION STARTED");
        System.out.println("Mode: " + mode);
        System.out.println("========================================");

        int startingSteps = machine.getStepCount();

        boolean interrupted = false;

        long startTime = System.nanoTime();

        while (!machine.isHalted()) {

            machine.step();

            if (showEveryStep) {

                machine.displayTape();
            }

            if (animated && !machine.isHalted()) {

                try {

                    Thread.sleep(ANIMATION_DELAY);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    interrupted = true;

                    break;
                }
            }
        }

        long endTime = System.nanoTime();

        double elapsedMilliseconds =
                (endTime - startTime) / 1_000_000.0;

        int executedTransitions =
                machine.getStepCount() - startingSteps;

        // Summary mode displays the final tape only.
        if (!showEveryStep) {

            machine.displayTape();
        }

        if (interrupted) {

            System.out.println();
            System.out.println("Automatic execution interrupted.");
            System.out.println("The machine configuration is preserved.");
        }

        displayExecutionReport(
                mode,
                startingSteps,
                executedTransitions,
                elapsedMilliseconds,
                interrupted);
    }

    // 10. Automatic execution report
    private static void displayExecutionReport(
            String mode,
            int startingSteps,
            int executedTransitions,
            double elapsedMilliseconds,
            boolean interrupted) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             EXECUTION REPORT");
        System.out.println("========================================");

        System.out.println("Execution Mode      : " + mode);

        System.out.println("Input Length        : "
                + machine.getInputLength());

        System.out.println("Starting Step       : "
                + startingSteps);

        System.out.println("Transitions This Run: "
                + executedTransitions);

        System.out.println("Total Steps         : "
                + machine.getStepCount());

        System.out.println("Final State         : "
                + machine.getCurrentState());

        System.out.println("Final Head Position : "
                + machine.getHeadPosition());

        System.out.println("Final Tape Symbol   : "
                + machine.readSymbol());

        System.out.printf(
                "Execution Time      : %.3f ms%n",
                elapsedMilliseconds);

        System.out.println("----------------------------------------");

        if (interrupted) {

            System.out.println("Run Result          : INTERRUPTED");

            System.out.println("Machine Status      : "
                    + machine.getStatus());

            System.out.println("Reason              : "
                    + "Execution interrupted before halting.");

        } else {

            System.out.println("Result              : "
                    + machine.getStatus());

            System.out.println("Reason              : "
                    + machine.getHaltReason());
        }

        System.out.println("========================================");
    }

    // 11. Single-step final result
    private static void displayFinalResult() {

        System.out.println();
        System.out.println("=========== EXECUTION RESULT ===========");

        System.out.println("Final State: "
                + machine.getCurrentState());

        System.out.println("Total Steps: "
                + machine.getStepCount());

        System.out.println("Final Head Position: "
                + machine.getHeadPosition());

        System.out.println("Result: "
                + machine.getStatus());

        System.out.println("Reason: "
                + machine.getHaltReason());

        System.out.println("========================================");
    }

    // 12. Prevent execution after halting
    private static void displayAlreadyHaltedMessage() {

        System.out.println();
        System.out.println("The machine has already halted.");

        System.out.println("Current Result: "
                + machine.getStatus());

        System.out.println("Reset the input to execute again.");
    }

    // 13. Machine information
    private static void displayMachineInformation() {

        System.out.println();
        System.out.println("========== MACHINE INFORMATION =========");

        System.out.println("Machine Type: Deterministic Turing Machine");
        System.out.println("Regular Expression: a*b*");

        System.out.println(
                "Language: Zero or more a's followed by "
                + "zero or more b's.");

        System.out.println("States: {q0, q1, q_accept, q_reject}");
        System.out.println("Input Alphabet: {a, b}");
        System.out.println("Tape Alphabet: {a, b, _}");
        System.out.println("Initial State: q0");
        System.out.println("Accept State: q_accept");
        System.out.println("Reject State: q_reject");

        System.out.println("Movement Directions: L, R, S");
        System.out.println("L = Left");
        System.out.println("R = Right");
        System.out.println("S = Stay");

        System.out.println();
        System.out.println("Supported Execution Modes:");
        System.out.println("1. Single-step execution");
        System.out.println("2. Detailed automatic execution");
        System.out.println("3. Summary automatic execution");
        System.out.println("4. Animated automatic execution");

        System.out.println();
        System.out.println("Accepted Examples:");
        System.out.println("aaabb, aaa, bbb, ab, empty string");

        System.out.println();
        System.out.println("Rejected Examples:");
        System.out.println("ba, aba, bba, abab");

        System.out.println("========================================");
    }

    // 14. System limitations
    private static void displayLimitations() {

        System.out.println();
        System.out.println("========== SYSTEM LIMITATIONS ==========");

        System.out.println("Maximum Input Length: "
                + TuringMachine.MAX_INPUT_LENGTH);

        System.out.println("Maximum Tape Size: "
                + TuringMachine.MAX_TAPE_SIZE);

        System.out.println("Maximum Execution Steps: "
                + TuringMachine.MAX_STEPS);

        System.out.println("Visible Tape Window: 12 cells");

        System.out.println("Animation Delay: "
                + ANIMATION_DELAY + " milliseconds");

        System.out.println("Supported Input Symbols: a, b");
        System.out.println("Supported Tape Symbols: a, b, _");
        System.out.println("Number of Tapes: 1");
        System.out.println("Number of Tape Heads: 1");
        System.out.println("Supported Pattern: a*b*");

        System.out.println("Nondeterministic Transitions: Not supported");
        System.out.println("Custom Transition Rules: Not supported");
        System.out.println("Infinite Tape: Not supported");
        System.out.println("Uppercase Characters: Not supported");
        System.out.println("Spaces and Numbers: Not supported");

        System.out.println();
        System.out.println(
                "Execution stops when an accept or reject state "
                + "is reached, or when an execution limit occurs.");

        System.out.println(
                "Reported automatic execution time includes "
                + "display overhead and animation delays.");

        System.out.println("========================================");
    }

    // 15. Format empty input
    private static String formatInput(String input) {

        return input.isEmpty()
                ? "(empty string)"
                : input;
    }
}