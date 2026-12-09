package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rh {
    public final qh a;
    public final th b;
    public int c = -1;
    public ty4 d;
    public ty4 e;
    public ty4 f;

    public rh(qh qhVar) {
        th thVar;
        this.a = qhVar;
        PorterDuff.Mode mode = th.b;
        synchronized (th.class) {
            try {
                if (th.c == null) {
                    th.b();
                }
                thVar = th.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = thVar;
    }

    public final void a() {
        qh qhVar = this.a;
        Drawable background = qhVar.getBackground();
        if (background != null) {
            if (this.d != null) {
                ty4 ty4Var = this.f;
                if (ty4Var == null) {
                    ty4Var = new ty4();
                    this.f = ty4Var;
                }
                ty4Var.a = null;
                ty4Var.d = false;
                ty4Var.b = null;
                ty4Var.c = false;
                int i = v75.a;
                ColorStateList backgroundTintList = qhVar.getBackgroundTintList();
                if (backgroundTintList != null) {
                    ty4Var.d = true;
                    ty4Var.a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = qhVar.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    ty4Var.c = true;
                    ty4Var.b = backgroundTintMode;
                }
                if (ty4Var.d || ty4Var.c) {
                    int[] drawableState = qhVar.getDrawableState();
                    PorterDuff.Mode mode = th.b;
                    y14.i(background, ty4Var, drawableState);
                    return;
                }
            }
            ty4 ty4Var2 = this.e;
            if (ty4Var2 != null) {
                int[] drawableState2 = qhVar.getDrawableState();
                PorterDuff.Mode mode2 = th.b;
                y14.i(background, ty4Var2, drawableState2);
            } else {
                ty4 ty4Var3 = this.d;
                if (ty4Var3 != null) {
                    int[] drawableState3 = qhVar.getDrawableState();
                    PorterDuff.Mode mode3 = th.b;
                    y14.i(background, ty4Var3, drawableState3);
                }
            }
        }
    }

    public final void b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            ty4 ty4Var = this.d;
            if (ty4Var == null) {
                ty4Var = new ty4();
                this.d = ty4Var;
            }
            ty4Var.a = colorStateList;
            ty4Var.d = true;
        } else {
            this.d = null;
        }
        a();
    }
}
