package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ha2 {
    public static final ha2 o;
    public static final ha2 p;
    public static final ha2 q;
    public static final ha2 r;
    public static final /* synthetic */ ha2[] s;

    static {
        ha2 ha2Var = new ha2("LookaheadMeasurement", 0);
        o = ha2Var;
        ha2 ha2Var2 = new ha2("LookaheadPlacement", 1);
        p = ha2Var2;
        ha2 ha2Var3 = new ha2("Measurement", 2);
        q = ha2Var3;
        ha2 ha2Var4 = new ha2("Placement", 3);
        r = ha2Var4;
        s = new ha2[]{ha2Var, ha2Var2, ha2Var3, ha2Var4};
    }

    public static ha2 valueOf(String str) {
        return (ha2) Enum.valueOf(ha2.class, str);
    }

    public static ha2[] values() {
        return (ha2[]) s.clone();
    }
}
