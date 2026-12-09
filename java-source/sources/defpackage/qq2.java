package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qq2 {
    private static final /* synthetic */ w41 $ENTRIES;
    private static final /* synthetic */ qq2[] $VALUES;
    public static final oq2 Companion;
    public static final qq2 ON_ANY;
    public static final qq2 ON_CREATE;
    public static final qq2 ON_DESTROY;
    public static final qq2 ON_PAUSE;
    public static final qq2 ON_RESUME;
    public static final qq2 ON_START;
    public static final qq2 ON_STOP;

    static {
        qq2 qq2Var = new qq2("ON_CREATE", 0);
        ON_CREATE = qq2Var;
        qq2 qq2Var2 = new qq2("ON_START", 1);
        ON_START = qq2Var2;
        qq2 qq2Var3 = new qq2("ON_RESUME", 2);
        ON_RESUME = qq2Var3;
        qq2 qq2Var4 = new qq2("ON_PAUSE", 3);
        ON_PAUSE = qq2Var4;
        qq2 qq2Var5 = new qq2("ON_STOP", 4);
        ON_STOP = qq2Var5;
        qq2 qq2Var6 = new qq2("ON_DESTROY", 5);
        ON_DESTROY = qq2Var6;
        qq2 qq2Var7 = new qq2("ON_ANY", 6);
        ON_ANY = qq2Var7;
        qq2[] qq2VarArr = {qq2Var, qq2Var2, qq2Var3, qq2Var4, qq2Var5, qq2Var6, qq2Var7};
        $VALUES = qq2VarArr;
        $ENTRIES = new x41(qq2VarArr);
        Companion = new oq2();
    }

    public static qq2 valueOf(String str) {
        return (qq2) Enum.valueOf(qq2.class, str);
    }

    public static qq2[] values() {
        return (qq2[]) $VALUES.clone();
    }

    public final rq2 a() {
        switch (pq2.a[ordinal()]) {
            case 1:
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return rq2.q;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return rq2.r;
            case 5:
                return rq2.s;
            case 6:
                return rq2.o;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                kp.r();
                return null;
        }
    }
}
