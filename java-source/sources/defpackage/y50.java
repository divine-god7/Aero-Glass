package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class y50 {
    public static final long a = x92.c(4281648985L);
    public static final float b = 120.0f;
    public static final float c = 220.0f;
    public static final float d = 200.0f;
    public static final float e = 14.0f;
    public static final float f = 14.0f;
    public static final float g = 5.0f;
    public static final float h = 26.0f;
    public static final float i = 16.0f;
    public static final List j;
    public static final long k;

    static {
        dm3 dm3Var = new dm3(Float.valueOf(0.62f), Float.valueOf(0.0f));
        Float valueOf = Float.valueOf(0.05f);
        Float valueOf2 = Float.valueOf(0.58f);
        dm3 dm3Var2 = new dm3(valueOf, valueOf2);
        dm3 dm3Var3 = new dm3(Float.valueOf(0.46f), valueOf2);
        dm3 dm3Var4 = new dm3(Float.valueOf(0.36f), Float.valueOf(1.0f));
        Float valueOf3 = Float.valueOf(0.95f);
        Float valueOf4 = Float.valueOf(0.4f);
        j = w70.R(dm3Var, dm3Var2, dm3Var3, dm3Var4, new dm3(valueOf3, valueOf4), new dm3(Float.valueOf(0.54f), valueOf4));
        k = wn4.f(34);
    }

    public static final void a(int i2, int i3, ih1 ih1Var) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-475079924);
        int i4 = (ih1Var2.d(i2) ? 4 : 2) | i3;
        if (ih1Var2.U(i4 & 1, (i4 & 3) != 2)) {
            y80 a2 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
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
            g53 l2 = th4.l(d53Var, i, h);
            Object P = ih1Var2.P();
            if (P == yb0.a) {
                P = new mn((byte) 11);
                ih1Var2.m0(P);
            }
            n63.b(l2, (bg1) P, ih1Var2, 54);
            nv4.b(i2 + "%", null, b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.b, 0L, k, qe1.v, null, 0L, null, 0L, null, 0, 16777209), ih1Var, 384, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new q50(i2, i3, (byte) 0);
        }
    }

    public static final void b(o50 o50Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i2) {
        o50 o50Var2;
        si1 si1Var2;
        ih1 ih1Var2;
        g53 g53Var2;
        ns3 f2;
        o50Var.getClass();
        ih1Var.e0(168537848);
        int i3 = (ih1Var.d(o50Var.ordinal()) ? 4 : 2) | i2 | (ih1Var.f(si1Var) ? 32 : 16) | 384;
        if (!ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            o50Var2 = o50Var;
            si1Var2 = si1Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
            g53Var2 = g53Var;
        } else {
            if (o50Var == o50.q) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new kk3(o50Var, si1Var, i2, (byte) 9);
                    return;
                }
                return;
            }
            if (ih1Var.j(ps1.c) != null) {
                ih1Var.d0(94526725);
                ih1Var.q(false);
                f2 = null;
            } else {
                ih1Var.d0(-1243876408);
                f2 = f(ih1Var);
                ih1Var.q(false);
            }
            ns3 ns3Var = f2;
            d53 d53Var = d53.a;
            ih1Var2 = ih1Var;
            c(o50Var, si1Var, ns3Var, d53Var, ih1Var2, (i3 & 126) | 3072, 0);
            o50Var2 = o50Var;
            si1Var2 = si1Var;
            g53Var2 = d53Var;
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kl((byte) 5, i2, o50Var2, si1Var2, g53Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(defpackage.o50 r13, defpackage.si1 r14, defpackage.ns3 r15, defpackage.g53 r16, defpackage.ih1 r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y50.c(o50, si1, ns3, g53, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final defpackage.o50 r20, final int r21, final defpackage.si1 r22, final defpackage.yf r23, defpackage.g53 r24, defpackage.ih1 r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y50.d(o50, int, si1, yf, g53, ih1, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(o50 o50Var, si1 si1Var, g53 g53Var, int i2, ih1 ih1Var, int i3) {
        int i4;
        g53 g53Var2;
        int i5;
        o50Var.getClass();
        si1Var.getClass();
        ih1Var.e0(-1948241121);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.d(o50Var.ordinal()) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        int i6 = i4 | 3456;
        byte b2 = 1;
        if (!ih1Var.U(i6 & 1, (i6 & 1171) != 1170)) {
            ih1Var.X();
            g53Var2 = g53Var;
            i5 = i2;
        } else {
            if (o50Var == o50.q) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new tg(o50Var, si1Var, i3);
                    return;
                }
                return;
            }
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ru3.f(0, ih1Var);
            }
            qm3 qm3Var = (qm3) P;
            Object P2 = ih1Var.P();
            Object[] objArr = 0;
            if (P2 == g70Var) {
                P2 = new ej((Object) qm3Var, (ne0) (objArr == true ? 1 : 0), b2);
                ih1Var.m0(P2);
            }
            int i7 = i6 & 14;
            kp0.n((pg1) P2, ih1Var, o50Var);
            Integer valueOf = Integer.valueOf(qm3Var.h());
            bi4 bi4Var = ih1Var.G;
            int i8 = bi4Var.g;
            Object z = x92.z(i8 < bi4Var.h ? bi4Var.p(bi4Var.b, i8) : null, o50Var, valueOf);
            if (z == null) {
                z = new gc2(o50Var, valueOf);
            }
            ih1Var.b0(346036063, z);
            d53 d53Var = d53.a;
            d(o50Var, 76, si1Var, null, d53Var, ih1Var, i7 | 3072 | ((i6 >> 6) & 112) | ((i6 << 3) & 896) | (57344 & (i6 << 6)), 0);
            ih1Var.q(false);
            g53Var2 = d53Var;
            i5 = 76;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new r50(o50Var, si1Var, g53Var2, i5, i3);
        }
    }

    public static final ns3 f(ih1 ih1Var) {
        Context context = (Context) ih1Var.j(e7.b);
        ay3 e2 = or4.e(((br2) ih1Var.j(vt2.a)).h().j);
        byte b2 = 0;
        w83 B = o35.B(e2, e2.getValue(), ih1Var, 0, 0);
        Object[] objArr = {context};
        boolean h2 = ih1Var.h(context);
        Object P = ih1Var.P();
        ne0 ne0Var = null;
        if (h2 || P == yb0.a) {
            P = new x50(context, ne0Var, b2);
            ih1Var.m0(P);
        }
        ns3 ns3Var = (ns3) zj6.a(null, objArr, (pg1) P, ih1Var, 6).getValue();
        if (((rq2) B.getValue()).compareTo(rq2.r) >= 0) {
            return ns3Var;
        }
        return null;
    }
}
