package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mr4 {
    public static final mr4 o;
    public static final mr4 p;
    public static final mr4 q;
    public static final /* synthetic */ mr4[] r;

    static {
        mr4 mr4Var = new mr4("NOT_OWNED", 0);
        o = mr4Var;
        mr4 mr4Var2 = new mr4("REPLACED", 1);
        p = mr4Var2;
        mr4 mr4Var3 = new mr4("LIVE", 2);
        q = mr4Var3;
        r = new mr4[]{mr4Var, mr4Var2, mr4Var3};
    }

    public static mr4 valueOf(String str) {
        return (mr4) Enum.valueOf(mr4.class, str);
    }

    public static mr4[] values() {
        return (mr4[]) r.clone();
    }
}
