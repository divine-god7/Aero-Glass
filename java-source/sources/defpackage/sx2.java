package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sx2 {
    public static final lm4 a = or4.c0(0.98f, 441.0f, null, 4);
    public static final float b = 48.0f;
    public static final float c = 43.0f;
    public static final float d = 206.0f;
    public static final float e = 22.0f;
    public static final float f = 4.0f;
    public static final long g = wn4.f(50);
    public static final float h = 75.0f;
    public static final float i = 60.0f;
    public static final float j = 20.0f;
    public static final float k = 10.0f;
    public static final float l = 2.0f;
    public static final float m = 15.0f;
    public static final float n = 33.0f;
    public static final float o = 43.0f;
    public static final float p = 21.0f;
    public static final float q = 2.0f;
    public static final float r = 1.0f;
    public static final float s = 32.0f;
    public static final float t = 22.0f;
    public static final float u = 18.0f;
    public static final float v = 123.0f;
    public static final float w = 38.0f;
    public static final float x = 5.0f;

    public static final void a(ju2 ju2Var, boolean z, bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(113728974);
        int i3 = (ih1Var.d(ju2Var.ordinal()) ? 4 : 2) | i2 | (ih1Var.g(z) ? 32 : 16) | (ih1Var.h(bg1Var) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            ih1Var2 = ih1Var;
            vl1.d(null, null, null, 0.0f, d7.I(-909523286, new qx2(z, ju2Var, bg1Var), ih1Var), ih1Var2, 24576, 15);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new qx2(ju2Var, z, bg1Var, i2);
        }
    }

    public static final void b(bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(-265975316);
        byte b2 = 2;
        final boolean z = false;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            String d2 = ho4.d(2131755187, ih1Var);
            d53 d53Var = d53.a;
            g53 k2 = th4.k(d53Var, 44.0f);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new uw1(w83Var, (byte) 12);
                ih1Var.m0(P2);
            }
            g53 F = d7.F(k2, (bg1) P2);
            boolean f2 = ih1Var.f(d2);
            Object P3 = ih1Var.P();
            if (f2 || P3 == g70Var) {
                P3 = new rd((Object) d2, (Object) bg1Var, (Object) w83Var, (byte) 27);
                ih1Var.m0(P3);
            }
            g53 b3 = va4.b(F, false, (bg1) P3);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new tm0(bg1Var, w83Var, b2);
                ih1Var.m0(P4);
            }
            g53 V = kp0.V(tq4.a(b3, t45.a, (PointerInputEventHandler) P4), "lockDepth");
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, V);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            gr4 gr4Var = uf2.f;
            d52 d52Var = (d52) gr4Var.getValue();
            long b4 = b80.b(0.35f, b80.b);
            g53 k3 = th4.k(d53Var, 27.0f);
            if (ey0.a(3.0f, 0.0f) > 0 && ey0.a(3.0f, 0.0f) > 0) {
                final int i3 = 3;
                k3 = n63.C(k3, new bg1() { // from class: ry
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        t24 t24Var = (t24) obj;
                        float b5 = t24Var.H.b() * 3.0f;
                        float b6 = t24Var.H.b() * 3.0f;
                        t24Var.j((b5 <= 0.0f || b6 <= 0.0f) ? null : new qy(b5, b6, i3));
                        t24Var.t(e44.c);
                        t24Var.h(z);
                        return t45.a;
                    }
                });
            }
            r32.a(d52Var, null, k3, b4, ih1Var, 3120, 0);
            r32.a((d52) gr4Var.getValue(), null, th4.k(d53Var, 27.0f), b80.d, ih1Var, 3504, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new l60(bg1Var, i2, (byte) 24);
        }
    }

    public static final void c(int i2, zf1 zf1Var, ih1 ih1Var, String str, boolean z) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1993069124);
        int i3 = i2 | (ih1Var.f(str) ? 4 : 2) | (ih1Var2.g(z) ? 32 : 16) | (ih1Var2.h(zf1Var) ? 256 : 128);
        if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
            w83 F = ux5.F(zf1Var, ih1Var);
            g53 g2 = d7.g(th4.l(d53.a, v, w), q44.a);
            int i4 = i3 & 112;
            boolean z2 = i4 == 32;
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (z2 || P == g70Var) {
                P = new gi((byte) 15, z);
                ih1Var2.m0(P);
            }
            g53 p2 = d7.p(g2, (bg1) P);
            boolean f2 = (i4 == 32) | ih1Var2.f(F);
            Object P2 = ih1Var2.P();
            byte b2 = 3;
            if (f2 || P2 == g70Var) {
                P2 = new rl(z, F, b2);
                ih1Var2.m0(P2);
            }
            g53 b3 = va4.b(p2, false, (bg1) P2);
            boolean f3 = ih1Var2.f(F);
            Object P3 = ih1Var2.P();
            if (f3 || P3 == g70Var) {
                P3 = new aq1(F, b2);
                ih1Var2.m0(P3);
            }
            g53 a2 = tq4.a(b3, t45.a, (PointerInputEventHandler) P3);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, a2);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            nv4.b(str, null, z ? b80.d : b80.b(0.6f, b80.d), 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var2, i3 & 14, 0, 131066);
            ih1Var2 = ih1Var2;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new mx2(str, z, zf1Var, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public static final void d(final cz2 cz2Var, si1 si1Var, final long j2, final ab0 ab0Var, final bg1 bg1Var, final zf1 zf1Var, g53 g53Var, final boolean z, final gv0 gv0Var, final boolean z2, final Boolean bool, final bg1 bg1Var2, ih1 ih1Var, final int i2) {
        si1 si1Var2;
        g53 g53Var2;
        ih1 ih1Var2;
        gv0 gv0Var2;
        ai0 ai0Var;
        s31 s31Var;
        w83 w83Var;
        c81 c81Var;
        w83 w83Var2;
        Object obj;
        w83 w83Var3;
        boolean z3;
        ab0 ab0Var2;
        w83 w83Var4;
        Object obj2;
        byte b2;
        ?? r14;
        w83 w83Var5;
        boolean z4;
        ih1 ih1Var3;
        byte b3;
        ih1 ih1Var4 = ih1Var;
        hy hyVar = g70.w;
        cz2Var.getClass();
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var4.e0(-832018077);
        int i3 = i2 | (ih1Var4.h(cz2Var) ? 4 : 2) | (ih1Var4.f(si1Var) ? 32 : 16) | (ih1Var4.e(j2) ? 256 : 128) | (ih1Var4.h(bg1Var) ? 16384 : 8192) | (ih1Var4.h(zf1Var) ? 131072 : 65536) | 1572864 | (ih1Var4.g(z) ? 8388608 : 4194304) | (ih1Var4.f(gv0Var) ? 67108864 : 33554432) | (ih1Var4.g(z2) ? 536870912 : 268435456);
        int i4 = (ih1Var4.f(bool) ? (char) 4 : (char) 2) | (ih1Var4.h(bg1Var2) ? ' ' : (char) 16);
        if (ih1Var4.U(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            Object P = ih1Var4.P();
            Object obj3 = yb0.a;
            if (P == obj3) {
                P = ux5.x(cz2Var);
                ih1Var4.m0(P);
            }
            w83 w83Var6 = (w83) P;
            Object P2 = ih1Var4.P();
            if (P2 == obj3) {
                P2 = ux5.x(Boolean.valueOf(z));
                ih1Var4.m0(P2);
            }
            w83 w83Var7 = (w83) P2;
            Object P3 = ih1Var4.P();
            if (P3 == obj3) {
                P3 = ux5.x(null);
                ih1Var4.m0(P3);
            }
            w83 w83Var8 = (w83) P3;
            Object P4 = ih1Var4.P();
            if (P4 == obj3) {
                P4 = ux5.x(Boolean.valueOf(x92.j(bool, Boolean.TRUE)));
                ih1Var4.m0(P4);
            }
            w83 w83Var9 = (w83) P4;
            Object P5 = ih1Var4.P();
            if (P5 == obj3) {
                P5 = ux5.x(null);
                ih1Var4.m0(P5);
            }
            w83 w83Var10 = (w83) P5;
            gv0 gv0Var3 = (bool == null || ((Boolean) w83Var9.getValue()).booleanValue()) ? gv0Var : null;
            Object P6 = ih1Var4.P();
            if (P6 == obj3) {
                P6 = kp0.y(ih1Var4);
                ih1Var4.m0(P6);
            }
            ai0 ai0Var2 = (ai0) P6;
            boolean booleanValue = ((Boolean) ih1Var4.j(zy3.a)).booleanValue();
            Object P7 = ih1Var4.P();
            if (P7 == obj3) {
                P7 = u42.a(1.0f);
                ih1Var4.m0(P7);
            }
            re reVar = (re) P7;
            Object P8 = ih1Var4.P();
            byte b4 = 7;
            if (P8 == obj3) {
                ai0Var = ai0Var2;
                gv0Var2 = gv0Var3;
                P8 = new ab0(-328108779, true, new pw2(new i63(new ab0(-703201834, true, new uq0(new ab0(959848219, true, new be4(ab0Var, b4)), (byte) 1))), (byte) 16));
                ih1Var4.m0(P8);
            } else {
                gv0Var2 = gv0Var3;
                ai0Var = ai0Var2;
            }
            pg1 pg1Var = (pg1) P8;
            boolean h2 = ((i3 & 29360128) == 8388608) | ih1Var4.h(reVar) | ih1Var4.g(booleanValue);
            Object P9 = ih1Var4.P();
            if (h2 || P9 == obj3) {
                P9 = new rx2(z, reVar, booleanValue, null);
                ih1Var4.m0(P9);
            }
            t45 t45Var = t45.a;
            kp0.n((pg1) P9, ih1Var4, t45Var);
            int i5 = i3 & 458752;
            boolean z5 = i5 == 131072;
            Object P10 = ih1Var4.P();
            if (z5 || P10 == obj3) {
                P10 = new c((Object) zf1Var, (Object) w83Var10, (Object) w83Var8, (byte) 24);
                ih1Var4.m0(P10);
            }
            n63.a(false, (zf1) P10, ih1Var4, 0, 1);
            c81 c81Var2 = th4.c;
            Object P11 = ih1Var4.P();
            if (P11 == obj3) {
                P11 = new ku2((byte) 13);
                ih1Var4.m0(P11);
            }
            g53 V = kp0.V(d7.p(c81Var2, (bg1) P11), "lockEditor");
            hy hyVar2 = g70.p;
            i33 c2 = wz.c(hyVar2, false);
            int hashCode = Long.hashCode(ih1Var4.T);
            to3 l2 = ih1Var4.l();
            g53 U = w70.U(ih1Var4, V);
            sb0.d.getClass();
            ih1Var4.g0();
            boolean z6 = ih1Var4.S;
            zf1 zf1Var2 = gl2.g0;
            if (z6) {
                ih1Var4.k(zf1Var2);
            } else {
                ih1Var4.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var4, c2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var4, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var4, valueOf);
            lo4.c(ih1Var4);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var4, U);
            ih1Var4.d0(1821082292);
            boolean booleanValue2 = ((Boolean) w83Var7.getValue()).booleanValue();
            s31 s31Var2 = s31.o;
            d53 d53Var = d53.a;
            b00 b00Var = b00.a;
            if (booleanValue2) {
                gv0 gv0Var4 = gv0Var2;
                ih1Var4.d0(1822999269);
                ih1Var4.q(false);
                pg1Var.f(ih1Var4, 0);
                mw2 mw2Var = new mw2();
                cz2 cz2Var2 = (cz2) w83Var6.getValue();
                float f2 = ((cz2) w83Var6.getValue()).f;
                Object P12 = ih1Var4.P();
                if (P12 == obj3) {
                    s31Var = s31Var2;
                    w83Var = w83Var8;
                    P12 = new by1(w83Var, (byte) 4);
                    ih1Var4.m0(P12);
                } else {
                    s31Var = s31Var2;
                    w83Var = w83Var8;
                }
                zf1 zf1Var3 = (zf1) P12;
                Object P13 = ih1Var4.P();
                if (P13 == obj3) {
                    c81Var = c81Var2;
                    w83Var2 = w83Var6;
                    P13 = new uw1(w83Var2, (byte) 7);
                    ih1Var4.m0(P13);
                } else {
                    c81Var = c81Var2;
                    w83Var2 = w83Var6;
                }
                bg1 bg1Var3 = (bg1) P13;
                Object P14 = ih1Var4.P();
                if (P14 == obj3) {
                    P14 = new by1(w83Var, (byte) 5);
                    ih1Var4.m0(P14);
                }
                zf1 zf1Var4 = (zf1) P14;
                Object P15 = ih1Var4.P();
                if (P15 == obj3) {
                    P15 = new uw1(w83Var2, (byte) 8);
                    ih1Var4.m0(P15);
                }
                bg1 bg1Var4 = (bg1) P15;
                Object P16 = ih1Var4.P();
                if (P16 == obj3) {
                    P16 = new uw1(w83Var, (byte) 13);
                    ih1Var4.m0(P16);
                }
                bg1 bg1Var5 = (bg1) P16;
                Object P17 = ih1Var4.P();
                if (P17 == obj3) {
                    P17 = new uw1(w83Var2, (byte) 14);
                    ih1Var4.m0(P17);
                }
                bg1 bg1Var6 = (bg1) P17;
                if (bool == null) {
                    ih1Var4.d0(1824060026);
                    ih1Var4.q(false);
                    obj = obj3;
                    z3 = false;
                    w83Var3 = w83Var10;
                    ab0Var2 = null;
                } else {
                    ih1Var4.d0(1824060027);
                    obj = obj3;
                    w83Var3 = w83Var10;
                    ab0 I = d7.I(2090028720, new el(w83Var3, (byte) 4), ih1Var4);
                    z3 = false;
                    ih1Var4.q(false);
                    ab0Var2 = I;
                }
                c81 c81Var3 = c81Var;
                w83 w83Var11 = w83Var3;
                w83 w83Var12 = w83Var;
                w83 w83Var13 = w83Var2;
                Object obj4 = obj;
                bz2.h(si1Var, s31Var, null, false, false, mw2Var, null, j2, gv0Var4, cz2Var2, null, new lu2(f2, zf1Var3, bg1Var3, zf1Var4, bg1Var4, bg1Var5, bg1Var6, ab0Var2, 2), 0, 0, false, false, ih1Var4, ((i3 >> 3) & 14) | 28080 | ((i3 << 15) & 29360128), 0, 125504);
                ih1 ih1Var5 = ih1Var4;
                if (((o21) w83Var12.getValue()) != null) {
                    ih1Var5.d0(1824291535);
                    Object P18 = ih1Var5.P();
                    obj2 = obj4;
                    if (P18 == obj2) {
                        w83Var4 = w83Var12;
                        b2 = 4;
                        P18 = new aq1(w83Var4, b2);
                        ih1Var5.m0(P18);
                    } else {
                        w83Var4 = w83Var12;
                        b2 = 4;
                    }
                    r14 = 0;
                    wz.a(tq4.a(c81Var3, t45Var, (PointerInputEventHandler) P18), ih1Var5, 0);
                    ih1Var5.q(false);
                } else {
                    w83Var4 = w83Var12;
                    obj2 = obj4;
                    b2 = 4;
                    r14 = 0;
                    ih1Var5.d0(1824404933);
                    ih1Var5.q(false);
                }
                g53Var2 = d53Var;
                g53 D = u42.D(or4.e0(th4.d(g53Var2, 1.0f)), e, f);
                u44 a2 = t44.a(x92.f, g70.y, ih1Var5, 6);
                int hashCode2 = Long.hashCode(ih1Var5.T);
                to3 l3 = ih1Var5.l();
                g53 U2 = w70.U(ih1Var5, D);
                ih1Var5.g0();
                if (ih1Var5.S) {
                    ih1Var5.k(zf1Var2);
                } else {
                    ih1Var5.p0();
                }
                lo4.d(eb0Var, ih1Var5, a2);
                lo4.d(eb0Var2, ih1Var5, l3);
                ru3.u(hashCode2, ih1Var5, eb0Var3, ih1Var5);
                lo4.d(eb0Var4, ih1Var5, U2);
                int i6 = i3 & 112;
                wi1 wi1Var = wi1.Small;
                hj1.a(zf1Var, si1Var, kp0.V(g53Var2, "lockCancel"), false, null, wi1Var, null, gy5.b, ih1Var5, ((i3 >> 15) & 14) | 12779904 | i6, 88);
                boolean z7 = ((i4 & 112) == 32 ? true : r14) | ((i4 & 14) == b2 ? true : r14) | ((i3 & 57344) == 16384 ? true : r14);
                Object P19 = ih1Var5.P();
                if (z7 || P19 == obj2) {
                    Object saVar = new sa(bool, bg1Var2, bg1Var, w83Var9, w83Var13, (byte) 6);
                    w83Var5 = w83Var9;
                    ih1Var5.m0(saVar);
                    P19 = saVar;
                } else {
                    w83Var5 = w83Var9;
                }
                hj1.a((zf1) P19, si1Var, kp0.V(g53Var2, "lockDone"), false, null, wi1Var, null, gy5.c, ih1Var5, i6 | 12779904, 88);
                z4 = true;
                ih1Var5.q(true);
                boolean z8 = ((o21) w83Var4.getValue()) != null ? true : r14;
                g53 a3 = b00Var.a(g53Var2, hyVar);
                ix2 ix2Var = new ix2(si1Var, w83Var4, j2, w83Var13, z2);
                si1Var2 = si1Var;
                b33.f(z8, a3, false, d7.I(-1080734107, ix2Var, ih1Var5), ih1Var5, 3072, 4);
                b33.e((vy3) w83Var11.getValue(), null, false, d7.I(2049337546, new jx2(si1Var2, w83Var5, w83Var11, r14), ih1Var5), ih1Var5, 3072, 6);
                ih1Var5.q(r14);
                ih1Var3 = ih1Var5;
            } else {
                ih1Var4.d0(1820947534);
                float i7 = rm1.i(0, 1, ih1Var4);
                boolean h3 = ih1Var4.h(reVar) | ih1Var4.c(i7);
                Object P20 = ih1Var4.P();
                if (h3 || P20 == obj3) {
                    b3 = 1;
                    P20 = new p50(reVar, i7, b3);
                    ih1Var4.m0(P20);
                } else {
                    b3 = 1;
                }
                g53 C = n63.C(c81Var2, (bg1) P20);
                byte b5 = i5 == 131072 ? b3 : (byte) 0;
                Object P21 = ih1Var4.P();
                if (b5 != 0 || P21 == obj3) {
                    P21 = new om(zf1Var, (byte) 14);
                    ih1Var4.m0(P21);
                }
                g53 a4 = tq4.a(C, t45Var, (PointerInputEventHandler) P21);
                byte b6 = i5 == 131072 ? b3 : (byte) 0;
                Object P22 = ih1Var4.P();
                if (b6 != 0 || P22 == obj3) {
                    P22 = new om(zf1Var, (byte) 15);
                    ih1Var4.m0(P22);
                }
                g53 a5 = tq4.a(a4, t45Var, (PointerInputEventHandler) P22);
                i33 c3 = wz.c(hyVar2, false);
                int hashCode3 = Long.hashCode(ih1Var4.T);
                to3 l4 = ih1Var4.l();
                g53 U3 = w70.U(ih1Var4, a5);
                ih1Var4.g0();
                if (ih1Var4.S) {
                    ih1Var4.k(zf1Var2);
                } else {
                    ih1Var4.p0();
                }
                lo4.d(eb0Var, ih1Var4, c3);
                lo4.d(eb0Var2, ih1Var4, l4);
                ru3.u(hashCode3, ih1Var4, eb0Var3, ih1Var4);
                lo4.d(eb0Var4, ih1Var4, U3);
                pg1Var.f(ih1Var4, 0);
                ai0 ai0Var3 = ai0Var;
                bz2.h(si1Var, s31Var2, null, false, false, new mw2(), null, j2, gv0Var2, (cz2) w83Var6.getValue(), null, new lu2(((cz2) w83Var6.getValue()).f, null, null, null, null, null, null, null, 508), 0, 0, false, false, ih1Var4, ((i3 >> 3) & 14) | 28080 | ((i3 << 15) & 29360128), 0, 125504);
                ih1 ih1Var6 = ih1Var4;
                ih1Var6.q(true);
                boolean h4 = ih1Var6.h(ai0Var3) | ih1Var6.h(reVar) | ih1Var6.g(booleanValue);
                Object P23 = ih1Var6.P();
                if (h4 || P23 == obj3) {
                    P23 = new lx2(ai0Var3, reVar, booleanValue, w83Var7);
                    ih1Var6.m0(P23);
                }
                hj1.a((zf1) P23, si1Var, kp0.V(th4.n(u42.G(b00Var.a(d53Var, hyVar), 0.0f, 0.0f, 0.0f, c, 7), d, 0.0f, 2), "lockCustomize"), false, null, wi1.Large, null, gy5.a, ih1Var6, (i3 & 112) | 12779520, 88);
                ih1Var6.q(false);
                ih1Var6.q(false);
                z4 = true;
                g53Var2 = d53Var;
                si1Var2 = si1Var;
                ih1Var3 = ih1Var6;
            }
            ih1Var3.q(z4);
            ih1Var2 = ih1Var3;
        } else {
            si1Var2 = si1Var;
            ih1Var4.X();
            g53Var2 = g53Var;
            ih1Var2 = ih1Var4;
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            final si1 si1Var3 = si1Var2;
            final g53 g53Var3 = g53Var2;
            u2.d = new pg1(si1Var3, j2, ab0Var, bg1Var, zf1Var, g53Var3, z, gv0Var, z2, bool, bg1Var2, i2) { // from class: kx2
                public final /* synthetic */ si1 p;
                public final /* synthetic */ long q;
                public final /* synthetic */ ab0 r;
                public final /* synthetic */ bg1 s;
                public final /* synthetic */ zf1 t;
                public final /* synthetic */ g53 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ gv0 w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ Boolean y;
                public final /* synthetic */ bg1 z;

                @Override // defpackage.pg1
                public final Object f(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int Z = e44.Z(3073);
                    sx2.d(cz2.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (ih1) obj5, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v42, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v45 */
    public static final void e(final cz2 cz2Var, long j2, bg1 bg1Var, ih1 ih1Var, int i2) {
        final bg1 bg1Var2;
        ih1 ih1Var2;
        g70 g70Var;
        boolean z;
        final byte b2;
        boolean z2;
        eb0 eb0Var;
        boolean z3;
        eb0 eb0Var2;
        String e2;
        eb0 eb0Var3;
        i0 i0Var;
        iu2 iu2Var;
        g53 g53Var;
        Object loVar;
        d53 d53Var;
        eb0 eb0Var4;
        int i3;
        iu2 iu2Var2;
        eb0 eb0Var5;
        eb0 eb0Var6;
        gy gyVar;
        boolean z4;
        hy hyVar;
        eb0 eb0Var7;
        eb0 eb0Var8;
        Context context;
        boolean z5;
        int i4;
        i0 i0Var2;
        eb0 eb0Var9;
        eb0 eb0Var10;
        g53 g53Var2;
        Object loVar2;
        g70 g70Var2;
        d53 d53Var2;
        gy gyVar2;
        int i5;
        pu2 pu2Var;
        Context context2;
        boolean z6;
        bg1 bg1Var3;
        boolean z7;
        ih1 ih1Var3 = ih1Var;
        eb0 eb0Var11 = c53.r;
        eb0 eb0Var12 = c53.u;
        eb0 eb0Var13 = c53.s;
        eb0 eb0Var14 = c53.t;
        hy hyVar2 = g70.t;
        gy gyVar3 = g70.y;
        ih1Var3.e0(537054585);
        int i6 = i2 | (ih1Var3.h(cz2Var) ? 4 : 2) | (ih1Var3.e(j2) ? 32 : 16);
        if (ih1Var3.U(i6 & 1, (i6 & 147) != 146)) {
            Context context3 = (Context) ih1Var3.j(e7.b);
            d53 d53Var3 = d53.a;
            g53 E = u42.E(th4.d(d53Var3, 1.0f), s, 0.0f, 2);
            y80 a2 = w80.a(x92.b, g70.B, ih1Var3, 0);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l2 = ih1Var3.l();
            g53 U = w70.U(ih1Var3, E);
            sb0.d.getClass();
            ih1Var3.g0();
            boolean z8 = ih1Var3.S;
            sf2 sf2Var = gl2.g0;
            if (z8) {
                ih1Var3.k(sf2Var);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var14, ih1Var3, a2);
            lo4.d(eb0Var13, ih1Var3, l2);
            ru3.u(hashCode, ih1Var3, eb0Var12, ih1Var3);
            lo4.d(eb0Var11, ih1Var3, U);
            g53 c2 = ef6.c(th4.d(d53Var3, 1.0f), ef6.b(ih1Var3), false);
            int i7 = i6;
            u44 a3 = t44.a(new np(j, true, new kp((byte) 0)), gyVar3, ih1Var3, 6);
            int hashCode2 = Long.hashCode(ih1Var3.T);
            to3 l3 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, c2);
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(sf2Var);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var14, ih1Var3, a3);
            lo4.d(eb0Var13, ih1Var3, l3);
            ru3.u(hashCode2, ih1Var3, eb0Var12, ih1Var3);
            lo4.d(eb0Var11, ih1Var3, U2);
            ih1Var3.d0(-1092429960);
            x41 x41Var = pu2.r;
            x41Var.getClass();
            i0 i0Var3 = new i0(x41Var);
            ih1 ih1Var4 = ih1Var3;
            while (true) {
                boolean hasNext = i0Var3.hasNext();
                g70 g70Var3 = yb0.a;
                if (hasNext) {
                    pu2 pu2Var2 = (pu2) i0Var3.next();
                    if (pu2Var2 == cz2Var.a) {
                        context = context3;
                        z5 = true;
                    } else {
                        context = context3;
                        z5 = false;
                    }
                    switch (pu2Var2.ordinal()) {
                        case u42.s /* 0 */:
                            i4 = 2131755194;
                            break;
                        case 1:
                            i4 = 2131755197;
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            i4 = 2131755201;
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            i4 = 2131755199;
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            i4 = 2131755200;
                            break;
                        case 5:
                            i4 = 2131755196;
                            break;
                        case 6:
                            i4 = 2131755198;
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            i4 = 2131755193;
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            i4 = 2131755195;
                            break;
                        default:
                            g24.c();
                            return;
                    }
                    String d2 = ho4.d(i4, ih1Var4);
                    Context context4 = context;
                    g53 l4 = th4.l(d53Var3, h, i);
                    if (z5) {
                        eb0Var9 = eb0Var11;
                        eb0Var10 = eb0Var12;
                        i0Var2 = i0Var3;
                        g53Var2 = zo6.a(d53Var3, l, b80.b(0.3f, b80.d), q44.a(k));
                    } else {
                        i0Var2 = i0Var3;
                        eb0Var9 = eb0Var11;
                        eb0Var10 = eb0Var12;
                        g53Var2 = d53Var3;
                    }
                    g53 f2 = l4.f(g53Var2);
                    boolean f3 = ih1Var4.f(d2) | ih1Var4.g(z5) | ih1Var4.h(cz2Var) | ih1Var4.d(pu2Var2.ordinal());
                    Object P = ih1Var4.P();
                    if (f3 || P == g70Var3) {
                        g70Var2 = g70Var3;
                        d53Var2 = d53Var3;
                        gyVar2 = gyVar3;
                        i5 = i7;
                        pu2Var = pu2Var2;
                        context2 = context4;
                        z6 = false;
                        bg1Var3 = bg1Var;
                        loVar2 = new lo(d2, z5, bg1Var3, cz2Var, pu2Var, (byte) 3);
                        ih1Var4.m0(loVar2);
                    } else {
                        g70Var2 = g70Var3;
                        loVar2 = P;
                        d53Var2 = d53Var3;
                        gyVar2 = gyVar3;
                        i5 = i7;
                        pu2Var = pu2Var2;
                        context2 = context4;
                        z6 = false;
                        bg1Var3 = bg1Var;
                    }
                    g53 b3 = va4.b(f2, z6, (bg1) loVar2);
                    boolean h2 = ih1Var4.h(cz2Var) | ih1Var4.d(pu2Var.ordinal());
                    Object P2 = ih1Var4.P();
                    if (h2 || P2 == g70Var2) {
                        z7 = 1;
                        P2 = new ag0(bg1Var3, cz2Var, pu2Var, z7);
                        ih1Var4.m0(P2);
                    } else {
                        z7 = 1;
                    }
                    g53 b4 = tq4.b(b3, pu2Var, cz2Var, (PointerInputEventHandler) P2);
                    i33 c3 = wz.c(hyVar2, z6);
                    int hashCode3 = Long.hashCode(ih1Var4.T);
                    to3 l5 = ih1Var4.l();
                    g53 U3 = w70.U(ih1Var4, b4);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(eb0Var14, ih1Var4, c3);
                    lo4.d(eb0Var13, ih1Var4, l5);
                    eb0 eb0Var15 = eb0Var10;
                    ru3.u(hashCode3, ih1Var4, eb0Var15, ih1Var4);
                    eb0 eb0Var16 = eb0Var9;
                    lo4.d(eb0Var16, ih1Var4, U3);
                    Context context5 = context2;
                    nv4.b("12", null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, new iw4(b80.d, g, null, new pt2(new k44(rz2.c(context5, pu2Var))), 0L, 0, 0L, 16777180), ih1Var, 6, 0, 131070);
                    ih1 ih1Var5 = ih1Var;
                    ih1Var5.q(z7);
                    eb0Var12 = eb0Var15;
                    eb0Var13 = eb0Var13;
                    eb0Var14 = eb0Var14;
                    d53Var3 = d53Var2;
                    i0Var3 = i0Var2;
                    i7 = i5;
                    gyVar3 = gyVar2;
                    context3 = context5;
                    hyVar2 = hyVar2;
                    eb0Var11 = eb0Var16;
                    ih1Var4 = ih1Var5;
                } else {
                    eb0 eb0Var17 = eb0Var12;
                    final bg1 bg1Var4 = bg1Var;
                    d53 d53Var4 = d53Var3;
                    eb0 eb0Var18 = eb0Var11;
                    eb0 eb0Var19 = eb0Var13;
                    eb0 eb0Var20 = eb0Var14;
                    hy hyVar3 = hyVar2;
                    gy gyVar4 = gyVar3;
                    int i8 = i7;
                    final byte b5 = 0;
                    ih1Var4.q(false);
                    ih1Var4.q(true);
                    pu2 pu2Var3 = cz2Var.a;
                    boolean z9 = cz2Var.e;
                    if (pu2Var3.o) {
                        ih1Var4.d0(-1147228377);
                        String d3 = ho4.d(2131755214, ih1Var4);
                        float f4 = cz2Var.b;
                        boolean h3 = ih1Var4.h(cz2Var);
                        Object P3 = ih1Var4.P();
                        if (h3 || P3 == g70Var3) {
                            P3 = new bg1() { // from class: nx2
                                @Override // defpackage.bg1
                                public final Object k(Object obj) {
                                    byte b6 = b5;
                                    t45 t45Var = t45.a;
                                    bg1 bg1Var5 = bg1Var4;
                                    switch (b6) {
                                        case u42.s /* 0 */:
                                            bg1Var5.k(cz2.a(cz2Var, null, ((Float) obj).floatValue(), null, 0.0f, false, 0.0f, null, null, null, null, 2045));
                                            break;
                                        default:
                                            bg1Var5.k(cz2.a(cz2Var, null, 0.0f, null, ((Float) obj).floatValue(), false, 0.0f, null, null, null, null, 2039));
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var4.m0(P3);
                        }
                        bg1 bg1Var5 = (bg1) P3;
                        g53 G = u42.G(th4.d(d53Var4, 1.0f), 0.0f, m, 0.0f, 0.0f, 13);
                        boolean f5 = ih1Var4.f(d3);
                        Object P4 = ih1Var4.P();
                        if (f5 || P4 == g70Var3) {
                            P4 = new ab2(d3, (byte) 1);
                            ih1Var4.m0(P4);
                        }
                        g53 V = kp0.V(va4.b(G, false, (bg1) P4), "lockWeight");
                        z = z9;
                        g70Var = g70Var3;
                        ez6.a(f4, bg1Var5, V, null, 0, false, ih1Var4, 0, 56);
                        ih1Var4.q(false);
                    } else {
                        g70Var = g70Var3;
                        z = z9;
                        ih1Var4.d0(-1146786317);
                        ih1Var4.q(false);
                    }
                    g53 e3 = th4.e(th4.d(u42.E(d53Var4, 0.0f, t, 1), 1.0f), r);
                    Object P5 = ih1Var4.P();
                    g70 g70Var4 = g70Var;
                    if (P5 == g70Var4) {
                        P5 = new ku2((byte) 14);
                        ih1Var4.m0(P5);
                    }
                    wz.a(d7.p(e3, (bg1) P5), ih1Var4, 0);
                    g53 c4 = ef6.c(th4.d(d53Var4, 1.0f), ef6.b(ih1Var4), false);
                    u44 a4 = t44.a(new np(p, true, new kp((byte) 0)), g70.z, ih1Var4, 54);
                    int hashCode4 = Long.hashCode(ih1Var4.T);
                    to3 l6 = ih1Var4.l();
                    g53 U4 = w70.U(ih1Var4, c4);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(eb0Var20, ih1Var4, a4);
                    lo4.d(eb0Var19, ih1Var4, l6);
                    ru3.u(hashCode4, ih1Var4, eb0Var17, ih1Var4);
                    lo4.d(eb0Var18, ih1Var4, U4);
                    ih1Var4.d0(1033423723);
                    x41 x41Var2 = iu2.r;
                    x41Var2.getClass();
                    i0 i0Var4 = new i0(x41Var2);
                    int i9 = 0;
                    while (i0Var4.hasNext()) {
                        Object next = i0Var4.next();
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            w70.g0();
                            throw null;
                        }
                        iu2 iu2Var3 = (iu2) next;
                        if (iu2Var3 == cz2Var.c) {
                            eb0Var = eb0Var19;
                            z3 = true;
                        } else {
                            eb0Var = eb0Var19;
                            z3 = false;
                        }
                        int i11 = i9;
                        if (iu2Var3 == iu2.p) {
                            eb0Var2 = eb0Var17;
                            e2 = ru3.l(ih1Var4, 496461388, 2131755213, ih1Var4, false);
                        } else {
                            eb0Var2 = eb0Var17;
                            ih1Var4.d0(496559503);
                            e2 = ho4.e(2131755184, new Object[]{Integer.valueOf(i11)}, ih1Var4);
                            ih1Var4.q(false);
                        }
                        String str = e2;
                        g53 k2 = th4.k(d53Var4, o);
                        if (z3) {
                            i0Var = i0Var4;
                            iu2Var = iu2Var3;
                            eb0Var3 = eb0Var20;
                            g53Var = zo6.a(d53Var4, q, b80.d, q44.a);
                        } else {
                            eb0Var3 = eb0Var20;
                            i0Var = i0Var4;
                            iu2Var = iu2Var3;
                            g53Var = d53Var4;
                        }
                        g53 f6 = k2.f(g53Var);
                        boolean f7 = ih1Var4.f(str) | ih1Var4.g(z3) | ih1Var4.h(cz2Var) | ih1Var4.d(iu2Var.ordinal());
                        Object P6 = ih1Var4.P();
                        if (f7 || P6 == g70Var4) {
                            bg1Var4 = bg1Var;
                            d53Var = d53Var4;
                            eb0Var4 = eb0Var;
                            i3 = i10;
                            iu2Var2 = iu2Var;
                            eb0Var5 = eb0Var3;
                            eb0Var6 = eb0Var2;
                            gyVar = gyVar4;
                            z4 = z;
                            hyVar = hyVar3;
                            loVar = new lo(str, z3, bg1Var4, cz2Var, iu2Var2, (byte) 4);
                            ih1Var4.m0(loVar);
                        } else {
                            loVar = P6;
                            d53Var = d53Var4;
                            eb0Var4 = eb0Var;
                            i3 = i10;
                            iu2Var2 = iu2Var;
                            eb0Var5 = eb0Var3;
                            eb0Var6 = eb0Var2;
                            gyVar = gyVar4;
                            bg1Var4 = bg1Var;
                            z4 = z;
                            hyVar = hyVar3;
                        }
                        g53 b6 = va4.b(f6, false, (bg1) loVar);
                        boolean h4 = ih1Var4.h(cz2Var) | ih1Var4.d(iu2Var2.ordinal());
                        Object P7 = ih1Var4.P();
                        if (h4 || P7 == g70Var4) {
                            P7 = new ag0(bg1Var4, cz2Var, iu2Var2, (byte) 2);
                            ih1Var4.m0(P7);
                        }
                        g53 b7 = tq4.b(b6, iu2Var2, cz2Var, (PointerInputEventHandler) P7);
                        i33 c5 = wz.c(hyVar, false);
                        int hashCode5 = Long.hashCode(ih1Var4.T);
                        to3 l7 = ih1Var4.l();
                        g53 U5 = w70.U(ih1Var4, b7);
                        sb0.d.getClass();
                        ih1Var4.g0();
                        if (ih1Var4.S) {
                            ih1Var4.k(sf2Var);
                        } else {
                            ih1Var4.p0();
                        }
                        lo4.d(eb0Var5, ih1Var4, c5);
                        lo4.d(eb0Var4, ih1Var4, l7);
                        ru3.u(hashCode5, ih1Var4, eb0Var6, ih1Var4);
                        lo4.d(eb0Var18, ih1Var4, U5);
                        d53Var4 = d53Var;
                        g53 g2 = d7.g(th4.k(d53Var4, n), q44.a);
                        boolean d4 = ih1Var4.d(iu2Var2.ordinal()) | ((i8 & 112) == 32);
                        Object P8 = ih1Var4.P();
                        if (d4 || P8 == g70Var4) {
                            eb0Var7 = eb0Var4;
                            eb0Var8 = eb0Var5;
                            P8 = new cs0((Object) iu2Var2, j2, (byte) 7);
                            ih1Var4.m0(P8);
                        } else {
                            eb0Var7 = eb0Var4;
                            eb0Var8 = eb0Var5;
                        }
                        wz.a(d7.p(g2, (bg1) P8), ih1Var4, 0);
                        ih1Var4.q(true);
                        hyVar3 = hyVar;
                        eb0Var17 = eb0Var6;
                        i9 = i3;
                        i0Var4 = i0Var;
                        z = z4;
                        eb0Var19 = eb0Var7;
                        eb0Var20 = eb0Var8;
                        gyVar4 = gyVar;
                    }
                    eb0 eb0Var21 = eb0Var17;
                    eb0 eb0Var22 = eb0Var19;
                    eb0 eb0Var23 = eb0Var20;
                    boolean z10 = z;
                    gy gyVar5 = gyVar4;
                    final byte b8 = 1;
                    ih1Var4.q(false);
                    ih1Var4.q(true);
                    String d5 = ho4.d(2131755207, ih1Var4);
                    float f8 = cz2Var.d;
                    boolean h5 = ih1Var4.h(cz2Var);
                    Object P9 = ih1Var4.P();
                    if (h5 || P9 == g70Var4) {
                        P9 = new bg1() { // from class: nx2
                            @Override // defpackage.bg1
                            public final Object k(Object obj) {
                                byte b62 = b8;
                                t45 t45Var = t45.a;
                                bg1 bg1Var52 = bg1Var4;
                                switch (b62) {
                                    case u42.s /* 0 */:
                                        bg1Var52.k(cz2.a(cz2Var, null, ((Float) obj).floatValue(), null, 0.0f, false, 0.0f, null, null, null, null, 2045));
                                        break;
                                    default:
                                        bg1Var52.k(cz2.a(cz2Var, null, 0.0f, null, ((Float) obj).floatValue(), false, 0.0f, null, null, null, null, 2039));
                                        break;
                                }
                                return t45Var;
                            }
                        };
                        ih1Var4.m0(P9);
                    }
                    bg1 bg1Var6 = (bg1) P9;
                    g53 d6 = th4.d(d53Var4, 1.0f);
                    float f9 = t;
                    g53 G2 = u42.G(d6, 0.0f, f9, 0.0f, 0.0f, 13);
                    boolean f10 = ih1Var4.f(d5);
                    Object P10 = ih1Var4.P();
                    if (f10 || P10 == g70Var4) {
                        P10 = new ab2(d5, (byte) 2);
                        ih1Var4.m0(P10);
                    }
                    ez6.a(f8, bg1Var6, va4.b(G2, false, (bg1) P10), new j70(0.2f, 1.0f), 0, false, ih1Var4, 0, 48);
                    ih1Var2 = ih1Var4;
                    g53 G3 = u42.G(th4.d(d53Var4, 1.0f), 0.0f, f9, 0.0f, u, 5);
                    u44 a5 = t44.a(new np(x, true, new jp((byte) 1)), gyVar5, ih1Var2, 6);
                    int hashCode6 = Long.hashCode(ih1Var2.T);
                    to3 l8 = ih1Var2.l();
                    g53 U6 = w70.U(ih1Var2, G3);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var23, ih1Var2, a5);
                    lo4.d(eb0Var22, ih1Var2, l8);
                    ru3.u(hashCode6, ih1Var2, eb0Var21, ih1Var2);
                    lo4.d(eb0Var18, ih1Var2, U6);
                    String d7 = ho4.d(2131755202, ih1Var2);
                    boolean z11 = !z10;
                    boolean h6 = ih1Var2.h(cz2Var);
                    Object P11 = ih1Var2.P();
                    if (h6 || P11 == g70Var4) {
                        bg1Var2 = bg1Var;
                        b2 = 0;
                        P11 = new zf1() { // from class: ox2
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b9 = b2;
                                t45 t45Var = t45.a;
                                bg1 bg1Var7 = bg1Var2;
                                switch (b9) {
                                    case u42.s /* 0 */:
                                        bg1Var7.k(cz2.a(cz2Var, null, 0.0f, null, 0.0f, false, 0.0f, null, null, null, null, 2031));
                                        break;
                                    default:
                                        bg1Var7.k(cz2.a(cz2Var, null, 0.0f, null, 0.0f, true, 0.0f, null, null, null, null, 2031));
                                        break;
                                }
                                return t45Var;
                            }
                        };
                        ih1Var2.m0(P11);
                    } else {
                        bg1Var2 = bg1Var;
                        b2 = 0;
                    }
                    c(b2, (zf1) P11, ih1Var2, d7, z11);
                    String d8 = ho4.d(2131755210, ih1Var2);
                    boolean h7 = ih1Var2.h(cz2Var);
                    Object P12 = ih1Var2.P();
                    if (h7 || P12 == g70Var4) {
                        z2 = true;
                        final boolean z12 = true ? 1 : 0;
                        P12 = new zf1() { // from class: ox2
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b9 = z12;
                                t45 t45Var = t45.a;
                                bg1 bg1Var7 = bg1Var2;
                                switch (b9) {
                                    case u42.s /* 0 */:
                                        bg1Var7.k(cz2.a(cz2Var, null, 0.0f, null, 0.0f, false, 0.0f, null, null, null, null, 2031));
                                        break;
                                    default:
                                        bg1Var7.k(cz2.a(cz2Var, null, 0.0f, null, 0.0f, true, 0.0f, null, null, null, null, 2031));
                                        break;
                                }
                                return t45Var;
                            }
                        };
                        ih1Var2.m0(P12);
                    } else {
                        z2 = true;
                    }
                    c(0, (zf1) P12, ih1Var2, d8, z10);
                    ih1Var2.q(z2);
                    ih1Var2.q(z2);
                }
            }
        } else {
            bg1Var2 = bg1Var;
            ih1Var2 = ih1Var3;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new o7((Object) cz2Var, j2, (Object) bg1Var2, i2, (byte) 3);
        }
    }

    public static final void f(cz2 cz2Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(-1199635943);
        int i3 = (ih1Var.h(cz2Var) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var2 = ih1Var;
            vl1.d(null, null, ho4.d(2131755219, ih1Var), 0.0f, d7.I(-465027083, new px2(cz2Var, bg1Var), ih1Var), ih1Var2, 24576, 11);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new px2(cz2Var, bg1Var, i2);
        }
    }
}
