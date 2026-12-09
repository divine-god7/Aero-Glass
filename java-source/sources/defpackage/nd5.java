package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nd5 {
    public final int a;
    public final int b;
    public final int c;

    public nd5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd5)) {
            return false;
        }
        nd5 nd5Var = (nd5) obj;
        return this.a == nd5Var.a && this.b == nd5Var.b && this.c == nd5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ru3.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return nt4.b(this.c, ")", ru3.s("Axis(initial=", this.a, ", min=", this.b, ", max="));
    }
}
