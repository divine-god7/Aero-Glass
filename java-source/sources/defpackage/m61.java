package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m61 implements ne2 {
    public final long a;
    public final kf2 b;

    public m61(long j, kf2 kf2Var) {
        kf2Var.getClass();
        this.a = j;
        this.b = kf2Var;
    }

    public final kf2 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m61)) {
            return false;
        }
        m61 m61Var = (m61) obj;
        return this.a == m61Var.a && this.b == m61Var.b;
    }

    @Override // defpackage.gz1
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FeatureItem(id=" + this.a + ", feature=" + this.b + ")";
    }
}
