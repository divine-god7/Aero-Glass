package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillId;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n5 extends tv implements jc1 {
    public final f44 o;
    public final bb4 p;
    public final n6 q;
    public final xy3 r;
    public final String s;
    public final Rect t = new Rect();
    public final AutofillId u;
    public final t73 v;
    public boolean w;

    public n5(f44 f44Var, bb4 bb4Var, n6 n6Var, xy3 xy3Var, String str) {
        this.o = f44Var;
        this.p = bb4Var;
        this.q = n6Var;
        this.r = xy3Var;
        this.s = str;
        n6Var.setImportantForAutofill(1);
        AutofillId autofillId = n6Var.getAutofillId();
        if (autofillId == null) {
            throw ru3.d("Required value was null.");
        }
        this.u = autofillId;
        this.v = new t73();
    }

    @Override // defpackage.jc1
    public final void a(zc1 zc1Var, zc1 zc1Var2) {
        gl2 X;
        ta4 w;
        gl2 X2;
        ta4 w2;
        n6 n6Var = this.q;
        f44 f44Var = this.o;
        if (zc1Var != null && (X2 = x92.X(zc1Var)) != null && (w2 = X2.w()) != null && n63.I(w2)) {
            f44Var.t().notifyViewExited(n6Var, X2.p);
        }
        if (zc1Var2 == null || (X = x92.X(zc1Var2)) == null || (w = X.w()) == null || !n63.I(w)) {
            return;
        }
        int i = X.p;
        xy3 xy3Var = this.r;
        gl2 gl2Var = (gl2) xy3Var.a.b(i);
        if (gl2Var == null || gl2Var.u == -4) {
            return;
        }
        v73 v73Var = xy3Var.c;
        int d = xy3Var.d(gl2Var);
        long[] jArr = (long[]) v73Var.b;
        long j = jArr[d];
        long j2 = jArr[d + 1];
        f44Var.t().notifyViewEntered(n6Var, i, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }
}
