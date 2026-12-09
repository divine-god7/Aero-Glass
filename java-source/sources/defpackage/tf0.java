package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tf0 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ tf0(float f, zb3 zb3Var, boolean z, si1 si1Var, te0 te0Var) {
        this.q = f;
        this.r = zb3Var;
        this.p = z;
        this.s = si1Var;
        this.t = te0Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var;
        long h;
        byte b = this.o;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                final zb3 zb3Var = (zb3) obj6;
                si1 si1Var = (si1) obj5;
                final te0 te0Var = (te0) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                    c81 c81Var = th4.c;
                    float f = cg0.y;
                    final float f2 = this.q;
                    g53 C = u42.C(c81Var, f * f2);
                    y80 a = w80.a(x92.b, g70.B, ih1Var2, 0);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, C);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    boolean z = ih1Var2.S;
                    sf2 sf2Var = gl2.g0;
                    if (z) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    eb0 eb0Var = c53.t;
                    lo4.d(eb0Var, ih1Var2, a);
                    eb0 eb0Var2 = c53.s;
                    lo4.d(eb0Var2, ih1Var2, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var3 = c53.u;
                    lo4.d(eb0Var3, ih1Var2, valueOf);
                    lo4.c(ih1Var2);
                    eb0 eb0Var4 = c53.r;
                    lo4.d(eb0Var4, ih1Var2, U);
                    d53 d53Var = d53.a;
                    g53 d = th4.d(d53Var, 1.0f);
                    u44 a2 = t44.a(x92.a, g70.y, ih1Var2, 48);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, d);
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var, ih1Var2, a2);
                    lo4.d(eb0Var2, ih1Var2, l2);
                    ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
                    lo4.d(eb0Var4, ih1Var2, U2);
                    g53 g = d7.g(th4.k(d53Var, cg0.A * f2), ux5.M(new vn1(cg0.B * f2)));
                    Bitmap bitmap = zb3Var != null ? zb3Var.e : null;
                    if (bitmap != null) {
                        ih1Var2.d0(347274047);
                        boolean f3 = ih1Var2.f(bitmap);
                        Object P = ih1Var2.P();
                        if (f3 || P == yb0.a) {
                            P = new z8(bitmap);
                            ih1Var2.m0(P);
                        }
                        o35.e((z8) P, g, ae0.a, 0.0f, null, ih1Var2, 24624, 232);
                        ih1Var = ih1Var2;
                        ih1Var.q(false);
                    } else {
                        ih1Var = ih1Var2;
                        ih1Var.d0(347561851);
                        wz.a(b33.p(g, b80.b(0.14f, b80.d), e44.c), ih1Var, 0);
                        ih1Var.q(false);
                    }
                    ik4.a(ih1Var, new wl2(1.0f, true));
                    ih1 ih1Var3 = ih1Var;
                    cg0.b(re0.v, (d52) uf2.w0.getValue(), ho4.d(2131755354, ih1Var), false, ro.a, cg0.u * f2, si1Var, te0Var.a, te0Var.b, 0.45f, ih1Var3, 805309446);
                    ih1Var3.q(true);
                    ik4.a(ih1Var3, new wl2(1.0f, true));
                    String str = zb3Var != null ? zb3Var.a : null;
                    if (str == null) {
                        str = ru3.l(ih1Var3, -117923782, 2131755223, ih1Var3, false);
                    } else {
                        ih1Var3.d0(-117924340);
                        ih1Var3.q(false);
                    }
                    String str2 = str;
                    final boolean z2 = this.p;
                    nv4.b(str2, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, z2 ? uo.e : uo.i, ih1Var3, 0, 24960, 110590);
                    String str3 = zb3Var != null ? zb3Var.b : null;
                    if (str3 == null) {
                        ih1Var3.d0(639604622);
                        ih1Var3.q(false);
                    } else {
                        ih1Var3.d0(639604623);
                        nv4.b(str3, null, b80.b(0.6f, b80.d), 0L, 0L, null, 0L, 2, false, 1, 0, z2 ? uo.f : uo.h, ih1Var3, 384, 24960, 110586);
                        ih1Var3.q(false);
                    }
                    b33.a(qc0.n.a(pk2.o), d7.I(-155652089, new pg1() { // from class: gf0
                        @Override // defpackage.pg1
                        public final Object f(Object obj7, Object obj8) {
                            ih1 ih1Var4 = (ih1) obj7;
                            int intValue2 = ((Integer) obj8).intValue();
                            if (ih1Var4.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                ux5.a(u42.G(th4.d(d53.a, 1.0f), 0.0f, cg0.C * f2, 0.0f, 0.0f, 13), null, d7.I(-850438927, new lk5(zb3Var, te0Var, z2, (byte) 1), ih1Var4), ih1Var4, 3072, 6);
                            } else {
                                ih1Var4.X();
                            }
                            return t45.a;
                        }
                    }, ih1Var3), ih1Var3, 56);
                    ih1Var3.q(true);
                } else {
                    ih1Var2.X();
                }
                return t45.a;
            default:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                final od0 od0Var = (od0) obj3;
                k33Var.getClass();
                d33Var.getClass();
                final kx3 j = dq1.j(k33Var, k33Var.D(dq1.c((hn4) obj6)), k33Var.D(dq1.d((hn4) obj5)));
                final int d0 = k33Var.d0(((ey0) ((hn4) obj4).getValue()).o);
                int i = j.c;
                final boolean z3 = this.p;
                if (z3) {
                    if (!((i >= 0) & (d0 >= 0))) {
                        j72.a("width and height must be >= 0");
                    }
                    h = pd0.h(d0, d0, i, i);
                } else {
                    if (!((d0 >= 0) & (i >= 0))) {
                        j72.a("width and height must be >= 0");
                    }
                    h = pd0.h(i, i, d0, d0);
                }
                final ar3 e = d33Var.e(h);
                int h2 = od0.h(od0Var.a);
                int g2 = od0.g(od0Var.a);
                final float f4 = this.q;
                return k33Var.z0(h2, g2, t31.o, new bg1() { // from class: tp1
                    @Override // defpackage.bg1
                    public final Object k(Object obj7) {
                        kx3 kx3Var = j;
                        int i2 = kx3Var.b;
                        zq3 zq3Var = (zq3) obj7;
                        zq3Var.getClass();
                        int W = b33.W((zq3Var.b() * f4) - (d0 / 2.0f));
                        boolean z4 = z3;
                        ar3 ar3Var = e;
                        if (z4) {
                            zq3.i(zq3Var, ar3Var, W, i2);
                        } else {
                            zq3.i(zq3Var, ar3Var, (od0.h(od0Var.a) - i2) - kx3Var.c, W);
                        }
                        return t45.a;
                    }
                });
        }
    }

    public /* synthetic */ tf0(boolean z, hn4 hn4Var, hn4 hn4Var2, hn4 hn4Var3, float f) {
        this.p = z;
        this.r = hn4Var;
        this.s = hn4Var2;
        this.t = hn4Var3;
        this.q = f;
    }
}
