package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vp5 extends ur5 {
    public static final boolean q;
    public static final boolean r;
    public static final boolean s;
    public static final AtomicReference t;
    public static final AtomicLong u;
    public static final ConcurrentLinkedQueue v;
    public volatile ur5 p;

    static {
        String str = Build.FINGERPRINT;
        q = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        r = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        s = "eng".equals(str3) || "userdebug".equals(str3);
        t = new AtomicReference();
        u = new AtomicLong();
        v = new ConcurrentLinkedQueue();
    }

    public static void S() {
        while (true) {
            up5 up5Var = (up5) v.poll();
            if (up5Var == null) {
                return;
            }
            u.getAndDecrement();
            vp5 vp5Var = up5Var.a;
            a87 a87Var = up5Var.b;
            e87 e87Var = a87Var.c;
            if ((e87Var != null && Boolean.TRUE.equals(e87Var.e(d87.g))) || vp5Var.r(a87Var.a)) {
                vp5Var.u(a87Var);
            }
        }
    }

    @Override // defpackage.ur5
    public final boolean r(Level level) {
        return this.p == null || this.p.r(level);
    }

    @Override // defpackage.ur5
    public final void u(a87 a87Var) {
        if (this.p != null) {
            this.p.u(a87Var);
            return;
        }
        if (u.incrementAndGet() > 20) {
            v.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        v.offer(new up5(this, a87Var));
        if (this.p != null) {
            S();
        }
    }

    @Override // defpackage.ur5
    public final void x(RuntimeException runtimeException, a87 a87Var) {
        if (this.p != null) {
            this.p.x(runtimeException, a87Var);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
