package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y14 {
    public static y14 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public sh e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final x14 h = new x14(6);

    public static synchronized y14 c() {
        y14 y14Var;
        synchronized (y14.class) {
            y14Var = g;
            if (y14Var == null) {
                y14Var = new y14();
                g = y14Var;
            }
        }
        return y14Var;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (y14.class) {
            x14 x14Var = h;
            x14Var.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) x14Var.c(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public static void i(Drawable drawable, ty4 ty4Var, int[] iArr) {
        int[] state = drawable.getState();
        int[] iArr2 = m01.a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = ty4Var.d;
        if (!z && !ty4Var.c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z ? ty4Var.a : null;
        PorterDuff.Mode mode = ty4Var.c ? ty4Var.b : f;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = f(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.a = weakHashMap;
        }
        qk4 qk4Var = (qk4) weakHashMap.get(context);
        if (qk4Var == null) {
            qk4Var = new qk4(0);
            this.a.put(context, qk4Var);
        }
        int i2 = qk4Var.q;
        if (i2 != 0 && i <= qk4Var.o[i2 - 1]) {
            qk4Var.b(i, colorStateList);
            return;
        }
        if (i2 >= qk4Var.o.length) {
            int i3 = (i2 + 1) * 4;
            int i4 = 4;
            while (true) {
                if (i4 >= 32) {
                    break;
                }
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
                i4++;
            }
            int i6 = i3 / 4;
            qk4Var.o = Arrays.copyOf(qk4Var.o, i6);
            qk4Var.p = Arrays.copyOf(qk4Var.p, i6);
        }
        qk4Var.o[i2] = i;
        qk4Var.p[i2] = colorStateList;
        qk4Var.q = i2 + 1;
    }

    public final Drawable b(Context context, int i) {
        LayerDrawable layerDrawable;
        Drawable newDrawable;
        TypedValue typedValue = this.c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.c = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            m03 m03Var = (m03) this.b.get(context);
            layerDrawable = null;
            if (m03Var != null) {
                WeakReference weakReference = (WeakReference) m03Var.a(j);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        newDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        m03Var.d(j);
                    }
                }
            }
            newDrawable = null;
        }
        if (newDrawable != null) {
            return newDrawable;
        }
        if (this.e != null) {
            if (i == 2131165200) {
                layerDrawable = new LayerDrawable(new Drawable[]{d(context, 2131165199), d(context, 2131165201)});
            } else if (i == 2131165235) {
                layerDrawable = sh.p(this, context, 2131099707);
            } else if (i == 2131165234) {
                layerDrawable = sh.p(this, context, 2131099708);
            } else if (i == 2131165236) {
                layerDrawable = sh.p(this, context, 2131099709);
            }
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 == null) {
                    return layerDrawable;
                }
                m03 m03Var2 = (m03) this.b.get(context);
                if (m03Var2 == null) {
                    m03Var2 = new m03();
                    this.b.put(context, m03Var2);
                }
                m03Var2.c(j, new WeakReference(constantState2));
                return layerDrawable;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i);
    }

    public final synchronized Drawable e(Context context, int i) {
        Drawable b;
        try {
            if (!this.d) {
                this.d = true;
                Drawable d = d(context, 2131165262);
                if (d == null || !"android.graphics.drawable.VectorDrawable".equals(d.getClass().getName())) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            b = b(context, i);
            if (b == null) {
                b = context.getDrawable(i);
            }
            if (b != null) {
                b = h(context, i, b);
            }
            if (b != null) {
                int[] iArr = m01.a;
                String name = b.getClass().getName();
                if (Build.VERSION.SDK_INT < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                    int[] state = b.getState();
                    if (state != null && state.length != 0) {
                        b.setState(m01.b);
                        b.setState(state);
                    }
                    b.setState(m01.a);
                    b.setState(state);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public final synchronized ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        qk4 qk4Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (qk4Var = (qk4) weakHashMap.get(context)) == null) ? null : (ColorStateList) or4.j(qk4Var, i);
        if (colorStateList == null) {
            sh shVar = this.e;
            if (shVar != null) {
                colorStateList2 = shVar.r(context, i);
            }
            if (colorStateList2 != null) {
                a(context, i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable h(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y14.h(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
