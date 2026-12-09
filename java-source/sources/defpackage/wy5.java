package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum wy5 {
    p("ADD"),
    q("AND"),
    r("APPLY"),
    s("ASSIGN"),
    t("BITWISE_AND"),
    u("BITWISE_LEFT_SHIFT"),
    v("BITWISE_NOT"),
    w("BITWISE_OR"),
    x("BITWISE_RIGHT_SHIFT"),
    y("BITWISE_UNSIGNED_RIGHT_SHIFT"),
    z("BITWISE_XOR"),
    A("BLOCK"),
    B("BREAK"),
    C("CASE"),
    D("CONST"),
    E("CONTINUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("CONTROL"),
    F("CREATE_ARRAY"),
    G("CREATE_OBJECT"),
    H("DEFAULT"),
    I("DEFINE_FUNCTION"),
    J("DIVIDE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("DO"),
    K("EQUALS"),
    L("EXPRESSION_LIST"),
    M("FN"),
    N("FOR_IN"),
    O("FOR_IN_CONST"),
    P("FOR_IN_LET"),
    Q("FOR_LET"),
    R("FOR_OF"),
    S("FOR_OF_CONST"),
    T("FOR_OF_LET"),
    U("GET"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("GET_CONTAINER_VARIABLE"),
    V("GET_INDEX"),
    W("GET_PROPERTY"),
    X("GREATER_THAN"),
    Y("GREATER_THAN_EQUALS"),
    Z("IDENTITY_EQUALS"),
    a0("IDENTITY_NOT_EQUALS"),
    b0("IF"),
    c0("LESS_THAN"),
    d0("LESS_THAN_EQUALS"),
    e0("MODULUS"),
    f0("MULTIPLY"),
    g0("NEGATE"),
    h0("NOT"),
    i0("NOT_EQUALS"),
    j0("NULL"),
    k0("OR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("PLUS_EQUALS"),
    l0("POST_DECREMENT"),
    m0("POST_INCREMENT"),
    n0("QUOTE"),
    o0("PRE_DECREMENT"),
    p0("PRE_INCREMENT"),
    q0("RETURN"),
    r0("SET_PROPERTY"),
    s0("SUBTRACT"),
    t0("SWITCH"),
    u0("TERNARY"),
    v0("TYPEOF"),
    w0("UNDEFINED"),
    x0("VAR"),
    y0("WHILE");

    public static final HashMap z0 = new HashMap();
    public final byte o;

    static {
        for (wy5 wy5Var : values()) {
            z0.put(Integer.valueOf(wy5Var.o), wy5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    wy5(String str) {
        this.o = r2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.valueOf(this.o).toString();
    }
}
