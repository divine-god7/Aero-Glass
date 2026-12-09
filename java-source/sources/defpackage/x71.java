package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x71 {
    public static final x71 o;
    public static final x71 p;
    public static final /* synthetic */ x71[] q;

    static {
        x71 x71Var = new x71("TOP_DOWN", 0);
        o = x71Var;
        x71 x71Var2 = new x71("BOTTOM_UP", 1);
        p = x71Var2;
        q = new x71[]{x71Var, x71Var2};
    }

    public static x71 valueOf(String str) {
        return (x71) Enum.valueOf(x71.class, str);
    }

    public static x71[] values() {
        return (x71[]) q.clone();
    }
}
