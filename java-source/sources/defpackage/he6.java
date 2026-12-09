package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class he6 implements ec3 {
    public static final he6 a = new he6();
    public static final c71 b = new c71("maxMs", ge.k(x06.e(t06.class, new xz5(1))));
    public static final c71 c = new c71("minMs", ge.k(x06.e(t06.class, new xz5(2))));
    public static final c71 d = new c71("avgMs", ge.k(x06.e(t06.class, new xz5(3))));
    public static final c71 e = new c71("firstQuartileMs", ge.k(x06.e(t06.class, new xz5(4))));
    public static final c71 f = new c71("medianMs", ge.k(x06.e(t06.class, new xz5(5))));
    public static final c71 g = new c71("thirdQuartileMs", ge.k(x06.e(t06.class, new xz5(6))));

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        vv6 vv6Var = (vv6) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, vv6Var.a);
        fc3Var.a(c, vv6Var.b);
        fc3Var.a(d, vv6Var.c);
        fc3Var.a(e, vv6Var.d);
        fc3Var.a(f, vv6Var.e);
        fc3Var.a(g, vv6Var.f);
    }
}
