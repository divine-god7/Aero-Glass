package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dc5 {
    public static final dc5 o;
    public static final dc5 p;
    public static final /* synthetic */ dc5[] q;
    public static final /* synthetic */ x41 r;

    static {
        dc5 dc5Var = new dc5("BEHIND", 0);
        o = dc5Var;
        dc5 dc5Var2 = new dc5("IN_FRONT", 1);
        p = dc5Var2;
        dc5[] dc5VarArr = {dc5Var, dc5Var2};
        q = dc5VarArr;
        r = new x41(dc5VarArr);
    }

    public static x41 a() {
        return r;
    }

    public static dc5 valueOf(String str) {
        return (dc5) Enum.valueOf(dc5.class, str);
    }

    public static dc5[] values() {
        return (dc5[]) q.clone();
    }
}
