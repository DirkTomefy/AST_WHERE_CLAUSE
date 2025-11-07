package projectionAST.token;

import projectionAST.base.function.BinaryOp;

public enum Token {
    NUMBER(Double.class),
    ID(String.class),
    STRING(String.class),
    BINOP(BinaryOp.class),
    //parens , and , or , ....
    OTHER(String.class);

    private final Class<?> type;
    private Object value;

    Token(Class<?> type) {
        this.type = type;
    }

    public Class<?> getType() {
        return type;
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

    public static Token binop(BinaryOp op) {
        Token t = BINOP.cloneToken();
        t.setValue(op);
        return t;
    }

     public static Token other(String other) {
        Token t = OTHER.cloneToken();
        t.setValue(other);
        return t;
    }

    private Token cloneToken() {
        try {
            Token clone = (Token) super.clone();
            clone.value = null;
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

   
    @Override
    public String toString() {
        return value == null ? name() : name() + "(" + value + ")";
    }


}
