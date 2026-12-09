package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class wn4 {
    public static final void a(long j) {
        mw4[] mw4VarArr = lw4.b;
        if ((j & 1095216660480L) == 0) {
            j72.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void b(long j, long j2) {
        mw4[] mw4VarArr = lw4.b;
        if ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) {
            j72.a("Cannot perform operation for Unspecified type.");
        }
        if (mw4.a(lw4.b(j), lw4.b(j2))) {
            return;
        }
        j72.a("Cannot perform operation for " + mw4.b(lw4.b(j)) + " and " + mw4.b(lw4.b(j2)));
    }

    public static lf5 c(ih1 ih1Var) {
        View view = (View) ih1Var.j(e7.f);
        lf5 d = d(view);
        boolean h = ih1Var.h(d) | ih1Var.h(view);
        Object P = ih1Var.P();
        if (h || P == yb0.a) {
            P = new v4(d, view, (byte) 17);
            ih1Var.m0(P);
        }
        kp0.i(d, (bg1) P, ih1Var);
        return d;
    }

    public static lf5 d(View view) {
        lf5 lf5Var;
        WeakHashMap weakHashMap = lf5.w;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new lf5(view);
                    weakHashMap.put(view, obj);
                }
                lf5Var = (lf5) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lf5Var;
    }

    public static final long e(double d) {
        return j((float) d, 4294967296L);
    }

    public static final long f(int i) {
        return j(i, 4294967296L);
    }

    public static final nk0 g(i85 i85Var) {
        return i85Var instanceof yu1 ? ((yu1) i85Var).f() : mk0.b;
    }

    public static final f85 h(i85 i85Var) {
        return i85Var instanceof yu1 ? ((yu1) i85Var).e() : zq0.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.ff5 i(android.view.View r3, defpackage.ic r4, defpackage.ff5 r5) {
        /*
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            android.view.WindowInsets r0 = r5.b()
            r1 = 0
            if (r0 == 0) goto L14
            android.view.DisplayCutout r0 = r0.getDisplayCutout()
            goto L15
        L14:
            r0 = r1
        L15:
            int r2 = r3.widthPixels
            float r3 = r3.density
            java.lang.Object r4 = r4.a()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L37
            if (r0 == 0) goto L2b
            vy3 r1 = defpackage.nb2.f(r0, r2)
        L2b:
            if (r1 != 0) goto L37
            float r4 = defpackage.eb2.a
            r4 = 1113063424(0x42580000, float:54.0)
            float r4 = r4 * r3
            int r3 = defpackage.b33.W(r4)
            goto L38
        L37:
            r3 = 0
        L38:
            cf5 r4 = r5.a
            r0 = 1
            v72 r4 = r4.j(r0)
            r4.getClass()
            int r1 = r4.a
            int r2 = r4.b
            int r3 = java.lang.Math.max(r2, r3)
            int r2 = r4.c
            int r4 = r4.d
            v72 r3 = defpackage.v72.b(r1, r3, r2, r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 36
            if (r4 < r1) goto L5e
            se5 r4 = new se5
            r4.<init>(r5)
            goto L8b
        L5e:
            r1 = 35
            if (r4 < r1) goto L68
            re5 r4 = new re5
            r4.<init>(r5)
            goto L8b
        L68:
            r1 = 34
            if (r4 < r1) goto L72
            qe5 r4 = new qe5
            r4.<init>(r5)
            goto L8b
        L72:
            r1 = 31
            if (r4 < r1) goto L7c
            pe5 r4 = new pe5
            r4.<init>(r5)
            goto L8b
        L7c:
            r1 = 30
            if (r4 < r1) goto L86
            oe5 r4 = new oe5
            r4.<init>(r5)
            goto L8b
        L86:
            ne5 r4 = new ne5
            r4.<init>(r5)
        L8b:
            r4.d(r0, r3)
            r4.e(r0, r3)
            ff5 r3 = r4.b()
            r3.getClass()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn4.i(android.view.View, ic, ff5):ff5");
    }

    public static final long j(float f, long j) {
        long floatToRawIntBits = j | (Float.floatToRawIntBits(f) & 4294967295L);
        mw4[] mw4VarArr = lw4.b;
        return floatToRawIntBits;
    }

    public static final Object k(d74 d74Var, boolean z, Object obj, pg1 pg1Var) {
        Object t90Var;
        Object Y;
        try {
            if (pg1Var instanceof ax) {
                o35.l(2, pg1Var);
                t90Var = pg1Var.f(obj, d74Var);
            } else {
                t90Var = n63.T(pg1Var, obj, d74Var);
            }
        } catch (pw0 e) {
            Throwable th = e.o;
            d74Var.X(new t90(th, false));
            throw th;
        } catch (Throwable th2) {
            t90Var = new t90(th2, false);
        }
        bi0 bi0Var = bi0.o;
        if (t90Var == bi0Var || (Y = d74Var.Y(t90Var)) == d7.d) {
            return bi0Var;
        }
        d74Var.m0();
        if (!(Y instanceof t90)) {
            return d7.N(Y);
        }
        if (!z) {
            Throwable th3 = ((t90) Y).a;
            if ((th3 instanceof py4) && ((py4) th3).o == d74Var) {
                if (t90Var instanceof t90) {
                    throw ((t90) t90Var).a;
                }
                return t90Var;
            }
        }
        throw ((t90) Y).a;
    }

    public static g65 l(int i, String str) {
        return new g65(new e82(0, 0, 0, 0), str);
    }

    public static void m(int i, int i2) {
        String c;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                c = as6.c("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    kp.q(ru3.j(i2, "negative size: "));
                    return;
                }
                c = as6.c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(c);
        }
    }

    public static void n(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? o(i, i3, "start index") : (i2 < 0 || i2 > i3) ? o(i2, i3, "end index") : as6.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static String o(int i, int i2, String str) {
        if (i < 0) {
            return as6.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return as6.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        kp.q(ru3.j(i2, "negative size: "));
        return null;
    }
}
