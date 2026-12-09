package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class df4 implements ef4 {
    public final d20 a;
    public final boolean b;

    public df4(d20 d20Var, int i) {
        d20Var = (i & 1) != 0 ? null : d20Var;
        boolean z = (i & 2) == 0;
        this.a = d20Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df4)) {
            return false;
        }
        df4 df4Var = (df4) obj;
        return this.a == df4Var.a && this.b == df4Var.b;
    }

    @Override // defpackage.ef4
    public final String getKey() {
        return "CURRENT";
    }

    public final int hashCode() {
        d20 d20Var = this.a;
        return Boolean.hashCode(this.b) + ((d20Var == null ? 0 : d20Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Current(bundled=" + this.a + ", photo=" + this.b + ")";
    }
}
