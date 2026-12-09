package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n03 {
    public static final n03 o;
    public static final n03 p;
    public static final n03 q;
    public static final /* synthetic */ n03[] r;

    static {
        n03 n03Var = new n03("CRASHED", 0);
        o = n03Var;
        n03 n03Var2 = new n03("ENDED", 1);
        p = n03Var2;
        n03 n03Var3 = new n03("UNKNOWN", 2);
        q = n03Var3;
        r = new n03[]{n03Var, n03Var2, n03Var3};
    }

    public static n03 valueOf(String str) {
        return (n03) Enum.valueOf(n03.class, str);
    }

    public static n03[] values() {
        return (n03[]) r.clone();
    }
}
