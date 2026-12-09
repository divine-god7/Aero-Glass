package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cy5 extends nw5 {
    public final transient Object[] t;
    public final transient boolean u;
    public final transient int v;

    /* JADX WARN: Multi-variable type inference failed */
    public cy5(Object[] objArr, int i, int i2) {
        super((byte) 0);
        this.t = objArr;
        this.u = i;
        this.v = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        im4.i(i, this.v);
        Object obj = this.t[i + i + (this.u ? 1 : 0)];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }
}
