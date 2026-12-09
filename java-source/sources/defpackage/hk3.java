package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hk3 extends f53 implements xk2 {
    public ek3 C;

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        float a = this.C.a(k33Var.getLayoutDirection());
        float d = this.C.d();
        float b = this.C.b(k33Var.getLayoutDirection());
        float c = this.C.c();
        if (!((ey0.a(a, 0.0f) >= 0) & (ey0.a(d, 0.0f) >= 0) & (ey0.a(b, 0.0f) >= 0) & (ey0.a(c, 0.0f) >= 0))) {
            f72.a("Padding must be non-negative");
        }
        int d0 = k33Var.d0(a);
        int d02 = k33Var.d0(b) + d0;
        int d03 = k33Var.d0(d);
        int d04 = k33Var.d0(c) + d03;
        ar3 e = d33Var.e(pd0.i(-d02, -d04, j));
        return k33Var.z0(pd0.g(e.o + d02, j), pd0.f(e.p + d04, j), t31.o, new wm1(e, d0, d03, (byte) 1));
    }
}
