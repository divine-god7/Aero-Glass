package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oy0 {
    public static final oy0 o;
    public static final oy0 p;
    public static final oy0 q;
    public static final /* synthetic */ oy0[] r;

    static {
        oy0 oy0Var = new oy0("Yes", 0);
        o = oy0Var;
        oy0 oy0Var2 = new oy0("No", 1);
        p = oy0Var2;
        oy0 oy0Var3 = new oy0("NotInitialized", 2);
        q = oy0Var3;
        r = new oy0[]{oy0Var, oy0Var2, oy0Var3};
    }

    public static oy0 valueOf(String str) {
        return (oy0) Enum.valueOf(oy0.class, str);
    }

    public static oy0[] values() {
        return (oy0[]) r.clone();
    }
}
