package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a72 implements fg {
    public final m35 a;
    public final v04 b;
    public final long c;

    public a72(m35 m35Var, v04 v04Var, long j) {
        this.a = m35Var;
        this.b = v04Var;
        this.c = j;
        if (m35Var.a == 0 && m35Var.b == 0) {
            kp.q("Animation to be infinitely repeated cannot have a 0-duration");
            throw null;
        }
    }

    @Override // defpackage.fg
    public final q65 a(n35 n35Var) {
        m35 m35Var = this.a;
        return new v65(new rc3(m35Var.a, m35Var.b, m35Var.c), this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a72)) {
            return false;
        }
        a72 a72Var = (a72) obj;
        return a72Var.a.equals(this.a) && a72Var.b == this.b && a72Var.c == this.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
