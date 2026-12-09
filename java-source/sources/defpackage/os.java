package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class os implements ec3 {
    public static final os a = new os();
    public static final c71 b = c71.c("sessionId");
    public static final c71 c = c71.c("firstSessionId");
    public static final c71 d = c71.c("sessionIndex");
    public static final c71 e = c71.c("eventTimestampUs");
    public static final c71 f = c71.c("dataCollectionStatus");
    public static final c71 g = c71.c("firebaseInstallationId");
    public static final c71 h = c71.c("firebaseAuthenticationToken");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        xc4 xc4Var = (xc4) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, xc4Var.a);
        fc3Var.a(c, xc4Var.b);
        fc3Var.e(d, xc4Var.c);
        fc3Var.g(e, xc4Var.d);
        fc3Var.a(f, xc4Var.e);
        fc3Var.a(g, xc4Var.f);
        fc3Var.a(h, xc4Var.g);
    }
}
