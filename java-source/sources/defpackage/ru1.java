package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ru1 implements Executor {
    public final /* synthetic */ byte o = 0;
    public final Object p;

    public ru1(Looper looper) {
        this.p = new jn5(looper, (byte) 3);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((jn5) obj).post(runnable);
                break;
            default:
                ((Executor) obj).execute(new p54(runnable, (byte) 0));
                break;
        }
    }

    public ru1(ExecutorService executorService) {
        this.p = executorService;
    }
}
