package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x25 extends s25 {
    public final ep3 r;

    public x25(ep3 ep3Var) {
        this.r = ep3Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.q;
        this.q = i + 2;
        Object[] objArr = this.o;
        return new a83(this.r, objArr[i], objArr[i + 1]);
    }
}
