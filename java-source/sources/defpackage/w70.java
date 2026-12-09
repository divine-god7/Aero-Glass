package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class w70 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];
    public static final j70 d = new j70(0.36f, 0.5f);
    public static final j70 e = new j70(0.55f, 0.7f);
    public static final n35 f = new n35(new z25(1), new z25(18));
    public static final n35 g = new n35(new z25(2), new z25(3));
    public static final n35 h = new n35(new z25(4), new z25(5));
    public static final n35 i = new n35(new z25(6), new z25(7));
    public static final n35 j = new n35(new z25(8), new z25(9));
    public static final n35 k = new n35(new z25(10), new z25(11));
    public static final n35 l = new n35(new z25(12), new z25(13));
    public static final n35 m = new n35(new z25(14), new z25(15));
    public static final n35 n = new n35(new z25(16), new z25(17));

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r1.m(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0054, B:20:0x0069, B:22:0x0071, B:32:0x0045, B:35:0x0050), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0083 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(defpackage.ia1 r7, defpackage.v40 r8, boolean r9, defpackage.pe0 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.ma1
            if (r0 == 0) goto L13
            r0 = r10
            ma1 r0 = (defpackage.ma1) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            ma1 r0 = new ma1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.v
            int r1 = r0.w
            r2 = 2
            r3 = 1
            r4 = 0
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L49
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L37
            boolean r9 = r0.u
            d10 r7 = r0.t
            v40 r8 = r0.s
            ia1 r1 = r0.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L54
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r4
        L3d:
            boolean r9 = r0.u
            d10 r7 = r0.t
            v40 r8 = r0.s
            ia1 r1 = r0.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L35
            goto L69
        L49:
            defpackage.u42.R(r10)
            boolean r10 = r7 instanceof defpackage.cy4
            if (r10 != 0) goto La5
            d10 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L54:
            r0.r = r7     // Catch: java.lang.Throwable -> L35
            r0.s = r8     // Catch: java.lang.Throwable -> L35
            r0.t = r10     // Catch: java.lang.Throwable -> L35
            r0.u = r9     // Catch: java.lang.Throwable -> L35
            r0.w = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L65
            goto L85
        L65:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L86
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.r = r1     // Catch: java.lang.Throwable -> L35
            r0.s = r8     // Catch: java.lang.Throwable -> L35
            r0.t = r7     // Catch: java.lang.Throwable -> L35
            r0.u = r9     // Catch: java.lang.Throwable -> L35
            r0.w = r2     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.m(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L85:
            return r5
        L86:
            if (r9 == 0) goto L8b
            r8.e(r4)
        L8b:
            t45 r7 = defpackage.t45.a
            return r7
        L8e:
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r9 == 0) goto La4
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L99
            r4 = r7
            java.util.concurrent.CancellationException r4 = (java.util.concurrent.CancellationException) r4
        L99:
            if (r4 != 0) goto La1
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r4 = defpackage.yv6.a(r9, r7)
        La1:
            r8.e(r4)
        La4:
            throw r10
        La5:
            cy4 r7 = (defpackage.cy4) r7
            java.lang.Throwable r7 = r7.o
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w70.A(ia1, v40, boolean, pe0):java.lang.Object");
    }

    public static final ok2 B(ok2 ok2Var) {
        ok2 ok2Var2;
        ok2 l2 = ok2Var.l();
        while (true) {
            ok2 ok2Var3 = l2;
            ok2Var2 = ok2Var;
            ok2Var = ok2Var3;
            if (ok2Var == null) {
                break;
            }
            l2 = ok2Var.l();
        }
        cb3 cb3Var = ok2Var2 instanceof cb3 ? (cb3) ok2Var2 : null;
        if (cb3Var == null) {
            return ok2Var2;
        }
        cb3 cb3Var2 = cb3Var.K;
        while (true) {
            cb3 cb3Var3 = cb3Var2;
            cb3 cb3Var4 = cb3Var;
            cb3Var = cb3Var3;
            if (cb3Var == null) {
                return cb3Var4;
            }
            cb3Var2 = cb3Var.K;
        }
    }

    public static ph0 C(ph0 ph0Var, qh0 qh0Var) {
        qh0Var.getClass();
        if (x92.j(ph0Var.getKey(), qh0Var)) {
            return ph0Var;
        }
        return null;
    }

    public static final dr0 D(rh0 rh0Var) {
        ph0 q = rh0Var.q(za6.p);
        dr0 dr0Var = q instanceof dr0 ? (dr0) q : null;
        return dr0Var == null ? qp0.a : dr0Var;
    }

    public static final boolean E(iw4 iw4Var) {
        mr3 mr3Var;
        yr3 yr3Var = iw4Var.c;
        j31 j31Var = (yr3Var == null || (mr3Var = yr3Var.a) == null) ? null : new j31(mr3Var.b);
        boolean z = false;
        if (j31Var != null && j31Var.a == 1) {
            z = true;
        }
        return !z;
    }

    public static w82 F(Collection collection) {
        collection.getClass();
        return new w82(0, collection.size() - 1, 1);
    }

    public static int G(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static Object H(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c20.b(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static Parcelable[] I(String str, Bundle bundle) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) c20.c(str, bundle) : bundle.getParcelableArray(str);
    }

    public static final u94 J(Object obj) {
        if (obj != u42.i) {
            return (u94) obj;
        }
        kp.w("Does not contain segment");
        return null;
    }

    public static final String K(s32 s32Var, bk bkVar) {
        dm3 a2;
        s32Var.getClass();
        String str = s32Var.h().e;
        if (str != null) {
            return str;
        }
        String str2 = bkVar.j;
        if (str2 == null || (a2 = vq6.a(str2)) == null) {
            return null;
        }
        return (String) a2.o;
    }

    public static final int L(zp zpVar, Object obj, int i2) {
        int i3 = zpVar.q;
        if (i3 == 0) {
            return -1;
        }
        try {
            int m2 = m(zpVar.o, i3, i2);
            if (m2 < 0 || x92.j(obj, zpVar.p[m2])) {
                return m2;
            }
            int i4 = m2 + 1;
            while (i4 < i3 && zpVar.o[i4] == i2) {
                if (x92.j(obj, zpVar.p[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = m2 - 1; i5 >= 0 && zpVar.o[i5] == i2; i5--) {
                if (x92.j(obj, zpVar.p[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            kp.d();
            return 0;
        }
    }

    public static final boolean M(Object obj) {
        return obj == u42.i;
    }

    public static final boolean N(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static String O(pb5 pb5Var, boolean z) {
        pb5Var.getClass();
        return String.format(Locale.ROOT, "%.3f_%.3f_%s", Arrays.copyOf(new Object[]{Double.valueOf(pb5Var.a()), Double.valueOf(pb5Var.b()), z ? "f" : "c"}, 3));
    }

    public static final g53 P(in2 in2Var, j00 j00Var, li3 li3Var) {
        return new en2(in2Var, j00Var, li3Var);
    }

    public static List Q(Object obj) {
        List singletonList = Collections.singletonList(obj);
        singletonList.getClass();
        return singletonList;
    }

    public static List R(Object... objArr) {
        if (objArr.length <= 0) {
            return s31.o;
        }
        List asList = Arrays.asList(objArr);
        asList.getClass();
        return asList;
    }

    public static List S(Object obj) {
        return obj != null ? Q(obj) : s31.o;
    }

    public static final g53 T(ih1 ih1Var, g53 g53Var) {
        if (g53Var.b(new j1((byte) 13))) {
            return g53Var;
        }
        ih1Var.Y(1219399079, 0, null, null);
        g53 g53Var2 = (g53) g53Var.a(new y(ih1Var, (byte) 3), d53.a);
        ih1Var.q(false);
        return g53Var2;
    }

    public static final g53 U(ih1 ih1Var, g53 g53Var) {
        ih1Var.d0(439770924);
        g53 T = T(ih1Var, g53Var);
        ih1Var.q(false);
        return T;
    }

    public static rh0 V(ph0 ph0Var, qh0 qh0Var) {
        qh0Var.getClass();
        return x92.j(ph0Var.getKey(), qh0Var) ? p31.o : ph0Var;
    }

    public static ArrayList W(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new qp(objArr));
    }

    public static final List X(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : Q(list.get(0)) : s31.o;
    }

    public static g53 Y(g53 g53Var, am3 am3Var, h4 h4Var, be0 be0Var, float f2, d80 d80Var, int i2) {
        if ((i2 & 4) != 0) {
            h4Var = g70.t;
        }
        h4 h4Var2 = h4Var;
        if ((i2 & 16) != 0) {
            f2 = 1.0f;
        }
        return g53Var.f(new bm3(am3Var, h4Var2, be0Var, f2, d80Var));
    }

    public static rh0 Z(ph0 ph0Var, rh0 rh0Var) {
        rh0Var.getClass();
        return rh0Var == p31.o ? ph0Var : (rh0) rh0Var.t(new eb0((byte) 6), ph0Var);
    }

    public static final void a(final qj qjVar, final si1 si1Var, final s32 s32Var, final bg1 bg1Var, final zf1 zf1Var, final zf1 zf1Var2, final bg1 bg1Var2, ih1 ih1Var, final int i2) {
        int i3;
        final s32 s32Var2;
        final bg1 bg1Var3;
        s32Var.getClass();
        bg1Var.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(-841204299);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ih1Var.f(qjVar) : ih1Var.h(qjVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            s32Var2 = s32Var;
            i3 |= ih1Var.f(s32Var2) ? 256 : 128;
        } else {
            s32Var2 = s32Var;
        }
        if ((i2 & 3072) == 0) {
            bg1Var3 = bg1Var;
            i3 |= ih1Var.h(bg1Var3) ? 2048 : 1024;
        } else {
            bg1Var3 = bg1Var;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.h(zf1Var2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ih1Var.h(bg1Var2) ? 1048576 : 524288;
        }
        if (ih1Var.U(i3 & 1, (599187 & i3) != 599186)) {
            final byte b2 = 1;
            b33.e(qjVar instanceof pj ? (pj) qjVar : null, null, false, d7.I(1439264735, new rg1() { // from class: sj
                @Override // defpackage.rg1
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i4;
                    int i5;
                    byte b3 = b2;
                    t45 t45Var = t45.a;
                    switch (b3) {
                        case u42.s /* 0 */:
                            yf yfVar = (yf) obj;
                            nj njVar = (nj) obj2;
                            ih1 ih1Var2 = (ih1) obj3;
                            int intValue = ((Integer) obj4).intValue();
                            yfVar.getClass();
                            njVar.getClass();
                            if ((intValue & 6) == 0) {
                                i4 = ((intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2) | intValue;
                            } else {
                                i4 = intValue;
                            }
                            if ((intValue & 48) == 0) {
                                i4 |= ih1Var2.f(njVar) ? 32 : 16;
                            }
                            if (!ih1Var2.U(i4 & 1, (i4 & 147) != 146)) {
                                ih1Var2.X();
                                break;
                            } else {
                                nm3.a(njVar.a, njVar.b, si1Var, s32Var2, bg1Var3, zf1Var2, null, yfVar, ih1Var2, (i4 << 21) & 29360128);
                                break;
                            }
                        default:
                            yf yfVar2 = (yf) obj;
                            pj pjVar = (pj) obj2;
                            ih1 ih1Var3 = (ih1) obj3;
                            int intValue2 = ((Integer) obj4).intValue();
                            yfVar2.getClass();
                            pjVar.getClass();
                            if ((intValue2 & 6) == 0) {
                                i5 = ((intValue2 & 8) == 0 ? ih1Var3.f(yfVar2) : ih1Var3.h(yfVar2) ? 4 : 2) | intValue2;
                            } else {
                                i5 = intValue2;
                            }
                            if ((intValue2 & 48) == 0) {
                                i5 |= ih1Var3.f(pjVar) ? 32 : 16;
                            }
                            if (!ih1Var3.U(i5 & 1, (i5 & 147) != 146)) {
                                ih1Var3.X();
                                break;
                            } else {
                                w70.e(pjVar.a, si1Var, s32Var2, bg1Var3, zf1Var2, null, yfVar2, ih1Var3, (i5 << 18) & 3670016);
                                break;
                            }
                    }
                    return t45Var;
                }
            }, ih1Var), ih1Var, 3072, 6);
            b33.e(qjVar instanceof oj ? (oj) qjVar : null, null, false, d7.I(26350980, new rg1() { // from class: rj
                @Override // defpackage.rg1
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i4;
                    yf yfVar = (yf) obj;
                    oj ojVar = (oj) obj2;
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    yfVar.getClass();
                    ojVar.getClass();
                    if ((intValue & 6) == 0) {
                        i4 = ((intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2) | intValue;
                    } else {
                        i4 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i4 |= ih1Var2.f(ojVar) ? 32 : 16;
                    }
                    if (ih1Var2.U(i4 & 1, (i4 & 147) != 146)) {
                        w70.b(ojVar.a, si1Var, zf1Var, zf1Var2, null, yfVar, ih1Var2, (i4 << 15) & 458752);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
            final byte b3 = 0;
            b33.e(qjVar instanceof nj ? (nj) qjVar : null, null, false, d7.I(567677621, new rg1() { // from class: sj
                @Override // defpackage.rg1
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i4;
                    int i5;
                    byte b32 = b3;
                    t45 t45Var = t45.a;
                    switch (b32) {
                        case u42.s /* 0 */:
                            yf yfVar = (yf) obj;
                            nj njVar = (nj) obj2;
                            ih1 ih1Var2 = (ih1) obj3;
                            int intValue = ((Integer) obj4).intValue();
                            yfVar.getClass();
                            njVar.getClass();
                            if ((intValue & 6) == 0) {
                                i4 = ((intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2) | intValue;
                            } else {
                                i4 = intValue;
                            }
                            if ((intValue & 48) == 0) {
                                i4 |= ih1Var2.f(njVar) ? 32 : 16;
                            }
                            if (!ih1Var2.U(i4 & 1, (i4 & 147) != 146)) {
                                ih1Var2.X();
                                break;
                            } else {
                                nm3.a(njVar.a, njVar.b, si1Var, s32Var, bg1Var2, zf1Var2, null, yfVar, ih1Var2, (i4 << 21) & 29360128);
                                break;
                            }
                        default:
                            yf yfVar2 = (yf) obj;
                            pj pjVar = (pj) obj2;
                            ih1 ih1Var3 = (ih1) obj3;
                            int intValue2 = ((Integer) obj4).intValue();
                            yfVar2.getClass();
                            pjVar.getClass();
                            if ((intValue2 & 6) == 0) {
                                i5 = ((intValue2 & 8) == 0 ? ih1Var3.f(yfVar2) : ih1Var3.h(yfVar2) ? 4 : 2) | intValue2;
                            } else {
                                i5 = intValue2;
                            }
                            if ((intValue2 & 48) == 0) {
                                i5 |= ih1Var3.f(pjVar) ? 32 : 16;
                            }
                            if (!ih1Var3.U(i5 & 1, (i5 & 147) != 146)) {
                                ih1Var3.X();
                                break;
                            } else {
                                w70.e(pjVar.a, si1Var, s32Var, bg1Var2, zf1Var2, null, yfVar2, ih1Var3, (i5 << 18) & 3670016);
                                break;
                            }
                    }
                    return t45Var;
                }
            }, ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: tj
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    w70.a(qj.this, si1Var, s32Var, bg1Var, zf1Var, zf1Var2, bg1Var2, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void a0(int i2, int i3) {
        if (i3 < 0) {
            kp.q(ru3.k(i3, "fromIndex (0) is greater than toIndex (", ")."));
        } else {
            if (i3 <= i2) {
                return;
            }
            kp.m(ru3.n("toIndex (", i3, ") is greater than size (", i2, ")."));
        }
    }

    public static final void b(bk bkVar, si1 si1Var, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, yf yfVar, ih1 ih1Var, int i2) {
        int i3;
        si1 si1Var2;
        g53 g53Var2;
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(1180737319);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(bkVar) ? 4 : 2) | i2;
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
            i3 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(zf1Var2) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i2) == 0) {
            i4 |= (262144 & i2) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 131072 : 65536;
        }
        if (ih1Var.U(i4 & 1, (74899 & i4) != 74898)) {
            String e2 = ho4.e(2131755174, new Object[]{bkVar.b}, ih1Var);
            String d2 = ho4.d(2131755173, ih1Var);
            List R = R(new g4(ho4.d(2131755172, ih1Var), false, zf1Var2, 4), new g4(ho4.d(2131755171, ih1Var), false, zf1Var, 6));
            d53 d53Var = d53.a;
            int i5 = i4 << 3;
            b26.b(e2, R, si1Var2, zf1Var2, kp0.V(d53Var, "hideApp"), d2, yfVar, ih1Var, (i5 & 3670016) | (i4 & 7168) | (i5 & 896), 0);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xj(bkVar, si1Var, zf1Var, zf1Var2, g53Var2, yfVar, i2);
        }
    }

    public static final k13 b0(d7 d7Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        Object p3Var;
        d7 d7Var2;
        ux5.F(d7Var, ih1Var);
        Object F = ux5.F(bg1Var, ih1Var);
        Object[] objArr = new Object[0];
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (P == obj) {
            P = new l3((byte) 1);
            ih1Var.m0(P);
        }
        String str = (String) ux5.C(objArr, (zf1) P, ih1Var, 48);
        s3 s3Var = (s3) ih1Var.j(st2.a);
        if (s3Var == null) {
            ih1Var.d0(1213380307);
            Object obj2 = (Context) ih1Var.j(e7.b);
            while (true) {
                if (!(obj2 instanceof ContextWrapper)) {
                    obj2 = null;
                    break;
                }
                if (obj2 instanceof s3) {
                    break;
                }
                obj2 = ((ContextWrapper) obj2).getBaseContext();
            }
            s3Var = (s3) obj2;
        } else {
            ih1Var.d0(1213379439);
        }
        ih1Var.q(false);
        if (s3Var == null) {
            kp.w("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        Object obj3 = ((la0) s3Var).w;
        Object P2 = ih1Var.P();
        if (P2 == obj) {
            P2 = new j3();
            ih1Var.m0(P2);
        }
        j3 j3Var = (j3) P2;
        Object P3 = ih1Var.P();
        if (P3 == obj) {
            P3 = new k13(j3Var);
            ih1Var.m0(P3);
        }
        k13 k13Var = (k13) P3;
        boolean h2 = ih1Var.h(j3Var) | ih1Var.h(obj3) | ih1Var.f(str) | ih1Var.h(d7Var) | ih1Var.f(F);
        Object P4 = ih1Var.P();
        if (h2 || P4 == obj) {
            d7Var2 = d7Var;
            p3Var = new p3(j3Var, obj3, str, d7Var2, F, (byte) 0);
            ih1Var.m0(p3Var);
        } else {
            p3Var = P4;
            d7Var2 = d7Var;
        }
        kp0.k(obj3, str, d7Var2, (bg1) p3Var, ih1Var);
        return k13Var;
    }

    public static final void c(final xf2 xf2Var, b80 b80Var, ab0 ab0Var, ih1 ih1Var, final int i2, final int i3) {
        b80 b80Var2;
        int i4;
        ab0 ab0Var2;
        final b80 b80Var3;
        boolean z;
        ih1Var.e0(-280251138);
        int i5 = i2 | (ih1Var.h(xf2Var) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            b80Var2 = b80Var;
        } else {
            b80Var2 = b80Var;
            i4 = i5 | (ih1Var.f(b80Var2) ? 32 : 16);
        }
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            b80 b80Var4 = i6 != 0 ? null : b80Var2;
            ww4 ww4Var = xf2Var.G;
            if (ww4Var == null) {
                ww4Var = ww4.o;
            }
            boolean R = o35.R(ih1Var);
            int ordinal = ww4Var.ordinal();
            if (ordinal == 0) {
                z = R;
            } else if (ordinal == 1) {
                z = false;
            } else {
                if (ordinal != 2) {
                    kp.r();
                    return;
                }
                z = true;
            }
            View view = (View) ih1Var.j(e7.f);
            xu1 xu1Var = xf2Var.N;
            if (xu1Var == null) {
                xu1Var = xu1.STANDARD;
            }
            xu1 xu1Var2 = xu1Var;
            boolean z2 = xf2Var.O;
            Context context = (Context) ih1Var.j(e7.b);
            Boolean valueOf = Boolean.valueOf(z2);
            boolean g2 = ih1Var.g(z2) | ih1Var.h(context);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (g2 || P == obj) {
                P = new vz1(z2, context, null);
                ih1Var.m0(P);
            }
            hk2 hk2Var = (hk2) or4.Q(null, context, valueOf, (pg1) P, ih1Var, 6).getValue();
            boolean f2 = ih1Var.f(view) | ih1Var.d(xu1Var2.ordinal()) | ih1Var.f(hk2Var);
            Object P2 = ih1Var.P();
            if (f2 || P2 == obj) {
                Context context2 = view.getContext();
                context2.getClass();
                P2 = new lf2(view, u42.y(context2), xu1Var2.o, hk2Var);
                ih1Var.m0(P2);
            }
            lf2 lf2Var = (lf2) P2;
            q1 q1Var = xf2Var.H;
            b80 t = q1Var != null ? t(q1Var, z, b80Var4) : null;
            boolean z3 = xf2Var.M;
            f70 f70Var = xf2Var.B0;
            Boolean a2 = f70Var != null ? f70Var.a() : null;
            ss4 ss4Var = xf2Var.C0;
            ab0Var2 = ab0Var;
            tw4.a(z, t, z3, a2, ss4Var != null ? ss4Var.a() : null, d7.I(1856160247, new c00((Object) lf2Var, (Object) ab0Var2, (byte) 9), ih1Var), ih1Var, 196608, 0);
            b80Var3 = b80Var4;
        } else {
            ab0Var2 = ab0Var;
            ih1Var.X();
            b80Var3 = b80Var2;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            final ab0 ab0Var3 = ab0Var2;
            u.d = new pg1(b80Var3, ab0Var3, i2, i3) { // from class: se4
                public final /* synthetic */ b80 p;
                public final /* synthetic */ ab0 q;
                public final /* synthetic */ byte r;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.r = i3;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(385);
                    w70.c(xf2.this, this.p, this.q, (ih1) obj2, Z, this.r);
                    return t45.a;
                }
            };
        }
    }

    public static final x82 c0(vy3 vy3Var) {
        return new x82(Math.round(vy3Var.a), Math.round(vy3Var.b), Math.round(vy3Var.c), Math.round(vy3Var.d));
    }

    public static final void d(final Object obj, final int i2, final bo2 bo2Var, final ab0 ab0Var, ih1 ih1Var, final int i3) {
        int i4;
        ih1Var.e0(872548579);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.h(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var.h(bo2Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            boolean f2 = ih1Var.f(obj) | ih1Var.f(bo2Var);
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (f2 || P == obj2) {
                P = new zn2(obj, bo2Var);
                ih1Var.m0(P);
            }
            zn2 zn2Var = (zn2) P;
            zn2Var.c = i2;
            tm3 tm3Var = zn2Var.g;
            ww3 ww3Var = xq3.a;
            zn2 zn2Var2 = (zn2) ih1Var.j(ww3Var);
            xi4 x = x92.x();
            bg1 e2 = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            try {
                if (zn2Var2 != ((zn2) tm3Var.getValue())) {
                    tm3Var.setValue(zn2Var2);
                    if (zn2Var.d > 0) {
                        zn2 zn2Var3 = zn2Var.e;
                        if (zn2Var3 != null) {
                            zn2Var3.b();
                        }
                        if (zn2Var2 != null) {
                            zn2Var2.a();
                        } else {
                            zn2Var2 = null;
                        }
                        zn2Var.e = zn2Var2;
                    }
                }
                x92.Z(x, I, e2);
                boolean f3 = ih1Var.f(zn2Var);
                Object P2 = ih1Var.P();
                if (f3 || P2 == obj2) {
                    P2 = new e6(zn2Var, (byte) 15);
                    ih1Var.m0(P2);
                }
                kp0.i(zn2Var, (bg1) P2, ih1Var);
                b33.a(ww3Var.a(zn2Var), ab0Var, ih1Var, ((i4 >> 6) & 112) | 8);
            } catch (Throwable th) {
                x92.Z(x, I, e2);
                throw th;
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: ao2
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    w70.d(obj, i2, bo2Var, ab0Var, (ih1) obj3, e44.Z(i3 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void d0(Matrix matrix, float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[12];
        float f12 = fArr[13];
        float f13 = fArr[15];
        fArr[0] = f2;
        fArr[1] = f6;
        fArr[2] = f11;
        fArr[3] = f3;
        fArr[4] = f7;
        fArr[5] = f12;
        fArr[6] = f5;
        fArr[7] = f9;
        fArr[8] = f13;
        matrix.setValues(fArr);
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
        fArr[8] = f10;
    }

    public static final void e(bk bkVar, si1 si1Var, s32 s32Var, bg1 bg1Var, zf1 zf1Var, g53 g53Var, yf yfVar, ih1 ih1Var, int i2) {
        int i3;
        Object obj;
        g53 g53Var2;
        s32Var.getClass();
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(251380535);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(bkVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            obj = s32Var;
            i3 |= ih1Var.f(obj) ? 256 : 128;
        } else {
            obj = s32Var;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i2) == 0) {
            i4 |= (2097152 & i2) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 1048576 : 524288;
        }
        int i5 = i4;
        if (ih1Var.U(i5 & 1, (599187 & i5) != 599186)) {
            boolean f2 = ih1Var.f(bkVar.a);
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (f2 || P == obj2) {
                P = ux5.x(bkVar.b);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = U(ih1Var, c81Var);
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
            b33.d(yfVar, null, ih1Var, (i5 >> 18) & 14);
            String d2 = ho4.d(2131755233, ih1Var);
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "renameApp");
            boolean f3 = ((i5 & 7168) == 2048) | ih1Var.f(w83Var);
            Object P2 = ih1Var.P();
            if (f3 || P2 == obj2) {
                P2 = new uj(bg1Var, w83Var, (byte) 0);
                ih1Var.m0(P2);
            }
            int i6 = i5 >> 3;
            rm1.d(si1Var, V, d2, zf1Var, (zf1) P2, false, null, yfVar, null, d7.I(-908552600, new vj((Object) bkVar, obj, (Object) w83Var, (Object) bg1Var, (byte) 0), ih1Var), ih1Var, (i6 & 7168) | (i6 & 14) | 805306416 | (29360128 & (i5 << 3)), 352);
            ih1Var.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wj(bkVar, si1Var, s32Var, bg1Var, zf1Var, g53Var2, yfVar, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e0(int r4, java.lang.Object r5, defpackage.v14 r6, defpackage.qe1 r7, int r8) {
        /*
            boolean r0 = r5 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r5
        L5:
            r0 = r4 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L29
            qe1 r0 = r6.b
            boolean r0 = defpackage.x92.j(r0, r7)
            if (r0 != 0) goto L29
            qe1 r0 = defpackage.qe1.r
            int r3 = r7.compareTo(r0)
            if (r3 < 0) goto L29
            qe1 r3 = r6.b
            int r3 = r3.o
            int r0 = r0.o
            int r0 = defpackage.x92.p(r3, r0)
            if (r0 >= 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            r4 = r4 & 2
            if (r4 == 0) goto L36
            r6.getClass()
            if (r8 != 0) goto L34
            goto L36
        L34:
            r4 = r2
            goto L37
        L36:
            r4 = r1
        L37:
            if (r4 != 0) goto L3c
            if (r0 != 0) goto L3c
            return r5
        L3c:
            if (r0 == 0) goto L41
            int r7 = r7.o
            goto L45
        L41:
            qe1 r7 = r6.b
            int r7 = r7.o
        L45:
            if (r4 == 0) goto L4b
            if (r8 != r2) goto L4e
            r1 = r2
            goto L4e
        L4b:
            r6.getClass()
        L4e:
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5
            android.graphics.Typeface r4 = defpackage.sl6.a(r5, r7, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w70.e0(int, java.lang.Object, v14, qe1, int):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(defpackage.a84 r9, float r10, defpackage.gg r11, defpackage.mp0 r12, defpackage.bg1 r13, defpackage.pe0 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.si4
            if (r0 == 0) goto L13
            r0 = r14
            si4 r0 = (defpackage.si4) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            si4 r0 = new si4
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.u
            int r1 = r0.v
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            float r10 = r0.r
            bz3 r9 = r0.t
            gg r11 = r0.s
            defpackage.u42.R(r14)
            goto L69
        L2b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            r9 = 0
            return r9
        L32:
            defpackage.u42.R(r14)
            bz3 r5 = new bz3
            r5.<init>()
            java.lang.Object r14 = r11.b()
            java.lang.Number r14 = (java.lang.Number) r14
            float r14 = r14.floatValue()
            r1 = 0
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 != 0) goto L4b
            r14 = r2
            goto L4c
        L4b:
            r14 = 0
        L4c:
            r14 = r14 ^ r2
            ri4 r3 = new ri4
            r8 = 0
            r6 = r9
            r4 = r10
            r7 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r0.s = r11
            r0.t = r5
            r0.r = r4
            r0.v = r2
            java.lang.Object r9 = defpackage.ig6.d(r11, r12, r14, r3, r0)
            bi0 r10 = defpackage.bi0.o
            if (r9 != r10) goto L67
            return r10
        L67:
            r10 = r4
            r9 = r5
        L69:
            cg r12 = new cg
            float r9 = r9.o
            float r10 = r10 - r9
            java.lang.Float r9 = new java.lang.Float
            r9.<init>(r10)
            r12.<init>(r9, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w70.f(a84, float, gg, mp0, bg1, pe0):java.lang.Object");
    }

    public static void f0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final void g(eg egVar, a84 a84Var, bg1 bg1Var, float f2) {
        float f3;
        try {
            f3 = a84Var.a(f2);
        } catch (CancellationException unused) {
            egVar.a();
            f3 = 0.0f;
        }
        bg1Var.k(Float.valueOf(f3));
        if (Math.abs(f2 - f3) > 0.5f) {
            egVar.a();
        }
    }

    public static void g0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(defpackage.a84 r16, float r17, float r18, defpackage.gg r19, defpackage.fg r20, defpackage.bg1 r21, defpackage.pe0 r22) {
        /*
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof defpackage.ti4
            if (r2 == 0) goto L18
            r2 = r1
            ti4 r2 = (defpackage.ti4) r2
            int r3 = r2.w
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.w = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            ti4 r2 = new ti4
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.v
            int r2 = r8.w
            r9 = 0
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L36
            float r0 = r8.s
            float r2 = r8.r
            bz3 r3 = r8.u
            gg r4 = r8.t
            defpackage.u42.R(r1)
            r1 = r0
            r0 = r2
            goto L8f
        L36:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            r0 = 0
            return r0
        L3d:
            defpackage.u42.R(r1)
            bz3 r12 = new bz3
            r12.<init>()
            java.lang.Object r1 = r19.b()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r0)
            java.lang.Object r2 = r19.b()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 != 0) goto L64
            r2 = r3
            goto L65
        L64:
            r2 = 0
        L65:
            r6 = r2 ^ 1
            ri4 r10 = new ri4
            r15 = 1
            r13 = r16
            r11 = r18
            r14 = r21
            r10.<init>(r11, r12, r13, r14, r15)
            r2 = r19
            r8.t = r2
            r8.u = r12
            r8.r = r0
            r8.s = r1
            r8.w = r3
            r5 = r20
            r3 = r2
            r7 = r10
            java.lang.Object r2 = defpackage.ig6.e(r3, r4, r5, r6, r7, r8)
            bi0 r3 = defpackage.bi0.o
            if (r2 != r3) goto L8c
            return r3
        L8c:
            r4 = r19
            r3 = r12
        L8f:
            java.lang.Object r2 = r4.b()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r1 = r(r2, r1)
            cg r2 = new cg
            float r3 = r3.o
            float r0 = r0 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            r0 = 29
            gg r0 = defpackage.o35.D(r4, r9, r1, r0)
            r2.<init>(r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w70.h(a84, float, float, gg, fg, bg1, pe0):java.lang.Object");
    }

    public static final long h0(long j2) {
        g70 g70Var = q11.p;
        boolean z = j2 > 0;
        if (z) {
            long e2 = q11.e(j2, u42.U(999999L, s11.NANOSECONDS));
            return ((((int) e2) & 1) != 1 || q11.d(e2)) ? q11.f(e2, s11.MILLISECONDS) : e2 >> 1;
        }
        if (!z) {
            return 0L;
        }
        kp.r();
        return 0L;
    }

    public static float i(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float C = ru3.C(f2, f7, (((f4 * f7) + ((f3 * f6) + (f2 * f5))) - (f5 * f6)) - (f3 * f4), 0.5f);
        return C < 0.0f ? -C : C;
    }

    public static final void i0(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            k72.a("both minLines " + i2 + " and maxLines " + i3 + " must be greater than zero");
        }
        if (i2 <= i3) {
            return;
        }
        k72.a("minLines " + i2 + " must be less than or equal to maxLines " + i3);
    }

    public static ArrayList j(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new qp(objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(defpackage.pe0 r4) {
        /*
            boolean r0 = r4 instanceof defpackage.er0
            if (r0 == 0) goto L13
            r0 = r4
            er0 r0 = (defpackage.er0) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            er0 r0 = new er0
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.r
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L2b
            if (r1 == r2) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return
        L27:
            defpackage.u42.R(r4)
            goto L45
        L2b:
            defpackage.u42.R(r4)
            r0.s = r2
            x30 r4 = new x30
            ne0 r0 = defpackage.n63.E(r0)
            r4.<init>(r2, r0)
            r4.u()
            java.lang.Object r4 = r4.t()
            bi0 r0 = defpackage.bi0.o
            if (r4 != r0) goto L45
            return
        L45:
            defpackage.kp.o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w70.k(pe0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(defpackage.zv3 r4, defpackage.zf1 r5, defpackage.pe0 r6) {
        /*
            boolean r0 = r6 instanceof defpackage.wv3
            if (r0 == 0) goto L13
            r0 = r6
            wv3 r0 = (defpackage.wv3) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            wv3 r0 = new wv3
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.s
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            zf1 r5 = r0.r
            defpackage.u42.R(r6)     // Catch: java.lang.Throwable -> L28
            goto L61
        L28:
            r4 = move-exception
            goto L67
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L30:
            defpackage.u42.R(r6)
            rh0 r6 = r0.p
            r6.getClass()
            c53 r1 = defpackage.c53.x
            ph0 r6 = r6.q(r1)
            if (r6 != r4) goto L6b
            r0.r = r5     // Catch: java.lang.Throwable -> L28
            r0.t = r3     // Catch: java.lang.Throwable -> L28
            x30 r6 = new x30     // Catch: java.lang.Throwable -> L28
            ne0 r0 = defpackage.n63.E(r0)     // Catch: java.lang.Throwable -> L28
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L28
            r6.u()     // Catch: java.lang.Throwable -> L28
            vs1 r0 = new vs1     // Catch: java.lang.Throwable -> L28
            r0.<init>(r6, r3)     // Catch: java.lang.Throwable -> L28
            r4.m0(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r6.t()     // Catch: java.lang.Throwable -> L28
            bi0 r6 = defpackage.bi0.o
            if (r4 != r6) goto L61
            return r6
        L61:
            r5.a()
            t45 r4 = defpackage.t45.a
            return r4
        L67:
            r5.a()
            throw r4
        L6b:
            java.lang.String r4 = "awaitClose() can only be invoked from the producer context"
            defpackage.kp.w(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w70.l(zv3, zf1, pe0):java.lang.Object");
    }

    public static final int m(int[] iArr, int i2, int i3) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int n(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final vy3 o(ok2 ok2Var) {
        ok2 l2 = ok2Var.l();
        return l2 != null ? l2.N(ok2Var, true) : new vy3(0.0f, 0.0f, (int) (ok2Var.S() >> 32), (int) (ok2Var.S() & 4294967295L));
    }

    public static final vy3 p(ok2 ok2Var, boolean z) {
        ok2 B = B(ok2Var);
        float S = (int) (B.S() >> 32);
        float S2 = (int) (B.S() & 4294967295L);
        vy3 N = B.N(ok2Var, z);
        float f2 = N.a;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > S) {
                f2 = S;
            }
        }
        float f3 = N.b;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > S2) {
                f3 = S2;
            }
        }
        float f4 = N.c;
        if (z) {
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 <= S) {
                S = f4;
            }
            f4 = S;
        }
        float f5 = N.d;
        if (z) {
            float f6 = f5 >= 0.0f ? f5 : 0.0f;
            if (f6 <= S2) {
                S2 = f6;
            }
            f5 = S2;
        }
        if (f2 == f4 || f3 == f5) {
            return vy3.e;
        }
        long j2 = B.j((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        long j3 = B.j((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        long j4 = B.j((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L));
        long j5 = B.j((Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j5 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j4 >> 32));
        float min = Math.min(intBitsToFloat, Math.min(intBitsToFloat2, Math.min(intBitsToFloat3, intBitsToFloat4)));
        float max = Math.max(intBitsToFloat, Math.max(intBitsToFloat2, Math.max(intBitsToFloat3, intBitsToFloat4)));
        float intBitsToFloat5 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        return new vy3(min, Math.min(intBitsToFloat5, Math.min(intBitsToFloat6, Math.min(intBitsToFloat7, intBitsToFloat8))), max, Math.max(intBitsToFloat5, Math.max(intBitsToFloat6, Math.max(intBitsToFloat7, intBitsToFloat8))));
    }

    public static ws2 q(ws2 ws2Var) {
        ws2Var.i();
        ws2Var.q = true;
        return ws2Var.p > 0 ? ws2Var : ws2.r;
    }

    public static final float r(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return (f3 <= 0.0f ? f2 >= f3 : f2 <= f3) ? f2 : f3;
    }

    public static int s(Iterable iterable, int i2) {
        iterable.getClass();
        return iterable instanceof Collection ? ((Collection) iterable).size() : i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final b80 t(q1 q1Var, boolean z, b80 b80Var) {
        Float valueOf;
        j70 j70Var;
        long b2;
        q1Var.getClass();
        switch (q1Var.ordinal()) {
            case u42.s /* 0 */:
                return null;
            case 1:
                return new b80(z ? ro.h : ro.g);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new b80(z ? ro.j : ro.i);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new b80(z ? ro.f : ro.e);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new b80(z ? ro.l : ro.k);
            case 5:
                return new b80(z ? ro.n : ro.m);
            case 6:
                return new b80(z ? ro.d : ro.c);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new b80(z ? ro.p : ro.o);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                if (b80Var != null) {
                    float[] fArr = new float[3];
                    v80.d(x92.h0(b80Var.a), fArr);
                    float f2 = fArr[1];
                    if (f2 < 0.12f) {
                        b2 = z ? ro.p : ro.o;
                    } else {
                        if (f2 < 0.5f) {
                            f2 = 0.5f;
                        }
                        fArr[1] = f2;
                        if (z) {
                            valueOf = Float.valueOf(fArr[2]);
                            j70Var = e;
                        } else {
                            valueOf = Float.valueOf(fArr[2]);
                            j70Var = d;
                        }
                        fArr[2] = ((Number) b33.B(valueOf, j70Var)).floatValue();
                        b2 = x92.b(v80.a(fArr));
                    }
                    return new b80(b2);
                }
                return null;
            default:
                kp.r();
                return null;
        }
    }

    public static g53 u(g53 g53Var, qg1 qg1Var) {
        return g53Var.f(new xb0(qg1Var));
    }

    public static final int v(float f2, float f3, float f4, int i2, int i3) {
        if (i2 == i3) {
            return -1;
        }
        int i4 = i2 - 2;
        if (i4 < 0) {
            i4 = 0;
        }
        return b33.W((f4 * (i2 - 1 <= 1 ? r3 : 1)) + (f3 * i4) + f2);
    }

    public static final long w(long j2, s11 s11Var) {
        long j3;
        int ordinal = s11Var.ordinal();
        if (ordinal == 2) {
            j3 = 1;
        } else if (ordinal == 3) {
            j3 = 1000;
        } else if (ordinal == 4) {
            j3 = 60000;
        } else if (ordinal == 5) {
            j3 = 3600000;
        } else {
            if (ordinal != 6) {
                kp.l(s11Var, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j3 = 86400000;
        }
        if (j2 == 0) {
            return 0L;
        }
        if (j2 == 1) {
            if (j3 <= 4611686018427387903L) {
                return j3;
            }
        } else if (j3 != 1) {
            int numberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j2)) - Long.numberOfLeadingZeros(j3);
            if (numberOfLeadingZeros < 63) {
                return j2 * j3;
            }
            if (numberOfLeadingZeros <= 63) {
                long j4 = j2 * j3;
                if (j4 <= 4611686018427387903L) {
                    return j4;
                }
            }
        } else if (j2 <= 4611686018427387903L) {
            return j2;
        }
        return 4611686018427387903L;
    }

    public static ws2 x() {
        return new ws2(10);
    }

    public static final Object y(long j2, ne0 ne0Var) {
        if (j2 > 0) {
            x30 x30Var = new x30(1, n63.E(ne0Var));
            x30Var.u();
            if (j2 < Long.MAX_VALUE) {
                D(x30Var.s).j(j2, x30Var);
            }
            Object t = x30Var.t();
            if (t == bi0.o) {
                return t;
            }
        }
        return t45.a;
    }

    public static final ha1 z(ha1 ha1Var) {
        return ha1Var instanceof in4 ? ha1Var : ha1Var instanceof mx0 ? ha1Var : new mx0(ha1Var);
    }
}
