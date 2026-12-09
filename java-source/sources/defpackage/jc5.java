package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jc5 implements qm4 {
    public final long a;
    public final int b;
    public final fd5 c;
    public final jk4 d;
    public final dc5 e;

    public jc5(long j, int i, fd5 fd5Var, jk4 jk4Var, dc5 dc5Var) {
        fd5Var.getClass();
        jk4Var.getClass();
        this.a = j;
        this.b = i;
        this.c = fd5Var;
        this.d = jk4Var;
        this.e = dc5Var;
    }

    public static jc5 c(jc5 jc5Var, int i, jk4 jk4Var, dc5 dc5Var, int i2) {
        long j = jc5Var.a;
        if ((i2 & 2) != 0) {
            i = jc5Var.b;
        }
        int i3 = i;
        fd5 fd5Var = jc5Var.c;
        if ((i2 & 8) != 0) {
            jk4Var = jc5Var.d;
        }
        jk4 jk4Var2 = jk4Var;
        if ((i2 & 16) != 0) {
            dc5Var = jc5Var.e;
        }
        fd5Var.getClass();
        jk4Var2.getClass();
        return new jc5(j, i3, fd5Var, jk4Var2, dc5Var);
    }

    @Override // defpackage.gz1
    public final jk4 a() {
        return this.d;
    }

    @Override // defpackage.qm4
    public final qm4 b(jk4 jk4Var) {
        jk4Var.getClass();
        return c(this, 0, jk4Var, null, 23);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc5)) {
            return false;
        }
        jc5 jc5Var = (jc5) obj;
        return this.a == jc5Var.a && this.b == jc5Var.b && x92.j(this.c, jc5Var.c) && x92.j(this.d, jc5Var.d) && this.e == jc5Var.e;
    }

    @Override // defpackage.gz1
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + ((this.c.hashCode() + ru3.c(this.b, Long.hashCode(this.a) * 31, 31)) * 31)) * 31;
        dc5 dc5Var = this.e;
        return hashCode + (dc5Var == null ? 0 : dc5Var.hashCode());
    }

    public final String toString() {
        return "WidgetItem(id=" + this.a + ", appWidgetId=" + this.b + ", provider=" + this.c + ", span=" + this.d + ", depth=" + this.e + ")";
    }
}
