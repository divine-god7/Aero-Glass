package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class gr0 extends f53 {
    public final int C = db3.e(this);
    public f53 D;

    @Override // defpackage.f53
    public final void U0() {
        super.U0();
        for (f53 f53Var = this.D; f53Var != null; f53Var = f53Var.t) {
            f53Var.d1(this.v);
            if (!f53Var.B) {
                f53Var.U0();
            }
        }
    }

    @Override // defpackage.f53
    public final void V0() {
        for (f53 f53Var = this.D; f53Var != null; f53Var = f53Var.t) {
            f53Var.V0();
        }
        super.V0();
    }

    @Override // defpackage.f53
    public final void Z0() {
        super.Z0();
        for (f53 f53Var = this.D; f53Var != null; f53Var = f53Var.t) {
            f53Var.Z0();
        }
    }

    @Override // defpackage.f53
    public final void a1() {
        for (f53 f53Var = this.D; f53Var != null; f53Var = f53Var.t) {
            f53Var.a1();
        }
        super.a1();
    }

    @Override // defpackage.f53
    public final void b1() {
        super.b1();
        for (f53 f53Var = this.D; f53Var != null; f53Var = f53Var.t) {
            f53Var.b1();
        }
    }

    @Override // defpackage.f53
    public final void c1(f53 f53Var) {
        this.o = f53Var;
        for (f53 f53Var2 = this.D; f53Var2 != null; f53Var2 = f53Var2.t) {
            f53Var2.c1(f53Var);
        }
    }

    @Override // defpackage.f53
    public final void d1(cb3 cb3Var) {
        this.v = cb3Var;
        for (f53 f53Var = this.D; f53Var != null; f53Var = f53Var.t) {
            f53Var.d1(cb3Var);
        }
    }

    public final fr0 e1(fr0 fr0Var) {
        f53 f53Var = ((f53) fr0Var).o;
        if (f53Var != fr0Var) {
            f53 f53Var2 = fr0Var instanceof f53 ? (f53) fr0Var : null;
            f53 f53Var3 = f53Var2 != null ? f53Var2.s : null;
            if (f53Var != this.o || !x92.j(f53Var3, this)) {
                kp.w("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (f53Var.B) {
                h72.b("Cannot delegate to an already attached node");
            }
            f53Var.c1(this.o);
            int i = this.q;
            int f = db3.f(f53Var);
            f53Var.q = f;
            int i2 = this.q;
            int i3 = f & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof xk2)) {
                h72.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + f53Var);
            }
            f53Var.t = this.D;
            this.D = f53Var;
            f53Var.s = this;
            g1(f | this.q, false);
            if (this.B) {
                if (i3 == 0 || (i & 2) != 0) {
                    d1(this.v);
                } else {
                    wa3 wa3Var = x92.X(this).T;
                    this.o.d1(null);
                    wa3Var.g();
                }
                f53Var.U0();
                f53Var.a1();
                if (!f53Var.B) {
                    h72.b("autoInvalidateInsertedNode called on unattached node");
                }
                db3.a(f53Var, -1, 1);
            }
        }
        return fr0Var;
    }

    public final void f1(fr0 fr0Var) {
        f53 f53Var = null;
        for (f53 f53Var2 = this.D; f53Var2 != null; f53Var2 = f53Var2.t) {
            if (f53Var2 == fr0Var) {
                boolean z = f53Var2.B;
                if (z) {
                    d83 d83Var = db3.a;
                    if (!z) {
                        h72.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    db3.a(f53Var2, -1, 2);
                    f53Var2.b1();
                    f53Var2.V0();
                }
                f53Var2.c1(f53Var2);
                f53Var2.r = 0;
                f53 f53Var3 = f53Var2.t;
                if (f53Var == null) {
                    this.D = f53Var3;
                } else {
                    f53Var.t = f53Var3;
                }
                f53Var2.t = null;
                f53Var2.s = null;
                int i = this.q;
                int f = db3.f(this);
                g1(f, true);
                if (this.B && (i & 2) != 0 && (f & 2) == 0) {
                    wa3 wa3Var = x92.X(this).T;
                    this.o.d1(null);
                    wa3Var.g();
                    return;
                }
                return;
            }
            f53Var = f53Var2;
        }
        kp.l(fr0Var, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void g1(int i, boolean z) {
        f53 f53Var;
        int i2 = this.q;
        this.q = i;
        if (i2 != i) {
            f53 f53Var2 = this.o;
            if (f53Var2 == this) {
                this.r = i;
            }
            boolean z2 = this.B;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.q;
                    r2.q = i;
                    if (r2 == f53Var2) {
                        break;
                    } else {
                        r2 = r2.s;
                    }
                }
                if (z && r2 == f53Var2) {
                    i = db3.f(f53Var2);
                    f53Var2.q = i;
                }
                int i3 = i | ((r2 == 0 || (f53Var = r2.t) == null) ? 0 : f53Var.r);
                for (f53 f53Var3 = r2; f53Var3 != null; f53Var3 = f53Var3.s) {
                    i3 |= f53Var3.q;
                    f53Var3.r = i3;
                }
            }
        }
    }
}
