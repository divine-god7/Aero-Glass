package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eq3 extends m0 {
    public final Object[] q;
    public final o25 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq3(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        objArr.getClass();
        objArr2.getClass();
        this.q = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.r = new o25(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        o25 o25Var = this.r;
        if (o25Var.hasNext()) {
            this.o++;
            return o25Var.next();
        }
        int i = this.o;
        this.o = i + 1;
        return this.q[i - o25Var.p];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            kp.u();
            return null;
        }
        int i = this.o;
        o25 o25Var = this.r;
        int i2 = o25Var.p;
        if (i <= i2) {
            this.o = i - 1;
            return o25Var.previous();
        }
        int i3 = i - 1;
        this.o = i3;
        return this.q[i3 - i2];
    }
}
