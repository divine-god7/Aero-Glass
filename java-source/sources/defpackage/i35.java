package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i35 implements Serializable {
    public final Object o;
    public final Object p;
    public final Object q;

    public i35(Object obj, Object obj2, Object obj3) {
        this.o = obj;
        this.p = obj2;
        this.q = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i35)) {
            return false;
        }
        i35 i35Var = (i35) obj;
        return x92.j(this.o, i35Var.o) && x92.j(this.p, i35Var.p) && x92.j(this.q, i35Var.q);
    }

    public final int hashCode() {
        Object obj = this.o;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.p;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.q;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.o + ", " + this.p + ", " + this.q + ')';
    }
}
