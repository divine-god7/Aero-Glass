package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ym1 {
    public static final long a = x92.c(3656577783L);
    public static final long b = x92.c(3643550766L);
    public static final /* synthetic */ int c = 0;

    public static final void a(final boolean z, final zf1 zf1Var, final boolean z2, ih1 ih1Var, final int i) {
        ih1Var.e0(-731137313);
        int i2 = (ih1Var.g(z2) ? 256 : 128) | i;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            long j = z2 ? b : a;
            g53 e = th4.e(th4.d(d53.a, 1.0f), 12.0f);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new gi((byte) 6, z);
                ih1Var.m0(P);
            }
            g53 C = n63.C(e, (bg1) P);
            boolean e2 = ih1Var.e(j);
            Object P2 = ih1Var.P();
            if (e2 || P2 == g70Var) {
                P2 = new ct0(zf1Var, j, (byte) 1);
                ih1Var.m0(P2);
            }
            n63.b(C, (bg1) P2, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(z, zf1Var, z2, i) { // from class: vm1
                public final /* synthetic */ boolean o;
                public final /* synthetic */ zf1 p;
                public final /* synthetic */ boolean q;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(55);
                    ym1.a(this.o, this.p, this.q, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(String str, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(-60079306);
        int i2 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            g53 p = e44.p(b33.p(th4.k(u42.G(g53Var, 0.0f, 14.5f, 14.5f, 0.0f, 9), 25.0f), ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var ? ro.s : ro.r, q44.a), false, null, new t34(0), zf1Var, 11);
            boolean z = (i2 & 14) == 4;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new ti(str, (byte) 20);
                ih1Var.m0(P);
            }
            g53 b2 = va4.b(p, false, (bg1) P);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, b2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            r32.a(uf2.f(), null, th4.k(d53.a, 11.0f), b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), ih1Var, 432, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sm1(str, zf1Var, g53Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v15 */
    public static final void c(vy3 vy3Var, String str, String str2, d52 d52Var, String str3, si1 si1Var, zf1 zf1Var, g53 g53Var, yf yfVar, ih1 ih1Var, int i) {
        int i2;
        ih1 ih1Var2;
        boolean z;
        ?? r6;
        str.getClass();
        str2.getClass();
        d52Var.getClass();
        str3.getClass();
        zf1Var.getClass();
        ih1Var.e0(1921389181);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(vy3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.f(d52Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.f(str3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var.f(si1Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ih1Var.f(g53Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= (134217728 & i) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 67108864 : 33554432;
        }
        if (ih1Var.U(i2 & 1, (38347923 & i2) != 38347922)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(new qc3(0L));
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = ux5.x(Boolean.TRUE);
                ih1Var.m0(P2);
            }
            w83 w83Var2 = (w83) P2;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new pm3(0.0f);
                ih1Var.m0(P3);
            }
            pm3 pm3Var = (pm3) P3;
            ri1 d0 = b33.d0(ih1Var);
            boolean z2 = d0 == ri1.q;
            int i3 = i2;
            g53 f = g53Var.f(th4.c);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new uc(w83Var, (byte) 17);
                ih1Var.m0(P4);
            }
            g53 F = d7.F(f, (bg1) P4);
            boolean z3 = (i3 & 14) == 4;
            Object P5 = ih1Var.P();
            if (z3 || P5 == g70Var) {
                P5 = new xm1(vy3Var, w83Var, w83Var2, pm3Var);
                ih1Var.m0(P5);
            }
            i33 i33Var = (i33) P5;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, F);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z4 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z4) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var, i33Var);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var, U);
            g53 n = b33.n(yfVar, ((Boolean) ih1Var.j(zy3.a)).booleanValue());
            y80 a2 = w80.a(x92.b, g70.B, ih1Var, 48);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, n);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a2);
            lo4.d(eb0Var2, ih1Var, l2);
            ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U2);
            if (((Boolean) w83Var2.getValue()).booleanValue()) {
                ih1Var.d0(-787581699);
                Object P6 = ih1Var.P();
                if (P6 == g70Var) {
                    z = false;
                    P6 = new tm1(pm3Var, (byte) 0);
                    ih1Var.m0(P6);
                } else {
                    z = false;
                }
                r6 = 1;
                a(true, (zf1) P6, z2, ih1Var, 54);
            } else {
                z = false;
                r6 = 1;
                ih1Var.d0(1354814354);
            }
            ih1Var.q(z);
            boolean z5 = z2;
            d7.b(si1Var, th4.d(d53.a, 1.0f), new vn1(30.0f), b33.Z(ih1Var), null, null, d0, null, d7.I(588670291, new wi(str, str2, d52Var, z5, str3, zf1Var), ih1Var), ih1Var, ((i3 >> 15) & 14) | 100663344, 176);
            ih1 ih1Var3 = ih1Var;
            if (((Boolean) w83Var2.getValue()).booleanValue()) {
                ih1Var3.d0(1355360946);
            } else {
                ih1Var3.d0(-787564098);
                Object P7 = ih1Var3.P();
                if (P7 == g70Var) {
                    P7 = new tm1(pm3Var, r6);
                    ih1Var3.m0(P7);
                }
                a(z, (zf1) P7, z5, ih1Var3, 54);
            }
            ih1Var3.q(z);
            ih1Var3.q(r6);
            ih1Var3.q(r6);
            ih1Var2 = ih1Var3;
        } else {
            ih1 ih1Var4 = ih1Var;
            ih1Var4.X();
            ih1Var2 = ih1Var4;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new um1(vy3Var, str, str2, d52Var, str3, si1Var, zf1Var, g53Var, yfVar, i);
        }
    }

    public static final void d(String str, String str2, d52 d52Var, boolean z, ih1 ih1Var, int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1147933510);
        int i2 = i | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.f(str2) ? 32 : 16) | (ih1Var2.f(d52Var) ? 256 : 128) | (ih1Var2.g(z) ? 2048 : 1024);
        if (ih1Var2.U(i2 & 1, (i2 & 1171) != 1170)) {
            d53 d53Var = d53.a;
            g53 F = u42.F(d53Var, 20.0f, 17.0f, 20.0f, 21.0f);
            u44 a2 = t44.a(x92.a, g70.y, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, F);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            r32.a(d52Var, null, th4.k(d53Var, 30.0f), tw4.b(z, ih1Var), ih1Var2, ((i2 >> 6) & 14) | 432, 0);
            ik4.a(ih1Var2, th4.m(d53Var, 22.0f));
            wl2 wl2Var = new wl2(1.0f, true);
            y80 a3 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, wl2Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            nv4.b(str, u42.G(d53Var, 0.0f, 0.0f, 24.0f, 0.0f, 11), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var2, (i2 & 14) | 48, 0, 131068);
            nv4.b(str2, null, b80.b(0.6f, ((b80) ih1Var2.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, (i2 >> 3) & 14, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ll0((Object) str, (Object) str2, (Object) d52Var, z, i, (byte) 3);
        }
    }
}
