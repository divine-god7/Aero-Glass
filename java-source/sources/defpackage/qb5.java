package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qb5 {
    public static final t57 o;
    public static final qb5 p;
    public static final qb5 q;
    public static final qb5 r;
    public static final qb5 s;
    public static final qb5 t;
    public static final qb5 u;
    public static final qb5 v;
    public static final qb5 w;
    public static final /* synthetic */ qb5[] x;

    static {
        qb5 qb5Var = new qb5("CLEAR", 0);
        p = qb5Var;
        qb5 qb5Var2 = new qb5("PARTLY_CLOUDY", 1);
        q = qb5Var2;
        qb5 qb5Var3 = new qb5("CLOUDY", 2);
        r = qb5Var3;
        qb5 qb5Var4 = new qb5("FOG", 3);
        s = qb5Var4;
        qb5 qb5Var5 = new qb5("DRIZZLE", 4);
        t = qb5Var5;
        qb5 qb5Var6 = new qb5("RAIN", 5);
        u = qb5Var6;
        qb5 qb5Var7 = new qb5("SNOW", 6);
        v = qb5Var7;
        qb5 qb5Var8 = new qb5("THUNDERSTORM", 7);
        w = qb5Var8;
        x = new qb5[]{qb5Var, qb5Var2, qb5Var3, qb5Var4, qb5Var5, qb5Var6, qb5Var7, qb5Var8};
        o = new t57((byte) 26);
    }

    public static qb5 valueOf(String str) {
        return (qb5) Enum.valueOf(qb5.class, str);
    }

    public static qb5[] values() {
        return (qb5[]) x.clone();
    }
}
