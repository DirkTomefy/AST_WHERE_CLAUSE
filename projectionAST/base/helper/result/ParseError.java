package projectionAST.base.helper.result;

import projectionAST.err.ParseNomException;

public record ParseError<T>(String remaining,ParseNomException cause) implements ParseResult<T> {
    
}
