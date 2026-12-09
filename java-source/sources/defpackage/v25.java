package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v25 extends t25 {
    @Override // java.util.Iterator
    public final Object next() {
        int i = this.q;
        this.q = i + 2;
        Object[] objArr = this.o;
        return new v13(objArr[i], objArr[i + 1]);
    }
}
