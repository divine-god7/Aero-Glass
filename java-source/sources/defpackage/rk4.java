package defpackage;

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class rk4 {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final mp0 a(ih1 ih1Var) {
        tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
        boolean c = ih1Var.c(tu0Var.b());
        Object P = ih1Var.P();
        if (c || P == yb0.a) {
            P = new mp0(new n13(tu0Var));
            ih1Var.m0(P);
        }
        return (mp0) P;
    }
}
