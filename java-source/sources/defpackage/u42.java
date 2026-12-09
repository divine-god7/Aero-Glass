package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class u42 {
    public static final m04 i;
    public static final m04 j;
    public static final m04 k;
    public static final /* synthetic */ int s = 0;
    public static final float t = 24.0f;
    public static final hg a = new hg(Float.POSITIVE_INFINITY);
    public static final ig b = new ig(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final jg c = new jg(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final kg d = new kg(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final hg e = new hg(Float.NEGATIVE_INFINITY);
    public static final ig f = new ig(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final jg g = new jg(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final kg h = new kg(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final gb4 l = new gb4("TestTagsAsResourceId", false, new cb4(3));
    public static final gb4 m = new gb4("AccessibilityClassName", true, new o64(25));
    public static final gb4 n = new gb4("CredentialRequest", false, new cb4(4));
    public static final m04 o = new m04((Object) "NO_THREAD_ELEMENTS", (byte) 23);
    public static final cb4 p = new cb4(6);
    public static final cb4 q = new cb4(7);
    public static final cb4 r = new cb4(8);

    static {
        byte b2 = 23;
        i = new m04("CLOSED", b2);
        j = new m04("REMOVED_TASK", b2);
        k = new m04("CLOSED_EMPTY", b2);
    }

    public static float A(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float abs = Math.abs(f2);
        float signum = Math.signum(f2);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            return signum * fArr2[binarySearch];
        }
        int i2 = -(binarySearch + 1);
        int i3 = i2 - 1;
        float f6 = 0.0f;
        if (i3 >= fArr.length - 1) {
            float f7 = fArr[fArr.length - 1];
            float f8 = fArr2[fArr.length - 1];
            if (f7 == 0.0f) {
                return 0.0f;
            }
            return (f8 / f7) * f2;
        }
        if (i3 == -1) {
            f3 = fArr[0];
            f4 = fArr2[0];
            f5 = 0.0f;
        } else {
            float f9 = fArr[i3];
            f3 = fArr[i2];
            f6 = fArr2[i3];
            f4 = fArr2[i2];
            f5 = f9;
        }
        return z47.a(f6, f4, f5, f3, abs) * signum;
    }

    public static final g53 B(ek3 ek3Var) {
        return new fk3(ek3Var);
    }

    public static final g53 C(g53 g53Var, float f2) {
        return g53Var.f(new bk3(f2, f2, f2, f2));
    }

    public static final g53 D(g53 g53Var, float f2, float f3) {
        return g53Var.f(new bk3(f2, f3, f2, f3));
    }

    public static g53 E(g53 g53Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return D(g53Var, f2, f3);
    }

    public static final g53 F(g53 g53Var, float f2, float f3, float f4, float f5) {
        return g53Var.f(new bk3(f2, f3, f4, f5));
    }

    public static g53 G(g53 g53Var, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f5 = 0.0f;
        }
        return F(g53Var, f2, f3, f4, f5);
    }

    public static final long H(long j2, long j3) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final boolean I(q83 q83Var, Object obj, Object obj2) {
        Object g2 = q83Var.g(obj);
        if (g2 == null) {
            return false;
        }
        if (!(g2 instanceof r83)) {
            if (!g2.equals(obj2)) {
                return false;
            }
            q83Var.k(obj);
            return true;
        }
        r83 r83Var = (r83) g2;
        boolean l2 = r83Var.l(obj2);
        if (l2 && r83Var.g()) {
            q83Var.k(obj);
        }
        return l2;
    }

    public static final void J(q83 q83Var, Object obj) {
        boolean z;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = q83Var.b[i5];
                        Object obj3 = q83Var.c[i5];
                        if (obj3 instanceof r83) {
                            r83 r83Var = (r83) obj3;
                            r83Var.l(obj);
                            z = r83Var.g();
                        } else {
                            z = obj3 == obj;
                        }
                        if (z) {
                            q83Var.l(i5);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object K(defpackage.eb6 r6, defpackage.pe0 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.co
            if (r0 == 0) goto L13
            r0 = r7
            co r0 = (defpackage.co) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            co r0 = new co
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L2d
            if (r1 != r2) goto L26
            R(r7)
            goto Lea
        L26:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            r6 = 0
            return r6
        L2d:
            R(r7)
            u27 r7 = r6.a
            android.content.Context r6 = r6.c
            java.lang.String r6 = r6.getPackageName()
            y67 r1 = r7.a
            if (r1 != 0) goto L6b
            n13 r6 = defpackage.u27.e
            r7 = -9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r6.getClass()
            r3 = 6
            java.lang.String r4 = "PlayCore"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L61
            java.lang.Object r6 = r6.o
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r3 = "onError(%d)"
            java.lang.String r6 = defpackage.n13.u(r6, r3, r1)
            android.util.Log.e(r4, r6)
        L61:
            g82 r6 = new g82
            r6.<init>(r7)
            t67 r6 = defpackage.dh6.g(r6)
            goto L8e
        L6b:
            n13 r3 = defpackage.u27.e
            java.lang.Object[] r4 = new java.lang.Object[]{r6}
            java.lang.String r5 = "requestUpdateInfo(%s)"
            r3.t(r5, r4)
            ms4 r3 = new ms4
            r3.<init>()
            it6 r4 = new it6
            r4.<init>(r3, r3, r6, r7)
            it6 r6 = new it6
            r6.<init>(r1, r3, r3, r4)
            android.os.Handler r7 = r1.a()
            r7.post(r6)
            t67 r6 = r3.a
        L8e:
            r6.getClass()
            r0.s = r2
            x30 r7 = new x30
            ne0 r0 = defpackage.n63.E(r0)
            r7.<init>(r2, r0)
            r7.u()
            fo r0 = new fo
            r1 = 0
            eo r2 = defpackage.eo.p
            r0.<init>(r2, r1)
            r7.w(r0)
            boolean r0 = r6.i()
            if (r0 == 0) goto Lce
            boolean r0 = r6.j()
            if (r0 == 0) goto Lbe
            java.lang.Object r6 = r6.h()
            r7.h(r6)
            goto Le1
        Lbe:
            java.lang.Exception r6 = r6.g()
            r6.getClass()
            k24 r0 = new k24
            r0.<init>(r6)
            r7.h(r0)
            goto Le1
        Lce:
            n13 r0 = new n13
            r0.<init>(r7)
            c67 r1 = defpackage.ns4.a
            r6.d(r1, r0)
            m04 r0 = new m04
            r1 = 3
            r0.<init>(r7, r1)
            r6.b(r0)
        Le1:
            java.lang.Object r7 = r7.t()
            bi0 r6 = defpackage.bi0.o
            if (r7 != r6) goto Lea
            return r6
        Lea:
            r7.getClass()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u42.K(eb6, pe0):java.lang.Object");
    }

    public static final void L(rh0 rh0Var, Object obj) {
        if (obj == o) {
            return;
        }
        if (!(obj instanceof xx4)) {
            Object t2 = rh0Var.t(q, null);
            t2.getClass();
            ((sx4) t2).a(obj);
            return;
        }
        xx4 xx4Var = (xx4) obj;
        sx4[] sx4VarArr = xx4Var.c;
        int length = sx4VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            sx4 sx4Var = sx4VarArr[length];
            sx4Var.getClass();
            sx4Var.a(xx4Var.b[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    public static final long M(long j2) {
        return (Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j2 >> 32))) << 32);
    }

    public static final Object N(rh0 rh0Var, pg1 pg1Var) {
        d51 d51Var;
        rh0 v;
        long M;
        qh0 qh0Var = za6.p;
        th0 th0Var = (th0) rh0Var.q(qh0Var);
        p31 p31Var = p31.o;
        if (th0Var == null) {
            d51Var = tx4.a();
            v = x92.v(p31Var, rh0Var.l(d51Var), true);
            lq0 lq0Var = vw0.a;
            if (v != lq0Var && v.q(qh0Var) == null) {
                v = v.l(lq0Var);
            }
        } else {
            d51Var = (d51) tx4.a.get();
            v = x92.v(p31Var, rh0Var, true);
            lq0 lq0Var2 = vw0.a;
            if (v != lq0Var2 && v.q(qh0Var) == null) {
                v = v.l(lq0Var2);
            }
        }
        ny nyVar = new ny(v, Thread.currentThread(), d51Var);
        nyVar.l0(di0.o, nyVar, pg1Var);
        d51 d51Var2 = nyVar.t;
        if (d51Var2 != null) {
            int i2 = d51.t;
            d51Var2.L(false);
        }
        while (true) {
            if (d51Var2 != null) {
                try {
                    M = d51Var2.M();
                } catch (Throwable th) {
                    if (d51Var2 != null) {
                        int i3 = d51.t;
                        d51Var2.J(false);
                    }
                    throw th;
                }
            } else {
                M = Long.MAX_VALUE;
            }
            if (!(nyVar.R() instanceof d62)) {
                break;
            }
            LockSupport.parkNanos(nyVar, M);
            if (Thread.interrupted()) {
                nyVar.E(new InterruptedException());
            }
        }
        if (d51Var2 != null) {
            int i4 = d51.t;
            d51Var2.J(false);
        }
        Object N = d7.N(nyVar.R());
        t90 t90Var = N instanceof t90 ? (t90) N : null;
        if (t90Var == null) {
            return N;
        }
        throw t90Var.a;
    }

    public static final void O(m2 m2Var, ya4 ya4Var) {
        List i2;
        AccessibilityNodeInfo accessibilityNodeInfo = m2Var.a;
        Object g2 = ya4Var.k().o.g(db4.f);
        if (g2 == null) {
            g2 = null;
        }
        u70 u70Var = (u70) g2;
        if (u70Var != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(u70Var.a, u70Var.b, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object g3 = ya4Var.k().o.g(db4.e);
        if ((g3 != null ? g3 : null) != null) {
            i2 = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
            int size = i2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ya4 ya4Var2 = (ya4) i2.get(i3);
                if (ya4Var2.k().o.c(db4.I)) {
                    arrayList.add(ya4Var2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean i4 = i(arrayList);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i4 ? 1 : arrayList.size(), i4 ? arrayList.size() : 1, false, 0));
    }

    public static final int P(r73 r73Var) {
        int b2;
        int i2 = r73Var.b;
        int b3 = r73Var.b(0);
        while (r73Var.b != 0 && r73Var.b(0) == b3) {
            r73Var.f(0, r73Var.c());
            r73Var.e(r73Var.b - 1);
            int i3 = r73Var.b;
            int i4 = i3 >>> 1;
            int i5 = 0;
            while (i5 < i4) {
                int b4 = r73Var.b(i5);
                int i6 = (i5 + 1) * 2;
                int i7 = i6 - 1;
                int b5 = r73Var.b(i7);
                if (i6 >= i3 || (b2 = r73Var.b(i6)) <= b5) {
                    if (b5 > b4) {
                        r73Var.f(i5, b5);
                        r73Var.f(i7, b4);
                        i5 = i7;
                    }
                } else if (b2 > b4) {
                    r73Var.f(i5, b2);
                    r73Var.f(i6, b4);
                    i5 = i6;
                }
            }
        }
        return b3;
    }

    public static final Object Q(rh0 rh0Var) {
        Object t2 = rh0Var.t(p, 0);
        t2.getClass();
        return t2;
    }

    public static final void R(Object obj) {
        if (obj instanceof k24) {
            throw ((k24) obj).o;
        }
    }

    public static final Bitmap.Config S(int i2) {
        return i2 == 0 ? Bitmap.Config.ARGB_8888 : i2 == 1 ? Bitmap.Config.ALPHA_8 : i2 == 2 ? Bitmap.Config.RGB_565 : i2 == 3 ? Bitmap.Config.RGBA_F16 : i2 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final long T(int i2, s11 s11Var) {
        if (s11Var.compareTo(s11.SECONDS) > 0) {
            return U(i2, s11Var);
        }
        long convert = TimeUnit.NANOSECONDS.convert(i2, s11Var.o);
        g70 g70Var = q11.p;
        long j2 = convert << 1;
        int i3 = r11.a;
        return j2;
    }

    public static final long U(long j2, s11 s11Var) {
        TimeUnit timeUnit = s11Var.o;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) <= j2 && j2 <= convert) {
            long convert2 = timeUnit2.convert(j2, timeUnit);
            g70 g70Var = q11.p;
            long j3 = convert2 << 1;
            int i2 = r11.a;
            return j3;
        }
        if (s11Var.compareTo(s11.MILLISECONDS) < 0) {
            return q(b33.z(TimeUnit.MILLISECONDS.convert(j2, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long signum = Long.signum(j2);
        if (j2 < -9223372036854775807L) {
            j2 = -9223372036854775807L;
        }
        return q(w70.w(Math.abs(j2), s11Var) * signum);
    }

    public static String V(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3) ? ru3.o("CornerRadius.circular(", qy6.a(Float.intBitsToFloat(i2)), ")") : ru3.p("CornerRadius.elliptical(", qy6.a(Float.intBitsToFloat(i2)), ", ", qy6.a(Float.intBitsToFloat(i3)), ")");
    }

    public static final Object W(rh0 rh0Var, Object obj) {
        if (obj == null) {
            obj = Q(rh0Var);
        }
        if (obj == 0) {
            return o;
        }
        if (!(obj instanceof Integer)) {
            return ((sx4) obj).c();
        }
        return rh0Var.t(r, new xx4(((Number) obj).intValue(), rh0Var));
    }

    public static re a(float f2) {
        return new re(Float.valueOf(f2), w70.f, Float.valueOf(0.01f), 8);
    }

    public static gk3 b(int i2) {
        float f2 = (i2 & 2) != 0 ? 0.0f : 92.0f;
        return new gk3(0.0f, f2, 0.0f, f2);
    }

    public static gk3 c(float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        float f4 = (i2 & 4) != 0 ? 0.0f : 30.0f;
        if ((i2 & 8) != 0) {
            f3 = 0.0f;
        }
        return new gk3(f2, 0.0f, f4, f3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x0362, code lost:
    
        if (r57.d(r12) == false) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:201:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final defpackage.g53 r41, final defpackage.tl3 r42, final defpackage.ek3 r43, final defpackage.li3 r44, defpackage.qi4 r45, final boolean r46, final defpackage.mj3 r47, int r48, final float r49, final defpackage.za6 r50, defpackage.aa3 r51, final defpackage.bg1 r52, final defpackage.fy r53, final defpackage.gy r54, final defpackage.vi4 r55, final defpackage.ab0 r56, defpackage.ih1 r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u42.d(g53, tl3, ek3, li3, qi4, boolean, mj3, int, float, za6, aa3, bg1, fy, gy, vi4, ab0, ih1, int, int):void");
    }

    public static final void e(r73 r73Var, int i2) {
        if (r73Var.b == 0 || !(r73Var.b(0) == i2 || r73Var.b(r73Var.b - 1) == i2)) {
            int i3 = r73Var.b;
            r73Var.a(i2);
            while (i3 > 0) {
                int i4 = ((i3 + 1) >>> 1) - 1;
                int b2 = r73Var.b(i4);
                if (i2 <= b2) {
                    break;
                }
                r73Var.f(i3, b2);
                i3 = i4;
            }
            r73Var.f(i3, i2);
        }
    }

    public static final void f(q83 q83Var, Object obj, Object obj2) {
        int f2 = q83Var.f(obj);
        boolean z = f2 < 0;
        Object obj3 = z ? null : q83Var.c[f2];
        if (obj3 != null) {
            if (obj3 instanceof r83) {
                ((r83) obj3).a(obj2);
            } else if (obj3 != obj2) {
                r83 r83Var = new r83();
                r83Var.a(obj3);
                r83Var.a(obj2);
                obj2 = r83Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            q83Var.c[f2] = obj2;
            return;
        }
        int i2 = ~f2;
        q83Var.b[i2] = obj;
        q83Var.c[i2] = obj2;
    }

    public static final long g(long j2, long j3) {
        if (j2 != 4611686018427387903L && j2 != -4611686018427387903L) {
            return (j3 == 4611686018427387903L || j3 == -4611686018427387903L) ? j3 : b33.z(j2 + j3, -4611686018427387903L, 4611686018427387903L);
        }
        if (-4611686018427387903L < j3 && j3 < 4611686018427387903L) {
            return j2;
        }
        if ((j3 ^ j2) >= 0) {
            return j2;
        }
        return 9223372036854759646L;
    }

    public static final Bitmap h(z8 z8Var) {
        if (z8Var instanceof z8) {
            return z8Var.a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final boolean i(ArrayList arrayList) {
        List list;
        long j2;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = s31.o;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    ya4 ya4Var = (ya4) obj2;
                    ya4 ya4Var2 = (ya4) obj;
                    float abs = Math.abs(Float.intBitsToFloat((int) (ya4Var2.g().c() >> 32)) - Float.intBitsToFloat((int) (ya4Var.g().c() >> 32)));
                    float abs2 = Math.abs(Float.intBitsToFloat((int) (ya4Var2.g().c() & 4294967295L)) - Float.intBitsToFloat((int) (ya4Var.g().c() & 4294967295L)));
                    arrayList2.add(new qc3((Float.floatToRawIntBits(abs) << 32) | (Float.floatToRawIntBits(abs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j2 = ((qc3) v70.v0(list)).a;
            } else {
                if (list.isEmpty()) {
                    at2.b("Empty collection can't be reduced.");
                }
                Object v0 = v70.v0(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        v0 = new qc3(qc3.f(((qc3) v0).a, ((qc3) list.get(i3)).a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j2 = ((qc3) v0).a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j2)) >= Float.intBitsToFloat((int) (j2 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final w83 j(ha1 ha1Var, ih1 ih1Var) {
        return k(ha1Var, null, ((br2) ih1Var.j(vt2.a)).h(), rq2.r, ih1Var, 48);
    }

    public static final w83 k(ha1 ha1Var, Object obj, er2 er2Var, rq2 rq2Var, ih1 ih1Var, int i2) {
        p31 p31Var = p31.o;
        Object[] objArr = {ha1Var, er2Var, rq2Var, p31Var};
        boolean h2 = ((((i2 & 7168) ^ 3072) > 2048 && ih1Var.d(rq2Var.ordinal())) || (i2 & 3072) == 2048) | ih1Var.h(er2Var) | ih1Var.h(p31Var) | ih1Var.h(ha1Var);
        Object P = ih1Var.P();
        if (h2 || P == yb0.a) {
            t4 t4Var = new t4(er2Var, rq2Var, ha1Var, null, (byte) 2);
            ih1Var.m0(t4Var);
            P = t4Var;
        }
        return or4.S(obj, objArr, (pg1) P, ih1Var);
    }

    public static final w83 l(in4 in4Var, ih1 ih1Var, int i2, int i3) {
        return k(in4Var, in4Var.getValue(), ((br2) ih1Var.j(vt2.a)).h(), (i3 & 2) != 0 ? rq2.r : rq2.s, ih1Var, (i2 << 3) & 7168);
    }

    public static q83 m() {
        long[] jArr = u64.a;
        return new q83();
    }

    public static final k24 n(Throwable th) {
        th.getClass();
        return new k24(th);
    }

    public static final float o(tl3 tl3Var) {
        return tl3Var.k().e == li3.p ? Float.intBitsToFloat((int) (tl3Var.p() >> 32)) : Float.intBitsToFloat((int) (tl3Var.p() & 4294967295L));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(defpackage.h01 r23, defpackage.tt1 r24) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u42.p(h01, tt1):void");
    }

    public static final long q(long j2) {
        long j3 = (j2 << 1) + 1;
        q11.p.getClass();
        int i2 = r11.a;
        return j3;
    }

    public static final boolean r(long j2, long j3) {
        return j2 == j3;
    }

    public static final int s(View view, int i2) {
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i2);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i4 = i3;
            }
            i3++;
            Object b2 = ho4.b(view);
            view = b2 instanceof View ? (View) b2 : null;
        }
        return i4;
    }

    public static final Object t(u94 u94Var, long j2, pg1 pg1Var) {
        while (true) {
            if (u94Var.s >= j2 && !u94Var.d()) {
                return u94Var;
            }
            Object objectVolatile = cq.a.getObjectVolatile(u94Var, wc0.q);
            m04 m04Var = i;
            if (objectVolatile == m04Var) {
                return m04Var;
            }
            u94 u94Var2 = (u94) ((wc0) objectVolatile);
            if (u94Var2 == null) {
                u94Var2 = (u94) pg1Var.f(Long.valueOf(u94Var.s + 1), u94Var);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wc0.o;
                if (ge.x(u94Var, u94Var2)) {
                    if (u94Var.d()) {
                        u94Var.e();
                    }
                }
            }
            u94Var = u94Var2;
        }
    }

    public static final View u(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int min = Math.min(s(view, 2131296469), s(view, 2131296472));
        View view2 = view;
        int i2 = 0;
        View view3 = view2;
        while (view != null) {
            if (i2 == min) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (w(view) == null) {
                i2++;
                Object b2 = ho4.b(view);
                View view4 = view2;
                view2 = view;
                view = b2 instanceof View ? (View) b2 : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static lv1 v(la0 la0Var, f85 f85Var) {
        jn0 jn0Var = (jn0) ((yq0) n63.u(la0Var, yq0.class));
        am2 a2 = jn0Var.a();
        n13 n13Var = new n13(jn0Var.a, jn0Var.b);
        f85Var.getClass();
        return new lv1(a2, f85Var, n13Var);
    }

    public static final wb0 w(View view) {
        Object tag = view.getTag(2131296323);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (wb0) weakReference.get();
        }
        return null;
    }

    public static final boolean x(tl3 tl3Var, float f2) {
        tl3Var.k().getClass();
        return !(((tl3Var.q() ? -f2 : o(tl3Var)) > 0.0f ? 1 : ((tl3Var.q() ? -f2 : o(tl3Var)) == 0.0f ? 0 : -1)) > 0);
    }

    public static final Vibrator y(Context context) {
        Vibrator defaultVibrator;
        if (Build.VERSION.SDK_INT < 31) {
            return (Vibrator) context.getSystemService(Vibrator.class);
        }
        VibratorManager d2 = y6.d(context.getSystemService(y6.e()));
        if (d2 == null) {
            return null;
        }
        defaultVibrator = d2.getDefaultVibrator();
        return defaultVibrator;
    }

    public static final g53 z(g53 g53Var, qg1 qg1Var) {
        return g53Var.f(new qk2(qg1Var));
    }
}
