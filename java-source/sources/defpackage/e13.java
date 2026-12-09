package defpackage;

import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e13 extends m53 {
    public final eg3 a;
    public final wu4 b;
    public final t57 c;

    public e13(eg3 eg3Var, wu4 wu4Var, t57 t57Var) {
        this.a = eg3Var;
        this.b = wu4Var;
        this.c = t57Var;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new g13(this.a, this.b, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + yk2.c(ge.c(Float.NaN, ge.c(Float.NaN, yk2.b(yk2.c(ge.c(Float.NaN, this.a.hashCode() * 961, 31), 31, true), 31, 9205357640488583168L), 31), 31), 31, true)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        g13 g13Var = (g13) f53Var;
        float f = g13Var.E;
        long j = g13Var.G;
        float f2 = g13Var.H;
        boolean z = g13Var.F;
        float f3 = g13Var.I;
        boolean z2 = g13Var.J;
        t57 t57Var = g13Var.K;
        View view = g13Var.L;
        tu0 tu0Var = g13Var.M;
        g13Var.C = this.a;
        g13Var.E = Float.NaN;
        g13Var.F = true;
        g13Var.G = 9205357640488583168L;
        g13Var.H = Float.NaN;
        g13Var.I = Float.NaN;
        g13Var.J = true;
        g13Var.D = this.b;
        t57 t57Var2 = this.c;
        g13Var.K = t57Var2;
        View U = b33.U(g13Var);
        tu0 tu0Var2 = x92.X(g13Var).M;
        if (g13Var.N != null) {
            gb4 gb4Var = h13.a;
            if (!Float.isNaN(Float.NaN) || !Float.isNaN(f)) {
                int i = (Float.NaN > f ? 1 : (Float.NaN == f ? 0 : -1));
            }
            if (9205357640488583168L != j || !ey0.b(Float.NaN, f2) || !ey0.b(Float.NaN, f3) || true != z || true != z2 || !t57Var2.equals(t57Var) || !U.equals(view) || !x92.j(tu0Var2, tu0Var)) {
                g13Var.f1();
            }
        }
        g13Var.g1();
    }
}
