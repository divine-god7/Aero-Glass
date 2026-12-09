package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b93 {
    public static final b93 o;
    public static final b93 p;
    public static final /* synthetic */ b93[] q;

    static {
        b93 b93Var = new b93("Default", 0);
        o = b93Var;
        b93 b93Var2 = new b93("UserInput", 1);
        p = b93Var2;
        q = new b93[]{b93Var, b93Var2, new b93("PreventUserInput", 2)};
    }

    public static b93 valueOf(String str) {
        return (b93) Enum.valueOf(b93.class, str);
    }

    public static b93[] values() {
        return (b93[]) q.clone();
    }
}
