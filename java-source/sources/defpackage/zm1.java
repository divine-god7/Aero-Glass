package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zm1 {
    public static final zm1 o;
    public static final zm1 p;
    public static final zm1 q;
    public static final zm1 r;
    public static final /* synthetic */ zm1[] s;

    static {
        zm1 zm1Var = new zm1("AUTO", 0);
        o = zm1Var;
        zm1 zm1Var2 = new zm1("MAXIMUM", 1);
        p = zm1Var2;
        zm1 zm1Var3 = new zm1("BALANCED", 2);
        q = zm1Var3;
        zm1 zm1Var4 = new zm1("BATTERY_SAVER", 3);
        r = zm1Var4;
        s = new zm1[]{zm1Var, zm1Var2, zm1Var3, zm1Var4};
    }

    public static zm1 valueOf(String str) {
        return (zm1) Enum.valueOf(zm1.class, str);
    }

    public static zm1[] values() {
        return (zm1[]) s.clone();
    }
}
