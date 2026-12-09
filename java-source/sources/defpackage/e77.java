package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e77 extends oz6 {
    public final transient Object[] t;
    public final transient boolean u;

    /* JADX WARN: Multi-variable type inference failed */
    public e77(int i, Object[] objArr) {
        super((byte) 2);
        this.t = objArr;
        this.u = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tn4.l(i, 1);
        Object obj = this.t[i + i + (this.u ? 1 : 0)];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }
}
