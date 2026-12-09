package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g13 extends f53 implements ss1, g01, wa4, nc3 {
    public eg3 C;
    public wu4 D;
    public t57 K;
    public View L;
    public tu0 M;
    public k44 N;
    public ov0 P;
    public b92 R;
    public i10 S;
    public float E = Float.NaN;
    public boolean F = true;
    public long G = 9205357640488583168L;
    public float H = Float.NaN;
    public float I = Float.NaN;
    public boolean J = true;
    public final tm3 O = new tm3(null, c53.y);
    public long Q = 9205357640488583168L;

    public g13(eg3 eg3Var, wu4 wu4Var, t57 t57Var) {
        this.C = eg3Var;
        this.D = wu4Var;
        this.K = t57Var;
    }

    @Override // defpackage.nc3
    public final void U() {
        d7.E(this, new f13(this, (byte) 0));
    }

    @Override // defpackage.f53
    public final void W0() {
        U();
        this.S = e44.g(0, 7, null);
        kp0.M(S0(), null, new m70(this, null, (byte) 5), 1);
    }

    @Override // defpackage.f53
    public final void X0() {
        k44 k44Var = this.N;
        if (k44Var != null) {
            ((Magnifier) k44Var.o).dismiss();
        }
        this.N = null;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        il2Var.a();
        i10 i10Var = this.S;
        if (i10Var != null) {
            i10Var.c(t45.a);
        }
    }

    public final long e1() {
        ov0 ov0Var = this.P;
        if (ov0Var == null) {
            ov0Var = mj4.b(new f13(this, (byte) 2));
            this.P = ov0Var;
        }
        return ((qc3) ov0Var.getValue()).a;
    }

    public final void f1() {
        k44 k44Var;
        k44 k44Var2 = this.N;
        if (k44Var2 != null) {
            ((Magnifier) k44Var2.o).dismiss();
        }
        View view = this.L;
        if (view == null) {
            view = b33.U(this);
        }
        this.L = view;
        tu0 tu0Var = this.M;
        if (tu0Var == null) {
            tu0Var = x92.X(this).M;
        }
        this.M = tu0Var;
        t57 t57Var = this.K;
        boolean z = this.F;
        long j = this.G;
        float f = this.H;
        float f2 = this.I;
        boolean z2 = this.J;
        float f3 = this.E;
        t57Var.getClass();
        if (z) {
            k44Var = new k44(new Magnifier(view));
        } else {
            long t0 = tu0Var.t0(j);
            float D = tu0Var.D(f);
            float D2 = tu0Var.D(f2);
            Magnifier.Builder builder = new Magnifier.Builder(view);
            if (t0 != 9205357640488583168L) {
                builder.setSize(b33.W(Float.intBitsToFloat((int) (t0 >> 32))), b33.W(Float.intBitsToFloat((int) (t0 & 4294967295L))));
            }
            if (!Float.isNaN(D)) {
                builder.setCornerRadius(D);
            }
            if (!Float.isNaN(D2)) {
                builder.setElevation(D2);
            }
            if (!Float.isNaN(f3)) {
                builder.setInitialZoom(f3);
            }
            builder.setClippingEnabled(z2);
            k44Var = new k44(builder.build());
        }
        this.N = k44Var;
        h1();
    }

    public final void g1() {
        tu0 tu0Var = this.M;
        if (tu0Var == null) {
            tu0Var = x92.X(this).M;
            this.M = tu0Var;
        }
        long j = ((qc3) this.C.k(tu0Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (e1() & 9223372034707292159L) == 9205357640488583168L) {
            this.Q = 9205357640488583168L;
            k44 k44Var = this.N;
            if (k44Var != null) {
                ((Magnifier) k44Var.o).dismiss();
                return;
            }
            return;
        }
        this.Q = qc3.f(e1(), j);
        if (this.N == null) {
            f1();
        }
        k44 k44Var2 = this.N;
        if (k44Var2 != null) {
            long j2 = this.Q;
            float f = this.E;
            Magnifier magnifier = (Magnifier) k44Var2.o;
            if (!Float.isNaN(f)) {
                magnifier.setZoom(f);
            }
            if ((9205357640488583168L & 9223372034707292159L) != 9205357640488583168L) {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (9205357640488583168L >> 32)), Float.intBitsToFloat((int) (4294967295L & 9205357640488583168L)));
            } else {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)));
            }
        }
        h1();
    }

    public final void h1() {
        tu0 tu0Var;
        k44 k44Var = this.N;
        if (k44Var == null || (tu0Var = this.M) == null) {
            return;
        }
        long n = k44Var.n();
        b92 b92Var = this.R;
        if (b92Var != null && n == b92Var.a) {
            return;
        }
        wu4 wu4Var = this.D;
        if (wu4Var != null) {
            wu4Var.k(new iy0(tu0Var.A(x92.j0(k44Var.n()))));
        }
        this.R = new b92(k44Var.n());
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        hb4Var.b(h13.a, new f13(this, (byte) 1));
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        this.O.setValue(cb3Var);
    }
}
