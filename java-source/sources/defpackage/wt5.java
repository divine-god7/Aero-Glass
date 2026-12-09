package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wt5 {
    public static final wt5 q;
    public static final wt5 r;
    public static final wt5 s;
    public static final /* synthetic */ wt5[] t;
    public final xt5 o;
    public final byte p;

    /* JADX INFO: Fake field, exist only in values array */
    wt5 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    wt5 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    wt5 EF0;

    static {
        wt5 wt5Var = new wt5("DOUBLE", 0, xt5.r, 1);
        wt5 wt5Var2 = new wt5("FLOAT", 1, xt5.q, 5);
        xt5 xt5Var = xt5.p;
        wt5 wt5Var3 = new wt5("INT64", 2, xt5Var, 0);
        wt5 wt5Var4 = new wt5("UINT64", 3, xt5Var, 0);
        xt5 xt5Var2 = xt5.o;
        wt5 wt5Var5 = new wt5("INT32", 4, xt5Var2, 0);
        wt5 wt5Var6 = new wt5("FIXED64", 5, xt5Var, 1);
        wt5 wt5Var7 = new wt5("FIXED32", 6, xt5Var2, 5);
        wt5 wt5Var8 = new wt5("BOOL", 7, xt5.s, 0);
        wt5 wt5Var9 = new wt5("STRING", 8, xt5.t, 2);
        q = wt5Var9;
        xt5 xt5Var3 = xt5.w;
        wt5 wt5Var10 = new wt5("GROUP", 9, xt5Var3, 3);
        r = wt5Var10;
        wt5 wt5Var11 = new wt5("MESSAGE", 10, xt5Var3, 2);
        s = wt5Var11;
        t = new wt5[]{wt5Var, wt5Var2, wt5Var3, wt5Var4, wt5Var5, wt5Var6, wt5Var7, wt5Var8, wt5Var9, wt5Var10, wt5Var11, new wt5("BYTES", 11, xt5.u, 2), new wt5("UINT32", 12, xt5Var2, 0), new wt5("ENUM", 13, xt5.v, 0), new wt5("SFIXED32", 14, xt5Var2, 5), new wt5("SFIXED64", 15, xt5Var, 1), new wt5("SINT32", 16, xt5Var2, 0), new wt5("SINT64", 17, xt5Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wt5(String str, int i, xt5 xt5Var, int i2) {
        this.o = xt5Var;
        this.p = i2;
    }

    public static wt5[] values() {
        return (wt5[]) t.clone();
    }
}
