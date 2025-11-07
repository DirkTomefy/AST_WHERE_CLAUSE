package projectionAST.base.function.operand;

import projectionAST.base.function.ExprOp;
import projectionAST.base.function.Expression;

public enum CompareOp implements ExprOp {
    Eq,
    Neq,
    Lt,
    Lte,
    Gt,
    Gte;

    @Override
    public double evalBySelf(Expression left, Expression rigth) {
        throw new UnsupportedOperationException("Unimplemented method 'evalBySelf'");
    }

    public static CompareOp[] allCompareOp() {
        return new CompareOp[] { CompareOp.Eq, CompareOp.Neq, CompareOp.Lt, CompareOp.Lte, CompareOp.Gt,
                CompareOp.Gte };
    }

}
