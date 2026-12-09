package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ix5 extends nw5 {
    public static final ix5 v = new ix5(0, new Object[0]);
    public final transient Object[] t;
    public final transient int u;

    public ix5(int i, Object[] objArr) {
        super((byte) 0);
        this.t = objArr;
        this.u = i;
    }

    @Override // defpackage.nw5, defpackage.cw5
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.t;
        int i = this.u;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.cw5
    public final int d() {
        return this.u;
    }

    @Override // defpackage.cw5
    public final int e() {
        return 0;
    }

    @Override // defpackage.cw5
    public final Object[] f() {
        return this.t;
    }

    @Override // java.util.List
    public final Object get(int i) {
        im4.i(i, this.u);
        Object obj = this.t[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u;
    }
}
