package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y00 implements cv4 {
    public final kf4 o;
    public final float p;

    public y00(kf4 kf4Var, float f) {
        this.o = kf4Var;
        this.p = f;
    }

    @Override // defpackage.cv4
    public final long c() {
        int i = b80.m;
        return b80.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y00)) {
            return false;
        }
        y00 y00Var = (y00) obj;
        return this.o.equals(y00Var.o) && Float.compare(this.p, y00Var.p) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.p) + (this.o.hashCode() * 31);
    }

    @Override // defpackage.cv4
    public final w00 j() {
        return this.o;
    }

    @Override // defpackage.cv4
    public final float l() {
        return this.p;
    }

    public final String toString() {
        return "BrushStyle(value=" + this.o + ", alpha=" + this.p + ")";
    }
}
