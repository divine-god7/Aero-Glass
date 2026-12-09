package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ly extends f53 implements xk2, wa4 {
    public bg1 C;

    public ly(bg1 bg1Var) {
        this.C = bg1Var;
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        ar3 e = d33Var.e(j);
        return k33Var.z0(e.o, e.p, t31.o, new v4(e, this, (byte) 2));
    }

    @Override // defpackage.wa4
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.C + ")";
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        pf4 pf4Var;
        boolean z;
        cb3 U = x92.U(this, 2);
        if (U.b0) {
            pf4Var = U.X;
            z = U.a0;
        } else {
            t24 t24Var = n63.c;
            if (t24Var == null) {
                n63.c = new t24();
            } else {
                t24Var.a();
            }
            t24 t24Var2 = n63.c;
            t24Var2.getClass();
            t24Var2.H = U.I.M;
            t24Var2.F = x92.j0(U.q);
            xi4 x = x92.x();
            bg1 e = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            try {
                this.C.k(t24Var2);
                x92.Z(x, I, e);
                pf4Var = t24Var2.C;
                z = t24Var2.D;
            } catch (Throwable th) {
                x92.Z(x, I, e);
                throw th;
            }
        }
        if (z) {
            eb4.l(hb4Var, pf4Var);
        }
    }
}
