package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rf3 {
    public static final float A;
    public static final long A0;
    public static final float B;
    public static final long B0;
    public static final float C;
    public static final float C0;
    public static final float D;
    public static final float D0;
    public static final float E;
    public static final long E0;
    public static final float F;
    public static final int F0;
    public static final float G;
    public static final long G0;
    public static final float H;
    public static final float I;
    public static final float J;
    public static final float K;
    public static final float L;
    public static final float M;
    public static final float N;
    public static final float O;
    public static final float P;
    public static final float Q;
    public static final float R;
    public static final float S;
    public static final float T;
    public static final float U;
    public static final float V;
    public static final float W;
    public static final float X;
    public static final float Y;
    public static final iw4 Z;
    public static final jp a = new jp((byte) 27);
    public static final float a0;
    public static final long b;
    public static final float b0;
    public static final nr4 c;
    public static final float c0;
    public static final mf4 d;
    public static final float d0;
    public static final iw4 e;
    public static final float e0;
    public static final float f;
    public static final float f0;
    public static final float g;
    public static final float g0;
    public static final float h;
    public static final float h0;
    public static final float i;
    public static final float i0;
    public static final float j;
    public static final int j0;
    public static final float k;
    public static final float k0;
    public static final float l;
    public static final float l0;
    public static final float m;
    public static final float m0;
    public static final long n;
    public static final float n0;
    public static final long o;
    public static final float o0;
    public static final long p;
    public static final float p0;
    public static final long q;
    public static final float q0;
    public static final float r;
    public static final List r0;
    public static final float s;
    public static final float s0;
    public static final float t;
    public static final float t0;
    public static final float u;
    public static final float u0;
    public static final float v;
    public static final float v0;
    public static final float w;
    public static final float w0;
    public static final float x;
    public static final float x0;
    public static final float y;
    public static final long y0;
    public static final float z;
    public static final long z0;

    static {
        long c2 = x92.c(4278519303L);
        b = c2;
        c = new nr4(c2);
        mf4 mf4Var = new mf4(2, b80.b(0.55f, b80.b));
        d = mf4Var;
        e = iw4.a(uo.c, 0L, 0L, qe1.v, null, 0L, mf4Var, 0L, null, 0, 16769019);
        f = 24.0f;
        g = 4.0f;
        float f2 = ip1.a;
        h = 64.0f;
        i = 14.0f;
        j = 16.0f;
        k = 10.0f;
        l = 20.0f;
        m = 8.0f;
        n = x92.c(4284374246L);
        o = x92.c(4281389400L);
        p = x92.c(4290730738L);
        q = x92.c(4284797695L);
        r = 40.0f;
        s = 18.0f;
        t = 420.0f;
        u = 28.0f;
        v = 14.0f;
        w = 4.0f;
        x = 60.0f;
        y = 52.0f;
        z = 230.0f;
        A = 44.0f;
        B = 88.0f;
        C = 44.0f;
        D = 78.0f;
        E = 10.0f;
        F = 20.0f;
        G = 12.0f;
        H = 2.0f;
        I = 1.0f;
        J = 260.0f;
        K = 46.0f;
        L = 60.0f;
        M = 30.0f;
        N = 46.0f;
        O = 2.0f;
        P = 220.0f;
        Q = 16.0f;
        R = 34.0f;
        S = 26.0f;
        T = 24.0f;
        U = 10.0f;
        V = 6.0f;
        W = 12.0f;
        X = 22.0f;
        Y = 22.0f;
        Z = iw4.a(uo.a, 0L, 0L, qe1.w, null, 0L, mf4Var, 0L, null, 0, 16769019);
        a0 = 10.0f;
        b0 = 6.0f;
        c0 = 184.0f;
        d0 = 108.0f;
        e0 = 14.0f;
        f0 = 36.0f;
        g0 = 1.5f;
        h0 = 3.0f;
        i0 = 10.0f;
        j0 = b33.W(1100.0f);
        k0 = 6.0f;
        l0 = 0.6f;
        m0 = 1.8f;
        n0 = 8.0f;
        o0 = 170.0f;
        p0 = 1.5f;
        q0 = 10.0f;
        r0 = w70.R(qb2.p, qb2.q, qb2.r);
        s0 = 12.0f;
        t0 = 190.0f;
        u0 = 12.0f;
        v0 = 3.0f;
        w0 = 18.0f;
        x0 = 14.0f;
        y0 = x92.c(4294933081L);
        z0 = x92.c(4294947648L);
        A0 = x92.c(4281648985L);
        B0 = x92.b(1728053247);
        C0 = 10.0f;
        D0 = 1.25f;
        E0 = b33.X(500.0d);
        F0 = b33.W(1200.0f);
        G0 = b33.X(1100.0d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
    
        if (r14 == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0085, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r14 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0083 -> B:11:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(long r12, defpackage.pe0 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.of3
            if (r0 == 0) goto L13
            r0 = r14
            of3 r0 = (defpackage.of3) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            of3 r0 = new of3
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.t
            int r1 = r0.u
            r2 = 10
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L3e
            if (r1 == r4) goto L38
            if (r1 != r3) goto L31
            long r12 = r0.s
            long r6 = r0.r
            defpackage.u42.R(r14)
            r8 = r6
            goto L86
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            r12 = 0
            return r12
        L38:
            long r12 = r0.r
            defpackage.u42.R(r14)
            goto L5a
        L3e:
            defpackage.u42.R(r14)
            zd3 r14 = new zd3
            r14.<init>(r2)
            r0.r = r12
            r0.u = r4
            rh0 r1 = r0.p
            r1.getClass()
            md r1 = defpackage.n63.x(r1)
            java.lang.Object r14 = r1.a(r0, r14)
            if (r14 != r5) goto L5a
            goto L85
        L5a:
            java.lang.Number r14 = (java.lang.Number) r14
            long r6 = r14.longValue()
            r8 = r12
            r12 = r6
        L62:
            long r6 = r6 - r12
            r10 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r10 * r8
            int r14 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r14 >= 0) goto L8d
            zd3 r14 = new zd3
            r14.<init>(r2)
            r0.r = r8
            r0.s = r12
            r0.u = r3
            rh0 r1 = r0.p
            r1.getClass()
            md r1 = defpackage.n63.x(r1)
            java.lang.Object r14 = r1.a(r0, r14)
            if (r14 != r5) goto L86
        L85:
            return r5
        L86:
            java.lang.Number r14 = (java.lang.Number) r14
            long r6 = r14.longValue()
            goto L62
        L8d:
            t45 r12 = defpackage.t45.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf3.A(long, pe0):java.lang.Object");
    }

    public static final m35 B(float f2) {
        return or4.m0(b33.W(f2 * 1000.0f), 0, d21.d, 2);
    }

    public static final long C(cm4 cm4Var) {
        int ordinal = cm4Var.ordinal();
        if (ordinal == 0) {
            return n;
        }
        if (ordinal == 1) {
            return o;
        }
        if (ordinal == 2) {
            return p;
        }
        if (ordinal == 3) {
            return q;
        }
        g24.c();
        return 0L;
    }

    public static final long D(qb2 qb2Var) {
        int ordinal = qb2Var.ordinal();
        if (ordinal == 0) {
            return B0;
        }
        if (ordinal == 1) {
            return y0;
        }
        if (ordinal == 2) {
            return z0;
        }
        if (ordinal == 3) {
            return A0;
        }
        g24.c();
        return 0L;
    }

    public static final String E(ef4 ef4Var, ih1 ih1Var) {
        int i2;
        int i3;
        String l2;
        if (ef4Var instanceof cf4) {
            ih1Var.d0(2084731931);
            String d2 = ho4.d(((cf4) ef4Var).a.o, ih1Var);
            ih1Var.q(false);
            return d2;
        }
        if (!(ef4Var instanceof df4)) {
            throw ge.e(2084730615, ih1Var, false);
        }
        ih1Var.d0(2084734581);
        df4 df4Var = (df4) ef4Var;
        d20 d20Var = df4Var.a;
        if (d20Var != null) {
            ih1Var.d0(2084735769);
            l2 = ho4.d(d20Var.o, ih1Var);
            ih1Var.q(false);
        } else {
            if (df4Var.b) {
                i2 = 2084737938;
                i3 = 2131756047;
            } else {
                i2 = 2084740527;
                i3 = 2131756045;
            }
            l2 = ru3.l(ih1Var, i2, i3, ih1Var, false);
        }
        ih1Var.q(false);
        return l2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r16, defpackage.si1 r17, defpackage.zf1 r18, boolean r19, defpackage.ih1 r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf3.a(java.lang.String, si1, zf1, boolean, ih1, int, int):void");
    }

    public static final void b(final yf3 yf3Var, ym4 ym4Var, final si1 si1Var, final List list, final String str, final bg1 bg1Var, final List list2, final ef4 ef4Var, final bg1 bg1Var2, final z8 z8Var, final zf1 zf1Var, final bg1 bg1Var3, final ai1 ai1Var, final zf1 zf1Var2, final zf1 zf1Var3, final ve4 ve4Var, final zf1 zf1Var4, ih1 ih1Var, final int i2) {
        ym4 ym4Var2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1054183645);
        int i3 = i2 | (ih1Var2.d(yf3Var.ordinal()) ? 4 : 2) | (ih1Var2.f(ym4Var) ? 32 : 16) | (ih1Var2.f(si1Var) ? 256 : 128) | (ih1Var2.f(list) ? 2048 : 1024) | (ih1Var2.f(str) ? 16384 : 8192) | (ih1Var2.h(bg1Var) ? 131072 : 65536) | (ih1Var2.f(list2) ? 1048576 : 524288) | (ih1Var2.f(ef4Var) ? 8388608 : 4194304) | (ih1Var2.h(bg1Var2) ? 67108864 : 33554432) | (ih1Var2.f(z8Var) ? 536870912 : 268435456);
        int i4 = 262656 | (ih1Var2.h(zf1Var) ? 4 : 2) | (ih1Var2.h(bg1Var3) ? 32 : 16) | (ih1Var2.h(ai1Var) ? 256 : 128) | (ih1Var2.h(zf1Var2) ? 2048 : 1024) | (ih1Var2.h(zf1Var3) ? 16384 : 8192) | (ih1Var2.h(zf1Var4) ? 1048576 : 524288);
        if (ih1Var2.U(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 533651) == 533650) ? false : true)) {
            boolean z2 = ym4Var.a;
            tu0 tu0Var = (tu0) ih1Var2.j(qc0.h);
            ih1Var2.d0(541820650);
            WeakHashMap weakHashMap = lf5.w;
            float L0 = tu0Var.L0(wn4.c(ih1Var2).e.e().d);
            ih1Var2.q(false);
            g53 G2 = u42.G(or4.e0(th4.c), 0.0f, 0.0f, 0.0f, L0 + s, 7);
            lp lpVar = x92.b;
            y80 a2 = w80.a(lpVar, g70.B, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, G2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U2);
            g53 d2 = th4.d(new wl2(1.0f, true), 1.0f);
            i33 c2 = wz.c(g70.t, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, d2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c2);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U3);
            b33.f(yf3Var == yf3.q, null, false, d7.I(-1331253417, new pe3((byte) 0, list, str, bg1Var, si1Var, z2), ih1Var2), ih1Var2, 3072, 6);
            b33.f(yf3Var == yf3.v, null, false, d7.I(131722446, new xq1((byte) 5, (Object) si1Var, (Object) zf1Var2, (Object) zf1Var3, z2), ih1Var2), ih1Var2, 3072, 6);
            ih1Var2 = ih1Var2;
            ih1Var2.q(true);
            g53 c3 = ef6.c(th4.g(th4.d(d53.a, 1.0f), 0.0f, t, 1), ef6.b(ih1Var2), true);
            y80 a3 = w80.a(lpVar, g70.C, ih1Var2, 48);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l4 = ih1Var2.l();
            g53 U4 = w70.U(ih1Var2, c3);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l4);
            ru3.u(hashCode3, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U4);
            switch (yf3Var.ordinal()) {
                case u42.s /* 0 */:
                case 5:
                case 6:
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    ym4Var2 = ym4Var;
                    ih1Var2.d0(1419289555);
                    ih1Var2.q(false);
                    break;
                case 1:
                    ym4Var2 = ym4Var;
                    ih1Var2.d0(1419291193);
                    a(ho4.d(2131755992, ih1Var2), si1Var, zf1Var4, false, ih1Var2, ((i3 >> 3) & 112) | ((i4 >> 12) & 896), 8);
                    ih1Var2.q(false);
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    ym4Var2 = ym4Var;
                    ih1Var2.d0(1048484163);
                    c(E(ef4Var, ih1Var2), ho4.d(2131756044, ih1Var2), false, null, ih1Var2, 0);
                    ih1Var2 = ih1Var;
                    w(list2, ef4Var, z8Var, bg1Var2, ih1Var2, ((i3 >> 18) & 126) | ((i3 >> 21) & 896) | ((i3 >> 15) & 7168));
                    boolean z4 = (i3 & 112) == 32;
                    Object P2 = ih1Var2.P();
                    if (z4 || P2 == yb0.a) {
                        P2 = mj4.b(new se3(ym4Var2, yf3.r, 0.9f));
                        ih1Var2.m0(P2);
                    }
                    a(ho4.d(2131756046, ih1Var2), si1Var, zf1Var, ((Boolean) ((hn4) P2).getValue()).booleanValue(), ih1Var2, ((i3 >> 3) & 112) | ((i4 << 6) & 896), 0);
                    ih1Var2.q(false);
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    ym4Var2 = ym4Var;
                    ih1Var2.d0(1419310099);
                    ih1Var2.q(false);
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    ih1Var2.d0(1419311682);
                    h(ym4Var, si1Var, ai1Var, bg1Var3, zf1Var4, ih1Var2, ((i3 >> 3) & 126) | 512 | (i4 & 896) | ((i4 << 6) & 7168) | (57344 & (i4 >> 6)));
                    ym4Var2 = ym4Var;
                    ih1Var2 = ih1Var2;
                    ih1Var2.q(false);
                    break;
                default:
                    throw ge.e(1419283176, ih1Var2, false);
            }
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ym4Var2 = ym4Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            final ym4 ym4Var3 = ym4Var2;
            u2.d = new pg1(ym4Var3, si1Var, list, str, bg1Var, list2, ef4Var, bg1Var2, z8Var, zf1Var, bg1Var3, ai1Var, zf1Var2, zf1Var3, ve4Var, zf1Var4, i2) { // from class: qe3
                public final /* synthetic */ ai1 A;
                public final /* synthetic */ zf1 B;
                public final /* synthetic */ zf1 C;
                public final /* synthetic */ ve4 D;
                public final /* synthetic */ zf1 E;
                public final /* synthetic */ ym4 p;
                public final /* synthetic */ si1 q;
                public final /* synthetic */ List r;
                public final /* synthetic */ String s;
                public final /* synthetic */ bg1 t;
                public final /* synthetic */ List u;
                public final /* synthetic */ ef4 v;
                public final /* synthetic */ bg1 w;
                public final /* synthetic */ z8 x;
                public final /* synthetic */ zf1 y;
                public final /* synthetic */ bg1 z;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z2 = e44.Z(1);
                    rf3.b(yf3.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (ih1) obj, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void c(String str, String str2, boolean z2, List list, ih1 ih1Var, int i2) {
        boolean z3;
        List list2;
        ih1Var.e0(-1680658205);
        byte b2 = 16;
        int i3 = i2 | (ih1Var.f(str) ? 4 : 2) | (ih1Var.f(str2) ? 32 : 16) | 3456;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            dm3 dm3Var = new dm3(str, str2);
            g53 E2 = u42.E(th4.d(d53.a, 1.0f), u, 0.0f, 2);
            boolean g2 = ih1Var.g(booleanValue);
            Object P2 = ih1Var.P();
            if (g2 || P2 == yb0.a) {
                P2 = new gi(b2, booleanValue);
                ih1Var.m0(P2);
            }
            gj0.b(dm3Var, E2, (bg1) P2, null, "caption", null, d7.I(933600144, new fb0((byte) 5), ih1Var), ih1Var, 1597488, 40);
            list2 = s31.o;
            z3 = true;
        } else {
            ih1Var.X();
            z3 = z2;
            list2 = list;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new ll0((Object) str, (Object) str2, z3, (Object) list2, i2, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(defpackage.si1 r40, defpackage.g53 r41, defpackage.ab0 r42, defpackage.ih1 r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf3.d(si1, g53, ab0, ih1, int, int):void");
    }

    public static final void e(String str, si1 si1Var, zf1 zf1Var, ih1 ih1Var, int i2) {
        int i3;
        si1 si1Var2;
        zf1 zf1Var2;
        ih1Var.e0(-675873556);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            si1Var2 = si1Var;
            i3 |= ih1Var.f(si1Var2) ? 32 : 16;
        } else {
            si1Var2 = si1Var;
        }
        if ((i2 & 384) == 0) {
            zf1Var2 = zf1Var;
            i3 |= ih1Var.h(zf1Var2) ? 256 : 128;
        } else {
            zf1Var2 = zf1Var;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            hj1.a(zf1Var2, si1Var2, th4.g(u42.G(u42.E(th4.d(d53.a, 1.0f), T, 0.0f, 2), 0.0f, X, 0.0f, 0.0f, 13), y, 0.0f, 2), false, vi1.p, wi1.Large, null, d7.I(-466097216, new op4(str, (byte) 5), ih1Var), ih1Var, ((i3 >> 6) & 14) | 12804480 | (i3 & 112), 72);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kb((byte) 12, i2, str, si1Var, zf1Var);
        }
    }

    public static final void f(String str, String str2, g53 g53Var, iw4 iw4Var, List list, ih1 ih1Var, int i2) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1489151119);
        int i3 = i2 | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.f(str2) ? 32 : 16) | (ih1Var2.f(iw4Var) ? 2048 : 1024) | (ih1Var2.f(list) ? 16384 : 8192);
        byte b2 = 1;
        if (ih1Var2.U(i3 & 1, (i3 & 9363) != 9362)) {
            ih1Var2.Z();
            if ((i2 & 1) != 0 && !ih1Var2.B()) {
                ih1Var2.X();
            }
            ih1Var2.r();
            g53 E2 = u42.E(th4.d(g53Var, 1.0f), T, 0.0f, 2);
            boolean z2 = (57344 & i3) == 16384;
            Object P2 = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (z2 || P2 == g70Var) {
                P2 = new ap1(list, (byte) 2);
                ih1Var2.m0(P2);
            }
            g53 b3 = va4.b(E2, true, (bg1) P2);
            y80 a2 = w80.a(x92.b, g70.C, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, b3);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U2);
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new zd3(b2);
                ih1Var2.m0(P3);
            }
            d53 d53Var = d53.a;
            nv4.b(str, va4.b(d53Var, false, (bg1) P3), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, iw4Var, ih1Var2, i3 & 14, (i3 << 12) & 29360128, 130044);
            nv4.b(str2, u42.G(d53Var, 0.0f, V, 0.0f, 0.0f, 13), b80.b(0.74f, b80.d), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.f, ih1Var, ((i3 >> 3) & 14) | 432, 0, 130040);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new nl(str, str2, g53Var, iw4Var, list, i2);
        }
    }

    public static final void g(String str, ym4 ym4Var, xe4 xe4Var, si1 si1Var, ih1 ih1Var, int i2) {
        float f2 = xe4Var.a;
        ih1Var.e0(-1310800328);
        int i3 = i2 | (ih1Var.f(str) ? 4 : 2) | (ih1Var.f(ym4Var) ? 32 : 16) | (ih1Var.f(xe4Var) ? 256 : 128) | (ih1Var.f(si1Var) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) ih1Var.j(e7.b);
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            boolean f3 = ih1Var.f(context);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (f3 || P2 == obj) {
                Typeface a2 = c24.a(context, 2131230721);
                if (a2 == null) {
                    a2 = Typeface.DEFAULT_BOLD;
                    a2.getClass();
                }
                P2 = new mj1(a2);
                ih1Var.m0(P2);
            }
            mj1 mj1Var = (mj1) P2;
            boolean c2 = ih1Var.c(f2) | ih1Var.f(tu0Var);
            Object P3 = ih1Var.P();
            if (c2 || P3 == obj) {
                P3 = new lw4(tu0Var.B0(f2 * 0.29f));
                ih1Var.m0(P3);
            }
            b33.a(qc0.n.a(pk2.o), d7.I(1185254136, new ne3(str, mj1Var, ((lw4) P3).a, si1Var, xe4Var, ym4Var), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new b(str, ym4Var, xe4Var, si1Var, i2, (byte) 19);
        }
    }

    public static final void h(final ym4 ym4Var, final si1 si1Var, final ai1 ai1Var, final bg1 bg1Var, final zf1 zf1Var, ih1 ih1Var, final int i2) {
        int i3;
        ih1Var.e0(147079825);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(ym4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        int i4 = i3 | (ih1Var.h(ai1Var) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i4 |= ih1Var.h(bg1Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ih1Var.h(zf1Var) ? 16384 : 8192;
        }
        int i5 = i4;
        if (ih1Var.U(i5 & 1, (i5 & 9363) != 9362)) {
            Object P2 = ih1Var.P();
            if (P2 == yb0.a) {
                P2 = kp0.y(ih1Var);
                ih1Var.m0(P2);
            }
            final ai0 ai0Var = (ai0) P2;
            boolean z2 = ((Number) ym4Var.i.e.getValue()).floatValue() >= 0.5f;
            dm3 dm3Var = ((Number) ai1Var.b.a()).intValue() >= 2 ? new dm3(2131755996, 2131755995) : (((Number) ai1Var.b.a()).intValue() < 1 || !z2) ? new dm3(2131756000, 2131755993) : new dm3(2131755999, 2131755998);
            final int intValue = ((Number) dm3Var.o).intValue();
            final int intValue2 = ((Number) dm3Var.p).intValue();
            final String d2 = ho4.d(2131755997, ih1Var);
            final String d3 = ho4.d(2131755994, ih1Var);
            final boolean z3 = z2;
            d(si1Var, null, d7.I(-2089977472, new qg1() { // from class: we3
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    bl0 bl0Var;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue3 = ((Integer) obj3).intValue();
                    ((z80) obj).getClass();
                    if (ih1Var2.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                        String d4 = ho4.d(intValue, ih1Var2);
                        String d5 = ho4.d(intValue2, ih1Var2);
                        float f2 = rf3.Y;
                        d53 d53Var = d53.a;
                        g53 G2 = u42.G(d53Var, 0.0f, f2, 0.0f, 0.0f, 13);
                        iw4 a2 = iw4.a(uo.c, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211);
                        boolean z4 = z3;
                        ai1 ai1Var2 = ai1Var;
                        ym4 ym4Var2 = ym4Var;
                        ai0 ai0Var2 = ai0Var;
                        g70 g70Var = yb0.a;
                        if (z4) {
                            ih1Var2.d0(1622298902);
                            boolean h2 = ih1Var2.h(ai1Var2) | ih1Var2.f(ym4Var2) | ih1Var2.h(ai0Var2);
                            Object P3 = ih1Var2.P();
                            if (h2 || P3 == g70Var) {
                                P3 = new fe3(ai1Var2, ym4Var2, ai0Var2, (byte) 1);
                                ih1Var2.m0(P3);
                            }
                            bl0Var = new bl0(d3, (zf1) P3);
                            ih1Var2.q(false);
                        } else {
                            ih1Var2.d0(1622507160);
                            boolean h3 = ih1Var2.h(ai1Var2) | ih1Var2.f(ym4Var2) | ih1Var2.h(ai0Var2);
                            Object P4 = ih1Var2.P();
                            if (h3 || P4 == g70Var) {
                                P4 = new fe3(ai1Var2, ym4Var2, ai0Var2, (byte) 2);
                                ih1Var2.m0(P4);
                            }
                            bl0Var = new bl0(d2, (zf1) P4);
                            ih1Var2.q(false);
                        }
                        rf3.f(d4, d5, G2, a2, w70.Q(bl0Var), ih1Var2, 384);
                        int intValue4 = ((Number) ai1Var2.b.a()).intValue();
                        zf1 zf1Var2 = zf1Var;
                        if (intValue4 >= 2) {
                            ih1Var2.d0(1622775806);
                            rf3.e(ho4.d(2131755992, ih1Var2), si1Var, zf1Var2, ih1Var2, 0);
                            ik4.a(ih1Var2, th4.e(d53Var, rf3.S / 2.0f));
                            ih1Var2.q(false);
                        } else if (z4) {
                            ih1Var2.d0(1576374084);
                            ik4.a(ih1Var2, th4.e(d53Var, f2));
                            ih1Var2.q(false);
                        } else {
                            ih1Var2.d0(1576376118);
                            String d6 = ho4.d(2131756039, ih1Var2);
                            bg1 bg1Var2 = bg1Var;
                            boolean f3 = ih1Var2.f(bg1Var2) | ih1Var2.f(zf1Var2);
                            Object P5 = ih1Var2.P();
                            if (f3 || P5 == g70Var) {
                                P5 = new ti1(bg1Var2, zf1Var2, (byte) 27);
                                ih1Var2.m0(P5);
                            }
                            rf3.q(0, (zf1) P5, ih1Var2, d6, false);
                            ih1Var2.q(false);
                        }
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i5 >> 3) & 14) | 384, 2);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: xe3
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rf3.h(ym4.this, si1Var, ai1Var, bg1Var, zf1Var, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void i(int i2, ih1 ih1Var, boolean z2) {
        ih1 ih1Var2;
        b72 a2;
        ih1Var.e0(84256646);
        int i3 = (ih1Var.g(z2) ? 4 : 2) | i2;
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            if (z2) {
                ih1Var.d0(1828897288);
                ih1Var.q(false);
                a2 = null;
                ih1Var2 = ih1Var;
            } else {
                ih1Var.d0(1828931202);
                ih1Var2 = ih1Var;
                a2 = x07.a(x07.b("hint", ih1Var), 0.0f, 1.0f, or4.D(or4.m0(2800, 0, d21.d, 2), v04.o, 4), "hint", ih1Var2, 29112);
                ih1Var2.q(false);
            }
            boolean z3 = ih1Var2.j(qc0.n) == pk2.p;
            c81 c81Var = th4.c;
            boolean f2 = ih1Var2.f(a2) | ih1Var2.g(z3);
            Object P2 = ih1Var2.P();
            if (f2 || P2 == yb0.a) {
                P2 = new yd3(a2, z3);
                ih1Var2.m0(P2);
            }
            ik4.a(ih1Var2, d7.p(c81Var, (bg1) P2));
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new zi(z2, i2, b2);
        }
    }

    public static final void j(si1 si1Var, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, ih1 ih1Var, int i2) {
        ih1Var.e0(1531587189);
        int i3 = (ih1Var.f(si1Var) ? 4 : 2) | i2 | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.h(zf1Var2) ? 256 : 128) | (ih1Var.f(g53Var) ? 2048 : 1024);
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            d(si1Var, g53Var, d7.I(-2108485660, new e12(zf1Var, si1Var, zf1Var2, b2), ih1Var), ih1Var, ((i3 >> 6) & 112) | (i3 & 14) | 384, 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new f12(si1Var, zf1Var, zf1Var2, g53Var, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x05ba, code lost:
    
        if (r4 == null) goto L187;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(defpackage.ym4 r47, defpackage.ve4 r48, defpackage.x42 r49, boolean r50, defpackage.pg1 r51, defpackage.zf1 r52, defpackage.ih1 r53, int r54) {
        /*
            Method dump skipped, instructions count: 1632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf3.k(ym4, ve4, x42, boolean, pg1, zf1, ih1, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean, byte] */
    public static final void l(final ym4 ym4Var, final xe4 xe4Var, final rg1 rg1Var, final si1 si1Var, final boolean z2, final zf1 zf1Var, final zf1 zf1Var2, final ve4 ve4Var, final zf1 zf1Var3, ih1 ih1Var, final int i2) {
        ih1 ih1Var2;
        int i3;
        Object ef3Var;
        boolean z3;
        re reVar;
        w83 w83Var;
        hn4 hn4Var;
        hn4 hn4Var2;
        re reVar2;
        b72 b72Var;
        ih1 ih1Var3;
        Object l9Var;
        hn4 hn4Var3;
        eb0 eb0Var;
        eb0 eb0Var2;
        xe4 xe4Var2;
        eb0 eb0Var3;
        eb0 eb0Var4;
        ?? r10;
        ih1Var.e0(1519446438);
        int i4 = i2 | (ih1Var.f(ym4Var) ? 4 : 2) | (ih1Var.f(xe4Var) ? 32 : 16) | (ih1Var.h(rg1Var) ? 256 : 128) | (ih1Var.f(si1Var) ? 2048 : 1024) | (ih1Var.g(z2) ? 16384 : 8192) | (ih1Var.h(zf1Var) ? 131072 : 65536) | (ih1Var.h(zf1Var2) ? 1048576 : 524288) | (ih1Var.h(ve4Var) ? 8388608 : 4194304) | (ih1Var.h(zf1Var3) ? 67108864 : 33554432);
        if (ih1Var.U(i4 & 1, (38347923 & i4) != 38347922)) {
            boolean z4 = ym4Var.a;
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            int i5 = i4 & 14;
            boolean z5 = i5 == 4;
            Object P2 = ih1Var.P();
            yf3 yf3Var = yf3.s;
            Object obj = yb0.a;
            if (z5 || P2 == obj) {
                P2 = mj4.b(new se3(ym4Var, yf3Var, 0.7f));
                ih1Var.m0(P2);
            }
            hn4 hn4Var4 = (hn4) P2;
            boolean z6 = i5 == 4;
            Object P3 = ih1Var.P();
            if (z6 || P3 == obj) {
                P3 = mj4.b(new se3(ym4Var, yf3Var, z4 ? 0.3f : 4.3f));
                ih1Var.m0(P3);
            }
            hn4 hn4Var5 = (hn4) P3;
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                P4 = ux5.x(qb2.o);
                ih1Var.m0(P4);
            }
            w83 w83Var2 = (w83) P4;
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = new dy1(w83Var2, null);
                ih1Var.m0(P5);
            }
            kp0.n((pg1) P5, ih1Var, ym4Var);
            Object P6 = ih1Var.P();
            if (P6 == obj) {
                P6 = u42.a(1.0f);
                ih1Var.m0(P6);
            }
            re reVar3 = (re) P6;
            qb2 qb2Var = (qb2) w83Var2.getValue();
            boolean g2 = ((i4 & 29360128) == 8388608 || ih1Var.h(ve4Var)) | ih1Var.g(z4) | ih1Var.h(reVar3);
            Object P7 = ih1Var.P();
            if (g2 || P7 == obj) {
                i3 = i4;
                ef3Var = new ef3(ve4Var, z4, reVar3, w83Var2, null);
                z3 = z4;
                reVar = reVar3;
                w83Var = w83Var2;
                ih1Var.m0(ef3Var);
            } else {
                i3 = i4;
                w83Var = w83Var2;
                ef3Var = P7;
                z3 = z4;
                reVar = reVar3;
            }
            kp0.n((pg1) ef3Var, ih1Var, qb2Var);
            re reVar4 = reVar;
            hn4 b2 = te.b(((Boolean) hn4Var4.getValue()).booleanValue() ? 1.0f : 0.0f, y(1200, z3), "islandDark", ih1Var, 3072, 20);
            hn4 a2 = ph4.a(D((qb2) w83Var.getValue()), or4.m0(z3 ? 0 : 900, 0, null, 6), "islandTint", ih1Var, 8);
            if (z3) {
                ih1Var.d0(1169960776);
                ih1Var.q(false);
                hn4Var2 = a2;
                hn4Var = hn4Var4;
                b72Var = null;
                reVar2 = reVar4;
                ih1Var3 = ih1Var;
            } else {
                ih1Var.d0(1169994876);
                hn4Var = hn4Var4;
                hn4Var2 = a2;
                reVar2 = reVar4;
                b72 a3 = x07.a(x07.b("aura", ih1Var), 0.0f, 1.0f, or4.D(or4.m0(2400, 0, a, 2), v04.p, 4), "auraBreath", ih1Var, 29112);
                ih1 ih1Var4 = ih1Var;
                ih1Var4.q(false);
                b72Var = a3;
                ih1Var3 = ih1Var4;
            }
            int i6 = i3 & 112;
            boolean z7 = i6 == 32;
            Object P8 = ih1Var3.P();
            if (z7 || P8 == obj) {
                P8 = o35.h(tu0Var.D(s0) / 2.0f, xe4Var.g);
                ih1Var3.m0(P8);
            }
            Object obj2 = (vy3) P8;
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l2 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, c81Var);
            sb0.d.getClass();
            ih1Var3.g0();
            boolean z8 = ih1Var3.S;
            final boolean z9 = z3;
            zf1 zf1Var4 = gl2.g0;
            if (z8) {
                ih1Var3.k(zf1Var4);
            } else {
                ih1Var3.p0();
            }
            eb0 eb0Var5 = c53.t;
            lo4.d(eb0Var5, ih1Var3, c2);
            eb0 eb0Var6 = c53.s;
            lo4.d(eb0Var6, ih1Var3, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var7 = c53.u;
            lo4.d(eb0Var7, ih1Var3, valueOf);
            lo4.c(ih1Var3);
            eb0 eb0Var8 = c53.r;
            lo4.d(eb0Var8, ih1Var3, U2);
            boolean f2 = ih1Var3.f(b2) | (i6 == 32) | ih1Var3.f(b72Var) | ih1Var3.f(hn4Var2) | ih1Var3.h(reVar2);
            Object P9 = ih1Var3.P();
            if (f2 || P9 == obj) {
                hn4Var3 = b2;
                eb0Var = eb0Var8;
                eb0Var2 = eb0Var7;
                hn4 hn4Var6 = hn4Var2;
                xe4Var2 = xe4Var;
                eb0Var3 = eb0Var6;
                re reVar5 = reVar2;
                eb0Var4 = eb0Var5;
                l9Var = new l9((Object) xe4Var2, (Object) b72Var, (Object) reVar5, (Object) hn4Var3, (Object) hn4Var6, (byte) 13);
                ih1Var3.m0(l9Var);
            } else {
                l9Var = P9;
                eb0Var3 = eb0Var6;
                eb0Var = eb0Var8;
                eb0Var2 = eb0Var7;
                hn4Var3 = b2;
                eb0Var4 = eb0Var5;
                xe4Var2 = xe4Var;
            }
            ik4.a(ih1Var3, d7.p(c81Var, (bg1) l9Var));
            if (rg1Var == null || !((Boolean) hn4Var.getValue()).booleanValue()) {
                r10 = 0;
                ih1Var3.d0(-838014314);
            } else {
                ih1Var3.d0(-165580703);
                rg1Var.n(obj2, (qb2) w83Var.getValue(), ih1Var3, Integer.valueOf(i3 & 896));
                r10 = 0;
            }
            ih1Var3.q(r10);
            oe3 oe3Var = new oe3(xe4Var2.b * 0.38f, r10);
            d53 d53Var = d53.a;
            g53 E2 = u42.E(u42.z(d53Var, oe3Var), u, 0.0f, 2);
            boolean f3 = ih1Var3.f(hn4Var3);
            Object P10 = ih1Var3.P();
            if (f3 || P10 == obj) {
                P10 = new dl(hn4Var3, (byte) 7);
                ih1Var3.m0(P10);
            }
            g53 C2 = n63.C(E2, (bg1) P10);
            y80 a4 = w80.a(x92.b, g70.C, ih1Var3, 48);
            int hashCode2 = Long.hashCode(ih1Var3.T);
            to3 l3 = ih1Var3.l();
            g53 U3 = w70.U(ih1Var3, C2);
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(zf1Var4);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var4, ih1Var3, a4);
            lo4.d(eb0Var3, ih1Var3, l3);
            eb0 eb0Var9 = eb0Var2;
            ru3.u(hashCode2, ih1Var3, eb0Var9, ih1Var3);
            eb0 eb0Var10 = eb0Var;
            lo4.d(eb0Var10, ih1Var3, U3);
            String d2 = ho4.d(2131756043, ih1Var3);
            g53 C3 = n63.C(d53Var, new ve3(((Number) hn4Var3.getValue()).floatValue(), z9));
            Object P11 = ih1Var3.P();
            if (P11 == obj) {
                P11 = new zd3((byte) 2);
                ih1Var3.m0(P11);
            }
            eb0 eb0Var11 = eb0Var4;
            eb0 eb0Var12 = eb0Var3;
            nv4.b(d2, va4.b(C3, false, (bg1) P11), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, Z, ih1Var, 0, 12582912, 130044);
            qb2 qb2Var2 = (qb2) w83Var.getValue();
            Object P12 = ih1Var.P();
            if (P12 == obj) {
                P12 = new zd3((byte) 3);
                ih1Var.m0(P12);
            }
            gj0.b(qb2Var2, null, (bg1) P12, null, "islandShown", null, d7.I(1020624712, new rg1() { // from class: he3
                @Override // defpackage.rg1
                public final Object n(Object obj3, Object obj4, Object obj5, Object obj6) {
                    int i7;
                    Object c3;
                    dm3 dm3Var;
                    ff ffVar = (ff) obj3;
                    qb2 qb2Var3 = (qb2) obj4;
                    ih1 ih1Var5 = (ih1) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    ffVar.getClass();
                    qb2Var3.getClass();
                    if ((intValue & 6) == 0) {
                        i7 = ((intValue & 8) == 0 ? ih1Var5.f(ffVar) : ih1Var5.h(ffVar) ? 4 : 2) | intValue;
                    } else {
                        i7 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i7 |= ih1Var5.d(qb2Var3.ordinal()) ? 32 : 16;
                    }
                    if (ih1Var5.U(i7 & 1, (i7 & 147) != 146)) {
                        a25 c4 = ffVar.a.c();
                        boolean g3 = c4.g();
                        g70 g70Var = yb0.a;
                        String str = null;
                        if (g3) {
                            ih1Var5.d0(1666827533);
                            ih1Var5.q(false);
                            c3 = c4.c();
                        } else {
                            ih1Var5.d0(1666573488);
                            boolean f4 = ih1Var5.f(c4);
                            c3 = ih1Var5.P();
                            if (f4 || c3 == g70Var) {
                                xi4 x2 = x92.x();
                                bg1 e2 = x2 != null ? x2.e() : null;
                                xi4 I2 = x92.I(x2);
                                try {
                                    Object c5 = c4.c();
                                    x92.Z(x2, I2, e2);
                                    ih1Var5.m0(c5);
                                    c3 = c5;
                                } catch (Throwable th) {
                                    x92.Z(x2, I2, e2);
                                    throw th;
                                }
                            }
                            ih1Var5.q(false);
                        }
                        d41 d41Var = (d41) c3;
                        ih1Var5.d0(-2063879883);
                        d41 d41Var2 = d41.p;
                        float f5 = d41Var == d41Var2 ? 1.0f : 0.0f;
                        ih1Var5.q(false);
                        Float valueOf2 = Float.valueOf(f5);
                        boolean f6 = ih1Var5.f(c4);
                        Object P13 = ih1Var5.P();
                        if (f6 || P13 == g70Var) {
                            P13 = mj4.b(new em1(c4, (byte) 18));
                            ih1Var5.m0(P13);
                        }
                        d41 d41Var3 = (d41) ((hn4) P13).getValue();
                        ih1Var5.d0(-2063879883);
                        float f7 = d41Var3 == d41Var2 ? 1.0f : 0.0f;
                        ih1Var5.q(false);
                        Float valueOf3 = Float.valueOf(f7);
                        boolean f8 = ih1Var5.f(c4);
                        Object P14 = ih1Var5.P();
                        if (f8 || P14 == g70Var) {
                            P14 = mj4.b(new em1(c4, (byte) 19));
                            ih1Var5.m0(P14);
                        }
                        ((w15) ((hn4) P14).getValue()).getClass();
                        ih1Var5.d0(-1025627613);
                        m35 m02 = or4.m0(700, 0, d21.a, 2);
                        ih1Var5.q(false);
                        y15 c6 = pk4.c(c4, valueOf2, valueOf3, m02, ih1Var5);
                        int ordinal = qb2Var3.ordinal();
                        if (ordinal == 0) {
                            dm3Var = new dm3(null, 2131756042);
                        } else if (ordinal == 1) {
                            dm3Var = new dm3(2131756013, 2131756014);
                        } else if (ordinal == 2) {
                            dm3Var = new dm3(2131756015, 2131756016);
                        } else {
                            if (ordinal != 3) {
                                g24.c();
                                return null;
                            }
                            dm3Var = new dm3(2131756011, 2131756012);
                        }
                        Integer num = (Integer) dm3Var.o;
                        int intValue2 = ((Number) dm3Var.p).intValue();
                        d53 d53Var2 = d53.a;
                        g53 C4 = n63.C(th4.d(d53Var2, 1.0f), new ve3(((Number) c6.v.getValue()).floatValue(), z9));
                        y80 a5 = w80.a(x92.b, g70.C, ih1Var5, 48);
                        int hashCode3 = Long.hashCode(ih1Var5.T);
                        to3 l4 = ih1Var5.l();
                        g53 U4 = w70.U(ih1Var5, C4);
                        sb0.d.getClass();
                        ih1Var5.g0();
                        if (ih1Var5.S) {
                            ih1Var5.k(gl2.g0);
                        } else {
                            ih1Var5.p0();
                        }
                        lo4.d(c53.t, ih1Var5, a5);
                        lo4.d(c53.s, ih1Var5, l4);
                        lo4.d(c53.u, ih1Var5, Integer.valueOf(hashCode3));
                        lo4.c(ih1Var5);
                        lo4.d(c53.r, ih1Var5, U4);
                        if (num == null) {
                            ih1Var5.d0(788053097);
                        } else {
                            ih1Var5.d0(788053098);
                            str = ho4.d(num.intValue(), ih1Var5);
                        }
                        ih1Var5.q(false);
                        if (str == null) {
                            str = "";
                        }
                        iw4 iw4Var = uo.c;
                        qe1 qe1Var = qe1.v;
                        mf4 mf4Var = rf3.d;
                        iw4 a6 = iw4.a(iw4Var, 0L, 0L, qe1Var, null, 0L, mf4Var, 0L, null, 0, 16769019);
                        long j2 = b80.d;
                        nv4.b(str, u42.G(d53Var2, 0.0f, rf3.w0, 0.0f, 0.0f, 13), x92.G(j2, rf3.D(qb2Var3), 0.35f), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, a6, ih1Var5, 48, 0, 130040);
                        nv4.b(ho4.d(intValue2, ih1Var5), u42.G(d53Var2, 0.0f, rf3.b0, 0.0f, 0.0f, 13), b80.b(0.8f, j2), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, iw4.a(uo.f, 0L, 0L, null, null, 0L, mf4Var, 0L, null, 0, 16769023), ih1Var5, 432, 0, 130040);
                        ih1Var5.q(true);
                    } else {
                        ih1Var5.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 1597824, 42);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            g53 G2 = u42.G(or4.K(c81Var), 0.0f, 0.0f, 0.0f, s, 7);
            i33 c3 = wz.c(g70.w, false);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l4 = ih1Var2.l();
            g53 U4 = w70.U(ih1Var2, G2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(zf1Var4);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var11, ih1Var2, c3);
            lo4.d(eb0Var12, ih1Var2, l4);
            ru3.u(hashCode3, ih1Var2, eb0Var9, ih1Var2);
            lo4.d(eb0Var10, ih1Var2, U4);
            b33.f(((Boolean) hn4Var5.getValue()).booleanValue(), null, false, d7.I(-112403734, new ie3(z9, z2, si1Var, zf1Var, zf1Var3, zf1Var2), ih1Var2), ih1Var2, 3072, 6);
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1(xe4Var, rg1Var, si1Var, z2, zf1Var, zf1Var2, ve4Var, zf1Var3, i2) { // from class: je3
                public final /* synthetic */ xe4 p;
                public final /* synthetic */ rg1 q;
                public final /* synthetic */ si1 r;
                public final /* synthetic */ boolean s;
                public final /* synthetic */ zf1 t;
                public final /* synthetic */ zf1 u;
                public final /* synthetic */ ve4 v;
                public final /* synthetic */ zf1 w;

                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int Z2 = e44.Z(16777217);
                    rf3.l(ym4.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, (ih1) obj3, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void m(List list, String str, bg1 bg1Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i2) {
        ih1Var.e0(1164573492);
        int i3 = i2 | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(str) ? 32 : 16) | (ih1Var.h(bg1Var) ? 256 : 128) | (ih1Var.f(si1Var) ? 2048 : 1024) | (ih1Var.f(g53Var) ? 16384 : 8192);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i3 >> 9;
            d(si1Var, g53Var, d7.I(-381234845, new hk1(list, str, bg1Var, (byte) 7), ih1Var), ih1Var, (i4 & 14) | 384 | (i4 & 112), 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new nl(list, str, bg1Var, si1Var, g53Var, i2, (byte) 10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if (r7 == defpackage.yb0.a) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(java.lang.String r16, defpackage.ym4 r17, defpackage.g53 r18, defpackage.ih1 r19, int r20) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf3.n(java.lang.String, ym4, g53, ih1, int):void");
    }

    public static final void o(ym4 ym4Var, xe4 xe4Var, si1 si1Var, rh0 rh0Var, zf1 zf1Var, ih1 ih1Var, int i2) {
        Object ch0Var;
        long j2;
        c81 c81Var;
        Object obj;
        String str;
        String str2;
        ym4 ym4Var2 = ym4Var;
        ih1 ih1Var2 = ih1Var;
        float f2 = xe4Var.a;
        ih1Var2.e0(-930388522);
        int i3 = i2 | (ih1Var2.f(ym4Var2) ? 4 : 2) | (ih1Var2.f(xe4Var) ? 32 : 16) | (ih1Var2.f(si1Var) ? 256 : 128) | (ih1Var2.f(rh0Var) ? 2048 : 1024) | (ih1Var2.h(zf1Var) ? 16384 : 8192);
        if (ih1Var2.U(i3 & 1, (i3 & 9363) != 9362)) {
            Context context = (Context) ih1Var2.j(e7.b);
            tu0 tu0Var = (tu0) ih1Var2.j(qc0.h);
            String d2 = ho4.d(2131756020, ih1Var2);
            String d3 = ho4.d(2131756036, ih1Var2);
            String d4 = ho4.d(2131755992, ih1Var2);
            boolean f3 = ih1Var2.f(context);
            Object P2 = ih1Var2.P();
            Object obj2 = yb0.a;
            if (f3 || P2 == obj2) {
                Typeface a2 = c24.a(context, 2131230721);
                if (a2 == null) {
                    a2 = Typeface.DEFAULT_BOLD;
                    a2.getClass();
                }
                P2 = new mj1(a2, 0.02f);
                ih1Var2.m0(P2);
            }
            mj1 mj1Var = (mj1) P2;
            float f4 = xe4Var.b;
            boolean f5 = ih1Var2.f(d2) | ih1Var2.f(mj1Var) | ih1Var2.c(f2) | ih1Var2.f(tu0Var);
            Object P3 = ih1Var2.P();
            if (f5 || P3 == obj2) {
                Typeface typeface = mj1Var.a;
                float f6 = 0.8f * f2;
                float f7 = f2 * 0.24f;
                Paint paint = new Paint();
                paint.setTypeface(typeface);
                paint.setTextSize(f7);
                while (f7 > 1.0f && paint.measureText(d2) > f6) {
                    f7 *= 0.95f;
                    paint.setTextSize(f7);
                }
                P3 = new lw4(tu0Var.B0(f7));
                ih1Var2.m0(P3);
            }
            long j3 = ((lw4) P3).a;
            boolean z2 = ym4Var2.a;
            c81 c81Var2 = th4.c;
            int i4 = i3 & 14;
            boolean f8 = ih1Var2.f(d2) | ih1Var2.f(d3) | ih1Var2.f(d4) | (i4 == 4) | ih1Var2.g(z2) | ((i3 & 57344) == 16384);
            Object P4 = ih1Var2.P();
            if (f8 || P4 == obj2) {
                j2 = j3;
                c81Var = c81Var2;
                obj = obj2;
                ch0Var = new ch0(d2, d3, d4, ym4Var, z2, zf1Var);
                str = d3;
                str2 = d2;
                ym4Var2 = ym4Var;
                ih1Var2.m0(ch0Var);
            } else {
                ch0Var = P4;
                j2 = j3;
                str2 = d2;
                str = d3;
                c81Var = c81Var2;
                ym4Var2 = ym4Var;
                obj = obj2;
            }
            g53 b2 = va4.b(c81Var, true, (bg1) ch0Var);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, b2);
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
            lo4.d(c53.r, ih1Var2, U2);
            oe3 oe3Var = new oe3(0.42f * f4, (byte) 0);
            d53 d53Var = d53.a;
            g53 z3 = u42.z(d53Var, oe3Var);
            boolean z4 = i4 == 4;
            Object P5 = ih1Var2.P();
            if (z4 || P5 == obj) {
                P5 = new be3(ym4Var2, (byte) 3);
                ih1Var2.m0(P5);
            }
            g53 C2 = n63.C(z3, (bg1) P5);
            int i5 = i3 << 3;
            jz6.a(str2, mj1Var, j2, si1Var, C2, 0.0f, null, rh0Var, ih1Var2, (i5 & 7168) | ((i3 << 12) & 29360128), 96);
            ih1Var2 = ih1Var2;
            n(str, ym4Var2, u42.z(d53Var, new oe3(f4 * 0.51f, (byte) 1)), ih1Var2, i5 & 112);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new nl(ym4Var2, xe4Var, si1Var, rh0Var, zf1Var, i2);
        }
    }

    public static final void p(final yf3 yf3Var, final zf1 zf1Var, final g53 g53Var, final List list, final String str, final bg1 bg1Var, final List list2, final ef4 ef4Var, final bg1 bg1Var2, final zf1 zf1Var2, final boolean z2, final zf1 zf1Var3, final zf1 zf1Var4, final bg1 bg1Var3, final pg1 pg1Var, final zf1 zf1Var5, final zf1 zf1Var6, String str2, rh0 rh0Var, boolean z3, final sg1 sg1Var, final rg1 rg1Var, final rg1 rg1Var2, final pg1 pg1Var2, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        final String str4;
        final rh0 rh0Var2;
        final boolean z4;
        boolean z5;
        rh0 rh0Var3;
        boolean z6;
        ve4 ve4Var;
        ym4 ym4Var;
        yf3Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(1003502140);
        if ((i2 & 6) == 0) {
            i4 = (ih1Var.d(yf3Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var.h(zf1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? ih1Var.f(list) : ih1Var.h(list) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            str3 = str;
            i4 |= ih1Var.f(str3) ? 16384 : 8192;
        } else {
            str3 = str;
        }
        if ((i2 & 196608) == 0) {
            i4 |= ih1Var.h(bg1Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= (i2 & 2097152) == 0 ? ih1Var.f(list2) : ih1Var.h(list2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= ih1Var.f(ef4Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= ih1Var.h(bg1Var2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= ih1Var.h(zf1Var2) ? 536870912 : 268435456;
        }
        int i6 = (ih1Var.g(z2) ? (char) 4 : (char) 2) | (ih1Var.h(zf1Var3) ? ' ' : (char) 16) | (ih1Var.h(zf1Var4) ? 256 : 128) | (ih1Var.h(bg1Var3) ? 2048 : 1024) | (ih1Var.h(pg1Var) ? (char) 16384 : (char) 8192) | (ih1Var.h(zf1Var5) ? (char) 0 : (char) 0) | (ih1Var.h(zf1Var6) ? (char) 0 : (char) 0) | 843055104;
        if ((i3 & 6) == 0) {
            i5 = i3 | (ih1Var.h(sg1Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ih1Var.h(rg1Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ih1Var.h(rg1Var2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= (i3 & 4096) == 0 ? ih1Var.f(pg1Var2) : ih1Var.h(pg1Var2) ? 2048 : 1024;
        }
        if (ih1Var.U(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            ih1Var.Z();
            int i7 = i2 & 1;
            Object obj = yb0.a;
            if (i7 == 0 || ih1Var.B()) {
                boolean b2 = ly4.b(ih1Var);
                boolean g2 = ih1Var.g(b2);
                Object P2 = ih1Var.P();
                if (g2 || P2 == obj) {
                    P2 = new SimpleDateFormat(b2 ? "H:mm" : "h:mm", Locale.getDefault()).format(new Date());
                    ih1Var.m0(P2);
                }
                String str5 = (String) P2;
                str5.getClass();
                lq0 lq0Var = vw0.a;
                str4 = str5;
                z5 = Build.VERSION.SDK_INT >= 31;
                rh0Var3 = lq0Var;
            } else {
                ih1Var.X();
                str4 = str2;
                rh0Var3 = rh0Var;
                z5 = z3;
            }
            ih1Var.r();
            final boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            boolean g3 = ih1Var.g(booleanValue);
            Object P3 = ih1Var.P();
            if (g3 || P3 == obj) {
                P3 = new ym4(booleanValue);
                ih1Var.m0(P3);
            }
            ym4 ym4Var2 = (ym4) P3;
            ww3 ww3Var = e7.f;
            View view = (View) ih1Var.j(ww3Var);
            boolean f2 = ih1Var.f(view);
            final rh0 rh0Var4 = rh0Var3;
            Object P4 = ih1Var.P();
            if (f2 || P4 == obj) {
                Context context = view.getContext();
                context.getClass();
                z6 = z5;
                P4 = new ve4(view, u42.y(context));
                ih1Var.m0(P4);
            } else {
                z6 = z5;
            }
            ve4 ve4Var2 = (ve4) P4;
            final tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            final Resources resources = (Resources) ih1Var.j(e7.c);
            final View view2 = (View) ih1Var.j(ww3Var);
            final jk2 c2 = e26.c(null, ih1Var, 0, 1);
            final w83 F2 = ux5.F(zf1Var, ih1Var);
            Object[] objArr = new Object[0];
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = new zw1((byte) 24);
                ih1Var.m0(P5);
            }
            qm3 qm3Var = (qm3) ux5.C(objArr, (zf1) P5, ih1Var, 48);
            w83 F3 = ux5.F(bg1Var3, ih1Var);
            boolean f3 = ih1Var.f(ym4Var2) | ih1Var.f(ve4Var2);
            Object P6 = ih1Var.P();
            if (f3 || P6 == obj) {
                ve4Var = ve4Var2;
                ym4Var = ym4Var2;
                P6 = new ai1(ym4Var, new zk(qm3Var, (byte) 1), new hl(qm3Var, (byte) 4), new by1(F3, (byte) 16), ve4Var);
                ih1Var.m0(P6);
            } else {
                ve4Var = ve4Var2;
                ym4Var = ym4Var2;
            }
            final ai1 ai1Var = (ai1) P6;
            Object P7 = ih1Var.P();
            if (P7 == obj) {
                P7 = ux5.x(null);
                ih1Var.m0(P7);
            }
            final w83 w83Var = (w83) P7;
            final ym4 ym4Var3 = ym4Var;
            final ve4 ve4Var3 = ve4Var;
            final String str6 = str3;
            final boolean z7 = z6;
            ux5.a(kp0.V(g53Var.f(th4.c), "onboarding"), null, d7.I(532248722, new qg1() { // from class: ce3
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r8v20 */
                /* JADX WARN: Type inference failed for: r8v9 */
                @Override // defpackage.qg1
                public final Object e(Object obj2, Object obj3, Object obj4) {
                    long j2;
                    DisplayCutout displayCutout;
                    Rect boundingRectTop;
                    rh0 rh0Var5;
                    Object obj5;
                    ef4 ef4Var2;
                    ym4 ym4Var4;
                    boolean z8;
                    w83 w83Var2;
                    ym4 ym4Var5;
                    xe4 xe4Var;
                    final ve4 ve4Var4;
                    rh0 rh0Var6;
                    ?? r8;
                    ih1 ih1Var2;
                    final ym4 ym4Var6;
                    final xe4 xe4Var2;
                    boolean z9;
                    e00 e00Var = (e00) obj2;
                    ih1 ih1Var3 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var3.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var3.U(intValue & 1, (intValue & 19) != 18)) {
                        long j3 = e00Var.b;
                        int h2 = od0.h(j3);
                        int g4 = od0.g(j3);
                        View view3 = view2;
                        boolean f4 = ih1Var3.f(view3) | ih1Var3.d(h2);
                        Object P8 = ih1Var3.P();
                        Object obj6 = yb0.a;
                        if (f4 || P8 == obj6) {
                            WindowInsets rootWindowInsets = view3.getRootWindowInsets();
                            if (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || (boundingRectTop = displayCutout.getBoundingRectTop()) == null) {
                                j2 = 4294967295L;
                                P8 = null;
                            } else if (boundingRectTop.isEmpty()) {
                                P8 = null;
                                j2 = 4294967295L;
                            } else {
                                j2 = 4294967295L;
                                P8 = new qc3((Float.floatToRawIntBits(boundingRectTop.exactCenterY()) & 4294967295L) | (Float.floatToRawIntBits(boundingRectTop.exactCenterX()) << 32));
                            }
                            ih1Var3.m0(P8);
                        } else {
                            j2 = 4294967295L;
                        }
                        qc3 qc3Var = (qc3) P8;
                        boolean d2 = ih1Var3.d(h2) | ih1Var3.d(g4) | ih1Var3.f(qc3Var);
                        Object P9 = ih1Var3.P();
                        if (d2 || P9 == obj6) {
                            P9 = new xe4(h2, g4, qc3Var);
                            ih1Var3.m0(P9);
                        }
                        xe4 xe4Var3 = (xe4) P9;
                        boolean d3 = ih1Var3.d(h2) | ih1Var3.d(g4);
                        rh0 rh0Var7 = rh0Var4;
                        boolean f5 = d3 | ih1Var3.f(rh0Var7);
                        boolean z10 = z7;
                        boolean g5 = f5 | ih1Var3.g(z10);
                        Object P10 = ih1Var3.P();
                        if (g5 || P10 == obj6) {
                            if (h2 <= 0 || g4 <= 0) {
                                rh0Var5 = rh0Var7;
                                P10 = null;
                            } else {
                                Object if4Var = new if4(resources, (h2 << 32) | (g4 & j2), tu0Var.b(), rh0Var7, z10, pg1Var2);
                                rh0Var5 = rh0Var7;
                                P10 = if4Var;
                            }
                            ih1Var3.m0(P10);
                        } else {
                            rh0Var5 = rh0Var7;
                        }
                        if4 if4Var2 = (if4) P10;
                        Object P11 = ih1Var3.P();
                        if (P11 == obj6) {
                            P11 = ux5.x(null);
                            ih1Var3.m0(P11);
                        }
                        final w83 w83Var3 = (w83) P11;
                        final List list3 = list2;
                        Iterator it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj5 = null;
                                break;
                            }
                            obj5 = it.next();
                            ef4 ef4Var3 = (ef4) obj5;
                            if ((ef4Var3 instanceof df4) && ((df4) ef4Var3).a == null) {
                                break;
                            }
                        }
                        ef4 ef4Var4 = (ef4) obj5;
                        boolean f6 = ih1Var3.f(ef4Var4) | ih1Var3.h(if4Var2);
                        Object P12 = ih1Var3.P();
                        if (f6 || P12 == obj6) {
                            P12 = new o9(ef4Var4, if4Var2, w83Var3, null, (byte) 12);
                            ih1Var3.m0(P12);
                        }
                        kp0.o(if4Var2, ef4Var4, (pg1) P12, ih1Var3);
                        boolean h3 = ih1Var3.h(if4Var2);
                        ef4 ef4Var5 = ef4Var;
                        boolean f7 = h3 | ih1Var3.f(ef4Var5);
                        ym4 ym4Var7 = ym4Var3;
                        boolean f8 = f7 | ih1Var3.f(ym4Var7);
                        boolean z11 = booleanValue;
                        boolean g6 = f8 | ih1Var3.g(z11);
                        Object P13 = ih1Var3.P();
                        w83 w83Var4 = w83Var;
                        if (g6 || P13 == obj6) {
                            P13 = new ff3(if4Var2, ef4Var5, ym4Var7, z11, w83Var4, null);
                            ef4Var2 = ef4Var5;
                            ym4Var4 = ym4Var7;
                            z8 = z11;
                            w83Var2 = w83Var4;
                            ih1Var3.m0(P13);
                        } else {
                            ym4Var4 = ym4Var7;
                            ef4Var2 = ef4Var5;
                            w83Var2 = w83Var4;
                            z8 = z11;
                        }
                        kp0.o(if4Var2, ef4Var2, (pg1) P13, ih1Var3);
                        final yf3 yf3Var2 = yf3Var;
                        boolean d4 = ih1Var3.d(yf3Var2.ordinal()) | ih1Var3.f(ym4Var4) | ih1Var3.h(xe4Var3);
                        ve4 ve4Var5 = ve4Var3;
                        boolean h4 = d4 | ih1Var3.h(ve4Var5);
                        final w83 w83Var5 = F2;
                        boolean f9 = h4 | ih1Var3.f(w83Var5);
                        Object P14 = ih1Var3.P();
                        if (f9 || P14 == obj6) {
                            ym4 ym4Var8 = ym4Var4;
                            P14 = new y7(yf3Var2, ym4Var8, xe4Var3, ve4Var5, w83Var5, null, (byte) 5);
                            ym4Var5 = ym4Var8;
                            xe4Var = xe4Var3;
                            ve4Var4 = ve4Var5;
                            ih1Var3.m0(P14);
                        } else {
                            ym4Var5 = ym4Var4;
                            xe4Var = xe4Var3;
                            ve4Var4 = ve4Var5;
                        }
                        kp0.o(yf3Var2, ym4Var5, (pg1) P14, ih1Var3);
                        yf3 yf3Var3 = yf3.s;
                        boolean z12 = yf3Var2.compareTo(yf3Var3) >= 0 && !z8;
                        Boolean valueOf = Boolean.valueOf(z12);
                        boolean g7 = ih1Var3.g(z12) | ih1Var3.f(ym4Var5);
                        Object P15 = ih1Var3.P();
                        if (g7 || P15 == obj6) {
                            rh0Var6 = rh0Var5;
                            P15 = new ze3(z12, ym4Var5, null);
                            ih1Var3.m0(P15);
                        } else {
                            rh0Var6 = rh0Var5;
                        }
                        kp0.o(valueOf, ym4Var5, (pg1) P15, ih1Var3);
                        si1 si1Var = (f95) w83Var2.getValue();
                        if (si1Var == null) {
                            si1Var = rf3.c;
                        }
                        si1 si1Var2 = si1Var;
                        boolean f10 = ih1Var3.f(si1Var2) | ih1Var3.h(xe4Var) | ih1Var3.f(ym4Var5);
                        Object P16 = ih1Var3.P();
                        if (f10 || P16 == obj6) {
                            P16 = new cy2(si1Var2, xe4Var, ym4Var5, (byte) 2);
                            ih1Var3.m0(P16);
                        }
                        final jk2 jk2Var = c2;
                        jk2Var.c = (bg1) P16;
                        Object P17 = ih1Var3.P();
                        if (P17 == obj6) {
                            P17 = new x42();
                            ih1Var3.m0(P17);
                        }
                        final x42 x42Var = (x42) P17;
                        c81 c81Var = th4.c;
                        final ef4 ef4Var6 = ef4Var2;
                        g53 p2 = b33.p(e26.b(c81Var, jk2Var), rf3.b, e44.c);
                        hy hyVar = g70.p;
                        i33 c3 = wz.c(hyVar, false);
                        int hashCode = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U2 = w70.U(ih1Var3, p2);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        boolean z13 = ih1Var3.S;
                        sf2 sf2Var = gl2.g0;
                        if (z13) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        eb0 eb0Var = c53.t;
                        lo4.d(eb0Var, ih1Var3, c3);
                        eb0 eb0Var2 = c53.s;
                        lo4.d(eb0Var2, ih1Var3, l2);
                        Integer valueOf2 = Integer.valueOf(hashCode);
                        eb0 eb0Var3 = c53.u;
                        lo4.d(eb0Var3, ih1Var3, valueOf2);
                        lo4.c(ih1Var3);
                        eb0 eb0Var4 = c53.r;
                        lo4.d(eb0Var4, ih1Var3, U2);
                        g53 C2 = n63.C(c81Var, new be3(ym4Var5, (byte) 0));
                        i33 c4 = wz.c(hyVar, false);
                        boolean z14 = z8;
                        int hashCode2 = Long.hashCode(ih1Var3.T);
                        to3 l3 = ih1Var3.l();
                        g53 U3 = w70.U(ih1Var3, C2);
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var, ih1Var3, c4);
                        lo4.d(eb0Var2, ih1Var3, l3);
                        ru3.u(hashCode2, ih1Var3, eb0Var3, ih1Var3);
                        lo4.d(eb0Var4, ih1Var3, U3);
                        bf4.b(ym4Var5, xe4Var, c81Var, ih1Var3, 384);
                        ym4 ym4Var9 = ym4Var5;
                        wm4.b(ym4Var9, xe4Var, si1Var2, c81Var, ih1Var3, 3072);
                        xe4 xe4Var4 = xe4Var;
                        ih1Var3.q(true);
                        yf3 yf3Var4 = yf3.r;
                        rf3.r(yf3Var2.compareTo(yf3Var4) >= 0, z14, ih1Var3, 0);
                        boolean f11 = ih1Var3.f(ym4Var9) | ih1Var3.h(x42Var);
                        Object P18 = ih1Var3.P();
                        if (f11 || P18 == obj6) {
                            P18 = new ow1(ym4Var9, x42Var, (byte) 22);
                            ih1Var3.m0(P18);
                        }
                        ik4.a(ih1Var3, d7.p(c81Var, (bg1) P18));
                        yf3 yf3Var5 = yf3.t;
                        hn4 b3 = te.b(yf3Var2 == yf3Var5 ? 0.62f : 0.0f, rf3.y(1200, z14), "gestureDark", ih1Var3, 3072, 20);
                        boolean f12 = ih1Var3.f(b3);
                        Object P19 = ih1Var3.P();
                        if (f12 || P19 == obj6) {
                            P19 = new dl(b3, (byte) 6);
                            ih1Var3.m0(P19);
                        }
                        ik4.a(ih1Var3, d7.p(c81Var, (bg1) P19));
                        ih1Var3.q(true);
                        boolean f13 = ih1Var3.f(w83Var5);
                        Object P20 = ih1Var3.P();
                        if (f13 || P20 == obj6) {
                            P20 = new by1(w83Var5, (byte) 14);
                            ih1Var3.m0(P20);
                        }
                        final bg1 bg1Var4 = bg1Var2;
                        final ai1 ai1Var2 = ai1Var;
                        rf3.u(yf3Var2, ym4Var9, xe4Var4, list3, ef4Var6, bg1Var4, ai1Var2, ve4Var4, (zf1) P20, ih1Var3, 18874368);
                        ih1 ih1Var4 = ih1Var3;
                        if (yf3Var2.compareTo(yf3.q) <= 0) {
                            ih1Var4.d0(390057269);
                            boolean f14 = ih1Var4.f(w83Var5);
                            Object P21 = ih1Var4.P();
                            if (f14 || P21 == obj6) {
                                P21 = new by1(w83Var5, (byte) 15);
                                ih1Var4.m0(P21);
                            }
                            rf3.o(ym4Var9, xe4Var4, si1Var2, rh0Var6, (zf1) P21, ih1Var4, 0);
                            ih1Var2 = ih1Var4;
                            r8 = 0;
                        } else {
                            r8 = 0;
                            ih1Var4.d0(-793062160);
                            ih1Var2 = ih1Var4;
                        }
                        ih1Var2.q(r8);
                        if (yf3Var2 == yf3Var4 || yf3Var2 == yf3Var3) {
                            ih1Var2.d0(390061885);
                            rf3.g(str4, ym4Var9, xe4Var4, si1Var2, ih1Var2, 0);
                            ym4Var6 = ym4Var9;
                            xe4Var2 = xe4Var4;
                            ih1Var2.q(r8);
                        } else {
                            ih1Var2.d0(-792942128);
                            ih1Var2.q(r8);
                            ym4Var6 = ym4Var9;
                            xe4Var2 = xe4Var4;
                        }
                        if (yf3Var2 != yf3Var5 || ((Number) ai1Var2.b.a()).intValue() >= 1) {
                            ih1Var2.d0(-792866736);
                        } else {
                            ih1Var2.d0(390065247);
                            rf3.i(r8, ih1Var2, z14);
                        }
                        ih1Var2.q(r8);
                        sg1 sg1Var2 = sg1Var;
                        if (sg1Var2 == null || yf3Var2 != yf3Var5) {
                            ih1Var2.d0(-792366768);
                            ih1Var2.q(false);
                        } else {
                            ih1Var2.d0(-792692547);
                            boolean f15 = ih1Var2.f(ym4Var6);
                            Object P22 = ih1Var2.P();
                            if (f15 || P22 == obj6) {
                                final byte b4 = 0;
                                P22 = mj4.b(new zf1() { // from class: ee3
                                    @Override // defpackage.zf1
                                    public final Object a() {
                                        byte b5 = b4;
                                        ym4 ym4Var10 = ym4Var6;
                                        switch (b5) {
                                            case u42.s /* 0 */:
                                                return Boolean.valueOf(ym4Var10.a() > 0.0f);
                                            default:
                                                return Float.valueOf(ym4Var10.a());
                                        }
                                    }
                                });
                                ih1Var2.m0(P22);
                            }
                            hn4 hn4Var = (hn4) P22;
                            Object P23 = ih1Var2.P();
                            if (P23 == obj6) {
                                P23 = kp0.y(ih1Var2);
                                ih1Var2.m0(P23);
                            }
                            ai0 ai0Var = (ai0) P23;
                            if (((Boolean) hn4Var.getValue()).booleanValue()) {
                                ih1Var2.d0(-792535253);
                                boolean f16 = ih1Var2.f(ym4Var6);
                                Object P24 = ih1Var2.P();
                                if (f16 || P24 == obj6) {
                                    final byte b5 = 1;
                                    P24 = new zf1() { // from class: ee3
                                        @Override // defpackage.zf1
                                        public final Object a() {
                                            byte b52 = b5;
                                            ym4 ym4Var10 = ym4Var6;
                                            switch (b52) {
                                                case u42.s /* 0 */:
                                                    return Boolean.valueOf(ym4Var10.a() > 0.0f);
                                                default:
                                                    return Float.valueOf(ym4Var10.a());
                                            }
                                        }
                                    };
                                    ih1Var2.m0(P24);
                                }
                                Object obj7 = (zf1) P24;
                                boolean h5 = ih1Var2.h(ai1Var2) | ih1Var2.f(ym4Var6) | ih1Var2.h(ai0Var);
                                Object P25 = ih1Var2.P();
                                if (h5 || P25 == obj6) {
                                    z9 = false;
                                    P25 = new fe3(ai1Var2, ym4Var6, ai0Var, (byte) 0);
                                    ih1Var2.m0(P25);
                                } else {
                                    z9 = false;
                                }
                                sg1Var2.l(jk2Var, obj7, (zf1) P25, ih1Var2, Integer.valueOf(z9 ? 1 : 0));
                                ih1Var2.q(z9);
                            } else {
                                z9 = false;
                                ih1Var2.d0(-792376688);
                                ih1Var2.q(false);
                            }
                            ih1Var2.q(z9);
                        }
                        yw3 a2 = vd0.a.a(new b80(b80.d));
                        final List list4 = list;
                        final String str7 = str6;
                        final bg1 bg1Var5 = bg1Var;
                        final zf1 zf1Var7 = zf1Var2;
                        final bg1 bg1Var6 = bg1Var3;
                        final zf1 zf1Var8 = zf1Var5;
                        final zf1 zf1Var9 = zf1Var6;
                        final rg1 rg1Var3 = rg1Var;
                        final boolean z15 = z2;
                        final zf1 zf1Var10 = zf1Var3;
                        final zf1 zf1Var11 = zf1Var4;
                        final rg1 rg1Var4 = rg1Var2;
                        final pg1 pg1Var3 = pg1Var;
                        final ym4 ym4Var10 = ym4Var6;
                        b33.a(a2, d7.I(-1267913390, new pg1() { // from class: ge3
                            @Override // defpackage.pg1
                            public final Object f(Object obj8, Object obj9) {
                                xe4 xe4Var5;
                                w83 w83Var6;
                                Object obj10;
                                boolean z16;
                                ih1 ih1Var5 = (ih1) obj8;
                                int intValue2 = ((Integer) obj9).intValue();
                                if (ih1Var5.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                    z8 z8Var = (z8) w83Var3.getValue();
                                    ve4 ve4Var6 = ve4Var4;
                                    boolean h6 = ih1Var5.h(ve4Var6);
                                    Object obj11 = bg1Var5;
                                    boolean f17 = h6 | ih1Var5.f(obj11);
                                    Object P26 = ih1Var5.P();
                                    Object obj12 = yb0.a;
                                    if (f17 || P26 == obj12) {
                                        P26 = new ow1(ve4Var6, obj11, (byte) 23);
                                        ih1Var5.m0(P26);
                                    }
                                    bg1 bg1Var7 = (bg1) P26;
                                    ym4 ym4Var11 = ym4Var10;
                                    boolean f18 = ih1Var5.f(ym4Var11);
                                    ef4 ef4Var7 = ef4Var6;
                                    boolean f19 = f18 | ih1Var5.f(ef4Var7);
                                    List list5 = list3;
                                    boolean h7 = f19 | ih1Var5.h(list5) | ih1Var5.h(ve4Var6);
                                    Object obj13 = bg1Var4;
                                    boolean f20 = h7 | ih1Var5.f(obj13);
                                    Object P27 = ih1Var5.P();
                                    if (f20 || P27 == obj12) {
                                        Object l9Var = new l9((Object) ym4Var11, (Object) ef4Var7, (Object) list5, (Object) ve4Var6, obj13, (byte) 12);
                                        ih1Var5.m0(l9Var);
                                        P27 = l9Var;
                                    }
                                    bg1 bg1Var8 = (bg1) P27;
                                    boolean h8 = ih1Var5.h(ve4Var6);
                                    Object obj14 = zf1Var7;
                                    boolean f21 = h8 | ih1Var5.f(obj14);
                                    Object P28 = ih1Var5.P();
                                    if (f21 || P28 == obj12) {
                                        P28 = new ti1(ve4Var6, obj14, (byte) 25);
                                        ih1Var5.m0(P28);
                                    }
                                    zf1 zf1Var12 = (zf1) P28;
                                    w83 w83Var7 = w83Var5;
                                    boolean f22 = ih1Var5.f(w83Var7);
                                    Object P29 = ih1Var5.P();
                                    if (f22 || P29 == obj12) {
                                        P29 = new by1(w83Var7, (byte) 17);
                                        ih1Var5.m0(P29);
                                    }
                                    yf3 yf3Var6 = yf3.this;
                                    jk2 jk2Var2 = jk2Var;
                                    rf3.b(yf3Var6, ym4Var11, jk2Var2, list4, str7, bg1Var7, list5, ef4Var7, bg1Var8, z8Var, zf1Var12, bg1Var6, ai1Var2, zf1Var8, zf1Var9, ve4Var6, (zf1) P29, ih1Var5, 0);
                                    ih1 ih1Var6 = ih1Var5;
                                    yf3 yf3Var7 = yf3.s;
                                    xe4 xe4Var6 = xe4Var2;
                                    if (yf3Var6 == yf3Var7) {
                                        ih1Var6.d0(1830773197);
                                        w83Var6 = w83Var7;
                                        boolean f23 = ih1Var6.f(w83Var6);
                                        Object P30 = ih1Var6.P();
                                        obj10 = obj12;
                                        if (f23 || P30 == obj10) {
                                            P30 = new by1(w83Var6, (byte) 18);
                                            ih1Var6.m0(P30);
                                        }
                                        xe4Var5 = xe4Var6;
                                        rf3.l(ym4Var11, xe4Var5, rg1Var3, jk2Var2, z15, zf1Var10, zf1Var11, ve4Var6, (zf1) P30, ih1Var6, 16777216);
                                        jk2Var2 = jk2Var2;
                                        ih1Var6 = ih1Var6;
                                        z16 = false;
                                        ih1Var6.q(false);
                                    } else {
                                        xe4Var5 = xe4Var6;
                                        w83Var6 = w83Var7;
                                        obj10 = obj12;
                                        z16 = false;
                                        ih1Var6.d0(1830899088);
                                        ih1Var6.q(false);
                                    }
                                    if (yf3Var6 == yf3.u) {
                                        ih1Var6.d0(1305988946);
                                        boolean f24 = ih1Var6.f(w83Var6);
                                        Object P31 = ih1Var6.P();
                                        if (f24 || P31 == obj10) {
                                            P31 = new by1(w83Var6, (byte) 19);
                                            ih1Var6.m0(P31);
                                        }
                                        ih1 ih1Var7 = ih1Var6;
                                        rf3.t(ym4Var11, xe4Var5, jk2Var2, rg1Var4, ve4Var6, (zf1) P31, ih1Var7, 32768);
                                        ih1Var6 = ih1Var7;
                                    } else {
                                        ih1Var6.d0(1831013168);
                                    }
                                    ih1Var6.q(z16);
                                    yf3 yf3Var8 = yf3.w;
                                    yf3 yf3Var9 = yf3.x;
                                    if (yf3Var6 == yf3Var8 || yf3Var6 == yf3Var9) {
                                        ih1Var6.d0(1831200346);
                                        boolean z17 = yf3Var6 == yf3Var9 ? true : z16;
                                        boolean f25 = ih1Var6.f(w83Var6);
                                        Object P32 = ih1Var6.P();
                                        if (f25 || P32 == obj10) {
                                            P32 = new by1(w83Var6, (byte) 20);
                                            ih1Var6.m0(P32);
                                        }
                                        rf3.k(ym4Var11, ve4Var6, x42Var, z17, pg1Var3, (zf1) P32, ih1Var6, 64);
                                        ih1Var6.q(z16);
                                    } else {
                                        ih1Var6.d0(1831313744);
                                        ih1Var6.q(z16);
                                    }
                                } else {
                                    ih1Var5.X();
                                }
                                return t45.a;
                            }
                        }, ih1Var2), ih1Var2, 56);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
            rh0Var2 = rh0Var4;
            z4 = z7;
        } else {
            ih1Var.X();
            str4 = str2;
            rh0Var2 = rh0Var;
            z4 = z3;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: de3
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z2 = e44.Z(i2 | 1);
                    int Z3 = e44.Z(i3);
                    rf3.p(yf3.this, zf1Var, g53Var, list, str, bg1Var, list2, ef4Var, bg1Var2, zf1Var2, z2, zf1Var3, zf1Var4, bg1Var3, pg1Var, zf1Var5, zf1Var6, str4, rh0Var2, z4, sg1Var, rg1Var, rg1Var2, pg1Var2, (ih1) obj2, Z2, Z3);
                    return t45.a;
                }
            };
        }
    }

    public static final void q(int i2, zf1 zf1Var, ih1 ih1Var, String str, boolean z2) {
        boolean z3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(2040603244);
        int i3 = i2 | (ih1Var.f(str) ? 4 : 2) | (ih1Var2.h(zf1Var) ? 32 : 16) | 384;
        if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
            Object P2 = ih1Var2.P();
            if (P2 == yb0.a) {
                P2 = ru3.e(ih1Var2);
            }
            u73 u73Var = (u73) P2;
            w83 a2 = az5.a(u73Var, ih1Var2);
            d53 d53Var = d53.a;
            g53 d2 = th4.d(d53Var, 1.0f);
            float f2 = A;
            g53 e2 = th4.e(d2, f2);
            hy hyVar = g70.t;
            i33 c2 = wz.c(hyVar, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, e2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z4 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z4) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, c2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U2);
            ih1Var2.d0(1627183787);
            g53 o2 = e44.o(th4.n(th4.g(d53Var, f2, 0.0f, 2), B, 0.0f, 2), u73Var, false, new t34(0), zf1Var, 12);
            i33 c3 = wz.c(hyVar, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, o2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c3);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U3);
            nv4.b(str, x92.i(d53Var, ((Boolean) a2.getValue()).booleanValue() ? 0.3f : 1.0f), b80.b(0.85f, b80.d), 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.f, 0L, 0L, null, null, 0L, d, 0L, null, 0, 16769023), ih1Var, (i3 & 14) | 384, 0, 131064);
            ih1Var2 = ih1Var;
            z3 = true;
            ge.n(ih1Var2, true, false, true);
        } else {
            ih1Var2.X();
            z3 = z2;
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new mx2(str, zf1Var, z3, i2);
        }
    }

    public static final void r(final boolean z2, final boolean z3, ih1 ih1Var, final int i2) {
        ih1 ih1Var2;
        ih1Var.e0(-1827781563);
        int i3 = (ih1Var.g(z2) ? 4 : 2) | i2 | (ih1Var.g(z3) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var2 = ih1Var;
            hn4 b2 = te.b(z2 ? 1.0f : 0.0f, y(1000, z3), "scrim", ih1Var2, 3072, 20);
            c81 c81Var = th4.c;
            boolean f2 = ih1Var2.f(b2);
            Object P2 = ih1Var2.P();
            if (f2 || P2 == yb0.a) {
                P2 = new dl(b2, (byte) 8);
                ih1Var2.m0(P2);
            }
            ik4.a(ih1Var2, d7.q(c81Var, (bg1) P2));
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1(i2, z2, z3) { // from class: ke3
                public final /* synthetic */ boolean o;
                public final /* synthetic */ boolean p;

                {
                    this.o = z2;
                    this.p = z3;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z2 = e44.Z(1);
                    rf3.r(this.o, this.p, (ih1) obj, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void s(final cm4 cm4Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i2) {
        int i3;
        dm3 dm3Var;
        ih1Var.e0(1590192040);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.d(cm4Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            int ordinal = cm4Var.ordinal();
            if (ordinal == 0) {
                dm3Var = new dm3(uf2.c(), 2131756034);
            } else if (ordinal == 1) {
                dm3Var = new dm3((d52) uf2.Y.getValue(), 2131756030);
            } else if (ordinal == 2) {
                dm3Var = new dm3((d52) uf2.J0.getValue(), 2131756033);
            } else {
                if (ordinal != 3) {
                    g24.c();
                    return;
                }
                dm3Var = new dm3((d52) uf2.c0.getValue(), 2131756029);
            }
            final d52 d52Var = (d52) dm3Var.o;
            final int intValue = ((Number) dm3Var.p).intValue();
            d7.b(si1Var, u42.E(g53Var, u, 0.0f, 2), un1.a, b33.C(ih1Var), null, null, null, new b80(b80.d), d7.I(-1951154139, new qg1() { // from class: ye3
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue2 = ((Integer) obj3).intValue();
                    ((a00) obj).getClass();
                    if (ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                        float f2 = rf3.j;
                        float f3 = rf3.k;
                        d53 d53Var = d53.a;
                        g53 D2 = u42.D(d53Var, f2, f3);
                        u44 a2 = t44.a(x92.a, g70.z, ih1Var2, 48);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        g53 U2 = w70.U(ih1Var2, D2);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(gl2.g0);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(c53.t, ih1Var2, a2);
                        lo4.d(c53.s, ih1Var2, l2);
                        lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                        lo4.c(ih1Var2);
                        lo4.d(c53.r, ih1Var2, U2);
                        r32.a(d52Var, null, th4.k(d53Var, rf3.l), rf3.C(cm4.this), ih1Var2, 432, 0);
                        nv4.b(ho4.d(intValue, ih1Var2), u42.G(d53Var, rf3.m, 0.0f, 0.0f, 0.0f, 14), b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.h, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, 432, 0, 131064);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i3 >> 3) & 14) | 113246592, 112);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kb((byte) 13, i2, cm4Var, si1Var, g53Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public static final void t(ym4 ym4Var, xe4 xe4Var, si1 si1Var, rg1 rg1Var, ve4 ve4Var, zf1 zf1Var, ih1 ih1Var, int i2) {
        zf1 zf1Var2;
        ih1 ih1Var2;
        char c2;
        String str;
        Object obj;
        boolean z2;
        re reVar;
        String str2;
        re reVar2;
        ?? r1;
        re reVar3;
        w83 w83Var;
        re reVar4;
        boolean z3;
        re reVar5;
        b72 a2;
        ih1 ih1Var3;
        b72 b72Var;
        int i3;
        c81 c81Var;
        re reVar6;
        re reVar7;
        re reVar8;
        boolean z4;
        final si1 si1Var2 = si1Var;
        ih1Var.e0(813217047);
        int i4 = 2;
        int i5 = i2 | (ih1Var.f(ym4Var) ? 4 : 2) | (ih1Var.f(xe4Var) ? 32 : 16) | (ih1Var.f(si1Var2) ? 256 : 128) | (ih1Var.h(rg1Var) ? 2048 : 1024) | (ih1Var.h(ve4Var) ? 16384 : 8192) | (ih1Var.h(zf1Var) ? 131072 : 65536);
        if (ih1Var.U(i5 & 1, (i5 & 74899) != 74898)) {
            boolean z5 = ym4Var.a;
            String d2 = ho4.d(2131756032, ih1Var);
            String d3 = ho4.d(2131756031, ih1Var);
            boolean f2 = ih1Var.f(d2) | ih1Var.f(d3);
            Object P2 = ih1Var.P();
            Object obj2 = yb0.a;
            if (f2 || P2 == obj2) {
                x41 x41Var = cm4.q;
                ArrayList arrayList = new ArrayList(w70.s(x41Var, 10));
                i0 i0Var = new i0(x41Var);
                while (i0Var.hasNext()) {
                    int ordinal = ((cm4) i0Var.next()).ordinal();
                    if (ordinal == 0) {
                        str = "1680 ÷ 4 × 3";
                    } else if (ordinal == 1) {
                        str = "100 USD in EUR";
                    } else if (ordinal == i4) {
                        str = d2;
                    } else {
                        if (ordinal != 3) {
                            g24.c();
                            return;
                        }
                        str = d3;
                    }
                    arrayList.add(str);
                    i4 = 2;
                }
                c2 = 3;
                ih1Var.m0(arrayList);
                obj = arrayList;
            } else {
                c2 = 3;
                obj = P2;
            }
            List list = (List) obj;
            Object P3 = ih1Var.P();
            if (P3 == obj2) {
                P3 = ux5.x(cm4.o);
                ih1Var.m0(P3);
            }
            w83 w83Var2 = (w83) P3;
            Object P4 = ih1Var.P();
            if (P4 == obj2) {
                P4 = ux5.x("");
                ih1Var.m0(P4);
            }
            w83 w83Var3 = (w83) P4;
            Boolean valueOf = Boolean.valueOf(z5);
            boolean h2 = ih1Var.h(list) | ih1Var.g(z5);
            Object P5 = ih1Var.P();
            if (h2 || P5 == obj2) {
                P5 = new hf3(list, z5, w83Var2, w83Var3, null);
                z2 = z5;
                ih1Var.m0(P5);
            } else {
                z2 = z5;
            }
            kp0.o(list, valueOf, (pg1) P5, ih1Var);
            Object P6 = ih1Var.P();
            if (P6 == obj2) {
                P6 = u42.a(0.0f);
                ih1Var.m0(P6);
            }
            re reVar9 = (re) P6;
            Object P7 = ih1Var.P();
            if (P7 == obj2) {
                P7 = u42.a(0.0f);
                ih1Var.m0(P7);
            }
            re reVar10 = (re) P7;
            boolean h3 = ih1Var.h(reVar9) | ih1Var.g(z2) | ih1Var.h(reVar10);
            Object P8 = ih1Var.P();
            if (h3 || P8 == obj2) {
                P8 = new hy1(reVar9, z2, reVar10, null);
                ih1Var.m0(P8);
            }
            kp0.n((pg1) P8, ih1Var, reVar9);
            Object P9 = ih1Var.P();
            if (P9 == obj2) {
                P9 = u42.a(0.0f);
                ih1Var.m0(P9);
            }
            re reVar11 = (re) P9;
            Object P10 = ih1Var.P();
            if (P10 == obj2) {
                P10 = u42.a(1.0f);
                ih1Var.m0(P10);
            }
            re reVar12 = (re) P10;
            String str3 = (String) w83Var3.getValue();
            boolean g2 = ih1Var.g(z2) | ih1Var.h(list) | ((i5 & 57344) == 16384 || ih1Var.h(ve4Var)) | ih1Var.h(reVar12) | ih1Var.h(reVar11);
            Object P11 = ih1Var.P();
            if (g2 || P11 == obj2) {
                reVar = reVar10;
                str2 = str3;
                reVar2 = reVar9;
                r1 = 0;
                P11 = new if3(z2, list, ve4Var, reVar11, w83Var3, w83Var2, reVar12, null);
                reVar3 = reVar11;
                w83Var = w83Var2;
                reVar4 = reVar12;
                z3 = z2;
                ih1Var.m0(P11);
            } else {
                reVar4 = reVar12;
                w83Var = w83Var2;
                reVar = reVar10;
                str2 = str3;
                reVar2 = reVar9;
                r1 = 0;
                z3 = z2;
                reVar3 = reVar11;
            }
            kp0.n((pg1) P11, ih1Var, str2);
            ih1 ih1Var4 = ih1Var;
            final hn4 a3 = ph4.a(C((cm4) w83Var.getValue()), or4.m0(z3 ? r1 : 900, r1, null, 6), "searchTint", ih1Var4, 8);
            if (z3) {
                ih1Var4.d0(-1359116905);
                ih1Var4.q(r1);
                a2 = null;
                reVar5 = reVar4;
                ih1Var3 = ih1Var4;
            } else {
                ih1Var4.d0(-1359082557);
                reVar5 = reVar4;
                a2 = x07.a(x07.b("searchGlow", ih1Var4), 0.0f, 1.0f, or4.D(or4.m0(2400, r1, a, 2), v04.p, 4), "searchBreath", ih1Var, 29112);
                ih1 ih1Var5 = ih1Var;
                ih1Var5.q(r1);
                ih1Var3 = ih1Var5;
            }
            WeakHashMap weakHashMap = lf5.w;
            int i6 = wn4.c(ih1Var3).e.e().d;
            c81 c81Var2 = th4.c;
            hy hyVar = g70.p;
            i33 c3 = wz.c(hyVar, r1);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l2 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, c81Var2);
            sb0.d.getClass();
            ih1Var3.g0();
            boolean z6 = ih1Var3.S;
            zf1 zf1Var3 = gl2.g0;
            if (z6) {
                ih1Var3.k(zf1Var3);
            } else {
                ih1Var3.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var3, c3);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var3, l2);
            Integer valueOf2 = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var3, valueOf2);
            lo4.c(ih1Var3);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var3, U2);
            re reVar13 = reVar2;
            boolean h4 = ih1Var3.h(reVar13);
            final re reVar14 = reVar3;
            Object P12 = ih1Var3.P();
            if (h4 || P12 == obj2) {
                b72Var = a2;
                P12 = new jo(reVar13, (byte) 6);
                ih1Var3.m0(P12);
            } else {
                b72Var = a2;
            }
            ik4.a(ih1Var3, d7.p(c81Var2, (bg1) P12));
            if (rg1Var != null) {
                ih1Var3.d0(-1760480804);
                reVar7 = reVar;
                boolean h5 = ih1Var3.h(reVar7);
                reVar6 = reVar13;
                Object P13 = ih1Var3.P();
                if (h5 || P13 == obj2) {
                    P13 = new jo(reVar7, (byte) 7);
                    ih1Var3.m0(P13);
                }
                g53 C2 = n63.C(c81Var2, (bg1) P13);
                i33 c4 = wz.c(hyVar, false);
                i3 = i6;
                int hashCode2 = Long.hashCode(ih1Var3.T);
                to3 l3 = ih1Var3.l();
                g53 U3 = w70.U(ih1Var3, C2);
                ih1Var3.g0();
                c81Var = c81Var2;
                if (ih1Var3.S) {
                    ih1Var3.k(zf1Var3);
                } else {
                    ih1Var3.p0();
                }
                lo4.d(eb0Var, ih1Var3, c4);
                lo4.d(eb0Var2, ih1Var3, l3);
                ru3.u(hashCode2, ih1Var3, eb0Var3, ih1Var3);
                lo4.d(eb0Var4, ih1Var3, U3);
                rg1Var.n(si1Var2, (String) w83Var3.getValue(), ih1Var3, Integer.valueOf(((i5 >> 6) & 14) | ((i5 >> 3) & 896)));
                ih1Var3.q(true);
                ih1Var3.q(false);
            } else {
                i3 = i6;
                c81Var = c81Var2;
                reVar6 = reVar13;
                reVar7 = reVar;
                ih1Var3.d0(-1760368367);
                ih1Var3.q(false);
            }
            final int i7 = i3;
            final b72 b72Var2 = b72Var;
            final re reVar15 = reVar5;
            boolean h6 = ih1Var3.h(reVar7) | ih1Var3.g(z3) | ih1Var3.d(i7) | ih1Var3.f(b72Var2) | ih1Var3.h(reVar14) | ih1Var3.f(a3) | ih1Var3.h(reVar15);
            Object P14 = ih1Var3.P();
            if (h6 || P14 == obj2) {
                final re reVar16 = reVar7;
                final boolean z7 = z3;
                P14 = new bg1() { // from class: le3
                    @Override // defpackage.bg1
                    public final Object k(Object obj3) {
                        int i8;
                        float f3;
                        int i9;
                        h01 h01Var = (h01) obj3;
                        h01Var.getClass();
                        float floatValue = ((Number) re.this.d()).floatValue();
                        float f4 = 0.0f;
                        if (floatValue > 0.0f && !z7) {
                            float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 2.0f;
                            long floatToRawIntBits = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - i7) - h01Var.D(rf3.h / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.55f;
                            hn4 hn4Var = b72Var2;
                            float floatValue2 = hn4Var != null ? ((Number) hn4Var.getValue()).floatValue() : 0.0f;
                            re reVar17 = reVar14;
                            float floatValue3 = ((((Number) reVar17.d()).floatValue() * 0.15f) + (floatValue2 * 0.08f) + 1.0f) * intBitsToFloat2;
                            float floatValue4 = ((((Number) reVar17.d()).floatValue() * 0.2f) + 0.42f) * floatValue;
                            Float valueOf3 = Float.valueOf(0.0f);
                            hn4 hn4Var2 = a3;
                            float f5 = 0.45f;
                            float f6 = 1.0f;
                            rx3 t2 = o63.t(new dm3[]{new dm3(valueOf3, new b80(b80.b(floatValue4, ((b80) hn4Var2.getValue()).a))), new dm3(Float.valueOf(0.45f), new b80(b80.b(floatValue4 * 0.35f, ((b80) hn4Var2.getValue()).a))), new dm3(Float.valueOf(1.0f), new b80(b80.k))}, floatToRawIntBits, floatValue3, 8);
                            int i10 = (int) (floatToRawIntBits >> 32);
                            float intBitsToFloat3 = Float.intBitsToFloat(i10) - floatValue3;
                            int i11 = (int) (floatToRawIntBits & 4294967295L);
                            float f7 = floatValue3 * 2.0f;
                            float f8 = 0.35f;
                            h01Var.B(t2, (Float.floatToRawIntBits(Float.intBitsToFloat(i11) - (floatValue3 * 0.45f)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7 * 0.45f) & 4294967295L), b81.k);
                            float floatValue5 = ((Number) reVar15.d()).floatValue();
                            if (floatValue5 < 1.0f) {
                                int i12 = 0;
                                while (i12 < 3) {
                                    float f9 = i12;
                                    float x2 = b33.x(floatValue5 - (0.12f * f9), f4, f6);
                                    if (x2 <= f4) {
                                        i8 = i12;
                                        f3 = f8;
                                        i9 = i10;
                                    } else if (x2 >= f6) {
                                        i8 = i12;
                                        f3 = f8;
                                        i9 = i10;
                                        f6 = 1.0f;
                                    } else {
                                        float z8 = ru3.z(x2, 0.7f, f8, Float.intBitsToFloat((int) (h01Var.d() >> 32))) * f5;
                                        float f10 = 1.0f - x2;
                                        i9 = i10;
                                        f6 = 1.0f;
                                        i8 = i12;
                                        h01 h01Var2 = h01Var;
                                        f3 = 0.35f;
                                        h01.i0(h01Var2, b80.b((1.0f - (f9 * 0.3f)) * f10 * 0.7f * floatValue, ((b80) hn4Var2.getValue()).a), (Float.floatToRawIntBits(Float.intBitsToFloat(i10) - r4) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i11) - z8) & 4294967295L), (Float.floatToRawIntBits(r4 * 2.0f) << 32) | (Float.floatToRawIntBits(z8 * 2.0f) & 4294967295L), 0.0f, new to4((h01Var.D(rf3.v0) * f10) + 1.0f, 0.0f, 0, 0, 30), 104);
                                        h01Var = h01Var2;
                                    }
                                    i12 = i8 + 1;
                                    f8 = f3;
                                    i10 = i9;
                                    f4 = 0.0f;
                                    f5 = 0.45f;
                                }
                            }
                        }
                        return t45.a;
                    }
                };
                reVar8 = reVar16;
                z4 = z7;
                ih1Var3.m0(P14);
            } else {
                reVar8 = reVar7;
                z4 = z3;
            }
            c81 c81Var3 = c81Var;
            ik4.a(ih1Var3, d7.p(c81Var3, (bg1) P14));
            oe3 oe3Var = new oe3(xe4Var.b * 0.45f, (byte) 0);
            d53 d53Var = d53.a;
            g53 E2 = u42.E(u42.z(d53Var, oe3Var), u, 0.0f, 2);
            boolean h7 = ih1Var3.h(reVar8);
            Object P15 = ih1Var3.P();
            byte b2 = 8;
            if (h7 || P15 == obj2) {
                P15 = new jo(reVar8, b2);
                ih1Var3.m0(P15);
            }
            g53 C3 = n63.C(E2, (bg1) P15);
            fy fyVar = g70.C;
            lp lpVar = x92.b;
            re reVar17 = reVar8;
            y80 a4 = w80.a(lpVar, fyVar, ih1Var3, 48);
            int hashCode3 = Long.hashCode(ih1Var3.T);
            to3 l4 = ih1Var3.l();
            g53 U4 = w70.U(ih1Var3, C3);
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(zf1Var3);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var, ih1Var3, a4);
            lo4.d(eb0Var2, ih1Var3, l4);
            ru3.u(hashCode3, ih1Var3, eb0Var3, ih1Var3);
            lo4.d(eb0Var4, ih1Var3, U4);
            String d4 = ho4.d(2131756035, ih1Var3);
            g53 C4 = n63.C(d53Var, new ve3(((Number) reVar6.d()).floatValue(), z4));
            Object P16 = ih1Var3.P();
            if (P16 == obj2) {
                P16 = new zd3((byte) 8);
                ih1Var3.m0(P16);
            }
            final boolean z8 = z4;
            nv4.b(d4, va4.b(C4, false, (bg1) P16), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, Z, ih1Var, 0, 12582912, 130044);
            nv4.b(ho4.d(2131756028, ih1Var), n63.C(u42.G(d53Var, 0.0f, b0, 0.0f, 0.0f, 13), new ve3(((Number) reVar6.d()).floatValue(), z8)), b80.b(0.8f, b80.d), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, iw4.a(uo.f, 0L, 0L, null, null, 0L, d, 0L, null, 0, 16769023), ih1Var, 384, 0, 130040);
            ih1Var.q(true);
            g53 G2 = u42.G(or4.K(c81Var3), 0.0f, 0.0f, 0.0f, h + i, 7);
            boolean h8 = ih1Var.h(reVar17);
            Object P17 = ih1Var.P();
            byte b3 = 9;
            if (h8 || P17 == obj2) {
                P17 = new jo(reVar17, b3);
                ih1Var.m0(P17);
            }
            g53 C5 = n63.C(G2, (bg1) P17);
            i33 c5 = wz.c(g70.w, false);
            int hashCode4 = Long.hashCode(ih1Var.T);
            to3 l5 = ih1Var.l();
            g53 U5 = w70.U(ih1Var, C5);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(zf1Var3);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, c5);
            lo4.d(eb0Var2, ih1Var, l5);
            ru3.u(hashCode4, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U5);
            y80 a5 = w80.a(lpVar, fyVar, ih1Var, 48);
            int hashCode5 = Long.hashCode(ih1Var.T);
            to3 l6 = ih1Var.l();
            g53 U6 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(zf1Var3);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a5);
            lo4.d(eb0Var2, ih1Var, l6);
            ru3.u(hashCode5, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U6);
            cm4 cm4Var = (cm4) w83Var.getValue();
            Object P18 = ih1Var.P();
            if (P18 == obj2) {
                P18 = new zd3(b3);
                ih1Var.m0(P18);
            }
            si1Var2 = si1Var;
            gj0.b(cm4Var, null, (bg1) P18, null, "spotlightChip", null, d7.I(1773312142, new rg1() { // from class: me3
                @Override // defpackage.rg1
                public final Object n(Object obj3, Object obj4, Object obj5, Object obj6) {
                    int i8;
                    Object c6;
                    ff ffVar = (ff) obj3;
                    cm4 cm4Var2 = (cm4) obj4;
                    ih1 ih1Var6 = (ih1) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    ffVar.getClass();
                    cm4Var2.getClass();
                    if ((intValue & 6) == 0) {
                        i8 = ((intValue & 8) == 0 ? ih1Var6.f(ffVar) : ih1Var6.h(ffVar) ? 4 : 2) | intValue;
                    } else {
                        i8 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i8 |= ih1Var6.d(cm4Var2.ordinal()) ? 32 : 16;
                    }
                    if (ih1Var6.U(i8 & 1, (i8 & 147) != 146)) {
                        a25 c7 = ffVar.a.c();
                        boolean g3 = c7.g();
                        g70 g70Var = yb0.a;
                        if (g3) {
                            ih1Var6.d0(1666827533);
                            ih1Var6.q(false);
                            c6 = c7.c();
                        } else {
                            ih1Var6.d0(1666573488);
                            boolean f3 = ih1Var6.f(c7);
                            c6 = ih1Var6.P();
                            if (f3 || c6 == g70Var) {
                                xi4 x2 = x92.x();
                                bg1 e2 = x2 != null ? x2.e() : null;
                                xi4 I2 = x92.I(x2);
                                try {
                                    Object c8 = c7.c();
                                    x92.Z(x2, I2, e2);
                                    ih1Var6.m0(c8);
                                    c6 = c8;
                                } catch (Throwable th) {
                                    x92.Z(x2, I2, e2);
                                    throw th;
                                }
                            }
                            ih1Var6.q(false);
                        }
                        d41 d41Var = (d41) c6;
                        ih1Var6.d0(-1085467781);
                        d41 d41Var2 = d41.p;
                        float f4 = d41Var == d41Var2 ? 1.0f : 0.0f;
                        ih1Var6.q(false);
                        Float valueOf3 = Float.valueOf(f4);
                        boolean f5 = ih1Var6.f(c7);
                        Object P19 = ih1Var6.P();
                        if (f5 || P19 == g70Var) {
                            P19 = mj4.b(new em1(c7, (byte) 20));
                            ih1Var6.m0(P19);
                        }
                        d41 d41Var3 = (d41) ((hn4) P19).getValue();
                        ih1Var6.d0(-1085467781);
                        float f6 = d41Var3 == d41Var2 ? 1.0f : 0.0f;
                        ih1Var6.q(false);
                        Float valueOf4 = Float.valueOf(f6);
                        boolean f7 = ih1Var6.f(c7);
                        Object P20 = ih1Var6.P();
                        if (f7 || P20 == g70Var) {
                            P20 = mj4.b(new em1(c7, (byte) 21));
                            ih1Var6.m0(P20);
                        }
                        ((w15) ((hn4) P20).getValue()).getClass();
                        ih1Var6.d0(-2144394647);
                        m35 m02 = or4.m0(700, 0, d21.a, 2);
                        ih1Var6.q(false);
                        rf3.s(cm4Var2, si1.this, n63.C(d53.a, new ve3(((Number) pk4.c(c7, valueOf3, valueOf4, m02, ih1Var6).v.getValue()).floatValue(), z8)), ih1Var6, (i8 >> 3) & 14);
                    } else {
                        ih1Var6.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 1597824, 42);
            ih1Var2 = ih1Var;
            zf1Var2 = zf1Var;
            e(ho4.d(2131755992, ih1Var2), si1Var2, zf1Var2, ih1Var2, ((i5 >> 9) & 896) | ((i5 >> 3) & 112));
            ge.n(ih1Var2, true, true, true);
        } else {
            zf1Var2 = zf1Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new vf0(ym4Var, xe4Var, si1Var2, rg1Var, ve4Var, zf1Var2, i2, (byte) 4);
        }
    }

    public static final void u(yf3 yf3Var, ym4 ym4Var, xe4 xe4Var, List list, ef4 ef4Var, bg1 bg1Var, ai1 ai1Var, ve4 ve4Var, zf1 zf1Var, ih1 ih1Var, int i2) {
        yf3 yf3Var2;
        int i3;
        ih1Var.e0(1641677039);
        int i4 = i2 | (ih1Var.d(yf3Var.ordinal()) ? 4 : 2) | (ih1Var.f(ym4Var) ? 32 : 16) | (ih1Var.f(xe4Var) ? 256 : 128) | (ih1Var.f(list) ? 2048 : 1024) | (ih1Var.f(ef4Var) ? 16384 : 8192) | (ih1Var.h(bg1Var) ? 131072 : 65536) | (ih1Var.h(ai1Var) ? 1048576 : 524288) | (ih1Var.h(ve4Var) ? 8388608 : 4194304) | (ih1Var.h(zf1Var) ? 67108864 : 33554432);
        if (ih1Var.U(i4 & 1, (i4 & 38347923) != 38347922)) {
            boolean z2 = ih1Var.j(qc0.n) == pk2.p;
            w83 F2 = ux5.F(zf1Var, ih1Var);
            w83 F3 = ux5.F(ef4Var, ih1Var);
            w83 F4 = ux5.F(bg1Var, ih1Var);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (P2 == obj) {
                P2 = kp0.y(ih1Var);
                ih1Var.m0(P2);
            }
            ai0 ai0Var = (ai0) P2;
            float D2 = ((tu0) ih1Var.j(qc0.h)).D(r);
            c81 c81Var = th4.c;
            Boolean valueOf = Boolean.valueOf(z2);
            boolean f2 = ((i4 & 7168) == 2048) | ((i4 & 14) == 4) | ((i4 & 112) == 32) | ih1Var.f(F2) | ih1Var.c(D2) | ih1Var.g(z2) | ih1Var.f(F3) | ((29360128 & i4) == 8388608 || ih1Var.h(ve4Var)) | ih1Var.f(F4) | ((3670016 & i4) == 1048576 || ih1Var.h(ai1Var)) | ih1Var.h(ai0Var) | ((i4 & 896) == 256);
            Object P3 = ih1Var.P();
            if (f2 || P3 == obj) {
                i3 = 0;
                Object lf3Var = new lf3(yf3Var, ym4Var, F2, D2, z2, list, ve4Var, F3, F4, ai1Var, ai0Var, xe4Var);
                ih1Var.m0(lf3Var);
                P3 = lf3Var;
            } else {
                i3 = 0;
            }
            yf3Var2 = yf3Var;
            wz.a(tq4.b(c81Var, yf3Var2, valueOf, (PointerInputEventHandler) P3), ih1Var, i3);
        } else {
            yf3Var2 = yf3Var;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new q01(yf3Var2, ym4Var, xe4Var, list, ef4Var, bg1Var, ai1Var, ve4Var, zf1Var, i2);
        }
    }

    public static final void v(final ym4 ym4Var, final boolean z2, final boolean z3, final zf1 zf1Var, final ve4 ve4Var, final bg1 bg1Var, final bg1 bg1Var2, ih1 ih1Var, final int i2) {
        boolean z4;
        g70 g70Var;
        boolean z5;
        boolean z6;
        b72 a2;
        ih1 ih1Var2;
        ih1 ih1Var3 = ih1Var;
        ih1Var3.e0(1671731581);
        int i3 = (ih1Var3.f(ym4Var) ? 4 : 2) | i2 | (ih1Var3.g(z2) ? 32 : 16) | (ih1Var3.g(z3) ? 256 : 128) | (ih1Var3.h(zf1Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var3.h(ve4Var) ? 16384 : 8192;
        }
        int i4 = i3 | (ih1Var3.h(bg1Var) ? 131072 : 65536) | (ih1Var3.h(bg1Var2) ? 1048576 : 524288);
        if (ih1Var3.U(i4 & 1, (599187 & i4) != 599186)) {
            final String d2 = ho4.d(2131756008, ih1Var3);
            final String d3 = ho4.d(2131756006, ih1Var3);
            boolean z7 = ih1Var3.j(qc0.n) == pk2.p;
            Object P2 = ih1Var3.P();
            g70 g70Var2 = yb0.a;
            if (P2 == g70Var2) {
                P2 = kp0.y(ih1Var3);
                ih1Var3.m0(P2);
            }
            final ai0 ai0Var = (ai0) P2;
            final w83 F2 = ux5.F(bg1Var, ih1Var3);
            final w83 F3 = ux5.F(bg1Var2, ih1Var);
            final w83 F4 = ux5.F(Boolean.valueOf(z3), ih1Var3);
            boolean z8 = ym4Var.a;
            if (z8) {
                ih1Var3.d0(-1884553711);
                ih1Var3.q(false);
                a2 = null;
                z4 = z8;
                g70Var = g70Var2;
                ih1Var2 = ih1Var3;
                z6 = false;
                z5 = true;
            } else {
                ih1Var3.d0(-1884519642);
                z4 = z8;
                g70Var = g70Var2;
                z5 = true;
                z6 = false;
                a2 = x07.a(x07.b("start", ih1Var3), 0.0f, 1.0f, or4.D(or4.m0(2800, 0, d21.d, 2), v04.o, 4), "breath", ih1Var3, 29112);
                ih1Var2 = ih1Var3;
                ih1Var2.q(false);
            }
            g53 k2 = th4.k(d53.a, c0);
            boolean z9 = (i4 & 14) == 4 ? z5 : z6;
            Object P3 = ih1Var2.P();
            if (z9 || P3 == g70Var) {
                P3 = new be3(ym4Var, (byte) 2);
                ih1Var2.m0(P3);
            }
            g53 F5 = d7.F(k2, (bg1) P3);
            i33 c2 = wz.c(g70.t, z6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, F5);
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
            lo4.d(c53.r, ih1Var2, U2);
            ih1 ih1Var4 = ih1Var2;
            final b72 b72Var = a2;
            final boolean z10 = z4;
            final boolean z11 = z7;
            b33.f((z2 || z3) ? z5 : z6, null, false, d7.I(-676760133, new qg1() { // from class: te3
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    Object c3;
                    zf1 zf1Var2;
                    yf yfVar = (yf) obj;
                    ih1 ih1Var5 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    yfVar.getClass();
                    byte b2 = 4;
                    if ((intValue & 6) == 0) {
                        intValue |= (intValue & 8) == 0 ? ih1Var5.f(yfVar) : ih1Var5.h(yfVar) ? 4 : 2;
                    }
                    boolean U3 = ih1Var5.U(intValue & 1, (intValue & 19) != 18);
                    t45 t45Var = t45.a;
                    if (!U3) {
                        ih1Var5.X();
                        return t45Var;
                    }
                    a25 c4 = yfVar.c();
                    boolean g2 = c4.g();
                    g70 g70Var3 = yb0.a;
                    if (g2) {
                        ih1Var5.d0(1666827533);
                        ih1Var5.q(false);
                        c3 = c4.c();
                    } else {
                        ih1Var5.d0(1666573488);
                        boolean f2 = ih1Var5.f(c4);
                        c3 = ih1Var5.P();
                        if (f2 || c3 == g70Var3) {
                            xi4 x2 = x92.x();
                            bg1 e2 = x2 != null ? x2.e() : null;
                            xi4 I2 = x92.I(x2);
                            try {
                                Object c5 = c4.c();
                                x92.Z(x2, I2, e2);
                                ih1Var5.m0(c5);
                                c3 = c5;
                            } catch (Throwable th) {
                                x92.Z(x2, I2, e2);
                                throw th;
                            }
                        }
                        ih1Var5.q(false);
                    }
                    d41 d41Var = (d41) c3;
                    ih1Var5.d0(602223811);
                    d41 d41Var2 = d41.p;
                    float f3 = d41Var == d41Var2 ? 1.0f : 0.0f;
                    ih1Var5.q(false);
                    Float valueOf = Float.valueOf(f3);
                    boolean f4 = ih1Var5.f(c4);
                    Object P4 = ih1Var5.P();
                    if (f4 || P4 == g70Var3) {
                        P4 = mj4.b(new em1(c4, (byte) 22));
                        ih1Var5.m0(P4);
                    }
                    d41 d41Var3 = (d41) ((hn4) P4).getValue();
                    ih1Var5.d0(602223811);
                    float f5 = d41Var3 == d41Var2 ? 1.0f : 0.0f;
                    ih1Var5.q(false);
                    Float valueOf2 = Float.valueOf(f5);
                    boolean f6 = ih1Var5.f(c4);
                    Object P5 = ih1Var5.P();
                    if (f6 || P5 == g70Var3) {
                        P5 = mj4.b(new em1(c4, (byte) 23));
                        ih1Var5.m0(P5);
                    }
                    w15 w15Var = (w15) ((hn4) P5).getValue();
                    w15Var.getClass();
                    ih1Var5.d0(-573749995);
                    boolean z12 = z10;
                    m35 m02 = z12 ? or4.m0(250, 0, null, 6) : w15Var.d() == d41Var2 ? or4.m0(500, 0, null, 6) : or4.m0(250, 0, null, 6);
                    ih1Var5.q(false);
                    y15 c6 = pk4.c(c4, valueOf, valueOf2, m02, ih1Var5);
                    float f7 = rf3.c0;
                    d53 d53Var = d53.a;
                    g53 k3 = th4.k(d53Var, f7);
                    boolean f8 = ih1Var5.f(c6) | ih1Var5.g(z12);
                    Object P6 = ih1Var5.P();
                    if (f8 || P6 == g70Var3) {
                        P6 = new yd3(z12, c6, (byte) 1);
                        ih1Var5.m0(P6);
                    }
                    g53 C2 = n63.C(k3, (bg1) P6);
                    hy hyVar = g70.t;
                    i33 c7 = wz.c(hyVar, false);
                    int hashCode2 = Long.hashCode(ih1Var5.T);
                    to3 l3 = ih1Var5.l();
                    g53 U4 = w70.U(ih1Var5, C2);
                    sb0.d.getClass();
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(gl2.g0);
                    } else {
                        ih1Var5.p0();
                    }
                    lo4.d(c53.t, ih1Var5, c7);
                    lo4.d(c53.s, ih1Var5, l3);
                    lo4.d(c53.u, ih1Var5, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var5);
                    lo4.d(c53.r, ih1Var5, U4);
                    g53 b3 = b00.a.b(d53Var);
                    ym4 ym4Var2 = ym4Var;
                    boolean f9 = ih1Var5.f(ym4Var2);
                    zf1 zf1Var3 = zf1Var;
                    boolean f10 = f9 | ih1Var5.f(zf1Var3);
                    hn4 hn4Var = b72Var;
                    boolean f11 = f10 | ih1Var5.f(hn4Var);
                    boolean z13 = z3;
                    boolean g3 = f11 | ih1Var5.g(z13);
                    boolean z14 = z11;
                    boolean g4 = g3 | ih1Var5.g(z14);
                    Object P7 = ih1Var5.P();
                    if (g4 || P7 == g70Var3) {
                        P7 = new sl(ym4Var2, zf1Var3, hn4Var, z13, z14);
                        zf1Var2 = zf1Var3;
                        ih1Var5.m0(P7);
                    } else {
                        zf1Var2 = zf1Var3;
                    }
                    ik4.a(ih1Var5, d7.p(b3, (bg1) P7));
                    nr4 nr4Var = rf3.c;
                    g53 k4 = th4.k(d53Var, rf3.d0);
                    boolean f12 = ih1Var5.f(zf1Var2);
                    Object P8 = ih1Var5.P();
                    if (f12 || P8 == g70Var3) {
                        P8 = new al(zf1Var2, (byte) 29);
                        ih1Var5.m0(P8);
                    }
                    g53 g5 = d7.g(n63.C(k4, (bg1) P8), q44.a);
                    String str = d2;
                    boolean f13 = ih1Var5.f(str);
                    String str2 = d3;
                    boolean f14 = f13 | ih1Var5.f(str2);
                    w83 w83Var = F2;
                    boolean f15 = f14 | ih1Var5.f(w83Var);
                    Object P9 = ih1Var5.P();
                    if (f15 || P9 == g70Var3) {
                        P9 = new cy2(str, str2, w83Var, (byte) 5);
                        ih1Var5.m0(P9);
                    }
                    g53 b4 = va4.b(g5, true, (bg1) P9);
                    w83 w83Var2 = F4;
                    boolean f16 = ih1Var5.f(w83Var2);
                    w83 w83Var3 = F3;
                    boolean f17 = f16 | ih1Var5.f(w83Var3);
                    ai0 ai0Var2 = ai0Var;
                    boolean h2 = f17 | ih1Var5.h(ai0Var2) | ih1Var5.f(ym4Var2);
                    ve4 ve4Var2 = ve4Var;
                    boolean h3 = h2 | ih1Var5.h(ve4Var2) | ih1Var5.f(w83Var);
                    Object P10 = ih1Var5.P();
                    if (h3 || P10 == g70Var3) {
                        P10 = new nf3(ai0Var2, ym4Var2, w83Var2, w83Var3, ve4Var2, w83Var);
                        ih1Var5.m0(P10);
                    }
                    g53 a3 = tq4.a(b4, t45Var, (PointerInputEventHandler) P10);
                    boolean f18 = ih1Var5.f(ym4Var2);
                    Object P11 = ih1Var5.P();
                    if (f18 || P11 == g70Var3) {
                        P11 = new be3(ym4Var2, b2);
                        ih1Var5.m0(P11);
                    }
                    d7.b(nr4Var, d7.r(a3, (bg1) P11), un1.a, b33.C(ih1Var5), hyVar, null, null, new b80(b80.d), jy5.a, ih1Var5, 113271174, 96);
                    ih1Var5.q(true);
                    return t45Var;
                }
            }, ih1Var4), ih1Var4, 3072, 6);
            ih1Var3 = ih1Var4;
            ih1Var3.q(z5);
        } else {
            ih1Var3.X();
        }
        ey3 u2 = ih1Var3.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: ue3
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rf3.v(ym4.this, z2, z3, zf1Var, ve4Var, bg1Var, bg1Var2, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void w(List list, ef4 ef4Var, z8 z8Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        int i3;
        d53 d53Var;
        d20 d20Var;
        d53 d53Var2;
        sf2 sf2Var;
        boolean z2;
        ef4 ef4Var2 = ef4Var;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var2.e0(-2109928610);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ih1Var2.f(list) : ih1Var2.h(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var2.f(ef4Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? ih1Var2.f(z8Var) : ih1Var2.h(z8Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var2.h(bg1Var) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (ih1Var2.U(i3 & 1, (i3 & 1171) != 1170)) {
            boolean booleanValue = ((Boolean) ih1Var2.j(zy3.a)).booleanValue();
            float f2 = F;
            d53 d53Var3 = d53.a;
            g53 b3 = va4.b(u42.G(d53Var3, 0.0f, 0.0f, 0.0f, f2, 7), false, new c84(b2));
            u44 a2 = t44.a(new np(E, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, b3);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var2 = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var2);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a2);
            lo4.d(eb0Var3, ih1Var2, l2);
            lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(eb0Var, ih1Var2, U2);
            ih1Var2.d0(44738427);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ef4 ef4Var3 = (ef4) it.next();
                boolean j2 = x92.j(ef4Var3, ef4Var2);
                sf2 sf2Var3 = sf2Var2;
                int i4 = i3;
                d53 d53Var4 = d53Var3;
                eb0 eb0Var5 = eb0Var;
                hn4 b4 = te.b(j2 ? 1.06f : 0.92f, booleanValue ? or4.m0(0, 0, null, 6) : or4.c0(0.7f, 500.0f, null, 4), "tile", ih1Var2, 3072, 20);
                String E2 = E(ef4Var3, ih1Var2);
                pf4 M2 = ux5.M(new vn1(G));
                g53 l3 = th4.l(d53Var4, C, D);
                boolean f3 = ih1Var2.f(b4);
                Object P2 = ih1Var2.P();
                g70 g70Var = yb0.a;
                if (f3 || P2 == g70Var) {
                    d53Var = d53Var4;
                    P2 = new dl(b4, (byte) 10);
                    ih1Var2.m0(P2);
                } else {
                    d53Var = d53Var4;
                }
                g53 C2 = n63.C(l3, (bg1) P2);
                boolean g2 = ih1Var2.g(j2);
                Object P3 = ih1Var2.P();
                if (g2 || P3 == g70Var) {
                    P3 = new gi((byte) 17, j2);
                    ih1Var2.m0(P3);
                }
                g53 a3 = zo6.a(d7.g(d7.r(C2, (bg1) P3), M2), I, b80.b(0.26f, b80.d), M2);
                t34 t34Var = new t34(3);
                boolean f4 = ((i4 & 7168) == 2048) | ih1Var2.f(ef4Var3);
                Object P4 = ih1Var2.P();
                if (f4 || P4 == g70Var) {
                    P4 = new ti1(bg1Var, ef4Var3, (byte) 26);
                    ih1Var2.m0(P4);
                }
                g53 c2 = if6.c(a3, j2, t34Var, (zf1) P4);
                boolean f5 = ih1Var2.f(E2);
                Object P5 = ih1Var2.P();
                if (f5 || P5 == g70Var) {
                    P5 = new ab2(E2, (byte) 3);
                    ih1Var2.m0(P5);
                }
                g53 b5 = va4.b(c2, false, (bg1) P5);
                i33 c3 = wz.c(g70.p, false);
                int hashCode2 = Long.hashCode(ih1Var2.T);
                to3 l4 = ih1Var2.l();
                g53 U3 = w70.U(ih1Var2, b5);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var3);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, c3);
                lo4.d(eb0Var3, ih1Var2, l4);
                lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode2));
                lo4.c(ih1Var2);
                lo4.d(eb0Var5, ih1Var2, U3);
                if (ef4Var3 instanceof cf4) {
                    d20Var = ((cf4) ef4Var3).a;
                } else {
                    if (!(ef4Var3 instanceof df4)) {
                        g24.c();
                        return;
                    }
                    d20Var = ((df4) ef4Var3).a;
                }
                b00 b00Var = b00.a;
                if (d20Var != null) {
                    ih1Var2.d0(-1673001638);
                    d53Var2 = d53Var;
                    e20.a(d20Var, b00Var.b(d53Var2), ih1Var2, 0);
                    ih1Var2.q(false);
                    z2 = true;
                    sf2Var = sf2Var3;
                } else {
                    d53Var2 = d53Var;
                    if (z8Var != null) {
                        ih1Var2.d0(-1672998163);
                        sf2Var = sf2Var3;
                        o35.e(z8Var, b00Var.b(d53Var2), ae0.a, 0.0f, null, ih1Var, ((i4 >> 6) & 14) | 24624, 232);
                        ih1Var2 = ih1Var;
                        ih1Var2.q(false);
                    } else {
                        sf2Var = sf2Var3;
                        ih1Var2.d0(-1672989804);
                        ik4.a(ih1Var2, b33.p(b00Var.b(d53Var2), b, e44.c));
                        ih1Var2.q(false);
                    }
                    z2 = true;
                }
                ih1Var2.q(z2);
                i3 = i4;
                d53Var3 = d53Var2;
                sf2Var2 = sf2Var;
                ef4Var2 = ef4Var;
                eb0Var = eb0Var5;
            }
            ih1Var2.q(false);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new xa0((Object) list, (Object) ef4Var, (Object) z8Var, (Object) bg1Var, i2, (byte) 2);
        }
    }

    public static final g53 x(g53 g53Var, yf yfVar, boolean z2) {
        return yfVar.b(g53Var, z2 ? o41.c(or4.m0(250, 0, null, 6), 2) : o41.c(or4.m0(600, 0, null, 6), 2).a(o41.e(0.97f, or4.m0(600, 0, null, 6))), z2 ? o41.d(or4.m0(200, 0, null, 6), 2) : o41.d(or4.m0(250, 0, null, 6), 2));
    }

    public static final m35 y(int i2, boolean z2) {
        return z2 ? or4.m0(250, 0, null, 6) : or4.m0(i2, 0, null, 6);
    }

    public static final float z(h01 h01Var, long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return (float) Math.hypot(Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (h01Var.d() >> 32)) - Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (4294967295L & h01Var.d())) - Float.intBitsToFloat(i3)));
    }
}
