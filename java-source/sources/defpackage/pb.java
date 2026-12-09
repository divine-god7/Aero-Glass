package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pb implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ long q;
    public final /* synthetic */ g53 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ pb(long j, boolean z, g53 g53Var, uc3 uc3Var) {
        this.q = j;
        this.p = z;
        this.r = g53Var;
        this.s = uc3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        final byte b2 = 1;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                final uc3 uc3Var = (uc3) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                final byte b3 = 0;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    long j = this.q;
                    boolean z = this.p;
                    g53 g53Var = this.r;
                    g70 g70Var = yb0.a;
                    if (j == 9205357640488583168L) {
                        ih1Var.d0(4389176);
                        boolean h = ih1Var.h(uc3Var);
                        Object P = ih1Var.P();
                        if (h || P == g70Var) {
                            P = new zf1() { // from class: qb
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b4 = b2;
                                    uc3 uc3Var2 = uc3Var;
                                    switch (b4) {
                                        case u42.s /* 0 */:
                                            return Boolean.valueOf((9223372034707292159L & uc3Var2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & uc3Var2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            ih1Var.m0(P);
                        }
                        jm6.c(0, (zf1) P, ih1Var, g53Var, z);
                        ih1Var.q(false);
                        break;
                    } else {
                        ih1Var.d0(3458246);
                        mp mpVar = z ? vn0.b : vn0.a;
                        g53 j2 = th4.j(g53Var, iy0.b(j), iy0.a(j), 0.0f, 0.0f, 12);
                        u44 a = t44.a(mpVar, g70.y, ih1Var, 0);
                        int hashCode = Long.hashCode(ih1Var.T);
                        to3 l = ih1Var.l();
                        g53 U = w70.U(ih1Var, j2);
                        sb0.d.getClass();
                        ih1Var.g0();
                        if (ih1Var.S) {
                            ih1Var.k(gl2.g0);
                        } else {
                            ih1Var.p0();
                        }
                        lo4.d(c53.t, ih1Var, a);
                        lo4.d(c53.s, ih1Var, l);
                        lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                        lo4.c(ih1Var);
                        lo4.d(c53.r, ih1Var, U);
                        boolean h2 = ih1Var.h(uc3Var);
                        Object P2 = ih1Var.P();
                        if (h2 || P2 == g70Var) {
                            P2 = new zf1() { // from class: qb
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b4 = b3;
                                    uc3 uc3Var2 = uc3Var;
                                    switch (b4) {
                                        case u42.s /* 0 */:
                                            return Boolean.valueOf((9223372034707292159L & uc3Var2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & uc3Var2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            ih1Var.m0(P2);
                        }
                        jm6.c(6, (zf1) P2, ih1Var, d53.a, z);
                        ih1Var.q(true);
                        ih1Var.q(false);
                        break;
                    }
                }
            case 1:
                ((Integer) obj2).getClass();
                ps1.G((zb3) obj3, this.p, this.q, this.r, (ih1) obj, e44.Z(1));
                break;
            default:
                ((Integer) obj2).getClass();
                eb2.f((o73) obj3, this.q, this.p, this.r, (ih1) obj, e44.Z(3073));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ pb(o73 o73Var, long j, boolean z, g53 g53Var, int i) {
        this.s = o73Var;
        this.q = j;
        this.p = z;
        this.r = g53Var;
    }

    public /* synthetic */ pb(zb3 zb3Var, boolean z, long j, g53 g53Var, int i) {
        this.s = zb3Var;
        this.p = z;
        this.q = j;
        this.r = g53Var;
    }
}
