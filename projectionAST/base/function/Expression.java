package projectionAST.base.function;

import java.util.function.Function;

import projectionAST.base.function.expr.BinaryExpr;
import projectionAST.base.function.expr.PrefixedExpr;
import projectionAST.base.function.expr.PrimitiveExpr;
import projectionAST.base.function.operand.BinaryOp;
import projectionAST.base.function.operand.PrefixedOp;
import projectionAST.base.function.operand.other.ArithmeticOp;
import projectionAST.base.function.operand.other.CompareOp;
import projectionAST.base.function.operand.other.LogicalOp;
import projectionAST.base.helper.result.ParseError;
import projectionAST.base.helper.result.ParseResult;
import projectionAST.base.helper.result.ParseSuccess;
import projectionAST.err.ParseNomException;
import projectionAST.token.Token;
import projectionAST.token.TokenKind;
import projectionAST.token.Tokenizer;

public interface Expression {

    public static final Function<String, ParseResult<Expression>> level0 = Expression::parseLogical;

    public static boolean contains(BinaryOp[] list, BinaryOp value) {
        for (BinaryOp item : list) {
            if (value.equals(item))
                return true;
        }
        return false;
    }

    public static ParseSuccess<Expression> parse_expr_level(
            String input,
            Function<String, ParseResult<Expression>> lower_parser,
            BinaryOp[] ops) throws ParseNomException {
        ParseSuccess<Expression> result = lower_parser.apply(input).unwrap();
        input = result.remaining();
        Expression current = result.matched();
        while (true) {
            if (Tokenizer.codonStop(input))
                break;

            String oldInput = input;
            ParseResult<Token> nextRes = Tokenizer.scanToken(input);
            if (!(nextRes instanceof ParseSuccess<Token> next)) {
                break;
            }

            Token token = next.matched();
            input = next.remaining();

            if (token.status == TokenKind.BINOP) {
                BinaryOp op = (BinaryOp) token.getValue();

                if (contains(ops, op)) {
                    ParseSuccess<Expression> rhs = lower_parser.apply(input).unwrap();
                    input = rhs.remaining();
                    current = new BinaryExpr(current, op, rhs.matched());
                    continue;
                } else {
                    input = oldInput;
                }
            } else {
                input = oldInput;
            }
            break;
        }

        return new ParseSuccess<>(input, current);
    }

    public static ParseResult<Expression> parseLogical(String input) {
        BinaryOp[] ops = { LogicalOp.OR, LogicalOp.AND };
        try {
            return parse_expr_level(input, Expression::parseCompare, ops);
        } catch (ParseNomException e) {
            return new ParseError<>(e);
        }
    }

    public static ParseResult<Expression> parseCompare(String input) {
        BinaryOp[] ops = CompareOp.allCompareOp();
        try {
            return parse_expr_level(input, Expression::parseAtom, ops);
        } catch (ParseNomException e) {
            return new ParseError<>(e);
        }
    }

    public static ParseResult<Expression> parseAtom(String input) {
        BinaryOp[] ops = { ArithmeticOp.ADD, ArithmeticOp.MIN };
        try {
            return parse_expr_level(input, Expression::parseTerm, ops);
        } catch (ParseNomException e) {
            return new ParseError<>(e);
        }
    }

    public static ParseResult<Expression> parseTerm(String input) {
        BinaryOp[] ops = { ArithmeticOp.MUL, ArithmeticOp.DIV };
        try {
            return parse_expr_level(input, Expression.parseFactorFn(), ops);
        } catch (ParseNomException e) {
            return new ParseError<>(e);
        }
    }

    public static ParseSuccess<Expression> parseFactor0(String input) throws ParseNomException {
        ParseSuccess<Token> tSuccess = Tokenizer.scanToken(input).unwrap();
        Token t = tSuccess.matched();
       
        String rest = tSuccess.remaining();

        return switch (t.status) {
            case NUMBER -> {
                Double val = (Double) t.getValue();
                yield new ParseSuccess<>(rest, PrimitiveExpr.number(val));
            }

            case OTHER -> {
                Object val = t.getValue();
                if ("(".equals(val)) {
                    ParseSuccess<Expression> exp = level0.apply(rest).unwrap();
                    ParseSuccess<Token> next = Tokenizer.scanToken(exp.remaining()).unwrap();

                    if (")".equals(next.matched().getValue())) {
                        yield new ParseSuccess<>(next.remaining(), exp.matched());
                    } else {
                        throw ParseNomException.buildParensMissing(t, rest);
                    }
                }

                throw ParseNomException.buildTokenWrongPlace(t, input);
            }

            case ID ->{
                String val=(String) t.getValue();
                yield new ParseSuccess<>(rest,PrimitiveExpr.id(val));
            }
            case PREFIXEDOP -> {
                ParseSuccess<Expression> exp = level0.apply(rest).unwrap();
                yield new ParseSuccess<>(exp.remaining(), new PrefixedExpr((PrefixedOp) t.getValue(), exp.matched()));
            }

            case BINOP  -> {
                if(ArithmeticOp.MIN.equals(t.value)){
                    ParseSuccess<Expression> exp = level0.apply(rest).unwrap();
                    yield new ParseSuccess<>(exp.remaining(), new PrefixedExpr(PrefixedOp.NEG, exp.matched()));
                }else{
                    throw new ParseNomException(input, t.value+" can not use as PrefixedOp ");
                }                
            }

            default -> throw ParseNomException.buildTokenWrongPlace(t, input);
        };
    }

    public static Function<String, ParseResult<Expression>> parseFactorFn() {
        return input -> {
            try {
                return parseFactor0(input);
            } catch (ParseNomException e) {
                return new ParseError<>(e);
            }
        };
    }

    public abstract Double eval();

    public static void main(String[] args) throws ParseNomException {
        String input = "name=1";
        var res = parseLogical(input).unwrap();
        System.out.println(res.matched());
        System.out.println("Remaining : " + res.remaining());
        System.out.println("Input : " + input);
        // System.out.println("error : " + res.getMessage());
        // System.out.println(res.matched().eval());
    }
}
