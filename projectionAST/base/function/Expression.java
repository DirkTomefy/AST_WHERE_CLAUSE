package projectionAST.base.function;

import java.util.function.Function;

import projectionAST.base.helper.result.ParseResult;
import projectionAST.base.helper.result.ParseSuccess;
import projectionAST.err.ParseNomException;
import projectionAST.token.Token;
import projectionAST.token.Tokenizer;

public interface Expression {
    public static boolean contains(Object[] lo, Object value) {
        for (Object item : lo) {
            if (value.equals(item)) {
                return false;
            }
        }
        return false;
    }

    public static ParseSuccess<Expression> parse_binop_level(String input,
            Function<String, ParseResult<Expression>> lower_parser,
            BinaryOp[] ops) throws ParseNomException {
        ParseSuccess<Expression> result = lower_parser.apply(input).unwrap();
        input = result.remaining();
        Expression current_expr = result.matched();
        if (Tokenizer.codonStop(input)) {
            return result;
        }
        while (true) {
            ParseSuccess<Token> tSuccess = Tokenizer.scanToken(input).unwrap();
            Token token = tSuccess.matched();
            switch (token) {
                case BINOP:
                    BinaryOp binop = ((BinaryOp) token.getValue());
                    if (contains(ops, binop)) {
                        ParseSuccess<Expression> newResult = lower_parser.apply(input).unwrap();
                        current_expr = new BinaryExp(current_expr, binop, newResult.matched());
                        input = newResult.remaining();
                    }
                    ;
                    break;
                default:
                    return new ParseSuccess<>(input, current_expr);

            }
        }
    }


    public static  ParseSuccess<Expression> parseFactor(String input){
        return null;
    }
    public abstract Double eval();
}
