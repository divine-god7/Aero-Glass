package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class wd3 extends m53 {
    public final bg1 a;

    public wd3(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wd3.class == obj.getClass() && this.a == ((wd3) obj).a;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new xd3(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + ge.c(0.05f, Long.hashCode(0L) * 31, 961);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        xd3 xd3Var = (xd3) f53Var;
        xd3Var.getClass();
        xd3Var.C = this.a;
        tz3 tz3Var = xd3Var.H;
        if (tz3Var != null) {
            xd3Var.e1(tz3Var);
        }
    }
}
