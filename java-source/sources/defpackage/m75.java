package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m75 {
    public static final m75 o;
    public static final m75 p;
    public static final m75 q;
    public static final /* synthetic */ m75[] r;

    static {
        m75 m75Var = new m75("UP", 0);
        o = m75Var;
        m75 m75Var2 = new m75("DOWN", 1);
        p = m75Var2;
        m75 m75Var3 = new m75("NONE", 2);
        q = m75Var3;
        r = new m75[]{m75Var, m75Var2, m75Var3};
    }

    public static m75 valueOf(String str) {
        return (m75) Enum.valueOf(m75.class, str);
    }

    public static m75[] values() {
        return (m75[]) r.clone();
    }
}
