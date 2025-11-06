package projectionAST.base.helper.result;

public record ParseSuccess<T>(String remaining,T matched ) implements ParseResult<T> {}
