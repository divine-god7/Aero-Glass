package defpackage;

import android.graphics.Rect;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class te5 {
    public final ff5 a;
    public v72[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public te5(ff5 ff5Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = ff5Var;
        c(ff5Var);
    }

    public final void a() {
        v72[] v72VarArr = this.b;
        if (v72VarArr != null) {
            v72 v72Var = v72VarArr[0];
            v72 v72Var2 = v72VarArr[1];
            ff5 ff5Var = this.a;
            if (v72Var2 == null) {
                v72Var2 = ff5Var.a.i(2);
            }
            if (v72Var == null) {
                v72Var = ff5Var.a.i(1);
            }
            i(v72.a(v72Var, v72Var2));
            v72 v72Var3 = this.b[jm4.a(16)];
            if (v72Var3 != null) {
                h(v72Var3);
            }
            v72 v72Var4 = this.b[jm4.a(32)];
            if (v72Var4 != null) {
                f(v72Var4);
            }
            v72 v72Var5 = this.b[jm4.a(64)];
            if (v72Var5 != null) {
                j(v72Var5);
            }
        }
    }

    public abstract ff5 b();

    public void c(ff5 ff5Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> f = ff5Var.a.f(i);
            int a = jm4.a(i);
            this.c[a] = (Rect[]) f.toArray(new Rect[f.size()]);
            if (i != 8) {
                List<Rect> g = ff5Var.a.g(i);
                this.d[a] = (Rect[]) g.toArray(new Rect[g.size()]);
            }
        }
    }

    public void d(int i, v72 v72Var) {
        if (this.b == null) {
            this.b = new v72[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[jm4.a(i2)] = v72Var;
            }
        }
    }

    public void e(int i, v72 v72Var) {
        if (i != 8) {
            return;
        }
        kp.q("Ignoring visibility inset not available for IME");
    }

    public abstract void f(v72 v72Var);

    public abstract void g(v72 v72Var);

    public abstract void h(v72 v72Var);

    public abstract void i(v72 v72Var);

    public abstract void j(v72 v72Var);

    public te5() {
        this(new ff5((ff5) null));
    }
}
