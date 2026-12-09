package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ez2 {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public ez2(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez2)) {
            return false;
        }
        ez2 ez2Var = (ez2) obj;
        return this.a == ez2Var.a && this.b == ez2Var.b && this.c == ez2Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + yk2.c(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LockScreenRules(show=");
        sb.append(this.a);
        sb.append(", unredacted=");
        sb.append(this.b);
        sb.append(", silent=");
        return yk2.g(sb, this.c, ")");
    }
}
