package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class f10 extends ah1 implements qg1 {
    public static final f10 v = new f10(3, i10.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        i10 i10Var = (i10) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i10.p;
        i10Var.getClass();
        if (obj3 == k10.l) {
            obj3 = new f50(i10Var.l());
        }
        return new h50(obj3);
    }
}
