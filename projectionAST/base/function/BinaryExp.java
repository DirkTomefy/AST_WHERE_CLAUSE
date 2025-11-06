package projectionAST.base.function;
public class BinaryExp extends Expression{
    Expression left;
    BinaryOp op;
    Expression right;
    public BinaryExp(Expression left, BinaryOp op, Expression right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }
}
