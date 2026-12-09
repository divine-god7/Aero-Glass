package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zz implements i33 {
    public final h4 a;
    public final boolean b;

    public zz(h4 h4Var, boolean z) {
        this.a = h4Var;
        this.b = z;
    }

    @Override // defpackage.i33
    public final j33 c(final k33 k33Var, final List list, long j) {
        int j2;
        int i;
        ar3 e;
        boolean isEmpty = list.isEmpty();
        t31 t31Var = t31.o;
        if (isEmpty) {
            return k33Var.z0(od0.j(j), od0.i(j), t31Var, new j1((byte) 6));
        }
        long j3 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final d33 d33Var = (d33) list.get(0);
            Object k = d33Var.k();
            tz tzVar = k instanceof tz ? (tz) k : null;
            if (tzVar != null ? tzVar.D : false) {
                j2 = od0.j(j);
                i = od0.i(j);
                int j4 = od0.j(j);
                int i2 = od0.i(j);
                if (!((i2 >= 0) & (j4 >= 0))) {
                    j72.a("width and height must be >= 0");
                }
                e = d33Var.e(pd0.h(j4, j4, i2, i2));
            } else {
                e = d33Var.e(j3);
                j2 = Math.max(od0.j(j), e.o);
                i = Math.max(od0.i(j), e.p);
            }
            final int i3 = i;
            final int i4 = j2;
            final ar3 ar3Var = e;
            return k33Var.z0(i4, i3, t31Var, new bg1() { // from class: xz
                @Override // defpackage.bg1
                public final Object k(Object obj) {
                    wz.d((zq3) obj, ar3.this, d33Var, k33Var.getLayoutDirection(), i4, i3, this.a);
                    return t45.a;
                }
            });
        }
        final ar3[] ar3VarArr = new ar3[list.size()];
        final cz3 cz3Var = new cz3();
        cz3Var.o = od0.j(j);
        final cz3 cz3Var2 = new cz3();
        cz3Var2.o = od0.i(j);
        List list2 = list;
        int size = list2.size();
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            d33 d33Var2 = (d33) list.get(i5);
            Object k2 = d33Var2.k();
            tz tzVar2 = k2 instanceof tz ? (tz) k2 : null;
            if (tzVar2 != null ? tzVar2.D : false) {
                z = true;
            } else {
                ar3 e2 = d33Var2.e(j3);
                ar3VarArr[i5] = e2;
                cz3Var.o = Math.max(cz3Var.o, e2.o);
                cz3Var2.o = Math.max(cz3Var2.o, e2.p);
            }
        }
        if (z) {
            int i6 = cz3Var.o;
            int i7 = i6 != Integer.MAX_VALUE ? i6 : 0;
            int i8 = cz3Var2.o;
            long a = pd0.a(i7, i6, i8 != Integer.MAX_VALUE ? i8 : 0, i8);
            int size2 = list2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                d33 d33Var3 = (d33) list.get(i9);
                Object k3 = d33Var3.k();
                tz tzVar3 = k3 instanceof tz ? (tz) k3 : null;
                if (tzVar3 != null ? tzVar3.D : false) {
                    ar3VarArr[i9] = d33Var3.e(a);
                }
            }
        }
        return k33Var.z0(cz3Var.o, cz3Var2.o, t31Var, new bg1() { // from class: yz
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                zq3 zq3Var = (zq3) obj;
                ar3[] ar3VarArr2 = ar3VarArr;
                int length = ar3VarArr2.length;
                int i10 = 0;
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i10;
                    ar3 ar3Var2 = ar3VarArr2[i11];
                    ar3Var2.getClass();
                    wz.d(zq3Var, ar3Var2, (d33) list.get(i12), k33Var.getLayoutDirection(), cz3Var.o, cz3Var2.o, this.a);
                    i11++;
                    i10 = i12 + 1;
                }
                return t45.a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz)) {
            return false;
        }
        zz zzVar = (zz) obj;
        return x92.j(this.a, zzVar.a) && this.b == zzVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ")";
    }
}
