public class Transition {

    private final String nextState;
    private final char writeSymbol;
    private final char direction;

    public Transition(String nextState,
                      char writeSymbol,
                      char direction) {

        // Validate destination state
        if (!"q0".equals(nextState)
                && !"q1".equals(nextState)
                && !"q_accept".equals(nextState)
                && !"q_reject".equals(nextState)) {

            throw new IllegalArgumentException(
                    "Invalid destination state: " + nextState);
        }

        // Validate tape symbol
        if (writeSymbol != 'a'
                && writeSymbol != 'b'
                && writeSymbol != '_') {

            throw new IllegalArgumentException(
                    "Invalid write symbol: " + writeSymbol);
        }

        // Validate movement direction
        if (direction != 'L'
                && direction != 'R'
                && direction != 'S') {

            throw new IllegalArgumentException(
                    "Invalid movement direction: " + direction);
        }

        this.nextState = nextState;
        this.writeSymbol = writeSymbol;
        this.direction = direction;
    }

    public String getNextState() {
        return nextState;
    }

    public char getWriteSymbol() {
        return writeSymbol;
    }

    public char getDirection() {
        return direction;
    }

    @Override
    public String toString() {

        return "(" + nextState
                + ", " + writeSymbol
                + ", " + direction + ")";
    }
}