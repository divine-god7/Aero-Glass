package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pl5 {
    public static final pl5 q;
    public static final pl5 r;
    public static final pl5 s;
    public static final pl5 t;
    public static final /* synthetic */ pl5[] u;
    public static final /* synthetic */ x41 v;
    public final char o;
    public final char p;

    static {
        pl5 pl5Var = new pl5("OBJ", 0, '{', '}');
        q = pl5Var;
        pl5 pl5Var2 = new pl5("LIST", 1, '[', ']');
        r = pl5Var2;
        pl5 pl5Var3 = new pl5("MAP", 2, '{', '}');
        s = pl5Var3;
        pl5 pl5Var4 = new pl5("POLY_OBJ", 3, '[', ']');
        t = pl5Var4;
        pl5[] pl5VarArr = {pl5Var, pl5Var2, pl5Var3, pl5Var4};
        u = pl5VarArr;
        v = new x41(pl5VarArr);
    }

    public pl5(String str, int i, char c, char c2) {
        this.o = c;
        this.p = c2;
    }

    public static pl5 valueOf(String str) {
        return (pl5) Enum.valueOf(pl5.class, str);
    }

    public static pl5[] values() {
        return (pl5[]) u.clone();
    }
}
