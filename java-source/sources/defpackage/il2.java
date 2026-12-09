package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class il2 implements h01 {
    public final d40 o = new d40();
    public g01 p;

    @Override // defpackage.tu0
    public final long A(long j) {
        return this.o.A(j);
    }

    @Override // defpackage.h01
    public final void B(rx3 rx3Var, long j, long j2, ux5 ux5Var) {
        this.o.B(rx3Var, j, j2, ux5Var);
    }

    @Override // defpackage.tu0
    public final long B0(float f) {
        return this.o.B0(f);
    }

    @Override // defpackage.h01
    public final void C(long j, long j2, long j3, float f, int i, ia iaVar) {
        this.o.C(j, j2, j3, f, i, iaVar);
    }

    @Override // defpackage.h01
    public final void C0(long j, long j2, long j3, float f, ux5 ux5Var, int i) {
        this.o.C0(j, j2, j3, f, ux5Var, i);
    }

    @Override // defpackage.tu0
    public final float D(float f) {
        return this.o.b() * f;
    }

    @Override // defpackage.h01
    public final void D0(z8 z8Var, float f, d80 d80Var) {
        this.o.D0(z8Var, f, d80Var);
    }

    @Override // defpackage.h01
    public final void E0(w00 w00Var, long j, long j2, float f, int i, float f2) {
        this.o.E0(w00Var, j, j2, f, i, f2);
    }

    @Override // defpackage.h01
    public final void H(long j, long j2, long j3, long j4, ux5 ux5Var) {
        this.o.H(j, j2, j3, j4, ux5Var);
    }

    @Override // defpackage.h01
    public final void I0(bs2 bs2Var, long j, long j2, ux5 ux5Var) {
        this.o.I0(bs2Var, j, j2, ux5Var);
    }

    @Override // defpackage.h01
    public final sk L() {
        return this.o.p;
    }

    @Override // defpackage.tu0
    public final float L0(int i) {
        return this.o.L0(i);
    }

    @Override // defpackage.tu0
    public final float O0(float f) {
        return f / this.o.b();
    }

    @Override // defpackage.tu0
    public final int P(long j) {
        return this.o.P(j);
    }

    @Override // defpackage.h01
    public final void R(w00 w00Var, float f, long j, float f2) {
        this.o.R(w00Var, f, j, f2);
    }

    @Override // defpackage.tu0
    public final float T(long j) {
        return this.o.T(j);
    }

    public final void a() {
        d40 d40Var = this.o;
        sk skVar = d40Var.p;
        b40 i = d40Var.p.i();
        fr0 fr0Var = this.p;
        if (fr0Var == null) {
            throw ru3.d("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        f53 f53Var = (f53) fr0Var;
        f53 f53Var2 = f53Var.o.t;
        if (f53Var2 != null && (f53Var2.r & 4) != 0) {
            while (f53Var2 != null) {
                int i2 = f53Var2.q;
                if ((i2 & 2) != 0) {
                    break;
                } else if ((i2 & 4) != 0) {
                    break;
                } else {
                    f53Var2 = f53Var2.t;
                }
            }
        }
        f53Var2 = null;
        if (f53Var2 == null) {
            cb3 U = x92.U(fr0Var, 4);
            if (U.k1() == f53Var.o) {
                U = U.J;
                U.getClass();
            }
            U.A1(i, (tt1) skVar.p);
            return;
        }
        z83 z83Var = null;
        while (f53Var2 != null) {
            if (f53Var2 instanceof g01) {
                g01 g01Var = (g01) f53Var2;
                tt1 tt1Var = (tt1) skVar.p;
                cb3 U2 = x92.U(g01Var, 4);
                long j0 = x92.j0(U2.q);
                gl2 gl2Var = U2.I;
                gl2Var.getClass();
                ((n6) jl2.a(gl2Var)).getSharedDrawScope().c(i, j0, U2, g01Var, tt1Var);
            } else if ((f53Var2.q & 4) != 0 && (f53Var2 instanceof gr0)) {
                int i3 = 0;
                for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                    if ((f53Var3.q & 4) != 0) {
                        i3++;
                        if (i3 == 1) {
                            f53Var2 = f53Var3;
                        } else {
                            if (z83Var == null) {
                                z83Var = new z83(new f53[16]);
                            }
                            if (f53Var2 != null) {
                                z83Var.b(f53Var2);
                                f53Var2 = null;
                            }
                            z83Var.b(f53Var3);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            f53Var2 = x92.O(z83Var);
        }
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o.b();
    }

    @Override // defpackage.h01
    public final void b0(w00 w00Var, long j, long j2, float f, ux5 ux5Var, int i) {
        this.o.b0(w00Var, j, j2, f, ux5Var, i);
    }

    public final void c(b40 b40Var, long j, cb3 cb3Var, g01 g01Var, tt1 tt1Var) {
        g01 g01Var2 = this.p;
        this.p = g01Var;
        pk2 pk2Var = cb3Var.I.N;
        sk skVar = this.o.p;
        tu0 k = skVar.k();
        pk2 p = skVar.p();
        b40 i = skVar.i();
        long t = skVar.t();
        tt1 tt1Var2 = (tt1) skVar.p;
        skVar.B(cb3Var);
        skVar.C(pk2Var);
        skVar.A(b40Var);
        skVar.D(j);
        skVar.p = tt1Var;
        b40Var.o();
        try {
            g01Var.Y(this);
            b40Var.l();
            skVar.B(k);
            skVar.C(p);
            skVar.A(i);
            skVar.D(t);
            skVar.p = tt1Var2;
            this.p = g01Var2;
        } catch (Throwable th) {
            b40Var.l();
            skVar.B(k);
            skVar.C(p);
            skVar.A(i);
            skVar.D(t);
            skVar.p = tt1Var2;
            throw th;
        }
    }

    @Override // defpackage.h01
    public final void c0(w00 w00Var, long j, long j2, long j3, float f, ux5 ux5Var) {
        this.o.c0(w00Var, j, j2, j3, f, ux5Var);
    }

    @Override // defpackage.h01
    public final long d() {
        return this.o.d();
    }

    @Override // defpackage.tu0
    public final int d0(float f) {
        return this.o.d0(f);
    }

    @Override // defpackage.h01
    public final void f(z8 z8Var, long j, long j2, long j3, long j4, float f, d80 d80Var, int i) {
        this.o.f(z8Var, j, j2, j3, j4, f, d80Var, i);
    }

    @Override // defpackage.h01
    public final void f0(ha haVar, w00 w00Var, float f, ux5 ux5Var, int i) {
        this.o.f0(haVar, w00Var, f, ux5Var, i);
    }

    @Override // defpackage.h01
    public final pk2 getLayoutDirection() {
        return this.o.o.b;
    }

    @Override // defpackage.h01
    public final void h0(ha haVar, long j, float f, ux5 ux5Var) {
        this.o.h0(haVar, j, f, ux5Var);
    }

    @Override // defpackage.h01
    public final void k0(long j, float f, long j2, float f2, ux5 ux5Var) {
        this.o.k0(j, f, j2, f2, ux5Var);
    }

    @Override // defpackage.h01
    public final void m(long j, long j2, long j3, float f, ux5 ux5Var) {
        this.o.m(j, j2, j3, f, ux5Var);
    }

    @Override // defpackage.h01
    public final void m0(long j, float f, float f2, boolean z, long j2, long j3, ux5 ux5Var) {
        this.o.m0(j, f, f2, z, j2, j3, ux5Var);
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.o.n();
    }

    @Override // defpackage.h01
    public final long o0() {
        return this.o.o0();
    }

    @Override // defpackage.tu0
    public final long t0(long j) {
        return this.o.t0(j);
    }

    @Override // defpackage.tu0
    public final float v0(long j) {
        return this.o.v0(j);
    }

    @Override // defpackage.tu0
    public final long z(float f) {
        return this.o.z(f);
    }
}
