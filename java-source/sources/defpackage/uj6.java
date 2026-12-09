package defpackage;

import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class uj6 {
    public static Thread a;

    public static final byte a(char c) {
        if (c < '~') {
            return k50.b[c];
        }
        return (byte) 0;
    }

    public static void b() {
        if (a == null) {
            a = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() == a) {
            return;
        }
        kp.w("Must be called on the Main thread.");
    }
}
