package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rk2 {
    public final int a;
    public final int b;
    public final boolean c;

    public rk2(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rk2)) {
            return false;
        }
        rk2 rk2Var = (rk2) obj;
        return this.a == rk2Var.a && this.b == rk2Var.b && this.c == rk2Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ru3.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return yk2.g(ru3.s("BidiRun(start=", this.a, ", end=", this.b, ", isRtl="), this.c, ")");
    }
}
