package projectionAST.base.function.operand;

import projectionAST.base.function.Expression;

public interface BinaryOp {
    public double evalBySelf(Expression left,Expression rigth);
}
