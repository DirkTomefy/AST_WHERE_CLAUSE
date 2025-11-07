package projectionAST.base.function.operand;

import projectionAST.base.function.ExprOp;
import projectionAST.base.function.Expression;

public enum LogicalOp implements ExprOp{
    AND,
    OR;

    @Override
    public double evalBySelf(Expression left, Expression rigth) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'evalBySelf'");
    }
}
