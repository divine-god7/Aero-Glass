package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class t0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Collection p;

    public /* synthetic */ t0(Collection collection, byte b) {
        this.o = b;
        this.p = collection;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        boolean contains;
        byte b = this.o;
        Collection<?> collection = this.p;
        switch (b) {
            case u42.s /* 0 */:
                contains = collection.contains(obj);
                break;
            case 1:
                contains = collection.contains(obj);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                contains = collection.contains(obj);
                break;
            default:
                contains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
