package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class np implements mp, pp {
    public final float o;
    public final boolean p;
    public final op q;
    public final float r;

    public np(float f, boolean z, op opVar) {
        this.o = f;
        this.p = z;
        this.q = opVar;
        this.r = f;
    }

    @Override // defpackage.mp, defpackage.pp
    public final float b() {
        return this.r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np)) {
            return false;
        }
        np npVar = (np) obj;
        return ey0.b(this.o, npVar.o) && this.p == npVar.p && x92.j(this.q, npVar.q);
    }

    public final int hashCode() {
        int c = yk2.c(Float.hashCode(this.o) * 31, 31, this.p);
        op opVar = this.q;
        return c + (opVar == null ? 0 : opVar.hashCode());
    }

    @Override // defpackage.mp
    public final void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        int i2;
        if (iArr.length == 0) {
            return;
        }
        int d0 = tu0Var.d0(this.o);
        boolean z = this.p && pk2Var == pk2.p;
        if (z) {
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < length) {
                int max = Math.max(0, i - iArr[i3]);
                iArr2[i5] = max;
                i4 = Math.min(d0, max);
                i = iArr2[i5] - i4;
                i3++;
                i5++;
            }
            i2 = i + i4;
        } else {
            int length2 = iArr.length;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i6 < length2) {
                int i10 = iArr[i6];
                int min = Math.min(i7, i - i10);
                iArr2[i9] = min;
                int min2 = Math.min(d0, (i - min) - i10);
                int i11 = iArr2[i9] + i10 + min2;
                i6++;
                i8 = min2;
                i7 = i11;
                i9++;
            }
            i2 = i - (i7 - i8);
        }
        op opVar = this.q;
        if (opVar == null || i2 <= 0) {
            return;
        }
        int f = opVar.f(i2, pk2Var);
        if (z) {
            f -= i2;
        }
        if (f != 0) {
            int length3 = iArr2.length;
            for (int i12 = 0; i12 < length3; i12++) {
                iArr2[i12] = iArr2[i12] + f;
            }
        }
    }

    @Override // defpackage.pp
    public final void k(tu0 tu0Var, int i, int[] iArr, int[] iArr2) {
        i(tu0Var, i, iArr, pk2.o, iArr2);
    }

    public final String toString() {
        return (this.p ? "" : "Absolute") + "Arrangement#spacedAligned(" + ey0.c(this.o) + ", " + this.q + ")";
    }
}
