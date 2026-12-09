package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tq1 implements qm4 {
    public final long a;
    public final uq1 b;
    public final jk4 c;
    public final String d;
    public final dc5 e;

    public tq1(long j, uq1 uq1Var, jk4 jk4Var, String str, int i) {
        this(j, uq1Var, (i & 4) != 0 ? uq1Var.o : jk4Var, (i & 8) != 0 ? null : str, (i & 16) == 0 ? dc5.o : null);
    }

    public static tq1 c(tq1 tq1Var, jk4 jk4Var, String str, dc5 dc5Var, int i) {
        long j = tq1Var.a;
        uq1 uq1Var = tq1Var.b;
        if ((i & 4) != 0) {
            jk4Var = tq1Var.c;
        }
        jk4 jk4Var2 = jk4Var;
        if ((i & 8) != 0) {
            str = tq1Var.d;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            dc5Var = tq1Var.e;
        }
        uq1Var.getClass();
        jk4Var2.getClass();
        return new tq1(j, uq1Var, jk4Var2, str2, dc5Var);
    }

    @Override // defpackage.gz1
    public final jk4 a() {
        return this.c;
    }

    @Override // defpackage.qm4
    public final qm4 b(jk4 jk4Var) {
        jk4Var.getClass();
        return c(this, jk4Var, null, null, 27);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tq1)) {
            return false;
        }
        tq1 tq1Var = (tq1) obj;
        return this.a == tq1Var.a && this.b == tq1Var.b && x92.j(this.c, tq1Var.c) && x92.j(this.d, tq1Var.d) && this.e == tq1Var.e;
    }

    @Override // defpackage.gz1
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31;
        String str = this.d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        dc5 dc5Var = this.e;
        return hashCode2 + (dc5Var != null ? dc5Var.hashCode() : 0);
    }

    public final String toString() {
        return "GlassWidgetItem(id=" + this.a + ", kind=" + this.b + ", span=" + this.c + ", config=" + this.d + ", depth=" + this.e + ")";
    }

    public tq1(long j, uq1 uq1Var, jk4 jk4Var, String str, dc5 dc5Var) {
        uq1Var.getClass();
        jk4Var.getClass();
        this.a = j;
        this.b = uq1Var;
        this.c = jk4Var;
        this.d = str;
        this.e = dc5Var;
    }
}
