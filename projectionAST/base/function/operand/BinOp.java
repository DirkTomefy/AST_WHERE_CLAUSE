package projectionAST.base.function.operand;

import projectionAST.base.function.ExprOp;
import projectionAST.base.function.Expression;

public enum BinOp implements ExprOp {
    ADD,
    MIN,
    MUL,
    DIV;

    @Override
    public double evalBySelf(Expression l,Expression r) {
        return switch (this) {
            case ADD -> l.eval() + r.eval() ;
            case MIN -> l.eval() - r.eval() ;
            case MUL -> l.eval() * r.eval() ;
            case DIV -> {
                double r_eval=r.eval();
                if (r_eval == 0)
                    throw new ArithmeticException("Division by zero in BinaryExp");
                yield l.eval() / r_eval ;
            }
            default -> throw new UnsupportedOperationException("Unsupported binary operator: " + this );
        };
    }
}
