package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ew3 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Context p;

    public /* synthetic */ ew3(Context context, byte b) {
        this.o = b;
        this.p = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        byte b2 = 1;
        Context context = this.p;
        switch (b) {
            case u42.s /* 0 */:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ew3(context, b2));
                break;
            default:
                n63.U(context, new hp((byte) 1), n63.e, false);
                break;
        }
    }
}
