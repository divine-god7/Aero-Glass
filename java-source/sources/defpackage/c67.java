package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c67 implements Executor {
    public final vn5 o;

    public c67() {
        vn5 vn5Var = new vn5(Looper.getMainLooper());
        Looper.getMainLooper();
        this.o = vn5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.o.post(runnable);
    }
}
