package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wu0 implements tu0 {
    public final float o;
    public final float p;

    public wu0(float f, float f2) {
        this.o = f;
        this.p = f2;
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu0)) {
            return false;
        }
        wu0 wu0Var = (wu0) obj;
        return Float.compare(this.o, wu0Var.o) == 0 && Float.compare(this.p, wu0Var.p) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.p) + (Float.hashCode(this.o) * 31);
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.p;
    }

    public final String toString() {
        return ru3.m("DensityImpl(density=", this.o, ", fontScale=", this.p, ")");
    }
}
