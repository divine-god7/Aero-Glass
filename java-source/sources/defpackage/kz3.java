package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kz3 extends t52 {
    public static final kz3 s = new kz3(0, new Object[0]);
    public final transient Object[] q;
    public final transient int r;

    public kz3(int i, Object[] objArr) {
        this.q = objArr;
        this.r = i;
    }

    @Override // defpackage.t52, defpackage.m52
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.q;
        int i = this.r;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.m52
    public final Object[] e() {
        return this.q;
    }

    @Override // defpackage.m52
    public final int f() {
        return this.r;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uy5.d(i, this.r);
        Object obj = this.q[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.m52
    public final int h() {
        return 0;
    }

    @Override // defpackage.m52
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }
}
