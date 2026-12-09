package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xu0 implements tu0 {
    public final float o;
    public final float p;
    public final je1 q;

    public xu0(float f, float f2, je1 je1Var) {
        this.o = f;
        this.p = f2;
        this.q = je1Var;
    }

    @Override // defpackage.tu0
    public final float T(long j) {
        if (mw4.a(lw4.b(j), 4294967296L)) {
            return this.q.b(lw4.c(j));
        }
        kp.w("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xu0)) {
            return false;
        }
        xu0 xu0Var = (xu0) obj;
        return Float.compare(this.o, xu0Var.o) == 0 && Float.compare(this.p, xu0Var.p) == 0 && this.q.equals(xu0Var.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + ge.c(this.p, Float.hashCode(this.o) * 31, 31);
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.p;
    }

    public final String toString() {
        StringBuilder r = ru3.r("DensityWithConverter(density=", this.o, ", fontScale=", this.p, ", converter=");
        r.append(this.q);
        r.append(")");
        return r.toString();
    }

    @Override // defpackage.tu0
    public final long z(float f) {
        return wn4.j(this.q.a(f), 4294967296L);
    }
}
