package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class an4 implements fg {
    public final fg a;
    public final long b;

    public an4(j81 j81Var, long j) {
        this.a = j81Var;
        this.b = j;
    }

    @Override // defpackage.fg
    public final q65 a(n35 n35Var) {
        return new bn4(this.a.a(n35Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof an4)) {
            return false;
        }
        an4 an4Var = (an4) obj;
        return an4Var.b == this.b && x92.j(an4Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
