package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b95 {
    public static final b95 o;
    public static final b95 p;
    public static final b95 q;
    public static final b95 r;
    public static final /* synthetic */ b95[] s;
    public static final /* synthetic */ x41 t;

    static {
        b95 b95Var = new b95("MEDIA", 0);
        o = b95Var;
        b95 b95Var2 = new b95("RING", 1);
        p = b95Var2;
        b95 b95Var3 = new b95("NOTIFICATION", 2);
        q = b95Var3;
        b95 b95Var4 = new b95("ALARM", 3);
        r = b95Var4;
        b95[] b95VarArr = {b95Var, b95Var2, b95Var3, b95Var4};
        s = b95VarArr;
        t = new x41(b95VarArr);
    }

    public static x41 a() {
        return t;
    }

    public static b95 valueOf(String str) {
        return (b95) Enum.valueOf(b95.class, str);
    }

    public static b95[] values() {
        return (b95[]) s.clone();
    }
}
