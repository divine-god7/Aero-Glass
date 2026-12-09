package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e70 {
    public static final t57 o;
    public static final e70 p;
    public static final e70 q;
    public static final e70 r;
    public static final /* synthetic */ e70[] s;
    public static final /* synthetic */ x41 t;

    static {
        e70 e70Var = new e70("STANDARD", 0);
        p = e70Var;
        e70 e70Var2 = new e70("BOLD", 1);
        q = e70Var2;
        e70 e70Var3 = new e70("STACKED", 2);
        r = e70Var3;
        e70[] e70VarArr = {e70Var, e70Var2, e70Var3};
        s = e70VarArr;
        t = new x41(e70VarArr);
        o = new t57((byte) 15);
    }

    public static e70 valueOf(String str) {
        return (e70) Enum.valueOf(e70.class, str);
    }

    public static e70[] values() {
        return (e70[]) s.clone();
    }
}
