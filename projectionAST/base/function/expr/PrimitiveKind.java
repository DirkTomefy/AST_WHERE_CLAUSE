package projectionAST.base.function.expr;

public enum PrimitiveKind {
    NUMBER(Double.class),
    STRING(String.class),
    ID(String.class),
    NULLVALUE(null);

    PrimitiveKind(Class<?> type) {
     
    }
}
