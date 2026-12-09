package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i96 {
    public static final i96 o;
    public static final i96 p;
    public static final /* synthetic */ i96[] q;

    static {
        i96 i96Var = new i96("CONSENT", 0);
        o = i96Var;
        i96 i96Var2 = new i96("LEGITIMATE_INTEREST", 1);
        i96 i96Var3 = new i96("FLEXIBLE_CONSENT", 2);
        i96 i96Var4 = new i96("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        p = i96Var4;
        q = new i96[]{i96Var, i96Var2, i96Var3, i96Var4};
    }

    public static i96[] values() {
        return (i96[]) q.clone();
    }
}
