package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z00 extends m0 {
    public final Object[] q;

    public z00(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.q = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        int i = this.o;
        this.o = i + 1;
        return this.q[i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            kp.u();
            return null;
        }
        int i = this.o - 1;
        this.o = i;
        return this.q[i];
    }
}
