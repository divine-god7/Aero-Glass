package defpackage;

import java.util.AbstractMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p67 extends oz6 {
    public final /* synthetic */ s67 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p67(s67 s67Var) {
        super((byte) 2);
        this.t = s67Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        tn4.l(i, 1);
        Object[] objArr = (Object[]) this.t.v;
        int i2 = i + i;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }
}
