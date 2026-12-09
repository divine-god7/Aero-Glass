package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nu5 extends xs5 {
    public static final nu5 s = new nu5(0, new Object[0]);
    public final transient Object[] q;
    public final transient int r;

    public nu5(int i, Object[] objArr) {
        this.q = objArr;
        this.r = i;
    }

    @Override // defpackage.gp5
    public final Object[] b() {
        return this.q;
    }

    @Override // defpackage.gp5
    public final int d() {
        return 0;
    }

    @Override // defpackage.gp5
    public final int e() {
        return this.r;
    }

    @Override // defpackage.xs5, defpackage.gp5
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.q;
        int i = this.r;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        os6.b(i, this.r);
        Object obj = this.q[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }
}
