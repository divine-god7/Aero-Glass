package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sd0 {
    public static final sd0 o;
    public static final sd0 p;
    public static final /* synthetic */ sd0[] q;

    static {
        sd0 sd0Var = new sd0("VIEW_APPEAR", 0);
        o = sd0Var;
        sd0 sd0Var2 = new sd0("VIEW_DISAPPEAR", 1);
        p = sd0Var2;
        q = new sd0[]{sd0Var, sd0Var2};
    }

    public static sd0 valueOf(String str) {
        return (sd0) Enum.valueOf(sd0.class, str);
    }

    public static sd0[] values() {
        return (sd0[]) q.clone();
    }
}
