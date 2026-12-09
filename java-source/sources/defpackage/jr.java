package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jr implements ec3 {
    public static final jr a = new jr();
    public static final c71 b = c71.c("arch");
    public static final c71 c = c71.c("model");
    public static final c71 d = c71.c("cores");
    public static final c71 e = c71.c("ram");
    public static final c71 f = c71.c("diskSpace");
    public static final c71 g = c71.c("simulator");
    public static final c71 h = c71.c("state");
    public static final c71 i = c71.c("manufacturer");
    public static final c71 j = c71.c("modelClass");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        ij0 ij0Var = (ij0) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.e(b, ((nt) ij0Var).a);
        nt ntVar = (nt) ij0Var;
        fc3Var.a(c, ntVar.b);
        fc3Var.e(d, ntVar.c);
        fc3Var.g(e, ntVar.d);
        fc3Var.g(f, ntVar.e);
        fc3Var.d(g, ntVar.f);
        fc3Var.e(h, ntVar.g);
        fc3Var.a(i, ntVar.h);
        fc3Var.a(j, ntVar.i);
    }
}
