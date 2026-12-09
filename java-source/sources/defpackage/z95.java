package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z95 {
    public static final z95 o;
    public static final z95 p;
    public static final z95 q;
    public static final z95 r;
    public static final /* synthetic */ z95[] s;

    static {
        z95 z95Var = new z95("NOT_ALLOWED", 0);
        o = z95Var;
        z95 z95Var2 = new z95("UNREADABLE", 1);
        p = z95Var2;
        z95 z95Var3 = new z95("STORAGE", 2);
        q = z95Var3;
        z95 z95Var4 = new z95("NOTHING_TO_REAPPLY", 3);
        r = z95Var4;
        s = new z95[]{z95Var, z95Var2, z95Var3, z95Var4};
    }

    public static z95 valueOf(String str) {
        return (z95) Enum.valueOf(z95.class, str);
    }

    public static z95[] values() {
        return (z95[]) s.clone();
    }
}
