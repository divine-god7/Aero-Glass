package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qz3 extends v52 {
    public static final Object[] w;
    public static final qz3 x;
    public final transient Object[] r;
    public final transient int s;
    public final transient Object[] t;
    public final transient int u;
    public final transient int v;

    static {
        Object[] objArr = new Object[0];
        w = objArr;
        x = new qz3(0, 0, 0, objArr, objArr);
    }

    public qz3(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.r = objArr;
        this.s = i;
        this.t = objArr2;
        this.u = i2;
        this.v = i3;
    }

    @Override // defpackage.m52, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.t;
        if (objArr.length == 0) {
            return false;
        }
        int a = g07.a(obj.hashCode());
        while (true) {
            int i = a & this.u;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            a = i + 1;
        }
    }

    @Override // defpackage.m52
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.r;
        int i = this.v;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.m52
    public final Object[] e() {
        return this.r;
    }

    @Override // defpackage.m52
    public final int f() {
        return this.v;
    }

    @Override // defpackage.m52
    public final int h() {
        return 0;
    }

    @Override // defpackage.v52, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s;
    }

    @Override // defpackage.m52
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: j */
    public final z45 iterator() {
        return b().listIterator(0);
    }

    @Override // defpackage.v52
    public final t52 p() {
        return t52.l(this.v, this.r);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.v;
    }
}
