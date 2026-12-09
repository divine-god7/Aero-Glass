package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o74 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public o74(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o74)) {
            return false;
        }
        o74 o74Var = (o74) obj;
        return this.a == o74Var.a && this.b == o74Var.b && this.c == o74Var.c && this.d == o74Var.d && this.e == o74Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ru3.c(this.d, ru3.c(this.c, ru3.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder s = ru3.s("ScreenWindow(type=", this.a, ", left=", this.b, ", top=");
        s.append(this.c);
        s.append(", right=");
        s.append(this.d);
        s.append(", bottom=");
        return nt4.b(this.e, ")", s);
    }
}
