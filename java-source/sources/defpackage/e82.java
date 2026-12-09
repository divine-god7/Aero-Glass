package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e82 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public e82(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e82)) {
            return false;
        }
        e82 e82Var = (e82) obj;
        return this.a == e82Var.a && this.b == e82Var.b && this.c == e82Var.c && this.d == e82Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder s = ru3.s("InsetsValues(left=", this.a, ", top=", this.b, ", right=");
        s.append(this.c);
        s.append(", bottom=");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
