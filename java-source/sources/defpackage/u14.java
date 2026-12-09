package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u14 {
    public static final u14 o;
    public static final u14 p;
    public static final /* synthetic */ u14[] q;

    static {
        u14 u14Var = new u14("Ltr", 0);
        o = u14Var;
        u14 u14Var2 = new u14("Rtl", 1);
        p = u14Var2;
        q = new u14[]{u14Var, u14Var2};
    }

    public static u14 valueOf(String str) {
        return (u14) Enum.valueOf(u14.class, str);
    }

    public static u14[] values() {
        return (u14[]) q.clone();
    }
}
