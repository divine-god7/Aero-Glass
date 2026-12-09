package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fb2 {
    public static final fb2 o;
    public static final fb2 p;
    public static final fb2 q;
    public static final /* synthetic */ fb2[] r;

    static {
        fb2 fb2Var = new fb2("ALWAYS", 0);
        o = fb2Var;
        fb2 fb2Var2 = new fb2("ACTIVE", 1);
        p = fb2Var2;
        fb2 fb2Var3 = new fb2("OFF", 2);
        q = fb2Var3;
        r = new fb2[]{fb2Var, fb2Var2, fb2Var3};
    }

    public static fb2 valueOf(String str) {
        return (fb2) Enum.valueOf(fb2.class, str);
    }

    public static fb2[] values() {
        return (fb2[]) r.clone();
    }
}
