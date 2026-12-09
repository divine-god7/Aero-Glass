package defpackage;

import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class jf5 extends tn4 {
    public final WindowInsetsController a;
    public final m04 b;
    public final Window c;

    public jf5(Window window, m04 m04Var) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.a = insetsController;
        this.b = m04Var;
        this.c = window;
    }

    @Override // defpackage.tn4
    public final void a(CancellationSignal cancellationSignal, k44 k44Var) {
        this.a.controlWindowInsetsAnimation(8, -1L, null, cancellationSignal, new if5(k44Var));
    }

    @Override // defpackage.tn4
    public final void c(int i) {
        if ((i & 8) != 0) {
            ((n13) this.b.p).j();
        }
        this.a.hide(i & (-9));
    }

    @Override // defpackage.tn4
    public boolean d() {
        int systemBarsAppearance;
        Window window = this.c;
        if (window != null) {
            return (window.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }
        this.a.setSystemBarsAppearance(0, 0);
        systemBarsAppearance = this.a.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }

    @Override // defpackage.tn4
    public void g(boolean z) {
        Window window = this.c;
        if (window != null) {
            if (!z) {
                o(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.a;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.tn4
    public void h(boolean z) {
        Window window = this.c;
        if (window != null) {
            if (!z) {
                o(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.a;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.tn4
    public void i() {
        Window window = this.c;
        if (window == null) {
            this.a.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        o(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    @Override // defpackage.tn4
    public final void j(int i) {
        if ((i & 8) != 0) {
            ((n13) this.b.p).o();
        }
        this.a.show(i & (-9));
    }

    public final void o(int i) {
        View decorView = this.c.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
