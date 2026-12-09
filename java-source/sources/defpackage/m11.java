package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m11 {
    public static final m11 o;
    public static final m11 p;
    public static final m11 q;
    public static final /* synthetic */ m11[] r;

    static {
        m11 m11Var = new m11("REMOVE", 0);
        o = m11Var;
        m11 m11Var2 = new m11("APP_INFO", 1);
        p = m11Var2;
        m11 m11Var3 = new m11("UNINSTALL", 2);
        q = m11Var3;
        r = new m11[]{m11Var, m11Var2, m11Var3};
    }

    public static m11 valueOf(String str) {
        return (m11) Enum.valueOf(m11.class, str);
    }

    public static m11[] values() {
        return (m11[]) r.clone();
    }
}
