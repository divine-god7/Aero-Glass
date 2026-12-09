package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aq3 extends u0 {
    public final Object[] o;
    public final Object[] p;
    public final int q;
    public final int r;

    public aq3(Object[] objArr, Object[] objArr2, int i, int i2) {
        objArr.getClass();
        objArr2.getClass();
        this.o = objArr;
        this.p = objArr2;
        this.q = i;
        this.r = i2;
        if (b() > 32) {
            return;
        }
        throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + b()).toString());
    }

    @Override // defpackage.x
    public final int b() {
        return this.q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        int i2 = this.q;
        o35.o(i, i2);
        if (((i2 - 1) & (-32)) <= i) {
            objArr = this.p;
        } else {
            Object[] objArr2 = this.o;
            for (int i3 = this.r; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[ik4.c(i, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator(int i) {
        o35.v(i, this.q);
        return new eq3(i, this.q, (this.r / 5) + 1, this.o, this.p);
    }
}
