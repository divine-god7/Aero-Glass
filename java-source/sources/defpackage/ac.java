package defpackage;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ac extends ah1 implements zf1 {
    public static final ac v = new ac(0, ec.class, "controlsThread", "controlsThread()Landroid/os/Handler;", 1);

    @Override // defpackage.zf1
    public final Object a() {
        HandlerThread handlerThread = new HandlerThread("controls");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
