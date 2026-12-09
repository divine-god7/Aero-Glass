package defpackage;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class v9 extends ah1 implements zf1 {
    public static final v9 v = new v9(0, y33.class, "mediaThread", "mediaThread()Landroid/os/Handler;", 1);

    @Override // defpackage.zf1
    public final Object a() {
        HandlerThread handlerThread = new HandlerThread("media");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
