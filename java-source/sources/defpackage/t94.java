package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t94 {
    public static final t94 o;
    public static final t94 p;
    public static final /* synthetic */ t94[] q;

    static {
        t94 t94Var = new t94("Inherit", 0);
        o = t94Var;
        t94 t94Var2 = new t94("SecureOn", 1);
        p = t94Var2;
        q = new t94[]{t94Var, t94Var2, new t94("SecureOff", 2)};
    }

    public static t94 valueOf(String str) {
        return (t94) Enum.valueOf(t94.class, str);
    }

    public static t94[] values() {
        return (t94[]) q.clone();
    }
}
