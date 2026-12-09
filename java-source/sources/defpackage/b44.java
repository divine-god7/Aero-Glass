package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b44 {
    public static final b44 o;
    public static final b44 p;
    public static final /* synthetic */ b44[] q;

    /* JADX INFO: Fake field, exist only in values array */
    b44 EF0;

    static {
        b44 b44Var = new b44("AUTOMATIC", 0);
        b44 b44Var2 = new b44("TRUNCATE", 1);
        o = b44Var2;
        b44 b44Var3 = new b44("WRITE_AHEAD_LOGGING", 2);
        p = b44Var3;
        q = new b44[]{b44Var, b44Var2, b44Var3};
    }

    public static b44 valueOf(String str) {
        return (b44) Enum.valueOf(b44.class, str);
    }

    public static b44[] values() {
        return (b44[]) q.clone();
    }
}
