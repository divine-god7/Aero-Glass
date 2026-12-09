package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jv3 {
    public static final jv3 o;
    public static final jv3 p;
    public static final jv3 q;
    public static final /* synthetic */ jv3[] r;

    static {
        jv3 jv3Var = new jv3("DEFAULT", 0);
        o = jv3Var;
        jv3 jv3Var2 = new jv3("VERY_LOW", 1);
        p = jv3Var2;
        jv3 jv3Var3 = new jv3("HIGHEST", 2);
        q = jv3Var3;
        r = new jv3[]{jv3Var, jv3Var2, jv3Var3};
    }

    public static jv3 valueOf(String str) {
        return (jv3) Enum.valueOf(jv3.class, str);
    }

    public static jv3[] values() {
        return (jv3[]) r.clone();
    }
}
