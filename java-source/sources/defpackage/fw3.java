package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fw3 {
    public static final fw3 o;
    public static final fw3 p;
    public static final fw3 q;
    public static final fw3 r;
    public static final /* synthetic */ fw3[] s;
    public static final /* synthetic */ x41 t;

    static {
        fw3 fw3Var = new fw3("PERSONAL", 0);
        o = fw3Var;
        fw3 fw3Var2 = new fw3("WORK", 1);
        p = fw3Var2;
        fw3 fw3Var3 = new fw3("PRIVATE", 2);
        q = fw3Var3;
        fw3 fw3Var4 = new fw3("CLONE", 3);
        r = fw3Var4;
        fw3[] fw3VarArr = {fw3Var, fw3Var2, fw3Var3, fw3Var4};
        s = fw3VarArr;
        t = new x41(fw3VarArr);
    }

    public static fw3 valueOf(String str) {
        return (fw3) Enum.valueOf(fw3.class, str);
    }

    public static fw3[] values() {
        return (fw3[]) s.clone();
    }
}
