package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o50 {
    public static final o50 o;
    public static final o50 p;
    public static final o50 q;
    public static final /* synthetic */ o50[] r;

    static {
        o50 o50Var = new o50("LIQUID_FILL", 0);
        o = o50Var;
        o50 o50Var2 = new o50("RING", 1);
        p = o50Var2;
        o50 o50Var3 = new o50("OFF", 2);
        q = o50Var3;
        r = new o50[]{o50Var, o50Var2, o50Var3};
    }

    public static o50 valueOf(String str) {
        return (o50) Enum.valueOf(o50.class, str);
    }

    public static o50[] values() {
        return (o50[]) r.clone();
    }
}
