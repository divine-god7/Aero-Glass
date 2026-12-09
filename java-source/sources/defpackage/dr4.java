package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dr4 {
    public static final dr4 o;
    public static final dr4 p;
    public static final /* synthetic */ dr4[] q;

    static {
        dr4 dr4Var = new dr4("BOUNCE", 0);
        o = dr4Var;
        dr4 dr4Var2 = new dr4("RING", 1);
        p = dr4Var2;
        q = new dr4[]{dr4Var, dr4Var2};
    }

    public static dr4 valueOf(String str) {
        return (dr4) Enum.valueOf(dr4.class, str);
    }

    public static dr4[] values() {
        return (dr4[]) q.clone();
    }
}
