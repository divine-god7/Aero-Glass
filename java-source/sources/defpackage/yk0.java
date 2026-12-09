package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yk0 {
    public final n6 a;
    public final sk b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public bv4 j;
    public qv4 k;
    public kx3 l;
    public vy3 n;
    public vy3 o;
    public final Object c = new Object();
    public bg1 m = xk0.p;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = c33.a();
    public final Matrix r = new Matrix();

    public yk0(n6 n6Var, sk skVar) {
        this.a = n6Var;
        this.b = skVar;
    }

    public final void a() {
        sk skVar = this.b;
        yl2 yl2Var = (yl2) skVar.p;
        InputMethodManager inputMethodManager = (InputMethodManager) yl2Var.getValue();
        View view = (View) skVar.o;
        if (inputMethodManager.isActive(view)) {
            bg1 bg1Var = this.m;
            float[] fArr = this.q;
            bg1Var.k(new c33(fArr));
            this.a.s(fArr);
            Matrix matrix = this.r;
            w70.d0(matrix, fArr);
            bv4 bv4Var = this.j;
            bv4Var.getClass();
            kx3 kx3Var = this.l;
            kx3Var.getClass();
            qv4 qv4Var = this.k;
            qv4Var.getClass();
            vy3 vy3Var = this.n;
            vy3Var.getClass();
            vy3 vy3Var2 = this.o;
            vy3Var2.getClass();
            ((InputMethodManager) yl2Var.getValue()).updateCursorAnchorInfo(view, pt6.a(this.p, bv4Var, kx3Var, qv4Var, matrix, vy3Var, vy3Var2, this.f, this.g, this.h, this.i));
            this.e = false;
        }
    }
}
