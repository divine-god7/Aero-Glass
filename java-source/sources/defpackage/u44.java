package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u44 implements i33, r44 {
    public final mp a;
    public final gy b;

    public u44(mp mpVar, gy gyVar) {
        this.a = mpVar;
        this.b = gyVar;
    }

    @Override // defpackage.i33
    public final int a(q92 q92Var, List list, int i) {
        return j17.a(list, i, q92Var.d0(this.a.b()));
    }

    @Override // defpackage.i33
    public final int b(q92 q92Var, List list, int i) {
        return j17.b(list, i, q92Var.d0(this.a.b()));
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        return e44.M(this, od0.j(j), od0.i(j), od0.h(j), od0.g(j), k33Var.d0(this.a.b()), k33Var, list, new ar3[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.i33
    public final int d(q92 q92Var, List list, int i) {
        return j17.c(list, i, q92Var.d0(this.a.b()));
    }

    @Override // defpackage.i33
    public final int e(q92 q92Var, List list, int i) {
        return j17.d(list, i, q92Var.d0(this.a.b()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u44)) {
            return false;
        }
        u44 u44Var = (u44) obj;
        return this.a.equals(u44Var.a) && x92.j(this.b, u44Var.b);
    }

    @Override // defpackage.r44
    public final void f(int i, int[] iArr, int[] iArr2, k33 k33Var) {
        this.a.i(k33Var, i, iArr, k33Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.r44
    public final long g(int i, int i2, int i3, boolean z) {
        return !z ? pd0.a(i, i2, 0, i3) : e44.E(i, i2, 0, i3);
    }

    @Override // defpackage.r44
    public final int h(ar3 ar3Var) {
        return ar3Var.p;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.r44
    public final int i(ar3 ar3Var) {
        return ar3Var.o;
    }

    @Override // defpackage.r44
    public final j33 j(ar3[] ar3VarArr, k33 k33Var, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return k33Var.z0(i, i2, t31.o, new mv0(ar3VarArr, this, i2, iArr));
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + ")";
    }
}
