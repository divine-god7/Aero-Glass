package defpackage;

import android.app.NotificationManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sv0 {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static g53 b(g53 g53Var, float f) {
        return g53Var.f(new dq(f));
    }

    public static final boolean c(int i, int i2, long j) {
        int j2 = od0.j(j);
        if (i > od0.h(j) || j2 > i) {
            return false;
        }
        return i2 <= od0.g(j) && od0.i(j) <= i2;
    }
}
