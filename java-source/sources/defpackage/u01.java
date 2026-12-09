package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u01 {
    public static final u01 o;
    public static final u01 p;
    public static final u01 q;
    public static final /* synthetic */ u01[] r;
    public static final /* synthetic */ x41 s;

    static {
        u01 u01Var = new u01("PERSONAL", 0);
        o = u01Var;
        u01 u01Var2 = new u01("WORK", 1);
        p = u01Var2;
        u01 u01Var3 = new u01("PRIVATE", 2);
        q = u01Var3;
        u01[] u01VarArr = {u01Var, u01Var2, u01Var3};
        r = u01VarArr;
        s = new x41(u01VarArr);
    }

    public static u01 valueOf(String str) {
        return (u01) Enum.valueOf(u01.class, str);
    }

    public static u01[] values() {
        return (u01[]) r.clone();
    }
}
