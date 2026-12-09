package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cw0 {
    public static final t57 o;
    public static final cw0 p;
    public static final cw0 q;
    public static final cw0 r;
    public static final /* synthetic */ cw0[] s;
    public static final /* synthetic */ x41 t;

    static {
        cw0 cw0Var = new cw0("NUMBERS", 0);
        p = cw0Var;
        cw0 cw0Var2 = new cw0("MARKS", 1);
        q = cw0Var2;
        cw0 cw0Var3 = new cw0("MINIMAL", 2);
        r = cw0Var3;
        cw0[] cw0VarArr = {cw0Var, cw0Var2, cw0Var3};
        s = cw0VarArr;
        t = new x41(cw0VarArr);
        o = new t57((byte) 17);
    }

    public static cw0 valueOf(String str) {
        return (cw0) Enum.valueOf(cw0.class, str);
    }

    public static cw0[] values() {
        return (cw0[]) s.clone();
    }
}
