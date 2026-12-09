package defpackage;

import android.content.Context;
import android.content.Intent;
import com.siddastic.launcher.lock.LockKeeperService;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xu2 {
    public static volatile Boolean a;
    public static final AtomicInteger b = new AtomicInteger();

    public static boolean a(Context context, boolean z) {
        Object k24Var;
        a = Boolean.valueOf(z);
        Intent intent = new Intent(context, (Class<?>) LockKeeperService.class);
        if (!z) {
            if (b.get() == 0) {
                context.stopService(intent);
            }
            return true;
        }
        b.incrementAndGet();
        try {
            context.startForegroundService(intent);
            k24Var = t45.a;
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (l24.a(k24Var) != null) {
            b.decrementAndGet();
        }
        return !(k24Var instanceof k24);
    }
}
