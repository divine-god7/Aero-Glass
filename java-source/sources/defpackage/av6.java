package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class av6 implements qz, pa0, nz, kd3, h20, vp4, pm4, d70, q06 {
    public static BitmapShader A;
    public static av6 p;
    public static volatile r91 u;
    public static volatile BitmapShader y;
    public static z8 z;
    public final /* synthetic */ byte o;
    public static final av6 q = new av6((byte) 1);
    public static final av6 r = new av6((byte) 2);
    public static final av6 s = new av6((byte) 3);
    public static final av6 t = new av6((byte) 4);
    public static final av6 v = new av6((byte) 5);
    public static final av6 w = new av6((byte) 6);
    public static final av6 x = new av6((byte) 7);
    public static final av6 B = new av6((byte) 8);
    public static final av6 C = new av6((byte) 9);
    public static final av6 D = new av6((byte) 11);
    public static final /* synthetic */ av6 E = new av6((byte) 12);
    public static final /* synthetic */ av6 F = new av6((byte) 28);
    public static final /* synthetic */ av6 G = new av6((byte) 29);

    public av6(ki0 ki0Var) {
        this.o = (byte) 19;
        new CopyOnWriteArrayList();
    }

    public static Bitmap l(ImageDecoder.Source source, final long j, final boolean z2, final o95 o95Var, int i) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            o95Var = new o95();
        }
        source.getClass();
        if (((int) (j >> 32)) <= 0 || ((int) (4294967295L & j)) <= 0) {
            throw new IOException("No size to decode the wallpaper at: ".concat(b92.b(j)));
        }
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: k95
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                imageDecoder.getClass();
                imageInfo.getClass();
                source2.getClass();
                imageInfo.getSize().getClass();
                long j2 = j;
                int i2 = (int) (j2 >> 32);
                float f = i2;
                int i3 = (int) (j2 & 4294967295L);
                float f2 = i3;
                float max = Math.max(f / r10.getWidth(), f2 / r10.getHeight());
                o95 o95Var2 = o95Var;
                float x2 = b33.x(o95Var2.a, 1.0f, 4.0f) * max;
                int max2 = Math.max(i2, (int) Math.ceil(r10.getWidth() * x2));
                int max3 = Math.max(i3, (int) Math.ceil(r10.getHeight() * x2));
                imageDecoder.setTargetSize(max2, max3);
                int y2 = b33.y(b33.W((max2 * o95Var2.b) - (f / 2.0f)), 0, max2 - i2);
                int y3 = b33.y(b33.W((max3 * o95Var2.c) - (f2 / 2.0f)), 0, max3 - i3);
                imageDecoder.setCrop(new Rect(y2, y3, i2 + y2, i3 + y3));
                imageDecoder.setAllocator(!z2 ? 1 : 0);
            }
        });
        decodeBitmap.getClass();
        return decodeBitmap;
    }

    public static synchronized void s() {
        synchronized (av6.class) {
            if (p == null) {
                p = new av6((byte) 0);
            }
        }
    }

    public static final boolean u() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // defpackage.h20
    public byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.qz
    public Rect b(Activity activity) {
        pz pzVar = qz.a;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                invoke.getClass();
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                invoke2.getClass();
                rect.set((Rect) invoke2);
            }
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            pzVar.getClass();
            Log.w(pz.b, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object newInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, newInstance);
                Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(newInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                    throw e2;
                }
                pzVar.getClass();
                Log.w(pz.b, e2);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    public void c(Drawable drawable, ih1 ih1Var, int i) {
        ih1Var.e0(257732500);
        int i2 = (ih1Var.h(drawable) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            g53 k = th4.k(d53.a, ie0.e);
            boolean h = ih1Var.h(drawable);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                P = new fa4((Object) drawable, (byte) 6);
                ih1Var.m0(P);
            }
            wz.a(d7.p(k, (bg1) P), ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new dm2(this, drawable, i, (byte) 14);
        }
    }

    @Override // defpackage.vp4
    public t67 d(Object obj) {
        return dh6.h(Boolean.TRUE);
    }

    public boolean e(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // defpackage.nz
    public long f(eh1 eh1Var, int i) {
        return ((qv4) eh1Var.e).k(i);
    }

    public void g(a41 a41Var) {
        a41Var.a(ik6.class, y66.a);
        a41Var.a(pq6.class, qd6.a);
        a41Var.a(kk6.class, c76.a);
        a41Var.a(zk6.class, g76.a);
        a41Var.a(uk6.class, d76.a);
        a41Var.a(wk6.class, i76.a);
        a41Var.a(oh6.class, x46.a);
        a41Var.a(mh6.class, u46.a);
        a41Var.a(ej6.class, l66.a);
        a41Var.a(yp6.class, oc6.a);
        a41Var.a(jh6.class, s46.a);
        a41Var.a(ih6.class, r46.a);
        a41Var.a(zl6.class, o86.a);
        a41Var.a(vs6.class, x56.a);
        a41Var.a(vi6.class, f66.a);
        a41Var.a(ni6.class, v56.a);
        a41Var.a(am6.class, r86.a);
        a41Var.a(sp6.class, gc6.a);
        a41Var.a(tp6.class, ic6.a);
        a41Var.a(pp6.class, dc6.a);
        a41Var.a(jl6.class, v76.a);
        a41Var.a(ss6.class, q26.a);
        a41Var.a(ml6.class, y76.a);
        a41Var.a(xm6.class, o96.a);
        a41Var.a(gn6.class, w96.a);
        a41Var.a(zl5.class, t96.a);
        a41Var.a(bn6.class, r96.a);
        a41Var.a(oo6.class, ta6.a);
        a41Var.a(ro6.class, va6.a);
        a41Var.a(wo6.class, jb6.a);
        a41Var.a(to6.class, fb6.a);
        a41Var.a(hl6.class, t76.a);
        a41Var.a(zo6.class, mb6.a);
        a41Var.a(cp6.class, pb6.a);
        a41Var.a(fp6.class, sb6.a);
        a41Var.a(ip6.class, vb6.a);
        a41Var.a(op6.class, yb6.a);
        a41Var.a(lp6.class, ac6.a);
        a41Var.a(ko6.class, ia6.a);
        a41Var.a(wj6.class, v66.a);
        a41Var.a(eo6.class, oa6.a);
        a41Var.a(co6.class, la6.a);
        a41Var.a(ho6.class, ra6.a);
        a41Var.a(xp6.class, lc6.a);
        a41Var.a(er6.class, oe6.a);
        a41Var.a(xf6.class, q36.a);
        a41Var.a(qf6.class, l36.a);
        a41Var.a(mf6.class, i36.a);
        a41Var.a(tf6.class, o36.a);
        a41Var.a(eg6.class, v36.a);
        a41Var.a(bg6.class, t36.a);
        a41Var.a(ig6.class, y36.a);
        a41Var.a(mg6.class, b46.a);
        a41Var.a(qg6.class, e46.a);
        a41Var.a(rg6.class, h46.a);
        a41Var.a(ug6.class, i46.a);
        a41Var.a(kz5.class, h26.a);
        a41Var.a(pz5.class, l26.a);
        a41Var.a(nz5.class, i26.a);
        a41Var.a(rj6.class, r66.a);
        a41Var.a(rh6.class, z46.a);
        a41Var.a(rw5.class, sz5.a);
        a41Var.a(ow5.class, uz5.a);
        a41Var.a(ii6.class, j56.a);
        a41Var.a(xw5.class, vz5.a);
        a41Var.a(uw5.class, wz5.a);
        a41Var.a(tx5.class, s06.a);
        a41Var.a(qx5.class, u06.a);
        a41Var.a(fx5.class, yz5.a);
        a41Var.a(bx5.class, zz5.a);
        a41Var.a(my5.class, d16.a);
        a41Var.a(ky5.class, e16.a);
        a41Var.a(ry5.class, j16.a);
        a41Var.a(py5.class, m16.a);
        a41Var.a(jz5.class, a26.a);
        a41Var.a(hz5.class, d26.a);
        a41Var.a(xy5.class, p16.a);
        a41Var.a(uy5.class, s16.a);
        a41Var.a(ez5.class, v16.a);
        a41Var.a(az5.class, z16.a);
        a41Var.a(es6.class, zc6.a);
        a41Var.a(hr6.class, c56.a);
        a41Var.a(ur6.class, r76.a);
        a41Var.a(rr6.class, p76.a);
        a41Var.a(kr6.class, b66.a);
        a41Var.a(as6.class, vc6.a);
        a41Var.a(yr6.class, rc6.a);
        a41Var.a(gs6.class, cd6.a);
        a41Var.a(nr6.class, n66.a);
        a41Var.a(os6.class, ue6.a);
        a41Var.a(ms6.class, ye6.a);
        a41Var.a(is6.class, re6.a);
        a41Var.a(bq6.class, fd6.a);
        a41Var.a(pj6.class, p66.a);
        a41Var.a(zj6.class, w66.a);
        a41Var.a(if6.class, t26.a);
        a41Var.a(zi6.class, h66.a);
        a41Var.a(uj6.class, s66.a);
        a41Var.a(li6.class, l56.a);
        a41Var.a(ai6.class, f56.a);
        a41Var.a(ei6.class, g56.a);
        a41Var.a(xh6.class, d56.a);
        a41Var.a(hi6.class, i56.a);
        a41Var.a(el6.class, n76.a);
        a41Var.a(cl6.class, l76.a);
        a41Var.a(kw5.class, rz5.a);
        a41Var.a(yq6.class, ae6.a);
        a41Var.a(dr6.class, ge6.a);
        a41Var.a(ar6.class, de6.a);
        a41Var.a(ef6.class, p26.a);
        a41Var.a(dh6.class, p46.a);
        a41Var.a(bh6.class, n46.a);
        a41Var.a(xg6.class, k46.a);
        a41Var.a(pl6.class, h86.a);
        a41Var.a(vl6.class, m86.a);
        a41Var.a(sl6.class, j86.a);
        a41Var.a(nx5.class, n06.a);
        a41Var.a(jx5.class, o06.a);
        a41Var.a(dm6.class, u86.a);
        a41Var.a(km6.class, d96.a);
        a41Var.a(gm6.class, x86.a);
        a41Var.a(jm6.class, a96.a);
        a41Var.a(gy5.class, v06.a);
        a41Var.a(dy5.class, y06.a);
        a41Var.a(hq6.class, md6.a);
        a41Var.a(eq6.class, id6.a);
        a41Var.a(sq6.class, sd6.a);
        a41Var.a(vq6.class, wd6.a);
        a41Var.a(kn6.class, y96.a);
        a41Var.a(zn6.class, ga6.a);
        a41Var.a(on6.class, ba6.a);
        a41Var.a(vn6.class, ea6.a);
        a41Var.a(oy5.class, g16.a);
        a41Var.a(ny5.class, h16.a);
        a41Var.a(bj6.class, j66.a);
        a41Var.a(pi6.class, c66.a);
        a41Var.a(nm6.class, g96.a);
        a41Var.a(um6.class, m96.a);
        a41Var.a(qm6.class, j96.a);
        a41Var.a(jy5.class, b16.a);
        a41Var.a(hy5.class, c16.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(2:22|23))(6:30|31|32|33|(1:35)|28)|24|25|26))|43|6|7|(0)(0)|24|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r7 != r5) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0044, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0032, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
    
        android.util.Log.w("FirebaseSessions", "Error getting Firebase installation id .", r7);
        r8 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(defpackage.v81 r8, defpackage.pe0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.j82
            if (r0 == 0) goto L13
            r0 = r9
            j82 r0 = (defpackage.j82) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            j82 r0 = new j82
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.s
            int r9 = r0.u
            java.lang.String r1 = "FirebaseSessions"
            r2 = 2
            r3 = 1
            java.lang.String r4 = ""
            bi0 r5 = defpackage.bi0.o
            if (r9 == 0) goto L46
            if (r9 == r3) goto L3c
            if (r9 != r2) goto L35
            java.lang.Object r8 = r0.r
            java.lang.String r8 = (java.lang.String) r8
            defpackage.u42.R(r7)     // Catch: java.lang.Exception -> L32
            goto L8b
        L32:
            r7 = move-exception
            goto L92
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            r7 = 0
            return r7
        L3c:
            java.lang.Object r8 = r0.r
            v81 r8 = (defpackage.v81) r8
            defpackage.u42.R(r7)     // Catch: java.lang.Exception -> L44
            goto L61
        L44:
            r7 = move-exception
            goto L70
        L46:
            defpackage.u42.R(r7)
            r7 = r8
            u81 r7 = (defpackage.u81) r7     // Catch: java.lang.Exception -> L44
            t67 r8 = r7.e()     // Catch: java.lang.Exception -> L44
            r8.getClass()     // Catch: java.lang.Exception -> L6c
            r0.r = r7     // Catch: java.lang.Exception -> L6c
            r0.u = r3     // Catch: java.lang.Exception -> L6c
            java.lang.Object r8 = defpackage.ih6.o(r8, r0)     // Catch: java.lang.Exception -> L6c
            if (r8 != r5) goto L5e
            goto L8a
        L5e:
            r6 = r8
            r8 = r7
            r7 = r6
        L61:
            wu r7 = (defpackage.wu) r7     // Catch: java.lang.Exception -> L44
            java.lang.String r7 = r7.a     // Catch: java.lang.Exception -> L44
            r7.getClass()     // Catch: java.lang.Exception -> L44
            r6 = r8
            r8 = r7
            r7 = r6
            goto L77
        L6c:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L70:
            java.lang.String r9 = "Error getting authentication token."
            android.util.Log.w(r1, r9, r7)
            r7 = r8
            r8 = r4
        L77:
            u81 r7 = (defpackage.u81) r7     // Catch: java.lang.Exception -> L32
            t67 r7 = r7.c()     // Catch: java.lang.Exception -> L32
            r7.getClass()     // Catch: java.lang.Exception -> L32
            r0.r = r8     // Catch: java.lang.Exception -> L32
            r0.u = r2     // Catch: java.lang.Exception -> L32
            java.lang.Object r7 = defpackage.ih6.o(r7, r0)     // Catch: java.lang.Exception -> L32
            if (r7 != r5) goto L8b
        L8a:
            return r5
        L8b:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L32
            if (r7 != 0) goto L90
            goto L97
        L90:
            r4 = r7
            goto L97
        L92:
            java.lang.String r9 = "Error getting Firebase installation id ."
            android.util.Log.w(r1, r9, r7)
        L97:
            k82 r7 = new k82
            r7.<init>(r4, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av6.h(v81, pe0):java.lang.Object");
    }

    public void i(String str) {
        if (e(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // defpackage.d70
    public long j() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.pm4
    public StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    public BitmapShader m() {
        BitmapShader bitmapShader;
        BitmapShader bitmapShader2 = y;
        if (bitmapShader2 != null) {
            return bitmapShader2;
        }
        synchronized (this) {
            bitmapShader = y;
            if (bitmapShader == null) {
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                createBitmap.getClass();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
                y = bitmapShader;
            }
        }
        return bitmapShader;
    }

    public synchronized BitmapShader n(z8 z8Var) {
        BitmapShader bitmapShader = A;
        if (bitmapShader != null) {
            if (z != z8Var) {
                bitmapShader = null;
            }
            if (bitmapShader != null) {
                return bitmapShader;
            }
        }
        Bitmap h = u42.h(z8Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader2 = new BitmapShader(h, tileMode, tileMode);
        z = z8Var;
        A = bitmapShader2;
        return bitmapShader2;
    }

    public String o(Context context) {
        context.getClass();
        r91 r91Var = u;
        if (r91Var != null) {
            return r91Var.o;
        }
        synchronized (this) {
            r91 r91Var2 = u;
            if (r91Var2 != null) {
                return r91Var2.o;
            }
            CameraManager cameraManager = (CameraManager) context.getSystemService(CameraManager.class);
            boolean z2 = false;
            String str = null;
            if (cameraManager != null) {
                try {
                    String[] cameraIdList = cameraManager.getCameraIdList();
                    cameraIdList.getClass();
                    int length = cameraIdList.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        String str2 = cameraIdList[i];
                        if (x92.j(cameraManager.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                            str = str2;
                            break;
                        }
                        i++;
                    }
                } catch (CameraAccessException | RuntimeException unused) {
                }
            }
            u = new r91(str, z2);
            return str;
        }
    }

    public void p(String str) {
        if (e(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public void q(String str, Exception exc) {
        if (e(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        Object g = shVar.g(new jx3(pr2.class, Executor.class));
        g.getClass();
        return e44.F((Executor) g);
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case 28:
                return new Boolean(((Boolean) bu5.a.get()).booleanValue());
            default:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(9, "45770616", true).get()).booleanValue());
        }
    }

    public /* synthetic */ av6(byte b) {
        this.o = b;
    }
}
