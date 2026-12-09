package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yu0 {
    public final jx3 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public yu0(jx3 jx3Var, int i, int i2) {
        ux5.g(jx3Var, "Null dependency anInterface.");
        this.a = jx3Var;
        this.b = i;
        this.c = i2;
    }

    public static yu0 a(jx3 jx3Var) {
        return new yu0(jx3Var, 1, 0);
    }

    public static yu0 b(Class cls) {
        return new yu0(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yu0)) {
            return false;
        }
        yu0 yu0Var = (yu0) obj;
        return this.a.equals(yu0Var.a) && this.b == yu0Var.b && this.c == yu0Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        sb.append(b == 1 ? "required" : b == 0 ? "optional" : "set");
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 == 0) {
            str = "direct";
        } else if (b2 == 1) {
            str = "provider";
        } else {
            if (b2 != 2) {
                throw new AssertionError(ru3.j(b2, "Unsupported injection: "));
            }
            str = "deferred";
        }
        return ru3.q(sb, str, "}");
    }

    public yu0(int i, int i2, Class cls) {
        this(jx3.a(cls), i, i2);
    }
}
