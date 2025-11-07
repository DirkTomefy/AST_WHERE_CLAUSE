package projectionAST.base.function;

import projectionAST.token.Token;

public enum PrimitiveElement implements Expression {
    NUMBER(Double.class),
    STRING(String.class),
    ID(String.class),
    NULLVALUE(null);

    private final Class<?> type;
    private Object value;

    PrimitiveElement(Class<?> type) {
        this.type = type;
    }


     public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        if (!type.isInstance(value)) {
            throw new IllegalArgumentException(
                "Type invalide pour " + name() + ": attendu " + type.getSimpleName() +
                ", reçu " + value.getClass().getSimpleName()
            );
        }
        this.value = value;
    }

    public static Token number(double v) {
        Token t = NUMBER.cloneToken();
        t.setValue(v);
        return t;
    }

    public static Token id(String s) {
        Token t = ID.cloneToken();
        t.setValue(s);
        return t;
    }

    public static Token string(String s) {
        Token t = STRING.cloneToken();
        t.setValue(s);
        return t;
    }

    public static Token nullValue() {
        return NULLVALUE.cloneToken();
    }

    private Token cloneToken() {
        try {
            Token clone = (Token) super.clone();
            clone.setValue(null);
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public Double eval() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eval'");
    }
}
