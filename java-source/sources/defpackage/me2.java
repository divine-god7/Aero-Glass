package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class me2 {
    public static final me2 o;
    public static final me2 p;
    public static final me2 q;
    public static final me2 r;
    public static final /* synthetic */ me2[] s;

    static {
        me2 me2Var = new me2("STARTED", 0);
        o = me2Var;
        me2 me2Var2 = new me2("NOT_FOUND", 1);
        p = me2Var2;
        me2 me2Var3 = new me2("NOT_ALLOWED", 2);
        q = me2Var3;
        me2 me2Var4 = new me2("HELD", 3);
        r = me2Var4;
        s = new me2[]{me2Var, me2Var2, me2Var3, me2Var4};
    }

    public static me2 valueOf(String str) {
        return (me2) Enum.valueOf(me2.class, str);
    }

    public static me2[] values() {
        return (me2[]) s.clone();
    }
}
