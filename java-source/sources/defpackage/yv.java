package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yv {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yv.class, "notCompletedCount$volatile");
    public final br0[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public yv(br0[] br0VarArr) {
        this.a = br0VarArr;
        this.notCompletedCount$volatile = br0VarArr.length;
    }
}
