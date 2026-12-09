package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class db5 implements fb5 {
    public final mr4 a;
    public final hr4 b;
    public final vj3 c;

    public db5(mr4 mr4Var, hr4 hr4Var, vj3 vj3Var) {
        this.a = mr4Var;
        this.b = hr4Var;
        this.c = vj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db5)) {
            return false;
        }
        db5 db5Var = (db5) obj;
        return this.a == db5Var.a && x92.j(this.b, db5Var.b) && x92.j(this.c, db5Var.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        hr4 hr4Var = this.b;
        int hashCode2 = (hashCode + (hr4Var == null ? 0 : hr4Var.hashCode())) * 31;
        vj3 vj3Var = this.c;
        return hashCode2 + (vj3Var != null ? vj3Var.hashCode() : 0);
    }

    public final String toString() {
        return "System(reason=" + this.a + ", colors=" + this.b + ", previous=" + this.c + ")";
    }
}
