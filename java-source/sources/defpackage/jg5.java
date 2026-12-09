package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class jg5 {
    public static final fg5 q;
    public static final gg5 r;
    public static final hg5 s;
    public static final /* synthetic */ jg5[] t;
    public final kg5 o;
    public final byte p;

    /* JADX INFO: Fake field, exist only in values array */
    jg5 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    jg5 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    jg5 EF2;

    static {
        jg5 jg5Var = new jg5("DOUBLE", 0, kg5.r, 1);
        jg5 jg5Var2 = new jg5("FLOAT", 1, kg5.q, 5);
        kg5 kg5Var = kg5.p;
        jg5 jg5Var3 = new jg5("INT64", 2, kg5Var, 0);
        jg5 jg5Var4 = new jg5("UINT64", 3, kg5Var, 0);
        kg5 kg5Var2 = kg5.o;
        jg5 jg5Var5 = new jg5("INT32", 4, kg5Var2, 0);
        jg5 jg5Var6 = new jg5("FIXED64", 5, kg5Var, 1);
        jg5 jg5Var7 = new jg5("FIXED32", 6, kg5Var2, 5);
        jg5 jg5Var8 = new jg5("BOOL", 7, kg5.s, 0);
        fg5 fg5Var = new fg5("STRING", 8, kg5.t, 2);
        q = fg5Var;
        kg5 kg5Var3 = kg5.w;
        gg5 gg5Var = new gg5("GROUP", 9, kg5Var3, 3);
        r = gg5Var;
        hg5 hg5Var = new hg5("MESSAGE", 10, kg5Var3, 2);
        s = hg5Var;
        t = new jg5[]{jg5Var, jg5Var2, jg5Var3, jg5Var4, jg5Var5, jg5Var6, jg5Var7, jg5Var8, fg5Var, gg5Var, hg5Var, new ig5("BYTES", 11, kg5.u, 2), new jg5("UINT32", 12, kg5Var2, 0), new jg5("ENUM", 13, kg5.v, 0), new jg5("SFIXED32", 14, kg5Var2, 5), new jg5("SFIXED64", 15, kg5Var, 1), new jg5("SINT32", 16, kg5Var2, 0), new jg5("SINT64", 17, kg5Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jg5(String str, int i, kg5 kg5Var, int i2) {
        this.o = kg5Var;
        this.p = i2;
    }

    public static jg5 valueOf(String str) {
        return (jg5) Enum.valueOf(jg5.class, str);
    }

    public static jg5[] values() {
        return (jg5[]) t.clone();
    }
}
