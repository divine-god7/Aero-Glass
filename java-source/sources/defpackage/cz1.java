package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cz1 {
    public static final cz1 q;
    public static final /* synthetic */ cz1[] r;
    public static final /* synthetic */ x41 s;
    public final byte o;
    public final byte p;

    static {
        cz1 cz1Var = new cz1("STANDARD", 0, 4, 6);
        q = cz1Var;
        cz1[] cz1VarArr = {cz1Var, new cz1("FIVE_BY_SIX", 1, 5, 6), new cz1("FIVE_BY_SEVEN", 2, 5, 7)};
        r = cz1VarArr;
        s = new x41(cz1VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cz1(String str, int i, int i2, int i3) {
        this.o = i2;
        this.p = i3;
    }

    public static cz1 valueOf(String str) {
        return (cz1) Enum.valueOf(cz1.class, str);
    }

    public static cz1[] values() {
        return (cz1[]) r.clone();
    }
}
