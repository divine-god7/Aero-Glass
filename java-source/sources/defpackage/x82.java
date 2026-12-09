package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x82 {
    public static final x82 e = new x82(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public x82(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        return (this.a << 32) | (this.b & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x82)) {
            return false;
        }
        x82 x82Var = (x82) obj;
        return this.a == x82Var.a && this.b == x82Var.b && this.c == x82Var.c && this.d == x82Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ru3.c(this.c, ru3.c(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder s = ru3.s("IntRect.fromLTRB(", this.a, ", ", this.b, ", ");
        s.append(this.c);
        s.append(", ");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
