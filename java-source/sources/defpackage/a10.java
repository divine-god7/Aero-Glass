package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a10 extends n0 {
    public final /* synthetic */ byte q = 1;
    public final Object r;

    public a10(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.r = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case u42.s /* 0 */:
                if (!hasNext()) {
                    kp.u();
                    break;
                } else {
                    int i = this.o;
                    this.o = i + 1;
                    break;
                }
            default:
                if (!hasNext()) {
                    kp.u();
                    break;
                } else {
                    this.o++;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case u42.s /* 0 */:
                if (!hasPrevious()) {
                    kp.u();
                    break;
                } else {
                    int i = this.o - 1;
                    this.o = i;
                    break;
                }
            default:
                if (!hasPrevious()) {
                    kp.u();
                    break;
                } else {
                    this.o--;
                    break;
                }
        }
        return null;
    }

    public a10(int i, Object obj) {
        super(i, 1);
        this.r = obj;
    }
}
