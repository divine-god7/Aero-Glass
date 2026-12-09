package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tb0 extends a0 {
    public final tm3 x;
    public boolean y;

    public tb0(Context context) {
        super(context);
        this.x = ux5.x(null);
    }

    @Override // defpackage.a0
    public final void a(int i, ih1 ih1Var) {
        ih1Var.e0(420213850);
        int i2 = (ih1Var.h(this) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            pg1 pg1Var = (pg1) this.x.getValue();
            if (pg1Var == null) {
                ih1Var.d0(-1238823553);
            } else {
                ih1Var.d0(98585282);
                pg1Var.f(ih1Var, 0);
            }
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new y(this, i, (byte) 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return tb0.class.getName();
    }

    @Override // defpackage.a0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.y;
    }

    public final void setContent(pg1 pg1Var) {
        wb0 wb0Var;
        this.y = true;
        this.x.setValue(pg1Var);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            if (this.r != null || isAttachedToWindow() || ((wb0Var = this.s) != null && wb0Var.a.isAttachedToWindow())) {
                e();
            } else {
                kp.w("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
            }
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
