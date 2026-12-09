package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h30 {
    public final sx0 a;
    public final boolean b;

    public h30(sx0 sx0Var, boolean z) {
        sx0Var.getClass();
        this.a = sx0Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h30)) {
            return false;
        }
        h30 h30Var = (h30) obj;
        return x92.j(this.a, h30Var.a) && this.b == h30Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CallKey(app=" + this.a + ", answered=" + this.b + ")";
    }
}
