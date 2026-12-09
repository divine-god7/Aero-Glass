package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class di0 {
    public static final di0 o;
    public static final di0 p;
    public static final di0 q;
    public static final di0 r;
    public static final /* synthetic */ di0[] s;

    static {
        di0 di0Var = new di0("DEFAULT", 0);
        o = di0Var;
        di0 di0Var2 = new di0("LAZY", 1);
        p = di0Var2;
        di0 di0Var3 = new di0("ATOMIC", 2);
        q = di0Var3;
        di0 di0Var4 = new di0("UNDISPATCHED", 3);
        r = di0Var4;
        s = new di0[]{di0Var, di0Var2, di0Var3, di0Var4};
    }

    public static di0 valueOf(String str) {
        return (di0) Enum.valueOf(di0.class, str);
    }

    public static di0[] values() {
        return (di0[]) s.clone();
    }
}
