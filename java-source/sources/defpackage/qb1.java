package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qb1 {
    public static final qb1 o;
    public static final /* synthetic */ qb1[] p;

    /* JADX INFO: Fake field, exist only in values array */
    qb1 EF0;

    static {
        qb1 qb1Var = new qb1("Visible", 0);
        qb1 qb1Var2 = new qb1("Clip", 1);
        o = qb1Var2;
        p = new qb1[]{qb1Var, qb1Var2, new qb1("ExpandIndicator", 2), new qb1("ExpandOrCollapseIndicator", 3)};
    }

    public static qb1 valueOf(String str) {
        return (qb1) Enum.valueOf(qb1.class, str);
    }

    public static qb1[] values() {
        return (qb1[]) p.clone();
    }
}
