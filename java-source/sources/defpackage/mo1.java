package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mo1 {
    public static final mo1 o;
    public static final mo1 p;
    public static final mo1 q;
    public static final mo1 r;
    public static final /* synthetic */ mo1[] s;
    public static final /* synthetic */ x41 t;

    static {
        mo1 mo1Var = new mo1("SOLID", 0);
        o = mo1Var;
        mo1 mo1Var2 = new mo1("STATIC", 1);
        p = mo1Var2;
        mo1 mo1Var3 = new mo1("BLUR", 2);
        q = mo1Var3;
        mo1 mo1Var4 = new mo1("FULL", 3);
        r = mo1Var4;
        mo1[] mo1VarArr = {mo1Var, mo1Var2, mo1Var3, mo1Var4};
        s = mo1VarArr;
        t = new x41(mo1VarArr);
    }

    public static mo1 valueOf(String str) {
        return (mo1) Enum.valueOf(mo1.class, str);
    }

    public static mo1[] values() {
        return (mo1[]) s.clone();
    }
}
