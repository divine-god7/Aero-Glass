package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class da4 {
    public final ca4 a;
    public final ca4 b;
    public final boolean c;

    public da4(ca4 ca4Var, ca4 ca4Var2, boolean z) {
        this.a = ca4Var;
        this.b = ca4Var2;
        this.c = z;
    }

    public static da4 a(da4 da4Var, ca4 ca4Var, ca4 ca4Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            ca4Var = da4Var.a;
        }
        if ((i & 2) != 0) {
            ca4Var2 = da4Var.b;
        }
        da4Var.getClass();
        return new da4(ca4Var, ca4Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da4)) {
            return false;
        }
        da4 da4Var = (da4) obj;
        return x92.j(this.a, da4Var.a) && x92.j(this.b, da4Var.b) && this.c == da4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", handlesCrossed=");
        return yk2.g(sb, this.c, ")");
    }
}
