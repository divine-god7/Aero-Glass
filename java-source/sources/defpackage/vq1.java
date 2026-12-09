package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vq1 implements p12 {
    public final long a;
    public final uq1 b;
    public final String c;
    public final boolean d;

    public vq1(long j, uq1 uq1Var, String str, boolean z) {
        uq1Var.getClass();
        this.a = j;
        this.b = uq1Var;
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.p12
    public final String a() {
        return this.b.name();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq1)) {
            return false;
        }
        vq1 vq1Var = (vq1) obj;
        return this.a == vq1Var.a && this.b == vq1Var.b && x92.j(this.c, vq1Var.c) && this.d == vq1Var.d;
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return Boolean.hashCode(this.d) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "GlassWidgetTile(id=" + this.a + ", kind=" + this.b + ", config=" + this.c + ", behindSubject=" + this.d + ")";
    }
}
