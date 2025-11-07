package projectionAST.base.function.operand.other;

import projectionAST.base.function.Expression;
import projectionAST.base.function.operand.BinaryOp;

public enum LogicalOp implements BinaryOp{
    AND,
    OR;

    @Override
    public double evalBySelf(Expression left, Expression rigth) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'evalBySelf'");
    }
}
