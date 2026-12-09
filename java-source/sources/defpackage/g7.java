package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g7 {
    public static final g7 o;
    public static final g7 p;
    public static final /* synthetic */ g7[] q;

    static {
        g7 g7Var = new g7("SHOW_ORIGINAL", 0);
        o = g7Var;
        g7 g7Var2 = new g7("SHOW_TRANSLATED", 1);
        p = g7Var2;
        q = new g7[]{g7Var, g7Var2};
    }

    public static g7 valueOf(String str) {
        return (g7) Enum.valueOf(g7.class, str);
    }

    public static g7[] values() {
        return (g7[]) q.clone();
    }
}
