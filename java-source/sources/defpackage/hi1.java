package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hi1 {
    public static final hi1 o;
    public static final hi1 p;
    public static final hi1 q;
    public static final hi1 r;
    public static final /* synthetic */ hi1[] s;
    public static final /* synthetic */ x41 t;

    static {
        hi1 hi1Var = new hi1("TODAY", 0);
        o = hi1Var;
        hi1 hi1Var2 = new hi1("CONTROLS", 1);
        p = hi1Var2;
        hi1 hi1Var3 = new hi1("APPS", 2);
        q = hi1Var3;
        hi1 hi1Var4 = new hi1("WALLPAPER", 3);
        r = hi1Var4;
        hi1[] hi1VarArr = {hi1Var, hi1Var2, hi1Var3, hi1Var4};
        s = hi1VarArr;
        t = new x41(hi1VarArr);
    }

    public static hi1 valueOf(String str) {
        return (hi1) Enum.valueOf(hi1.class, str);
    }

    public static hi1[] values() {
        return (hi1[]) s.clone();
    }
}
