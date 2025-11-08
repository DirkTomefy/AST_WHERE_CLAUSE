package projectionAST.base.function.operand;

import projectionAST.base.function.expr.Expression;

public interface BinaryOp {
    public double evalBySelf(Expression left,Expression rigth);
}
