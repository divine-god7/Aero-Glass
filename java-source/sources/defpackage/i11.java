package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i11 implements l11 {
    public final m11 a;
    public final uk b;

    public i11(m11 m11Var, uk ukVar) {
        m11Var.getClass();
        ukVar.getClass();
        this.a = m11Var;
        this.b = ukVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i11)) {
            return false;
        }
        i11 i11Var = (i11) obj;
        return this.a == i11Var.a && x92.j(this.b, i11Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Act(action=" + this.a + ", app=" + this.b + ")";
    }
}
