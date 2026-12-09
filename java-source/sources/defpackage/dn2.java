package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dn2 {
    public final int a;
    public final int b;

    public dn2(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            k72.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        k72.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn2)) {
            return false;
        }
        dn2 dn2Var = (dn2) obj;
        return this.a == dn2Var.a && this.b == dn2Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.n("Interval(start=", this.a, ", end=", this.b, ")");
    }
}
