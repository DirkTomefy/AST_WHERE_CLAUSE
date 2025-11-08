package projectionAST.base.function.result;

import projectionAST.err.ParseNomException;

public record ParseSuccess<T>(String remaining,T matched ) implements ParseResult<T> {
     @Override
    public ParseSuccess<T> unwrap() throws ParseNomException{
        return this;
    }

     @Override
    public String getInput() {
        return this.remaining;
    }
}
