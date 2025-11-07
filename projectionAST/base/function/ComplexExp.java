package projectionAST.base.function;

import projectionAST.base.function.operand.BinaryOp;

public class ComplexExp implements Expression {
    private final Expression left;
    private final BinaryOp op;
    private final Expression right;

    public ComplexExp(Expression left, BinaryOp op, Expression right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }

    @Override
    public Double eval() {
        return op.evalBySelf(left,right);
       
    }

    @Override
    public String toString() {
        return "(" + left + " " + op + " " + right + ")";
    }
}
