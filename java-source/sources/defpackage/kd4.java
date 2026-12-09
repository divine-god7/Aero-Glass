package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kd4 implements g21 {
    public final int a;
    public final int b;

    public kd4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.g21
    public final void a(j21 j21Var) {
        int y = b33.y(this.a, 0, j21Var.a.e());
        int y2 = b33.y(this.b, 0, j21Var.a.e());
        if (y < y2) {
            j21Var.f(y, y2);
        } else {
            j21Var.f(y2, y);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd4)) {
            return false;
        }
        kd4 kd4Var = (kd4) obj;
        return this.a == kd4Var.a && this.b == kd4Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return ru3.n("SetSelectionCommand(start=", this.a, ", end=", this.b, ")");
    }
}
