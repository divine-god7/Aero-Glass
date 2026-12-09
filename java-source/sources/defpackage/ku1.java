package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ku1 {
    public static final ku1 o;
    public static final ku1 p;
    public static final ku1 q;
    public static final /* synthetic */ ku1[] r;
    public static final /* synthetic */ x41 s;

    static {
        ku1 ku1Var = new ku1("SEARCH", 0);
        o = ku1Var;
        ku1 ku1Var2 = new ku1("FOLDER", 1);
        p = ku1Var2;
        ku1 ku1Var3 = new ku1("MOVE", 2);
        q = ku1Var3;
        ku1[] ku1VarArr = {ku1Var, ku1Var2, ku1Var3};
        r = ku1VarArr;
        s = new x41(ku1VarArr);
    }

    public static ku1 valueOf(String str) {
        return (ku1) Enum.valueOf(ku1.class, str);
    }

    public static ku1[] values() {
        return (ku1[]) r.clone();
    }

    public final int a() {
        return 1 << ordinal();
    }
}
