package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class n63 {
    public static final m04 a;
    public static t24 c;
    public static final m04 d;
    public static final qd3 b = new qd3(4);
    public static final c53 e = new c53(19);
    public static final Object f = new Object();
    public static final o91 g = new o91();

    static {
        byte b2 = 23;
        a = new m04("RESUME_TOKEN", b2);
        d = new m04("NO_OWNER", b2);
    }

    public static final int A(sj4 sj4Var) {
        mn4 mn4Var = sj4Var.o;
        mn4Var.getClass();
        return ((mn4) ej4.f(mn4Var)).e;
    }

    public static final float B(s44 s44Var) {
        if (s44Var != null) {
            return s44Var.a;
        }
        return 0.0f;
    }

    public static final g53 C(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new ky(bg1Var));
    }

    public static g53 D(g53 g53Var, float f2, pf4 pf4Var, int i) {
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        long j = o15.b;
        if ((i & 2048) != 0) {
            pf4Var = e44.c;
        }
        long j2 = wt1.a;
        return g53Var.f(new ut1(f3, j, pf4Var, j2, j2, kk2.a));
    }

    public static ne0 E(ne0 ne0Var) {
        ne0Var.getClass();
        pe0 pe0Var = ne0Var instanceof pe0 ? (pe0) ne0Var : null;
        if (pe0Var == null || (ne0Var = pe0Var.q) != null) {
            return ne0Var;
        }
        th0 th0Var = (th0) pe0Var.g().q(za6.p);
        ne0 qw0Var = th0Var != null ? new qw0(th0Var, pe0Var) : pe0Var;
        pe0Var.q = qw0Var;
        return qw0Var;
    }

    public static final float[] F(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ru3.B(f3, f10, f4 * f9, f14);
        fArr2[4] = ru3.B(f4, f8, f10 * f2, f14);
        fArr2[5] = ru3.B(f2, f9, f8 * f3, f14);
        fArr2[6] = ru3.B(f4, f6, f3 * f7, f14);
        fArr2[7] = ru3.B(f2, f7, f4 * f5, f14);
        fArr2[8] = ru3.B(f3, f5, f2 * f6, f14);
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object G(defpackage.cy4 r4, defpackage.qg1 r5, java.lang.Throwable r6, defpackage.pe0 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.pa1
            if (r0 == 0) goto L13
            r0 = r7
            pa1 r0 = (defpackage.pa1) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            pa1 r0 = new pa1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            java.lang.Throwable r6 = r0.r
            defpackage.u42.R(r7)     // Catch: java.lang.Throwable -> L27
            goto L40
        L27:
            r4 = move-exception
            goto L43
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L30:
            defpackage.u42.R(r7)
            r0.r = r6     // Catch: java.lang.Throwable -> L27
            r0.t = r2     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r5.e(r4, r6, r0)     // Catch: java.lang.Throwable -> L27
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L40
            return r5
        L40:
            t45 r4 = defpackage.t45.a
            return r4
        L43:
            if (r6 == 0) goto L4a
            if (r6 == r4) goto L4a
            defpackage.aw6.a(r4, r6)
        L4a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n63.G(cy4, qg1, java.lang.Throwable, pe0):java.lang.Object");
    }

    public static final boolean H(ai0 ai0Var) {
        yb2 yb2Var = (yb2) ai0Var.j().q(c53.x);
        if (yb2Var != null) {
            return yb2Var.b();
        }
        return true;
    }

    public static final boolean I(ta4 ta4Var) {
        gb4 gb4Var = db4.r;
        q83 q83Var = ta4Var.o;
        Object g2 = q83Var.g(gb4Var);
        if (g2 == null) {
            g2 = null;
        }
        if (x92.j(g2, o63.p)) {
            return false;
        }
        return q83Var.b(sa4.g) || q83Var.b(sa4.h);
    }

    public static final float[] J(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] K(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static final boolean L(sj4 sj4Var, bg1 bg1Var) {
        int i;
        v0 v0Var;
        Object k;
        xi4 h;
        boolean j;
        do {
            synchronized (f) {
                mn4 mn4Var = sj4Var.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            dq3 h2 = v0Var.h();
            k = bg1Var.k(h2);
            v0 e2 = h2.e();
            if (x92.j(e2, v0Var)) {
                break;
            }
            mn4 mn4Var3 = sj4Var.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = j((mn4) ej4.w(mn4Var3, sj4Var, h), i, e2, true);
            }
            ej4.l(h, sj4Var);
        } while (!j);
        return ((Boolean) k).booleanValue();
    }

    public static void M(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static final Object N(to3 to3Var, ww3 ww3Var) {
        ww3Var.getClass();
        Object obj = to3Var.get(ww3Var);
        if (obj == null) {
            obj = ww3Var.b();
        }
        return ((f65) obj).a(to3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0035, code lost:
    
        if (r5.c != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.mo1 O(defpackage.lj1 r5) {
        /*
            r5.getClass()
            boolean r0 = r5.d
            if (r0 != 0) goto L4e
            boolean r0 = r5.e
            if (r0 == 0) goto Lc
            goto L4e
        Lc:
            zm1 r0 = r5.f
            int r0 = r0.ordinal()
            mo1 r1 = defpackage.mo1.r
            mo1 r2 = defpackage.mo1.q
            mo1 r3 = defpackage.mo1.p
            if (r0 == 0) goto L2e
            r4 = 1
            if (r0 == r4) goto L2c
            r4 = 2
            if (r0 == r4) goto L2a
            r4 = 3
            if (r0 != r4) goto L25
        L23:
            r0 = r3
            goto L38
        L25:
            defpackage.kp.r()
            r5 = 0
            return r5
        L2a:
            r0 = r2
            goto L38
        L2c:
            r0 = r1
            goto L38
        L2e:
            boolean r0 = r5.b
            if (r0 == 0) goto L33
            goto L23
        L33:
            boolean r0 = r5.c
            if (r0 == 0) goto L2c
            goto L2a
        L38:
            int r5 = r5.a
            r4 = 33
            if (r5 < r4) goto L3f
            goto L46
        L3f:
            r1 = 31
            if (r5 < r1) goto L45
            r1 = r2
            goto L46
        L45:
            r1 = r3
        L46:
            int r5 = r1.compareTo(r0)
            if (r5 <= 0) goto L4d
            return r0
        L4d:
            return r1
        L4e:
            mo1 r5 = defpackage.mo1.o
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n63.O(lj1):mo1");
    }

    public static final Typeface P(Typeface typeface, pe1 pe1Var, Context context) {
        ThreadLocal threadLocal = t35.a;
        if (typeface == null) {
            return null;
        }
        if (pe1Var.a.isEmpty()) {
            return typeface;
        }
        ThreadLocal threadLocal2 = t35.a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(gy5.a(pe1Var, context));
        return paint.getTypeface();
    }

    public static final Shader.TileMode Q(int i) {
        return i == 0 ? Shader.TileMode.CLAMP : i == 1 ? Shader.TileMode.REPEAT : i == 2 ? Shader.TileMode.MIRROR : i == 3 ? Build.VERSION.SDK_INT >= 31 ? kk6.a() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    public static final to3 R(yw3[] yw3VarArr, to3 to3Var, to3 to3Var2) {
        to3 to3Var3 = to3.r;
        so3 so3Var = new so3(to3Var3);
        so3Var.u = to3Var3;
        for (yw3 yw3Var : yw3VarArr) {
            ww3 ww3Var = yw3Var.a;
            if (yw3Var.g || !to3Var.containsKey(ww3Var)) {
                so3Var.put(ww3Var, ww3Var.d(yw3Var, (f65) to3Var2.get(ww3Var)));
            }
        }
        return so3Var.e();
    }

    public static final void S(int i, int i2) {
        if (i < 0 || i >= i2) {
            kp.m(ru3.n("index (", i, ") is out of bound of [0, ", i2, ")"));
        }
    }

    public static Object T(pg1 pg1Var, Object obj, ne0 ne0Var) {
        pg1Var.getClass();
        rh0 g2 = ne0Var.g();
        Object aa2Var = g2 == p31.o ? new aa2(ne0Var) : new ba2(ne0Var, g2);
        o35.l(2, pg1Var);
        return pg1Var.f(obj, aa2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void U(android.content.Context r16, java.util.concurrent.Executor r17, defpackage.cw3 r18, boolean r19) {
        /*
            r1 = r16
            r5 = r18
            android.content.Context r0 = r1.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r4 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            r8 = 0
            android.content.pm.PackageInfo r9 = r0.getPackageInfo(r2, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld5
            java.io.File r10 = r1.getFilesDir()
            java.lang.String r3 = "ProfileInstaller"
            r11 = 1
            if (r19 != 0) goto L89
            java.io.File r0 = new java.io.File
            java.lang.String r7 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r10, r7)
            boolean r7 = r0.exists()
            if (r7 != 0) goto L40
        L3e:
            r0 = r8
            goto L6d
        L40:
            java.io.DataInputStream r7 = new java.io.DataInputStream     // Catch: java.io.IOException -> L3e
            java.io.FileInputStream r12 = new java.io.FileInputStream     // Catch: java.io.IOException -> L3e
            r12.<init>(r0)     // Catch: java.io.IOException -> L3e
            r7.<init>(r12)     // Catch: java.io.IOException -> L3e
            long r12 = r7.readLong()     // Catch: java.lang.Throwable -> L62
            r7.close()     // Catch: java.io.IOException -> L3e
            long r14 = r9.lastUpdateTime
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 != 0) goto L59
            r0 = r11
            goto L5a
        L59:
            r0 = r8
        L5a:
            if (r0 == 0) goto L6d
            r7 = 2
            r12 = 0
            r5.j(r7, r12)
            goto L6d
        L62:
            r0 = move-exception
            r12 = r0
            r7.close()     // Catch: java.lang.Throwable -> L68
            goto L6c
        L68:
            r0 = move-exception
            r12.addSuppressed(r0)     // Catch: java.io.IOException -> L3e
        L6c:
            throw r12     // Catch: java.io.IOException -> L3e
        L6d:
            if (r0 != 0) goto L70
            goto L89
        L70:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping profile installation for "
            r0.<init>(r2)
            java.lang.String r2 = r1.getPackageName()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            defpackage.hw3.c(r1, r8)
            goto Ld4
        L89:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Installing profile for "
            r0.<init>(r7)
            java.lang.String r7 = r1.getPackageName()
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            java.io.File r7 = new java.io.File
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "/data/misc/profiles/cur/0"
            r0.<init>(r3, r2)
            java.lang.String r2 = "primary.prof"
            r7.<init>(r0, r2)
            yv0 r2 = new yv0
            r3 = r4
            r4 = r17
            r2.<init>(r3, r4, r5, r6, r7)
            boolean r0 = r2.a()
            if (r0 != 0) goto Lbc
            r0 = r8
            goto Lcc
        Lbc:
            yv0 r0 = r2.c()
            r0.e()
            boolean r0 = r0.f()
            if (r0 == 0) goto Lcc
            M(r9, r10)
        Lcc:
            if (r0 == 0) goto Ld1
            if (r19 == 0) goto Ld1
            r8 = r11
        Ld1:
            defpackage.hw3.c(r1, r8)
        Ld4:
            return
        Ld5:
            r0 = move-exception
            r2 = 7
            r5.j(r2, r0)
            defpackage.hw3.c(r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n63.U(android.content.Context, java.util.concurrent.Executor, cw3, boolean):void");
    }

    public static final void a(boolean z, final zf1 zf1Var, ih1 ih1Var, final int i, final int i2) {
        final boolean z2;
        int i3;
        ih1Var.e0(-361453782);
        int i4 = i2 & 1;
        byte b2 = 2;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (ih1Var.g(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            final boolean z3 = i4 != 0 ? true : z2;
            Object obj = (p93) ih1Var.j(wt2.a);
            if (obj == null) {
                ih1Var.d0(950836184);
                View view = (View) ih1Var.j(e7.f);
                view.getClass();
                while (true) {
                    if (view == null) {
                        obj = null;
                        break;
                    }
                    Object tag = view.getTag(2131296470);
                    Object obj2 = tag instanceof p93 ? (p93) tag : null;
                    if (obj2 != null) {
                        obj = obj2;
                        break;
                    } else {
                        Object b3 = ho4.b(view);
                        view = b3 instanceof View ? (View) b3 : null;
                    }
                }
                ih1Var.q(false);
            } else {
                ih1Var.d0(950834231);
                ih1Var.q(false);
            }
            if (obj == null) {
                ih1Var.d0(535274673);
                obj = xt2.a(ih1Var);
            } else {
                ih1Var.d0(535271790);
            }
            ih1Var.q(false);
            if (obj == null) {
                kp.w("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean f2 = ih1Var.f(obj);
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            if (f2 || P == obj3) {
                p93 p93Var = obj instanceof p93 ? (p93) obj : null;
                y8 a2 = p93Var != null ? p93Var.a() : null;
                gd3 gd3Var = obj instanceof gd3 ? (gd3) obj : null;
                P = new fw(a2, gd3Var != null ? gd3Var.b() : null);
                ih1Var.m0(P);
            }
            Object obj4 = (fw) P;
            long j = ih1Var.T;
            boolean f3 = ih1Var.f(obj4) | ih1Var.e(j);
            Object P2 = ih1Var.P();
            Object obj5 = P2;
            if (f3 || P2 == obj3) {
                gb0 gb0Var = new gb0(new gw(j, obj));
                gb0Var.c = new l3((byte) 11);
                ih1Var.m0(gb0Var);
                obj5 = gb0Var;
            }
            final gb0 gb0Var2 = (gb0) obj5;
            ih1Var.d0(-585307852);
            boolean h = ih1Var.h(gb0Var2) | ((i3 & 112) == 32);
            Object P3 = ih1Var.P();
            if (h || P3 == obj3) {
                P3 = new ic(gb0Var2, zf1Var, b2);
                ih1Var.m0(P3);
            }
            kp0.t((zf1) P3, ih1Var);
            Boolean valueOf = Boolean.valueOf(z3);
            int i5 = i3 & 14;
            boolean h2 = ih1Var.h(gb0Var2) | (i5 == 4);
            Object P4 = ih1Var.P();
            if (h2 || P4 == obj3) {
                P4 = new bg1() { // from class: hw
                    @Override // defpackage.bg1
                    public final Object k(Object obj6) {
                        gb0 gb0Var3 = gb0.this;
                        ew ewVar = gb0Var3.a;
                        boolean z4 = z3;
                        ewVar.e(z4);
                        gb0Var3.b.f(z4);
                        return new jw((jr2) obj6, gb0Var3, (byte) 0);
                    }
                };
                ih1Var.m0(P4);
            }
            b33.i(valueOf, gb0Var2, null, (bg1) P4, ih1Var, i5);
            boolean h3 = ih1Var.h(obj4) | ih1Var.h(gb0Var2);
            Object P5 = ih1Var.P();
            if (h3 || P5 == obj3) {
                P5 = new v4(obj4, gb0Var2, (byte) 1);
                ih1Var.m0(P5);
            }
            kp0.j(obj4, gb0Var2, (bg1) P5, ih1Var);
            ih1Var.q(false);
            z2 = z3;
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: iw
                @Override // defpackage.pg1
                public final Object f(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int Z = e44.Z(i | 1);
                    n63.a(z2, zf1Var, (ih1) obj6, Z, i2 ? 1 : 0);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(g53 g53Var, bg1 bg1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-932836462);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ik4.a(ih1Var, d7.p(g53Var, bg1Var));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f40(g53Var, bg1Var, i, b2);
        }
    }

    public static final me0 c(rh0 rh0Var) {
        if (rh0Var.q(c53.x) == null) {
            rh0Var = rh0Var.l(new ac2(null));
        }
        return new me0(rh0Var);
    }

    public static wu0 d() {
        return new wu0(1.0f, 1.0f);
    }

    public static final me0 e() {
        zp4 a2 = aq4.a();
        lq0 lq0Var = vw0.a;
        return new me0(w70.Z(a2, i13.a));
    }

    public static final ya4 f(gl2 gl2Var, boolean z) {
        f53 f53Var = gl2Var.T.f;
        fr0 fr0Var = null;
        if ((f53Var.r & 8) != 0) {
            loop0: while (true) {
                if (f53Var == null) {
                    break;
                }
                if ((f53Var.q & 8) != 0) {
                    f53 f53Var2 = f53Var;
                    z83 z83Var = null;
                    while (f53Var2 != null) {
                        if (f53Var2 instanceof wa4) {
                            fr0Var = f53Var2;
                            break loop0;
                        }
                        if ((f53Var2.q & 8) != 0 && (f53Var2 instanceof gr0)) {
                            int i = 0;
                            for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                if ((f53Var3.q & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        f53Var2 = f53Var3;
                                    } else {
                                        if (z83Var == null) {
                                            z83Var = new z83(new f53[16]);
                                        }
                                        if (f53Var2 != null) {
                                            z83Var.b(f53Var2);
                                            f53Var2 = null;
                                        }
                                        z83Var.b(f53Var3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        f53Var2 = x92.O(z83Var);
                    }
                }
                if ((f53Var.r & 8) == 0) {
                    break;
                }
                f53Var = f53Var.t;
            }
        }
        fr0Var.getClass();
        f53 f53Var4 = ((f53) ((wa4) fr0Var)).o;
        ta4 w = gl2Var.w();
        if (w == null) {
            w = new ta4();
        }
        return new ya4(f53Var4, z, gl2Var, w);
    }

    public static q80 g(q80 q80Var) {
        bc5 bc5Var = ux5.e;
        if (b33.F(q80Var.b, 12884901888L)) {
            g34 g34Var = (g34) q80Var;
            bc5 bc5Var2 = g34Var.d;
            if (!n(bc5Var2, bc5Var)) {
                return new g34(g34Var.a, g34Var.h, bc5Var, J(m((float[]) m04.q.p, bc5Var2.a(), bc5Var.a()), g34Var.i), g34Var.k, g34Var.n, g34Var.e, g34Var.f, g34Var.g, -1);
            }
        }
        return q80Var;
    }

    public static void h(fi4 fi4Var, List list, fy3 fy3Var) {
        List list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            int c2 = fi4Var.c((dh1) list.get(i));
            int O = fi4Var.O(fi4Var.b, fi4Var.q(c2));
            Object obj = O < fi4Var.f(fi4Var.b, fi4Var.q(c2 + 1)) ? fi4Var.c[fi4Var.g(O)] : yb0.a;
            ey3 ey3Var = obj instanceof ey3 ? (ey3) obj : null;
            if (ey3Var != null) {
                ey3Var.a = fy3Var;
            }
        }
    }

    public static final d82 i(me meVar, ih1 ih1Var) {
        return new d82(meVar, (tu0) ih1Var.j(qc0.h));
    }

    public static final boolean j(mn4 mn4Var, int i, v0 v0Var, boolean z) {
        boolean z2;
        synchronized (f) {
            try {
                int i2 = mn4Var.d;
                if (i2 == i) {
                    mn4Var.c = v0Var;
                    z2 = true;
                    if (z) {
                        mn4Var.e++;
                    }
                    mn4Var.d = i2 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final int k(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void l(ai0 ai0Var, l53 l53Var) {
        yb2 yb2Var = (yb2) ai0Var.j().q(c53.x);
        if (yb2Var != null) {
            yb2Var.e(l53Var);
        } else {
            kp.l(ai0Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final float[] m(float[] fArr, float[] fArr2, float[] fArr3) {
        K(fArr, fArr2);
        K(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] F = F(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return J(F, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final boolean n(bc5 bc5Var, bc5 bc5Var2) {
        if (bc5Var == bc5Var2) {
            return true;
        }
        return Math.abs(bc5Var.a - bc5Var2.a) < 0.001f && Math.abs(bc5Var.b - bc5Var2.b) < 0.001f;
    }

    public static final Object o(pg1 pg1Var, ne0 ne0Var) {
        d74 d74Var = new d74(ne0Var, ne0Var.g());
        return wn4.k(d74Var, true, d74Var, pg1Var);
    }

    public static final ld0 p(q80 q80Var, q80 q80Var2) {
        return q80Var == q80Var2 ? new jd0(q80Var, q80Var, 1) : (b33.F(q80Var.b, 12884901888L) && b33.F(q80Var2.b, 12884901888L)) ? new kd0((g34) q80Var, (g34) q80Var2) : new ld0(q80Var, q80Var2, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ne0 q(ne0 ne0Var, ne0 ne0Var2, pg1 pg1Var) {
        pg1Var.getClass();
        if (pg1Var instanceof ax) {
            return ((ax) pg1Var).r(ne0Var2, ne0Var);
        }
        rh0 g2 = ne0Var2.g();
        return g2 == p31.o ? new y92(ne0Var2, ne0Var, pg1Var) : new z92(ne0Var2, g2, pg1Var, ne0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [p40] */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v7, types: [jz1] */
    public static jz1 r(nh nhVar, cu1 cu1Var, List list, e6 e6Var) {
        ArrayList arrayList;
        Object obj;
        Object obj2;
        nhVar.getClass();
        cu1Var.getClass();
        Iterator it = nhVar.a.iterator();
        while (true) {
            arrayList = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((aw3) obj).b == fw3.o) {
                break;
            }
        }
        aw3 aw3Var = (aw3) obj;
        Long valueOf = aw3Var != null ? Long.valueOf(aw3Var.a) : null;
        List list2 = nhVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            long j = ((bk) obj3).a.c;
            if (valueOf != null && j == valueOf.longValue()) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(w70.s(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj4 = arrayList2.get(i2);
            i2++;
            arrayList3.add(((bk) obj4).a);
        }
        jz1 jz1Var = new jz1(w70.Q(new pz1(1L)), s31.o, arrayList, 12);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            uk s = s((String) it2.next(), arrayList3);
            if (s != null) {
                arrayList4.add(s);
            }
        }
        Iterator it3 = v70.K0(v70.q0(arrayList4), jz1Var.c).iterator();
        while (it3.hasNext()) {
            jz1Var = jz1Var.g(new tk(jz1Var.j(), (uk) it3.next()), new l12(jz1Var.b.size()), cu1Var);
            if (jz1Var == null) {
                kp.w("Required value was null.");
                return null;
            }
        }
        HashSet d2 = jz1Var.d();
        List list3 = y02.x;
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = list3.iterator();
        while (it4.hasNext()) {
            uk s2 = s((String) it4.next(), arrayList3);
            if (s2 != null) {
                arrayList5.add(s2);
            }
        }
        ArrayList F0 = v70.F0(arrayList5, arrayList3);
        ArrayList arrayList6 = new ArrayList();
        int size2 = F0.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj5 = F0.get(i3);
            i3++;
            if (!d2.contains((uk) obj5)) {
                arrayList6.add(obj5);
            }
        }
        List K0 = v70.K0(v70.q0(arrayList6), 16);
        int size3 = arrayList3.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj2 = null;
                break;
            }
            obj2 = arrayList3.get(i4);
            i4++;
            if (((Boolean) e6Var.k(obj2)).booleanValue()) {
                break;
            }
        }
        uk ukVar = (uk) obj2;
        List list4 = y02.w;
        ArrayList arrayList7 = new ArrayList();
        Iterator it5 = list4.iterator();
        while (it5.hasNext()) {
            uk s3 = s((String) it5.next(), arrayList3);
            if (s3 != null) {
                arrayList7.add(s3);
            }
        }
        List list5 = K0;
        ArrayList F02 = v70.F0(arrayList7, list5);
        ArrayList arrayList8 = new ArrayList();
        int size4 = F02.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj6 = F02.get(i5);
            i5++;
            uk ukVar2 = (uk) obj6;
            if (!d2.contains(ukVar2) && !x92.j(ukVar2, ukVar)) {
                arrayList8.add(obj6);
            }
        }
        ArrayList F03 = v70.F0(v70.K0(v70.q0(arrayList8), 1 - w70.S(ukVar).size()), w70.S(ukVar));
        jz1 l = jz1Var.l(new tq1(jz1Var.j(), uq1.C, y02.u, (String) null, 8), 0, null, cu1Var);
        ?? r3 = jz1Var;
        if (l != null) {
            r3 = l;
        }
        long j2 = r3.j();
        x41 a2 = kf2.a();
        ArrayList arrayList9 = new ArrayList(w70.s(a2, 10));
        i0 i0Var = new i0(a2);
        int i6 = 0;
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                ?? r16 = arrayList;
                w70.g0();
                throw r16;
            }
            arrayList9.add(new m61(i6 + j2, (kf2) next));
            i6 = i7;
            arrayList = arrayList;
        }
        jz1 l2 = r3.l(new id1(j2 + arrayList9.size(), "Liquid OS", arrayList9), 0, arrayList, cu1Var);
        jz1 jz1Var2 = r3;
        if (l2 != null) {
            jz1Var2 = l2;
        }
        int size5 = F03.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj7 = F03.get(i8);
            i8++;
            jz1 l3 = jz1Var2.l(new tk(jz1Var2.j(), (uk) obj7), 0, null, cu1Var);
            if (l3 != null) {
                jz1Var2 = l3;
            }
        }
        jz1 l4 = jz1Var2.l(new tq1(jz1Var2.j(), uq1.s, (jk4) null, (String) null, 28), 0, null, cu1Var);
        jz1 jz1Var3 = jz1Var2;
        if (l4 != null) {
            jz1Var3 = l4;
        }
        tq1 tq1Var = new tq1(jz1Var3.j(), uq1.u, (jk4) null, (String) null, 28);
        int i9 = cu1Var.a - tq1Var.c.a;
        if (i9 < 0) {
            i9 = 0;
        }
        jz1 l5 = jz1Var3.l(tq1Var, Math.min(1, jz1Var3.a.size()), new p40(i9, 0), cu1Var);
        jz1 jz1Var4 = jz1Var3;
        if (l5 != null) {
            jz1Var4 = l5;
        }
        long j3 = jz1Var4.j();
        List list6 = y02.v;
        ArrayList arrayList10 = new ArrayList(w70.s(list6, 10));
        for (Object obj8 : list6) {
            int i10 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            arrayList10.add(new tq1(j3 + i, (uq1) obj8, (jk4) null, (String) null, 28));
            i = i10;
        }
        jz1 l6 = jz1Var4.l(new pd5(j3 + arrayList10.size(), y02.s, arrayList10, (dc5) null, 24).d(1), 1, null, cu1Var);
        jz1 jz1Var5 = jz1Var4;
        if (l6 != null) {
            jz1Var5 = l6;
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj9 : list5) {
            uk ukVar3 = (uk) obj9;
            if (!F03.contains(ukVar3) && !x92.j(ukVar3, ukVar)) {
                arrayList11.add(obj9);
            }
        }
        return jz1Var5.r(arrayList11, cu1Var, 1);
    }

    public static final uk s(String str, ArrayList arrayList) {
        Object obj;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (x92.j(((uk) obj).a, str)) {
                break;
            }
        }
        return (uk) obj;
    }

    public static final long t(long j, boolean z, int i, float f2) {
        int h = ((z || i == 2 || i == 4 || i == 5) && od0.d(j)) ? od0.h(j) : Integer.MAX_VALUE;
        if (od0.j(j) != h) {
            h = b33.y(ok4.c(f2), od0.j(j), h);
        }
        return e44.E(0, h, 0, od0.g(j));
    }

    public static Object u(Object obj, Class cls) {
        if (obj instanceof ph1) {
            return cls.cast(obj);
        }
        if (obj instanceof qh1) {
            return u(((qh1) obj).d(), cls);
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + ph1.class + " or " + qh1.class);
    }

    public static final sq2 w(br2 br2Var) {
        br2Var.getClass();
        er2 h = br2Var.h();
        h.getClass();
        m04 m04Var = h.a;
        while (true) {
            sq2 sq2Var = (sq2) ((AtomicReference) m04Var.p).get();
            if (sq2Var != null) {
                return sq2Var;
            }
            zp4 a2 = aq4.a();
            lq0 lq0Var = vw0.a;
            sq2 sq2Var2 = new sq2(h, w70.Z(a2, i13.a.t));
            AtomicReference atomicReference = (AtomicReference) m04Var.p;
            do {
                ne0 ne0Var = null;
                if (atomicReference.compareAndSet(null, sq2Var2)) {
                    lq0 lq0Var2 = vw0.a;
                    kp0.M(sq2Var2, i13.a.t, new v10(sq2Var2, ne0Var, (byte) 5), 2);
                    return sq2Var2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final md x(rh0 rh0Var) {
        md mdVar = (md) rh0Var.q(o63.v);
        if (mdVar != null) {
            return mdVar;
        }
        kp.w("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final mn4 y(sj4 sj4Var) {
        mn4 mn4Var = sj4Var.o;
        mn4Var.getClass();
        return (mn4) ej4.s(mn4Var, sj4Var);
    }

    public static final s44 z(d33 d33Var) {
        Object k = d33Var.k();
        if (k instanceof s44) {
            return (s44) k;
        }
        return null;
    }

    public abstract vy3 v();
}
