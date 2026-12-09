package defpackage;

import android.graphics.BlendMode;
import android.view.KeyEvent;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract /* synthetic */ class e44 {
    public static final m04 a;
    public static final m04 b;
    public static final g22 c = new g22(2);
    public static final vx4 d = new vx4(0, new long[0], new Object[0]);

    static {
        byte b2 = 23;
        a = new m04("UNDEFINED", b2);
        b = new m04("REUSABLE_CLAIMED", b2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(defpackage.ha1 r7, defpackage.ne0 r8) {
        /*
            m04 r0 = defpackage.o35.b
            boolean r1 = r8 instanceof defpackage.hb1
            if (r1 == 0) goto L15
            r1 = r8
            hb1 r1 = (defpackage.hb1) r1
            int r2 = r1.u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.u = r2
            goto L1a
        L15:
            hb1 r1 = new hb1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.t
            int r2 = r1.u
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            uo0 r7 = r1.s
            ez3 r2 = r1.r
            defpackage.u42.R(r8)     // Catch: defpackage.a -> L2c
            goto L63
        L2c:
            r8 = move-exception
            goto L57
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r3
        L34:
            defpackage.u42.R(r8)
            ez3 r2 = new ez3
            r2.<init>()
            r2.o = r0
            uo0 r8 = new uo0
            r5 = 2
            r8.<init>(r2, r5)
            r1.r = r2     // Catch: defpackage.a -> L53
            r1.s = r8     // Catch: defpackage.a -> L53
            r1.u = r4     // Catch: defpackage.a -> L53
            java.lang.Object r7 = r7.b(r8, r1)     // Catch: defpackage.a -> L53
            bi0 r8 = defpackage.bi0.o
            if (r7 != r8) goto L63
            return r8
        L53:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L57:
            ia1 r4 = r8.o
            if (r4 != r7) goto L6e
            rh0 r7 = r1.p
            r7.getClass()
            defpackage.or4.q(r7)
        L63:
            java.lang.Object r7 = r2.o
            if (r7 == r0) goto L68
            return r7
        L68:
            java.lang.String r7 = "Expected at least one element"
            defpackage.kp.g(r7)
            return r3
        L6e:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.A(ha1, ne0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object B(defpackage.ha1 r5, defpackage.pg1 r6, defpackage.ne0 r7) {
        /*
            m04 r0 = defpackage.o35.b
            boolean r1 = r7 instanceof defpackage.ib1
            if (r1 == 0) goto L15
            r1 = r7
            ib1 r1 = (defpackage.ib1) r1
            int r2 = r1.u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.u = r2
            goto L1a
        L15:
            ib1 r1 = new ib1
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.t
            int r2 = r1.u
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            lx0 r5 = r1.s
            ez3 r6 = r1.r
            defpackage.u42.R(r7)     // Catch: defpackage.a -> L2c
            goto L64
        L2c:
            r7 = move-exception
            goto L58
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r3
        L34:
            defpackage.u42.R(r7)
            ez3 r7 = new ez3
            r7.<init>()
            r7.o = r0
            lx0 r2 = new lx0
            r2.<init>(r6, r7)
            r1.r = r7     // Catch: defpackage.a -> L54
            r1.s = r2     // Catch: defpackage.a -> L54
            r1.u = r4     // Catch: defpackage.a -> L54
            java.lang.Object r5 = r5.b(r2, r1)     // Catch: defpackage.a -> L54
            bi0 r6 = defpackage.bi0.o
            if (r5 != r6) goto L52
            return r6
        L52:
            r6 = r7
            goto L64
        L54:
            r5 = move-exception
            r6 = r7
            r7 = r5
            r5 = r2
        L58:
            ia1 r2 = r7.o
            if (r2 != r5) goto L6f
            rh0 r5 = r1.p
            r5.getClass()
            defpackage.or4.q(r5)
        L64:
            java.lang.Object r5 = r6.o
            if (r5 == r0) goto L69
            return r5
        L69:
            java.lang.String r5 = "Expected at least one element matching the predicate"
            defpackage.kp.g(r5)
            return r3
        L6f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.B(ha1, pg1, ne0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(defpackage.ha1 r5, defpackage.pe0 r6) {
        /*
            boolean r0 = r6 instanceof defpackage.jb1
            if (r0 == 0) goto L13
            r0 = r6
            jb1 r0 = (defpackage.jb1) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            jb1 r0 = new jb1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.t
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            m9 r5 = r0.s
            ez3 r1 = r0.r
            defpackage.u42.R(r6)     // Catch: defpackage.a -> L29
            goto L5f
        L29:
            r6 = move-exception
            goto L53
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L32:
            defpackage.u42.R(r6)
            ez3 r1 = new ez3
            r1.<init>()
            m9 r6 = new m9
            r3 = 2
            r6.<init>(r1, r3)
            r0.r = r1     // Catch: defpackage.a -> L4f
            r0.s = r6     // Catch: defpackage.a -> L4f
            r0.u = r2     // Catch: defpackage.a -> L4f
            java.lang.Object r5 = r5.b(r6, r0)     // Catch: defpackage.a -> L4f
            bi0 r6 = defpackage.bi0.o
            if (r5 != r6) goto L5f
            return r6
        L4f:
            r5 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L53:
            ia1 r2 = r6.o
            if (r2 != r5) goto L62
            rh0 r5 = r0.p
            r5.getClass()
            defpackage.or4.q(r5)
        L5f:
            java.lang.Object r5 = r1.o
            return r5
        L62:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.C(ha1, pe0):java.lang.Object");
    }

    public static long D(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int min = Math.min(i3, 262142);
        int min2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = min2 == Integer.MAX_VALUE ? min : min2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    pd0.k(i6);
                    kp.o();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return pd0.a(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, min, min2);
    }

    public static long E(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int min = Math.min(i, 262142);
        int min2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int i6 = min2 == Integer.MAX_VALUE ? min : min2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    pd0.k(i6);
                    kp.o();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return pd0.a(min, min2, Math.min(i5, i3), i4 != Integer.MAX_VALUE ? Math.min(i5, i4) : Integer.MAX_VALUE);
    }

    public static final th0 F(Executor executor) {
        th0 th0Var;
        tw0 tw0Var = executor instanceof tw0 ? (tw0) executor : null;
        return (tw0Var == null || (th0Var = tw0Var.o) == null) ? new q51(executor) : th0Var;
    }

    public static final boolean G(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != 0.0f) {
            float f30 = 1.0f / f29;
            fArr2[0] = ru3.z(f8, f26, (f6 * f28) - (f7 * f27), f30);
            fArr2[1] = ru3.C(f4, f26, (f3 * f27) + ((-f2) * f28), f30);
            fArr2[2] = ru3.z(f16, f20, (f14 * f22) - (f15 * f21), f30);
            fArr2[3] = ru3.C(f12, f20, (f11 * f21) + ((-f10) * f22), f30);
            float f31 = -f5;
            fArr2[4] = ru3.C(f8, f24, (f7 * f25) + (f31 * f28), f30);
            fArr2[5] = ru3.z(f4, f24, (f28 * f) - (f3 * f25), f30);
            float f32 = -f13;
            fArr2[6] = ru3.C(f16, f18, (f15 * f19) + (f32 * f22), f30);
            fArr2[7] = ru3.z(f12, f18, (f9 * f22) - (f11 * f19), f30);
            fArr2[8] = ru3.z(f8, f23, (f5 * f27) - (f6 * f25), f30);
            fArr2[9] = ru3.C(f4, f23, (f25 * f2) + ((-f) * f27), f30);
            fArr2[10] = ru3.z(f16, f17, (f13 * f21) - (f14 * f19), f30);
            fArr2[11] = ru3.C(f12, f17, (f19 * f10) + ((-f9) * f21), f30);
            fArr2[12] = ru3.C(f7, f23, (f6 * f24) + (f31 * f26), f30);
            fArr2[13] = ru3.z(f3, f23, (f * f26) - (f2 * f24), f30);
            fArr2[14] = ru3.C(f15, f17, (f14 * f18) + (f32 * f20), f30);
            fArr2[15] = ru3.z(f11, f17, (f9 * f20) - (f10 * f18), f30);
        }
        return !(f29 == 0.0f);
    }

    public static final boolean H(ya4 ya4Var) {
        ta4 k = ya4Var.k();
        return k.o.c(db4.z);
    }

    public static final boolean I(KeyEvent keyEvent) {
        long a2 = u17.a(keyEvent);
        int i = ed2.O;
        return ed2.a(a2, q17.b()) || ed2.a(a2, q17.g()) || ed2.a(a2, q17.k()) || ed2.a(a2, q17.n());
    }

    public static String J(bk bkVar, int i, n42 n42Var) {
        bkVar.getClass();
        n42Var.getClass();
        uk ukVar = bkVar.a;
        String A0 = v70.A0(w70.R(1, ukVar.a, ukVar.b, Long.valueOf(ukVar.c), Long.valueOf(bkVar.e), Integer.valueOf(i), Boolean.valueOf(n42Var.a), Integer.valueOf(n42Var.b), Integer.valueOf(n42Var.c), n42Var.d, n42Var.e, bkVar.j, n42Var.f, Boolean.valueOf(n42Var.g), Integer.valueOf(n42Var.h), "glassEdge=" + n42Var.i), "|", null, null, null, 62);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = A0.getBytes(c60.a);
        bytes.getClass();
        byte[] digest = messageDigest.digest(bytes);
        digest.getClass();
        char[] cArr = new char[digest.length * 2];
        int length = digest.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            byte b2 = digest[i2];
            int i4 = i3 + 1;
            int i5 = i3 * 2;
            char[] cArr2 = k42.i;
            cArr[i5] = cArr2[(b2 & 255) >>> 4];
            cArr[i5 + 1] = cArr2[b2 & 15];
            i2++;
            i3 = i4;
        }
        return new String(cArr);
    }

    public static yl2 K(kp2 kp2Var, zf1 zf1Var) {
        c53 c53Var = c53.A;
        int ordinal = kp2Var.ordinal();
        if (ordinal == 0) {
            return new gr4(zf1Var);
        }
        if (ordinal == 1) {
            r54 r54Var = new r54();
            r54Var.o = zf1Var;
            r54Var.p = c53Var;
            return r54Var;
        }
        if (ordinal != 2) {
            kp.r();
            return null;
        }
        d55 d55Var = new d55();
        d55Var.o = zf1Var;
        d55Var.p = c53Var;
        return d55Var;
    }

    public static final Float L(si1 si1Var, vy3 vy3Var, Float f) {
        Float f2;
        si1Var.getClass();
        if (si1Var instanceof f95) {
            f95 f95Var = (f95) si1Var;
            lb5 b2 = f95Var.b();
            vy3 k = vy3Var.k(f != null ? ((qc3) ((bg1) f95Var.c.getValue()).k(f)).a : f95Var.a());
            b2.getClass();
            d13 d13Var = b2.c;
            float f3 = k.a;
            long j = b2.b;
            float f4 = (int) (j >> 32);
            float f5 = (int) (j & 4294967295L);
            return Float.valueOf(d13Var.a(new vy3(f3 / f4, k.b / f5, k.c / f4, k.d / f5)));
        }
        if (si1Var instanceof nr4) {
            return Float.valueOf(x92.H(((nr4) si1Var).a));
        }
        if (!(si1Var instanceof jk2)) {
            kp.r();
            return null;
        }
        jk2 jk2Var = (jk2) si1Var;
        bg1 bg1Var = jk2Var.c;
        if (bg1Var != null && (f2 = (Float) bg1Var.k(vy3Var)) != null) {
            return f2;
        }
        si1 si1Var2 = (si1) jk2Var.d.getValue();
        if (si1Var2 != null) {
            if (si1Var2 instanceof jk2) {
                si1Var2 = null;
            }
            if (si1Var2 != null) {
                return L(si1Var2, vy3Var, f);
            }
        }
        return null;
    }

    public static final j33 M(r44 r44Var, int i, int i2, int i3, int i4, int i5, k33 k33Var, List list, ar3[] ar3VarArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        float f;
        long j;
        int i10;
        int i11;
        int i12;
        List list2 = list;
        long j2 = i5;
        int i13 = i7 - i6;
        int[] iArr2 = new int[i13];
        int i14 = i6;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        float f2 = 0.0f;
        while (i14 < i7) {
            d33 d33Var = (d33) list2.get(i14);
            float B = n63.B(n63.z(d33Var));
            if (B > 0.0f) {
                f2 += B;
                i16++;
                j = j2;
                i10 = i14;
            } else {
                int i19 = i3 - i17;
                ar3 ar3Var = ar3VarArr[i14];
                j = j2;
                if (ar3Var == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i10 = i14;
                        i11 = i16;
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i10 = i14;
                        i11 = i16;
                        i12 = i19 < 0 ? 0 : i19;
                    }
                    ar3Var = d33Var.e(r44Var.g(0, i12, i4, false));
                } else {
                    i10 = i14;
                    i11 = i16;
                }
                ar3 ar3Var2 = ar3Var;
                int i20 = r44Var.i(ar3Var2);
                int h = r44Var.h(ar3Var2);
                iArr2[i10 - i6] = i20;
                int i21 = i19 - i20;
                if (i21 < 0) {
                    i21 = 0;
                }
                i18 = Math.min(i5, i21);
                i17 += i20 + i18;
                i15 = Math.max(i15, h);
                ar3VarArr[i10] = ar3Var2;
                i16 = i11;
            }
            i14 = i10 + 1;
            j2 = j;
        }
        long j3 = j2;
        if (i16 == 0) {
            i17 -= i18;
            i9 = 0;
        } else {
            long j4 = (r22 - 1) * j3;
            long j5 = ((i3 != Integer.MAX_VALUE ? i3 : i) - i17) - j4;
            if (j5 < 0) {
                j5 = 0;
            }
            float f3 = j5 / f2;
            for (int i22 = i6; i22 < i7; i22++) {
                j5 -= Math.round(n63.B(n63.z((d33) list2.get(i22))) * f3);
            }
            int i23 = i6;
            int i24 = i15;
            int i25 = 0;
            while (i23 < i7) {
                if (ar3VarArr[i23] == null) {
                    d33 d33Var2 = (d33) list2.get(i23);
                    f = f3;
                    s44 z = n63.z(d33Var2);
                    float B2 = n63.B(z);
                    if (B2 <= 0.0f) {
                        f72.b("All weights <= 0 should have placeables");
                    }
                    int signum = Long.signum(j5);
                    long j6 = j5 - signum;
                    int max = Math.max(0, Math.round(B2 * f) + signum);
                    ar3 e = d33Var2.e(r44Var.g((!(z != null ? z.b : true) || max == Integer.MAX_VALUE) ? 0 : max, max, i4, true));
                    int i26 = r44Var.i(e);
                    int h2 = r44Var.h(e);
                    iArr2[i23 - i6] = i26;
                    i25 += i26;
                    int max2 = Math.max(i24, h2);
                    ar3VarArr[i23] = e;
                    i24 = max2;
                    j5 = j6;
                } else {
                    f = f3;
                }
                i23++;
                list2 = list;
                f3 = f;
            }
            i9 = (int) (i25 + j4);
            int i27 = i3 - i17;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i27) {
                i9 = i27;
            }
            i15 = i24;
        }
        int i28 = i9 + i17;
        if (i28 < 0) {
            i28 = 0;
        }
        int max3 = Math.max(i28, i);
        int max4 = Math.max(i15, Math.max(i2, 0));
        int[] iArr3 = new int[i13];
        r44Var.f(max3, iArr2, iArr3, k33Var);
        return r44Var.j(ar3VarArr, k33Var, iArr3, max3, max4, iArr, i8, i6, i7);
    }

    public static final ArrayList N(List list, zf1 zf1Var) {
        if (!((Boolean) zf1Var.a()).booleanValue()) {
            return null;
        }
        y57 y57Var = new y57((byte) 24);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            d33 d33Var = (d33) list.get(i);
            Object k = d33Var.k();
            k.getClass();
            rc3 e = ((bw4) k).h().e(y57Var);
            arrayList.add(new dm3(d33Var.e(E(e.t(), e.t(), e.r(), e.r())), e.s()));
        }
        return arrayList;
    }

    public static final g53 O(g53 g53Var, aa3 aa3Var, da3 da3Var) {
        return g53Var.f(new ea3(aa3Var, da3Var));
    }

    public static ArrayList P(File[] fileArr) {
        ArrayList arrayList = new ArrayList(fileArr.length);
        for (File file : fileArr) {
            arrayList.add(new dm3(file, Long.valueOf(file.lastModified())));
        }
        List J0 = v70.J0(arrayList, new cd1((byte) 23));
        ArrayList arrayList2 = new ArrayList(w70.s(J0, 10));
        Iterator it = J0.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) ((dm3) it.next()).o);
        }
        return arrayList2;
    }

    public static final void Q(x30 x30Var, ne0 ne0Var, boolean z) {
        Object k = x30Var.k();
        Throwable e = x30Var.e(k);
        Object k24Var = e != null ? new k24(e) : x30Var.f(k);
        if (!z) {
            ne0Var.h(k24Var);
            return;
        }
        ne0Var.getClass();
        qw0 qw0Var = (qw0) ne0Var;
        pe0 pe0Var = qw0Var.s;
        Object obj = qw0Var.u;
        rh0 g = pe0Var.g();
        Object W = u42.W(g, obj);
        n45 k0 = W != u42.o ? x92.k0(pe0Var, g, W) : null;
        try {
            pe0Var.h(k24Var);
            if (k0 == null || k0.n0()) {
                u42.L(g, W);
            }
        } catch (Throwable th) {
            if (k0 == null || k0.n0()) {
                u42.L(g, W);
            }
            throw th;
        }
    }

    public static final void R(ne0 ne0Var, Object obj) {
        if (!(ne0Var instanceof qw0)) {
            ne0Var.h(obj);
            return;
        }
        qw0 qw0Var = (qw0) ne0Var;
        th0 th0Var = qw0Var.r;
        pe0 pe0Var = qw0Var.s;
        Throwable a2 = l24.a(obj);
        Object t90Var = a2 == null ? obj : new t90(a2, false);
        if (T(th0Var, pe0Var.g())) {
            qw0Var.t = t90Var;
            qw0Var.q = 1;
            S(th0Var, pe0Var.g(), qw0Var);
            return;
        }
        d51 a3 = tx4.a();
        if (a3.q >= 4294967296L) {
            qw0Var.t = t90Var;
            qw0Var.q = 1;
            a3.K(qw0Var);
            return;
        }
        a3.L(true);
        try {
            yb2 yb2Var = (yb2) pe0Var.g().q(c53.x);
            if (yb2Var == null || yb2Var.b()) {
                Object obj2 = qw0Var.u;
                rh0 g = pe0Var.g();
                Object W = u42.W(g, obj2);
                n45 k0 = W != u42.o ? x92.k0(pe0Var, g, W) : null;
                try {
                    pe0Var.h(obj);
                } finally {
                    if (k0 == null || k0.n0()) {
                        u42.L(g, W);
                    }
                }
            } else {
                qw0Var.h(u42.n(yb2Var.s()));
            }
            while (a3.N()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final void S(th0 th0Var, rh0 rh0Var, Runnable runnable) {
        try {
            th0Var.F(rh0Var, runnable);
        } catch (Throwable th) {
            throw new pw0(th, th0Var, rh0Var);
        }
    }

    public static final boolean T(th0 th0Var, rh0 rh0Var) {
        try {
            return th0Var.H(rh0Var);
        } catch (Throwable th) {
            throw new pw0(th, th0Var, rh0Var);
        }
    }

    public static final long U(vy3 vy3Var) {
        float f = vy3Var.c - vy3Var.a;
        float f2 = vy3Var.d - vy3Var.b;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final d41 V(a25 a25Var, bg1 bg1Var, Object obj, ih1 ih1Var) {
        ih1Var.b0(-422486566, a25Var);
        boolean g = a25Var.g();
        d41 d41Var = d41.q;
        d41 d41Var2 = d41.p;
        d41 d41Var3 = d41.o;
        if (g) {
            ih1Var.d0(-212166497);
            ih1Var.q(false);
            if (((Boolean) bg1Var.k(obj)).booleanValue()) {
                d41Var = d41Var2;
            } else if (!((Boolean) bg1Var.k(a25Var.c())).booleanValue()) {
                d41Var = d41Var3;
            }
        } else {
            ih1Var.d0(-211886815);
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = ux5.x(Boolean.FALSE);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Object value = a25Var.e.getValue();
            if (((Boolean) bg1Var.k(a25Var.c())).booleanValue() || (value != null && ((Boolean) bg1Var.k(value)).booleanValue())) {
                w83Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) bg1Var.k(obj)).booleanValue()) {
                d41Var = d41Var2;
            } else if ((value != null && ((Boolean) bg1Var.k(value)).booleanValue()) || !((Boolean) w83Var.getValue()).booleanValue()) {
                d41Var = d41Var3;
            }
            ih1Var.q(false);
        }
        ih1Var.q(false);
        return d41Var;
    }

    public static final g53 W(g53 g53Var, rg rgVar, iw4 iw4Var, bg1 bg1Var, int i, boolean z, int i2, int i3, od1 od1Var, List list, bg1 bg1Var2, bg1 bg1Var3, ps psVar) {
        return g53Var.f(d53.a).f(new ys4(rgVar, iw4Var, od1Var, bg1Var, i, z, i2, i3, list, bg1Var2, psVar, bg1Var3));
    }

    public static final BlendMode X(int i) {
        return i == 0 ? BlendMode.CLEAR : i == 1 ? BlendMode.SRC : i == 2 ? BlendMode.DST : i == 3 ? BlendMode.SRC_OVER : i == 4 ? BlendMode.DST_OVER : i == 5 ? BlendMode.SRC_IN : i == 6 ? BlendMode.DST_IN : i == 7 ? BlendMode.SRC_OUT : i == 8 ? BlendMode.DST_OUT : i == 9 ? BlendMode.SRC_ATOP : i == 10 ? BlendMode.DST_ATOP : i == 11 ? BlendMode.XOR : i == 12 ? BlendMode.PLUS : i == 13 ? BlendMode.MODULATE : i == 14 ? BlendMode.SCREEN : i == 15 ? BlendMode.OVERLAY : i == 16 ? BlendMode.DARKEN : i == 17 ? BlendMode.LIGHTEN : i == 18 ? BlendMode.COLOR_DODGE : i == 19 ? BlendMode.COLOR_BURN : i == 20 ? BlendMode.HARD_LIGHT : i == 21 ? BlendMode.SOFT_LIGHT : i == 22 ? BlendMode.DIFFERENCE : i == 23 ? BlendMode.EXCLUSION : i == 24 ? BlendMode.MULTIPLY : i == 25 ? BlendMode.HUE : i == 26 ? BlendMode.SATURATION : i == 27 ? BlendMode.COLOR : i == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static String Y(long j) {
        return "PointerId(value=" + j + ")";
    }

    public static final int Z(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(defpackage.a25 r22, defpackage.bg1 r23, defpackage.g53 r24, defpackage.t41 r25, defpackage.u51 r26, defpackage.pg1 r27, defpackage.ab0 r28, defpackage.ih1 r29, int r30) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.a(a25, bg1, g53, t41, u51, pg1, ab0, ih1, int):void");
    }

    public static final g53 a0(g53 g53Var, de5 de5Var) {
        return g53Var.f(new a82(de5Var));
    }

    public static final void b(x83 x83Var, g53 g53Var, t41 t41Var, u51 u51Var, String str, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        g53 g53Var2;
        t41 t41Var2;
        u51 u51Var2;
        ab0 ab0Var2;
        String str2;
        ih1Var.e0(657024243);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(x83Var) : ih1Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            g53Var2 = g53Var;
            i2 |= ih1Var.f(g53Var2) ? 32 : 16;
        } else {
            g53Var2 = g53Var;
        }
        if ((i & 384) == 0) {
            t41Var2 = t41Var;
            i2 |= ih1Var.f(t41Var2) ? 256 : 128;
        } else {
            t41Var2 = t41Var;
        }
        if ((i & 3072) == 0) {
            u51Var2 = u51Var;
            i2 |= ih1Var.f(u51Var2) ? 2048 : 1024;
        } else {
            u51Var2 = u51Var;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            ab0Var2 = ab0Var;
            i3 |= ih1Var.h(ab0Var2) ? 131072 : 65536;
        } else {
            ab0Var2 = ab0Var;
        }
        if (ih1Var.U(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = (i3 & 14) | ((i3 >> 9) & 112);
            boolean z = (((i4 & 14) ^ 6) > 4 && ih1Var.f(x83Var)) || (i4 & 6) == 4;
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (z || P == obj) {
                xi4 x = x92.x();
                bg1 e = x != null ? x.e() : null;
                xi4 I = x92.I(x);
                try {
                    Object a25Var = new a25(x83Var, null, "AnimatedVisibility");
                    x92.Z(x, I, e);
                    ih1Var.m0(a25Var);
                    P = a25Var;
                } catch (Throwable th) {
                    x92.Z(x, I, e);
                    throw th;
                }
            }
            a25 a25Var2 = (a25) P;
            ih1Var.d0(-1356407283);
            a25Var2.a(x83Var.c.getValue(), ih1Var, 0);
            ih1Var.q(false);
            boolean f = ih1Var.f(a25Var2);
            Object P2 = ih1Var.P();
            if (f || P2 == obj) {
                P2 = new vj4(a25Var2, (byte) 1);
                ih1Var.m0(P2);
            }
            kp0.i(a25Var2, (bg1) P2, ih1Var);
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = sf.q;
                ih1Var.m0(P3);
            }
            int i5 = i3 << 3;
            d(a25Var2, (bg1) P3, g53Var2, t41Var2, u51Var2, ab0Var2, ih1Var, (i5 & 3670016) | (i5 & 896) | 48 | (i5 & 7168) | (57344 & i5));
            str2 = "AnimatedVisibility";
        } else {
            ih1Var.X();
            str2 = str;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tf(x83Var, g53Var, t41Var, u51Var, str2, ab0Var, i);
        }
    }

    public static final Object b0(ne0 ne0Var, bg1 bg1Var, c44 c44Var) {
        i15 i15Var;
        bn0 bn0Var = new bn0(bg1Var, (ne0) null);
        h15 h15Var = (h15) ne0Var.g().q(h15.p);
        th0 th0Var = h15Var != null ? h15Var.o : null;
        if (th0Var != null) {
            return kp0.Z(th0Var, bn0Var, ne0Var);
        }
        x30 x30Var = new x30(1, n63.E(ne0Var));
        x30Var.u();
        try {
            i15Var = c44Var.d;
        } catch (RejectedExecutionException e) {
            x30Var.p(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        if (i15Var != null) {
            i15Var.execute(new d44(x30Var, c44Var, bn0Var));
            return x30Var.t();
        }
        x92.g0("internalTransactionExecutor");
        throw null;
    }

    public static final void c(boolean z, g53 g53Var, t41 t41Var, u51 u51Var, String str, ab0 ab0Var, ih1 ih1Var, int i, int i2) {
        int i3;
        g53 g53Var2;
        String str2;
        ih1Var.e0(-1448730565);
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
        if ((i & 384) == 0) {
            i3 |= ih1Var.f(t41Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ih1Var.f(u51Var) ? 2048 : 1024;
        }
        int i5 = i3 | 24576;
        if ((196608 & i) == 0) {
            i5 |= ih1Var.h(ab0Var) ? 131072 : 65536;
        }
        if (ih1Var.U(i5 & 1, (74899 & i5) != 74898)) {
            if (i4 != 0) {
                g53Var = d53.a;
            }
            g53Var2 = g53Var;
            a25 g = pk4.g(Boolean.valueOf(z), "AnimatedVisibility", ih1Var, (i5 & 14) | ((i5 >> 9) & 112));
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = ue.s;
                ih1Var.m0(P);
            }
            int i6 = i5 << 3;
            d(g, (bg1) P, g53Var2, t41Var, u51Var, ab0Var, ih1Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
            str2 = "AnimatedVisibility";
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            str2 = str;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new rf(z, g53Var2, t41Var, u51Var, str2, ab0Var, i, i2);
        }
    }

    public static final void d(a25 a25Var, bg1 bg1Var, g53 g53Var, t41 t41Var, u51 u51Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        t41 t41Var2;
        u51 u51Var2;
        ab0 ab0Var2;
        ih1Var.e0(-497872534);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(a25Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            t41Var2 = t41Var;
            i2 |= ih1Var.f(t41Var2) ? 2048 : 1024;
        } else {
            t41Var2 = t41Var;
        }
        if ((i & 24576) == 0) {
            u51Var2 = u51Var;
            i2 |= ih1Var.f(u51Var2) ? 16384 : 8192;
        } else {
            u51Var2 = u51Var;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            ab0Var2 = ab0Var;
            i3 |= ih1Var.h(ab0Var2) ? 1048576 : 524288;
        } else {
            ab0Var2 = ab0Var;
        }
        if (ih1Var.U(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new vf(bg1Var, a25Var);
                ih1Var.m0(P);
            }
            g53 z2 = u42.z(g53Var, (qg1) P);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = wf.p;
                ih1Var.m0(P2);
            }
            int i6 = 196608 | i5 | i4 | (i3 & 7168) | (57344 & i3);
            int i7 = i3 << 6;
            a(a25Var, bg1Var, z2, t41Var2, u51Var2, (pg1) P2, ab0Var2, ih1Var, i6 | (29360128 & i7) | (i7 & 234881024));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xe(a25Var, bg1Var, g53Var, t41Var, u51Var, ab0Var, i);
        }
    }

    public static final void e(final rg rgVar, final g53 g53Var, final iw4 iw4Var, final bg1 bg1Var, final int i, final boolean z, final int i2, final int i3, final Map map, ih1 ih1Var, final int i4, final int i5) {
        rg rgVar2;
        int i6;
        iw4 iw4Var2;
        boolean z2;
        int i7;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1343466571);
        if ((i4 & 6) == 0) {
            rgVar2 = rgVar;
            i6 = (ih1Var2.f(rgVar2) ? 4 : 2) | i4;
        } else {
            rgVar2 = rgVar;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= ih1Var2.f(g53Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            iw4Var2 = iw4Var;
            i6 |= ih1Var2.f(iw4Var2) ? 256 : 128;
        } else {
            iw4Var2 = iw4Var;
        }
        if ((i4 & 3072) == 0) {
            i6 |= ih1Var2.h(bg1Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= ih1Var2.d(i) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            z2 = z;
            i6 |= ih1Var2.g(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((1572864 & i4) == 0) {
            i6 |= ih1Var2.d(i2) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= ih1Var2.d(i3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i6 |= ih1Var2.h(map) ? 67108864 : 33554432;
        }
        int i8 = i6 | 805306368;
        if ((i5 & 6) == 0) {
            i7 = i5 | ((i5 & 8) == 0 ? ih1Var2.f(null) : ih1Var2.h(null) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if (ih1Var2.U(i8 & 1, ((306783379 & i8) == 306783378 && (i7 & 3) == 2) ? false : true)) {
            w70.i0(i3, i2);
            ge.q(ih1Var2.j(ra4.a));
            ih1Var2.d0(1588900273);
            ih1Var2.q(false);
            boolean b2 = vg.b(rgVar2);
            boolean a2 = jh6.a(rgVar2);
            od1 od1Var = (od1) ih1Var2.j(qc0.k);
            if (b2 || a2) {
                ih1Var2.d0(1590195670);
                boolean z3 = (i8 & 14) == 4;
                Object P = ih1Var2.P();
                Object obj = yb0.a;
                if (z3 || P == obj) {
                    P = ux5.x(rgVar);
                    ih1Var2.m0(P);
                }
                w83 w83Var = (w83) P;
                rg rgVar3 = (rg) w83Var.getValue();
                boolean f = ih1Var2.f(w83Var);
                Object P2 = ih1Var2.P();
                if (f || P2 == obj) {
                    P2 = new uc(w83Var, (byte) 9);
                    ih1Var2.m0(P2);
                }
                int i9 = i8 << 6;
                j(g53Var, rgVar3, bg1Var, b2, map, iw4Var, i, z, i2, i3, od1Var, (bg1) P2, ih1Var2, ((i8 >> 3) & 910) | ((i8 >> 12) & 57344) | ((i8 << 9) & 458752) | (3670016 & i9) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192), ((i8 >> 21) & 896) | ((i7 << 12) & 57344));
                ih1Var2 = ih1Var2;
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(1589148149);
                yx.a(rgVar2, iw4Var2, od1Var, null, z2, ih1Var2);
                g53 W = W(g53Var, rgVar, iw4Var, bg1Var, i, z, i2, i3, od1Var, null, null, null, null);
                vz vzVar = vz.c;
                int hashCode = Long.hashCode(ih1Var2.T);
                g53 U = w70.U(ih1Var2, W);
                to3 l = ih1Var2.l();
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(gl2.g0);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(c53.t, ih1Var2, vzVar);
                lo4.d(c53.s, ih1Var2, l);
                lo4.c(ih1Var2);
                lo4.d(c53.r, ih1Var2, U);
                lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                ih1Var2.q(true);
                ih1Var2.q(false);
                ih1Var2 = ih1Var2;
            }
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: sx
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(i4 | 1);
                    int Z2 = e44.Z(i5);
                    rg rgVar4 = rg.this;
                    g53 g53Var2 = g53Var;
                    iw4 iw4Var3 = iw4Var;
                    bg1 bg1Var2 = bg1Var;
                    byte b3 = i;
                    boolean z4 = z;
                    int i10 = i2;
                    boolean z5 = i3;
                    Map map2 = map;
                    e44.e(rgVar4, g53Var2, iw4Var3, bg1Var2, b3, z4, i10, z5 ? 1 : 0, map2, (ih1) obj2, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final java.lang.String r19, final defpackage.g53 r20, final defpackage.iw4 r21, int r22, boolean r23, final int r24, int r25, defpackage.ps r26, defpackage.ih1 r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.f(java.lang.String, g53, iw4, int, boolean, int, int, ps, ih1, int, int):void");
    }

    public static i10 g(int i, int i2, b10 b10Var) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        b10 b10Var2 = b10.o;
        if (i3 != 0) {
            b10Var = b10Var2;
        }
        if (i == -2) {
            if (b10Var != b10Var2) {
                return new xc0(1, b10Var);
            }
            v40.b.getClass();
            return new i10(u40.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? b10Var == b10Var2 ? new i10(i) : new xc0(i, b10Var) : new i10(Integer.MAX_VALUE) : b10Var == b10Var2 ? new i10(0) : new xc0(1, b10Var);
        }
        if (b10Var == b10Var2) {
            return new xc0(1, b10.p);
        }
        kp.q("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static final void h(si1 si1Var, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        ih1Var.e0(1826081048);
        int i2 = (ih1Var.f(si1Var) ? 4 : 2) | i | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.h(zf1Var2) ? 256 : 128) | 3072;
        byte b2 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            d53 d53Var = d53.a;
            rm1.c(si1Var, th4.d(d53Var, 1.0f), null, null, null, d7.I(-1702803890, new e12(zf1Var, si1Var, zf1Var2, b2), ih1Var), ih1Var, (i2 & 14) | 196608, 28);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f12(si1Var, zf1Var, zf1Var2, g53Var2, i, (byte) 0);
        }
    }

    public static final void i(final si1 si1Var, final fb5 fb5Var, final zf1 zf1Var, final zf1 zf1Var2, final ab0 ab0Var, final g53 g53Var, final boolean z, final zf1 zf1Var3, final zf1 zf1Var4, final zf1 zf1Var5, final hs3 hs3Var, final hi1 hi1Var, final zf1 zf1Var6, final ku1 ku1Var, final zf1 zf1Var7, final boolean z2, ih1 ih1Var, final int i) {
        fb5Var.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(587331617);
        int i2 = i | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.f(fb5Var) ? 32 : 16) | (ih1Var.h(zf1Var2) ? 2048 : 1024) | (ih1Var.f(g53Var) ? 131072 : 65536) | (ih1Var.g(z) ? 1048576 : 524288) | (ih1Var.h(zf1Var3) ? 8388608 : 4194304) | (ih1Var.h(zf1Var4) ? 67108864 : 33554432) | (ih1Var.h(zf1Var5) ? 536870912 : 268435456);
        int i3 = (ih1Var.f(hs3Var) ? (char) 4 : (char) 2) | (ih1Var.d(hi1Var == null ? -1 : hi1Var.ordinal()) ? ' ' : (char) 16) | (ih1Var.h(zf1Var6) ? 256 : 128) | (ih1Var.d(ku1Var != null ? ku1Var.ordinal() : -1) ? 2048 : 1024) | (ih1Var.h(zf1Var7) ? 16384 : 8192) | (ih1Var.g(z2) ? 131072 : 65536);
        if (ih1Var.U(i2 & 1, ((i2 & 306783379) == 306783378 && (74899 & i3) == 74898) ? false : true)) {
            WeakHashMap weakHashMap = lf5.w;
            final qr2 qr2Var = new qr2(wn4.c(ih1Var).l, 16 | 15);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new uj5();
                ih1Var.m0(P);
            }
            final uj5 uj5Var = (uj5) P;
            g53 f = g53Var.f(th4.c);
            boolean f2 = ((i2 & 7168) == 2048) | ih1Var.f(qr2Var) | ((i3 & 14) == 4) | ((i2 & 14) == 4) | ((3670016 & i2) == 1048576) | ((29360128 & i2) == 8388608) | ((234881024 & i2) == 67108864) | ((i2 & 112) == 32) | ((i2 & 1879048192) == 536870912) | ih1Var.h(uj5Var) | ((i3 & 112) == 32) | ((458752 & i3) == 131072) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384);
            Object P2 = ih1Var.P();
            if (f2 || P2 == obj) {
                Object obj2 = new pg1() { // from class: g12
                    @Override // defpackage.pg1
                    public final Object f(Object obj3, Object obj4) {
                        Integer num;
                        ab0 ab0Var2;
                        boolean z3;
                        hp4 hp4Var = (hp4) obj3;
                        hp4Var.getClass();
                        long j = ((od0) obj4).a;
                        long a2 = od0.a(j, 0, 0, 0, 0, 10);
                        qr2 qr2Var2 = qr2.this;
                        hs3 hs3Var2 = hs3Var;
                        boolean z4 = z;
                        si1 si1Var2 = si1Var;
                        List O = hp4Var.O(new ab0(599109953, true, new i12(qr2Var2, hs3Var2, z4, si1Var2, zf1Var3, zf1Var4, fb5Var, zf1Var, zf1Var2, zf1Var5)), k12.o);
                        ArrayList arrayList = new ArrayList(w70.s(O, 10));
                        Iterator it = O.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((d33) it.next()).e(a2));
                        }
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            Integer valueOf = Integer.valueOf(((ar3) it2.next()).p);
                            while (it2.hasNext()) {
                                Integer valueOf2 = Integer.valueOf(((ar3) it2.next()).p);
                                if (valueOf.compareTo(valueOf2) < 0) {
                                    valueOf = valueOf2;
                                }
                            }
                            num = valueOf;
                        } else {
                            num = null;
                        }
                        int intValue = num != null ? num.intValue() : 0;
                        float L0 = hp4Var.L0(qr2Var2.d(hp4Var, hp4Var.getLayoutDirection()));
                        float L02 = hp4Var.L0(intValue);
                        float L03 = hp4Var.L0(qr2Var2.c(hp4Var, hp4Var.getLayoutDirection()));
                        zl3 zl3Var = new zl3(L0, L02, L03);
                        uj5 uj5Var2 = uj5Var;
                        ab0 ab0Var3 = uj5Var2.c;
                        ab0 ab0Var4 = ab0Var;
                        if (ab0Var3 != null && ab0Var4 == uj5Var2.a && zl3Var.equals(uj5Var2.b)) {
                            ab0Var2 = ab0Var3;
                            z3 = true;
                        } else {
                            uj5Var2.a = ab0Var4;
                            uj5Var2.b = zl3Var;
                            kk3 kk3Var = new kk3((Object) ab0Var4, (Object) new dk3(L0, L02, L03), (byte) 2);
                            z3 = true;
                            ab0Var2 = new ab0(199733464, true, kk3Var);
                            uj5Var2.c = ab0Var2;
                        }
                        List O2 = hp4Var.O(ab0Var2, k12.p);
                        ArrayList arrayList2 = new ArrayList(w70.s(O2, 10));
                        Iterator it3 = O2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((d33) it3.next()).e(j));
                        }
                        int d0 = hp4Var.d0(12.0f) + qr2Var2.b(hp4Var);
                        if (intValue > d0) {
                            d0 = hp4Var.d0(12.0f) + intValue;
                        }
                        int i4 = d0;
                        List O3 = hp4Var.O(new ab0(880803350, z3, new ii(qr2Var2, hi1Var, si1Var2, zf1Var6, ku1Var, zf1Var7, z2)), k12.q);
                        ArrayList arrayList3 = new ArrayList(w70.s(O3, 10));
                        Iterator it4 = O3.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((d33) it4.next()).e(a2));
                        }
                        return hp4Var.z0(od0.h(j), od0.g(j), t31.o, new e30((byte) 1, i4, arrayList, arrayList2, arrayList3));
                    }
                };
                ih1Var.m0(obj2);
                P2 = obj2;
            }
            ux5.c(f, (pg1) P2, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(fb5Var, zf1Var, zf1Var2, ab0Var, g53Var, z, zf1Var3, zf1Var4, zf1Var5, hs3Var, hi1Var, zf1Var6, ku1Var, zf1Var7, z2, i) { // from class: h12
                public final /* synthetic */ zf1 A;
                public final /* synthetic */ ku1 B;
                public final /* synthetic */ zf1 C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ fb5 p;
                public final /* synthetic */ zf1 q;
                public final /* synthetic */ zf1 r;
                public final /* synthetic */ ab0 s;
                public final /* synthetic */ g53 t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ zf1 v;
                public final /* synthetic */ zf1 w;
                public final /* synthetic */ zf1 x;
                public final /* synthetic */ hs3 y;
                public final /* synthetic */ hi1 z;

                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int Z = e44.Z(24961);
                    e44.i(si1.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (ih1) obj3, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [bg1] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r40v0, types: [ih1] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    public static final void j(final g53 g53Var, rg rgVar, final bg1 bg1Var, final boolean z, final Map map, final iw4 iw4Var, final int i, final boolean z2, final int i2, final int i3, final od1 od1Var, final bg1 bg1Var2, ih1 ih1Var, final int i4, final int i5) {
        int i6;
        iw4 iw4Var2;
        int i7;
        final uv4 uv4Var;
        v5 v5Var;
        dm3 dm3Var;
        w83 w83Var;
        List list;
        w83 w83Var2;
        ?? r25;
        Object obj;
        boolean z3;
        boolean z4;
        Object obj2;
        final rg rgVar2 = rgVar;
        ih1Var.e0(-2118572703);
        if ((i4 & 6) == 0) {
            i6 = (ih1Var.f(g53Var) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= ih1Var.f(rgVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= ih1Var.g(z) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= ih1Var.h(map) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            iw4Var2 = iw4Var;
            i6 |= ih1Var.f(iw4Var2) ? 131072 : 65536;
        } else {
            iw4Var2 = iw4Var;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= ih1Var.d(i) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= ih1Var.g(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= ih1Var.d(i2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= ih1Var.d(i3) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (ih1Var.h(od1Var) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= ih1Var.h(null) ? 32 : 16;
        }
        int i8 = i6;
        if ((i5 & 384) == 0) {
            i7 |= ih1Var.h(null) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= ih1Var.h(bg1Var2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= (32768 & i5) == 0 ? ih1Var.f(null) : ih1Var.h(null) ? 16384 : 8192;
        }
        if (ih1Var.U(i8 & 1, ((i8 & 306783379) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            boolean a2 = jh6.a(rgVar2);
            g70 g70Var = yb0.a;
            if (a2) {
                ih1Var.d0(145641571);
                boolean z5 = (i8 & 112) == 32;
                ?? P = ih1Var.P();
                uv4 uv4Var2 = P;
                if (z5 || P == g70Var) {
                    uv4 uv4Var3 = new uv4(rgVar2);
                    ih1Var.m0(uv4Var3);
                    uv4Var2 = uv4Var3;
                }
                uv4Var = uv4Var2;
                ih1Var.q(false);
            } else {
                ih1Var.d0(145707228);
                ih1Var.q(false);
                uv4Var = null;
            }
            if (jh6.a(rgVar2)) {
                ih1Var.d0(145905443);
                boolean f = ((i8 & 112) == 32) | ih1Var.f(uv4Var);
                ?? P2 = ih1Var.P();
                v5 v5Var2 = P2;
                if (f || P2 == g70Var) {
                    v5 v5Var3 = new v5(uv4Var, rgVar2, (byte) 6);
                    ih1Var.m0(v5Var3);
                    v5Var2 = v5Var3;
                }
                v5Var = v5Var2;
                ih1Var.q(false);
            } else {
                ih1Var.d0(146002721);
                boolean z6 = (i8 & 112) == 32;
                Object P3 = ih1Var.P();
                Object obj3 = P3;
                if (z6 || P3 == g70Var) {
                    la laVar = new la(rgVar2, (byte) 7);
                    ih1Var.m0(laVar);
                    obj3 = laVar;
                }
                v5Var = (zf1) obj3;
                ih1Var.q(false);
            }
            if (z) {
                dm3Var = vg.c(rgVar2, map);
                w83Var = null;
            } else {
                dm3Var = new dm3(null, null);
                w83Var = null;
            }
            List list2 = (List) dm3Var.o;
            List list3 = (List) dm3Var.p;
            if (z) {
                ih1Var.d0(146318828);
                ?? P4 = ih1Var.P();
                tm3 tm3Var = P4;
                if (P4 == g70Var) {
                    tm3 x = ux5.x(w83Var);
                    ih1Var.m0(x);
                    tm3Var = x;
                }
                list = list3;
                ih1Var.q(false);
                w83Var2 = tm3Var;
            } else {
                list = list3;
                ih1Var.d0(146406588);
                ih1Var.q(false);
                w83Var2 = w83Var;
            }
            if (z) {
                ih1Var.d0(146499837);
                boolean f2 = ih1Var.f(w83Var2);
                Object P5 = ih1Var.P();
                Object obj4 = P5;
                if (f2 || P5 == g70Var) {
                    uc ucVar = new uc(w83Var2, (byte) 10);
                    ih1Var.m0(ucVar);
                    obj4 = ucVar;
                }
                ih1Var.q(false);
                r25 = (bg1) obj4;
            } else {
                ih1Var.d0(146571260);
                ih1Var.q(false);
                r25 = w83Var;
            }
            int i9 = (i8 >> 3) & 14;
            w83 w83Var3 = w83Var2;
            zf1 zf1Var = v5Var;
            List list4 = list;
            yx.a(rgVar, iw4Var2, od1Var, list2, z2, ih1Var);
            rgVar2 = rgVar;
            rg rgVar3 = (rg) zf1Var.a();
            boolean h = ih1Var.h(uv4Var) | ((i8 & 896) == 256);
            Object P6 = ih1Var.P();
            Object obj5 = P6;
            if (h || P6 == g70Var) {
                tx txVar = new tx(uv4Var, bg1Var, (byte) 0);
                ih1Var.m0(txVar);
                obj5 = txVar;
            }
            g53 W = W(g53Var, rgVar3, iw4Var, (bg1) obj5, i, z2, i2, i3, od1Var, list2, r25, bg1Var2, null);
            if (z) {
                ih1Var.d0(147956465);
                boolean h2 = ih1Var.h(uv4Var);
                Object P7 = ih1Var.P();
                Object obj6 = P7;
                if (h2 || P7 == g70Var) {
                    final byte b2 = 1;
                    zf1 zf1Var2 = new zf1() { // from class: ux
                        @Override // defpackage.zf1
                        public final Object a() {
                            pv4 pv4Var;
                            pv4 pv4Var2;
                            byte b3 = b2;
                            boolean z7 = false;
                            rg rgVar4 = null;
                            uv4 uv4Var4 = uv4Var;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    if (uv4Var4 != null) {
                                        rg rgVar5 = uv4Var4.b;
                                        qv4 qv4Var = (qv4) uv4Var4.a.getValue();
                                        if (qv4Var != null && (pv4Var = qv4Var.a) != null) {
                                            rgVar4 = pv4Var.a;
                                        }
                                        z7 = x92.j(rgVar5, rgVar4);
                                    }
                                    return Boolean.valueOf(z7);
                                default:
                                    if (uv4Var4 != null) {
                                        rg rgVar6 = uv4Var4.b;
                                        qv4 qv4Var2 = (qv4) uv4Var4.a.getValue();
                                        if (qv4Var2 != null && (pv4Var2 = qv4Var2.a) != null) {
                                            rgVar4 = pv4Var2.a;
                                        }
                                        z7 = x92.j(rgVar6, rgVar4);
                                    }
                                    return Boolean.valueOf(z7);
                            }
                        }
                    };
                    ih1Var.m0(zf1Var2);
                    obj6 = zf1Var2;
                }
                zf1 zf1Var3 = (zf1) obj6;
                boolean f3 = ih1Var.f(w83Var3);
                Object P8 = ih1Var.P();
                Object obj7 = P8;
                if (f3 || P8 == g70Var) {
                    tc tcVar = new tc(w83Var3, (byte) 5);
                    ih1Var.m0(tcVar);
                    obj7 = tcVar;
                }
                ua uaVar = new ua(zf1Var3, (zf1) obj7, (byte) 2);
                ih1Var.q(false);
                obj = uaVar;
            } else {
                ih1Var.d0(147779703);
                boolean h3 = ih1Var.h(uv4Var);
                Object P9 = ih1Var.P();
                if (h3 || P9 == g70Var) {
                    z4 = false;
                    final boolean z7 = false ? 1 : 0;
                    zf1 zf1Var4 = new zf1() { // from class: ux
                        @Override // defpackage.zf1
                        public final Object a() {
                            pv4 pv4Var;
                            pv4 pv4Var2;
                            byte b3 = z7;
                            boolean z72 = false;
                            rg rgVar4 = null;
                            uv4 uv4Var4 = uv4Var;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    if (uv4Var4 != null) {
                                        rg rgVar5 = uv4Var4.b;
                                        qv4 qv4Var = (qv4) uv4Var4.a.getValue();
                                        if (qv4Var != null && (pv4Var = qv4Var.a) != null) {
                                            rgVar4 = pv4Var.a;
                                        }
                                        z72 = x92.j(rgVar5, rgVar4);
                                    }
                                    return Boolean.valueOf(z72);
                                default:
                                    if (uv4Var4 != null) {
                                        rg rgVar6 = uv4Var4.b;
                                        qv4 qv4Var2 = (qv4) uv4Var4.a.getValue();
                                        if (qv4Var2 != null && (pv4Var2 = qv4Var2.a) != null) {
                                            rgVar4 = pv4Var2.a;
                                        }
                                        z72 = x92.j(rgVar6, rgVar4);
                                    }
                                    return Boolean.valueOf(z72);
                            }
                        }
                    };
                    ih1Var.m0(zf1Var4);
                    obj2 = zf1Var4;
                } else {
                    z4 = false;
                    obj2 = P9;
                }
                obj = new ns2((zf1) obj2);
                ih1Var.q(z4);
            }
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, W);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, obj);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            if (uv4Var == null) {
                ih1Var.d0(-433557001);
                z3 = false;
            } else {
                z3 = false;
                ih1Var.d0(-291080374);
                uv4Var.a(0, ih1Var);
            }
            ih1Var.q(z3);
            if (list4 == null) {
                ih1Var.d0(-433506223);
            } else {
                ih1Var.d0(-433506222);
                vg.a(rgVar2, list4, ih1Var, i9);
            }
            ih1Var.q(z3);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: vx
                @Override // defpackage.pg1
                public final Object f(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    int Z = e44.Z(i4 | 1);
                    int Z2 = e44.Z(i5);
                    g53 g53Var2 = g53.this;
                    rg rgVar4 = rgVar2;
                    bg1 bg1Var3 = bg1Var;
                    boolean z8 = z;
                    Map map2 = map;
                    iw4 iw4Var3 = iw4Var;
                    byte b3 = i;
                    boolean z9 = z2;
                    int i10 = i2;
                    boolean z10 = i3;
                    od1 od1Var2 = od1Var;
                    bg1 bg1Var4 = bg1Var2;
                    e44.j(g53Var2, rgVar4, bg1Var3, z8, map2, iw4Var3, b3, z9, i10, z10 ? 1 : 0, od1Var2, bg1Var4, (ih1) obj8, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void k(final fb5 fb5Var, final si1 si1Var, final zf1 zf1Var, final zf1 zf1Var2, final zf1 zf1Var3, g53 g53Var, ih1 ih1Var, final int i) {
        final g53 g53Var2;
        int i2;
        ih1Var.e0(306244616);
        int i3 = i | (ih1Var.f(fb5Var) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.h(zf1Var2) ? 2048 : 1024) | (ih1Var.h(zf1Var3) ? 16384 : 8192) | 196608;
        if (!ih1Var.U(i3 & 1, (74899 & i3) != 74898)) {
            ih1Var.X();
            g53Var2 = g53Var;
        } else {
            if (!(fb5Var instanceof db5)) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new pg1(i, zf1Var, zf1Var2, zf1Var3, si1Var, fb5Var) { // from class: b12
                        public final /* synthetic */ fb5 o;
                        public final /* synthetic */ si1 p;
                        public final /* synthetic */ zf1 q;
                        public final /* synthetic */ zf1 r;
                        public final /* synthetic */ zf1 s;

                        {
                            this.o = fb5Var;
                            this.p = si1Var;
                            this.q = zf1Var;
                            this.r = zf1Var2;
                            this.s = zf1Var3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int Z = e44.Z(1);
                            e44.k(this.o, this.p, this.q, this.r, this.s, d53.a, (ih1) obj, Z);
                            return t45.a;
                        }
                    };
                    return;
                }
                return;
            }
            int ordinal = ((db5) fb5Var).a.ordinal();
            if (ordinal == 0) {
                i2 = 2131755041;
            } else if (ordinal == 1) {
                i2 = 2131755044;
            } else {
                if (ordinal != 2) {
                    kp.r();
                    return;
                }
                i2 = 2131755040;
            }
            final int i4 = i2;
            d53 d53Var = d53.a;
            rm1.c(si1Var, th4.d(d53Var, 1.0f), null, null, null, d7.I(-982465902, new qg1() { // from class: c12
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((z80) obj).getClass();
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        nv4.b(ho4.d(i4, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.g, ih1Var2, 0, 0, 131070);
                        u44 a2 = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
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
                        zf1 zf1Var4 = zf1Var;
                        si1 si1Var2 = si1Var;
                        hj1.a(zf1Var4, si1Var2, null, false, vi1.p, null, null, dy5.c, ih1Var2, 12607488, 108);
                        db5 db5Var = (db5) fb5Var;
                        vj3 vj3Var = db5Var.c;
                        vi1 vi1Var = vi1.q;
                        if (vj3Var != null) {
                            ih1Var2.d0(-1225508734);
                            hj1.a(zf1Var2, si1Var2, null, false, vi1Var, null, null, dy5.d, ih1Var2, 12607488, 108);
                            ih1Var2.q(false);
                        } else if (db5Var.a == mr4.o) {
                            ih1Var2.d0(-1225255712);
                            hj1.a(zf1Var3, si1Var2, null, false, vi1Var, null, null, dy5.e, ih1Var2, 12607488, 108);
                            ih1Var2.q(false);
                        } else {
                            ih1Var2.d0(-1224967412);
                            ih1Var2.q(false);
                        }
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i3 >> 3) & 14) | 196608, 28);
            g53Var2 = d53Var;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1(si1Var, zf1Var, zf1Var2, zf1Var3, g53Var2, i) { // from class: d12
                public final /* synthetic */ si1 p;
                public final /* synthetic */ zf1 q;
                public final /* synthetic */ zf1 r;
                public final /* synthetic */ zf1 s;
                public final /* synthetic */ g53 t;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    e44.k(fb5.this, this.p, this.q, this.r, this.s, this.t, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void l(hs3 hs3Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        ih1Var.e0(-226666149);
        int i2 = i | (ih1Var.f(hs3Var) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | 384;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            d53 d53Var = d53.a;
            rm1.c(si1Var, kp0.V(th4.d(d53Var, 1.0f), "homeUpdate"), null, null, null, d7.I(1496067045, new fr1(hs3Var, (byte) 10), ih1Var), ih1Var, ((i2 >> 3) & 14) | 196608, 28);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kl((byte) 24, i, hs3Var, si1Var, g53Var2);
        }
    }

    public static final void m(ha haVar, n63 n63Var) {
        if (n63Var instanceof oi3) {
            ha.b(haVar, ((oi3) n63Var).h);
            return;
        }
        if (n63Var instanceof pi3) {
            ha.c(haVar, ((pi3) n63Var).h);
        } else if (n63Var instanceof ni3) {
            ha.a(haVar, ((ni3) n63Var).h);
        } else {
            kp.r();
        }
    }

    public static final void n(int i) {
        if (i >= 1) {
            return;
        }
        k64.a(ru3.j(i, "Expected positive parallelism level, but got "));
    }

    public static g53 o(g53 g53Var, u73 u73Var, boolean z, t34 t34Var, zf1 zf1Var, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return g53Var.f(new u60(u73Var, false, z, null, t34Var, zf1Var));
    }

    public static g53 p(g53 g53Var, boolean z, String str, t34 t34Var, zf1 zf1Var, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return g53Var.f(new u60(null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : t34Var, zf1Var));
    }

    public static final Object q(ne0 ne0Var, ia1 ia1Var, qg1 qg1Var, ha1[] ha1VarArr) {
        d90 d90Var = new d90(null, ia1Var, qg1Var, ha1VarArr);
        ja1 ja1Var = new ja1(ne0Var, ne0Var.g());
        Object k = wn4.k(ja1Var, true, ja1Var, d90Var);
        return k == bi0.o ? k : t45.a;
    }

    public static g53 r(g53 g53Var, u73 u73Var, boolean z, t34 t34Var, zf1 zf1Var, zf1 zf1Var2, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        return g53Var.f(new e90(zf1Var2, (i & 64) != 0 ? null : zf1Var, u73Var, (i & 16) != 0 ? null : t34Var, false, z2));
    }

    public static g53 s(g53 g53Var, t34 t34Var, zf1 zf1Var, zf1 zf1Var2) {
        return g53Var.f(new e90(zf1Var2, zf1Var, null, t34Var, true, true));
    }

    public static final Object t(ne0 ne0Var, bg1 bg1Var, c44 c44Var) {
        return (c44Var.g() && c44Var.i() && c44Var.h()) ? bg1Var.k(ne0Var) : ne0Var.g().q(a40.q) == null ? bg1Var.k(ne0Var) : b0(ne0Var, bg1Var, c44Var);
    }

    public static final g53 u(g53 g53Var, qr2 qr2Var) {
        return g53Var.f(new r45(qr2Var));
    }

    public static final rm3 v() {
        return new rm3(0L);
    }

    public static void w(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z90 z90Var = (z90) obj;
            ym0 ym0Var = new ym0(z90Var);
            for (jx3 jx3Var : z90Var.b) {
                boolean z = z90Var.e;
                zm0 zm0Var = new zm0(jx3Var, z);
                if (!hashMap.containsKey(zm0Var)) {
                    hashMap.put(zm0Var, new HashSet());
                }
                Set set = (Set) hashMap.get(zm0Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + jx3Var + ".");
                }
                set.add(ym0Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (ym0 ym0Var2 : (Set) it.next()) {
                for (yu0 yu0Var : ym0Var2.a.c) {
                    if (yu0Var.c == 0) {
                        Set<ym0> set2 = (Set) hashMap.get(new zm0(yu0Var.a, yu0Var.b == 2));
                        if (set2 != null) {
                            for (ym0 ym0Var3 : set2) {
                                ym0Var2.b.add(ym0Var3);
                                ym0Var3.c.add(ym0Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            ym0 ym0Var4 = (ym0) it3.next();
            if (ym0Var4.c.isEmpty()) {
                hashSet2.add(ym0Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            ym0 ym0Var5 = (ym0) hashSet2.iterator().next();
            hashSet2.remove(ym0Var5);
            i++;
            Iterator it4 = ym0Var5.b.iterator();
            while (it4.hasNext()) {
                ym0 ym0Var6 = (ym0) it4.next();
                ym0Var6.c.remove(ym0Var5);
                if (ym0Var6.c.isEmpty()) {
                    hashSet2.add(ym0Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ym0 ym0Var7 = (ym0) it5.next();
            if (!ym0Var7.c.isEmpty() && !ym0Var7.b.isEmpty()) {
                arrayList2.add(ym0Var7.a);
            }
        }
        throw new zu0(arrayList2);
    }

    public static void x(h01 h01Var, n63 n63Var, w00 w00Var, float f, to4 to4Var, int i) {
        float f2 = (i & 4) != 0 ? 1.0f : f;
        ux5 ux5Var = (i & 8) != 0 ? b81.k : to4Var;
        if (n63Var instanceof oi3) {
            vy3 vy3Var = ((oi3) n63Var).h;
            float f3 = vy3Var.a;
            h01Var.b0(w00Var, (Float.floatToRawIntBits(vy3Var.b) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), U(vy3Var), f2, ux5Var, 3);
            return;
        }
        if (!(n63Var instanceof pi3)) {
            if (n63Var instanceof ni3) {
                h01Var.f0(((ni3) n63Var).h, w00Var, f2, ux5Var, 3);
                return;
            } else {
                kp.r();
                return;
            }
        }
        pi3 pi3Var = (pi3) n63Var;
        ha haVar = pi3Var.i;
        if (haVar != null) {
            h01Var.f0(haVar, w00Var, f2, ux5Var, 3);
            return;
        }
        m44 m44Var = pi3Var.h;
        float f4 = m44Var.b;
        float f5 = m44Var.a;
        float intBitsToFloat = Float.intBitsToFloat((int) (m44Var.h >> 32));
        h01Var.c0(w00Var, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(m44Var.c - f5) << 32) | (Float.floatToRawIntBits(m44Var.d - f4) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), f2, ux5Var);
    }

    public static void y(h01 h01Var, n63 n63Var, long j) {
        b81 b81Var = b81.k;
        if (n63Var instanceof oi3) {
            vy3 vy3Var = ((oi3) n63Var).h;
            float f = vy3Var.a;
            float f2 = vy3Var.b;
            h01Var.C0(j, (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), U(vy3Var), 1.0f, b81Var, 3);
            return;
        }
        if (!(n63Var instanceof pi3)) {
            if (n63Var instanceof ni3) {
                h01Var.h0(((ni3) n63Var).h, j, 1.0f, b81Var);
                return;
            } else {
                kp.r();
                return;
            }
        }
        pi3 pi3Var = (pi3) n63Var;
        ha haVar = pi3Var.i;
        if (haVar != null) {
            h01Var.h0(haVar, j, 1.0f, b81Var);
            return;
        }
        m44 m44Var = pi3Var.h;
        float f3 = m44Var.b;
        float f4 = m44Var.a;
        float intBitsToFloat = Float.intBitsToFloat((int) (m44Var.h >> 32));
        float f5 = m44Var.c - f4;
        float f6 = m44Var.d - f3;
        h01Var.H(j, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), b81Var);
    }

    public static final boolean z(long j, long j2) {
        return j == j2;
    }
}
