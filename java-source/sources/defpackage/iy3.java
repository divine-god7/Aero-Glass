package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class iy3 {
    public static final iy3 o;
    public static final iy3 p;
    public static final iy3 q;
    public static final iy3 r;
    public static final iy3 s;
    public static final iy3 t;
    public static final /* synthetic */ iy3[] u;

    static {
        iy3 iy3Var = new iy3("ShutDown", 0);
        o = iy3Var;
        iy3 iy3Var2 = new iy3("ShuttingDown", 1);
        p = iy3Var2;
        iy3 iy3Var3 = new iy3("Inactive", 2);
        q = iy3Var3;
        iy3 iy3Var4 = new iy3("InactivePendingWork", 3);
        r = iy3Var4;
        iy3 iy3Var5 = new iy3("Idle", 4);
        s = iy3Var5;
        iy3 iy3Var6 = new iy3("PendingWork", 5);
        t = iy3Var6;
        u = new iy3[]{iy3Var, iy3Var2, iy3Var3, iy3Var4, iy3Var5, iy3Var6};
    }

    public static iy3 valueOf(String str) {
        return (iy3) Enum.valueOf(iy3.class, str);
    }

    public static iy3[] values() {
        return (iy3[]) u.clone();
    }
}
