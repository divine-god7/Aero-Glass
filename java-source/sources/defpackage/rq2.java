package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rq2 {
    public static final rq2 o;
    public static final rq2 p;
    public static final rq2 q;
    public static final rq2 r;
    public static final rq2 s;
    public static final /* synthetic */ rq2[] t;

    static {
        rq2 rq2Var = new rq2("DESTROYED", 0);
        o = rq2Var;
        rq2 rq2Var2 = new rq2("INITIALIZED", 1);
        p = rq2Var2;
        rq2 rq2Var3 = new rq2("CREATED", 2);
        q = rq2Var3;
        rq2 rq2Var4 = new rq2("STARTED", 3);
        r = rq2Var4;
        rq2 rq2Var5 = new rq2("RESUMED", 4);
        s = rq2Var5;
        t = new rq2[]{rq2Var, rq2Var2, rq2Var3, rq2Var4, rq2Var5};
    }

    public static rq2 valueOf(String str) {
        return (rq2) Enum.valueOf(rq2.class, str);
    }

    public static rq2[] values() {
        return (rq2[]) t.clone();
    }
}
