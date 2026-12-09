package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kz2 {
    public final dz2 a;
    public final boolean b;

    public kz2(dz2 dz2Var, boolean z) {
        this.a = dz2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz2)) {
            return false;
        }
        kz2 kz2Var = (kz2) obj;
        return this.a == kz2Var.a && this.b == kz2Var.b;
    }

    public final int hashCode() {
        dz2 dz2Var = this.a;
        return Boolean.hashCode(this.b) + ((dz2Var == null ? 0 : dz2Var.hashCode()) * 31);
    }

    public final String toString() {
        return "LockSteps(permissions=" + this.a + ", keepRunning=" + this.b + ")";
    }
}
