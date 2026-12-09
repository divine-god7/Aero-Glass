package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lz3 extends t52 {
    public final /* synthetic */ mz3 q;

    public lz3(mz3 mz3Var) {
        this.q = mz3Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mz3 mz3Var = this.q;
        uy5.d(i, mz3Var.t);
        Object[] objArr = mz3Var.s;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // defpackage.m52
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q.t;
    }
}
