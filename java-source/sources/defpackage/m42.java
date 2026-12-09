package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m42 {
    public static final m42 o;
    public static final m42 p;
    public static final /* synthetic */ m42[] q;
    public static final /* synthetic */ x41 r;

    static {
        m42 m42Var = new m42("SQUIRCLE", 0);
        o = m42Var;
        m42 m42Var2 = new m42("CIRCLE", 1);
        p = m42Var2;
        m42[] m42VarArr = {m42Var, m42Var2, new m42("ROUNDED", 2)};
        q = m42VarArr;
        r = new x41(m42VarArr);
    }

    public static m42 valueOf(String str) {
        return (m42) Enum.valueOf(m42.class, str);
    }

    public static m42[] values() {
        return (m42[]) q.clone();
    }

    public final pf4 a(float f) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return new qe0(f * 0.2237f);
        }
        if (ordinal == 1) {
            return q44.a;
        }
        if (ordinal == 2) {
            return q44.a(f * 0.12f);
        }
        kp.r();
        return null;
    }
}
