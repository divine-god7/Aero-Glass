package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ib3 extends c0 implements yb2 {
    public static final ib3 p = new ib3(c53.x);

    @Override // defpackage.yb2
    public final gx0 B(boolean z, boolean z2, ql0 ql0Var) {
        return jb3.o;
    }

    @Override // defpackage.yb2
    public final Object D(pe0 pe0Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.yb2
    public final boolean b() {
        return true;
    }

    @Override // defpackage.yb2
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.yb2
    public final f60 k(fc2 fc2Var) {
        return jb3.o;
    }

    @Override // defpackage.yb2
    public final CancellationException s() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.yb2
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.yb2
    public final gx0 w(bg1 bg1Var) {
        return jb3.o;
    }

    @Override // defpackage.yb2
    public final void e(CancellationException cancellationException) {
    }
}
