package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lo1 {
    public final b80 a;
    public final float b;
    public final boolean c;

    public lo1(b80 b80Var, float f, boolean z) {
        this.a = b80Var;
        this.b = f;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo1)) {
            return false;
        }
        lo1 lo1Var = (lo1) obj;
        return x92.j(this.a, lo1Var.a) && Float.compare(this.b, lo1Var.b) == 0 && this.c == lo1Var.c;
    }

    public final int hashCode() {
        b80 b80Var = this.a;
        return Boolean.hashCode(this.c) + ge.c(this.b, (b80Var == null ? 0 : Long.hashCode(b80Var.a)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlassTextLook(tint=");
        sb.append(this.a);
        sb.append(", opacity=");
        sb.append(this.b);
        sb.append(", solid=");
        return yk2.g(sb, this.c, ")");
    }
}
