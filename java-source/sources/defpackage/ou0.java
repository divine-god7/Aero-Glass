package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ou0 {
    public static final long a = x92.c(4294111991L);
    public static final long b = x92.c(4278190080L);
    public static final long c = b80.b(0.55f, b80.d);
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final List h;

    static {
        long j = b80.b;
        d = b80.b(0.5f, j);
        e = b80.b(0.22f, j);
        f = x92.c(4278519046L);
        g = x92.c(4285427315L);
        h = w70.R(new b80(x92.c(4292467166L)), new b80(x92.c(4287532691L)), new b80(x92.c(4284111455L)), new b80(x92.c(4290295997L)));
    }

    public static final void a(gu0 gu0Var, zf1 zf1Var, g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        zf1Var.getClass();
        ih1Var.e0(602237973);
        int i2 = (ih1Var.f(gu0Var) ? 4 : 2) | i | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            ru0 g2 = g(gu0Var.a, ih1Var, 0);
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            boolean z = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            g53 h2 = d7.h(g53Var.f(th4.c));
            boolean h3 = ih1Var.h(g2) | ih1Var.g(z);
            Object P = ih1Var.P();
            if (h3 || P == yb0.a) {
                P = new rl(g2, z, (byte) 1);
                ih1Var.m0(P);
            }
            ux5.a(d7.p(h2, (bg1) P), null, d7.I(1515400555, new vj(g2, gu0Var, zf1Var, ab0Var, (byte) 3), ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new b(gu0Var, zf1Var, g53Var, ab0Var, i, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static final void b(gu0 gu0Var, ru0 ru0Var, zf1 zf1Var, float f2, float f3, ab0 ab0Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        hy hyVar;
        g53 g53Var;
        ?? r8;
        gu0 gu0Var2 = gu0Var;
        ih1 ih1Var3 = ih1Var;
        ih1Var3.e0(-2096243492);
        int i2 = i | (ih1Var3.f(gu0Var2) ? 4 : 2) | (ih1Var3.f(ru0Var) ? 32 : 16) | (ih1Var3.h(zf1Var) ? 256 : 128) | (ih1Var3.c(f2) ? 2048 : 1024) | (ih1Var3.c(f3) ? 16384 : 8192) | (ih1Var3.h(ab0Var) ? 131072 : 65536);
        if (ih1Var3.U(i2 & 1, (74899 & i2) != 74898)) {
            sf1 sf1Var = gu0Var2.b;
            int i3 = gu0Var2.c;
            float f4 = 0.07f * f3;
            float f5 = sf1Var == sf1.FULL ? f4 * 2.0f : f4;
            float f6 = sf1Var.p;
            float f7 = sf1Var.o;
            float min = Math.min((f3 - f5) / (f6 - f7), (0.8f * f2) / 417.0f);
            float f8 = min * 417.0f;
            float f9 = min * 889.0f;
            float f10 = (f2 - f8) / 2.0f;
            int ordinal = sf1Var.ordinal();
            float f11 = ordinal != 1 ? ordinal != 2 ? f4 - ((f7 + 7.5f) * min) : (f3 - f9) / 2.0f : (f3 - f4) - (881.5f * min);
            tu0 tu0Var = (tu0) ih1Var3.j(qc0.h);
            float f12 = 402.0f * min;
            float f13 = min * 874.0f;
            long d0 = (tu0Var.d0(f12) << 32) | (tu0Var.d0(f13) & 4294967295L);
            boolean e2 = ((i2 & 112) == 32) | ih1Var3.e(d0);
            Object P = ih1Var3.P();
            Object obj = yb0.a;
            if (e2 || P == obj) {
                lb5 lb5Var = ru0Var.b;
                P = new f95(new lb5(lb5Var.a, d0, lb5Var.c, ru0Var.a));
                ih1Var3.m0(P);
            }
            f95 f95Var = (f95) P;
            boolean c2 = ih1Var3.c(min) | ih1Var3.f(f95Var) | ((i2 & 896) == 256) | ih1Var3.d(i3);
            Object P2 = ih1Var3.P();
            if (c2 || P2 == obj) {
                P2 = new fu0(min, f95Var, zf1Var, i3);
                ih1Var3.m0(P2);
            }
            Object obj2 = (fu0) P2;
            d53 d53Var = d53.a;
            g53 z = ux5.z(d53Var, f10, f11);
            hy hyVar2 = g70.p;
            g53 a2 = q46.a(th4.l(th4.p(z), f8, f9), min * 28.0f, new qe0(69.5f * min), 0L, 0L, 24);
            boolean c3 = ((i2 & 14) == 4) | ih1Var3.c(min) | ih1Var3.f(tu0Var) | ih1Var3.f(obj2);
            Object P3 = ih1Var3.P();
            if (c3 || P3 == obj) {
                hyVar = hyVar2;
                g53Var = a2;
                Object k80Var = new k80(min, tu0Var, gu0Var, obj2, (byte) 2);
                min = min;
                gu0Var2 = gu0Var;
                ih1Var3.m0(k80Var);
                P3 = k80Var;
            } else {
                hyVar = hyVar2;
                g53Var = a2;
                gu0Var2 = gu0Var;
            }
            g53 q = d7.q(g53Var, (bg1) P3);
            i33 c4 = wz.c(hyVar, false);
            float f14 = min;
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l = ih1Var3.l();
            g53 U = w70.U(ih1Var3, q);
            sb0.d.getClass();
            ih1Var3.g0();
            boolean z2 = ih1Var3.S;
            zf1 zf1Var2 = gl2.g0;
            if (z2) {
                ih1Var3.k(zf1Var2);
            } else {
                ih1Var3.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var3, c4);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var3, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var3, valueOf);
            lo4.c(ih1Var3);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var3, U);
            g53 g2 = d7.g(th4.l(u42.C(d53Var, f14 * 7.5f), f12, f13), new qe0(62.0f * f14));
            boolean f15 = ih1Var3.f(f95Var);
            Object P4 = ih1Var3.P();
            if (f15 || P4 == obj) {
                r8 = 0;
                P4 = new mu0(f95Var, (byte) 0);
                ih1Var3.m0(P4);
            } else {
                r8 = 0;
            }
            g53 F = d7.F(g2, (bg1) P4);
            i33 c5 = wz.c(hyVar, r8);
            int hashCode2 = Long.hashCode(ih1Var3.T);
            to3 l2 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, F);
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(zf1Var2);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var, ih1Var3, c5);
            lo4.d(eb0Var2, ih1Var3, l2);
            ru3.u(hashCode2, ih1Var3, eb0Var3, ih1Var3);
            lo4.d(eb0Var4, ih1Var3, U2);
            o35.e(ru0Var.a, th4.c, ae0.c, 0.0f, null, ih1Var, 25008, 232);
            ih1 ih1Var4 = ih1Var;
            ab0Var.e(obj2, ih1Var4, Integer.valueOf((i2 >> 12) & 112));
            if (gu0Var2.e) {
                ih1Var4.d0(1797360563);
                d(f14, r8, ih1Var4);
            } else {
                ih1Var4.d0(-116363758);
            }
            ih1Var4.q(r8);
            ih1Var4.q(true);
            ih1Var4.q(true);
            ih1Var2 = ih1Var4;
        } else {
            ih1Var3.X();
            ih1Var2 = ih1Var3;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new nu0(gu0Var2, ru0Var, zf1Var, f2, f3, ab0Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final float r16, final float r17, final float r18, defpackage.g53 r19, final defpackage.ab0 r20, defpackage.ih1 r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou0.c(float, float, float, g53, ab0, ih1, int, int):void");
    }

    public static final void d(final float f2, final int i, ih1 ih1Var) {
        ih1Var.e0(2045559642);
        int i2 = (ih1Var.c(f2) ? 4 : 2) | i | (ih1Var.g(true) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            wv4 a2 = zi6.a(ih1Var);
            o65 d2 = im4.d(uf2.r(), ih1Var);
            c81 c81Var = th4.c;
            boolean f3 = ((i2 & 14) == 4) | ih1Var.f(a2) | ih1Var.h(d2) | ((i2 & 112) == 32);
            Object P = ih1Var.P();
            if (f3 || P == yb0.a) {
                P = new r7(f2, a2, d2, (byte) 2);
                ih1Var.m0(P);
            }
            ik4.a(ih1Var, d7.q(c81Var, (bg1) P));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(f2, i) { // from class: ku0
                public final /* synthetic */ float o;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    ou0.d(this.o, Z, (ih1) obj);
                    return t45.a;
                }
            };
        }
    }

    public static final void e(gu0 gu0Var, ru0 ru0Var, zf1 zf1Var, float f2, float f3, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2 = gu0Var.c;
        ih1Var.e0(1064811160);
        int i3 = i | (ih1Var.f(gu0Var) ? 4 : 2) | (ih1Var.f(ru0Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.c(f2) ? 2048 : 1024) | (ih1Var.c(f3) ? 16384 : 8192) | (ih1Var.h(ab0Var) ? 131072 : 65536);
        if (ih1Var.U(i3 & 1, (74899 & i3) != 74898)) {
            float min = Math.min(f2, f3) * 0.07f;
            float f4 = min * 2.0f;
            long floatToRawIntBits = (Float.floatToRawIntBits(f3 - f4) & 4294967295L) | (Float.floatToRawIntBits(f2 - f4) << 32);
            int i4 = (int) (floatToRawIntBits >> 32);
            float intBitsToFloat = Float.intBitsToFloat(i4) / 330.0f;
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            int i5 = (int) (floatToRawIntBits & 4294967295L);
            long d0 = (tu0Var.d0(Float.intBitsToFloat(i4)) << 32) | (tu0Var.d0(Float.intBitsToFloat(i5)) & 4294967295L);
            int i6 = i3 & 112;
            boolean e2 = (i6 == 32) | ih1Var.e(d0);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (e2 || P == obj) {
                lb5 lb5Var = ru0Var.b;
                P = new f95(new lb5(lb5Var.a, d0, lb5Var.c, ru0Var.a));
                ih1Var.m0(P);
            }
            f95 f95Var = (f95) P;
            boolean c2 = ih1Var.c(intBitsToFloat) | ih1Var.f(f95Var) | ((i3 & 896) == 256) | ih1Var.d(i2);
            Object P2 = ih1Var.P();
            if (c2 || P2 == obj) {
                P2 = new fu0(intBitsToFloat, f95Var, zf1Var, i2);
                ih1Var.m0(P2);
            }
            fu0 fu0Var = (fu0) P2;
            float min2 = Math.min(1.0f, intBitsToFloat * 2.0f) * 26.0f;
            g53 g2 = d7.g(q46.a(th4.l(ux5.z(d53.a, min, min), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5)), 14.0f, new qe0(min2), 0L, 0L, 24), new qe0(min2));
            boolean f5 = ih1Var.f(f95Var);
            Object P3 = ih1Var.P();
            if (f5 || P3 == obj) {
                P3 = new mu0(f95Var, (byte) 1);
                ih1Var.m0(P3);
            }
            g53 F = d7.F(g2, (bg1) P3);
            boolean z = i6 == 32;
            Object P4 = ih1Var.P();
            if (z || P4 == obj) {
                P4 = new w(ru0Var, (byte) 20);
                ih1Var.m0(P4);
            }
            g53 p = d7.p(F, (bg1) P4);
            i33 c3 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c3);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            c(330.0f, (Float.intBitsToFloat(i5) * 330.0f) / Float.intBitsToFloat(i4), intBitsToFloat, null, d7.I(709470416, new my2(ab0Var, fu0Var, (byte) 7), ih1Var), ih1Var, 24582, 8);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nu0(gu0Var, ru0Var, zf1Var, f2, f3, ab0Var, i, (byte) 1);
        }
    }

    public static final void f(h01 h01Var, z8 z8Var) {
        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32));
        Bitmap bitmap = z8Var.a;
        float max = Math.max(intBitsToFloat / bitmap.getWidth(), Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / bitmap.getHeight());
        int y = b33.y(b33.W(Float.intBitsToFloat((int) (h01Var.d() >> 32)) / max), 1, bitmap.getWidth());
        h01.s(h01Var, z8Var, (((bitmap.getWidth() - y) / 2) << 32) | (((bitmap.getHeight() - r0) / 2) & 4294967295L), (b33.y(b33.W(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / max), 1, bitmap.getHeight()) & 4294967295L) | (y << 32), 0L, (b33.W(Float.intBitsToFloat((int) (h01Var.d() >> 32))) << 32) | (4294967295L & b33.W(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)))), 0.0f, null, 0, 1000);
    }

    public static final ru0 g(d20 d20Var, ih1 ih1Var, int i) {
        d20Var.getClass();
        Resources resources = (Resources) ih1Var.j(e7.c);
        ru0 ru0Var = (ru0) su0.a.get(d20Var);
        boolean h2 = ((((i & 14) ^ 6) > 4 && ih1Var.d(d20Var.ordinal())) || (i & 6) == 4) | ih1Var.h(resources);
        Object P = ih1Var.P();
        if (h2 || P == yb0.a) {
            P = new o9(d20Var, resources, (ne0) null, (byte) 5);
            ih1Var.m0(P);
        }
        return (ru0) or4.P(ru0Var, d20Var, (pg1) P, ih1Var, (i << 3) & 112).getValue();
    }
}
