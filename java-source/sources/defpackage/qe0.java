package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qe0 implements pf4 {
    public final float a;
    public final float b;

    public qe0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.pf4
    public final n63 a(long j, pk2 pk2Var, tu0 tu0Var) {
        pk2Var.getClass();
        tu0Var.getClass();
        nh0 l = ux5.l(tu0Var.D(this.a), this.b, j);
        return ux5.K(l.a, l.b, j);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qe0)) {
            return false;
        }
        qe0 qe0Var = (qe0) obj;
        return ey0.b(qe0Var.a, this.a) && qe0Var.b == this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ContinuousShape(cornerRadius=" + ey0.c(this.a) + ", smoothing=" + this.b + ")";
    }

    public /* synthetic */ qe0(float f) {
        this(f, 0.6f);
    }
}
