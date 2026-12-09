package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hr implements ec3 {
    public static final hr a = new hr();
    public static final c71 b = c71.c("identifier");
    public static final c71 c = c71.c("version");
    public static final c71 d = c71.c("displayVersion");
    public static final c71 e = c71.c("organization");
    public static final c71 f = c71.c("installationUuid");
    public static final c71 g = c71.c("developmentPlatform");
    public static final c71 h = c71.c("developmentPlatformVersion");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        hj0 hj0Var = (hj0) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, ((kt) hj0Var).a);
        kt ktVar = (kt) hj0Var;
        fc3Var.a(c, ktVar.b);
        fc3Var.a(d, ktVar.c);
        fc3Var.a(e, null);
        fc3Var.a(f, ktVar.d);
        fc3Var.a(g, ktVar.e);
        fc3Var.a(h, ktVar.f);
    }
}
