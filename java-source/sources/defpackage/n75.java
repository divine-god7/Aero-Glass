package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n75 {
    public final int a;
    public final int b;
    public final byte c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public n75(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n75)) {
            return false;
        }
        n75 n75Var = (n75) obj;
        return this.a == n75Var.a && this.b == n75Var.b && this.c == n75Var.c && this.d == n75Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ru3.c(this.c, ru3.c(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder s = ru3.s("VideoSpec(width=", this.a, ", height=", this.b, ", framesPerSecond=");
        s.append((int) this.c);
        s.append(", bitRate=");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
