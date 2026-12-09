package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class np1 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ hn4 q;
    public final /* synthetic */ hn4 r;

    public /* synthetic */ np1(hn4 hn4Var, hn4 hn4Var2, boolean z) {
        this.q = hn4Var;
        this.r = hn4Var2;
        this.p = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        long h;
        byte b = this.o;
        t31 t31Var = t31.o;
        k33 k33Var = (k33) obj;
        d33 d33Var = (d33) obj2;
        od0 od0Var = (od0) obj3;
        switch (b) {
            case u42.s /* 0 */:
                k33Var.getClass();
                d33Var.getClass();
                ar3 e = d33Var.e(pd0.b(0, 0, 0, 0, 15));
                hn4 hn4Var = this.q;
                float D = k33Var.D(dq1.c(hn4Var));
                hn4 hn4Var2 = this.r;
                return k33Var.z0(od0.h(od0Var.a), od0.g(od0Var.a), t31Var, new lo((byte) 1, e, dq1.j(k33Var, D, k33Var.D(dq1.d(hn4Var2))), hn4Var2, hn4Var, this.p));
            default:
                k33Var.getClass();
                d33Var.getClass();
                hn4 hn4Var3 = this.q;
                int d0 = k33Var.d0(dq1.c(hn4Var3));
                float D2 = k33Var.D(((ey0) hn4Var3.getValue()).o);
                hn4 hn4Var4 = this.r;
                kx3 j = dq1.j(k33Var, D2, k33Var.D(dq1.d(hn4Var4)));
                boolean z = this.p;
                if (z) {
                    int h2 = od0.h(od0Var.a);
                    if (!((h2 >= 0) & (d0 >= 0))) {
                        j72.a("width and height must be >= 0");
                    }
                    h = pd0.h(h2, h2, d0, d0);
                } else {
                    int g = od0.g(od0Var.a);
                    if (!((d0 >= 0) & (g >= 0))) {
                        j72.a("width and height must be >= 0");
                    }
                    h = pd0.h(d0, d0, g, g);
                }
                return k33Var.z0(od0.h(od0Var.a), od0.g(od0Var.a), t31Var, new rp1(j, z, d33Var.e(h), d0, hn4Var4));
        }
    }

    public /* synthetic */ np1(boolean z, hn4 hn4Var, hn4 hn4Var2) {
        this.p = z;
        this.q = hn4Var;
        this.r = hn4Var2;
    }
}
