package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.siddastic.launcher.lock.LockKeeperService;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class h47 {
    public static void a(Context context) {
        NotificationManager notificationManager;
        Context applicationContext = context.getApplicationContext();
        WeakReference weakReference = LockKeeperService.p;
        if ((weakReference != null ? (Context) weakReference.get() : null) == applicationContext || (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("lock_screen_ready", context.getString(2131756161), 1);
        notificationChannel.setShowBadge(false);
        notificationChannel.setDescription(context.getString(2131756162));
        notificationManager.createNotificationChannel(notificationChannel);
        LockKeeperService.p = new WeakReference(applicationContext);
    }

    public static Notification b(LockKeeperService lockKeeperService) {
        a(lockKeeperService);
        Intent addFlags = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", lockKeeperService.getPackageName()).putExtra("android.provider.extra.CHANNEL_ID", "lock_screen_ready").addFlags(268435456);
        addFlags.getClass();
        wb3 wb3Var = new wb3(lockKeeperService, "lock_screen_ready");
        wb3Var.q.icon = 2131165354;
        wb3Var.e = wb3.b(lockKeeperService.getString(2131756164));
        wb3Var.f = wb3.b(lockKeeperService.getString(2131756163));
        wb3Var.g = PendingIntent.getActivity(lockKeeperService, 0, addFlags, 67108864);
        wb3Var.c(2);
        wb3Var.r = true;
        wb3Var.i = false;
        wb3Var.h = -2;
        wb3Var.l = "service";
        wb3Var.o = (byte) 2;
        Notification a = wb3Var.a();
        a.getClass();
        return a;
    }
}
