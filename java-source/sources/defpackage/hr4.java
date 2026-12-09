package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hr4 {
    public final long a;
    public final boolean b;

    public hr4(boolean z, long j) {
        this.a = j;
        this.b = z;
    }

    public final long a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr4)) {
            return false;
        }
        hr4 hr4Var = (hr4) obj;
        long j = hr4Var.a;
        int i = b80.m;
        return g45.a(this.a, j) && this.b == hr4Var.b;
    }

    public final int hashCode() {
        int i = b80.m;
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SystemColors(primary=" + b80.h(this.a) + ", supportsDarkText=" + this.b + ")";
    }
}
