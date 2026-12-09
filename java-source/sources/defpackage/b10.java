package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b10 {
    public static final b10 o;
    public static final b10 p;
    public static final b10 q;
    public static final /* synthetic */ b10[] r;

    static {
        b10 b10Var = new b10("SUSPEND", 0);
        o = b10Var;
        b10 b10Var2 = new b10("DROP_OLDEST", 1);
        p = b10Var2;
        b10 b10Var3 = new b10("DROP_LATEST", 2);
        q = b10Var3;
        r = new b10[]{b10Var, b10Var2, b10Var3};
    }

    public static b10 valueOf(String str) {
        return (b10) Enum.valueOf(b10.class, str);
    }

    public static b10[] values() {
        return (b10[]) r.clone();
    }
}
