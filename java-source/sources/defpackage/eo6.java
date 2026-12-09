package defpackage;

import android.view.View;
import android.view.autofill.AutofillManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class eo6 {
    public static nd5 a(int i, int i2, int i3, int i4, boolean z, float f, int i5) {
        if (i <= 0) {
            i = Math.max(1, (int) Math.ceil((i2 / f) - 0.01f));
        }
        int y = b33.y(i, 1, i5);
        if (z) {
            return new nd5(y, b33.y(Math.max(1, (int) Math.ceil((i3 / f) - 0.01f)), 1, y), b33.y(i4 > 0 ? Math.max(1, (int) Math.floor((i4 / f) + 0.01f)) : i5, y, i5));
        }
        return new nd5(y, y, y);
    }

    public static void b(View view, AutofillManager autofillManager, int i, boolean z) {
        autofillManager.notifyViewVisibilityChanged(view, i, z);
    }

    public static od5 c(ld5 ld5Var, r40 r40Var, cu1 cu1Var) {
        ld5Var.getClass();
        r40Var.getClass();
        cu1Var.getClass();
        nd5 a = a(ld5Var.g, ld5Var.a, ld5Var.c, ld5Var.e, ld5Var.i, r40Var.a, cu1Var.a);
        nd5 a2 = a(ld5Var.h, ld5Var.b, ld5Var.d, ld5Var.f, ld5Var.j, r40Var.b, cu1Var.b);
        return new od5(new jk4(a.a, a2.a), new jk4(a.b, a2.b), new jk4(a.c, a2.c));
    }
}
