package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class od5 {
    public final jk4 a;
    public final jk4 b;
    public final jk4 c;

    public od5(jk4 jk4Var, jk4 jk4Var2, jk4 jk4Var3) {
        jk4Var.getClass();
        jk4Var2.getClass();
        jk4Var3.getClass();
        this.a = jk4Var;
        this.b = jk4Var2;
        this.c = jk4Var3;
    }

    public final jk4 a(jk4 jk4Var) {
        int i = jk4Var.a;
        jk4 jk4Var2 = this.b;
        int i2 = jk4Var2.a;
        jk4 jk4Var3 = this.c;
        return new jk4(b33.y(i, i2, jk4Var3.a), b33.y(jk4Var.b, jk4Var2.b, jk4Var3.b));
    }

    public final jk4 b() {
        return this.c;
    }

    public final jk4 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od5)) {
            return false;
        }
        od5 od5Var = (od5) obj;
        return x92.j(this.a, od5Var.a) && x92.j(this.b, od5Var.b) && x92.j(this.c, od5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WidgetSpans(initial=" + this.a + ", min=" + this.b + ", max=" + this.c + ")";
    }
}
