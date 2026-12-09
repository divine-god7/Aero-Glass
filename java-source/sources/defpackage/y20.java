package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y20 {
    public static final LinkedHashMap a;
    public static final LinkedHashMap b;
    public static final iz3 c;
    public static final iz3 d;
    public static final iz3 e;
    public static final iz3 f;
    public static final iz3 g;
    public static final iz3 h;

    static {
        y20 y20Var = new y20();
        int i = 0;
        Class<y20> cls = y20.class;
        dm3[] dm3VarArr = {new dm3("sqrt", new w8(1, y20Var, cls, "root", "root(D)D", i, (byte) 4)), new dm3("√", new w8(1, y20Var, cls, "root", "root(D)D", i, (byte) 5)), new dm3("sin", t20.v), new dm3("cos", u20.v), new dm3("tan", v20.v), new dm3("log", new mn((byte) 9)), new dm3("ln", new mn((byte) 10)), new dm3("abs", w20.v)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(v23.Y(8));
        v23.a0(linkedHashMap, dm3VarArr);
        a = linkedHashMap;
        Double valueOf = Double.valueOf(3.141592653589793d);
        dm3[] dm3VarArr2 = {new dm3("pi", valueOf), new dm3("π", valueOf), new dm3("e", Double.valueOf(2.718281828459045d))};
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v23.Y(3));
        v23.a0(linkedHashMap2, dm3VarArr2);
        b = linkedHashMap2;
        c = new iz3("[+-]?(\\d+(\\.\\d*)?|\\.\\d+)");
        d = new iz3("\\d+(\\.\\d*)?|\\.\\d+");
        e = new iz3("(?<=\\d),(?=\\d{3}(\\D|$))");
        f = new iz3("(\\d)\\s*x\\s*(\\d)");
        g = new iz3("%\\s*of");
        h = new iz3("\\d\\(|\\)\\(|\\)\\d|\\d(pi|π)");
    }
}
