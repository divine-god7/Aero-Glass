package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zt5 {
    public static final o17 a;
    public static volatile String b;
    public static final qh6 c;

    static {
        yt5 yt5Var = yt5.b;
        int i = v52.q;
        c27 c27Var = new c27(yt5Var, true, qz3.x);
        pt1 pt1Var = new pt1();
        pt1Var.a = c27Var;
        c = new qh6((Object) pt1Var, (byte) 6);
        a = new o17("__phenotype_server_token", pt1Var, "");
        b = null;
    }

    public static String a() {
        return (String) a.get();
    }
}
