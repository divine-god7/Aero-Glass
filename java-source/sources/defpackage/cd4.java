package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cd4 {
    public static final cd4 o;
    public static final cd4 p;
    public static final /* synthetic */ cd4[] q;

    static {
        cd4 cd4Var = new cd4("CRASHLYTICS", 0);
        o = cd4Var;
        cd4 cd4Var2 = new cd4("PERFORMANCE", 1);
        p = cd4Var2;
        q = new cd4[]{cd4Var, cd4Var2, new cd4("MATT_SAYS_HI", 2)};
    }

    public static cd4 valueOf(String str) {
        return (cd4) Enum.valueOf(cd4.class, str);
    }

    public static cd4[] values() {
        return (cd4[]) q.clone();
    }
}
