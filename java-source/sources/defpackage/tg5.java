package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class tg5 {
    public static final long a = x92.c(4288716966L);
    public static final long b = x92.c(4286413954L);
    public static final lm4 c = or4.c0(1.0f, 720.0f, null, 4);
    public static final long d = or4.a(66.0f, 27.0f);
    public static final float e = 36.0f;
    public static final float f = 17.0f;

    public static final void a(si1 si1Var, d52 d52Var, String str, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i) {
        si1 si1Var2;
        int i2;
        ih1Var.e0(-1836851833);
        if ((i & 6) == 0) {
            si1Var2 = si1Var;
            i2 = (ih1Var.f(si1Var2) ? 4 : 2) | i;
        } else {
            si1Var2 = si1Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(d52Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.f(g53Var) ? 16384 : 8192;
        }
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            c81 c81Var = th4.a;
            long j = d;
            g53 p = e44.p(d7.g(th4.l(g53Var, iy0.b(j), iy0.a(j)), q44.a), false, null, new t34(0), zf1Var, 11);
            boolean z = (i2 & 896) == 256;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new ab2(str, (byte) 16);
                ih1Var.m0(P);
            }
            d7.b(si1Var2, va4.b(p, false, (bg1) P), un1.a, b33.C(ih1Var), g70.t, null, null, null, d7.I(925196932, new fr1(d52Var, (byte) 20), ih1Var), ih1Var, (i2 & 14) | 100688256, 224);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0((Object) si1Var, (Object) d52Var, (Object) str, (Object) zf1Var, (Object) g53Var, i, (byte) 10);
        }
    }

    public static final void b(final si1 si1Var, final int i, final int i2, final zf1 zf1Var, g53 g53Var, ih1 ih1Var, final int i3) {
        final g53 g53Var2;
        zf1Var.getClass();
        ih1Var.e0(-1644791483);
        int i4 = i3 | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.d(i) ? 32 : 16) | (ih1Var.d(i2) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024) | 24576;
        if (ih1Var.U(i4 & 1, (i4 & 9363) != 9362)) {
            String d2 = ho4.d(2131755407, ih1Var);
            boolean f2 = ih1Var.f(d2);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new ab2(d2, (byte) 18);
                ih1Var.m0(P);
            }
            d53 d53Var = d53.a;
            hj1.c(si1Var, kp0.V(va4.b(d53Var, false, (bg1) P), "homeEditPages"), zf1Var, null, false, d7.I(598885346, new qg1() { // from class: qg5
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((w44) obj).getClass();
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        li5.h(i, i2, 0.0f, ih1Var2, 0, 4);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, (i4 & 14) | 196608 | ((i4 >> 3) & 896), 24);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(i, i2, zf1Var, g53Var2, i3) { // from class: rg5
                public final /* synthetic */ int p;
                public final /* synthetic */ int q;
                public final /* synthetic */ zf1 r;
                public final /* synthetic */ g53 s;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    tg5.b(si1.this, this.p, this.q, this.r, this.s, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x011e, code lost:
    
        if (r6 == r7) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.si1 r18, final defpackage.bg1 r19, final defpackage.zf1 r20, defpackage.g53 r21, float r22, final defpackage.bg1 r23, defpackage.ih1 r24, final int r25) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg5.c(si1, bg1, zf1, g53, float, bg1, ih1, int):void");
    }

    public static final void d(String str, final zf1 zf1Var, final g53 g53Var, ih1 ih1Var, int i) {
        str.getClass();
        zf1Var.getClass();
        ih1Var.e0(-1953897416);
        int i2 = (ih1Var.f(str) ? 4 : 2) | i | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            final String e2 = ho4.e(2131755527, new Object[]{str}, ih1Var);
            ww3 ww3Var = qc0.t;
            x75 x75Var = (x75) ih1Var.j(ww3Var);
            boolean f2 = ih1Var.f(x75Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (f2 || P == obj) {
                P = new sg5(x75Var);
                ih1Var.m0(P);
            }
            Object obj2 = (sg5) P;
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = u42.a(booleanValue ? 1.0f : 0.0f);
                ih1Var.m0(P2);
            }
            final re reVar = (re) P2;
            boolean h = ih1Var.h(reVar);
            Object P3 = ih1Var.P();
            if (h || P3 == obj) {
                P3 = new ty2(reVar, null, (byte) 5);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, t45.a);
            long j = o35.R(ih1Var) ? b : a;
            yw3 a2 = ww3Var.a(obj2);
            final long j2 = j;
            b33.a(a2, d7.I(-1842727048, new pg1() { // from class: og5
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    if (ih1Var2.U(intValue & 1, (intValue & 3) != 2)) {
                        g53 k = th4.k(ux5.z(g53.this, -9.7f, -9.7f), 26.0f);
                        re reVar2 = reVar;
                        boolean h2 = ih1Var2.h(reVar2);
                        Object P4 = ih1Var2.P();
                        g70 g70Var = yb0.a;
                        if (h2 || P4 == g70Var) {
                            P4 = new jo(reVar2, (byte) 11);
                            ih1Var2.m0(P4);
                        }
                        g53 C = n63.C(k, (bg1) P4);
                        p44 p44Var = q44.a;
                        g53 p = e44.p(b33.p(C, j2, p44Var), false, null, new t34(0), zf1Var, 11);
                        String str2 = e2;
                        boolean f3 = ih1Var2.f(str2);
                        Object P5 = ih1Var2.P();
                        if (f3 || P5 == g70Var) {
                            P5 = new ab2(str2, (byte) 17);
                            ih1Var2.m0(P5);
                        }
                        g53 b2 = va4.b(p, false, (bg1) P5);
                        i33 c2 = wz.c(g70.t, false);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, b2);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(gl2.g0);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(c53.t, ih1Var2, c2);
                        lo4.d(c53.s, ih1Var2, l);
                        lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                        lo4.c(ih1Var2);
                        lo4.d(c53.r, ih1Var2, U);
                        wz.a(b33.p(th4.l(d53.a, 12.3f, 2.0f), b80.b, p44Var), ih1Var2, 0);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 48);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sm1(str, zf1Var, g53Var, i, (byte) 1);
        }
    }
}
