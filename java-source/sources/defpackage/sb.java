package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sb implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ boolean q;

    public /* synthetic */ sb(zf1 zf1Var, boolean z, byte b) {
        this.o = b;
        this.p = zf1Var;
        this.q = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        final boolean z = this.q;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                g53 g53Var = (g53) obj;
                ih1 ih1Var = (ih1) obj2;
                ((Integer) obj3).getClass();
                ih1Var.d0(-196777734);
                long j = ((cw4) ih1Var.j(dw4.a)).a;
                boolean e = ih1Var.e(j) | ih1Var.f(zf1Var) | ih1Var.g(z);
                Object P = ih1Var.P();
                if (e || P == yb0.a) {
                    P = new tb(j, zf1Var, z);
                    ih1Var.m0(P);
                }
                g53 q = d7.q(g53Var, (bg1) P);
                ih1Var.q(false);
                return q;
            default:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                final od0 od0Var = (od0) obj3;
                k33Var.getClass();
                d33Var.getClass();
                final int y = b33.y(b33.W(((Number) zf1Var.a()).floatValue()), 0, od0.h(od0Var.a));
                final ar3 e2 = d33Var.e(od0.a(od0Var.a, y, y, 0, 0, 12));
                return k33Var.z0(od0.h(od0Var.a), e2.p, t31.o, new bg1() { // from class: tv2
                    @Override // defpackage.bg1
                    public final Object k(Object obj4) {
                        zq3 zq3Var = (zq3) obj4;
                        zq3Var.getClass();
                        zq3.i(zq3Var, ar3.this, z ? od0.h(od0Var.a) - y : 0, 0);
                        return t45.a;
                    }
                });
        }
    }
}
