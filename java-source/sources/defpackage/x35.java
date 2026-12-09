package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x35 {
    public final pd1 a;
    public final qe1 b;
    public final int c;
    public final int d;
    public final Object e;

    public x35(pd1 pd1Var, qe1 qe1Var, int i, int i2, Object obj) {
        this.a = pd1Var;
        this.b = qe1Var;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x35)) {
            return false;
        }
        x35 x35Var = (x35) obj;
        return x92.j(this.a, x35Var.a) && x92.j(this.b, x35Var.b) && this.c == x35Var.c && this.d == x35Var.d && x92.j(this.e, x35Var.e);
    }

    public final int hashCode() {
        pd1 pd1Var = this.a;
        int c = ru3.c(this.d, ru3.c(this.c, (((pd1Var == null ? 0 : pd1Var.hashCode()) * 31) + this.b.o) * 31, 31), 31);
        Object obj = this.e;
        return c + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str = "Invalid";
        int i = this.c;
        String str2 = i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid";
        int i2 = this.d;
        if (i2 == 0) {
            str = "None";
        } else if (i2 == 1) {
            str = "Weight";
        } else if (i2 == 2) {
            str = "Style";
        } else if (i2 == 65535) {
            str = "All";
        }
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        ru3.y(sb, str2, ", fontSynthesis=", str, ", resourceLoaderCacheKey=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
