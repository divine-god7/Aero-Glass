package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ie3 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ zf1 r;
    public final /* synthetic */ zf1 s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ie3(boolean z, boolean z2, zf1 zf1Var, vy3 vy3Var, zf1 zf1Var2, qm3 qm3Var) {
        this.p = z;
        this.q = z2;
        this.r = zf1Var;
        this.t = vy3Var;
        this.s = zf1Var2;
        this.u = qm3Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var;
        byte b = this.o;
        Object obj4 = this.u;
        Object obj5 = this.t;
        zf1 zf1Var = this.r;
        boolean z = this.q;
        boolean z2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                si1 si1Var = (si1) obj5;
                zf1 zf1Var2 = (zf1) obj4;
                yf yfVar = (yf) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= (intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2;
                }
                if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                    d53 d53Var = d53.a;
                    g53 x = rf3.x(ef6.c(th4.g(th4.d(d53Var, 1.0f), 0.0f, rf3.t, 1), ef6.b(ih1Var2), true), yfVar, z2);
                    y80 a = w80.a(x92.b, g70.C, ih1Var2, 48);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, x);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(gl2.g0);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, a);
                    lo4.d(c53.s, ih1Var2, l);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U);
                    if (z) {
                        ih1Var2.d0(705343656);
                        nv4.b(ho4.d(2131756009, ih1Var2), u42.E(d53Var, rf3.u, 0.0f, 2), b80.b(0.7f, b80.d), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.j, ih1Var2, 432, 0, 130040);
                        ih1Var = ih1Var2;
                        ih1Var.q(false);
                    } else {
                        ih1Var = ih1Var2;
                        ih1Var.d0(705740270);
                        ih1Var.q(false);
                    }
                    String d = ho4.d(z ? 2131756010 : 2131755992, ih1Var);
                    if (!z) {
                        zf1Var = this.s;
                    }
                    rf3.e(d, si1Var, zf1Var, ih1Var, 0);
                    if (z) {
                        ih1Var.d0(992613461);
                        rf3.q(0, zf1Var2, ih1Var, ho4.d(2131756019, ih1Var), false);
                    } else {
                        ih1Var.d0(706308686);
                    }
                    ih1Var.q(false);
                    ih1Var.q(true);
                } else {
                    ih1Var2.X();
                }
                return t45.a;
            default:
                vy3 vy3Var = (vy3) obj5;
                qm3 qm3Var = (qm3) obj4;
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                int h = qm3Var.h();
                long j = ((od0) obj3).a;
                if (h != od0.h(j)) {
                    qm3Var.i(od0.h(j));
                }
                vy3 vy3Var2 = new vy3(0.0f, 0.0f, od0.h(j), od0.g(j));
                boolean z3 = z2 && !(z && ((Boolean) zf1Var.a()).booleanValue());
                zf1 zf1Var3 = this.s;
                vy3 p = z3 ? xf6.p(vy3Var, vy3Var2, ((Number) zf1Var3.a()).floatValue()) : vy3Var2;
                int W = b33.W(p.c - p.a);
                if (W < 1) {
                    W = 1;
                }
                int W2 = b33.W(p.d - p.b);
                if (W2 < 1) {
                    W2 = 1;
                }
                if (!((W2 >= 0) & (W >= 0))) {
                    j72.a("width and height must be >= 0");
                }
                return k33Var.z0(od0.h(j), od0.g(j), t31.o, new lo((byte) 7, vy3Var, vy3Var2, zf1Var3, d33Var.e(pd0.h(W, W, W2, W2)), z3));
        }
    }

    public /* synthetic */ ie3(boolean z, boolean z2, si1 si1Var, zf1 zf1Var, zf1 zf1Var2, zf1 zf1Var3) {
        this.p = z;
        this.q = z2;
        this.t = si1Var;
        this.r = zf1Var;
        this.s = zf1Var2;
        this.u = zf1Var3;
    }
}
