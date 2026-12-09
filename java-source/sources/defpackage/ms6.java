package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ms6 {
    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, int i) {
        if ((i & 4) == 0) {
            return context.registerReceiver(broadcastReceiver, intentFilter, null, handler, 0);
        }
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (qx5.a(context, str) != 0) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (qx5.a(context, str) != 0) {
                throw new RuntimeException(ru3.o("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
            }
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }

    public static final void b(Level level, Executor executor, Exception exc, String str, Object... objArr) {
        ge5 ge5Var = new ge5(level, exc, str, objArr, (byte) 10);
        int i = v77.a;
        byte b = 15;
        executor.execute(new d14(b, new ez3(), i77.a(), ge5Var, false));
    }
}
