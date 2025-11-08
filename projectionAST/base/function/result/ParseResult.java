package projectionAST.base.function.result;

import projectionAST.err.ParseNomException;

public sealed interface ParseResult<T> permits ParseError, ParseSuccess {
    public ParseSuccess<T> unwrap() throws ParseNomException;
    public String getInput();
}
