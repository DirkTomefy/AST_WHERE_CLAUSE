package projectionAST.token;

import java.util.function.Function;

import projectionAST.base.function.operand.other.ArithmeticOp;
import projectionAST.base.function.operand.other.CompareOp;
import projectionAST.base.function.operand.other.LogicalOp;
import projectionAST.base.helper.ParserNom;
import projectionAST.base.helper.result.ParseError;
import projectionAST.base.helper.result.ParseResult;
import projectionAST.base.helper.result.ParseSuccess;
import projectionAST.err.ParseNomException;

public class Tokenizer {
    public static ParseResult<Token> mapToBinOpToken(ParseSuccess<String> success, String input) {
        String matched = success.matched();
        ArithmeticOp op;
        switch (matched) {
            case "+" -> op = ArithmeticOp.ADD;
            case "-" -> op = ArithmeticOp.MIN;
            case "*" -> op = ArithmeticOp.MUL;
            case "/" -> op = ArithmeticOp.DIV;
            default -> {
                return new ParseError<>(new ParseNomException(input, "Unknown operator: " + matched));
            }
        }
        return new ParseSuccess<>(success.remaining(), Token.binop(op));
    }

    public static ParseResult<Token> mapToCompareOpToken(ParseSuccess<String> success, String input) {
        String matched = success.matched();
        CompareOp op;
        switch (matched) {
            case "=" -> op = CompareOp.Eq;
            case "!=" -> op = CompareOp.Neq;
            case ">=" -> op = CompareOp.Gte;
            case ">" -> op = CompareOp.Gt;
            case "<=" -> op = CompareOp.Lte;
            case "<" -> op = CompareOp.Lt;
            default -> {
                return new ParseError<>(new ParseNomException(input, "Unknown operator: " + matched));
            }
        }
        return new ParseSuccess<>(success.remaining(), Token.binop(op));
    }

    public static ParseResult<Token> mapToLogicalOpToken(ParseSuccess<String> success, String input) {
        String matched = success.matched();
        LogicalOp op;
        if (matched.equalsIgnoreCase("and")) {
            op = LogicalOp.AND;
        } else if (matched.equalsIgnoreCase("or")) {
            op = LogicalOp.OR;
        } else {
            return new ParseError<>(new ParseNomException(input, "Unknown operator: " + matched));
        }
        return new ParseSuccess<>(success.remaining(), Token.binop(op));
    }

    public static Function<String, ParseResult<Token>> tagArithmOp() {
        return input -> {
            Function<String, ParseResult<String>> parser = ParserNom.alt(
                    ParserNom.tag("+"),
                    ParserNom.tag("-"),
                    ParserNom.tag("*"),
                    ParserNom.tag("/"));

            ParseResult<String> result = parser.apply(input);

            if (result instanceof ParseError<String> err) {
                return new ParseError<>(err.cause());
            }

            ParseSuccess<String> success = (ParseSuccess<String>) result;

            return mapToBinOpToken(success, input);
        };
    }

    public static Function<String, ParseResult<Token>> tagCompareOp() {
        return input -> {
            Function<String, ParseResult<String>> parser = ParserNom.alt(
                    ParserNom.tag("<="),
                    ParserNom.tag(">="),
                    ParserNom.tag("!="),
                    ParserNom.tag("<"),
                    ParserNom.tag(">"),
                    ParserNom.tag("="));

            ParseResult<String> result = parser.apply(input);

            if (result instanceof ParseError<String> err) {
                return new ParseError<>(err.cause());
            }

            ParseSuccess<String> success = (ParseSuccess<String>) result;

            return mapToCompareOpToken(success, input);
        };
    }

    public static Function<String, ParseResult<Token>> tagLogicalOp() {
        return input -> {
            Function<String, ParseResult<String>> parser = ParserNom.alt(
                    ParserNom.tagNoCase("and"),
                    ParserNom.tagNoCase("or"));

            ParseResult<String> result = parser.apply(input);

            if (result instanceof ParseError<String> err) {
                return new ParseError<>(err.cause());
            }

            ParseSuccess<String> success = (ParseSuccess<String>) result;

            return mapToLogicalOpToken(success, input);
        };
    }

    public static Function<String, ParseResult<Token>> tagNumber() {
        return input -> {
            Function<String, ParseResult<Double>> numberParser = ParserNom.decimal1();
            ParseResult<Double> result = numberParser.apply(input);

            if (result instanceof ParseError<Double> err) {
                return new ParseError<>(err.cause());
            }
            ParseSuccess<Double> success = (ParseSuccess<Double>) result;
            return new ParseSuccess<>(success.remaining(), Token.number(success.matched()));
        };
    }

    public static Function<String, ParseResult<Token>> tagOtherKeyWord() {
        return input -> {
            Function<String, ParseResult<String>> parser = ParserNom.alt(
                    ParserNom.tag("("),
                    ParserNom.tag(")"));

            ParseResult<String> result = parser.apply(input);

            if (result instanceof ParseError<String> err) {
                return new ParseError<>(err.cause());
            }

            ParseSuccess<String> success = (ParseSuccess<String>) result;
            return new ParseSuccess<>(success.remaining(), Token.other(success.matched()));
        };
    }

    public static ParseResult<Token> scanToken(String input) {
        input = input.trim();
        Function<String, ParseResult<Token>> parser = ParserNom.alt(
                tagLogicalOp(),
                tagCompareOp(),
                tagArithmOp(),
                tagNumber(),
                tagOtherKeyWord());
        return parser.apply(input);
    }

    public static boolean codonStop(String input) {
        return input.trim().startsWith(")") || input.trim().isEmpty();
    }

    public static void main(String[] args) throws ParseNomException {
        System.out.println("" + scanToken(">").unwrap().remaining());
    }
}
