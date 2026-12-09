package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ih4 extends m0 {
    public final Object q;

    public ih4(int i, Object obj) {
        super(i, 1);
        this.q = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.o++;
            return this.q;
        }
        kp.u();
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            this.o--;
            return this.q;
        }
        kp.u();
        return null;
    }
}
