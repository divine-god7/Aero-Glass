package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class th0 extends c0 implements ph0 {
    public static final sh0 p = new sh0(za6.p, new j1(15));

    public th0() {
        super(za6.p);
    }

    public void F(rh0 rh0Var, Runnable runnable) {
        bq0.r.F(rh0Var, runnable);
    }

    public void G(rh0 rh0Var, Runnable runnable) {
        e44.S(this, rh0Var, runnable);
    }

    public boolean H(rh0 rh0Var) {
        return !(this instanceof m45);
    }

    public th0 I(int i) {
        e44.n(i);
        return new sr2(this, i);
    }

    @Override // defpackage.c0, defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        ph0 ph0Var;
        qh0Var.getClass();
        if (qh0Var instanceof sh0) {
            sh0 sh0Var = (sh0) qh0Var;
            qh0 qh0Var2 = this.o;
            if ((qh0Var2 == sh0Var || sh0Var.p == qh0Var2) && (ph0Var = (ph0) sh0Var.o.k(this)) != null) {
                return ph0Var;
            }
        } else if (za6.p == qh0Var) {
            return this;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + kp0.G(this);
    }

    @Override // defpackage.c0, defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        qh0Var.getClass();
        if (qh0Var instanceof sh0) {
            sh0 sh0Var = (sh0) qh0Var;
            qh0 qh0Var2 = this.o;
            if (qh0Var2 != sh0Var && sh0Var.p != qh0Var2) {
                return this;
            }
            if (((ph0) sh0Var.o.k(this)) == null) {
                return this;
            }
        } else if (za6.p != qh0Var) {
            return this;
        }
        return p31.o;
    }
}
