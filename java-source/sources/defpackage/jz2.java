package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jz2 {
    public static final jz2 o;
    public static final jz2 p;
    public static final jz2 q;
    public static final jz2 r;
    public static final /* synthetic */ jz2[] s;

    static {
        jz2 jz2Var = new jz2("NONE", 0);
        o = jz2Var;
        jz2 jz2Var2 = new jz2("OVERLAY", 1);
        p = jz2Var2;
        jz2 jz2Var3 = new jz2("VENDOR", 2);
        q = jz2Var3;
        jz2 jz2Var4 = new jz2("KEEP_RUNNING", 3);
        r = jz2Var4;
        s = new jz2[]{jz2Var, jz2Var2, jz2Var3, jz2Var4};
    }

    public static jz2 valueOf(String str) {
        return (jz2) Enum.valueOf(jz2.class, str);
    }

    public static jz2[] values() {
        return (jz2[]) s.clone();
    }
}
