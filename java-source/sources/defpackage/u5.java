package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class u5 implements Executor {
    public final /* synthetic */ n6 o;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.o.postOnAnimation(runnable);
    }
}
