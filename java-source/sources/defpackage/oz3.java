package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oz3 extends t52 {
    public final transient Object[] q;
    public final transient boolean r;
    public final transient int s;

    /* JADX WARN: Multi-variable type inference failed */
    public oz3(Object[] objArr, int i, int i2) {
        this.q = objArr;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uy5.d(i, this.s);
        Object obj = this.q[(i * 2) + (this.r ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.m52
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }
}
