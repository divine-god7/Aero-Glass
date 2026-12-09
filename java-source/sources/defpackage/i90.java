package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i90 implements rh0, Serializable {
    public final rh0 o;
    public final ph0 p;

    public i90(ph0 ph0Var, rh0 rh0Var) {
        rh0Var.getClass();
        this.o = rh0Var;
        this.p = ph0Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof i90) {
            i90 i90Var = (i90) obj;
            int i = 2;
            i90 i90Var2 = i90Var;
            int i2 = 2;
            while (true) {
                rh0 rh0Var = i90Var2.o;
                i90Var2 = rh0Var instanceof i90 ? (i90) rh0Var : null;
                if (i90Var2 == null) {
                    break;
                }
                i2++;
            }
            i90 i90Var3 = this;
            while (true) {
                rh0 rh0Var2 = i90Var3.o;
                i90Var3 = rh0Var2 instanceof i90 ? (i90) rh0Var2 : null;
                if (i90Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    ph0 ph0Var = this.p;
                    if (!x92.j(i90Var.q(ph0Var.getKey()), ph0Var)) {
                        z = false;
                        break;
                    }
                    rh0 rh0Var3 = this.o;
                    if (!(rh0Var3 instanceof i90)) {
                        rh0Var3.getClass();
                        ph0 ph0Var2 = (ph0) rh0Var3;
                        z = x92.j(i90Var.q(ph0Var2.getKey()), ph0Var2);
                        break;
                    }
                    this = (i90) rh0Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.p.hashCode() + this.o.hashCode();
    }

    @Override // defpackage.rh0
    public final rh0 l(rh0 rh0Var) {
        rh0Var.getClass();
        return rh0Var == p31.o ? this : (rh0) rh0Var.t(new eb0((byte) 6), this);
    }

    @Override // defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        qh0Var.getClass();
        while (true) {
            ph0 q = this.p.q(qh0Var);
            if (q != null) {
                return q;
            }
            rh0 rh0Var = this.o;
            if (!(rh0Var instanceof i90)) {
                return rh0Var.q(qh0Var);
            }
            this = (i90) rh0Var;
        }
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(this.o.t(pg1Var, obj), this.p);
    }

    public final String toString() {
        return "[" + ((String) t(new ce((byte) 7), "")) + ']';
    }

    @Override // defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        qh0Var.getClass();
        ph0 ph0Var = this.p;
        ph0 q = ph0Var.q(qh0Var);
        rh0 rh0Var = this.o;
        if (q != null) {
            return rh0Var;
        }
        rh0 x = rh0Var.x(qh0Var);
        return x == rh0Var ? this : x == p31.o ? ph0Var : new i90(ph0Var, x);
    }
}
