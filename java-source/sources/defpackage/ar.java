package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ar implements ec3 {
    public static final ar a = new ar();
    public static final c71 b = c71.c("pid");
    public static final c71 c = c71.c("processName");
    public static final c71 d = c71.c("reasonCode");
    public static final c71 e = c71.c("importance");
    public static final c71 f = c71.c("pss");
    public static final c71 g = c71.c("rss");
    public static final c71 h = c71.c("timestamp");
    public static final c71 i = c71.c("traceFile");
    public static final c71 j = c71.c("buildIdMappingForArch");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        aj0 aj0Var = (aj0) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.e(b, ((zs) aj0Var).a);
        zs zsVar = (zs) aj0Var;
        fc3Var.a(c, zsVar.b);
        fc3Var.e(d, zsVar.c);
        fc3Var.e(e, zsVar.d);
        fc3Var.g(f, zsVar.e);
        fc3Var.g(g, zsVar.f);
        fc3Var.g(h, zsVar.g);
        fc3Var.a(i, zsVar.h);
        fc3Var.a(j, zsVar.i);
    }
}
