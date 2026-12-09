package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ma4 {
    public static final ma4 o;
    public static final ma4 p;
    public static final ma4 q;
    public static final /* synthetic */ ma4[] r;

    static {
        ma4 ma4Var = new ma4("Left", 0);
        o = ma4Var;
        ma4 ma4Var2 = new ma4("Middle", 1);
        p = ma4Var2;
        ma4 ma4Var3 = new ma4("Right", 2);
        q = ma4Var3;
        r = new ma4[]{ma4Var, ma4Var2, ma4Var3};
    }

    public static ma4 valueOf(String str) {
        return (ma4) Enum.valueOf(ma4.class, str);
    }

    public static ma4[] values() {
        return (ma4[]) r.clone();
    }
}
