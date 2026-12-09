package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nf1 {
    public static final nf1 o;
    public static final nf1 p;
    public static final nf1 q;
    public static final nf1 r;
    public static final nf1 s;
    public static final /* synthetic */ nf1[] t;

    static {
        nf1 nf1Var = new nf1("ON_CONFIGURE", 0);
        o = nf1Var;
        nf1 nf1Var2 = new nf1("ON_CREATE", 1);
        p = nf1Var2;
        nf1 nf1Var3 = new nf1("ON_UPGRADE", 2);
        q = nf1Var3;
        nf1 nf1Var4 = new nf1("ON_DOWNGRADE", 3);
        r = nf1Var4;
        nf1 nf1Var5 = new nf1("ON_OPEN", 4);
        s = nf1Var5;
        t = new nf1[]{nf1Var, nf1Var2, nf1Var3, nf1Var4, nf1Var5};
    }

    public static nf1 valueOf(String str) {
        return (nf1) Enum.valueOf(nf1.class, str);
    }

    public static nf1[] values() {
        return (nf1[]) t.clone();
    }
}
