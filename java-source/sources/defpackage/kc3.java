package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kc3 {
    public static final kc3 o;
    public static final kc3 p;
    public static final kc3 q;
    public static final /* synthetic */ kc3[] r;

    static {
        kc3 kc3Var = new kc3("NO_OP", 0);
        o = kc3Var;
        kc3 kc3Var2 = new kc3("ADD", 1);
        p = kc3Var2;
        kc3 kc3Var3 = new kc3("REMOVE", 2);
        q = kc3Var3;
        r = new kc3[]{kc3Var, kc3Var2, kc3Var3};
    }

    public static kc3 valueOf(String str) {
        return (kc3) Enum.valueOf(kc3.class, str);
    }

    public static kc3[] values() {
        return (kc3[]) r.clone();
    }
}
