package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mr implements ec3 {
    public static final mr a = new mr();
    public static final c71 b = c71.c("baseAddress");
    public static final c71 c = c71.c("size");
    public static final c71 d = c71.c("name");
    public static final c71 e = c71.c("uuid");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        jj0 jj0Var = (jj0) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.g(b, ((tt) jj0Var).a);
        tt ttVar = (tt) jj0Var;
        fc3Var.g(c, ttVar.b);
        fc3Var.a(d, ttVar.c);
        String str = ttVar.d;
        fc3Var.a(e, str != null ? str.getBytes(ak0.a) : null);
    }
}
