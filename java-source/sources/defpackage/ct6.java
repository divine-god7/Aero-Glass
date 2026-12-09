package defpackage;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ct6 implements Closeable {
    public static final HashMap t = new HashMap();
    public int o;
    public long p;
    public long q;
    public long r = 2147483647L;
    public long s = -2147483648L;

    public ct6(String str) {
    }

    public void b() {
        this.p = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.p;
        if (j != 0) {
            f(j);
        } else {
            kp.w("Did you forget to call start()?");
        }
    }

    public void e(long j) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.q;
        if (j2 != 0 && elapsedRealtimeNanos - j2 >= 1000000) {
            this.o = 0;
            this.p = 0L;
            this.r = 2147483647L;
            this.s = -2147483648L;
        }
        this.q = elapsedRealtimeNanos;
        this.o++;
        this.r = Math.min(this.r, j);
        this.s = Math.max(this.s, j);
        if (this.o % 50 == 0) {
            Locale locale = Locale.US;
            av6.s();
        }
        if (this.o % 500 == 0) {
            this.o = 0;
            this.p = 0L;
            this.r = 2147483647L;
            this.s = -2147483648L;
        }
    }

    public void f(long j) {
        e((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
