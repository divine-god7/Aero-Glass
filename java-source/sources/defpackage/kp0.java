package defpackage;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import com.siddastic.launcher.HomeActivity;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class kp0 {
    public static final ne0[] a = new ne0[0];
    public static final Object b = new Object();
    public static final ex0 c = new ex0();
    public static final cb d = new cb(3);
    public static final vy3 e = new vy3(0.0f, 0.0f, 10.0f, 10.0f);
    public static final /* synthetic */ int f = 0;
    public static final /* synthetic */ int g = 0;
    public static final /* synthetic */ int h = 0;
    public static final /* synthetic */ int i = 0;

    public static final Object A(pg1 pg1Var, ne0 ne0Var) {
        ja1 ja1Var = new ja1(ne0Var, ne0Var.g());
        return wn4.k(ja1Var, true, ja1Var, pg1Var);
    }

    public static final s73 B(bb4 bb4Var, bg1 bg1Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            ya4 a2 = bb4Var.a();
            gl2 gl2Var = a2.c;
            if (gl2Var.J() && gl2Var.I()) {
                vy3 g2 = a2.g();
                s73 s73Var = new s73(48);
                m04 m04Var = new m04((byte) 19);
                m04Var.r(w70.c0(g2));
                E(bg1Var, s73Var, new m04((byte) 19), m04Var, a2, a2);
                return s73Var;
            }
            s73 s73Var2 = s82.a;
            s73Var2.getClass();
            return s73Var2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void C(bg1 bg1Var, s73 s73Var, m04 m04Var, m04 m04Var2, ya4 ya4Var, ya4 ya4Var2) {
        List i2;
        m04 m04Var3 = m04Var;
        Region region = (Region) m04Var3.p;
        m04 m04Var4 = m04Var2;
        Region region2 = (Region) m04Var4.p;
        gl2 gl2Var = ya4Var2.c;
        gl2 gl2Var2 = ya4Var2.c;
        if (!gl2Var.J() || !gl2Var2.I() || region2.isEmpty()) {
            if (ya4Var2.n()) {
                D(s73Var, ya4Var, ya4Var2);
                return;
            }
            return;
        }
        vy3 m = ya4Var2.m();
        if (m.h()) {
            fr0 f2 = ya4Var2.f();
            if (f2 == null) {
                n72 n72Var = gl2Var2.T.c;
                m = w70.B(n72Var).N(n72Var, false);
            } else {
                f53 f53Var = ((f53) f2).o;
                Object g2 = ya4Var2.d.o.g(sa4.b);
                if (g2 == null) {
                    g2 = null;
                }
                m = b33.E(f53Var, g2 != null, false);
            }
        }
        x82 c0 = w70.c0(m);
        m04Var3.r(c0);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i3 = ya4Var2.f;
            if (i3 == ya4Var.f) {
                i3 = -1;
            }
            Rect bounds = region.getBounds();
            s73Var.i(i3, new ab4(ya4Var2, new x82(bounds.left, bounds.top, bounds.right, bounds.bottom)));
            i2 = ya4Var2.i((r3 & 1) != 0 ? !ya4Var2.b : false, (r3 & 2) == 0);
            int size = i2.size() - 1;
            while (-1 < size) {
                if (!((Boolean) bg1Var.k(i2.get(size))).booleanValue()) {
                    C(bg1Var, s73Var, m04Var3, m04Var4, ya4Var, (ya4) i2.get(size));
                }
                size--;
                m04Var3 = m04Var;
                m04Var4 = m04Var2;
            }
            if (K(ya4Var2)) {
                region2.op(c0.a, c0.b, c0.c, c0.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void D(s73 s73Var, ya4 ya4Var, ya4 ya4Var2) {
        gl2 gl2Var;
        ya4 l = ya4Var2.l();
        vy3 g2 = (l == null || (gl2Var = l.c) == null || !gl2Var.J()) ? e : l.g();
        int i2 = ya4Var2.f;
        if (i2 == ya4Var.f) {
            i2 = -1;
        }
        s73Var.i(i2, new ab4(ya4Var2, w70.c0(g2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ad, code lost:
    
        if (r5 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        if (r2 != null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void E(defpackage.bg1 r17, defpackage.s73 r18, defpackage.m04 r19, defpackage.m04 r20, defpackage.ya4 r21, defpackage.ya4 r22) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp0.E(bg1, s73, m04, m04, ya4, ya4):void");
    }

    public static final long F(ih1 ih1Var) {
        return ih1Var.T;
    }

    public static final String G(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static ResolveInfo H(Context context) {
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static String I(i3 i3Var) {
        i3Var.getClass();
        if (i3Var instanceof h3) {
            return "image/*";
        }
        if (i3Var instanceof g3) {
            return null;
        }
        kp.r();
        return null;
    }

    public static final boolean J(ya4 ya4Var) {
        cb3 d2 = ya4Var.d();
        q83 q83Var = ya4Var.d.o;
        return (d2 != null ? d2.t1() : false) || q83Var.c(db4.p) || q83Var.c(db4.o);
    }

    public static final boolean K(ya4 ya4Var) {
        if (!J(ya4Var)) {
            ta4 ta4Var = ya4Var.d;
            if (ta4Var.q) {
                return true;
            }
            q83 q83Var = ta4Var.o;
            Object[] objArr = q83Var.b;
            Object[] objArr2 = q83Var.c;
            long[] jArr = q83Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                Object obj2 = objArr2[i5];
                                if (((gb4) obj).c) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        }
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return false;
    }

    public static final zm4 L(ai0 ai0Var, rh0 rh0Var, di0 di0Var, pg1 pg1Var) {
        rh0 J = x92.J(ai0Var, rh0Var);
        di0Var.getClass();
        zm4 ip2Var = di0Var == di0.p ? new ip2(J, pg1Var) : new zm4(J, true);
        ip2Var.l0(di0Var, ip2Var, pg1Var);
        return ip2Var;
    }

    public static zm4 M(ai0 ai0Var, rh0 rh0Var, pg1 pg1Var, int i2) {
        if ((i2 & 1) != 0) {
            rh0Var = p31.o;
        }
        return L(ai0Var, rh0Var, (i2 & 2) != 0 ? di0.o : di0.r, pg1Var);
    }

    public static final Bundle N(View view, vy3 vy3Var, boolean z) {
        Context context;
        view.getClass();
        float f2 = vy3Var.b;
        float f3 = vy3Var.a;
        ActivityOptions makeCustomAnimation = z ? ActivityOptions.makeCustomAnimation(view.getContext(), R.anim.fade_in, R.anim.fade_out) : vy3Var.h() ? ActivityOptions.makeBasic() : ActivityOptions.makeScaleUpAnimation(view, b33.W(f3), b33.W(f2), b33.W(vy3Var.c - f3), b33.W(vy3Var.d - f2));
        if (Build.VERSION.SDK_INT >= 33) {
            makeCustomAnimation.setSplashScreenStyle(1);
        }
        Context context2 = view.getContext();
        context2.getClass();
        while (true) {
            if (!(context2 instanceof Activity)) {
                if (!(context2 instanceof ContextWrapper)) {
                    context = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
                context2.getClass();
            } else {
                context = (Activity) context2;
                break;
            }
        }
        HomeActivity homeActivity = context instanceof HomeActivity ? (HomeActivity) context : null;
        if (homeActivity != null) {
            homeActivity.I0 = SystemClock.uptimeMillis();
        }
        Bundle bundle = makeCustomAnimation.toBundle();
        bundle.getClass();
        return bundle;
    }

    public static float O(int i2) {
        float f2 = i2 / 255.0f;
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List P(fi4 fi4Var, int i2, fi4 fi4Var2, boolean z, boolean z2, boolean z3) {
        s31 s31Var;
        boolean z4;
        int i3;
        int i4;
        int t = fi4Var.t(i2);
        int i5 = i2 + t;
        int f2 = fi4Var.f(fi4Var.b, fi4Var.q(i2));
        int f3 = fi4Var.f(fi4Var.b, fi4Var.q(i5));
        int i6 = f3 - f2;
        boolean z5 = i2 >= 0 && (fi4Var.b[(fi4Var.q(i2) * 5) + 1] & 201326592) != 0;
        fi4Var2.v(t);
        fi4Var2.w(i6, fi4Var2.t);
        if (fi4Var.g < i5) {
            fi4Var.A(i5);
        }
        if (fi4Var.k < f3) {
            fi4Var.B(f3, i5);
        }
        int[] iArr = fi4Var2.b;
        int i7 = fi4Var2.t;
        int i8 = i7 * 5;
        aq.n0(fi4Var.b, iArr, i8, i2 * 5, i5 * 5);
        Object[] objArr = fi4Var2.c;
        int i9 = fi4Var2.i;
        System.arraycopy(fi4Var.c, f2, objArr, i9, i6);
        int i10 = fi4Var2.v;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i2;
        int i12 = i7 + t;
        int f4 = i9 - fi4Var2.f(iArr, i7);
        int i13 = fi4Var2.m;
        int i14 = fi4Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int[] iArr2 = iArr;
            int f5 = fi4Var2.f(iArr, i16) + f4;
            if (i15 < i16) {
                i3 = i7;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = fi4Var2.k;
            }
            iArr2[(i16 * 5) + 4] = fi4.h(f5, i4, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i7 = i3;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        fi4Var2.m = i15;
        int b2 = ei4.b(fi4Var.d, i2, fi4Var.o());
        int b3 = ei4.b(fi4Var.d, i5, fi4Var.o());
        if (b2 < b3) {
            ArrayList arrayList = fi4Var.d;
            ArrayList arrayList2 = new ArrayList(b3 - b2);
            for (int i18 = b2; i18 < b3; i18++) {
                dh1 dh1Var = (dh1) arrayList.get(i18);
                dh1Var.a += i11;
                arrayList2.add(dh1Var);
            }
            fi4Var2.d.addAll(ei4.b(fi4Var2.d, fi4Var2.t, fi4Var2.o()), arrayList2);
            arrayList.subList(b2, b3).clear();
            s31Var = arrayList2;
        } else {
            s31Var = s31.o;
        }
        s31 s31Var2 = s31Var;
        if (!s31Var2.isEmpty()) {
            HashMap hashMap = fi4Var.e;
            HashMap hashMap2 = fi4Var2.e;
            if (hashMap != null && hashMap2 != null) {
                int size = s31Var2.size();
                for (int i19 = 0; i19 < size; i19++) {
                }
            }
        }
        int i20 = fi4Var2.v;
        fi4Var2.P(i10);
        int F = fi4Var.F(fi4Var.b, i2);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = F >= 0;
            if (z7) {
                fi4Var.Q();
                fi4Var.a(F - fi4Var.t);
                fi4Var.Q();
            }
            fi4Var.a(i2 - fi4Var.t);
            boolean I = fi4Var.I();
            if (z7) {
                fi4Var.N();
                fi4Var.i();
                fi4Var.N();
                fi4Var.i();
            }
            z4 = I;
        } else {
            boolean J = fi4Var.J(i2, t);
            fi4Var.K(f2, i6, i2 - 1);
            z4 = J;
        }
        if (z4) {
            cc0.a("Unexpectedly removed anchors");
        }
        int i21 = fi4Var2.o;
        int i22 = iArr3[i8 + 1];
        fi4Var2.o = i21 + ((1073741824 & i22) != 0 ? 1 : i22 & 67108863);
        if (z2) {
            fi4Var2.t = i12;
            fi4Var2.i = i9 + i6;
        }
        if (z6) {
            fi4Var2.V(i10);
        }
        return s31Var;
    }

    public static final g53 Q(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new rd3(bg1Var));
    }

    public static final lj1 R(Context context, zm1 zm1Var, boolean z) {
        boolean z2;
        UiModeManager uiModeManager;
        float contrast;
        zm1 zm1Var2;
        context.getClass();
        zm1Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        boolean z3 = false;
        boolean z4 = powerManager != null && powerManager.isPowerSaveMode();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager == null || !activityManager.isLowRamDevice()) {
            z2 = false;
        } else {
            z2 = false;
            z3 = true;
        }
        if (i2 >= 34 && (uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class)) != null) {
            contrast = uiModeManager.getContrast();
            if (contrast >= 0.5f) {
                zm1Var2 = zm1Var;
                z2 = true;
                return new lj1(i2, z4, z3, z, z2, zm1Var2);
            }
        }
        zm1Var2 = zm1Var;
        return new lj1(i2, z4, z3, z, z2, zm1Var2);
    }

    public static final gh1 S(ih1 ih1Var) {
        ih1 ih1Var2;
        ih1Var.a0(206, cc0.e);
        if (ih1Var.S) {
            fi4.y(ih1Var.I);
        }
        Object H = ih1Var.H();
        nh1 nh1Var = H instanceof nh1 ? (nh1) H : null;
        if (nh1Var == null) {
            ih1Var2 = ih1Var;
            nh1Var = new s24(new fh1(new gh1(ih1Var2, ih1Var.T, ih1Var.q, ih1Var.C, ih1Var.h.H)), -1);
            ih1Var2.n0(nh1Var);
        } else {
            ih1Var2 = ih1Var;
        }
        gh1 gh1Var = ((fh1) nh1Var.a).o;
        gh1Var.f.setValue(ih1Var2.l());
        ih1Var2.q(false);
        return gh1Var;
    }

    public static final mo1 T(zm1 zm1Var, boolean z, ih1 ih1Var) {
        Context context = (Context) ih1Var.j(e7.b);
        boolean f2 = ih1Var.f(context) | ih1Var.d(zm1Var.ordinal()) | ih1Var.g(z);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (f2 || P == obj) {
            P = ux5.x(R(context, zm1Var, z));
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        Boolean valueOf = Boolean.valueOf(z);
        boolean f3 = ih1Var.f(w83Var) | ih1Var.d(zm1Var.ordinal()) | ih1Var.g(z) | ih1Var.h(context);
        Object P2 = ih1Var.P();
        if (f3 || P2 == obj) {
            P2 = new oo1(context, zm1Var, z, w83Var);
            ih1Var.m0(P2);
        }
        k(context, zm1Var, valueOf, (bg1) P2, ih1Var);
        return n63.O((lj1) w83Var.getValue());
    }

    public static final bg1 U(ih1 ih1Var) {
        View view = (View) ih1Var.j(e7.f);
        w83 F = ux5.F(ih1Var.j(zy3.a), ih1Var);
        boolean f2 = ih1Var.f(view);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new v4(view, F, (byte) 4);
            ih1Var.m0(P);
        }
        return (bg1) P;
    }

    public static final g53 V(g53 g53Var, String str) {
        return g53Var.f(new ts4(str));
    }

    public static final long W(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final Rect X(vy3 vy3Var) {
        vy3Var.getClass();
        if (vy3Var.h()) {
            return null;
        }
        return new Rect(b33.W(vy3Var.a), b33.W(vy3Var.b), b33.W(vy3Var.c), b33.W(vy3Var.d));
    }

    public static final String Y(ne0 ne0Var) {
        Object k24Var;
        if (ne0Var instanceof qw0) {
            return ((qw0) ne0Var).toString();
        }
        try {
            k24Var = ne0Var + '@' + G(ne0Var);
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (l24.a(k24Var) != null) {
            k24Var = ne0Var.getClass().getName() + '@' + G(ne0Var);
        }
        return (String) k24Var;
    }

    public static final Object Z(rh0 rh0Var, pg1 pg1Var, ne0 ne0Var) {
        Unsafe unsafe;
        long j;
        rh0 g2 = ne0Var.g();
        rh0 l = !((Boolean) rh0Var.t(new eb0((byte) 7), Boolean.FALSE)).booleanValue() ? g2.l(rh0Var) : x92.v(g2, rh0Var, false);
        or4.q(l);
        if (l == g2) {
            d74 d74Var = new d74(ne0Var, l);
            return wn4.k(d74Var, true, d74Var, pg1Var);
        }
        za6 za6Var = za6.p;
        if (x92.j(l.q(za6Var), g2.q(za6Var))) {
            n45 n45Var = new n45(ne0Var, l);
            rh0 rh0Var2 = n45Var.r;
            Object W = u42.W(rh0Var2, null);
            try {
                return wn4.k(n45Var, true, n45Var, pg1Var);
            } finally {
                u42.L(rh0Var2, W);
            }
        }
        rw0 rw0Var = new rw0(ne0Var, l);
        try {
            e44.R(n63.E(n63.q(rw0Var, rw0Var, pg1Var)), t45.a);
            do {
                unsafe = cq.a;
                j = rw0.t;
                int intVolatile = unsafe.getIntVolatile(rw0Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        kp.w("Already suspended");
                        return null;
                    }
                    Object N = d7.N(rw0Var.R());
                    if (N instanceof t90) {
                        throw ((t90) N).a;
                    }
                    return N;
                }
            } while (!unsafe.compareAndSwapInt(rw0Var, j, 0, 1));
            return bi0.o;
        } catch (Throwable th) {
            Throwable th2 = th;
            if (th2 instanceof pw0) {
                th2 = ((pw0) th2).o;
            }
            rw0Var.h(new k24(th2));
            throw th2;
        }
    }

    public static final xu0 h(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        je1 a2 = ke1.a(f2);
        if (a2 == null) {
            a2 = new as2(f2);
        }
        return new xu0(f3, f2, a2);
    }

    public static final void i(Object obj, bg1 bg1Var, ih1 ih1Var) {
        boolean f2 = ih1Var.f(obj);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new cx0(bg1Var);
            ih1Var.m0(P);
        }
    }

    public static final void j(Object obj, Object obj2, bg1 bg1Var, ih1 ih1Var) {
        boolean f2 = ih1Var.f(obj) | ih1Var.f(obj2);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new cx0(bg1Var);
            ih1Var.m0(P);
        }
    }

    public static final void k(Object obj, Object obj2, Object obj3, bg1 bg1Var, ih1 ih1Var) {
        boolean f2 = ih1Var.f(obj) | ih1Var.f(obj2) | ih1Var.f(obj3);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new cx0(bg1Var);
            ih1Var.m0(P);
        }
    }

    public static final void l(Object[] objArr, bg1 bg1Var, ih1 ih1Var) {
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        boolean d2 = ih1Var.d(copyOf.length);
        for (Object obj : copyOf) {
            d2 |= ih1Var.f(obj);
        }
        Object P = ih1Var.P();
        if (d2 || P == yb0.a) {
            ih1Var.m0(new cx0(bg1Var));
        }
    }

    public static v14 m(int i2, qe1 qe1Var) {
        return new v14(i2, qe1Var, new pe1(new oe1[0]));
    }

    public static final void n(pg1 pg1Var, ih1 ih1Var, Object obj) {
        rh0 rh0Var = ih1Var.R;
        boolean f2 = ih1Var.f(obj);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new oe2(rh0Var, pg1Var);
            ih1Var.m0(P);
        }
    }

    public static final void o(Object obj, Object obj2, pg1 pg1Var, ih1 ih1Var) {
        rh0 rh0Var = ih1Var.R;
        boolean f2 = ih1Var.f(obj) | ih1Var.f(obj2);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new oe2(rh0Var, pg1Var);
            ih1Var.m0(P);
        }
    }

    public static final void p(Object obj, Object obj2, Object obj3, pg1 pg1Var, ih1 ih1Var) {
        rh0 rh0Var = ih1Var.R;
        boolean f2 = ih1Var.f(obj) | ih1Var.f(obj2) | ih1Var.f(obj3);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new oe2(rh0Var, pg1Var);
            ih1Var.m0(P);
        }
    }

    public static final void q(Object[] objArr, pg1 pg1Var, ih1 ih1Var) {
        rh0 rh0Var = ih1Var.R;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        boolean d2 = ih1Var.d(copyOf.length);
        for (Object obj : copyOf) {
            d2 |= ih1Var.f(obj);
        }
        Object P = ih1Var.P();
        if (d2 || P == yb0.a) {
            ih1Var.m0(new oe2(rh0Var, pg1Var));
        }
    }

    public static final void r(zf1 zf1Var, final g53 g53Var, final eo2 eo2Var, final rn2 rn2Var, ih1 ih1Var, int i2) {
        ih1Var.e0(1055276397);
        int i3 = (ih1Var.h(zf1Var) ? 4 : 2) | i2 | (ih1Var.f(g53Var) ? 32 : 16) | (ih1Var.f(eo2Var) ? 256 : 128) | (ih1Var.f(rn2Var) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            final w83 F = ux5.F(zf1Var, ih1Var);
            x92.e(d7.I(-933153643, new qg1() { // from class: pn2
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    g53 f2;
                    Object obj4;
                    t54 t54Var = (t54) obj;
                    ih1 ih1Var2 = (ih1) obj2;
                    ((Integer) obj3).getClass();
                    Object P = ih1Var2.P();
                    Object obj5 = yb0.a;
                    if (P == obj5) {
                        P = new mn2(t54Var, new e9(F, (byte) 14));
                        ih1Var2.m0(P);
                    }
                    mn2 mn2Var = (mn2) P;
                    Object P2 = ih1Var2.P();
                    if (P2 == obj5) {
                        P2 = new gp4(new f44(mn2Var));
                        ih1Var2.m0(P2);
                    }
                    gp4 gp4Var = (gp4) P2;
                    eo2 eo2Var2 = eo2.this;
                    if (eo2Var2 != null) {
                        ih1Var2.d0(1743490539);
                        ih1Var2.d0(887527095);
                        String str = Build.FINGERPRINT;
                        if (str == null || !str.equals("robolectric")) {
                            ih1Var2.d0(1345729441);
                            View view = (View) ih1Var2.j(e7.f);
                            boolean f3 = ih1Var2.f(view);
                            Object P3 = ih1Var2.P();
                            if (f3 || P3 == obj5) {
                                Object tag = view.getTag(2131296340);
                                P3 = tag instanceof wu3 ? (wu3) tag : null;
                                if (P3 == null) {
                                    P3 = new eb(view);
                                    view.setTag(2131296340, P3);
                                }
                                ih1Var2.m0(P3);
                            }
                            obj4 = (wu3) P3;
                            ih1Var2.q(false);
                        } else {
                            ih1Var2.d0(1345548711);
                            Object P4 = ih1Var2.P();
                            if (P4 == obj5) {
                                P4 = new xu3();
                                ih1Var2.m0(P4);
                            }
                            obj4 = (xu3) P4;
                            ih1Var2.q(false);
                        }
                        Object obj6 = obj4;
                        ih1Var2.q(false);
                        Object[] objArr = {eo2Var2, mn2Var, gp4Var, obj6};
                        boolean f4 = ih1Var2.f(eo2Var2) | ih1Var2.h(mn2Var) | ih1Var2.h(gp4Var) | ih1Var2.h(obj6);
                        Object P5 = ih1Var2.P();
                        if (f4 || P5 == obj5) {
                            Object on2Var = new on2(eo2Var2, mn2Var, gp4Var, obj6, (byte) 0);
                            ih1Var2.m0(on2Var);
                            P5 = on2Var;
                        }
                        kp0.l(objArr, (bg1) P5, ih1Var2);
                        ih1Var2.q(false);
                    } else {
                        ih1Var2.d0(1744076749);
                        ih1Var2.q(false);
                    }
                    int i4 = fo2.a;
                    g53 g53Var2 = g53Var;
                    if (eo2Var2 != null && (f2 = g53Var2.f(new m25(eo2Var2))) != null) {
                        g53Var2 = f2;
                    }
                    boolean f5 = ih1Var2.f(mn2Var);
                    Object obj7 = rn2Var;
                    boolean f6 = f5 | ih1Var2.f(obj7);
                    Object P6 = ih1Var2.P();
                    if (f6 || P6 == obj5) {
                        P6 = new c00(mn2Var, obj7, (byte) 6);
                        ih1Var2.m0(P6);
                    }
                    ux5.d(gp4Var, g53Var2, (pg1) P6, ih1Var2, 8);
                    return t45.a;
                }
            }, ih1Var), ih1Var, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new qn2(zf1Var, g53Var, eo2Var, rn2Var, i2, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static final void s(final zf1 zf1Var, ih1 ih1Var, final int i2) {
        ey3 ey3Var;
        pg1 pg1Var;
        xf1 xf1Var;
        ih1Var.e0(-2047119994);
        int i3 = (ih1Var.h(zf1Var) ? 4 : 2) | i2;
        final byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            yf1 yf1Var = (yf1) ih1Var.j(tt2.a);
            yf1 yf1Var2 = null;
            if (yf1Var == null) {
                ih1Var.d0(-571362883);
                View view = (View) ih1Var.j(e7.f);
                view.getClass();
                while (true) {
                    if (view == null) {
                        yf1Var = null;
                        break;
                    }
                    Object tag = view.getTag(2131296403);
                    yf1 yf1Var3 = tag instanceof yf1 ? (yf1) tag : null;
                    if (yf1Var3 != null) {
                        yf1Var = yf1Var3;
                        break;
                    } else {
                        ?? b3 = ho4.b(view);
                        view = b3 instanceof View ? (View) b3 : null;
                    }
                }
            } else {
                ih1Var.d0(-571365177);
            }
            ih1Var.q(false);
            if (yf1Var == null) {
                ih1Var.d0(-571361040);
                Context context = (Context) ih1Var.j(e7.b);
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    }
                    if (context instanceof yf1) {
                        yf1Var2 = context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
                yf1Var = yf1Var2;
            } else {
                ih1Var.d0(-571365101);
            }
            ih1Var.q(false);
            if (yf1Var == null || (xf1Var = (xf1) ((la0) yf1Var).u.getValue()) == null) {
                ey3Var = ih1Var.u();
                if (ey3Var != null) {
                    pg1Var = new pg1(zf1Var, i2, r4) { // from class: y04
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ zf1 p;

                        {
                            this.o = r3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = this.o;
                            t45 t45Var = t45.a;
                            zf1 zf1Var2 = this.p;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    kp0.s(zf1Var2, ih1Var2, e44.Z(1));
                                    break;
                                default:
                                    kp0.s(zf1Var2, ih1Var2, e44.Z(1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    ey3Var.d = pg1Var;
                }
                return;
            }
            ?? r0 = (ih1Var.h(xf1Var) ? 1 : 0) | ((i3 & 14) == 4 ? (byte) 1 : (byte) 0);
            Object P = ih1Var.P();
            if (r0 != 0 || P == yb0.a) {
                P = new v4(xf1Var, zf1Var, (byte) 13);
                ih1Var.m0(P);
            }
            j(xf1Var, zf1Var, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3Var = ih1Var.u();
        if (ey3Var != null) {
            pg1Var = new pg1(zf1Var, i2, b2) { // from class: y04
                public final /* synthetic */ byte o;
                public final /* synthetic */ zf1 p;

                {
                    this.o = b2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b4 = this.o;
                    t45 t45Var = t45.a;
                    zf1 zf1Var2 = this.p;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case u42.s /* 0 */:
                            kp0.s(zf1Var2, ih1Var2, e44.Z(1));
                            break;
                        default:
                            kp0.s(zf1Var2, ih1Var2, e44.Z(1));
                            break;
                    }
                    return t45Var;
                }
            };
            ey3Var.d = pg1Var;
        }
    }

    public static final void t(zf1 zf1Var, ih1 ih1Var) {
        ei3 ei3Var = ih1Var.M.b.t;
        ei3Var.m0(uh3.c);
        x92.c0(ei3Var, 0, zf1Var);
    }

    public static cr0 u(ai0 ai0Var, pg1 pg1Var) {
        cr0 cr0Var = new cr0(x92.J(ai0Var, p31.o));
        cr0Var.l0(di0.o, cr0Var, pg1Var);
        return cr0Var;
    }

    public static void v(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kp.t(str);
    }

    public static final void w(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                aw6.a(th, th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ae1 x(android.content.Context r12) {
        /*
            android.content.pm.PackageManager r0 = r12.getPackageManager()
            java.lang.String r1 = "Package manager required to locate emoji font provider"
            v(r0, r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "androidx.content.action.LOAD_EMOJI_FONT"
            r1.<init>(r2)
            r2 = 0
            java.util.List r1 = r0.queryIntentContentProviders(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L35
            java.lang.Object r3 = r1.next()
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            android.content.pm.ProviderInfo r3 = r3.providerInfo
            if (r3 == 0) goto L19
            android.content.pm.ApplicationInfo r5 = r3.applicationInfo
            if (r5 == 0) goto L19
            int r5 = r5.flags
            r6 = 1
            r5 = r5 & r6
            if (r5 != r6) goto L19
            goto L36
        L35:
            r3 = r4
        L36:
            if (r3 != 0) goto L3a
        L38:
            r5 = r4
            goto L6f
        L3a:
            java.lang.String r6 = r3.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.lang.String r7 = r3.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r1 = 64
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r7, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            android.content.pm.Signature[] r0 = r0.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            int r3 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
        L4c:
            if (r2 >= r3) goto L5a
            r5 = r0[r2]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            byte[] r5 = r5.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r1.add(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            int r2 = r2 + 1
            goto L4c
        L5a:
            java.util.List r9 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            yd1 r5 = new yd1     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.lang.String r8 = "emojicompat-emoji-font"
            r10 = 0
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            goto L6f
        L68:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L38
        L6f:
            if (r5 != 0) goto L72
            goto L7c
        L72:
            ae1 r4 = new ae1
            zd1 r0 = new zd1
            r0.<init>(r12, r5)
            r4.<init>(r0)
        L7c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp0.x(android.content.Context):ae1");
    }

    public static final ai0 y(ih1 ih1Var) {
        return new a04(ih1Var.R);
    }

    public static final long z(tl3 tl3Var) {
        return b33.X(tl3Var.d.c.h() * tl3Var.n()) + (tl3Var.d.b.h() * tl3Var.n());
    }
}
