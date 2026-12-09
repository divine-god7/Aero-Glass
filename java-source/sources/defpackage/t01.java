package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t01 {
    public static final t01 o;
    public static final t01 p;
    public static final /* synthetic */ t01[] q;

    static {
        t01 t01Var = new t01("GRID", 0);
        o = t01Var;
        t01 t01Var2 = new t01("LIST", 1);
        p = t01Var2;
        q = new t01[]{t01Var, t01Var2};
    }

    public static t01 valueOf(String str) {
        return (t01) Enum.valueOf(t01.class, str);
    }

    public static t01[] values() {
        return (t01[]) q.clone();
    }
}
