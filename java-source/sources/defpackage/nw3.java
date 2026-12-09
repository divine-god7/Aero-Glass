package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class nw3 extends j30 implements ad2 {
    public final boolean u;

    public nw3(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.u = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nw3) {
            nw3 nw3Var = (nw3) obj;
            return g().equals(nw3Var.g()) && this.r.equals(nw3Var.r) && this.s.equals(nw3Var.s) && x92.j(this.p, nw3Var.p);
        }
        if (obj instanceof ad2) {
            return obj.equals(h());
        }
        return false;
    }

    public final tc2 h() {
        if (this.u) {
            return this;
        }
        tc2 tc2Var = this.o;
        if (tc2Var != null) {
            return tc2Var;
        }
        tc2 d = d();
        this.o = d;
        return d;
    }

    public final int hashCode() {
        return this.s.hashCode() + nt4.a(g().hashCode() * 31, 31, this.r);
    }

    public final String toString() {
        tc2 h = h();
        return h != this ? h.toString() : ru3.q(new StringBuilder("property "), this.r, " (Kotlin reflection is not available)");
    }
}
