package defpackage;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class k91 implements ThreadFactory {
    public final /* synthetic */ byte a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case u42.s /* 0 */:
                Thread thread = new Thread(runnable, "firebase-usage");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, "sounds-release");
                thread2.setDaemon(true);
                return thread2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Thread thread3 = new Thread(runnable, "LauncherVolume");
                thread3.setDaemon(true);
                return thread3;
            default:
                Thread thread4 = new Thread(runnable, "widget-host");
                thread4.setDaemon(true);
                return thread4;
        }
    }
}
