package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ri1 {
    public static final ri1 o;
    public static final ri1 p;
    public static final ri1 q;
    public static final /* synthetic */ ri1[] r;

    static {
        ri1 ri1Var = new ri1("Adaptive", 0);
        o = ri1Var;
        ri1 ri1Var2 = new ri1("Light", 1);
        p = ri1Var2;
        ri1 ri1Var3 = new ri1("Dark", 2);
        q = ri1Var3;
        r = new ri1[]{ri1Var, ri1Var2, ri1Var3};
    }

    public static ri1 valueOf(String str) {
        return (ri1) Enum.valueOf(ri1.class, str);
    }

    public static ri1[] values() {
        return (ri1[]) r.clone();
    }
}
