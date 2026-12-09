package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ue5 extends cf5 {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public v72[] d;
    public v72 e;
    public ff5 f;
    public v72 g;
    public int h;
    public zw0 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public ue5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private zw0 C(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return zw0.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        o44 a = cu6.a(display, 0);
        o44 a2 = cu6.a(display, 1);
        o44 a3 = cu6.a(display, 2);
        o44 a4 = cu6.a(display, 3);
        return zw0.a(point.x, point.y, false, a != null ? a.a() : 0, a2 != null ? a2.a() : 0, a3 != null ? a3.a() : 0, a4 != null ? a4.a() : 0);
    }

    private static List<Rect> D(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[jm4.a(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] E(v72 v72Var) {
        ArrayList arrayList = new ArrayList();
        int i = v72Var.a;
        int i2 = v72Var.d;
        int i3 = v72Var.c;
        int i4 = v72Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, v72Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private v72 F(int i, boolean z) {
        v72 v72Var = v72.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                v72Var = v72.a(v72Var, G(i2, z));
            }
        }
        return v72Var;
    }

    private v72 H() {
        ff5 ff5Var = this.f;
        return ff5Var != null ? ff5Var.a.l() : v72.e;
    }

    private v72 I(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!n) {
            K();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) q.get(r.get(invoke));
                if (rect != null) {
                    return v72.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void K() {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        n = true;
    }

    public static boolean L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.cf5
    public void A(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.cf5
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public v72 G(int i, boolean z) {
        v72 l;
        int i2;
        v72 v72Var = v72.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    v72[] v72VarArr = this.d;
                    l = v72VarArr != null ? v72VarArr[jm4.a(8)] : null;
                    if (l != null) {
                        return l;
                    }
                    v72 n2 = n();
                    v72 H = H();
                    int i3 = n2.d;
                    if (i3 > H.d) {
                        return v72.b(0, 0, 0, i3);
                    }
                    v72 v72Var2 = this.g;
                    if (v72Var2 != null && !v72Var2.equals(v72Var) && (i2 = this.g.d) > H.d) {
                        return v72.b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        ff5 ff5Var = this.f;
                        xw0 h = ff5Var != null ? ff5Var.a.h() : h();
                        if (h != null) {
                            DisplayCutout displayCutout = h.a;
                            return v72.b(eu6.c(displayCutout), eu6.e(displayCutout), eu6.d(displayCutout), eu6.b(displayCutout));
                        }
                    }
                }
            } else {
                if (z) {
                    v72 H2 = H();
                    v72 l2 = l();
                    return v72.b(Math.max(H2.a, l2.a), 0, Math.max(H2.c, l2.c), Math.max(H2.d, l2.d));
                }
                if ((this.h & 2) == 0) {
                    v72 n3 = n();
                    ff5 ff5Var2 = this.f;
                    l = ff5Var2 != null ? ff5Var2.a.l() : null;
                    int i4 = n3.d;
                    if (l != null) {
                        i4 = Math.min(i4, l.d);
                    }
                    return v72.b(n3.a, 0, n3.c, i4);
                }
            }
        } else {
            if (z) {
                return v72.b(0, Math.max(H().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return v72.b(0, n().b, 0, 0);
            }
        }
        return v72Var;
    }

    public boolean J(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !G(i, false).equals(v72.e);
    }

    @Override // defpackage.cf5
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        v72 I = I(view);
        if (I == null) {
            I = v72.e;
        }
        x(I);
    }

    @Override // defpackage.cf5
    public void e(ff5 ff5Var) {
        ff5Var.a.y(this.f);
        v72 v72Var = this.g;
        cf5 cf5Var = ff5Var.a;
        cf5Var.x(v72Var);
        cf5Var.z(this.h);
        cf5Var.v(this.i);
        cf5Var.A(this.l);
        cf5Var.B(this.m);
    }

    @Override // defpackage.cf5
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ue5 ue5Var = (ue5) obj;
        return Objects.equals(this.g, ue5Var.g) && L(this.h, ue5Var.h);
    }

    @Override // defpackage.cf5
    public List<Rect> f(int i) {
        return D(this.l, i);
    }

    @Override // defpackage.cf5
    public List<Rect> g(int i) {
        return D(this.m, i);
    }

    @Override // defpackage.cf5
    public v72 i(int i) {
        return F(i, false);
    }

    @Override // defpackage.cf5
    public v72 j(int i) {
        return F(i, true);
    }

    @Override // defpackage.cf5
    public final v72 n() {
        v72 v72Var = this.e;
        if (v72Var != null) {
            return v72Var;
        }
        WindowInsets windowInsets = this.c;
        v72 b = v72.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // defpackage.cf5
    public void p(View view) {
        this.i = C(view);
    }

    @Override // defpackage.cf5
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int a = jm4.a(i);
            this.l[a] = E(i(i));
            if (i != 8) {
                this.m[a] = E(j(i));
            }
        }
    }

    @Override // defpackage.cf5
    public ff5 r(int i, int i2, int i3, int i4) {
        ff5 c = ff5.c(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        te5 se5Var = i5 >= 36 ? new se5(c) : i5 >= 35 ? new re5(c) : i5 >= 34 ? new qe5(c) : i5 >= 31 ? new pe5(c) : i5 >= 30 ? new oe5(c) : new ne5(c);
        se5Var.i(ff5.a(n(), i, i2, i3, i4));
        se5Var.g(ff5.a(l(), i, i2, i3, i4));
        return se5Var.b();
    }

    @Override // defpackage.cf5
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.cf5
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !J(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.cf5
    public void v(zw0 zw0Var) {
        this.i = zw0Var;
    }

    @Override // defpackage.cf5
    public void w(v72[] v72VarArr) {
        this.d = v72VarArr;
    }

    @Override // defpackage.cf5
    public void x(v72 v72Var) {
        this.g = v72Var;
    }

    @Override // defpackage.cf5
    public void y(ff5 ff5Var) {
        this.f = ff5Var;
    }

    @Override // defpackage.cf5
    public void z(int i) {
        this.h = i;
    }

    public ue5(ff5 ff5Var, ue5 ue5Var) {
        this(ff5Var, new WindowInsets(ue5Var.c));
    }
}
