package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kr implements ec3 {
    public static final kr a = new kr();
    public static final c71 b = c71.c("generator");
    public static final c71 c = c71.c("identifier");
    public static final c71 d = c71.c("appQualitySessionId");
    public static final c71 e = c71.c("startedAt");
    public static final c71 f = c71.c("endedAt");
    public static final c71 g = c71.c("crashed");
    public static final c71 h = c71.c("app");
    public static final c71 i = c71.c("user");
    public static final c71 j = c71.c("os");
    public static final c71 k = c71.c("device");
    public static final c71 l = c71.c("events");
    public static final c71 m = c71.c("generatorType");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        zj0 zj0Var = (zj0) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, ((jt) zj0Var).a);
        jt jtVar = (jt) zj0Var;
        fc3Var.a(c, jtVar.b.getBytes(ak0.a));
        fc3Var.a(d, jtVar.c);
        fc3Var.g(e, jtVar.d);
        fc3Var.a(f, jtVar.e);
        fc3Var.d(g, jtVar.f);
        fc3Var.a(h, jtVar.g);
        fc3Var.a(i, jtVar.h);
        fc3Var.a(j, jtVar.i);
        fc3Var.a(k, jtVar.j);
        fc3Var.a(l, jtVar.k);
        fc3Var.e(m, jtVar.l);
    }
}
