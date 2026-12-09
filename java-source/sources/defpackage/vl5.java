package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class vl5 extends m53 {
    public final float a;
    public final Object b;

    public vl5(float f, Object obj) {
        this.a = f;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vl5)) {
            return false;
        }
        vl5 vl5Var = (vl5) obj;
        return vl5Var.a == this.a && x92.j(vl5Var.b, this.b);
    }

    @Override // defpackage.m53
    public final f53 h() {
        wl5 wl5Var = new wl5();
        wl5Var.C = this.a;
        wl5Var.D = this.b;
        return wl5Var;
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.a) * 31;
        Object obj = this.b;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        wl5 wl5Var = (wl5) f53Var;
        wl5Var.C = this.a;
        wl5Var.D = this.b;
    }
}
