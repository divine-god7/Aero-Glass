package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yd2 {
    public final Executor a;
    public final la b;
    public volatile Boolean c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public yd2(Executor executor, la laVar) {
        this.a = executor;
        this.b = laVar;
    }
}
