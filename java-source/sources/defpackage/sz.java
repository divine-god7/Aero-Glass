package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class sz extends m53 {
    public final hy a;
    public final boolean b;

    public sz(hy hyVar, boolean z) {
        this.a = hyVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sz szVar = obj instanceof sz ? (sz) obj : null;
        return szVar != null && this.a.equals(szVar.a) && this.b == szVar.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        tz tzVar = new tz();
        tzVar.C = this.a;
        tzVar.D = this.b;
        return tzVar;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        tz tzVar = (tz) f53Var;
        tzVar.C = this.a;
        tzVar.D = this.b;
    }
}
