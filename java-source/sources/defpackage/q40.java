package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q40 {
    public final cu1 a;
    public final float b;
    public final float c;

    public q40(cu1 cu1Var, float f, float f2) {
        cu1Var.getClass();
        this.a = cu1Var;
        this.b = f;
        this.c = f2;
    }

    public final p40 a(float f, float f2) {
        int i = (int) (f / this.b);
        cu1 cu1Var = this.a;
        return new p40(b33.y(i, 0, cu1Var.a - 1), b33.y((int) (f2 / this.c), 0, cu1Var.b - 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q40)) {
            return false;
        }
        q40 q40Var = (q40) obj;
        return x92.j(this.a, q40Var.a) && Float.compare(this.b, q40Var.b) == 0 && Float.compare(this.c, q40Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ge.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CellGeometry(grid=" + this.a + ", cellWidth=" + this.b + ", cellHeight=" + this.c + ")";
    }
}
