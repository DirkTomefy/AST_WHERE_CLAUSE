package projectionAST.base.function.expr;

import projectionAST.base.function.Expression;
import projectionAST.base.function.operand.PrefixedOp;

public class PrefixedExpr implements Expression {
    private PrefixedOp op;
    private Expression expr;
    @Override

    public Double eval() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eval'");
    }
}
