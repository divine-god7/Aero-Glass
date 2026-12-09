package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k34 extends l0 implements RandomAccess {
    public final Object[] o;
    public final int p;
    public int q;
    public int r;

    public k34(int i, Object[] objArr) {
        this.o = objArr;
        if (i < 0) {
            k64.a(ru3.j(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i > objArr.length) {
            g24.d(i, objArr.length, " cannot be larger than the buffer size: ", "ring buffer filled size: ");
            throw null;
        }
        this.p = objArr.length;
        this.r = i;
    }

    @Override // defpackage.x
    public final int b() {
        return this.r;
    }

    public final void d(int i) {
        if (i < 0) {
            k64.a(ru3.j(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.r) {
            g24.d(i, this.r, ", size = ", "n shouldn't be greater than the buffer size: n = ");
            return;
        }
        if (i > 0) {
            int i2 = this.q;
            int i3 = this.p;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.o;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.q = i4;
            this.r -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.r;
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.o[(this.q + i) % this.p];
    }

    @Override // defpackage.l0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new j34(this);
    }

    @Override // defpackage.x, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.r;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.r;
        int i3 = this.q;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.o;
            if (i5 >= i2 || i3 >= this.p) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.x, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }
}
