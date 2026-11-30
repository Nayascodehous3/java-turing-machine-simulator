import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Arrays;

public class TuringMachine {

    // 1. Machine states
    public static final String INITIAL_STATE = "q0";
    public static final String ACCEPT_STATE = "q_accept";
    public static final String REJECT_STATE = "q_reject";

    // 2. Machine limitations
    public static final char BLANK = '_';
    public static final int MAX_INPUT_LENGTH = 100;
    public static final int MAX_TAPE_SIZE = 256;
    public static final int MAX_STEPS = 1000;

    // 3. Transition table
    private final Map<String, Transition> transitions;

    // 4. Tape and machine variables
    private final char[] tape;
    private int headPosition;
    private String currentState;
    private int stepCount;
    private int inputLength;

    // 5. Execution variables
    private String lastTransition;
    private String haltReason;
    private boolean halted;

    // 6. Constructor
    public TuringMachine() {

        transitions = new LinkedHashMap<>();
        tape = new char[MAX_TAPE_SIZE];

        initializeTransitions();
        reset();
    }

    // 7. Initialize transition rules
    private void initializeTransitions() {

        addTransition("q0", 'a', "q0", 'a', 'R');
        addTransition("q0", 'b', "q1", 'b', 'R');
        addTransition("q0", BLANK,
                      ACCEPT_STATE, BLANK, 'S');

        addTransition("q1", 'b', "q1", 'b', 'R');
        addTransition("q1", 'a',
                      REJECT_STATE, 'a', 'S');
        addTransition("q1", BLANK,
                      ACCEPT_STATE, BLANK, 'S');
    }

    // 8. Add transition
        private void addTransition(String currentState,
                               char readSymbol,
                               String nextState,
                               char writeSymbol,
                               char direction) {

        // Only nonhalting states can have outgoing rules
        if (!"q0".equals(currentState)
                && !"q1".equals(currentState)) {

            throw new IllegalArgumentException(
                    "Invalid source state: " + currentState);
        }

        // Validate the symbol being read
        if (readSymbol != 'a'
                && readSymbol != 'b'
                && readSymbol != BLANK) {

            throw new IllegalArgumentException(
                    "Invalid read symbol: " + readSymbol);
        }

        String key = currentState + "," + readSymbol;

        // Prevent multiple rules for the same configuration
        if (transitions.containsKey(key)) {

            throw new IllegalStateException(
                    "Duplicate transition detected: " + key);
        }

        Transition transition = new Transition(
                nextState,
                writeSymbol,
                direction);

        transitions.put(key, transition);
    }
    // 9. Retrieve transition
    public Transition getTransition(String state,
                                    char symbol) {

        return transitions.get(state + "," + symbol);
    }

    // 10. Display transition table
    public void displayTransitionTable() {

        System.out.println();
        System.out.println("============== TRANSITION TABLE ==============");

        System.out.printf("%-12s %-8s %-12s %-8s %-8s%n",
                "STATE", "READ", "NEXT STATE", "WRITE", "MOVE");

        System.out.println("----------------------------------------------");

        for (Map.Entry<String, Transition> entry
                : transitions.entrySet()) {

            String[] key = entry.getKey().split(",");
            Transition transition = entry.getValue();

            System.out.printf(
                    "%-12s %-8s %-12s %-8s %-8s%n",
                    key[0],
                    key[1],
                    transition.getNextState(),
                    transition.getWriteSymbol(),
                    transition.getDirection());
        }

        System.out.println("----------------------------------------------");
    }

    // 11. Reset machine
    public void reset() {

        Arrays.fill(tape, BLANK);

        headPosition = 0;
        currentState = INITIAL_STATE;
        stepCount = 0;
        inputLength = 0;

        lastTransition = "No transition executed.";
        haltReason = "";
        halted = false;
    }

    // 12. Load input
       // Validate input before modifying the machine
    public void validateInput(String input) {

        if (input == null) {

            throw new IllegalArgumentException(
                    "Input cannot be null.");
        }

        if (input.length() > MAX_INPUT_LENGTH) {

            throw new IllegalArgumentException(
                    "Input length is " + input.length()
                    + ". Maximum allowed length is "
                    + MAX_INPUT_LENGTH + ".");
        }

        for (int i = 0; i < input.length(); i++) {

            char symbol = input.charAt(i);

            if (symbol != 'a' && symbol != 'b') {

                String displaySymbol;

                if (symbol == ' ') {
                    displaySymbol = "SPACE";
                } else if (symbol == '\t') {
                    displaySymbol = "TAB";
                } else if (Character.isISOControl(symbol)) {
                    displaySymbol = String.format(
                            "U+%04X", (int) symbol);
                } else {
                    displaySymbol = "'" + symbol + "'";
                }

                throw new IllegalArgumentException(
                        "Invalid symbol " + displaySymbol
                        + " at position " + (i + 1)
                        + ". Only lowercase a and b are allowed.");
            }
        }
    }

    // Load validated input onto the tape
    public void loadInput(String input) {

        validateInput(input);

        reset();

        inputLength = input.length();

        for (int i = 0; i < input.length(); i++) {

            tape[i] = input.charAt(i);
        }
    }
    public char readSymbol() {
    return tape[headPosition];
}
    // 14. Write symbol
    public void writeSymbol(char symbol) {

        if (symbol != 'a'
                && symbol != 'b'
                && symbol != BLANK) {

            throw new IllegalArgumentException(
                    "Invalid tape symbol.");
        }

        tape[headPosition] = symbol;
    }

    // 15. Move tape head
    public void moveHead(char direction) {

        switch (direction) {

            case 'R':

                if (headPosition >= MAX_TAPE_SIZE - 1) {
                    throw new IllegalStateException(
                            "Right tape boundary reached.");
                }

                headPosition++;
                break;

            case 'L':

                if (headPosition <= 0) {
                    throw new IllegalStateException(
                            "Left tape boundary reached.");
                }

                headPosition--;
                break;

            case 'S':
                break;

            default:

                throw new IllegalArgumentException(
                        "Invalid movement direction.");
        }
    }

    // 16. Execute one transition
    public boolean step() {

        if (isHalted()) {
            return false;
        }

        if (stepCount >= MAX_STEPS) {

            halted = true;
            haltReason = "Maximum step limit reached.";

            return false;
        }

        char currentSymbol = readSymbol();

        Transition transition =
                getTransition(currentState, currentSymbol);

        if (transition == null) {

            halted = true;
            haltReason = "No valid transition found.";

            return false;
        }

        char direction = transition.getDirection();

        if ((direction == 'R'
                && headPosition >= MAX_TAPE_SIZE - 1)
                || (direction == 'L'
                && headPosition <= 0)) {

            halted = true;
            haltReason = "Tape boundary reached.";

            return false;
        }

        lastTransition =
                "delta(" + currentState + ", "
                + currentSymbol + ") -> "
                + transition;

        writeSymbol(transition.getWriteSymbol());

        moveHead(direction);

        currentState = transition.getNextState();

        stepCount++;

        if (currentState.equals(ACCEPT_STATE)) {

            halted = true;
            haltReason = "Input matches a*b*.";
        }

        else if (currentState.equals(REJECT_STATE)) {

            halted = true;
            haltReason = "An 'a' appeared after a 'b'.";
        }

        return true;
    }

    // 17. Check whether machine has halted
    public boolean isHalted() {

        return halted;
    }

    // 18. Check acceptance
    public boolean isAccepted() {

        return currentState.equals(ACCEPT_STATE);
    }

    // 19. Check rejection
    public boolean isRejected() {

        return currentState.equals(REJECT_STATE);
    }

    // 20. Get machine status
    public String getStatus() {

        if (isAccepted()) {
            return "ACCEPTED";
        }

        if (isRejected()) {
            return "REJECTED";
        }

        if (isHalted()) {
            return "HALTED - EXECUTION LIMIT OR ERROR";
        }

        if (stepCount == 0) {
            return "READY";
        }

        return "RUNNING";
    }

    // 21. Get the upcoming active transition
    public String getActiveTransition() {

        if (isHalted()) {
            return "None - machine halted.";
        }

        if (stepCount >= MAX_STEPS) {
            return "None - maximum step limit reached.";
        }

        char symbol = readSymbol();

        Transition transition =
                getTransition(currentState, symbol);

        if (transition == null) {
            return "No matching transition.";
        }

        char direction = transition.getDirection();

        if ((direction == 'R'
                && headPosition >= MAX_TAPE_SIZE - 1)
                || (direction == 'L'
                && headPosition <= 0)) {

            return "None - tape boundary reached.";
        }

        return "delta(" + currentState + ", "
                + symbol + ") -> " + transition;
    }

    // 22. Explain the upcoming transition
    public String getTransitionExplanation() {

        if (isHalted()) {
            return "Execution is complete.";
        }

        if (stepCount >= MAX_STEPS) {
            return "Execution limit reached.";
        }

        Transition transition =
                getTransition(currentState, readSymbol());

        if (transition == null) {
            return "No transition is available.";
        }

        char direction = transition.getDirection();

        if ((direction == 'R'
                && headPosition >= MAX_TAPE_SIZE - 1)
                || (direction == 'L'
                && headPosition <= 0)) {

            return "The next movement exceeds the tape boundary.";
        }

        String movement;

        switch (direction) {

            case 'R':
                movement = "move right";
                break;

            case 'L':
                movement = "move left";
                break;

            default:
                movement = "stay in place";
        }

        return "Read '" + readSymbol()
                + "', write '"
                + transition.getWriteSymbol()
                + "', " + movement
                + ", enter "
                + transition.getNextState() + ".";
    }

    // 23. Improved tape visualization
    public void displayTape() {

        // Display a maximum of 12 cells at a time.
        // The visible window follows the tape head.
        int windowSize = 12;

        int start = Math.max(0, headPosition - 5);

        start = Math.min(
                start,
                MAX_TAPE_SIZE - windowSize);

        int end = Math.min(
                MAX_TAPE_SIZE,
                start + windowSize);

        System.out.println();
        System.out.println("================================================");
        System.out.println("           TURING MACHINE CONFIGURATION");
        System.out.println("================================================");

        System.out.println("Step: " + stepCount
                + " / " + MAX_STEPS);

        System.out.println("Visible Tape Cells: "
                + start + " - " + (end - 1));

        System.out.println();

        // Tape indices
        System.out.print("Index: ");

        for (int i = start; i < end; i++) {
            System.out.printf(" %3d ", i);
        }

        System.out.println();

        // Tape contents
        System.out.print("Tape:  ");

        for (int i = start; i < end; i++) {

            if (i == headPosition) {
                System.out.printf("< %c >", tape[i]);
            } else {
                System.out.printf("[ %c ]", tape[i]);
            }
        }

        System.out.println();

        // Tape head indicator
        System.out.print("Head:  ");

        for (int i = start; i < end; i++) {

            if (i == headPosition) {
                System.out.print("  ^  ");
            } else {
                System.out.print("     ");
            }
        }

        System.out.println();
        System.out.println();

        System.out.println("----------------------------------------------");
        System.out.println("MACHINE STATUS");
        System.out.println("----------------------------------------------");

        System.out.println("Current State  : " + currentState);
        System.out.println("Head Position  : " + headPosition);
        System.out.println("Current Symbol : " + readSymbol());
        System.out.println("Input Length   : " + inputLength);
        System.out.println("Step Count     : " + stepCount);
        System.out.println("Status         : " + getStatus());

        System.out.println();
        System.out.println("----------------------------------------------");
        System.out.println("TRANSITION DETAILS");
        System.out.println("----------------------------------------------");

        System.out.println("Last Transition   : "
                + lastTransition);

        System.out.println("Active Transition : "
                + getActiveTransition());

        System.out.println("Next Action       : "
                + getTransitionExplanation());

        if (isHalted()) {

            System.out.println();
            System.out.println("----------------------------------------------");
            System.out.println("EXECUTION HALTED");
            System.out.println("----------------------------------------------");

            System.out.println("Final Result : " + getStatus());
            System.out.println("Reason       : " + haltReason);
        }

        System.out.println("================================================");
    }

    // 24. Getter methods
    public int getHeadPosition() {
        return headPosition;
    }

    public String getCurrentState() {
        return currentState;
    }

    public int getStepCount() {
        return stepCount;
    }

    public int getInputLength() {
        return inputLength;
    }

    public String getLastTransition() {
        return lastTransition;
    }

    public String getHaltReason() {
        return haltReason;
    }
}