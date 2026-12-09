package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tw0 implements Executor {
    public final th0 o;

    public tw0(th0 th0Var) {
        this.o = th0Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        th0 th0Var = this.o;
        p31 p31Var = p31.o;
        if (e44.T(th0Var, p31Var)) {
            e44.S(th0Var, p31Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.o.toString();
    }
}
