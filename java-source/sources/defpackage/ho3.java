package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ho3 {
    public static final ho3 o;
    public static final ho3 p;
    public static final ho3 q;
    public static final ho3 r;
    public static final ho3 s;
    public static final ho3 t;
    public static final ho3 u;
    public static final /* synthetic */ ho3[] v;

    static {
        ho3 ho3Var = new ho3("Invalid", 0);
        o = ho3Var;
        ho3 ho3Var2 = new ho3("Cancelled", 1);
        p = ho3Var2;
        ho3 ho3Var3 = new ho3("InitialPending", 2);
        q = ho3Var3;
        ho3 ho3Var4 = new ho3("RecomposePending", 3);
        r = ho3Var4;
        ho3 ho3Var5 = new ho3("Recomposing", 4);
        s = ho3Var5;
        ho3 ho3Var6 = new ho3("ApplyPending", 5);
        t = ho3Var6;
        ho3 ho3Var7 = new ho3("Applied", 6);
        u = ho3Var7;
        v = new ho3[]{ho3Var, ho3Var2, ho3Var3, ho3Var4, ho3Var5, ho3Var6, ho3Var7};
    }

    public static ho3 valueOf(String str) {
        return (ho3) Enum.valueOf(ho3.class, str);
    }

    public static ho3[] values() {
        return (ho3[]) v.clone();
    }
}
