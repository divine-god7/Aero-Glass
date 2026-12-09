package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class z3 implements zg1, Serializable {
    public final Object o;
    public final Class p;
    public final String q;
    public final String r;
    public final boolean s = false;
    public final byte t;
    public final int u;

    /* JADX WARN: Multi-variable type inference failed */
    public z3(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.o = obj;
        this.p = cls;
        this.q = str;
        this.r = str2;
        this.t = i;
        this.u = i2 >> 1;
    }

    @Override // defpackage.zg1
    public final int c() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return this.s == z3Var.s && this.t == z3Var.t && this.u == z3Var.u && x92.j(this.o, z3Var.o) && this.p.equals(z3Var.p) && this.q.equals(z3Var.q) && this.r.equals(z3Var.r);
    }

    public final int hashCode() {
        Object obj = this.o;
        return ((((nt4.a(nt4.a((this.p.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.q), 31, this.r) + (this.s ? 1231 : 1237)) * 31) + this.t) * 31) + this.u;
    }

    public final String toString() {
        fz3.a.getClass();
        return gz3.a(this);
    }
}
