package projectionAST.base.function;

public class ComplexExp implements Expression {
    private final Expression left;
    private final ExprOp op;
    private final Expression right;

    public ComplexExp(Expression left, ExprOp op, Expression right) {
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
