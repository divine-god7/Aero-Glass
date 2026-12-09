package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vq implements ec3 {
    public static final vq a = new vq();
    public static final c71 b = c71.c("requestTimeMs");
    public static final c71 c = c71.c("requestUptimeMs");
    public static final c71 d = c71.c("clientInfo");
    public static final c71 e = c71.c("logSource");
    public static final c71 f = c71.c("logSourceName");
    public static final c71 g = c71.c("logEvent");
    public static final c71 h = c71.c("qosTier");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        yz2 yz2Var = (yz2) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.g(b, ((av) yz2Var).a);
        av avVar = (av) yz2Var;
        fc3Var.g(c, avVar.b);
        fc3Var.a(d, avVar.c);
        fc3Var.a(e, avVar.d);
        fc3Var.a(f, avVar.e);
        fc3Var.a(g, avVar.f);
        fc3Var.a(h, hx3.o);
    }
}
