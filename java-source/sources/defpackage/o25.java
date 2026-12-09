package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o25 extends m0 {
    public int q;
    public Object[] r;
    public boolean s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public o25(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        objArr.getClass();
        this.q = i3;
        Object[] objArr2 = new Object[i3];
        this.r = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.s = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        int i = this.o & 31;
        Object obj = this.r[this.q - 1];
        obj.getClass();
        return ((Object[]) obj)[i];
    }

    public final void b(int i, int i2) {
        int i3 = (this.q - i2) * 5;
        while (i2 < this.q) {
            Object[] objArr = this.r;
            Object obj = objArr[i2 - 1];
            obj.getClass();
            objArr[i2] = ((Object[]) obj)[ik4.c(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (ik4.c(this.o, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.o, ((this.q - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        Object a = a();
        int i = this.o + 1;
        this.o = i;
        if (i == this.p) {
            this.s = true;
            return a;
        }
        c(0);
        return a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            kp.u();
            return null;
        }
        this.o--;
        if (this.s) {
            this.s = false;
            return a();
        }
        c(31);
        return a();
    }
}
