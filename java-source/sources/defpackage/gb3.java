package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gb3 {
    public static final gb3 o;
    public static final gb3 p;
    public static final /* synthetic */ gb3[] q;

    static {
        gb3 gb3Var = new gb3("Width", 0);
        o = gb3Var;
        gb3 gb3Var2 = new gb3("Height", 1);
        p = gb3Var2;
        q = new gb3[]{gb3Var, gb3Var2};
    }

    public static gb3 valueOf(String str) {
        return (gb3) Enum.valueOf(gb3.class, str);
    }

    public static gb3[] values() {
        return (gb3[]) q.clone();
    }
}
