package defpackage;

import android.database.SQLException;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.function.DoubleUnaryOperator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class or4 {
    public static final o63 d;
    public static final za6 e;
    public static final Object[] a = new Object[0];
    public static final Class[] b = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final ut2 c = new ut2(6);
    public static final g70 f = new g70(21);
    public static final Object g = new Object();
    public static final z25 h = new z25(19);
    public static final z25 i = new z25(20);
    public static final z25 j = new z25(21);
    public static final z25 k = new z25(22);

    static {
        byte b2 = 20;
        d = new o63(b2);
        e = new za6(b2);
    }

    public static final g53 A(g53 g53Var, dn1 dn1Var) {
        g53Var.getClass();
        dn1Var.getClass();
        return n63.C(tq4.a(g53Var, dn1Var, new f8(dn1Var, (byte) 2)), new e6(dn1Var, (byte) 6));
    }

    public static final void B(r12 r12Var, qt2 qt2Var, float f2, float f3) {
        float f4 = (int) (((b92) r12Var.a.getValue()).a >> 32);
        float f5 = (int) (((b92) r12Var.a.getValue()).a & 4294967295L);
        mw mwVar = new mw(qt2Var.d, qt2Var.c.a(r12Var.e.h()), d7.v((Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32)), (((float) Math.hypot(Float.intBitsToFloat((int) (r1 >> 32)) / 2.0f, Float.intBitsToFloat((int) (r1 & 4294967295L)) / 2.0f)) + f3) * f2, f3, ((Boolean) r12Var.h.getValue()).booleanValue(), f2);
        f95 d2 = r12Var.d();
        if (d2 != null) {
            d2.d.setValue(mwVar);
        }
    }

    public static final g53 C(g53 g53Var) {
        return g53Var.f(new jr4(j));
    }

    public static a72 D(m35 m35Var, v04 v04Var, int i2) {
        if ((i2 & 2) != 0) {
            v04Var = v04.o;
        }
        return new a72(m35Var, v04Var, ef6.a(0));
    }

    public static final void E(ih1 ih1Var, pg1 pg1Var) {
        pg1Var.getClass();
        o35.l(2, pg1Var);
        pg1Var.f(ih1Var, 1);
    }

    public static gx0 F(yb2 yb2Var, bc2 bc2Var) {
        return yb2Var instanceof fc2 ? ((fc2) yb2Var).V(true, bc2Var) : yb2Var.B(bc2Var.m(), true, new ql0(bc2Var));
    }

    public static final boolean G(rh0 rh0Var) {
        yb2 yb2Var = (yb2) rh0Var.q(c53.x);
        if (yb2Var != null) {
            return yb2Var.b();
        }
        return true;
    }

    public static boolean H(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static Comparable I(ey0 ey0Var, ey0 ey0Var2) {
        return ey0Var.compareTo(ey0Var2) >= 0 ? ey0Var : ey0Var2;
    }

    public static Comparable J(ey0 ey0Var, Comparable comparable) {
        return ey0Var.compareTo(comparable) <= 0 ? ey0Var : comparable;
    }

    public static final g53 K(g53 g53Var) {
        return g53Var.f(new jr4(k));
    }

    public static hq0 L(tl3 tl3Var, li3 li3Var, ih1 ih1Var, int i2) {
        pk2 pk2Var = (pk2) ih1Var.j(qc0.n);
        boolean d2 = ((((i2 & 14) ^ 6) > 4 && ih1Var.f(tl3Var)) || (i2 & 6) == 4) | ih1Var.d(pk2Var.ordinal());
        Object P = ih1Var.P();
        if (d2 || P == yb0.a) {
            P = new hq0(tl3Var, li3Var, pk2Var);
            ih1Var.m0(P);
        }
        return (hq0) P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r10 == r7) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object M(defpackage.c44 r8, defpackage.bg1 r9, defpackage.pe0 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.an0
            if (r0 == 0) goto L13
            r0 = r10
            an0 r0 = (defpackage.an0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            an0 r0 = new an0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.t
            int r1 = r0.u
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            bi0 r7 = defpackage.bi0.o
            if (r1 == 0) goto L4a
            if (r1 == r5) goto L46
            if (r1 == r4) goto L42
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            defpackage.u42.R(r10)
            return r10
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return r6
        L37:
            rq4 r8 = r0.s
            r9 = r8
            bg1 r9 = (defpackage.bg1) r9
            c44 r8 = r0.r
            defpackage.u42.R(r10)
            goto L94
        L42:
            defpackage.u42.R(r10)
            return r10
        L46:
            defpackage.u42.R(r10)
            return r10
        L4a:
            defpackage.u42.R(r10)
            boolean r10 = r8.g()
            r1 = 0
            if (r10 == 0) goto L63
            dn0 r10 = new dn0
            r10.<init>(r8, r9, r6, r1)
            r0.u = r5
            java.lang.Object r8 = defpackage.e44.b0(r0, r10, r8)
            if (r8 != r7) goto L62
            goto La7
        L62:
            return r8
        L63:
            boolean r10 = r8.g()
            if (r10 == 0) goto L84
            boolean r10 = r8.i()
            if (r10 == 0) goto L84
            boolean r10 = r8.h()
            if (r10 == 0) goto L84
            en0 r10 = new en0
            r10.<init>(r6, r9, r8)
            r0.u = r4
            java.lang.Object r8 = r8.j(r1, r10, r0)
            if (r8 != r7) goto L83
            goto La7
        L83:
            return r8
        L84:
            r0.r = r8
            r10 = r9
            rq4 r10 = (defpackage.rq4) r10
            r0.s = r10
            r0.u = r3
            rh0 r10 = v(r8, r5, r0)
            if (r10 != r7) goto L94
            goto La7
        L94:
            rh0 r10 = (defpackage.rh0) r10
            n r1 = new n
            r1.<init>(r6, r9, r8)
            r0.r = r6
            r0.s = r6
            r0.u = r2
            java.lang.Object r8 = defpackage.kp0.Z(r10, r1, r0)
            if (r8 != r7) goto La8
        La7:
            return r7
        La8:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or4.M(c44, bg1, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object N(defpackage.ne0 r14, defpackage.bg1 r15, defpackage.c44 r16, boolean r17, boolean r18) {
        /*
            boolean r0 = r14 instanceof defpackage.gn0
            if (r0 == 0) goto L14
            r0 = r14
            gn0 r0 = (defpackage.gn0) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.w = r1
        L12:
            r14 = r0
            goto L1a
        L14:
            gn0 r0 = new gn0
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r0 = r14.v
            int r1 = r14.w
            r2 = 0
            r3 = 3
            r4 = 2
            r6 = 1
            bi0 r7 = defpackage.bi0.o
            if (r1 == 0) goto L4a
            if (r1 == r6) goto L46
            if (r1 == r4) goto L36
            if (r1 != r3) goto L30
            defpackage.u42.R(r0)
            return r0
        L30:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r14)
            return r2
        L36:
            boolean r1 = r14.u
            boolean r4 = r14.t
            bg1 r5 = r14.s
            c44 r6 = r14.r
            defpackage.u42.R(r0)
            r12 = r4
            r10 = r5
            r11 = r6
        L44:
            r13 = r1
            goto L94
        L46:
            defpackage.u42.R(r0)
            return r0
        L4a:
            defpackage.u42.R(r0)
            boolean r0 = r16.g()
            if (r0 == 0) goto L78
            boolean r0 = r16.i()
            if (r0 == 0) goto L78
            boolean r0 = r16.h()
            if (r0 == 0) goto L78
            hn0 r0 = new hn0
            r1 = 0
            r2 = r15
            r3 = r16
            r5 = r17
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r0
            r0 = r3
            r14.w = r6
            java.lang.Object r14 = r0.j(r5, r1, r14)
            if (r14 != r7) goto L77
            goto La8
        L77:
            return r14
        L78:
            r0 = r16
            r5 = r17
            r1 = r18
            r14.r = r0
            r14.s = r15
            r14.t = r5
            r14.u = r1
            r14.w = r4
            rh0 r4 = v(r0, r1, r14)
            if (r4 != r7) goto L8f
            goto La8
        L8f:
            r10 = r15
            r11 = r0
            r0 = r4
            r12 = r5
            goto L44
        L94:
            rh0 r0 = (defpackage.rh0) r0
            fn0 r8 = new fn0
            r9 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r14.r = r2
            r14.s = r2
            r14.w = r3
            java.lang.Object r14 = defpackage.kp0.Z(r0, r8, r14)
            if (r14 != r7) goto La9
        La8:
            return r7
        La9:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or4.N(ne0, bg1, c44, boolean, boolean):java.lang.Object");
    }

    public static final w83 O(pg1 pg1Var, ih1 ih1Var, Object obj) {
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = ux5.x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        boolean h2 = ih1Var.h(pg1Var);
        Object P2 = ih1Var.P();
        if (h2 || P2 == g70Var) {
            P2 = new nj4(pg1Var, w83Var, null, (byte) 0);
            ih1Var.m0(P2);
        }
        kp0.n((pg1) P2, ih1Var, t45.a);
        return w83Var;
    }

    public static final w83 P(Object obj, Object obj2, pg1 pg1Var, ih1 ih1Var, int i2) {
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = ux5.x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        boolean h2 = ih1Var.h(pg1Var);
        Object P2 = ih1Var.P();
        if (h2 || P2 == g70Var) {
            P2 = new nj4(pg1Var, w83Var, null, (byte) 1);
            ih1Var.m0(P2);
        }
        kp0.n((pg1) P2, ih1Var, obj2);
        return w83Var;
    }

    public static final w83 Q(Object obj, Object obj2, Object obj3, pg1 pg1Var, ih1 ih1Var, int i2) {
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = ux5.x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        boolean h2 = ih1Var.h(pg1Var);
        Object P2 = ih1Var.P();
        if (h2 || P2 == g70Var) {
            P2 = new nj4(pg1Var, w83Var, null, (byte) 2);
            ih1Var.m0(P2);
        }
        kp0.o(obj2, obj3, (pg1) P2, ih1Var);
        return w83Var;
    }

    public static final w83 R(Object obj, Object obj2, Object obj3, Object obj4, pg1 pg1Var, ih1 ih1Var, int i2) {
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = ux5.x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        boolean h2 = ih1Var.h(pg1Var);
        Object P2 = ih1Var.P();
        if (h2 || P2 == g70Var) {
            P2 = new oj4(pg1Var, w83Var, null, (byte) 0);
            ih1Var.m0(P2);
        }
        kp0.p(obj2, obj3, obj4, (pg1) P2, ih1Var);
        return w83Var;
    }

    public static final w83 S(Object obj, Object[] objArr, pg1 pg1Var, ih1 ih1Var) {
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = ux5.x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        boolean h2 = ih1Var.h(pg1Var);
        Object P2 = ih1Var.P();
        if (h2 || P2 == g70Var) {
            P2 = new nj4(pg1Var, w83Var, null, (byte) 3);
            ih1Var.m0(P2);
        }
        kp0.q(copyOf, (pg1) P2, ih1Var);
        return w83Var;
    }

    public static final dn1 T(u73 u73Var, ih1 ih1Var) {
        u73Var.getClass();
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = new dn1(false);
            ih1Var.m0(P);
        }
        dn1 dn1Var = (dn1) P;
        Object P2 = ih1Var.P();
        if (P2 == g70Var) {
            P2 = new p(u73Var, dn1Var, null, (byte) 11);
            ih1Var.m0(P2);
        }
        kp0.o(u73Var, dn1Var, (pg1) P2, ih1Var);
        return dn1Var;
    }

    public static final r12 U(la5 la5Var, boolean z, ih1 ih1Var, int i2) {
        la5Var.getClass();
        if ((i2 & 2) != 0) {
            z = false;
        }
        return V(la5Var, la5Var.k, z, ih1Var, 8);
    }

    public static final r12 V(la5 la5Var, ha1 ha1Var, boolean z, ih1 ih1Var, int i2) {
        boolean f2 = ih1Var.f(la5Var) | ih1Var.f(ha1Var);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (f2 || P == obj) {
            P = new r12();
            ih1Var.m0(P);
        }
        r12 r12Var = (r12) P;
        float b2 = ((tu0) ih1Var.j(qc0.h)).b();
        Float valueOf = Float.valueOf(b2);
        boolean h2 = ((((i2 & 896) ^ 384) > 256 && ih1Var.g(z)) || (i2 & 384) == 256) | ih1Var.h(ha1Var) | ih1Var.f(r12Var) | ih1Var.h(la5Var) | ih1Var.c(b2);
        Object P2 = ih1Var.P();
        if (h2 || P2 == obj) {
            Object y12Var = new y12(ha1Var, r12Var, la5Var, z, b2, null);
            ih1Var.m0(y12Var);
            P2 = y12Var;
        }
        kp0.o(r12Var, valueOf, (pg1) P2, ih1Var);
        return r12Var;
    }

    public static void W(g70 g70Var) {
        kn4 kn4Var;
        zp3 zp3Var;
        zp3 zp3Var2;
        do {
            kn4Var = ly3.z;
            zp3Var = (zp3) kn4Var.getValue();
            vo3 vo3Var = zp3Var.q;
            ms2 ms2Var = (ms2) vo3Var.get(g70Var);
            if (ms2Var == null) {
                zp3Var2 = zp3Var;
            } else {
                Object obj = ms2Var.a;
                Object obj2 = ms2Var.b;
                r25 r25Var = vo3Var.o;
                r25 v = r25Var.v(g70Var != null ? g70Var.hashCode() : 0, 0, g70Var);
                if (r25Var != v) {
                    vo3Var = v == null ? vo3.q : new vo3(v, vo3Var.p - 1);
                }
                za6 za6Var = za6.q;
                if (obj != za6Var) {
                    Object obj3 = vo3Var.get(obj);
                    obj3.getClass();
                    vo3Var = vo3Var.g(obj, new ms2(((ms2) obj3).a, obj2));
                }
                if (obj2 != za6Var) {
                    Object obj4 = vo3Var.get(obj2);
                    obj4.getClass();
                    vo3Var = vo3Var.g(obj2, new ms2(obj, ((ms2) obj4).b));
                }
                Object obj5 = obj != za6Var ? zp3Var.o : obj2;
                if (obj2 != za6Var) {
                    obj = zp3Var.p;
                }
                zp3Var2 = new zp3(obj5, obj, vo3Var);
            }
            if (zp3Var == zp3Var2) {
                return;
            }
        } while (!kn4Var.i(zp3Var, zp3Var2));
    }

    public static final void X(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Y(defpackage.r12 r10, defpackage.qt2 r11, boolean r12, float r13, defpackage.pe0 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.z12
            if (r0 == 0) goto L14
            r0 = r14
            z12 r0 = (defpackage.z12) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.t = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            z12 r0 = new z12
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.s
            int r0 = r6.t
            r1 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            if (r0 == 0) goto L35
            if (r0 != r1) goto L2f
            r12 r10 = r6.r
            defpackage.u42.R(r14)     // Catch: java.lang.Throwable -> L2c
            goto L7d
        L2c:
            r0 = move-exception
            r11 = r0
            goto L97
        L2f:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r10)
            return r9
        L35:
            defpackage.u42.R(r14)
            tm3 r14 = r10.f
            r14.setValue(r11)
            pm3 r14 = r10.g
            r0 = 0
            r14.i(r0)
            tm3 r14 = r10.h
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r14.setValue(r2)
            B(r10, r11, r0, r13)
            re r14 = defpackage.u42.a(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Float r2 = new java.lang.Float     // Catch: java.lang.Throwable -> L2c
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L2c
            if (r12 == 0) goto L5d
            r12 = 300(0x12c, float:4.2E-43)
            goto L5f
        L5d:
            r12 = 900(0x384, float:1.261E-42)
        L5f:
            qk0 r0 = defpackage.d21.a     // Catch: java.lang.Throwable -> L2c
            r3 = 2
            r4 = 0
            m35 r3 = m0(r12, r4, r0, r3)     // Catch: java.lang.Throwable -> L2c
            r7 r5 = new r7     // Catch: java.lang.Throwable -> L2c
            r12 = 3
            r5.<init>(r10, r11, r13, r12)     // Catch: java.lang.Throwable -> L2c
            r6.r = r10     // Catch: java.lang.Throwable -> L2c
            r6.t = r1     // Catch: java.lang.Throwable -> L2c
            r4 = 0
            r7 = 4
            r1 = r14
            java.lang.Object r14 = defpackage.re.a(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2c
            bi0 r11 = defpackage.bi0.o
            if (r14 != r11) goto L7d
            return r11
        L7d:
            dg r14 = (defpackage.dg) r14     // Catch: java.lang.Throwable -> L2c
            pm3 r11 = r10.g
            r11.i(r8)
            tm3 r11 = r10.f
            r11.setValue(r9)
            f95 r10 = r10.d()
            if (r10 == 0) goto L94
            tm3 r10 = r10.d
            r10.setValue(r9)
        L94:
            t45 r10 = defpackage.t45.a
            return r10
        L97:
            pm3 r12 = r10.g
            r12.i(r8)
            tm3 r12 = r10.f
            r12.setValue(r9)
            f95 r10 = r10.d()
            if (r10 == 0) goto Lac
            tm3 r10 = r10.d
            r10.setValue(r9)
        Lac:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or4.Y(r12, qt2, boolean, float, pe0):java.lang.Object");
    }

    public static final g53 Z(g53 g53Var) {
        return g53Var.f(new jr4(h));
    }

    public static final long a(float f2, float f3) {
        return (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final boolean a0(vj3 vj3Var, vj3 vj3Var2) {
        return vj3.a(vj3Var, 0).equals(vj3.a(vj3Var2, 0));
    }

    public static z8 b(int i2, int i3, int i4, int i5) {
        ColorSpace colorSpace;
        g34 g34Var;
        byte b2;
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace rgb;
        ColorSpace a2;
        int i6 = (i5 & 4) != 0 ? 0 : i4;
        g34 g34Var2 = s80.e;
        u42.S(i6);
        Bitmap.Config S = u42.S(i6);
        if (x92.j(g34Var2, g34Var2)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (x92.j(g34Var2, s80.q)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (x92.j(g34Var2, s80.r)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (x92.j(g34Var2, s80.o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (x92.j(g34Var2, s80.j)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (x92.j(g34Var2, s80.i)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (x92.j(g34Var2, s80.t)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (x92.j(g34Var2, s80.s)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (x92.j(g34Var2, s80.k)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (x92.j(g34Var2, s80.l)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (x92.j(g34Var2, s80.g)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (x92.j(g34Var2, s80.h)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (x92.j(g34Var2, s80.f)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (x92.j(g34Var2, s80.m)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (x92.j(g34Var2, s80.p)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!x92.j(g34Var2, s80.n)) {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 34 && (a2 = kr6.a(g34Var2)) != null) {
                    rgb = a2;
                } else if (i7 < 36 || (colorSpace = nr6.a(g34Var2)) == null) {
                    if (g34Var2 != null) {
                        String str = g34Var2.a;
                        float[] a3 = g34Var2.d.a();
                        m15 m15Var = g34Var2.g;
                        if (m15Var != null) {
                            g34Var = g34Var2;
                            b2 = 0;
                            transferParameters = new ColorSpace.Rgb.TransferParameters(m15Var.b, m15Var.c, m15Var.d, m15Var.e, m15Var.f, m15Var.g, m15Var.a);
                        } else {
                            g34Var = g34Var2;
                            b2 = 0;
                            transferParameters = null;
                        }
                        g34 g34Var3 = g34Var;
                        float[] fArr = g34Var3.i;
                        if (transferParameters != null) {
                            ColorSpace.Rgb rgb2 = new ColorSpace.Rgb(str, g34Var3.h, a3, transferParameters);
                            if (Float.isNaN(fArr[b2]) || Arrays.equals(rgb2.getTransform(), fArr)) {
                                rgb = rgb2;
                            } else {
                                colorSpace = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr2 = g34Var3.h;
                            final f34 f34Var = g34Var3.l;
                            final byte b3 = b2;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: r80
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    byte b4 = b3;
                                    bg1 bg1Var = f34Var;
                                    switch (b4) {
                                    }
                                    return ((Number) bg1Var.k(Double.valueOf(d2))).doubleValue();
                                }
                            };
                            final f34 f34Var2 = g34Var3.o;
                            final byte b4 = 1;
                            rgb = new ColorSpace.Rgb(str, fArr2, a3, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: r80
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    byte b42 = b4;
                                    bg1 bg1Var = f34Var2;
                                    switch (b42) {
                                    }
                                    return ((Number) bg1Var.k(Double.valueOf(d2))).doubleValue();
                                }
                            }, g34Var3.e, g34Var3.f);
                        }
                    } else {
                        colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                }
                return new z8(Bitmap.createBitmap((DisplayMetrics) null, i2, i3, S, true, rgb));
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb = colorSpace;
        return new z8(Bitmap.createBitmap((DisplayMetrics) null, i2, i3, S, true, rgb));
    }

    public static final zd b0(ee eeVar, int i2) {
        Object obj;
        Iterator<T> it = eeVar.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((gl2) ((Map.Entry) obj).getKey()).p == i2) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (zd) entry.getValue();
        }
        return null;
    }

    public static final void c(r12 r12Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-194413175);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(r12Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            View view = (View) ih1Var.j(e7.f);
            boolean h2 = ih1Var.h(view) | ((i3 & 14) == 4);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                P = new h9(view, r12Var, null, (byte) 10);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, view);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new uz(r12Var, i2, b2);
        }
    }

    public static lm4 c0(float f2, float f3, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new lm4(f2, f3, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final defpackage.r12 r17, defpackage.g53 r18, float r19, boolean r20, defpackage.ih1 r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or4.d(r12, g53, float, boolean, ih1, int, int):void");
    }

    public static final ay3 d0(ha1 ha1Var, ai0 ai0Var, sg4 sg4Var, Object obj) {
        f44 f44Var;
        w40 w40Var;
        ha1 f2;
        v40.b.getClass();
        u40 u40Var = u40.a;
        byte b2 = 17;
        if (!(ha1Var instanceof w40) || (f2 = (w40Var = (w40) ha1Var).f()) == null) {
            f44Var = new f44(ha1Var, p31.o, b2);
        } else {
            if (w40Var.p != -3) {
            }
            f44Var = new f44(f2, w40Var.o, b2);
        }
        kn4 f3 = o35.f(obj);
        return new ay3(f3, kp0.L(ai0Var, (rh0) f44Var.q, sg4Var.equals(rg4.a) ? di0.o : di0.r, new cn0(sg4Var, (ha1) f44Var.p, f3, obj, null)));
    }

    public static final ay3 e(kn4 kn4Var) {
        return new ay3(kn4Var, null);
    }

    public static final g53 e0(g53 g53Var) {
        return g53Var.f(new jr4(i));
    }

    public static final r73 f(nn2 nn2Var, bo2 bo2Var, j00 j00Var) {
        int i2;
        v0 v0Var = n63.y(bo2Var.o).c;
        z83 z83Var = j00Var.a;
        int i3 = 1;
        if (!(z83Var.q != 0) && v0Var.isEmpty()) {
            return p82.a;
        }
        r73 r73Var = new r73();
        if (j00Var.a.q != 0) {
            int i4 = z83Var.q;
            if (i4 == 0) {
                kp.g("MutableVector is empty.");
                return null;
            }
            Object[] objArr = z83Var.o;
            int i5 = ((dn2) objArr[0]).a;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = ((dn2) objArr[i6]).a;
                if (i7 < i5) {
                    i5 = i7;
                }
            }
            if (i5 < 0) {
                k72.a("negative minIndex");
            }
            int i8 = z83Var.q;
            if (i8 == 0) {
                kp.g("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = z83Var.o;
            int i9 = ((dn2) objArr2[0]).b;
            for (int i10 = 0; i10 < i8; i10++) {
                int i11 = ((dn2) objArr2[i10]).b;
                if (i11 > i9) {
                    i9 = i11;
                }
            }
            i2 = Math.min(i9, nn2Var.a() - 1);
            i3 = i5;
        } else {
            i2 = 0;
        }
        int b2 = v0Var.b();
        for (int i12 = 0; i12 < b2; i12++) {
            zn2 zn2Var = (zn2) v0Var.get(i12);
            int t = d7.t(zn2Var.c, nn2Var, zn2Var.a);
            if ((i3 > t || t > i2) && t >= 0 && t < nn2Var.a()) {
                r73Var.a(t);
            }
        }
        if (i3 <= i2) {
            while (true) {
                r73Var.a(i3);
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        int i13 = r73Var.b;
        if (i13 == 0) {
            return r73Var;
        }
        int[] iArr = r73Var.a;
        iArr.getClass();
        Arrays.sort(iArr, 0, i13);
        return r73Var;
    }

    public static final String f0(Object[] objArr, int i2, int i3, q0 q0Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == q0Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final boolean g(Object obj) {
        if (obj instanceof jj4) {
            jj4 jj4Var = (jj4) obj;
            if (jj4Var.c() == c53.y || jj4Var.c() == o63.y || jj4Var.c() == za6.t) {
                Object value = jj4Var.getValue();
                if (value == null) {
                    return true;
                }
                return g(value);
            }
        } else if (!(obj instanceof lg1) || !(obj instanceof Serializable)) {
            for (int i2 = 0; i2 < 7; i2++) {
                if (b[i2].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void g0(int i2, String str) {
        throw new SQLException(ru3.j(i2, "Error code: ").concat(", message: ".concat(str)));
    }

    public static final void h(rh0 rh0Var, CancellationException cancellationException) {
        yb2 yb2Var = (yb2) rh0Var.q(c53.x);
        if (yb2Var != null) {
            yb2Var.e(cancellationException);
        }
    }

    public static final Object[] h0(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArr2[i2] = it.next();
            if (i3 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i4);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArr2, i3);
            }
            i2 = i3;
        }
    }

    public static void i(int i2) {
        if (2 > i2 || i2 >= 37) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new w82(2, 36, 1));
        }
    }

    public static final Object[] i0(Collection collection, Object[] objArr) {
        Object[] objArr2;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArr2[i2] = it.next();
                    if (i3 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i4);
                    } else if (!it.hasNext()) {
                        if (objArr2 != objArr) {
                            return Arrays.copyOf(objArr2, i3);
                        }
                        objArr[i3] = null;
                        return objArr;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final Object j(qk4 qk4Var, int i2) {
        Object obj;
        qk4Var.getClass();
        int m = w70.m(qk4Var.o, qk4Var.q, i2);
        if (m < 0 || (obj = qk4Var.p[m]) == g) {
            return null;
        }
        return obj;
    }

    public static final long j0(long j2) {
        long j3 = 63 & j2;
        int i2 = (int) j3;
        return i2 <= 15 ? j2 : i2 == s80.u.c ? x92.h0(j2) : ((i2 == s80.v.c || i2 == s80.w.c) && Build.VERSION.SDK_INT < 34) ? x92.h0(j2) : (i2 != s80.x.c || Build.VERSION.SDK_INT >= 36) ? (j2 & (-64)) | (j3 - 1) : x92.h0(j2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [p90] */
    public static p90 k(final bg1... bg1VarArr) {
        if (bg1VarArr.length > 0) {
            return new Comparator() { // from class: p90
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (bg1 bg1Var : bg1VarArr) {
                        int l = or4.l((Comparable) bg1Var.k(obj), (Comparable) bg1Var.k(obj2));
                        if (l != 0) {
                            return l;
                        }
                    }
                    return 0;
                }
            };
        }
        kp.q("Failed requirement.");
        return null;
    }

    public static final String k0(int i2) {
        if (i2 == 0) {
            return "android.widget.Button";
        }
        if (i2 == 1) {
            return "android.widget.CheckBox";
        }
        if (i2 == 3) {
            return "android.widget.RadioButton";
        }
        if (i2 == 5) {
            return "android.widget.ImageView";
        }
        if (i2 == 6) {
            return "android.widget.Spinner";
        }
        if (i2 == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    public static int l(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final long l0(long j2) {
        int i2 = (int) (63 & j2);
        return (i2 == s80.x.c || i2 == s80.s.c || i2 == s80.t.c) ? j0(b80.a(j2, s80.e)) : j0(j2);
    }

    public static final float m(long j2, long j3) {
        return Math.min(Float.intBitsToFloat((int) (j3 >> 32)) / Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)) / Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static m35 m0(int i2, int i3, c21 c21Var, int i4) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            c21Var = d21.a;
        }
        return new m35(i2, i3, c21Var);
    }

    public static final a64 n(p73 p73Var) {
        LinkedHashMap linkedHashMap = p73Var.a;
        i64 i64Var = (i64) linkedHashMap.get(d);
        Bundle bundle = null;
        if (i64Var == null) {
            kp.q("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        i85 i85Var = (i85) linkedHashMap.get(e);
        if (i85Var == null) {
            kp.q("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(f);
        String str = (String) linkedHashMap.get(b33.f);
        if (str == null) {
            kp.q("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        g64 u = i64Var.c().u("androidx.lifecycle.internal.SavedStateHandlesProvider");
        d64 d64Var = u instanceof d64 ? (d64) u : null;
        if (d64Var == null) {
            kp.w("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = y(i85Var).b;
        a64 a64Var = (a64) linkedHashMap2.get(str);
        if (a64Var != null) {
            return a64Var;
        }
        d64Var.b();
        Bundle bundle3 = d64Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = x92.m((dm3[]) Arrays.copyOf(new dm3[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                d64Var.c = null;
            }
            bundle = bundle4;
        }
        a64 k2 = d7.k(bundle, bundle2);
        linkedHashMap2.put(str, k2);
        return k2;
    }

    public static final int n0(float f2, float[] fArr, int i2) {
        float f3 = f2 >= 0.0f ? f2 : 0.0f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (Math.abs(f3 - f2) > 1.05E-6f) {
            f3 = Float.NaN;
        }
        fArr[i2] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }

    public static final void o(h01 h01Var, qt2 qt2Var, long j2, float f2, boolean z) {
        h01.s(h01Var, z ? (z8) v70.C0(qt2Var.d.a) : qt2Var.b, 0L, 0L, ((-b33.W(Float.intBitsToFloat((int) (j2 >> 32)))) << 32) | (4294967295L & (-b33.W(Float.intBitsToFloat((int) (j2 & 4294967295L))))), qt2Var.c.b, f2, null, 1, 454);
    }

    public static final void p(i64 i64Var) {
        rq2 rq2Var = i64Var.h().i;
        if (rq2Var != rq2.p && rq2Var != rq2.q) {
            kp.n("Failed to enable `SavedStateHandle` for `", i64Var, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", rq2Var, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
        } else if (i64Var.c().u("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            d64 d64Var = new d64(i64Var.c(), (i85) i64Var);
            i64Var.c().B("androidx.lifecycle.internal.SavedStateHandlesProvider", d64Var);
            i64Var.h().a(new uy3(d64Var, (byte) 2));
        }
    }

    public static final void q(rh0 rh0Var) {
        yb2 yb2Var = (yb2) rh0Var.q(c53.x);
        if (yb2Var != null && !yb2Var.b()) {
            throw yb2Var.s();
        }
    }

    public static final boolean r(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final void s(b54 b54Var, String str) {
        b54Var.getClass();
        i54 E = b54Var.E(str);
        try {
            E.A();
            b33.u(E, null);
        } finally {
        }
    }

    public static final z74 t(int i2, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((z74) arrayList.get(i3)).a() == i2) {
                return (z74) arrayList.get(i3);
            }
        }
        return null;
    }

    public static qi4 u(tl3 tl3Var, fg fgVar, ih1 ih1Var, int i2, int i3) {
        ll3 ll3Var = new ll3();
        mp0 a2 = rk4.a(ih1Var);
        byte b2 = 1;
        if ((i3 & 8) != 0) {
            Map map = m85.a;
            fgVar = c0(0.0f, 400.0f, Float.valueOf(1.0f), 1);
        }
        Object obj = (tu0) ih1Var.j(qc0.h);
        pk2 pk2Var = (pk2) ih1Var.j(qc0.n);
        boolean f2 = ((((i2 & 14) ^ 6) > 4 && ih1Var.f(tl3Var)) || (i2 & 6) == 4) | ih1Var.f(a2) | ih1Var.f(fgVar) | ((((i2 & 112) ^ 48) > 32 && ih1Var.f(ll3Var)) || (i2 & 48) == 32) | ih1Var.f(obj) | ih1Var.d(pk2Var.ordinal());
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            Object qi4Var = new qi4(new ml3(tl3Var, new bn1(tl3Var, pk2Var, b2), ll3Var), a2, fgVar);
            ih1Var.m0(qi4Var);
            P = qi4Var;
        }
        return (qi4) P;
    }

    public static final rh0 v(c44 c44Var, boolean z, pe0 pe0Var) {
        h15 h15Var = (h15) pe0Var.g().q(h15.p);
        rh0 rh0Var = h15Var != null ? h15Var.o : null;
        if (!c44Var.g()) {
            me0 me0Var = c44Var.a;
            if (me0Var == null) {
                x92.g0("coroutineScope");
                throw null;
            }
            rh0 rh0Var2 = me0Var.o;
            if (rh0Var == null) {
                rh0Var = p31.o;
            }
            return rh0Var2.l(rh0Var);
        }
        if (rh0Var != null) {
            me0 me0Var2 = c44Var.a;
            if (me0Var2 != null) {
                return me0Var2.o.l(rh0Var);
            }
            x92.g0("coroutineScope");
            throw null;
        }
        if (z) {
            rh0 rh0Var3 = c44Var.b;
            if (rh0Var3 != null) {
                return rh0Var3;
            }
            x92.g0("transactionContext");
            throw null;
        }
        me0 me0Var3 = c44Var.a;
        if (me0Var3 != null) {
            return me0Var3.o;
        }
        x92.g0("coroutineScope");
        throw null;
    }

    public static final yb2 w(rh0 rh0Var) {
        yb2 yb2Var = (yb2) rh0Var.q(c53.x);
        if (yb2Var != null) {
            return yb2Var;
        }
        kp.l(rh0Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final ut3 x(View view) {
        ut3 ut3Var = (ut3) view.getTag(2131296399);
        if (ut3Var != null) {
            return ut3Var;
        }
        ut3 ut3Var2 = new ut3();
        view.setTag(2131296399, ut3Var2);
        return ut3Var2;
    }

    public static final e64 y(i85 i85Var) {
        c64 c64Var = new c64();
        nk0 g2 = wn4.g(i85Var);
        g2.getClass();
        h85 g3 = i85Var.g();
        g3.getClass();
        return (e64) new y8(g3, c64Var, g2).f(fz3.a(e64.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final qv4 z(ta4 ta4Var) {
        bg1 bg1Var;
        ArrayList arrayList = new ArrayList();
        Object g2 = ta4Var.o.g(sa4.a);
        if (g2 == null) {
            g2 = null;
        }
        r1 r1Var = (r1) g2;
        if (r1Var == null || (bg1Var = (bg1) r1Var.b) == null || !((Boolean) bg1Var.k(arrayList)).booleanValue()) {
            return null;
        }
        return (qv4) arrayList.get(0);
    }
}
