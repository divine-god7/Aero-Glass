package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class q23 extends WeakReference implements f23 {
    public final int a;

    public q23(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.a = i;
    }

    public f23 a() {
        return null;
    }

    @Override // defpackage.f23
    public final int b() {
        return this.a;
    }

    @Override // defpackage.f23
    public final Object getKey() {
        return get();
    }
}
