package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class x77 {
    public static Executor a(final Executor executor, final wb1 wb1Var) {
        executor.getClass();
        return executor == kw0.o ? executor : new Executor() { // from class: r53
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e) {
                    wb1Var.v(e);
                }
            }
        };
    }
}
