package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ki1 {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final int g;
    public final long h;

    public ki1(boolean z, int i, int i2, int i3, long j, long j2, int i4, long j3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = i4;
        this.h = j3;
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.d;
    }

    public final boolean c(hi1 hi1Var) {
        hi1Var.getClass();
        return (this.b & (1 << hi1Var.ordinal())) != 0;
    }

    public final boolean d(int i, long j) {
        return this.d >= i && j - this.f >= 3600000 && j - this.e >= 86400000 && j >= this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki1)) {
            return false;
        }
        ki1 ki1Var = (ki1) obj;
        return this.a == ki1Var.a && this.b == ki1Var.b && this.c == ki1Var.c && this.d == ki1Var.d && this.e == ki1Var.e && this.f == ki1Var.f && this.g == ki1Var.g && this.h == ki1Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + ru3.c(this.g, yk2.b(yk2.b(ru3.c(this.d, ru3.c(this.c, ru3.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31);
    }

    public final String toString() {
        return "GestureTips(due=" + this.a + ", known=" + this.b + ", shown=" + this.c + ", visits=" + this.d + ", lastShownAt=" + this.e + ", since=" + this.f + ", crosses=" + this.g + ", restUntil=" + this.h + ")";
    }
}
