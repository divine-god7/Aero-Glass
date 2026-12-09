package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cv extends ka3 {
    public final ja3 a;
    public final ia3 b;

    public cv(ja3 ja3Var, ia3 ia3Var) {
        this.a = ja3Var;
        this.b = ia3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ka3) {
            ka3 ka3Var = (ka3) obj;
            ja3 ja3Var = this.a;
            if (ja3Var != null ? ja3Var.equals(((cv) ka3Var).a) : ((cv) ka3Var).a == null) {
                ia3 ia3Var = this.b;
                if (ia3Var != null ? ia3Var.equals(((cv) ka3Var).b) : ((cv) ka3Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ja3 ja3Var = this.a;
        int hashCode = ((ja3Var == null ? 0 : ja3Var.hashCode()) ^ 1000003) * 1000003;
        ia3 ia3Var = this.b;
        return hashCode ^ (ia3Var != null ? ia3Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
