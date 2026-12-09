package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b43 {
    public static final b43 o;
    public static final b43 p;
    public static final /* synthetic */ b43[] q;

    static {
        b43 b43Var = new b43("HALF", 0);
        o = b43Var;
        b43 b43Var2 = new b43("ALL", 1);
        p = b43Var2;
        q = new b43[]{b43Var, b43Var2};
    }

    public static b43 valueOf(String str) {
        return (b43) Enum.valueOf(b43.class, str);
    }

    public static b43[] values() {
        return (b43[]) q.clone();
    }
}
