package defpackage;

import java.util.AbstractMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mx5 extends nw5 {
    public final /* synthetic */ px5 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx5(px5 px5Var) {
        super((byte) 0);
        this.t = px5Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        px5 px5Var = this.t;
        im4.i(i, px5Var.v);
        Object[] objArr = px5Var.u;
        int i2 = i + i;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.t.v;
    }
}
