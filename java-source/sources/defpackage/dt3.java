package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dt3 {
    public static final dt3 o;
    public static final dt3 p;
    public static final dt3 q;
    public static final /* synthetic */ dt3[] r;

    static {
        dt3 dt3Var = new dt3("Unknown", 0);
        o = dt3Var;
        dt3 dt3Var2 = new dt3("Dispatching", 1);
        p = dt3Var2;
        dt3 dt3Var3 = new dt3("NotDispatching", 2);
        q = dt3Var3;
        r = new dt3[]{dt3Var, dt3Var2, dt3Var3};
    }

    public static dt3 valueOf(String str) {
        return (dt3) Enum.valueOf(dt3.class, str);
    }

    public static dt3[] values() {
        return (dt3[]) r.clone();
    }
}
