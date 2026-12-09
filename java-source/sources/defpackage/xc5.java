package defpackage;

import android.widget.RemoteViews;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xc5 {
    public static final /* synthetic */ int a = 0;

    static {
        new cu1(4, 6);
        new r40(90.0f, 110.0f);
    }

    public static final void a(uq1 uq1Var, float f, r40 r40Var, si1 si1Var, bg1 bg1Var, ih1 ih1Var, int i) {
        t34 t34Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-872535814);
        int i2 = i | (ih1Var2.d(uq1Var.ordinal()) ? 4 : 2) | (ih1Var2.c(f) ? 32 : 16) | (ih1Var2.f(r40Var) ? 256 : 128) | (ih1Var2.f(si1Var) ? 2048 : 1024) | (ih1Var2.h(bg1Var) ? 16384 : 8192) | (ih1Var2.f(null) ? 131072 : 65536) | (ih1Var2.f(null) ? 1048576 : 524288);
        if (ih1Var2.U(i2 & 1, (599187 & i2) != 599186)) {
            jk4 jk4Var = uq1Var.o;
            int i3 = jk4Var.a;
            int i4 = jk4Var.b;
            float f2 = ((i3 - 1) * 12.0f) + (i3 * f);
            float f3 = (12.0f * (i4 - 1)) + ((r40Var.b / r40Var.a) * f * i4);
            int i5 = i2 & 14;
            String U = ps1.U(uq1Var, ih1Var2);
            String e = ho4.e(2131756084, new Object[]{U, Integer.valueOf(i3), Integer.valueOf(i4)}, ih1Var2);
            d53 d53Var = d53.a;
            g53 m = th4.m(d53Var, f2);
            t34 t34Var2 = new t34(0);
            int i6 = i2 & 57344;
            boolean z = (i6 == 16384) | (i5 == 4);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                t34Var = t34Var2;
                P = new oc5(bg1Var, uq1Var, (byte) 0);
                ih1Var2.m0(P);
            } else {
                t34Var = t34Var2;
            }
            g53 p = e44.p(m, false, null, t34Var, (zf1) P, 11);
            boolean f4 = ih1Var2.f(e) | (i6 == 16384) | (i5 == 4);
            Object P2 = ih1Var2.P();
            if (f4 || P2 == g70Var) {
                P2 = new cy2(e, bg1Var, uq1Var, (byte) 20);
                ih1Var2.m0(P2);
            }
            g53 a2 = va4.a(p, (bg1) P2);
            y80 a3 = w80.a(new np(6.0f, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, a2);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a3);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U2);
            int i7 = i2 >> 6;
            ps1.r(uq1Var, si1Var, th4.l(d53Var, f2, f3), null, null, null, null, ih1Var2, (i7 & 112) | i5 | (i7 & 7168) | (i7 & 57344), 96);
            nv4.b(U, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.i, ih1Var, 0, 24960, 110590);
            ih1Var2 = ih1Var;
            nv4.b(ho4.e(2131756092, new Object[]{Integer.valueOf(i3), Integer.valueOf(i4)}, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.k, ih1Var, 0, 0, 131070);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new lk(uq1Var, f, r40Var, si1Var, bg1Var, i);
        }
    }

    public static final void b(fc5 fc5Var, s32 s32Var, ih1 ih1Var, int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(144284686);
        int i2 = i | (ih1Var2.f(fc5Var) ? 4 : 2) | (ih1Var2.f(s32Var) ? 32 : 16);
        if (ih1Var2.U(i2 & 1, (i2 & 19) != 18)) {
            u44 a2 = t44.a(new np(10.0f, true, new kp((byte) 0)), g70.z, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, d53.a);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            bk bkVar = fc5Var.b;
            String str = fc5Var.a;
            if (bkVar == null) {
                ih1Var2.d0(1941667240);
            } else {
                ih1Var2.d0(1941667241);
                rk.a(bkVar, s32Var, null, 28.0f, false, ih1Var2, (i2 & 112) | 3072, 20);
            }
            ih1Var2.q(false);
            if (fc5Var.c == fw3.p) {
                ih1Var2.d0(1941784762);
                str = ho4.e(2131756094, new Object[]{str}, ih1Var2);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(1941882381);
                ih1Var2.q(false);
            }
            nv4.b(str, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.e, ih1Var, 0, 24960, 110590);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new dm2(fc5Var, s32Var, i, (byte) 23);
        }
    }

    public static final void c(ad5 ad5Var, ArrayList arrayList, si1 si1Var, s32 s32Var, k44 k44Var, bg1 bg1Var, bg1 bg1Var2, cu1 cu1Var, r40 r40Var, ih1 ih1Var, int i) {
        ih1Var.e0(813247532);
        int i2 = i | (ih1Var.f(ad5Var) ? 4 : 2) | (ih1Var.f(arrayList) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.f(s32Var) ? 2048 : 1024) | (ih1Var.f(k44Var) ? 16384 : 8192) | (ih1Var.h(bg1Var) ? 131072 : 65536) | (ih1Var.h(bg1Var2) ? 1048576 : 524288) | (ih1Var.f(cu1Var) ? 8388608 : 4194304) | (ih1Var.f(r40Var) ? 67108864 : 33554432) | (ih1Var.f(null) ? 536870912 : 268435456);
        byte b = 1;
        if (ih1Var.U(i2 & 1, ((306783379 & i2) == 306783378 && ((ih1Var.f(null) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            bp2 a2 = dp2.a(0, 3, ih1Var);
            String str = ad5Var.a;
            boolean f = ih1Var.f(a2);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                P = new nl4(a2, null, b);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, str);
            ux5.a(th4.c, null, d7.I(1424035350, new mc5(cu1Var, a2, arrayList, r40Var, si1Var, bg1Var2, ad5Var, s32Var, k44Var, bg1Var), ih1Var), ih1Var, 3078, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q01(ad5Var, arrayList, si1Var, s32Var, k44Var, bg1Var, bg1Var2, cu1Var, r40Var, i);
        }
    }

    public static final void d(final RemoteViews remoteViews, final long j, final float f, final g53 g53Var, ih1 ih1Var, final int i) {
        remoteViews.getClass();
        ih1Var.e0(1183377914);
        byte b = 2;
        int i2 = i | (ih1Var.h(remoteViews) ? 4 : 2) | (ih1Var.e(j) ? 32 : 16) | (ih1Var.c(f) ? 256 : 128) | (ih1Var.f(g53Var) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            c81 c81Var = th4.a;
            float b2 = iy0.b(j);
            float a2 = iy0.a(j);
            d53 d53Var = d53.a;
            g53 i3 = th4.i(d53Var, b2, a2);
            boolean z = (i2 & 896) == 256;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new gl(f, (byte) 13);
                ih1Var.m0(P);
            }
            g53 C = n63.C(i3, (bg1) P);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new hc5(b);
                ih1Var.m0(P2);
            }
            bg1 bg1Var = (bg1) P2;
            boolean h = ih1Var.h(remoteViews);
            Object P3 = ih1Var.P();
            if (h || P3 == g70Var) {
                P3 = new fa4((Object) remoteViews, (byte) 14);
                ih1Var.m0(P3);
            }
            b60.b(bg1Var, C, (bg1) P3, ih1Var, 6, 0);
            g53 b3 = b00.a.b(d53Var);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = fj.r;
                ih1Var.m0(P4);
            }
            wz.a(tq4.a(b3, t45.a, (PointerInputEventHandler) P4), ih1Var, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(remoteViews, j, f, g53Var, i) { // from class: qc5
                public final /* synthetic */ RemoteViews o;
                public final /* synthetic */ long p;
                public final /* synthetic */ float q;
                public final /* synthetic */ g53 r;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    xc5.d(this.o, this.p, this.q, this.r, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void e(String str, ih1 ih1Var, int i) {
        ih1Var.e0(1149355426);
        int i2 = i | (ih1Var.f(str) ? 4 : 2);
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            nv4.b(str, u42.G(th4.d(d53.a, 1.0f), 0.0f, 48.0f, 0.0f, 0.0f, 13), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.f, ih1Var, (i2 & 14) | 48, 0, 130044);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ir1(str, i, (byte) 8);
        }
    }

    public static final void f(ic5 ic5Var, jk4 jk4Var, fc5 fc5Var, float f, r40 r40Var, si1 si1Var, s32 s32Var, k44 k44Var, bg1 bg1Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        fc5 fc5Var2;
        s32 s32Var2;
        k44 k44Var2;
        ic5 ic5Var2;
        t34 t34Var;
        int i2;
        int i3;
        eb0 eb0Var;
        int i4;
        eb0 eb0Var2;
        d53 d53Var;
        eb0 eb0Var3;
        float f2;
        int i5;
        boolean z;
        r40 r40Var2 = r40Var;
        ih1Var.e0(-627397124);
        int i6 = i | (ih1Var.f(ic5Var) ? 4 : 2) | (ih1Var.f(jk4Var) ? 32 : 16) | (ih1Var.f(fc5Var) ? 256 : 128) | (ih1Var.c(f) ? 2048 : 1024) | (ih1Var.f(r40Var2) ? 16384 : 8192) | (ih1Var.f(si1Var) ? 131072 : 65536) | (ih1Var.f(s32Var) ? 1048576 : 524288) | (ih1Var.f(k44Var) ? 8388608 : 4194304) | (ih1Var.h(bg1Var) ? 67108864 : 33554432);
        if (ih1Var.U(i6 & 1, (i6 & 38347923) != 38347922)) {
            int i7 = jk4Var.a;
            int i8 = jk4Var.b;
            float f3 = ((i7 - 1) * 12.0f) + (i7 * f);
            float f4 = r40Var2.b;
            float f5 = r40Var2.a;
            float f6 = (f4 / f5) * f;
            float f7 = i8;
            float f8 = (12.0f * (i8 - 1)) + (f6 * f7);
            String e = ho4.e(2131756084, new Object[]{ic5Var.b, Integer.valueOf(i7), Integer.valueOf(i8)}, ih1Var);
            d53 d53Var2 = d53.a;
            g53 m = th4.m(d53Var2, f3);
            t34 t34Var2 = new t34(0);
            int i9 = i6 & 234881024;
            int i10 = i6 & 14;
            boolean z2 = (i9 == 67108864) | (i10 == 4);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z2 || P == g70Var) {
                t34Var = t34Var2;
                P = new nc5(bg1Var, ic5Var, (byte) 1);
                ih1Var.m0(P);
            } else {
                t34Var = t34Var2;
            }
            g53 p = e44.p(m, false, null, t34Var, (zf1) P, 11);
            boolean f9 = ih1Var.f(e) | (i9 == 67108864) | (i10 == 4);
            Object P2 = ih1Var.P();
            if (f9 || P2 == g70Var) {
                P2 = new cy2(e, bg1Var, ic5Var, (byte) 19);
                ih1Var.m0(P2);
            }
            g53 a2 = va4.a(p, (bg1) P2);
            y80 a3 = w80.a(new np(6.0f, true, new kp((byte) 0)), g70.C, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a2);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z3 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var4 = c53.t;
            lo4.d(eb0Var4, ih1Var, a3);
            eb0 eb0Var5 = c53.s;
            lo4.d(eb0Var5, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var6 = c53.u;
            lo4.d(eb0Var6, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var7 = c53.r;
            lo4.d(eb0Var7, ih1Var, U);
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            int d0 = tu0Var.d0(f3);
            int d02 = tu0Var.d0(f8);
            Integer valueOf2 = Integer.valueOf(d0);
            Integer valueOf3 = Integer.valueOf(d02);
            int i11 = i6 & 29360128;
            boolean d = (i11 == 8388608) | (i10 == 4) | ih1Var.d(d0) | ih1Var.d(d02);
            Object P3 = ih1Var.P();
            if (d || P3 == g70Var) {
                i2 = 8388608;
                i3 = i10;
                eb0Var = eb0Var5;
                i4 = i7;
                eb0Var2 = eb0Var7;
                d53Var = d53Var2;
                eb0Var3 = eb0Var6;
                f2 = f7;
                i5 = i8;
                P3 = new wc5(k44Var, ic5Var, d0, d02, null);
                ih1Var.m0(P3);
            } else {
                eb0Var = eb0Var5;
                i3 = i10;
                i4 = i7;
                eb0Var2 = eb0Var7;
                d53Var = d53Var2;
                f2 = f7;
                i2 = 8388608;
                eb0Var3 = eb0Var6;
                i5 = i8;
            }
            pg1 pg1Var = (pg1) P3;
            int i12 = ((i6 << 3) & 112) | 6;
            ih1Var2 = ih1Var;
            eb0 eb0Var8 = eb0Var;
            k44Var2 = k44Var;
            w83 R = or4.R(null, ic5Var, valueOf2, valueOf3, pg1Var, ih1Var2, i12);
            boolean z4 = (i3 == 4) | (i11 == i2);
            Object P4 = ih1Var2.P();
            ne0 ne0Var = null;
            if (z4 || P4 == g70Var) {
                P4 = new o9((Object) k44Var2, (Object) ic5Var, ne0Var, (byte) 17);
                ih1Var2.m0(P4);
            }
            w83 P5 = or4.P(null, ic5Var, (pg1) P4, ih1Var2, i12);
            float f10 = ip1.a;
            vn1 vn1Var = new vn1(20.0f);
            g53 l2 = th4.l(d53Var, f3, f8);
            i33 c = wz.c(g70.t, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, l2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, c);
            lo4.d(eb0Var8, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var2, ih1Var2, U2);
            z8 z8Var = (z8) R.getValue();
            RemoteViews remoteViews = (RemoteViews) P5.getValue();
            if (remoteViews != null) {
                ih1Var2.d0(1196576716);
                r40Var2 = r40Var;
                long a4 = or4.a(i4 * f5, r40Var2.b * f2);
                ic5Var2 = ic5Var;
                d(remoteViews, a4, f3 / iy0.b(a4), d7.g(th4.c, ux5.M(vn1Var)), ih1Var2, 0);
                ih1Var2.q(false);
                fc5Var2 = fc5Var;
                z = true;
            } else {
                r40Var2 = r40Var;
                ic5Var2 = ic5Var;
                int i13 = i4;
                if (z8Var != null) {
                    ih1Var2.d0(1196924629);
                    z = true;
                    o35.e(z8Var, d7.g(th4.c, ux5.M(vn1Var)), ae0.b, 0.0f, null, ih1Var2, 24624, 232);
                    ih1Var2.q(false);
                    fc5Var2 = fc5Var;
                    i4 = i13;
                } else {
                    z = true;
                    ih1Var2.d0(1197184254);
                    fc5Var2 = fc5Var;
                    i4 = i13;
                    s32Var2 = s32Var;
                    d7.b(si1Var, th4.c, vn1Var, b33.S(ih1Var2), null, null, null, null, d7.I(1741141823, new my2(fc5Var2, s32Var2, (byte) 2), ih1Var2), ih1Var2, ((i6 >> 15) & 14) | 100663344, 240);
                    ih1Var2.q(false);
                    ih1Var2.q(z);
                    nv4.b(ic5Var2.b, null, 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, uo.i, ih1Var2, 0, 24960, 109566);
                    nv4.b(ho4.e(2131756092, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.k, ih1Var2, 0, 0, 131070);
                    ih1Var2.q(z);
                }
            }
            s32Var2 = s32Var;
            ih1Var2.q(z);
            nv4.b(ic5Var2.b, null, 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, uo.i, ih1Var2, 0, 24960, 109566);
            nv4.b(ho4.e(2131756092, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.k, ih1Var2, 0, 0, 131070);
            ih1Var2.q(z);
        } else {
            ih1Var2 = ih1Var;
            fc5Var2 = fc5Var;
            s32Var2 = s32Var;
            k44Var2 = k44Var;
            ic5Var2 = ic5Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pl(ic5Var2, jk4Var, fc5Var2, f, r40Var2, si1Var, s32Var2, k44Var2, bg1Var, i);
        }
    }

    public static final void g(final bd5 bd5Var, final si1 si1Var, final s32 s32Var, final k44 k44Var, final bg1 bg1Var, final bg1 bg1Var2, final zf1 zf1Var, final g53 g53Var, final bg1 bg1Var3, final cu1 cu1Var, final r40 r40Var, final yf yfVar, ih1 ih1Var, final int i, final int i2) {
        int i3;
        si1 si1Var2;
        s32 s32Var2;
        bg1 bg1Var4;
        int i4;
        i0 i0Var;
        ih1 ih1Var2 = ih1Var;
        bd5Var.getClass();
        s32Var.getClass();
        k44Var.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        zf1Var.getClass();
        ih1Var2.e0(422794451);
        if ((i & 6) == 0) {
            i3 = (ih1Var2.f(bd5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            si1Var2 = si1Var;
            i3 |= ih1Var2.f(si1Var2) ? 32 : 16;
        } else {
            si1Var2 = si1Var;
        }
        if ((i & 384) == 0) {
            s32Var2 = s32Var;
            i3 |= ih1Var2.f(s32Var2) ? 256 : 128;
        } else {
            s32Var2 = s32Var;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? ih1Var2.f(k44Var) : ih1Var2.h(k44Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            bg1Var4 = bg1Var;
            i3 |= ih1Var2.h(bg1Var4) ? 16384 : 8192;
        } else {
            bg1Var4 = bg1Var;
        }
        if ((i & 196608) == 0) {
            i3 |= ih1Var2.h(bg1Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= ih1Var2.h(zf1Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ih1Var2.f(g53Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ih1Var2.h(bg1Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ih1Var2.f(cu1Var) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (ih1Var2.f(r40Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i6 = i4 | 432;
        if ((i2 & 3072) == 0) {
            i6 |= (i2 & 4096) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 2048 : 1024;
        }
        int i7 = i6;
        if (ih1Var2.U(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true)) {
            ad5 ad5Var = bd5Var instanceof ad5 ? (ad5) bd5Var : null;
            String str = ad5Var != null ? ad5Var.a : null;
            if (str == null) {
                str = "";
            }
            String obj = ko4.S(str).toString();
            ih1Var2.d0(-1716402952);
            x41 x41Var = uq1.L;
            int Y = v23.Y(w70.s(x41Var, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(Y >= 16 ? Y : 16);
            i0 i0Var2 = new i0(x41Var);
            while (i0Var2.hasNext()) {
                Object next = i0Var2.next();
                linkedHashMap.put(next, ps1.U((uq1) next, ih1Var2));
            }
            ih1Var2.q(false);
            x41 x41Var2 = uq1.L;
            ArrayList arrayList = new ArrayList();
            x41Var2.getClass();
            i0 i0Var3 = new i0(x41Var2);
            while (i0Var3.hasNext()) {
                Object next2 = i0Var3.next();
                uq1 uq1Var = (uq1) next2;
                if (obj.length() == 0) {
                    i0Var = i0Var3;
                } else {
                    i0Var = i0Var3;
                    if (!ko4.t((CharSequence) v23.X(linkedHashMap, uq1Var), obj, true)) {
                        i0Var3 = i0Var;
                    }
                }
                arrayList.add(next2);
                i0Var3 = i0Var;
            }
            c81 c81Var = th4.c;
            g53 f = g53Var.f(c81Var);
            Object P = ih1Var2.P();
            if (P == yb0.a) {
                P = fj.s;
                ih1Var2.m0(P);
            }
            g53 V = kp0.V(tq4.a(f, t45.a, (PointerInputEventHandler) P), "widgetPicker");
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, V);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            b33.d(yfVar, null, ih1Var2, (i7 >> 9) & 14);
            rm1.d(si1Var, u42.G(or4.e0(c81Var), 0.0f, 10.0f, 0.0f, 0.0f, 13), ho4.d(2131756093, ih1Var2), zf1Var, null, true, null, yfVar, null, d7.I(1130181444, new mc5(bd5Var, bg1Var4, si1Var2, arrayList, s32Var2, k44Var, bg1Var2, bg1Var3, cu1Var, r40Var), ih1Var2), ih1Var, ((i5 >> 3) & 14) | 805502976 | ((i5 >> 9) & 7168) | ((i7 << 12) & 29360128), 336);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: pc5
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(i | 1);
                    int Z2 = e44.Z(i2);
                    xc5.g(bd5.this, si1Var, s32Var, k44Var, bg1Var, bg1Var2, zf1Var, g53Var, bg1Var3, cu1Var, r40Var, yfVar, (ih1) obj2, Z, Z2);
                    return t45.a;
                }
            };
        }
    }
}
