package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class id4 implements g21 {
    public final int a;
    public final int b;

    public id4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.g21
    public final void a(j21 j21Var) {
        boolean z = j21Var.d != -1;
        uh uhVar = j21Var.a;
        if (z) {
            j21Var.d = -1;
            j21Var.e = -1;
        }
        int y = b33.y(this.a, 0, uhVar.e());
        int y2 = b33.y(this.b, 0, uhVar.e());
        if (y != y2) {
            if (y < y2) {
                j21Var.e(y, y2);
            } else {
                j21Var.e(y2, y);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id4)) {
            return false;
        }
        id4 id4Var = (id4) obj;
        return this.a == id4Var.a && this.b == id4Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return ru3.n("SetComposingRegionCommand(start=", this.a, ", end=", this.b, ")");
    }
}
