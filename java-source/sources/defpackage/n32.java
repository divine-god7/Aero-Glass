package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n32 {
    public static final n32 o;
    public static final n32 p;
    public static final n32 q;
    public static final n32 r;
    public static final /* synthetic */ n32[] s;
    public static final /* synthetic */ x41 t;

    static {
        n32 n32Var = new n32("DEFAULT", 0);
        o = n32Var;
        n32 n32Var2 = new n32("DARK", 1);
        p = n32Var2;
        n32 n32Var3 = new n32("CLEAR", 2);
        q = n32Var3;
        n32 n32Var4 = new n32("TINTED", 3);
        r = n32Var4;
        n32[] n32VarArr = {n32Var, n32Var2, n32Var3, n32Var4};
        s = n32VarArr;
        t = new x41(n32VarArr);
    }

    public static n32 valueOf(String str) {
        return (n32) Enum.valueOf(n32.class, str);
    }

    public static n32[] values() {
        return (n32[]) s.clone();
    }
}
