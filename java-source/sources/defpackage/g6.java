package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g6 extends f53 implements h00, wa4, jd2, xk2, l25 {
    public final e6 C = new e6(this, 0);
    public final /* synthetic */ n6 D;

    public g6(n6 n6Var) {
        this.D = n6Var;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        ar3 e = d33Var.e(j);
        return k33Var.Z(e.o, e.p, t31.o, this.C, new f6(e, (byte) 0));
    }

    @Override // defpackage.jd2
    public final boolean j0(KeyEvent keyEvent) {
        ac1 a;
        int[] iArr = hc1.a;
        long a2 = u17.a(keyEvent);
        int i = ed2.O;
        byte b = 5;
        if (ed2.a(a2, q17.j())) {
            a = ac1.a(2);
        } else if (ed2.a(a2, q17.i())) {
            a = ac1.a(1);
        } else if (ed2.a(a2, q17.o())) {
            a = ac1.a(u17.d(keyEvent) ? 2 : 1);
        } else {
            a = ed2.a(a2, q17.e()) ? ac1.a(4) : ed2.a(a2, q17.d()) ? ac1.a(3) : (ed2.a(a2, q17.f()) || ed2.a(a2, q17.m())) ? ac1.a(5) : (ed2.a(a2, q17.c()) || ed2.a(a2, q17.l())) ? ac1.a(6) : (ed2.a(a2, q17.b()) || ed2.a(a2, q17.g()) || ed2.a(a2, q17.k())) ? ac1.a(7) : (ed2.a(a2, q17.a()) || ed2.a(a2, q17.h())) ? ac1.a(8) : null;
        }
        if (a != null && t17.a(u17.b(keyEvent), 2)) {
            n6 n6Var = this.D;
            zc1 f = ((mc1) n6Var.getFocusOwner()).f();
            if (f != null && f.C && n6Var.w(a.d())) {
                n6Var.getPlayNavigationSoundEffect$ui().f(a, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                return true;
            }
            Boolean e = ((mc1) n6Var.getFocusOwner()).e(a.d(), n6Var.getEmbeddedViewFocusRect(), new w(a, b));
            if (e == null) {
                return true;
            }
            if (e.booleanValue()) {
                n6Var.getPlayNavigationSoundEffect$ui().f(a, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                return true;
            }
            if (dx6.a(a.d())) {
                Integer c = hc1.c(a.d());
                int intValue = c != null ? c.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = n6Var.getRootView();
                rootView.getClass();
                View findNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, n6Var.getView(), intValue);
                if (findNextFocus == null || findNextFocus.equals(n6Var)) {
                    return ((mc1) n6Var.getFocusOwner()).h(a.d());
                }
            }
        }
        return false;
    }

    @Override // defpackage.jd2
    public final boolean l(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.h00
    public final Object q0(cb3 cb3Var, v5 v5Var, pe0 pe0Var) {
        long U = cb3Var.U(0L);
        vy3 vy3Var = (vy3) v5Var.a();
        vy3 k = vy3Var != null ? vy3Var.k(U) : null;
        if (k != null) {
            this.D.requestRectangleOnScreen(new Rect((int) k.a, (int) k.b, (int) k.c, (int) k.d), false);
        }
        return t45.a;
    }

    @Override // defpackage.l25
    public final Object r() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
    }
}
