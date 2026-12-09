package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o33 {
    public static final o33 o;
    public static final o33 p;
    public static final /* synthetic */ o33[] q;

    static {
        o33 o33Var = new o33("Min", 0);
        o = o33Var;
        o33 o33Var2 = new o33("Max", 1);
        p = o33Var2;
        q = new o33[]{o33Var, o33Var2};
    }

    public static o33 valueOf(String str) {
        return (o33) Enum.valueOf(o33.class, str);
    }

    public static o33[] values() {
        return (o33[]) q.clone();
    }
}
