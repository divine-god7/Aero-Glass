package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vo4 {
    public final vy3 a;
    public final vy3 b;
    public final boolean c;

    public vo4(vy3 vy3Var, vy3 vy3Var2, boolean z) {
        this.a = vy3Var;
        this.b = vy3Var2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vo4)) {
            return false;
        }
        vo4 vo4Var = (vo4) obj;
        return x92.j(this.a, vo4Var.a) && x92.j(this.b, vo4Var.b) && this.c == vo4Var.c;
    }

    public final int hashCode() {
        vy3 vy3Var = this.a;
        int hashCode = (vy3Var == null ? 0 : vy3Var.hashCode()) * 31;
        vy3 vy3Var2 = this.b;
        return Boolean.hashCode(this.c) + ((hashCode + (vy3Var2 != null ? vy3Var2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StudioOpen(from=");
        sb.append(this.a);
        sb.append(", back=");
        sb.append(this.b);
        sb.append(", icon=");
        return yk2.g(sb, this.c, ")");
    }
}
