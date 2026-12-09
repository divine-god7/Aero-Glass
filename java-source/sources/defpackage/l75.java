package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l75 implements uk2 {
    public final lu4 a;
    public final int b;
    public final p15 c;
    public final zf1 d;

    public l75(lu4 lu4Var, int i, p15 p15Var, zf1 zf1Var) {
        this.a = lu4Var;
        this.b = i;
        this.c = p15Var;
        this.d = zf1Var;
    }

    @Override // defpackage.uk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        ar3 e = d33Var.e(od0.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(e.p, od0.g(j));
        return k33Var.z0(e.o, min, t31.o, new rq1(this, e, min, (byte) 4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l75) {
            l75 l75Var = (l75) obj;
            if (this.a == l75Var.a && this.b == l75Var.b && this.c.equals(l75Var.c) && x92.j(this.d, l75Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ru3.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.a + ", cursorOffset=" + this.b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.d + ")";
    }
}
