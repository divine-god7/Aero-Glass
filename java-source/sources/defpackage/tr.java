package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tr implements ec3 {
    public static final tr a = new tr();
    public static final c71 b = c71.c("batteryLevel");
    public static final c71 c = c71.c("batteryVelocity");
    public static final c71 d = c71.c("proximityOn");
    public static final c71 e = c71.c("orientation");
    public static final c71 f = c71.c("ramUsed");
    public static final c71 g = c71.c("diskUsed");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        rj0 rj0Var = (rj0) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, ((cu) rj0Var).a);
        cu cuVar = (cu) rj0Var;
        fc3Var.e(c, cuVar.b);
        fc3Var.d(d, cuVar.c);
        fc3Var.e(e, cuVar.d);
        fc3Var.g(f, cuVar.e);
        fc3Var.g(g, cuVar.f);
    }
}
