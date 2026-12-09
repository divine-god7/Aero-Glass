package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import sun.misc.Unsafe;

/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class b33 {
    public static final yr3 a = new yr3(new mr3());
    public static final pa b = new pa(1000);
    public static final pa c;
    public static final pa d;
    public static final long[] e;
    public static final o63 f;

    static {
        new pa(1007);
        c = new pa(1008);
        d = new pa(1002);
        e = new long[0];
        f = new o63((byte) 23);
    }

    public static Comparable A(ey0 ey0Var, ey0 ey0Var2, ey0 ey0Var3) {
        if (ey0Var2.compareTo(ey0Var3) <= 0) {
            return ey0Var.compareTo(ey0Var2) < 0 ? ey0Var2 : ey0Var.compareTo(ey0Var3) > 0 ? ey0Var3 : ey0Var;
        }
        kp.i("Cannot coerce value to an empty range: maximum ", ey0Var3, " is less than minimum ", ey0Var2, 46);
        return null;
    }

    public static Comparable B(Comparable comparable, j70 j70Var) {
        float f2 = j70Var.b;
        float f3 = j70Var.a;
        if (!j70Var.a()) {
            return (!j70.b(comparable, Float.valueOf(f3)) || j70.b(Float.valueOf(f3), comparable)) ? (!j70.b(Float.valueOf(f2), comparable) || j70.b(comparable, Float.valueOf(f2))) ? comparable : Float.valueOf(f2) : Float.valueOf(f3);
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + j70Var + '.');
    }

    public static fo1 C(ih1 ih1Var) {
        return c0(ip1.a, ip1.f, ip1.g, ip1.k, ih1Var);
    }

    public static final vy3 E(f53 f53Var, boolean z, boolean z2) {
        if (!f53Var.o.B) {
            return vy3.e;
        }
        if (z) {
            return x92.U(f53Var, 8).H1();
        }
        cb3 U = x92.U(f53Var, 8);
        return w70.B(U).N(U, z2);
    }

    public static final boolean F(long j, long j2) {
        return j == j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d A[EDGE_INSN: B:47:0x008d->B:31:0x008d BREAK  A[LOOP:0: B:9:0x0011->B:32:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List G(defpackage.m04 r9, int r10, int r11) {
        /*
            if (r10 != r11) goto L5
            s31 r9 = defpackage.s31.o
            return r9
        L5:
            r0 = 0
            r1 = 1
            if (r11 <= r10) goto Lb
            r2 = r1
            goto Lc
        Lb:
            r2 = r0
        Lc:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L11:
            if (r2 == 0) goto L16
            if (r10 >= r11) goto L8e
            goto L18
        L16:
            if (r10 <= r11) goto L8e
        L18:
            java.lang.Object r4 = r9.p
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            r5 = 0
            if (r2 == 0) goto L37
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r4.get(r6)
            java.util.TreeMap r4 = (java.util.TreeMap) r4
            if (r4 != 0) goto L2d
        L2b:
            r7 = r5
            goto L4d
        L2d:
            java.util.NavigableSet r6 = r4.descendingKeySet()
            dm3 r7 = new dm3
            r7.<init>(r4, r6)
            goto L4d
        L37:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r4.get(r6)
            java.util.TreeMap r4 = (java.util.TreeMap) r4
            if (r4 != 0) goto L44
            goto L2b
        L44:
            java.util.Set r6 = r4.keySet()
            dm3 r7 = new dm3
            r7.<init>(r4, r6)
        L4d:
            if (r7 != 0) goto L50
            goto L8d
        L50:
            java.lang.Object r4 = r7.o
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r6 = r7.p
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L5c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L8a
            java.lang.Object r7 = r6.next()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r2 == 0) goto L75
            int r8 = r10 + 1
            if (r8 > r7) goto L5c
            if (r7 > r11) goto L5c
            goto L79
        L75:
            if (r11 > r7) goto L5c
            if (r7 >= r10) goto L5c
        L79:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            java.lang.Object r10 = r4.get(r10)
            r10.getClass()
            r3.add(r10)
            r4 = r1
            r10 = r7
            goto L8b
        L8a:
            r4 = r0
        L8b:
            if (r4 != 0) goto L11
        L8d:
            return r5
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b33.G(m04, int, int):java.util.List");
    }

    public static final ha1 H(ha1 ha1Var, rh0 rh0Var) {
        if (rh0Var.q(c53.x) == null) {
            return rh0Var.equals(p31.o) ? ha1Var : ha1Var instanceof bh1 ? bh1.c((bh1) ha1Var, rh0Var, 0, null, 6) : new a50(ha1Var, rh0Var, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + rh0Var).toString());
    }

    public static final x30 I(ne0 ne0Var) {
        Unsafe unsafe;
        x30 x30Var;
        x30 x30Var2;
        if (!(ne0Var instanceof qw0)) {
            return new x30(1, ne0Var);
        }
        qw0 qw0Var = (qw0) ne0Var;
        m04 m04Var = e44.b;
        long j = qw0.v;
        loop0: while (true) {
            unsafe = cq.a;
            Object objectVolatile = unsafe.getObjectVolatile(qw0Var, j);
            x30Var = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(qw0Var, j, m04Var);
                x30Var2 = null;
                break;
            }
            if (objectVolatile instanceof x30) {
                do {
                    unsafe = cq.a;
                    if (unsafe.compareAndSwapObject(qw0Var, qw0.v, objectVolatile, m04Var)) {
                        x30Var2 = (x30) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(qw0Var, j) == objectVolatile);
            } else if (objectVolatile != m04Var && !(objectVolatile instanceof Throwable)) {
                kp.l(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (x30Var2 != null) {
            long j2 = x30.w;
            Object objectVolatile2 = unsafe.getObjectVolatile(x30Var2, j2);
            if (!(objectVolatile2 instanceof r90) || ((r90) objectVolatile2).d == null) {
                unsafe.putIntVolatile(x30Var2, x30.u, 536870911);
                unsafe.putObjectVolatile(x30Var2, j2, w2.o);
                x30Var = x30Var2;
            } else {
                x30Var2.q();
            }
            if (x30Var != null) {
                return x30Var;
            }
        }
        return new x30(2, ne0Var);
    }

    public static final void J(rh0 rh0Var, Throwable th) {
        if (th instanceof pw0) {
            th = ((pw0) th).o;
        }
        try {
            uh0 uh0Var = (uh0) rh0Var.q(g70.E);
            if (uh0Var != null) {
                uh0Var.r(rh0Var, th);
            } else {
                dt6.a(rh0Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                aw6.a(runtimeException, th);
                th = runtimeException;
            }
            dt6.a(rh0Var, th);
        }
    }

    public static final void M(wa4 wa4Var) {
        x92.X(wa4Var).G();
    }

    public static final boolean N(gl2 gl2Var) {
        if (gl2Var.v == null) {
            return false;
        }
        gl2 u = gl2Var.u();
        return (u != null ? u.v : null) == null || gl2Var.U.b;
    }

    public static final boolean O(m44 m44Var) {
        long j = m44Var.e;
        return (j >>> 32) == (4294967295L & j) && j == m44Var.f && j == m44Var.g && j == m44Var.h;
    }

    public static fo1 P(ih1 ih1Var) {
        return fo1.a(c0(ip1.c, ip1.f, ip1.g, 0.0f, ih1Var), 0L, d0(ih1Var) == ri1.q ? 0.09f : 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ip1.u, ip1.t, null, 0.0f, 0.0f, null, 0L, 1023997);
    }

    public static fo1 Q(float f2, ih1 ih1Var, int i, int i2) {
        float f3 = (i2 & 1) != 0 ? 0.03f : f2;
        fo1 c0 = c0(ip1.c, 0.0f, 0.0f, 0.0f, ih1Var);
        long j = b80.b;
        long j2 = ip1.s;
        return fo1.a(c0, j, f3, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, j2, j2, null, 0.0f, 0.0f, wl1.o, 0L, 761084);
    }

    public static final g53 R(g53 g53Var, si1 si1Var, xn1 xn1Var, fo1 fo1Var, cl1 cl1Var, dn1 dn1Var) {
        g53Var.getClass();
        si1Var.getClass();
        xn1Var.getClass();
        fo1Var.getClass();
        return g53Var.f(new os2(new jh4(xn1Var), si1Var, fo1Var, cl1Var, dn1Var));
    }

    public static fo1 S(ih1 ih1Var) {
        return c0(ip1.c, ip1.d, ip1.e, ip1.l, ih1Var);
    }

    public static final iq3 T(yy0 yy0Var, pg1 pg1Var, ih1 ih1Var, int i) {
        yy0Var.getClass();
        pg1Var.getClass();
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (P == obj) {
            P = new iq3();
            ih1Var.m0(P);
        }
        iq3 iq3Var = (iq3) P;
        float e2 = ((x75) ih1Var.j(qc0.t)).e();
        w83 F = ux5.F(pg1Var, ih1Var);
        Object value = iq3Var.a.getValue();
        boolean h = ih1Var.h(value) | ((((i & 14) ^ 6) > 4 && ih1Var.f(yy0Var)) || (i & 6) == 4) | ih1Var.c(e2) | ih1Var.f(F);
        Object P2 = ih1Var.P();
        if (h || P2 == obj) {
            Object lq3Var = new lq3(value, yy0Var, iq3Var, e2, F, null);
            ih1Var.m0(lq3Var);
            P2 = lq3Var;
        }
        kp0.n((pg1) P2, ih1Var, value);
        return iq3Var;
    }

    public static final View U(fr0 fr0Var) {
        if (!((f53) fr0Var).o.B) {
            h72.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) jl2.a(x92.X(fr0Var));
    }

    public static int V(double d2) {
        if (Double.isNaN(d2)) {
            kp.q("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int W(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        kp.q("Cannot round NaN value.");
        return 0;
    }

    public static long X(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        kp.q("Cannot round NaN value.");
        return 0L;
    }

    public static final g53 Y(g53 g53Var, yf yfVar, boolean z) {
        t41 t41Var;
        u51 u51Var;
        g53 b2;
        g53Var.getClass();
        if (yfVar == null) {
            return g53Var;
        }
        if (z) {
            t41Var = k16.c();
        } else {
            lm4 c2 = to.c();
            b71 b71Var = new b71((byte) 19);
            n35 n35Var = o41.a;
            t41Var = new t41(new z15((d61) null, new yh4(new n41(b71Var, (byte) 1), c2), (t40) null, (s64) null, (LinkedHashMap) null, 125));
        }
        if (z) {
            u51Var = k16.d();
        } else {
            lm4 d2 = to.d();
            b71 b71Var2 = new b71((byte) 20);
            n35 n35Var2 = o41.a;
            u51Var = new u51(new z15((d61) null, new yh4(new n41(b71Var2, (byte) 3), d2), (t40) null, (s64) null, (LinkedHashMap) null, 125));
        }
        b2 = yfVar.b(g53Var, t41Var, u51Var);
        return b2;
    }

    public static fo1 Z(ih1 ih1Var) {
        return fo1.a(c0(ip1.c, ip1.d, ip1.e, 0.0f, ih1Var), 0L, d0(ih1Var) == ri1.q ? 0.35f : 0.52f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, wl1.o, yi1.c, 262141);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(defpackage.yw3 r11, defpackage.ab0 r12, defpackage.ih1 r13, int r14) {
        /*
            r0 = -149765515(0xfffffffff712c275, float:-2.9766383E33)
            r13.e0(r0)
            c92 r0 = r13.x
            to3 r1 = r13.l()
            r2 = 201(0xc9, float:2.82E-43)
            cg3 r3 = defpackage.cc0.b
            r13.a0(r2, r3)
            java.lang.Object r2 = r13.P()
            g70 r3 = defpackage.yb0.a
            boolean r3 = defpackage.x92.j(r2, r3)
            r4 = 0
            if (r3 == 0) goto L22
            r2 = r4
            goto L27
        L22:
            r2.getClass()
            f65 r2 = (defpackage.f65) r2
        L27:
            ww3 r3 = r11.a
            f65 r5 = r3.d(r11, r2)
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L36
            r13.m0(r5)
        L36:
            boolean r6 = r13.S
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L4e
            boolean r2 = r11.g
            if (r2 != 0) goto L46
            boolean r2 = r1.containsKey(r3)
            if (r2 != 0) goto L4a
        L46:
            to3 r1 = r1.h(r3, r5)
        L4a:
            r13.J = r7
        L4c:
            r2 = r8
            goto L89
        L4e:
            bi4 r6 = r13.G
            int r9 = r6.g
            int[] r10 = r6.b
            java.lang.Object r6 = r6.b(r10, r9)
            r6.getClass()
            to3 r6 = (defpackage.to3) r6
            boolean r9 = r13.E()
            if (r9 == 0) goto L65
            if (r2 != 0) goto L70
        L65:
            boolean r9 = r11.g
            if (r9 != 0) goto L7e
            boolean r9 = r1.containsKey(r3)
            if (r9 != 0) goto L70
            goto L7e
        L70:
            if (r2 == 0) goto L77
            boolean r2 = r13.w
            if (r2 != 0) goto L77
            goto L7c
        L77:
            boolean r2 = r13.w
            if (r2 == 0) goto L7c
            goto L82
        L7c:
            r1 = r6
            goto L82
        L7e:
            to3 r1 = r1.h(r3, r5)
        L82:
            boolean r2 = r13.y
            if (r2 != 0) goto L88
            if (r6 == r1) goto L4c
        L88:
            r2 = r7
        L89:
            if (r2 == 0) goto L92
            boolean r3 = r13.S
            if (r3 != 0) goto L92
            r13.N(r1)
        L92:
            boolean r3 = r13.w
            r0.e(r3)
            r13.w = r2
            r13.K = r1
            r2 = 202(0xca, float:2.83E-43)
            cg3 r3 = defpackage.cc0.c
            r13.Y(r2, r8, r3, r1)
            int r1 = r14 >> 3
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.f(r13, r1)
            r13.q(r8)
            r13.q(r8)
            int r0 = r0.d()
            if (r0 == 0) goto Lba
            goto Lbb
        Lba:
            r7 = r8
        Lbb:
            r13.w = r7
            r13.K = r4
            ey3 r13 = r13.u()
            if (r13 == 0) goto Lcd
            f40 r0 = new f40
            r1 = 2
            r0.<init>(r11, r12, r14, r1)
            r13.d = r0
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b33.a(yw3, ab0, ih1, int):void");
    }

    public static fo1 a0(ih1 ih1Var) {
        return fo1.a(c0(ip1.c, 0.0f, 0.0f, 0.0f, ih1Var), 0L, 0.3f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, wl1.o, 0L, 785661);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(defpackage.yw3[] r10, defpackage.ab0 r11, defpackage.ih1 r12, int r13) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b33.b(yw3[], ab0, ih1, int):void");
    }

    public static u82 b0(w82 w82Var) {
        w82Var.getClass();
        return new u82(w82Var.o, w82Var.p, w82Var.q > 0 ? 2 : -2);
    }

    public static final void c(el1 el1Var, or2 or2Var, zf1 zf1Var, ih1 ih1Var, int i) {
        el1 el1Var2;
        or2 or2Var2;
        el1Var.getClass();
        or2Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(-619172569);
        int i2 = (ih1Var.h(or2Var) ? 32 : 16) | i;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            er2 h = ((br2) ih1Var.j(vt2.a)).h();
            w83 F = ux5.F(zf1Var, ih1Var);
            boolean h2 = ih1Var.h(h) | ih1Var.h(or2Var) | ih1Var.f(F);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                el1Var2 = el1Var;
                or2Var2 = or2Var;
                P = new t4((Object) h, (Object) or2Var2, (Object) el1Var2, (Object) F, (ne0) null, (byte) 0);
                ih1Var.m0(P);
            } else {
                el1Var2 = el1Var;
                or2Var2 = or2Var;
            }
            kp0.o(h, el1Var2, (pg1) P, ih1Var);
        } else {
            el1Var2 = el1Var;
            or2Var2 = or2Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q4((byte) 0, i, el1Var2, or2Var2, zf1Var);
        }
    }

    public static fo1 c0(float f2, float f3, float f4, float f5, ih1 ih1Var) {
        boolean z = x92.H(((o80) ih1Var.j(p80.a)).n) < 0.5f;
        float f6 = ip1.a;
        return new fo1(0.08f, f2, f3, f4, 1.35f, 0.5f, 0.5f, f5, z ? ip1.s : ip1.q, z ? ip1.t : ip1.r, 1016865);
    }

    public static final void d(yf yfVar, g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        Object c2;
        ih1Var.e0(-2033162167);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            float f2 = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var ? 0.48f : 0.2f;
            g70 g70Var = yb0.a;
            byte b2 = 6;
            if (yfVar == null) {
                ih1Var.d0(1989893125);
            } else {
                ih1Var.d0(1989928186);
                a25 c3 = yfVar.c();
                db0 db0Var = new db0((byte) 24);
                if (c3.g()) {
                    ih1Var.d0(1666827533);
                    ih1Var.q(false);
                    c2 = c3.c();
                } else {
                    ih1Var.d0(1666573488);
                    boolean f3 = ih1Var.f(c3);
                    c2 = ih1Var.P();
                    if (f3 || c2 == g70Var) {
                        xi4 x = x92.x();
                        bg1 e2 = x != null ? x.e() : null;
                        xi4 I = x92.I(x);
                        try {
                            Object c4 = c3.c();
                            x92.Z(x, I, e2);
                            ih1Var.m0(c4);
                            c2 = c4;
                        } catch (Throwable th) {
                            x92.Z(x, I, e2);
                            throw th;
                        }
                    }
                    ih1Var.q(false);
                }
                d41 d41Var = (d41) c2;
                ih1Var.d0(-322982623);
                d41 d41Var2 = d41.p;
                float f4 = d41Var == d41Var2 ? f2 : 0.0f;
                ih1Var.q(false);
                Float valueOf = Float.valueOf(f4);
                boolean f5 = ih1Var.f(c3);
                Object P = ih1Var.P();
                if (f5 || P == g70Var) {
                    P = mj4.b(new em1(c3, b2));
                    ih1Var.m0(P);
                }
                d41 d41Var3 = (d41) ((hn4) P).getValue();
                ih1Var.d0(-322982623);
                if (d41Var3 != d41Var2) {
                    f2 = 0.0f;
                }
                ih1Var.q(false);
                Float valueOf2 = Float.valueOf(f2);
                boolean f6 = ih1Var.f(c3);
                Object P2 = ih1Var.P();
                if (f6 || P2 == g70Var) {
                    P2 = mj4.b(new em1(c3, (byte) 7));
                    ih1Var.m0(P2);
                }
                f2 = ((Number) pk4.c(c3, valueOf, valueOf2, (j81) db0Var.e(((hn4) P2).getValue(), ih1Var, 0), ih1Var).getValue()).floatValue();
            }
            ih1Var.q(false);
            c81 c81Var = th4.c;
            boolean c5 = ih1Var.c(f2);
            Object P3 = ih1Var.P();
            if (c5 || P3 == g70Var) {
                P3 = new gl(f2, b2);
                ih1Var.m0(P3);
            }
            wz.a(d7.p(c81Var, (bg1) P3), ih1Var, 0);
            g53Var = d53.a;
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tg(yfVar, g53Var, i, (byte) 8);
        }
    }

    public static ri1 d0(ih1 ih1Var) {
        return x92.H(((o80) ih1Var.j(p80.a)).n) < 0.5f ? ri1.q : ri1.p;
    }

    public static final void e(final Object obj, g53 g53Var, boolean z, final ab0 ab0Var, ih1 ih1Var, final int i, final int i2) {
        int i3;
        final g53 g53Var2;
        final boolean z2;
        ih1Var.e0(-804748190);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ih1Var.f(obj) : ih1Var.h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ih1Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                g53Var = d53.a;
            }
            g53 g53Var3 = g53Var;
            boolean z3 = i5 != 0 ? false : z;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(obj);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            if (obj != null) {
                w83Var.setValue(obj);
            }
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new x83(Boolean.valueOf((obj == null || z3) ? false : true));
                ih1Var.m0(P2);
            }
            x83 x83Var = (x83) P2;
            x83Var.c.setValue(Boolean.valueOf(obj != null));
            e44.b(x83Var, g53Var3, t41.b, u51.b, null, d7.I(839602826, new bn1(w83Var, ab0Var, b2), ih1Var), ih1Var, 196608 | (i3 & 112));
            z2 = z3;
            g53Var2 = g53Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            z2 = z;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: cn1
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    b33.e(obj, g53Var2, z2, ab0Var, (ih1) obj2, e44.Z(i | 1), i2);
                    return t45.a;
                }
            };
        }
    }

    public static final long[] e0(List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = or4.l0(((b80) list.get(i)).a);
        }
        return jArr;
    }

    public static final void f(final boolean z, g53 g53Var, boolean z2, final ab0 ab0Var, ih1 ih1Var, final int i, final int i2) {
        int i3;
        final g53 g53Var2;
        final boolean z3;
        ih1Var.e0(-55592659);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i3 = (ih1Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ih1Var.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                g53Var = d53.a;
            }
            g53 g53Var3 = g53Var;
            boolean z4 = i5 != 0 ? false : z2;
            e(z ? t45.a : null, g53Var3, z4, d7.I(-225625007, new fa(ab0Var, b2), ih1Var), ih1Var, (i3 & 112) | 3072 | (i3 & 896), 0);
            g53Var2 = g53Var3;
            z3 = z4;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            z3 = z2;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: an1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    b33.f(z, g53Var2, z3, ab0Var, (ih1) obj, e44.Z(i | 1), i2);
                    return t45.a;
                }
            };
        }
    }

    public static String f0(long j) {
        return F(j, 12884901888L) ? "Rgb" : F(j, 12884901889L) ? "Xyz" : F(j, 12884901890L) ? "Lab" : F(j, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static final void g(Object obj, br2 br2Var, bg1 bg1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(1220373486);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                br2Var = (br2) ih1Var.j(vt2.a);
            } else {
                ih1Var.X();
            }
            int i3 = i2 & (-113);
            ih1Var.r();
            boolean f2 = ih1Var.f(obj) | ih1Var.f(br2Var);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new fr2(br2Var.h());
                ih1Var.m0(P);
            }
            h(br2Var, (fr2) P, bg1Var, ih1Var, i3 & 896);
        } else {
            ih1Var.X();
        }
        br2 br2Var2 = br2Var;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vq2(obj, br2Var2, bg1Var, i, (byte) 0);
        }
    }

    public static w82 g0(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new w82(i, i2 - 1, 1);
        }
        w82 w82Var = w82.r;
        return w82.r;
    }

    public static final void h(br2 br2Var, fr2 fr2Var, bg1 bg1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(912823238);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(br2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(fr2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            boolean h = ih1Var.h(fr2Var) | ((i2 & 896) == 256) | ih1Var.h(br2Var);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                P = new o4(br2Var, fr2Var, bg1Var, b2);
                ih1Var.m0(P);
            }
            kp0.j(br2Var, fr2Var, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 4, i, (Object) br2Var, (Object) fr2Var, (Object) bg1Var);
        }
    }

    public static final void h0(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            kp.q("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            kp.q("colors and colorStops arguments must have equal length.");
        }
    }

    public static final void i(final Boolean bool, final Object obj, br2 br2Var, final bg1 bg1Var, ih1 ih1Var, final int i) {
        int i2;
        ih1Var.e0(696924721);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                br2Var = (br2) ih1Var.j(vt2.a);
            } else {
                ih1Var.X();
            }
            int i3 = i2 & (-897);
            ih1Var.r();
            boolean f2 = ih1Var.f(bool) | ih1Var.f(obj) | ih1Var.f(br2Var);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new jr2(br2Var.h());
                ih1Var.m0(P);
            }
            k(br2Var, (jr2) P, bg1Var, ih1Var, (i3 >> 3) & 896);
        } else {
            ih1Var.X();
        }
        final br2 br2Var2 = br2Var;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: wq2
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    b33.i(bool, obj, br2Var2, bg1Var, (ih1) obj2, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static fo1 i0(float f2, ih1 ih1Var, int i, int i2) {
        float f3 = (i2 & 1) != 0 ? 0.0f : f2;
        fo1 a2 = fo1.a(c0(0.0f, ip1.h, ip1.i, ip1.l, ih1Var), b80.b, 0.14f, 0.0f, 0.0f, 0.0f, 1.0f, 1.5f, ip1.j, 0.18f, 0.25f, 0.0f, 0.0f, 0.0f, 0L, 0L, dl1.o, 1.25f, 0.0f, wl1.p, 0L, 687132);
        float x = x(f3, 0.0f, 1.0f);
        return x == 0.0f ? a2 : fo1.a(a2, 0L, 0.0f, ip1.c * x, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, x92.G(yi1.b, yi1.c, x), 524283);
    }

    public static final void j(Object obj, br2 br2Var, bg1 bg1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-1408314671);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                br2Var = (br2) ih1Var.j(vt2.a);
            } else {
                ih1Var.X();
            }
            int i3 = i2 & (-113);
            ih1Var.r();
            boolean f2 = ih1Var.f(obj) | ih1Var.f(br2Var);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new jr2(br2Var.h());
                ih1Var.m0(P);
            }
            k(br2Var, (jr2) P, bg1Var, ih1Var, i3 & 896);
        } else {
            ih1Var.X();
        }
        br2 br2Var2 = br2Var;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vq2(obj, br2Var2, bg1Var, i, (byte) 1);
        }
    }

    public static final void k(br2 br2Var, jr2 jr2Var, bg1 bg1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(228371534);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(br2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(jr2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            boolean h = ih1Var.h(jr2Var) | ((i2 & 896) == 256) | ih1Var.h(br2Var);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                P = new o4(br2Var, jr2Var, bg1Var, (byte) 3);
                ih1Var.m0(P);
            }
            kp0.j(br2Var, jr2Var, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 5, i, (Object) br2Var, (Object) jr2Var, (Object) bg1Var);
        }
    }

    public static final m44 l(float f2, float f3, float f4, float f5, long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat2));
        return new m44(f2, f3, f4, f5, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits);
    }

    public static final void m(el1 el1Var, or2 or2Var, mo1 mo1Var, ih1 ih1Var, int i) {
        int i2;
        el1Var.getClass();
        or2Var.getClass();
        ih1Var.e0(-619622619);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(el1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(or2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.d(mo1Var.ordinal()) ? 256 : 128;
        }
        byte b2 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) ih1Var.j(e7.b);
            Object h = ((br2) ih1Var.j(vt2.a)).h();
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = ru3.f(0, ih1Var);
            }
            qm3 qm3Var = (qm3) P;
            boolean h2 = ih1Var.h(h) | ih1Var.h(context);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj) {
                P2 = new o4(context, h, qm3Var, b2);
                ih1Var.m0(P2);
            }
            kp0.j(context, h, (bg1) P2, ih1Var);
            Integer valueOf = Integer.valueOf(qm3Var.h());
            boolean h3 = ((i2 & 896) == 256) | ih1Var.h(context) | ih1Var.h(or2Var) | ((i2 & 14) == 4);
            Object P3 = ih1Var.P();
            if (h3 || P3 == obj) {
                Object w4Var = new w4(context, mo1Var, or2Var, el1Var, qm3Var, null);
                ih1Var.m0(w4Var);
                P3 = w4Var;
            }
            kp0.n((pg1) P3, ih1Var, valueOf);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 0, i, (Object) el1Var, (Object) or2Var, (Object) mo1Var);
        }
    }

    public static final g53 n(yf yfVar, boolean z) {
        u51 d2;
        g53 b2;
        d53 d53Var = d53.a;
        if (yfVar == null) {
            return d53Var;
        }
        t41 c2 = z ? k16.c() : o41.e(1.2f, to.a()).a(o41.c(to.a(), 2));
        if (z) {
            d2 = k16.d();
        } else {
            qk0 qk0Var = to.a;
            d2 = o41.d(or4.c0(1.0f, 500.0f, null, 4), 2);
        }
        b2 = yfVar.b(d53Var, c2, d2);
        return b2;
    }

    public static g53 o(g53 g53Var, kf4 kf4Var, pf4 pf4Var, int i) {
        if ((i & 2) != 0) {
            pf4Var = e44.c;
        }
        return g53Var.f(new tw(0L, kf4Var, pf4Var, 1));
    }

    public static final g53 p(g53 g53Var, long j, pf4 pf4Var) {
        return g53Var.f(new tw(j, null, pf4Var, 2));
    }

    public static final int q(int i, z83 z83Var) {
        int i2 = z83Var.q - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = z83Var.o;
            int i5 = ((n92) objArr[i4]).a;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((n92) objArr[i3]).a) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static ha1 s(ha1 ha1Var, int i) {
        b10 b10Var;
        if (i < 0 && i != -2 && i != -1) {
            k64.a(ru3.j(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            b10Var = b10.p;
        } else {
            b10Var = b10.o;
        }
        int i2 = i;
        b10 b10Var2 = b10Var;
        return ha1Var instanceof bh1 ? bh1.c((bh1) ha1Var, null, i2, b10Var2, 1) : new a50(ha1Var, null, i2, b10Var2, 2);
    }

    public static final void u(AutoCloseable autoCloseable, Throwable th) {
        boolean isTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    nt4.d(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    aw6.a(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else {
                    kp.k();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static Comparable v(ey0 ey0Var, ey0 ey0Var2) {
        return ey0Var.compareTo(ey0Var2) < 0 ? ey0Var2 : ey0Var;
    }

    public static double w(double d2, double d3, double d4) {
        if (d3 <= d4) {
            return d2 < d3 ? d3 : d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    public static float x(float f2, float f3, float f4) {
        if (f3 <= f4) {
            return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int y(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long z(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public abstract String D();

    public void K(b54 b54Var, Iterable iterable) {
        if (iterable == null) {
            return;
        }
        i54 E = b54Var.E(D());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    r(E, obj);
                    E.A();
                    E.reset();
                }
            }
            u(E, null);
        } finally {
        }
    }

    public void L(b54 b54Var, Object obj) {
        i54 E = b54Var.E(D());
        try {
            r(E, obj);
            E.A();
            u(E, null);
        } finally {
        }
    }

    public abstract void r(i54 i54Var, Object obj);

    public void t() {
    }
}
