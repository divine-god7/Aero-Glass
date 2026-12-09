package defpackage;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gf5 extends tn4 {
    public final Window a;
    public final m04 b;

    public gf5(Window window, m04 m04Var) {
        this.a = window;
        this.b = m04Var;
    }

    @Override // defpackage.tn4
    public final void c(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    o(4);
                } else if (i2 == 2) {
                    o(2);
                } else if (i2 == 8) {
                    ((n13) this.b.p).j();
                }
            }
        }
    }

    @Override // defpackage.tn4
    public final boolean d() {
        return (this.a.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // defpackage.tn4
    public final void g(boolean z) {
        if (!z) {
            p(16);
            return;
        }
        Window window = this.a;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        o(16);
    }

    @Override // defpackage.tn4
    public final void h(boolean z) {
        if (!z) {
            p(8192);
            return;
        }
        Window window = this.a;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        o(8192);
    }

    @Override // defpackage.tn4
    public final void i() {
        this.a.getDecorView().setTag(356039078, 2);
        p(2048);
        o(4096);
    }

    @Override // defpackage.tn4
    public final void j(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    p(4);
                    this.a.clearFlags(1024);
                } else if (i2 == 2) {
                    p(2);
                } else if (i2 == 8) {
                    ((n13) this.b.p).o();
                }
            }
        }
    }

    public final void o(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void p(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
