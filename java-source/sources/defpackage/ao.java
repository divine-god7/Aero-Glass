package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ao implements p12 {
    public final long a;
    public final bk b;
    public final fw3 c;
    public final int d;

    public ao(long j, bk bkVar, fw3 fw3Var, int i) {
        this.a = j;
        this.b = bkVar;
        this.c = fw3Var;
        this.d = i;
    }

    @Override // defpackage.p12
    public final String a() {
        return this.b.b;
    }

    @Override // defpackage.p12
    public final int b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao)) {
            return false;
        }
        ao aoVar = (ao) obj;
        return this.a == aoVar.a && this.b.equals(aoVar.b) && this.c == aoVar.c && this.d == aoVar.d;
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        fw3 fw3Var = this.c;
        return Integer.hashCode(this.d) + ((hashCode + (fw3Var == null ? 0 : fw3Var.hashCode())) * 31);
    }

    public final String toString() {
        return "AppTile(id=" + this.a + ", app=" + this.b + ", kind=" + this.c + ", dot=" + this.d + ")";
    }
}
