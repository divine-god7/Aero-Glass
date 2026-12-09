package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vd5 implements p12 {
    public final long a;
    public final int b;
    public final String c;
    public final bk d;
    public final fd5 e;
    public final boolean f;
    public final boolean g;

    public vd5(long j, int i, String str, bk bkVar, fd5 fd5Var, boolean z, boolean z2) {
        str.getClass();
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = bkVar;
        this.e = fd5Var;
        this.f = z;
        this.g = z2;
    }

    @Override // defpackage.p12
    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd5)) {
            return false;
        }
        vd5 vd5Var = (vd5) obj;
        return this.a == vd5Var.a && this.b == vd5Var.b && x92.j(this.c, vd5Var.c) && x92.j(this.d, vd5Var.d) && x92.j(this.e, vd5Var.e) && this.f == vd5Var.f && this.g == vd5Var.g;
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int a = nt4.a(ru3.c(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
        bk bkVar = this.d;
        int hashCode = (a + (bkVar == null ? 0 : bkVar.hashCode())) * 31;
        fd5 fd5Var = this.e;
        return Boolean.hashCode(this.g) + yk2.c((hashCode + (fd5Var != null ? fd5Var.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "WidgetTile(id=" + this.a + ", appWidgetId=" + this.b + ", label=" + this.c + ", app=" + this.d + ", provider=" + this.e + ", bound=" + this.f + ", behindSubject=" + this.g + ")";
    }
}
