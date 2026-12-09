package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wl2 extends m53 {
    public final float a;
    public final boolean b;

    public wl2(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        wl2 wl2Var = obj instanceof wl2 ? (wl2) obj : null;
        return wl2Var != null && this.a == wl2Var.a && this.b == wl2Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        xl2 xl2Var = new xl2();
        xl2Var.C = this.a;
        xl2Var.D = this.b;
        return xl2Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        xl2 xl2Var = (xl2) f53Var;
        xl2Var.C = this.a;
        xl2Var.D = this.b;
    }
}
