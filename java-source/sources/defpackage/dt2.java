package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.service.notification.NotificationListenerService;
import com.siddastic.launcher.core.data.notifications.DotsListenerService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dt2 extends ah1 implements bg1 {
    public static final dt2 v = new dt2(1, ft2.class, "rebind", "rebind(Landroid/content/Context;)V", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Context context = (Context) obj;
        context.getClass();
        ComponentName componentName = new ComponentName(context, (Class<?>) DotsListenerService.class);
        try {
            NotificationListenerService.requestRebind(componentName);
        } catch (RuntimeException unused) {
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
            packageManager.setComponentEnabledSetting(componentName, 0, 1);
            return t45.a;
        } catch (Throwable th) {
            packageManager.setComponentEnabledSetting(componentName, 0, 1);
            throw th;
        }
    }
}
