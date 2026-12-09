package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vi1 {
    public static final vi1 o;
    public static final vi1 p;
    public static final vi1 q;
    public static final /* synthetic */ vi1[] r;

    static {
        vi1 vi1Var = new vi1("Glass", 0);
        o = vi1Var;
        vi1 vi1Var2 = new vi1("Prominent", 1);
        p = vi1Var2;
        vi1 vi1Var3 = new vi1("Filled", 2);
        q = vi1Var3;
        r = new vi1[]{vi1Var, vi1Var2, vi1Var3};
    }

    public static vi1 valueOf(String str) {
        return (vi1) Enum.valueOf(vi1.class, str);
    }

    public static vi1[] values() {
        return (vi1[]) r.clone();
    }
}
