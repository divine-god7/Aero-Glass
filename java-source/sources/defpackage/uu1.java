package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uu1 {
    public static final uu1 o;
    public static final uu1 p;
    public static final uu1 q;
    public static final uu1 r;
    public static final /* synthetic */ uu1[] s;
    public static final /* synthetic */ x41 t;

    static {
        uu1 uu1Var = new uu1("TICK", 0);
        o = uu1Var;
        uu1 uu1Var2 = new uu1("PRESS", 1);
        p = uu1Var2;
        uu1 uu1Var3 = new uu1("SNAP", 2);
        q = uu1Var3;
        uu1 uu1Var4 = new uu1("THUD", 3);
        r = uu1Var4;
        uu1[] uu1VarArr = {uu1Var, uu1Var2, uu1Var3, uu1Var4};
        s = uu1VarArr;
        t = new x41(uu1VarArr);
    }

    public static uu1 valueOf(String str) {
        return (uu1) Enum.valueOf(uu1.class, str);
    }

    public static uu1[] values() {
        return (uu1[]) s.clone();
    }
}
