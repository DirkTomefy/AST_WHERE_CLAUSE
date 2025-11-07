package projectionAST.base.function;
public class BinaryExp implements Expression{
    Expression left;
    BinaryOp op;
    Expression right;
    public BinaryExp(Expression left, BinaryOp op, Expression right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }
    @Override
    public Double eval() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eval'");
    }
}
