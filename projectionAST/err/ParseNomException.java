package projectionAST.err;

public class ParseNomException extends Exception {
    String input;

    public ParseNomException(String message) {
        super(message);
    }

    public ParseNomException(String input, String message) {
        super(message);
        this.input = input;
    }

    public ParseNomException(String message, Throwable cause) {
        super(message, cause);
    }

    public static ParseNomException buildTagException(String expected) {
        return new ParseNomException("can't not tag : " + expected);
    }

    public static ParseNomException buildMultiSpace1Excpetion() {
        return new ParseNomException("Expected at least one whitespace");
    }
}
