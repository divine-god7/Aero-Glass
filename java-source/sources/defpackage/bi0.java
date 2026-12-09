package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bi0 {
    public static final bi0 o;
    public static final bi0 p;
    public static final bi0 q;
    public static final /* synthetic */ bi0[] r;

    static {
        bi0 bi0Var = new bi0("COROUTINE_SUSPENDED", 0);
        o = bi0Var;
        bi0 bi0Var2 = new bi0("UNDECIDED", 1);
        p = bi0Var2;
        bi0 bi0Var3 = new bi0("RESUMED", 2);
        q = bi0Var3;
        r = new bi0[]{bi0Var, bi0Var2, bi0Var3};
    }

    public static bi0 valueOf(String str) {
        return (bi0) Enum.valueOf(bi0.class, str);
    }

    public static bi0[] values() {
        return (bi0[]) r.clone();
    }
}
