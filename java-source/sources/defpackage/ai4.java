package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ai4 {
    public static final ai4 o;
    public static final ai4 p;
    public static final ai4 q;
    public static final /* synthetic */ ai4[] r;

    static {
        ai4 ai4Var = new ai4("NATURAL", 0);
        o = ai4Var;
        ai4 ai4Var2 = new ai4("FITTED", 1);
        p = ai4Var2;
        ai4 ai4Var3 = new ai4("SCALED", 2);
        q = ai4Var3;
        r = new ai4[]{ai4Var, ai4Var2, ai4Var3};
    }

    public static ai4 valueOf(String str) {
        return (ai4) Enum.valueOf(ai4.class, str);
    }

    public static ai4[] values() {
        return (ai4[]) r.clone();
    }
}
