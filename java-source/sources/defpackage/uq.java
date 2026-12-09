package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uq implements ec3 {
    public static final uq a = new uq();
    public static final c71 b = c71.c("eventTimeMs");
    public static final c71 c = c71.c("eventCode");
    public static final c71 d = c71.c("complianceData");
    public static final c71 e = c71.c("eventUptimeMs");
    public static final c71 f = c71.c("sourceExtension");
    public static final c71 g = c71.c("sourceExtensionJsonProto3");
    public static final c71 h = c71.c("timezoneOffsetSeconds");
    public static final c71 i = c71.c("networkConnectionInfo");
    public static final c71 j = c71.c("experimentIds");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        vz2 vz2Var = (vz2) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.g(b, ((zu) vz2Var).a);
        zu zuVar = (zu) vz2Var;
        fc3Var.a(c, zuVar.b);
        fc3Var.a(d, zuVar.c);
        fc3Var.g(e, zuVar.d);
        fc3Var.a(f, zuVar.e);
        fc3Var.a(g, zuVar.f);
        fc3Var.g(h, zuVar.g);
        fc3Var.a(i, zuVar.h);
        fc3Var.a(j, zuVar.i);
    }
}
