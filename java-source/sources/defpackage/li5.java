package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class li5 {
    public static final lm4 a = or4.c0(0.6f, 500.0f, null, 4);
    public static final lm4 b = or4.c0(0.86f, 228.0f, null, 4);
    public static final float c = 56.0f;
    public static final long d = x92.c(4294916912L);
    public static final float e = 12.0f;
    public static final float f = 20.0f;
    public static final float g = 6.0f;
    public static final float h = 8.0f;
    public static final float i = 6.0f;
    public static final long j;
    public static final float k;
    public static final float l;
    public static final lm4 m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final mf4 s;
    public static final float t;
    public static final float u;

    static {
        iw4 iw4Var = uo.k;
        j = wn4.j(lw4.c(iw4Var.b.c) * lw4.c(iw4Var.a.b), 4294967296L);
        k = 36.0f;
        l = 24.0f;
        m = or4.c0(1.0f, 300.0f, null, 4);
        n = 64.0f;
        o = 16.0f;
        p = 12.0f;
        q = 14.0f;
        r = 7.0f;
        s = new mf4(b80.b(0.45f, b80.b), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L), 4.0f);
        t = 56.0f;
        u = 3.0f;
    }

    public static final void a(final s52 s52Var, final si1 si1Var, final s32 s32Var, final float f2, final Long l2, final Long l3, final Long l4, final boolean z, final dy4 dy4Var, final pg1 pg1Var, final pg1 pg1Var2, final boolean z2, final boolean z3, final zz0 zz0Var, final gy4 gy4Var, final g53 g53Var, final px0 px0Var, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        s32 s32Var2;
        int i5;
        int i6;
        s52Var.getClass();
        s32Var.getClass();
        pg1Var.getClass();
        pg1Var2.getClass();
        zz0Var.getClass();
        gy4Var.getClass();
        ih1Var.e0(-1623568791);
        if ((i2 & 6) == 0) {
            i4 = (ih1Var.f(s52Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            s32Var2 = s32Var;
            i4 |= ih1Var.f(s32Var2) ? 256 : 128;
        } else {
            s32Var2 = s32Var;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ih1Var.c(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ih1Var.f(l2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= ih1Var.f(l3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ih1Var.f(l4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= ih1Var.g(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= ih1Var.f(dy4Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= ih1Var.h(pg1Var) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (ih1Var.h(pg1Var2) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ih1Var.g(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ih1Var.g(z3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= ih1Var.f(zz0Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= ih1Var.f(gy4Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= ih1Var.f(g53Var) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= ih1Var.f(px0Var) ? 1048576 : 524288;
        }
        int i7 = i5 | 12582912;
        if (ih1Var.U(i4 & 1, ((i4 & 306783379) == 306783378 && (4793491 & i7) == 4793490) ? false : true)) {
            ih1Var.Z();
            if ((i2 & 1) != 0 && !ih1Var.B()) {
                ih1Var.X();
            }
            ih1Var.r();
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(null);
                ih1Var.m0(P);
            }
            final w83 w83Var = (w83) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                i6 = i4;
                P2 = new pm3(0.0f);
                ih1Var.m0(P2);
            } else {
                i6 = i4;
            }
            pm3 pm3Var = (pm3) P2;
            final float D = ((tu0) ih1Var.j(qc0.h)).D(t);
            float i8 = rm1.i(0, 1, ih1Var);
            float f3 = ip1.a;
            float f4 = ((ey0) b33.v(new ey0(i8 - 17.0f), new ey0(28.0f))).o;
            float b2 = px0Var.b();
            boolean a2 = px0Var.a();
            g53 V = kp0.V(g53Var, "homeDock");
            boolean z4 = (i7 & 7168) == 2048;
            Object P3 = ih1Var.P();
            if (z4 || P3 == g70Var) {
                P3 = new le4((Object) zz0Var, (Object) pm3Var, (byte) 17);
                ih1Var.m0(P3);
            }
            g53 F = d7.F(V, (bg1) P3);
            Boolean valueOf = Boolean.valueOf(z2);
            boolean z5 = (i7 & 112) == 32;
            Object P4 = ih1Var.P();
            if (z5 || P4 == g70Var) {
                P4 = new th5(z2, pm3Var, w83Var);
                ih1Var.m0(P4);
            }
            final s32 s32Var3 = s32Var2;
            rm1.b(si1Var, tq4.a(F, valueOf, (PointerInputEventHandler) P4), null, z3, f4, b2, a2, d7.I(2132337342, new qg1() { // from class: ah5
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    p12 p12Var;
                    List c2;
                    boolean z6;
                    ah5 ah5Var = this;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((w44) obj).getClass();
                    boolean z7 = false;
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        int i9 = 0;
                        for (Object obj4 : s52.this) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                w70.g0();
                                throw null;
                            }
                            p12 p12Var2 = (p12) obj4;
                            ih1Var2.b0(1665463636, Long.valueOf(p12Var2.getId()));
                            Object P5 = ih1Var2.P();
                            Object obj5 = yb0.a;
                            if (P5 == obj5) {
                                P5 = new pm3(0.0f);
                                ih1Var2.m0(P5);
                            }
                            pm3 pm3Var2 = (pm3) P5;
                            Float f5 = (Float) w83Var.getValue();
                            float f6 = 1.0f;
                            if (f5 != null) {
                                float h2 = (pm3Var2.h() - f5.floatValue()) / D;
                                f6 = 1.0f + (((float) Math.exp((-h2) * h2)) * 0.5f);
                            }
                            hn4 b3 = te.b(f6, or4.c0(0.0f, 0.0f, null, 7), "magnify", ih1Var2, 3120, 20);
                            float f7 = px0Var.b;
                            long id = p12Var2.getId();
                            Long l5 = l2;
                            boolean z8 = (l5 != null && id == l5.longValue()) ? true : z7;
                            long id2 = p12Var2.getId();
                            Long l6 = l3;
                            boolean z9 = (l6 != null && id2 == l6.longValue()) ? true : z7;
                            long id3 = p12Var2.getId();
                            Long l7 = l4;
                            boolean z10 = (l7 != null && id3 == l7.longValue()) ? true : z7;
                            gy4 gy4Var2 = gy4Var;
                            gy4Var2.getClass();
                            s52 s52Var2 = gy4Var2.c;
                            ih1Var2.d0(1289968911);
                            if (gy4Var2.a) {
                                ih1Var2.q(z7);
                                c2 = s31.o;
                                z6 = z7;
                                p12Var = p12Var2;
                            } else {
                                p12 p12Var3 = (p12) v70.x0(i9 - 1, s52Var2);
                                List e2 = aq4.e(new kz1(i9), p12Var2 instanceof md1, p12Var3 != null ? true : z7, s52Var2.size() < gy4Var2.d);
                                pg1 pg1Var3 = gy4Var2.e;
                                ih1 ih1Var3 = ih1Var2;
                                p12Var = p12Var2;
                                c2 = ng5.c(p12Var, e2, p12Var3, pg1Var3, ih1Var3, 0);
                                ih1Var2 = ih1Var3;
                                z6 = false;
                                ih1Var2.q(false);
                            }
                            Object P6 = ih1Var2.P();
                            if (P6 == obj5) {
                                P6 = new pv2(pm3Var2, (byte) 3);
                                ih1Var2.m0(P6);
                            }
                            g53 F2 = d7.F(d53.a, (bg1) P6);
                            boolean f8 = ih1Var2.f(b3);
                            Object P7 = ih1Var2.P();
                            if (f8 || P7 == obj5) {
                                P7 = new dl(b3, (byte) 13);
                                ih1Var2.m0(P7);
                            }
                            g53 C = n63.C(F2, (bg1) P7);
                            zz0 zz0Var2 = zz0Var;
                            boolean f9 = ih1Var2.f(zz0Var2) | ih1Var2.f(p12Var);
                            Object P8 = ih1Var2.P();
                            if (f9 || P8 == obj5) {
                                P8 = new le4(zz0Var2, p12Var, (byte) 18);
                                ih1Var2.m0(P8);
                            }
                            boolean z11 = z6;
                            ih1 ih1Var4 = ih1Var2;
                            li5.l(p12Var, si1Var, s32Var3, f7, pg1Var, pg1Var2, C, false, z8, z9, z10, z, dy4Var, c2, (bg1) P8, 0.0f, null, ih1Var4, 12582912, 98304);
                            ih1Var2 = ih1Var4;
                            ih1Var2.q(z11);
                            z7 = z11;
                            i9 = i10;
                            ah5Var = this;
                        }
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i6 >> 3) & 14) | 12582912 | ((i7 << 3) & 7168));
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: bh5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i2 | 1);
                    int Z2 = e44.Z(i3);
                    li5.a(s52.this, si1Var, s32Var, f2, l2, l3, l4, z, dy4Var, pg1Var, pg1Var2, z2, z3, zz0Var, gy4Var, g53Var, px0Var, (ih1) obj, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(md1 md1Var, si1 si1Var, s32 s32Var, float f2, ih1 ih1Var, int i2) {
        md1 md1Var2;
        int i3;
        si1 si1Var2;
        s32Var.getClass();
        ih1Var.e0(-1497650340);
        if ((i2 & 6) == 0) {
            md1Var2 = md1Var;
            i3 = (ih1Var.f(md1Var2) ? 4 : 2) | i2;
        } else {
            md1Var2 = md1Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            si1Var2 = si1Var;
            i3 |= ih1Var.f(si1Var2) ? 32 : 16;
        } else {
            si1Var2 = si1Var;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(s32Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.c(f2) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            float f3 = f2 * 0.1723f;
            float f4 = f2 * 0.0437f;
            d7.b(si1Var2, th4.k(d53.a, f2), new vn1(0.2237f * f2), b33.C(ih1Var), null, null, null, null, d7.I(43006143, new zl1(f3, f4, md1Var2, s32Var, ((ey0) b33.v(new ey0(ru3.B(f4, 2.0f, f2 - (f3 * 2.0f), 3.0f)), new ey0(0.0f))).o), ih1Var), ih1Var, ((i3 >> 3) & 14) | 100663296, 240);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new xe0((Object) md1Var, si1Var, s32Var, f2, i2, (byte) 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ea, code lost:
    
        if (r5 == r3) goto L115;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(defpackage.vj5 r28, final defpackage.tl3 r29, final defpackage.yy0 r30, final defpackage.zz0 r31, final float r32, final defpackage.bg1 r33, final defpackage.zf1 r34, final defpackage.zf1 r35, final defpackage.zf1 r36, defpackage.ih1 r37, final int r38) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li5.c(vj5, tl3, yy0, zz0, float, bg1, zf1, zf1, zf1, ih1, int):void");
    }

    public static final void d(boolean z, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, ab0 ab0Var, ih1 ih1Var, int i2) {
        boolean z2;
        int i3;
        w83 w83Var;
        ih1Var.e0(217294433);
        if ((i2 & 6) == 0) {
            z2 = z;
            i3 = (ih1Var.g(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(zf1Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 16384 : 8192;
        }
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i3 >> 3;
            w83 F = ux5.F(zf1Var, ih1Var);
            w83 F2 = ux5.F(bg1Var, ih1Var);
            w83 F3 = ux5.F(zf1Var2, ih1Var);
            w83 F4 = ux5.F(Boolean.valueOf(z2), ih1Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                w83Var = F3;
                P = ux5.x(new qc3(0L));
                ih1Var.m0(P);
            } else {
                w83Var = F3;
            }
            w83 w83Var2 = (w83) P;
            g53 d2 = th4.d(d53.a, 1.0f);
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = new he4(w83Var2, (byte) 17);
                ih1Var.m0(P2);
            }
            g53 F5 = d7.F(d2, (bg1) P2);
            boolean z3 = zf1Var2 != null;
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = new n95(w83Var2, (byte) 7);
                ih1Var.m0(P3);
            }
            zf1 zf1Var3 = (zf1) P3;
            boolean f2 = ih1Var.f(F4) | ih1Var.f(F);
            Object P4 = ih1Var.P();
            if (f2 || P4 == obj) {
                P4 = new pf0(F4, F, (byte) 2);
                ih1Var.m0(P4);
            }
            zf1 zf1Var4 = (zf1) P4;
            boolean f3 = ih1Var.f(F4) | ih1Var.f(F2);
            Object P5 = ih1Var.P();
            if (f3 || P5 == obj) {
                P5 = new h80(F4, F2, (byte) 14);
                ih1Var.m0(P5);
            }
            bg1 bg1Var2 = (bg1) P5;
            w83 w83Var3 = w83Var;
            boolean f4 = ih1Var.f(w83Var3);
            Object P6 = ih1Var.P();
            if (f4 || P6 == obj) {
                P6 = new n95(w83Var3, (byte) 9);
                ih1Var.m0(P6);
            }
            g53 V = kp0.V(tq4.a(F5, Boolean.valueOf(z3), new ki5(z3, (zf1) P6, bg1Var2, zf1Var3, zf1Var4)), "homeStrip");
            int i5 = (i4 & 7168) | 384;
            y80 a2 = w80.a(x92.b, g70.C, ih1Var, 48);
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
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var.e(z80.a, ih1Var, Integer.valueOf(((i5 >> 6) & 112) | 6));
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new om1(z2, zf1Var, bg1Var, zf1Var2, ab0Var, i2);
        }
    }

    public static final void e(final md1 md1Var, final si1 si1Var, final s32 s32Var, final float f2, final pg1 pg1Var, final zf1 zf1Var, ih1 ih1Var, final int i2) {
        int i3;
        ih1Var.e0(-2027262911);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(md1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(s32Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.c(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(pg1Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 131072 : 65536;
        }
        int i4 = i3;
        if (ih1Var.U(i4 & 1, (i4 & 74899) != 74898)) {
            final float f3 = 0.09375f * f2;
            final float f4 = 0.046875f * f2;
            final float f5 = ((ey0) b33.v(new ey0(ru3.B(f4, 2.0f, f2 - (f3 * 2.0f), 3.0f)), new ey0(0.0f))).o;
            s52 s52Var = md1Var.c;
            List K0 = s52Var.size() > 9 ? v70.K0(s52Var, 8) : s52Var;
            final List r0 = v70.r0(s52Var, K0.size());
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            final w83 w83Var = (w83) P;
            final String e2 = ho4.e(2131755437, new Object[]{md1Var.b}, ih1Var);
            g53 k2 = th4.k(d53.a, f2);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new he4(w83Var, (byte) 19);
                ih1Var.m0(P2);
            }
            final List list = K0;
            d7.b(si1Var, d7.F(k2, (bg1) P2), new vn1(0.2237f * f2), b33.C(ih1Var), null, null, null, null, d7.I(-878074818, new qg1() { // from class: nh5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    String str;
                    float f6;
                    Object obj4;
                    ArrayList arrayList;
                    ih1 ih1Var2;
                    zf1 zf1Var2;
                    boolean z;
                    eb0 eb0Var = c53.r;
                    eb0 eb0Var2 = c53.u;
                    eb0 eb0Var3 = c53.s;
                    eb0 eb0Var4 = c53.t;
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((a00) obj).getClass();
                    boolean z2 = true;
                    byte b2 = 0;
                    if (ih1Var3.U(intValue & 1, (intValue & 17) != 16)) {
                        d53 d53Var = d53.a;
                        g53 C = u42.C(d53Var, f3);
                        kp kpVar = new kp((byte) 0);
                        float f7 = f4;
                        y80 a2 = w80.a(new np(f7, true, kpVar), g70.B, ih1Var3, 0);
                        int hashCode = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U = w70.U(ih1Var3, C);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        boolean z3 = ih1Var3.S;
                        zf1 zf1Var3 = gl2.g0;
                        if (z3) {
                            ih1Var3.k(zf1Var3);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var4, ih1Var3, a2);
                        lo4.d(eb0Var3, ih1Var3, l2);
                        ru3.u(hashCode, ih1Var3, eb0Var2, ih1Var3);
                        lo4.d(eb0Var, ih1Var3, U);
                        ih1Var3.d0(-1655525192);
                        List list2 = list;
                        List list3 = r0;
                        boolean isEmpty = list3.isEmpty();
                        Object obj5 = md1Var;
                        ArrayList o0 = v70.o0(v70.F0(list2, w70.S(!isEmpty ? obj5 : null)), 3);
                        int size = o0.size();
                        int i5 = 0;
                        while (i5 < size) {
                            int i6 = i5 + 1;
                            List<p12> list4 = (List) o0.get(i5);
                            ArrayList arrayList2 = o0;
                            u44 a3 = t44.a(new np(f7, z2, new kp(b2)), g70.y, ih1Var3, b2);
                            int hashCode2 = Long.hashCode(ih1Var3.T);
                            to3 l3 = ih1Var3.l();
                            g53 U2 = w70.U(ih1Var3, d53Var);
                            sb0.d.getClass();
                            ih1Var3.g0();
                            List list5 = list3;
                            if (ih1Var3.S) {
                                ih1Var3.k(zf1Var3);
                            } else {
                                ih1Var3.p0();
                            }
                            lo4.d(eb0Var4, ih1Var3, a3);
                            lo4.d(eb0Var3, ih1Var3, l3);
                            ru3.u(hashCode2, ih1Var3, eb0Var2, ih1Var3);
                            lo4.d(eb0Var, ih1Var3, U2);
                            ih1Var3.d0(1726620141);
                            for (p12 p12Var : list4) {
                                Object P3 = ih1Var3.P();
                                Object obj6 = yb0.a;
                                if (P3 == obj6) {
                                    P3 = ux5.x(vy3.e);
                                    ih1Var3.m0(P3);
                                }
                                w83 w83Var2 = (w83) P3;
                                if (p12Var == obj5) {
                                    ih1Var3.d0(1520832863);
                                    ih1Var3.q(false);
                                    str = e2;
                                } else {
                                    ih1Var3.d0(1520833195);
                                    String n2 = li5.n(p12Var, ih1Var3, 0);
                                    ih1Var3.q(false);
                                    str = n2;
                                }
                                float f8 = f7;
                                float f9 = f5;
                                int i7 = size;
                                g53 k3 = th4.k(d53Var, f9);
                                d53 d53Var2 = d53Var;
                                Object P4 = ih1Var3.P();
                                if (P4 == obj6) {
                                    f6 = f9;
                                    P4 = new he4(w83Var2, (byte) 14);
                                    ih1Var3.m0(P4);
                                } else {
                                    f6 = f9;
                                }
                                g53 F = d7.F(k3, (bg1) P4);
                                boolean f10 = ih1Var3.f(p12Var) | ih1Var3.f(obj5);
                                Object obj7 = pg1Var;
                                boolean f11 = f10 | ih1Var3.f(obj7);
                                Object P5 = ih1Var3.P();
                                if (f11 || P5 == obj6) {
                                    Object obj8 = obj5;
                                    P5 = new sa(p12Var, obj8, obj7, w83Var, w83Var2, (byte) 11);
                                    obj4 = obj8;
                                    ih1Var3.m0(P5);
                                } else {
                                    obj4 = obj5;
                                }
                                g53 r2 = e44.r(F, null, false, null, zf1Var, (zf1) P5, 444);
                                boolean f12 = ih1Var3.f(str);
                                Object P6 = ih1Var3.P();
                                if (f12 || P6 == obj6) {
                                    P6 = new ab2(str, (byte) 19);
                                    ih1Var3.m0(P6);
                                }
                                g53 b3 = va4.b(r2, false, (bg1) P6);
                                i33 c2 = wz.c(g70.p, false);
                                int hashCode3 = Long.hashCode(ih1Var3.T);
                                to3 l4 = ih1Var3.l();
                                g53 U3 = w70.U(ih1Var3, b3);
                                sb0.d.getClass();
                                ih1Var3.g0();
                                if (ih1Var3.S) {
                                    ih1Var3.k(zf1Var3);
                                } else {
                                    ih1Var3.p0();
                                }
                                lo4.d(eb0Var4, ih1Var3, c2);
                                lo4.d(eb0Var3, ih1Var3, l4);
                                ru3.u(hashCode3, ih1Var3, eb0Var2, ih1Var3);
                                lo4.d(eb0Var, ih1Var3, U3);
                                boolean z4 = p12Var instanceof ao;
                                s32 s32Var2 = s32Var;
                                if (z4) {
                                    ih1Var3.d0(-957301060);
                                    ih1Var2 = ih1Var3;
                                    zf1Var2 = zf1Var3;
                                    arrayList = arrayList2;
                                    rk.a(((ao) p12Var).b, s32Var2, null, f6, false, ih1Var2, 0, 20);
                                    z = false;
                                    ih1Var2.q(false);
                                } else {
                                    arrayList = arrayList2;
                                    ih1Var2 = ih1Var3;
                                    zf1Var2 = zf1Var3;
                                    float f13 = f6;
                                    if (p12Var instanceof w61) {
                                        ih1Var2.d0(-957298139);
                                        rk.b(((w61) p12Var).b, s32Var2, f13, null, ih1Var2, 0, 8);
                                        ih1Var2 = ih1Var2;
                                        z = false;
                                        ih1Var2.q(false);
                                    } else if (p12Var instanceof zg4) {
                                        ih1Var2.d0(-957294723);
                                        zg4 zg4Var = (zg4) p12Var;
                                        bk bkVar = zg4Var.d;
                                        rk.a(bkVar == null ? new bk(li5.p(zg4Var), zg4Var.c, null, 0.0f, 0L, null, 0L, 1020) : bkVar, s32Var2, null, f13, false, ih1Var2, 0, 20);
                                        z = false;
                                        ih1Var2.q(false);
                                    } else {
                                        if (p12Var instanceof md1) {
                                            ih1Var2.d0(-957283370);
                                            md1 md1Var2 = (md1) p12Var;
                                            s52 Y = o35.Y(list5);
                                            long j2 = md1Var2.a;
                                            String str2 = md1Var2.b;
                                            boolean z5 = md1Var2.d;
                                            str2.getClass();
                                            Y.getClass();
                                            li5.b(new md1(j2, str2, Y, z5), si1Var, s32Var2, f13, ih1Var2, 0);
                                            ih1Var2 = ih1Var2;
                                            ih1Var2.q(false);
                                        } else {
                                            if (!(p12Var instanceof vd5) && !(p12Var instanceof vq1) && !(p12Var instanceof nm4)) {
                                                throw ge.e(-957302099, ih1Var2, false);
                                            }
                                            ih1Var2.d0(-957272679);
                                            ih1Var2.q(false);
                                        }
                                        ih1Var2.q(true);
                                        arrayList2 = arrayList;
                                        ih1Var3 = ih1Var2;
                                        zf1Var3 = zf1Var2;
                                        f7 = f8;
                                        size = i7;
                                        d53Var = d53Var2;
                                        obj5 = obj4;
                                    }
                                }
                                ih1Var2.q(true);
                                arrayList2 = arrayList;
                                ih1Var3 = ih1Var2;
                                zf1Var3 = zf1Var2;
                                f7 = f8;
                                size = i7;
                                d53Var = d53Var2;
                                obj5 = obj4;
                            }
                            Object obj9 = obj5;
                            ih1 ih1Var4 = ih1Var3;
                            ih1Var4.q(false);
                            ih1Var4.q(true);
                            z2 = true;
                            i5 = i6;
                            obj5 = obj9;
                            o0 = arrayList2;
                            b2 = 0;
                            list3 = list5;
                            d53Var = d53Var;
                        }
                        ih1 ih1Var5 = ih1Var3;
                        ih1Var5.q(b2);
                        ih1Var5.q(z2);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i4 >> 3) & 14) | 100663296, 240);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: oh5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    li5.e(md1.this, si1Var, s32Var, f2, pg1Var, zf1Var, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(final sg1 sg1Var, final tl3 tl3Var, final int i2, final zf1 zf1Var, ih1 ih1Var, final int i3) {
        tl3 tl3Var2;
        ey3 u2;
        pg1 pg1Var;
        hn4 hn4Var;
        ih1Var.e0(-613535153);
        int i4 = i3 | (ih1Var.h(sg1Var) ? 4 : 2) | (ih1Var.f(tl3Var) ? 32 : 16) | (ih1Var.d(i2) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024);
        Object[] objArr = 0;
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = i4 & 112;
            int i6 = i4 & 896;
            boolean z = (i5 == 32) | (i6 == 256);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (z || P == obj) {
                P = mj4.b(new dh5(i2, tl3Var, objArr == true ? 1 : 0));
                ih1Var.m0(P);
            }
            hn4 hn4Var2 = (hn4) P;
            if (((Number) hn4Var2.getValue()).floatValue() >= 1.0f) {
                u2 = ih1Var.u();
                if (u2 != null) {
                    final byte b2 = 0;
                    pg1Var = new pg1(sg1Var, tl3Var, i2, zf1Var, i3, b2) { // from class: eh5
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ sg1 p;
                        public final /* synthetic */ tl3 q;
                        public final /* synthetic */ int r;
                        public final /* synthetic */ zf1 s;

                        {
                            this.o = b2;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj2, Object obj3) {
                            byte b3 = this.o;
                            t45 t45Var = t45.a;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    ((Integer) obj3).getClass();
                                    int Z = e44.Z(1);
                                    li5.f(this.p, this.q, this.r, this.s, (ih1) obj2, Z);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int Z2 = e44.Z(1);
                                    li5.f(this.p, this.q, this.r, this.s, (ih1) obj2, Z2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    u2.d = pg1Var;
                }
                return;
            }
            n63.a(false, zf1Var, ih1Var, (i4 >> 6) & 112, 1);
            boolean z2 = ih1Var.j(qc0.n) == pk2.p;
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = kp0.y(ih1Var);
                ih1Var.m0(P2);
            }
            ai0 ai0Var = (ai0) P2;
            boolean g2 = ih1Var.g(z2) | ih1Var.f(hn4Var2) | (i5 == 32) | (i6 == 256) | ih1Var.h(ai0Var);
            Object P3 = ih1Var.P();
            if (g2 || P3 == obj) {
                hn4Var = hn4Var2;
                Object rp1Var = new rp1(z2, tl3Var, i2, ai0Var, hn4Var);
                tl3Var2 = tl3Var;
                ih1Var.m0(rp1Var);
                P3 = rp1Var;
            } else {
                tl3Var2 = tl3Var;
                hn4Var = hn4Var2;
            }
            bg1 bg1Var = (bg1) P3;
            c81 c81Var = th4.c;
            Boolean valueOf = Boolean.valueOf(z2);
            boolean f2 = ih1Var.f(bg1Var) | (i5 == 32) | ih1Var.g(z2);
            Object P4 = ih1Var.P();
            if (f2 || P4 == obj) {
                P4 = new wh5(bg1Var, tl3Var2, z2);
                ih1Var.m0(P4);
            }
            g53 b3 = tq4.b(c81Var, tl3Var2, valueOf, (PointerInputEventHandler) P4);
            Boolean valueOf2 = Boolean.valueOf(((Number) hn4Var.getValue()).floatValue() == 0.0f);
            boolean f3 = ih1Var.f(hn4Var);
            Object P5 = ih1Var.P();
            if (f3 || P5 == obj) {
                P5 = new pa4(hn4Var, (byte) 4);
                ih1Var.m0(P5);
            }
            sg1Var.l(b3, valueOf2, (zf1) P5, ih1Var, Integer.valueOf((i4 << 9) & 7168));
        } else {
            tl3Var2 = tl3Var;
            ih1Var.X();
        }
        u2 = ih1Var.u();
        if (u2 != null) {
            final byte b4 = 1;
            final tl3 tl3Var3 = tl3Var2;
            pg1Var = new pg1(sg1Var, tl3Var3, i2, zf1Var, i3, b4) { // from class: eh5
                public final /* synthetic */ byte o;
                public final /* synthetic */ sg1 p;
                public final /* synthetic */ tl3 q;
                public final /* synthetic */ int r;
                public final /* synthetic */ zf1 s;

                {
                    this.o = b4;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b32 = this.o;
                    t45 t45Var = t45.a;
                    switch (b32) {
                        case u42.s /* 0 */:
                            ((Integer) obj3).getClass();
                            int Z = e44.Z(1);
                            li5.f(this.p, this.q, this.r, this.s, (ih1) obj2, Z);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int Z2 = e44.Z(1);
                            li5.f(this.p, this.q, this.r, this.s, (ih1) obj2, Z2);
                            break;
                    }
                    return t45Var;
                }
            };
            u2.d = pg1Var;
        }
    }

    public static final void g(final int i2, final boolean z, final g53 g53Var, ih1 ih1Var, final int i3) {
        int i4;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1906533729);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var2.d(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var2.g(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var2.f(g53Var) ? 256 : 128;
        }
        if (ih1Var2.U(i4 & 1, (i4 & 147) != 146)) {
            p44 p44Var = q44.a;
            long j2 = d;
            float f2 = g;
            if (z) {
                ih1Var2.d0(898940596);
                g53 z2 = ux5.z(g53Var, f2, -f2);
                float f3 = f;
                g53 E = u42.E(b33.p(th4.a(z2, f3, f3), j2, p44Var), 5.0f, 0.0f, 2);
                i33 c2 = wz.c(g70.t, false);
                int hashCode = Long.hashCode(ih1Var2.T);
                to3 l2 = ih1Var2.l();
                g53 U = w70.U(ih1Var2, E);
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
                nv4.b(i2 > 99 ? "99+" : String.valueOf(i2), null, b80.d, 0L, 0L, null, 0L, 0, false, 1, 0, uo.l, ih1Var, 384, 24576, 114682);
                ih1Var2 = ih1Var;
                ih1Var2.q(true);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(899485328);
                wz.a(b33.p(th4.k(ux5.z(g53Var, f2 / 2.0f, (-f2) / 2.0f), e), j2, p44Var), ih1Var2, 0);
                ih1Var2.q(false);
            }
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: rh5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i3 | 1);
                    li5.g(i2, z, g53Var, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void h(final int i2, final int i3, float f2, ih1 ih1Var, final int i4, final int i5) {
        ih1Var.e0(112337226);
        int i6 = (ih1Var.d(i2) ? 4 : 2) | i4 | (ih1Var.d(i3) ? 32 : 16);
        int i7 = i5 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else if ((i4 & 384) == 0) {
            i6 |= ih1Var.c(f2) ? 256 : 128;
        }
        if (ih1Var.U(i6 & 1, (i6 & 147) != 146)) {
            if (i7 != 0) {
                f2 = 8.0f;
            }
            int i8 = 0;
            while (i8 < i3) {
                wz.a(b33.p(th4.k(d53.a, f2), b80.b(i8 == i2 ? 1.0f : 0.4f, ((b80) ih1Var.j(vd0.a)).a), q44.a), ih1Var, 0);
                i8++;
            }
        } else {
            ih1Var.X();
        }
        final float f3 = f2;
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: kh5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    li5.h(i2, i3, f3, (ih1) obj, e44.Z(i4 | 1), i5);
                    return t45.a;
                }
            };
        }
    }

    public static final void i(final s52 s52Var, final cu1 cu1Var, final si1 si1Var, final s32 s32Var, final float f2, final boolean z, final Long l2, final Long l3, final Long l4, final boolean z2, final dy4 dy4Var, final pg1 pg1Var, final pg1 pg1Var2, final zf1 zf1Var, final bg1 bg1Var, final zf1 zf1Var2, final bg1 bg1Var2, final pg1 pg1Var3, final zf1 zf1Var3, final zf1 zf1Var4, final int i2, final gy4 gy4Var, final gc5 gc5Var, final boolean z3, final boolean z4, final bg1 bg1Var3, final pg1 pg1Var4, final pg1 pg1Var5, ih1 ih1Var, final int i3) {
        ih1Var.e0(-382527713);
        int i4 = i3 | (ih1Var.f(s52Var) ? 4 : 2) | (ih1Var.f(cu1Var) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.f(s32Var) ? 2048 : 1024) | (ih1Var.c(f2) ? 16384 : 8192) | (ih1Var.g(z) ? 131072 : 65536) | (ih1Var.f(l2) ? 1048576 : 524288) | (ih1Var.f(l3) ? 8388608 : 4194304) | (ih1Var.f(l4) ? 67108864 : 33554432) | (ih1Var.g(z2) ? 536870912 : 268435456);
        int i5 = (ih1Var.f(dy4Var) ? (char) 4 : (char) 2) | (ih1Var.h(pg1Var) ? ' ' : (char) 16) | (ih1Var.h(pg1Var2) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024) | (ih1Var.h(bg1Var) ? 16384 : 8192) | (ih1Var.h(zf1Var2) ? 131072 : 65536) | (ih1Var.h(bg1Var2) ? 1048576 : 524288) | (ih1Var.h(pg1Var3) ? 8388608 : 4194304) | (ih1Var.h(zf1Var3) ? (char) 0 : (char) 0) | (ih1Var.h(zf1Var4) ? (char) 0 : (char) 0);
        if (ih1Var.U(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (((((((((ih1Var.d(i2) ? (char) 4 : (char) 2) | (ih1Var.f(gy4Var) ? ' ' : (char) 16)) | (ih1Var.f(gc5Var) ? 256 : 128)) | (ih1Var.g(z3) ? (char) 2048 : (char) 1024)) | (ih1Var.g(z4) ? (char) 16384 : (char) 8192)) | (ih1Var.h(bg1Var3) ? (char) 0 : (char) 0)) | (ih1Var.h(pg1Var4) ? (char) 0 : (char) 0)) | (ih1Var.h(pg1Var5) ? (char) 0 : (char) 0)) & 4793491) == 4793490) ? false : true)) {
            w83 F = ux5.F(bg1Var, ih1Var);
            w83 F2 = ux5.F(zf1Var, ih1Var);
            w83 F3 = ux5.F(zf1Var2, ih1Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = ux5.x(new qc3(0L));
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            g53 E = u42.E(th4.c, o, 0.0f, 2);
            boolean z5 = (i5 & 3670016) == 1048576;
            Object P2 = ih1Var.P();
            if (z5 || P2 == obj) {
                P2 = new g80(bg1Var2, w83Var, (byte) 4);
                ih1Var.m0(P2);
            }
            g53 F4 = d7.F(E, (bg1) P2);
            boolean z6 = zf1Var2 != null;
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = new n95(w83Var, (byte) 10);
                ih1Var.m0(P3);
            }
            zf1 zf1Var5 = (zf1) P3;
            boolean f3 = ih1Var.f(F2);
            Object P4 = ih1Var.P();
            if (f3 || P4 == obj) {
                P4 = new n95(F2, (byte) 11);
                ih1Var.m0(P4);
            }
            zf1 zf1Var6 = (zf1) P4;
            boolean f4 = ih1Var.f(F);
            Object P5 = ih1Var.P();
            if (f4 || P5 == obj) {
                P5 = new he4(F, (byte) 18);
                ih1Var.m0(P5);
            }
            bg1 bg1Var4 = (bg1) P5;
            boolean f5 = ih1Var.f(F3);
            Object P6 = ih1Var.P();
            if (f5 || P6 == obj) {
                P6 = new n95(F3, (byte) 12);
                ih1Var.m0(P6);
            }
            ux5.a(tq4.a(F4, Boolean.valueOf(z6), new ki5(z6, (zf1) P6, bg1Var4, zf1Var5, zf1Var6)), null, d7.I(-1605794167, new qg1() { // from class: lh5
                /* JADX WARN: Code restructure failed: missing block: B:184:0x0615, code lost:
                
                    if (r11 == r4) goto L206;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:163:0x0589  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x05ad  */
                /* JADX WARN: Removed duplicated region for block: B:173:0x05e1  */
                /* JADX WARN: Removed duplicated region for block: B:178:0x05f5  */
                /* JADX WARN: Removed duplicated region for block: B:183:0x0613  */
                /* JADX WARN: Removed duplicated region for block: B:187:0x064a A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:192:0x0618  */
                /* JADX WARN: Removed duplicated region for block: B:196:0x05c5  */
                /* JADX WARN: Removed duplicated region for block: B:197:0x05a5  */
                @Override // defpackage.qg1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object e(java.lang.Object r50, java.lang.Object r51, java.lang.Object r52) {
                    /*
                        Method dump skipped, instructions count: 1707
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.e(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }, ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1(cu1Var, si1Var, s32Var, f2, z, l2, l3, l4, z2, dy4Var, pg1Var, pg1Var2, zf1Var, bg1Var, zf1Var2, bg1Var2, pg1Var3, zf1Var3, zf1Var4, i2, gy4Var, gc5Var, z3, z4, bg1Var3, pg1Var4, pg1Var5, i3) { // from class: mh5
                public final /* synthetic */ pg1 A;
                public final /* synthetic */ zf1 B;
                public final /* synthetic */ bg1 C;
                public final /* synthetic */ zf1 D;
                public final /* synthetic */ bg1 E;
                public final /* synthetic */ pg1 F;
                public final /* synthetic */ zf1 G;
                public final /* synthetic */ zf1 H;
                public final /* synthetic */ int I;
                public final /* synthetic */ gy4 J;
                public final /* synthetic */ gc5 K;
                public final /* synthetic */ boolean L;
                public final /* synthetic */ boolean M;
                public final /* synthetic */ bg1 N;
                public final /* synthetic */ pg1 O;
                public final /* synthetic */ pg1 P;
                public final /* synthetic */ cu1 p;
                public final /* synthetic */ si1 q;
                public final /* synthetic */ s32 r;
                public final /* synthetic */ float s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ Long u;
                public final /* synthetic */ Long v;
                public final /* synthetic */ Long w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ dy4 y;
                public final /* synthetic */ pg1 z;

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(1);
                    li5.i(s52.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, (ih1) obj2, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void j(final si1 si1Var, final boolean z, final int i2, final int i3, final zf1 zf1Var, g53 g53Var, ih1 ih1Var, final int i4) {
        g53 g53Var2;
        ih1Var.e0(-47150091);
        int i5 = i4 | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16) | (ih1Var.d(i2) ? 256 : 128) | (ih1Var.d(i3) ? 2048 : 1024) | (ih1Var.h(zf1Var) ? 16384 : 8192);
        if (ih1Var.U(i5 & 1, (74899 & i5) != 74898)) {
            String d2 = ho4.d(2131755536, ih1Var);
            String e2 = ho4.e(2131755514, new Object[]{Integer.valueOf(i2 + 1), Integer.valueOf(i3)}, ih1Var);
            y84 y84Var = (y84) ih1Var.j(z84.a);
            boolean f2 = ih1Var.f(y84Var);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (f2 || P == g70Var) {
                P = new vj4(y84Var, (byte) 3);
                ih1Var.m0(P);
            }
            g53Var2 = g53Var;
            g53 C = n63.C(g53Var2, (bg1) P);
            boolean f3 = ih1Var.f(d2) | ih1Var.f(e2);
            Object P2 = ih1Var.P();
            if (f3 || P2 == g70Var) {
                P2 = new v4(d2, e2, (byte) 18);
                ih1Var.m0(P2);
            }
            hj1.c(si1Var, va4.b(C, false, (bg1) P2), zf1Var, null, true, d7.I(787354872, new qg1() { // from class: ih5
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    int i6;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((w44) obj).getClass();
                    if (!ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        ih1Var2.X();
                    } else if (!z || (i6 = i3) <= 1) {
                        ih1Var2.d0(1272701200);
                        r32.a(uf2.m(), null, th4.k(d53.a, li5.q), 0L, ih1Var2, 432, 8);
                        nv4.b(ho4.d(2131755537, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var2, 0, 0, 262142);
                        ih1Var2.q(false);
                    } else {
                        ih1Var2.d0(1272625095);
                        li5.h(i2, i6, li5.r, ih1Var2, 384, 0);
                        ih1Var2.q(false);
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, (i5 & 14) | 221184 | ((i5 >> 6) & 896), 8);
        } else {
            g53Var2 = g53Var;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            final g53 g53Var3 = g53Var2;
            u2.d = new pg1(z, i2, i3, zf1Var, g53Var3, i4) { // from class: jh5
                public final /* synthetic */ boolean p;
                public final /* synthetic */ int q;
                public final /* synthetic */ int r;
                public final /* synthetic */ zf1 s;
                public final /* synthetic */ g53 t;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(196609);
                    li5.j(si1.this, this.p, this.q, this.r, this.s, this.t, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(defpackage.p12 r27, defpackage.si1 r28, defpackage.s32 r29, float r30, defpackage.pg1 r31, defpackage.zf1 r32, defpackage.ih1 r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li5.k(p12, si1, s32, float, pg1, zf1, ih1, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0590  */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(defpackage.p12 r69, final defpackage.si1 r70, final defpackage.s32 r71, final float r72, final defpackage.pg1 r73, final defpackage.pg1 r74, final defpackage.g53 r75, boolean r76, boolean r77, boolean r78, boolean r79, boolean r80, defpackage.dy4 r81, java.util.List r82, defpackage.bg1 r83, float r84, defpackage.zf1 r85, defpackage.ih1 r86, final int r87, final int r88) {
        /*
            Method dump skipped, instructions count: 2197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li5.l(p12, si1, s32, float, pg1, pg1, g53, boolean, boolean, boolean, boolean, boolean, dy4, java.util.List, bg1, float, zf1, ih1, int, int):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void m(defpackage.vj5 r112, defpackage.si1 r113, defpackage.s32 r114, defpackage.pg1 r115, defpackage.pg1 r116, defpackage.bg1 r117, defpackage.zf1 r118, defpackage.g53 r119, defpackage.bg1 r120, int r121, boolean r122, defpackage.px0 r123, boolean r124, defpackage.yy0 r125, defpackage.bg1 r126, defpackage.bg1 r127, defpackage.zf1 r128, defpackage.pg1 r129, boolean r130, defpackage.zf1 r131, defpackage.zf1 r132, defpackage.pg1 r133, defpackage.gc5 r134, defpackage.bg1 r135, defpackage.bg1 r136, defpackage.pg1 r137, defpackage.pg1 r138, float r139, boolean r140, defpackage.bg1 r141, defpackage.sg1 r142, boolean r143, defpackage.zf1 r144, defpackage.bg1 r145, defpackage.pg1 r146, defpackage.zy1 r147, defpackage.bg1 r148, defpackage.zf1 r149, defpackage.bz1 r150, defpackage.o01 r151, defpackage.eg0 r152, defpackage.bg1 r153, defpackage.bg1 r154, defpackage.ih1 r155, int r156) {
        /*
            Method dump skipped, instructions count: 4283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li5.m(vj5, si1, s32, pg1, pg1, bg1, zf1, g53, bg1, int, boolean, px0, boolean, yy0, bg1, bg1, zf1, pg1, boolean, zf1, zf1, pg1, gc5, bg1, bg1, pg1, pg1, float, boolean, bg1, sg1, boolean, zf1, bg1, pg1, zy1, bg1, zf1, bz1, o01, eg0, bg1, bg1, ih1, int):void");
    }

    public static final String n(p12 p12Var, ih1 ih1Var, int i2) {
        p12Var.getClass();
        String o2 = o(p12Var, ih1Var);
        if (p12Var.b() <= 0) {
            ih1Var.d0(1639586508);
            ih1Var.q(false);
            return o2;
        }
        ih1Var.d0(1639382931);
        String e2 = ho4.e(2131755990, new Object[]{o2, ho4.c(2131623945, p12Var.b(), new Object[]{Integer.valueOf(p12Var.b())}, ih1Var)}, ih1Var);
        ih1Var.q(false);
        return e2;
    }

    public static final String o(p12 p12Var, ih1 ih1Var) {
        if (p12Var instanceof ao) {
            ih1Var.d0(-2016216023);
            ao aoVar = (ao) p12Var;
            bk bkVar = aoVar.b;
            String str = bkVar.b;
            fw3 fw3Var = aoVar.c;
            if ((fw3Var == null ? -1 : zh5.a[fw3Var.ordinal()]) == 1) {
                ih1Var.d0(-480679364);
                str = ho4.e(2131755991, new Object[]{str}, ih1Var);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-480676729);
                ih1Var.q(false);
            }
            int ordinal = bkVar.c.ordinal();
            if (ordinal == 0) {
                ih1Var.d0(-480674233);
                ih1Var.q(false);
            } else if (ordinal == 1) {
                ih1Var.d0(-480672900);
                str = ho4.e(2131755768, new Object[]{str}, ih1Var);
                ih1Var.q(false);
            } else if (ordinal == 2) {
                ih1Var.d0(-480669957);
                str = ho4.e(2131755349, new Object[]{str}, ih1Var);
                ih1Var.q(false);
            } else {
                if (ordinal != 3) {
                    ih1Var.d0(-480675618);
                    ih1Var.q(false);
                    kp.r();
                    return null;
                }
                ih1Var.d0(-480666979);
                str = ho4.e(2131755470, new Object[]{str}, ih1Var);
                ih1Var.q(false);
            }
            ih1Var.q(false);
            return str;
        }
        if (p12Var instanceof zg4) {
            ih1Var.d0(-480663673);
            ih1Var.q(false);
            return ((zg4) p12Var).c;
        }
        if (p12Var instanceof w61) {
            ih1Var.d0(-480662725);
            String b2 = lw6.b(((w61) p12Var).c(), ih1Var);
            ih1Var.q(false);
            return b2;
        }
        if (p12Var instanceof vd5) {
            ih1Var.d0(-480661158);
            String e2 = ho4.e(2131755954, new Object[]{((vd5) p12Var).c}, ih1Var);
            ih1Var.q(false);
            return e2;
        }
        if (p12Var instanceof vq1) {
            ih1Var.d0(-480658454);
            String e3 = ho4.e(2131755954, new Object[]{ps1.U(((vq1) p12Var).b, ih1Var)}, ih1Var);
            ih1Var.q(false);
            return e3;
        }
        if (p12Var instanceof md1) {
            ih1Var.d0(-480655389);
            md1 md1Var = (md1) p12Var;
            s52 s52Var = md1Var.c;
            String c2 = ho4.c(2131623944, s52Var.size(), new Object[]{md1Var.b, Integer.valueOf(s52Var.size())}, ih1Var);
            ih1Var.q(false);
            return c2;
        }
        if (!(p12Var instanceof nm4)) {
            ih1Var.d0(-480681556);
            ih1Var.q(false);
            kp.r();
            return null;
        }
        ih1Var.d0(-480651426);
        nm4 nm4Var = (nm4) p12Var;
        s52 s52Var2 = nm4Var.b;
        int size = s52Var2.size();
        int i2 = nm4Var.c;
        String c3 = ho4.c(2131623947, size, new Object[]{o((p12) ((i2 < 0 || i2 >= s52Var2.size()) ? (p12) v70.v0(s52Var2) : s52Var2.get(i2)), ih1Var), Integer.valueOf(s52Var2.size())}, ih1Var);
        ih1Var.q(false);
        return c3;
    }

    public static final uk p(zg4 zg4Var) {
        xg4 xg4Var = zg4Var.b;
        return new uk(xg4Var.c(), xg4Var.b(), "");
    }
}
