package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ai {
    public final qh a;
    public ty4 b;
    public ty4 c;
    public ty4 d;
    public ty4 e;
    public ty4 f;
    public ty4 g;
    public ty4 h;
    public final ei i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public ai(qh qhVar) {
        this.a = qhVar;
        this.i = new ei(qhVar);
    }

    public static ty4 c(Context context, th thVar, int i) {
        ColorStateList g;
        synchronized (thVar) {
            g = thVar.a.g(context, i);
        }
        if (g == null) {
            return null;
        }
        ty4 ty4Var = new ty4();
        ty4Var.d = true;
        ty4Var.a = g;
        return ty4Var;
    }

    public final void a(Drawable drawable, ty4 ty4Var) {
        if (drawable == null || ty4Var == null) {
            return;
        }
        int[] drawableState = this.a.getDrawableState();
        PorterDuff.Mode mode = th.b;
        y14.i(drawable, ty4Var, drawableState);
    }

    public final void b() {
        ty4 ty4Var = this.b;
        qh qhVar = this.a;
        if (ty4Var != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = qhVar.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] a = wh.a(qhVar);
        a(a[0], this.f);
        a(a[2], this.g);
    }

    public final void d(Context context, ki0 ki0Var) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) ki0Var.q;
        this.j = typedArray.getInt(2, i);
        int i2 = typedArray.getInt(11, -1);
        this.k = i2;
        if (i2 != -1) {
            this.j &= 2;
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i3 = typedArray.getInt(1, 1);
                if (i3 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i3 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i4 = typedArray.hasValue(12) ? 12 : 10;
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface o = ki0Var.o(i4, this.j, new uh(this, i5, i6, new WeakReference(this.a)));
                if (o != null) {
                    if (this.k != -1) {
                        this.l = zh.a(Typeface.create(o, 0), this.k, (this.j & 2) != 0);
                    } else {
                        this.l = o;
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i4)) == null) {
            return;
        }
        if (this.k != -1) {
            this.l = zh.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        } else {
            this.l = Typeface.create(string, this.j);
        }
    }
}
