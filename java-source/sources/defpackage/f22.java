package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f22 implements uk2 {
    public final lu4 a;
    public final int b;
    public final p15 c;
    public final zf1 d;

    public f22(lu4 lu4Var, int i, p15 p15Var, zf1 zf1Var) {
        this.a = lu4Var;
        this.b = i;
        this.c = p15Var;
        this.d = zf1Var;
    }

    @Override // defpackage.uk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        long j2;
        if (d33Var.g0(od0.g(j)) < od0.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = od0.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        ar3 e = d33Var.e(j);
        int min = Math.min(e.o, od0.h(j2));
        return k33Var.z0(min, e.p, t31.o, new e30((byte) 2, min, this, k33Var, e));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f22) {
            f22 f22Var = (f22) obj;
            if (this.a == f22Var.a && this.b == f22Var.b && this.c.equals(f22Var.c) && x92.j(this.d, f22Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ru3.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.a + ", cursorOffset=" + this.b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.d + ")";
    }
}
