package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jq4 {
    public static final jq4 o;
    public static final jq4 p;
    public static final jq4 q;
    public static final jq4 r;
    public static final jq4 s;
    public static final /* synthetic */ jq4[] t;

    static {
        jq4 jq4Var = new jq4("END", 0);
        o = jq4Var;
        jq4 jq4Var2 = new jq4("ROLLBACK", 1);
        p = jq4Var2;
        jq4 jq4Var3 = new jq4("BEGIN_EXCLUSIVE", 2);
        q = jq4Var3;
        jq4 jq4Var4 = new jq4("BEGIN_IMMEDIATE", 3);
        r = jq4Var4;
        jq4 jq4Var5 = new jq4("BEGIN_DEFERRED", 4);
        s = jq4Var5;
        t = new jq4[]{jq4Var, jq4Var2, jq4Var3, jq4Var4, jq4Var5};
    }

    public static jq4 valueOf(String str) {
        return (jq4) Enum.valueOf(jq4.class, str);
    }

    public static jq4[] values() {
        return (jq4[]) t.clone();
    }
}
