package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sb2 extends z45 {
    public final Object p;
    public boolean q;

    public sb2(Object obj) {
        super((byte) 0);
        this.p = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.q;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.q) {
            kp.u();
            return null;
        }
        this.q = true;
        return this.p;
    }
}
