package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l20 extends f53 implements nc3, a20, g01 {
    public final m20 C;
    public boolean D;
    public bg1 E;

    public l20(m20 m20Var, bg1 bg1Var) {
        this.C = m20Var;
        this.E = bg1Var;
        m20Var.o = this;
    }

    @Override // defpackage.g01
    public final void G0() {
        e1();
    }

    @Override // defpackage.fr0
    public final void N0() {
        e1();
    }

    @Override // defpackage.nc3
    public final void U() {
        e1();
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        boolean z = this.D;
        m20 m20Var = this.C;
        if (!z) {
            m20Var.p = null;
            d7.E(this, new ic(this, m20Var, (byte) 4));
            if (m20Var.p == null) {
                throw ru3.d("DrawResult not defined, did you forget to call onDraw?");
            }
            this.D = true;
        }
        n13 n13Var = m20Var.p;
        n13Var.getClass();
        ((bg1) n13Var.o).k(il2Var);
    }

    @Override // defpackage.f53
    public final void Y0() {
        e1();
    }

    @Override // defpackage.fr0
    public final void a() {
        e1();
    }

    @Override // defpackage.a20
    public final tu0 b() {
        return x92.X(this).M;
    }

    @Override // defpackage.a20
    public final long d() {
        return x92.j0(x92.U(this, 4).q);
    }

    public final void e1() {
        this.D = false;
        this.C.p = null;
        o35.P(this);
    }

    @Override // defpackage.a20
    public final pk2 getLayoutDirection() {
        return x92.X(this).N;
    }

    @Override // defpackage.f53
    public final void X0() {
    }
}
