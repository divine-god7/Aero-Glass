package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w61 implements p12 {
    public final long a;
    public final kf2 b;

    public w61(long j, kf2 kf2Var) {
        kf2Var.getClass();
        this.a = j;
        this.b = kf2Var;
    }

    @Override // defpackage.p12
    public final String a() {
        return this.b.name();
    }

    public final kf2 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w61)) {
            return false;
        }
        w61 w61Var = (w61) obj;
        return this.a == w61Var.a && this.b == w61Var.b;
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FeatureTile(id=" + this.a + ", feature=" + this.b + ")";
    }
}
