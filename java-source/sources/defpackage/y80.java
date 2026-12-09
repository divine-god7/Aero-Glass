package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y80 implements i33, r44 {
    public final pp a;
    public final fy b;

    public y80(pp ppVar, fy fyVar) {
        this.a = ppVar;
        this.b = fyVar;
    }

    @Override // defpackage.i33
    public final int a(q92 q92Var, List list, int i) {
        return j17.e(list, i, q92Var.d0(this.a.b()));
    }

    @Override // defpackage.i33
    public final int b(q92 q92Var, List list, int i) {
        return j17.f(list, i, q92Var.d0(this.a.b()));
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        return e44.M(this, od0.i(j), od0.j(j), od0.g(j), od0.h(j), k33Var.d0(this.a.b()), k33Var, list, new ar3[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.i33
    public final int d(q92 q92Var, List list, int i) {
        return j17.g(list, i, q92Var.d0(this.a.b()));
    }

    @Override // defpackage.i33
    public final int e(q92 q92Var, List list, int i) {
        return j17.h(list, i, q92Var.d0(this.a.b()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y80)) {
            return false;
        }
        y80 y80Var = (y80) obj;
        return this.a.equals(y80Var.a) && this.b.equals(y80Var.b);
    }

    @Override // defpackage.r44
    public final void f(int i, int[] iArr, int[] iArr2, k33 k33Var) {
        this.a.k(k33Var, i, iArr, iArr2);
    }

    @Override // defpackage.r44
    public final long g(int i, int i2, int i3, boolean z) {
        return !z ? pd0.a(0, i3, i, i2) : e44.D(0, i3, i, i2);
    }

    @Override // defpackage.r44
    public final int h(ar3 ar3Var) {
        return ar3Var.o;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.r44
    public final int i(ar3 ar3Var) {
        return ar3Var.p;
    }

    @Override // defpackage.r44
    public final j33 j(final ar3[] ar3VarArr, final k33 k33Var, final int[] iArr, int i, final int i2, int[] iArr2, int i3, int i4, int i5) {
        return k33Var.z0(i2, i, t31.o, new bg1() { // from class: x80
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                zq3 zq3Var = (zq3) obj;
                ar3[] ar3VarArr2 = ar3VarArr;
                int length = ar3VarArr2.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length) {
                    ar3 ar3Var = ar3VarArr2[i6];
                    ar3Var.getClass();
                    ar3Var.k();
                    zq3.i(zq3Var, ar3Var, this.b.a(ar3Var.o, i2, k33Var.getLayoutDirection()), iArr[i7]);
                    i6++;
                    i7++;
                }
                return t45.a;
            }
        });
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ")";
    }
}
