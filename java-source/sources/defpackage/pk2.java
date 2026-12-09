package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pk2 {
    public static final pk2 o;
    public static final pk2 p;
    public static final /* synthetic */ pk2[] q;

    static {
        pk2 pk2Var = new pk2("Ltr", 0);
        o = pk2Var;
        pk2 pk2Var2 = new pk2("Rtl", 1);
        p = pk2Var2;
        q = new pk2[]{pk2Var, pk2Var2};
    }

    public static pk2 valueOf(String str) {
        return (pk2) Enum.valueOf(pk2.class, str);
    }

    public static pk2[] values() {
        return (pk2[]) q.clone();
    }
}
