package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qb2 {
    public static final qb2 o;
    public static final qb2 p;
    public static final qb2 q;
    public static final qb2 r;
    public static final /* synthetic */ qb2[] s;

    static {
        qb2 qb2Var = new qb2("REST", 0);
        o = qb2Var;
        qb2 qb2Var2 = new qb2("MUSIC", 1);
        p = qb2Var2;
        qb2 qb2Var3 = new qb2("TIMER", 2);
        q = qb2Var3;
        qb2 qb2Var4 = new qb2("CALL", 3);
        r = qb2Var4;
        s = new qb2[]{qb2Var, qb2Var2, qb2Var3, qb2Var4};
    }

    public static qb2 valueOf(String str) {
        return (qb2) Enum.valueOf(qb2.class, str);
    }

    public static qb2[] values() {
        return (qb2[]) s.clone();
    }
}
