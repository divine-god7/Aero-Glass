package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nu1 {
    public static final nu1 o;
    public static final nu1 p;
    public static final nu1 q;
    public static final /* synthetic */ nu1[] r;

    static {
        nu1 nu1Var = new nu1("None", 0);
        o = nu1Var;
        nu1 nu1Var2 = new nu1("Selection", 1);
        p = nu1Var2;
        nu1 nu1Var3 = new nu1("Cursor", 2);
        q = nu1Var3;
        r = new nu1[]{nu1Var, nu1Var2, nu1Var3};
    }

    public static nu1 valueOf(String str) {
        return (nu1) Enum.valueOf(nu1.class, str);
    }

    public static nu1[] values() {
        return (nu1[]) r.clone();
    }
}
